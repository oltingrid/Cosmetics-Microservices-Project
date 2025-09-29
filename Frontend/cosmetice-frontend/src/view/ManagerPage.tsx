import { useEffect, useState } from 'react';
import { useManagerVM } from '../viewmodel/useManagerVM';
import type { ProductItem, ProdusDTO } from '../model/ProdusDTO';
import './ManagerPage.css';
import { BarChart, Bar, XAxis, YAxis, Tooltip, PieChart, Pie, Cell, Legend } from 'recharts';
import Logout from './Logout';
import CatalogPage from './CatalogPage';

const magazins = [
  { id: 1, name: "Magazin Universitate" },
  { id: 2, name: "Magazin Mall Vitan" },
  { id: 3, name: "Magazin Iulius Mall" },
  { id: 4, name: "Magazin City Park" }
];

export default function ManagerPage() {
  const {
    products, loading, error,
    loadProducts, filterProducts,
    addProduct, updateProduct, deleteProduct,
    exportStock, loadStatistics, statistics
  } = useManagerVM();

  const [newProduct, setNewProduct] = useState<ProdusDTO>({
    id_produs: 0,
    denumire: '',
    descriere: '',
    pretAchizitie: 0,
    pretVanzare: 0,
    producatorNume: '',
    taraOrigine: '',
    imagini: ['']
  });

  const [filterMagazin, setFilterMagazin] = useState('');
  const [filterProducator, setFilterProducator] = useState('');
  const [filterDisponibilitate, setFilterDisponibilitate] = useState('');
  const [showCatalog, setShowCatalog] = useState(false);


  useEffect(() => {
    loadProducts();
  }, []);

  const handleSave = () => {
    if (newProduct.id_produs && newProduct.id_produs !== 0) {
      updateProduct(newProduct);
    } else {
      addProduct(newProduct);
    }
    setNewProduct({
      id_produs: 0,
      denumire: '',
      descriere: '',
      pretAchizitie: 0,
      pretVanzare: 0,
      producatorNume: '',
      taraOrigine: '',
      imagini: ['']
    });
  };

  return (
    <div className="manager-page" style={{ padding: '2rem' }}>
      <h1>Manager Panel</h1>
      <Logout />

      <button onClick={() => setShowCatalog(!showCatalog)}>
        {showCatalog ? 'Hide Product Catalog' : 'Show Product Catalog'}
      </button>

      {showCatalog && (
        <div className="manager-catalog">
          <button onClick={loadProducts}>Reload Catalog</button>
          <CatalogPage showLogin={false} showReload={false} />
        </div>
      )}

      <h2>Filter Products</h2>
      <select value={filterMagazin} onChange={e => setFilterMagazin(e.target.value)}>
        <option value="">All</option>
        {magazins.map(m => (
          <option key={m.id} value={m.id}>{m.name}</option>
        ))}
      </select>
      <input placeholder="Producător" value={filterProducator} onChange={e => setFilterProducator(e.target.value)} />
      <select value={filterDisponibilitate} onChange={e => setFilterDisponibilitate(e.target.value)}>
        <option value="">Disponibilitate</option>
        <option value="true">Disponibil</option>
        <option value="false">Indisponibil</option>
      </select>
      <button onClick={() => filterProducts(filterMagazin, filterProducator, filterDisponibilitate === 'true')}>Filter</button>
      <button onClick={loadProducts}>Clear</button>

      {loading && <p>Loading...</p>}
      {error && <p style={{ color: 'red' }}>{error}</p>}

      <h2>Products</h2>
      <table border={1} cellPadding={6}>
        <thead>
          <tr>
            <th>Name</th>
           <th>Purchase Price</th>
           <th>Selling Price</th>
            <th>Producer</th>
            <th>Origin</th>
            <th>Images</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          {products.map(p => (
            <tr key={`prod-${'id_produs' in p ? p.id_produs : p.idProdus}`}>
              <td>{'denumire' in p ? p.denumire : p.produsDenumire}</td>
              <td>
                {('pretAchizitie' in p && p.pretAchizitie !== undefined)
                  ? `${p.pretAchizitie} RON`
                  : 'N/A'}
              </td>
              <td>
                {('pretVanzare' in p && p.pretVanzare !== undefined)
                  ? `${p.pretVanzare} RON`
                  : ('produsPretVanzare' in p && p.produsPretVanzare !== undefined)
                    ? `${p.produsPretVanzare} RON`
                    : 'N/A'}
              </td>
              <td>{'producatorNume' in p ? p.producatorNume : p.produsProducator}</td>
              <td>{'taraOrigine' in p ? p.taraOrigine : p.produsOrigine}</td>
              <td>
              <div className="product-images">
                {p.imagini && p.imagini.length > 0 ? (
                  p.imagini.map((img, i) => (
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
              <td>
                {'id_produs' in p && (
                  <>
                    <button onClick={() => setNewProduct(p)}>Edit</button>
                    <button
                      disabled={!p.id_produs}
                      onClick={() => deleteProduct(p.id_produs).then(loadProducts)}
                    >
                      Delete
                    </button>
                  </>
                )}
              </td>
            </tr>
          ))}
        </tbody>
      </table>

      <h2>{newProduct.id_produs ? 'Edit Product' : 'Add New Product'}</h2>
      <input placeholder="Name" value={newProduct.denumire} onChange={e => setNewProduct({ ...newProduct, denumire: e.target.value })} />
      <input placeholder="Purchase Price" type="number" value={newProduct.pretAchizitie} onChange={e => setNewProduct({ ...newProduct, pretAchizitie: +e.target.value })} />
      <input placeholder="Selling Price" type="number" value={newProduct.pretVanzare} onChange={e => setNewProduct({ ...newProduct, pretVanzare: +e.target.value })} />
      <input placeholder="Producer" value={newProduct.producatorNume} onChange={e => setNewProduct({ ...newProduct, producatorNume: e.target.value })} />
      <input placeholder="Origin" value={newProduct.taraOrigine} onChange={e => setNewProduct({ ...newProduct, taraOrigine: e.target.value })} />

      <h3>Image URLs</h3>
      {newProduct.imagini.map((img, index) => (
        <input
          key={index}
          placeholder={`Image URL ${index + 1}`}
          value={img}
          onChange={e => {
            const updated = [...newProduct.imagini];
            updated[index] = e.target.value;
            setNewProduct({ ...newProduct, imagini: updated });
          }}
        />
      ))}
      <button onClick={() => setNewProduct({ ...newProduct, imagini: [...newProduct.imagini, ''] })}>
        Add Image Field
      </button>

      <br />
      <button onClick={handleSave}>Save</button>

      <h2>Export Stock</h2>
      <button onClick={() => exportStock('csv')}>CSV</button>
      <button onClick={() => exportStock('json')}>JSON</button>
      <button onClick={() => exportStock('xml')}>XML</button>
      <button onClick={() => exportStock('doc')}>DOC</button>

      <h2>Statistics</h2>
      <button onClick={loadStatistics}>Load Statistics</button>

      {statistics && (
        <div>
          <h3>Statistics</h3>
          <p>Total Products: {statistics.total}</p>
          <p>Average Price: {Number.isFinite(statistics.averagePrice) ? statistics.averagePrice.toFixed(2) : 'N/A'} RON</p>
          <p>Min Price: {Number.isFinite(statistics.minPrice) ? statistics.minPrice.toFixed(2) : 'N/A'} RON</p>
          <p>Max Price: {Number.isFinite(statistics.maxPrice) ? statistics.maxPrice.toFixed(2) : 'N/A'} RON</p>

          <div style={{ display: 'flex', justifyContent: 'space-around', flexWrap: 'wrap' }}>
            <div>
              <h4>Price Distribution (Min / Avg / Max)</h4>
              <BarChart width={400} height={300} data={[
                { name: 'Min Price', value: statistics.minPrice },
                { name: 'Average Price', value: statistics.averagePrice },
                { name: 'Max Price', value: statistics.maxPrice }
              ]}>
                <XAxis dataKey="name" />
                <YAxis />
                <Tooltip />
                <Legend />
                <Bar dataKey="value" fill="#8884d8" />
              </BarChart>
            </div>

            <div>
              <h4>Products by Producer</h4>
              <PieChart width={400} height={300}>
                <Pie
                  data={Object.entries(statistics.countByProducator).map(([name, value]) => ({ name, value }))}
                  dataKey="value"
                  nameKey="name"
                  cx="50%"
                  cy="50%"
                  outerRadius={100}
                  fill="#82ca9d"
                  label
                >
                  {Object.entries(statistics.countByProducator).map((entry, index) => (
                    <Cell key={`cell-${index}`} fill={['#8884d8', '#82ca9d', '#ffc658', '#d0ed57'][index % 4]} />
                  ))}
                </Pie>
                <Tooltip />
                <Legend />
              </PieChart>
            </div>
          </div>
        </div>
      )}
    </div>
  );
}
