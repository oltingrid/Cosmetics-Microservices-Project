import { useState } from 'react';
import { useAngajatVM } from '../viewmodel/useAngajatVM';
import './AngajatPage.css';
import Logout from './Logout';

export default function AngajatPage() {
  //const magazinId = 1; // Hard-coded for now
  const magazinId = parseInt(localStorage.getItem('magazinId') ?? '0', 10);

  const {
    stock, loading, error,
    sellProduct, saveStock, exportStock,
    searchAcrossMagazins, searchResults
  } = useAngajatVM(magazinId);

  const [activeSort, setActiveSort] = useState<'name' | 'price' | null>(null);
  const [sortByNameAsc, setSortByNameAsc] = useState(true);
  const [sortByPriceAsc, setSortByPriceAsc] = useState(true);
  const [filter, setFilter] = useState('');
  const [priceMin, setPriceMin] = useState('');
  const [priceMax, setPriceMax] = useState('');
  const [searchTerm, setSearchTerm] = useState('');
  const [newItem, setNewItem] = useState({ idProdus: '', cantitate: '' });
  const [onlyAvailable, setOnlyAvailable] = useState(false);
  const [searchLocal, setSearchLocal] = useState('');
  const [localSearchResult, setLocalSearchResult] = useState<any>(null);


  const handleSearch = () => {
  setLocalSearchResult(null);
  if (searchTerm.trim() === '') {
    return;
  }

  // 1️⃣ Check local stock first
  const found = stock.find(item =>
    item.produsDenumire.toLowerCase().includes(searchTerm.toLowerCase())
  );

  if (found) {
    setLocalSearchResult(found);
   // console.log('✅ Found in own magazin:', found);
  } else {
    // 2️⃣ If not found locally, call existing cross-magazin search
    //console.log('❗️ Not found locally, searching across magazins...');
    searchAcrossMagazins(searchTerm);
  }
};


 const sortedStock = [...stock].sort((a, b) => {
  if (activeSort === 'name') {
    const result = a.produsDenumire.localeCompare(b.produsDenumire);
    return sortByNameAsc ? result : -result;
  }
  if (activeSort === 'price') {
    return sortByPriceAsc
      ? a.produsPretVanzare - b.produsPretVanzare
      : b.produsPretVanzare - a.produsPretVanzare;
  }
  return 0;
  });

const filteredStock = sortedStock.filter(item =>
  (item.produsDenumire?.toLowerCase().includes(searchLocal.toLowerCase())) &&
  (item.produsProducator?.toLowerCase().includes(filter.toLowerCase())) &&
  (item.produsProducator?.toLowerCase().includes(filter.toLowerCase())) &&
  (priceMin === '' || item.produsPretVanzare >= parseFloat(priceMin)) &&
  (priceMax === '' || item.produsPretVanzare <= parseFloat(priceMax)) &&
  (!onlyAvailable || item.cantitate > 0)
);


  return (
    <div style={{ padding: '20px' }}>
      <h2>Angajat Panel (Magazin {magazinId})</h2>
      <Logout />

      {loading && <p>Loading...</p>}
      {error && <p style={{ color: 'red' }}>{error}</p>}

      <div className="filter-bar">
        <input
          type="text" placeholder="Filter by producer..."
          value={filter}
          onChange={e => setFilter(e.target.value)}
          style={{ marginRight: '10px' }}
        />
        <input
          type="number" placeholder="Min Price"
          value={priceMin}
          onChange={e => setPriceMin(e.target.value)}
          style={{ marginRight: '10px' }}
        />
        <input
          type="number" placeholder="Max Price"
          value={priceMax}
          onChange={e => setPriceMax(e.target.value)}
        />
        <label style={{ marginLeft: '10px' }}>
        <input
          type="checkbox"
          checked={onlyAvailable}
          onChange={e => setOnlyAvailable(e.target.checked)}
        />
        Only Available
        </label>
        <input
          type="text"
          className="search-name"
          placeholder="Search product name..."
          value={searchLocal}
          onChange={e => setSearchLocal(e.target.value)}
        />
      </div>

     <div style={{ marginBottom: '10px', textAlign: 'center' }}>
      <button
        onClick={() => {
          if (activeSort === 'name') setSortByNameAsc(!sortByNameAsc);
          setActiveSort('name');
        }}
      >
        Sort by Name {activeSort === 'name' ? (sortByNameAsc ? '▲' : '▼') : ''}
      </button>

      <button
        onClick={() => {
          if (activeSort === 'price') setSortByPriceAsc(!sortByPriceAsc);
          setActiveSort('price');
        }}
      >
        Sort by Price {activeSort === 'price' ? (sortByPriceAsc ? '▲' : '▼') : ''}
      </button>

    </div>

      <table border={1} cellPadding={8} cellSpacing={0} style={{ width: '100%', borderCollapse: 'collapse' }}>
          <thead>
            <tr>
              <th>Product</th>
              <th>Purchase Price</th>
              <th>Selling Price</th>
              <th>Producer</th>
              <th>Origin</th>
              <th>Images</th>
              <th>Quantity</th>
              <th>Sell</th>
            </tr>
          </thead>
          <tbody>
            {filteredStock.map((item, idx) => (
              <tr key={idx}>
                <td>{item.produsDenumire}</td>
                <td>{item.produsPretAchizitie} RON</td>
                <td>{item.produsPretVanzare} RON</td>
                <td>{item.produsProducator}</td>
                <td>{item.produsOrigine}</td>
                <td>
                  <div className="product-images">
                    {item.imagini && item.imagini.length > 0 ? (
                      item.imagini.map((img: string, i: number) => (
                        <img
                          key={`img-${i}`}
                          src={`http://localhost:8081/${img}`}
                          alt={`product-${i}`}
                          className="thumbnail-image"
                        />
                      ))
                    ) : (
                      <span style={{ color: 'gray', fontStyle: 'italic' }}>N/A</span>
                    )}
                  </div>
                </td>
                <td>{item.cantitate}</td>
                <td>
                  <button onClick={() => sellProduct(item.idProdus)}>Sell 1</button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>

      
        {localSearchResult && (
        <div style={{ marginTop: '20px', padding: '10px', border: '2px solid green', borderRadius: '8px' }}>
          <h4>✅ Found in your magazin!</h4>
          <p><strong>Product:</strong> {localSearchResult.produsDenumire}</p>
          <p><strong>Purchase Price:</strong> {localSearchResult.produsPretAchizitie} RON</p>
          <p><strong>Selling Price:</strong> {localSearchResult.produsPretVanzare} RON</p>
          <p><strong>Producer:</strong> {localSearchResult.produsProducator}</p>
          <p><strong>Origin:</strong> {localSearchResult.produsOrigine}</p>
          <p><strong>Quantity:</strong> {localSearchResult.cantitate}</p>
          {localSearchResult.imagini && localSearchResult.imagini.length > 0 && (
            <div className="product-images">
              {localSearchResult.imagini.map((img: string, i: number) => (
                <img
                  key={`img-${i}`}
                  src={`http://localhost:8081/${img}`}
                  alt={`product-${i}`}
                  className="thumbnail-image"
                />
              ))}
            </div>
          )}
        </div>
      )}

      <h3 style={{ marginTop: '30px' }}>Add/Update Stock</h3>
      <input
        type="number" placeholder="Product ID"
        value={newItem.idProdus}
        onChange={e => setNewItem({ ...newItem, idProdus: e.target.value })}
        style={{ marginRight: '10px' }}
      />
      <input
        type="number" placeholder="Quantity"
        value={newItem.cantitate}
        onChange={e => setNewItem({ ...newItem, cantitate: e.target.value })}
        style={{ marginRight: '10px' }}
      />
      <button onClick={() => saveStock(newItem)}>Save</button>

      <h3 style={{ marginTop: '30px' }}>Export Stock</h3>
      <button onClick={() => exportStock('csv')}>CSV</button>
      <button onClick={() => exportStock('json')}>JSON</button>
      <button onClick={() => exportStock('xml')}>XML</button>
      <button onClick={() => exportStock('doc')}>DOC</button>

      <h3 style={{ marginTop: '30px' }}>Search Other Magazin Stock</h3>
      <input
        type="text" placeholder="Search by name..."
        value={searchTerm}
        onChange={e => setSearchTerm(e.target.value)}
        style={{ marginRight: '10px' }}
      />
      <button onClick={handleSearch}>Search</button>

      {searchResults.length > 0 && (
        <>
         <h4 style={{ color: 'orange' }}>
          ❗️ Not found in your magazin, but available in other magazins:
        </h4>

          <table border={1} cellPadding={8} cellSpacing={0} style={{ width: '100%', borderCollapse: 'collapse' }}>
            <thead>
              <tr>
                <th>Product</th><th>Magazin</th><th>Quantity</th>
              </tr>
            </thead>
            <tbody>
              {searchResults.map((item, idx) => (
                <tr key={idx}>
                  <td>{item.produsDenumire}</td>
                  <td>{item.magazinNume}</td>
                  <td>{item.cantitate}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </>
      )}
    </div>
  );
}
