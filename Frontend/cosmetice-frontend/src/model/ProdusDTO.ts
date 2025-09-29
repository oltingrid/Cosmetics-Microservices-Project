export interface ProdusDTO {
  id_produs: number;
  denumire: string;
  descriere: string;
  pretAchizitie: number;
  pretVanzare: number;
  producatorNume: string;
  taraOrigine: string;
  imagini: string[];
}

export interface StockResponseDTO {
  idProdus: number;
  produsDenumire: string;
  produsPretAchizitie: number;
  produsPretVanzare: number;
  produsProducator: string;
  produsOrigine: string;
  idMagazin: number;
  magazinNume: string;
  cantitate: number;
  imagini?: string[];
}

export type ProductItem = ProdusDTO | StockResponseDTO;
