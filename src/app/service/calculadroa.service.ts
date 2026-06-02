import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

export interface CalculoRequest {
  ip: string;
  mascara: string;
}

export interface CalculoResponse {
  enderecoIp: string;
  mascaraSubrede: string;
  prefixoCidr: string;
  enderecoRede: string;
  enderecoBroadcast: string;
  primeiroIpValido: string;
  ultimoIpValido: string;
  quantidadeHosts: number;
  classeIp: string;
}

@Injectable({
  providedIn: 'root'
})
export class CalculadroaService {

  constructor(private http: HttpClient) { }

  private apiUrl = 'http://localhost:8080/api/calculadora/calcular';

  calcularRede(request: CalculoRequest) {
    return this.http.post<CalculoResponse>(this.apiUrl, request);
  }

}
