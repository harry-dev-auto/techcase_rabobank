import { inject, Service, signal } from '@angular/core';
import { ILoanRequest } from '../models/ILoanRequest';
import { ILoanResponse } from '../models/ILoanResponse';
import { HttpClient } from '@angular/common/http';

@Service()
export class LoanService {

  private http = inject(HttpClient);

  private apiUrl = 'http://localhost:8080/api/loans/calculate-emi';

    response = signal<ILoanResponse | null>(null);
    errorMessage = signal<string>('');
    loading = signal<boolean>(false);

  calculateEmi(request: ILoanRequest): void {
    this.loading.set(true);
    this.response.set(null);
    this.errorMessage.set('');

    this.http.post<ILoanResponse>(this.apiUrl, request).subscribe({
      next: (result) => {
        this.response.set(result);
        this.loading.set(false);
      },
      error: (error) => {
        console.error('Error calculating EMI:', error);
        this.errorMessage.set(
          'Er is iets fout gegaan.'
        );
        this.loading.set(false);
      }
    });
  }
}