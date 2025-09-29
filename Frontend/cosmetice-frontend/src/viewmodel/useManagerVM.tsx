import { useState } from 'react';
import axios from 'axios';
import type { ProductItem, ProdusDTO } from '../model/ProdusDTO';
import type { StatisticsDTO } from '../model/StatisticsDTO';

export function useManagerVM() {
  const [products, setProducts] = useState<ProductItem[]>([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');

  const [statistics, setStatistics] = useState<StatisticsDTO | null>(null);

  // Load all products
  const loadProducts = () => {
    setLoading(true);
    axios.get<ProdusDTO[]>('http://localhost:8082/produse')
      .then(res => setProducts(res.data))
      .catch(() => setError('Failed to load products.'))
      .then(() => setLoading(false));
  };

  // Filter products
  // const filterProducts = (magazin?: string, producator?: string, disponibilitate?: boolean) => {
  //   setLoading(true);

  //   const params: any = {};
  //   if (magazin) params.magazin = magazin;
  //   if (producator) params.producator = producator;
  //   if (disponibilitate !== undefined) params.disponibilitate = disponibilitate;

  //   axios.get<ProdusDTO[]>('http://localhost:8082/produse/filter', { params })
  //     .then(res => setProducts(res.data))
  //     .catch(() => setError('Failed to filter products.'))
  //     .then(() => setLoading(false));
  // };

  const filterProducts = (magazin?: string, producator?: string, disponibilitate?: boolean) => {
  setLoading(true);

  if (magazin) {
    // FILTER BY MAGAZIN
    axios.get<any[]>(`http://localhost:8082/orchestrator/stoc/magazine/${magazin}`)
      .then(res => setProducts(res.data))
      .catch(() => setError('Failed to filter by magazin.'))
      .then(() => setLoading(false));
  } else {
    // NO MAGAZIN FILTER, fallback to produs filter
    const params: any = {};
    if (producator) params.producator = producator;
    if (disponibilitate !== undefined) params.disponibilitate = disponibilitate;

    axios.get<ProdusDTO[]>('http://localhost:8082/produse/filter', { params })
      .then(res => setProducts(res.data))
      .catch(() => setError('Failed to filter products.'))
      .then(() => setLoading(false));
  }
};

  // Add new product
  const addProduct = (produs: ProdusDTO) => {
    return axios.post('http://localhost:8082/produse', produs)
      .then(loadProducts);
  };

  // Edit product
  const updateProduct = (produs: ProdusDTO) => {
    return axios.put(`http://localhost:8082/produse/${produs.id_produs}`, produs)
      .then(loadProducts);
  };
  
  // Delete product
  const deleteProduct = (id_produs: number) => {
    //return axios.delete(`http://localhost:8082/produse/produse/${id_produs}`)
    return axios.delete(`http://localhost:8082/produse/${id_produs}`)
      .then(loadProducts);
  };

  // Export stock
  const exportStock = (format: string) => {
    window.open(`http://localhost:8082/stoc/export?format=${format}`, '_blank');
  };

  // Load statistics
  const loadStatistics = () => {
    setLoading(true);
    axios.get<StatisticsDTO>('http://localhost:8082/produse/stats')
      .then(res => setStatistics(res.data))
      .catch(() => setError('Failed to load statistics.'))
      .then(() => setLoading(false));
  };

  return {
    products,
    loading,
    error,
    statistics,
    loadProducts,
    filterProducts,
    addProduct,
    updateProduct,
    deleteProduct,
    exportStock,
    loadStatistics
  };
}
