package com.calculadora_ip_back.calculadoraip.Controller;

import com.calculadora_ip_back.calculadoraip.DTOS.CalculoRequest;
import com.calculadora_ip_back.calculadoraip.DTOS.CalculoResponse;
import com.calculadora_ip_back.calculadoraip.Service.SubredeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/calculadora")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class RedeController {

    private final SubredeService service;

    @PostMapping(path = "/calcular")
    public ResponseEntity<CalculoResponse> calcularRede(@RequestBody CalculoRequest calculoRequest){
        CalculoResponse resultado = service.calcular(calculoRequest);
        return ResponseEntity.ok(resultado);
    }

}
