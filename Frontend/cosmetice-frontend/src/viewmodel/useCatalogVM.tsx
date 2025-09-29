import { useState, useEffect } from 'react';
import type { ProductItem } from '../model/ProdusDTO';
import axios from 'axios';

export function useCatalogVM() {
  const [produse, setProduse] = useState<ProductItem[]>([]);
  const [loading, setLoading] = useState(true);

  //load all products
  const loadProduse = async () => {
    setLoading(true);
    const response = await axios.get('http://localhost:8082/produse');
    setProduse(response.data as ProductItem[]);
    setLoading(false);
  };

  useEffect(() => {
    loadProduse();
  }, []);


  // search by denumire
  const searchProduseByName = async (denumire: string) => {
    setLoading(true);
    try {
      const response = await axios.get('http://localhost:8082/orchestrator/stoc', {
        params: { denumire }
      });
      setProduse(response.data as ProductItem[]);
    } catch (err) {
      console.error('Error searching products:', err);
    } finally {
      setLoading(false);
    }
  };

  return { produse, loading, reload: loadProduse, searchProduseByName};
}
