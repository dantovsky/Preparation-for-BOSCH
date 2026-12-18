import { Injectable } from '@angular/core';
import { Item } from '../models/item.model';

@Injectable({
  providedIn: 'root',
})
export class Product {
  private readonly products: Item[] = [
    {
      id: 1,
      name: 'Laptop',
      description: 'Laptop para trabalho',
      price: 999.99,
    },
    {
      id: 2,
      name: 'Monitor',
      description: 'Monitor de 27 polegadas',
      price: 249.99,
    },
    {
      id: 3,
      name: 'Teclado',
      description: 'Teclado mecânico',
      price: 79.99,
    },
  ];

  getProducts(): Item[] {
    return this.products;
  }
}
