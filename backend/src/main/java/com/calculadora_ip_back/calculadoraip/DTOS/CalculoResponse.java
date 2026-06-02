package com.calculadora_ip_back.calculadoraip.DTOS;

public record CalculoResponse(
        String enderecoIp,
        String mascaraSubrede,
        String prefixoCidr,
        String enderecoRede,
        String enderecoBroadcast,
        String primeiroIpValido,
        String ultimoIpValido,
        long quantidadeHosts,
        String classeIp
) {
}
