import { Component, inject } from '@angular/core';
import { Product } from '../../services/product';
import { ProductCard } from '../product-card/product-card';

@Component({
  selector: 'app-product-list',
  imports: [ProductCard],
  templateUrl: './product-list.html',
  styleUrl: './product-list.scss',
})
export class ProductList {
  private readonly productService = inject(Product);

  protected readonly products = this.productService.getProducts();
}
