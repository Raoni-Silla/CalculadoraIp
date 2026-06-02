package com.calculadora_ip_back.calculadoraip.Service;

import com.calculadora_ip_back.calculadoraip.DTOS.CalculoRequest;
import com.calculadora_ip_back.calculadoraip.DTOS.CalculoResponse;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SubredeServiceTest {

    private final SubredeService service = new SubredeService();

    @Test
    void deveCalcularSubRedeClasseC_Corretamente(){
        CalculoRequest request = new CalculoRequest("192.168.1.50", "255.255.255.0");
        CalculoResponse response = service.calcular(request);
        assertEquals("192.168.1.50", response.enderecoIp());
        assertEquals("255.255.255.0", response.mascaraSubrede());
        assertEquals("/24", response.prefixoCidr());
        assertEquals("192.168.1.0", response.enderecoRede());
        assertEquals("192.168.1.255", response.enderecoBroadcast());
        assertEquals("192.168.1.1", response.primeiroIpValido());
        assertEquals("192.168.1.254", response.ultimoIpValido());
        assertEquals(254, response.quantidadeHosts());
        assertEquals("Classe C", response.classeIp());
    }

}
