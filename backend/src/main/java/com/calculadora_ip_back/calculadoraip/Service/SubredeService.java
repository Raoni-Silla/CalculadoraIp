package com.calculadora_ip_back.calculadoraip.Service;

import com.calculadora_ip_back.calculadoraip.DTOS.CalculoRequest;
import com.calculadora_ip_back.calculadoraip.DTOS.CalculoResponse;
import org.springframework.stereotype.Service;

@Service

/**
 * Serviço responsável pela execução da lógica de cálculo de sub-redes IPv4.
 * Utiliza operações de deslocamento de bits (bitwise) em valores de 32 bits para
 * garantir alta performance e precisão matemática, evitando a manipulação ineficiente de strings.
 */
public class SubredeService {

    /**
     * Processa os dados de entrada (IP e Máscara) e calcula todas as propriedades da sub-rede.
     * * O cálculo é feito aplicando operadores lógicos AND (&), OR (|) e NOT (~)
     * sobre a representação binária dos endereços.
     *
     * @param request Objeto DTO imutável contendo o endereço IP e a Máscara de sub-rede informados pelo usuário.
     * @return CalculoResponse Objeto DTO contendo o IP, máscara, prefixo CIDR, rede, broadcast, range válido, quantidade de hosts e classe.
     */
    public CalculoResponse calcular(CalculoRequest request) {
        // Nos records, o acesso é feito pelo próprio nome da propriedade
        String ipStr = request.ip();
        String maskStr = request.mascara();

        long ip = ipToLong(ipStr);
        long mask = ipToLong(maskStr);

        int cidr = Long.bitCount(mask);
        long rede = ip & mask;
        long wildcard = ~mask & 0xFFFFFFFFL;
        long broadcast = rede | wildcard;

        long qtdHosts = cidr >= 31 ? 0 : (wildcard - 1);

        String primeiroIp = (qtdHosts > 0) ? longToIp(rede + 1) : "N/A";
        String ultimoIp = (qtdHosts > 0) ? longToIp(broadcast - 1) : "N/A";

        // Retornando a instância imutável do record
        return new CalculoResponse(
                ipStr,
                maskStr,
                "/" + cidr,
                longToIp(rede),
                longToIp(broadcast),
                primeiroIp,
                ultimoIp,
                qtdHosts,
                descobrirClasse(ipStr)
        );
    }

    /**
     * Converte um endereço IP no formato String (ex: "192.168.1.1") para um número inteiro longo de 32 bits.
     * * O método divide os quatro octetos e utiliza o operador de deslocamento à esquerda (<<)
     * combinado com o operador OR lógico (|) para agrupar os bits em uma única variável numérica.
     *
     * @param ipAddress O endereço IP em formato de string.
     * @return A representação numérica de 32 bits do endereço IP.
     */
    private long ipToLong(String ipAddress) {
        String[] octetos = ipAddress.split("\\.");
        long resultado = 0;
        for (int i = 0; i < 4; i++) {
            resultado |= (Long.parseLong(octetos[i]) << (24 - (8 * i)));
        }
        return resultado;
    }

    /**
     * Converte um número longo de 32 bits de volta para o formato padrão de endereço IP (String).
     * * Utiliza o operador de deslocamento à direita (>>) e uma máscara AND (0xFF) para extrair
     * sequencialmente cada bloco de 8 bits (octeto), separando-os por pontos.
     *
     * @param ip O valor numérico correspondente ao endereço IP ou Máscara.
     * @return O endereço formatado como string, no padrão "X.X.X.X".
     */
    private String longToIp(long ip) {
        return ((ip >> 24) & 0xFF) + "." +
                ((ip >> 16) & 0xFF) + "." +
                ((ip >> 8) & 0xFF) + "." +
                (ip & 0xFF);
    }

    /**
     * Avalia o primeiro octeto do endereço IP para determinar a qual classe (A, B, C, D ou E) a rede pertence.
     * * As faixas de endereçamento seguem a definição tradicional da arquitetura de classes (classful network).
     *
     * @param ip O endereço IP em formato de string.
     * @return Uma string contendo a identificação da Classe correspondente (ex: "Classe C").
     */
    private String descobrirClasse(String ip) {
        int primeiroOcteto = Integer.parseInt(ip.split("\\.")[0]);
        if (primeiroOcteto >= 1 && primeiroOcteto <= 126) return "Classe A";
        if (primeiroOcteto == 127) return "Loopback";
        if (primeiroOcteto >= 128 && primeiroOcteto <= 191) return "Classe B";
        if (primeiroOcteto >= 192 && primeiroOcteto <= 223) return "Classe C";
        if (primeiroOcteto >= 224 && primeiroOcteto <= 239) return "Classe D (Multicast)";
        if (primeiroOcteto >= 240 && primeiroOcteto <= 255) return "Classe E (Experimental)";
        return "Indefinida";
    }
}
