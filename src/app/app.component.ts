import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterOutlet } from '@angular/router';
import { CalculadroaService, CalculoRequest, CalculoResponse } from './service/calculadroa.service';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, CommonModule, FormsModule],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {
  title = 'calculadora-ip';
  request: CalculoRequest = { ip: '', mascara: '' };
  resultado: CalculoResponse | null = null;
  erro: string = '';

  constructor(private calculadoraService: CalculadroaService) {}

  calcular() {
    this.erro = '';
    this.resultado = null;

    if (!this.request.ip || !this.request.mascara) {
      this.erro = 'Por favor, preencha o IP e a Máscara.';
      return;
    }

    this.calculadoraService.calcularRede(this.request).subscribe({
      next: (res) => {
        this.resultado = res;
      },
      error: (err) => {
        console.error(err);
        this.erro = 'Erro ao calcular. Verifique se o servidor Spring está rodando e se os dados são válidos.';
      }
    });
  }
}
