export interface StatisticsDTO {
  total: number;
  averagePrice: number;
  minPrice: number;
  maxPrice: number;
  countByProducator: Record<string, number>;
}
