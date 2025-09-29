import { useState, useEffect } from 'react';
import axios from 'axios';

export function useAngajatVM(magazinId: number) {
  const [stock, setStock] = useState<any[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  // Load stock for own magazin
  const loadStock = () => {
    setLoading(true);
   axios.get(`http://localhost:8082/orchestrator/stoc/magazine/${magazinId}`)
      .then(res => {
        console.log("Fetched stock:", res.data);
        setStock(res.data as any[]);
        setLoading(false);
      })
      .catch(() => {
        setError('Failed to load stock.');
        setLoading(false);
      });
  };

  useEffect(() => {
    loadStock();
  }, [magazinId]);

  // Sell one unit
  const sellProduct = (idProdus: number) => {
    return axios.post(`http://localhost:8082/stoc/sell`, null, {
      params: { idProdus, idMagazin: magazinId, qty: 1 }
    }).then(loadStock);
  };

  // Add / update stock
  const saveStock = (item: any) => {
    return axios.post(`http://localhost:8082/stoc`, {
      idProdus: item.idProdus,
      idMagazin: magazinId,
      cantitate: item.cantitate
    }).then(loadStock);
  };

  // Export in given format
  const exportStock = (format: string) => {
    window.open(`http://localhost:8082/stoc/export?format=${format}`);
  };

  // Search by denumire in all magazins
  const [searchResults, setSearchResults] = useState<any[]>([]);
  // const searchAcrossMagazins = (denumire: string) => {
  //   return axios.get(`http://localhost:8082/orchestrator/stoc`)
  //     .then(res => {
  //       const data = res.data as any[];
  //       const results = data.filter((item: any) =>
  //         item.produsDenumire?.toLowerCase().includes(denumire.toLowerCase())
  //       );
  //       setSearchResults(results);
  //     });
  // };

  const searchAcrossMagazins = (denumire: string) => {
  return axios.get(`http://localhost:8082/orchestrator/stoc`)
    .then(res => {
      const data = res.data as any[];
      const results = data.filter((item: any) =>
        item.produsDenumire?.toLowerCase().includes(denumire.toLowerCase())
      );

      setSearchResults(results);
    })
    .catch(err => {
      console.error('❗️ Error in searchAcrossMagazins:', err);
    });
};


  return {
    stock,
    loading,
    error,
    sellProduct,
    saveStock,
    exportStock,
    searchAcrossMagazins,
    searchResults,
    loadStock
  };
}
