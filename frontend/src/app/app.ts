
import { Component, inject } from '@angular/core';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { RouterOutlet } from '@angular/router';
import { LoanService } from './services/loan-service';

@Component({
  imports: [RouterOutlet, ReactiveFormsModule],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App {
  loanService = inject(LoanService);

  loanForm: FormGroup;
  response = "";

  constructor(private formBuilder: FormBuilder) {
    this.loanForm = this.formBuilder.group({
      loan: [null, [
        Validators.required,
        Validators.min(Number.MIN_VALUE)
      ]],
      yearlyInterestRate: [null, [
        Validators.required,
        Validators.min(Number.MIN_VALUE),
        Validators.max(100)
      ]],
      loanTermInYears: [null, [
        Validators.required,
        Validators.min(Number.MIN_VALUE),
        Validators.max(30)
      ]]
    });
  }

  onSubmit(): void {
    if (this.loanForm.invalid) {
      this.loanForm.markAllAsTouched();
      return;
    }

    this.loanService.calculateEmi(this.loanForm.value);
  }
}
