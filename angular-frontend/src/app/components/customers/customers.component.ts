import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-customers',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './customers.component.html',
  styleUrl: './customers.component.css'
})
export class CustomersComponent implements OnInit {

  customers: any[] = [];

  constructor(private http: HttpClient) {}

  ngOnInit(): void {
    this.http.get<any[]>('http://localhost:8888/customer-service/customers')
      .subscribe({
        next: data => {
          console.log('Customers data:', data);
          this.customers = data;
        },
        error: err => {
          console.error('Erreur chargement customers:', err);
        }
      });
  }
}
