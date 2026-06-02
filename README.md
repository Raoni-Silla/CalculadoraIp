# Calculadora de Sub-rede IPv4 🌐

Aplicação full-stack desenvolvida para a disciplina de [Redes de Computadores], com o objetivo de calcular parâmetros de sub-redes a partir de um endereço IP e máscara.

## 🛠️ Tecnologias Utilizadas
* **Back-end:** Java 17, Spring Boot 3
* **Front-end:** Angular 19 (Standalone Components)
* **Design:** Tema personalizado inspirado no ctOS (Watch Dogs) / Cyberpunk.

---

## 🤖 Uso Consciente de Inteligência Artificial

Para auxiliar no desenvolvimento deste projeto, foi utilizada a IA **Gemini**. O uso seguiu as diretrizes da disciplina, focando no aprendizado e na produtividade.

**Prompts principais utilizados:**
1. *"Como configurar o Angular 19 e o Node 20 paralelamente a uma versão legada usando NVM no Windows 11?"*
2. *"Gere o cálculo de sub-redes em Java utilizando operações bit a bit (bitwise) para evitar manipulação de strings."*
3. *"Como refatorar classes DTO no Spring Boot para utilizar os 'records' do Java?"*

**Ajustes manuais realizados no código da IA:**
* Adaptação do estilo visual (CSS) sugerido pela IA para um tema tático escuro, exigindo a inclusão de regras globais de remoção de bordas nativas do navegador.
* Configuração manual das políticas de CORS (`@CrossOrigin("*")`) para permitir a comunicação entre a porta 4200 (Angular) e 8080 (Spring Boot).
* Implementação de testes unitários automatizados com JUnit para validar a lógica matemática.

---

## ⚙️ Explicação do Funcionamento (Lógica Matemática)

A aplicação não utiliza manipulação ou separação de strings para descobrir as redes, pois isso seria ineficiente. Toda a matemática ocorre no back-end (classe `SubredeService`), utilizando **operações bitwise** (deslocamento de bits).

1. O IP e a Máscara são convertidos para números inteiros de 32 bits (`long` no Java) através de *shifts* (`<<`).
2. **Endereço da Rede:** É calculado fazendo um **AND Lógico (`&`)** entre os bits do IP e da Máscara.
3. **Endereço de Broadcast:** Aplicamos um **NOT (`~`)** na Máscara para encontrar a "máscara curinga" (wildcard) e, em seguida, um **OR Lógico (`|`)** com o endereço da rede.
4. **Prefixo CIDR:** Calculado de forma otimizada com `Long.bitCount()`, que conta os bits '1' ligados na máscara.
5. **Hosts Disponíveis:** Encontrado subtraindo 1 da máscara curinga, sem necessidade de funções de potência complexas.

Todo o código Java possui documentação Javadoc detalhando cada método.

---

## 🧪 Testes Realizados

Abaixo estão os testes realizados com diferentes faixas de IP e Máscaras para garantir a precisão dos cálculos. A aplicação também conta com validação JUnit no back-end.

### Teste 1: Rede Classe C padrão (/24)
* **Entrada:** IP `192.168.1.50` | Máscara `255.255.255.0`
* **Resultado Esperado:** Rede `.0`, Broadcast `.255`, 254 hosts.
![Teste Classe C](./docs/teste1.png.png)
*(Coloque a imagem do seu print na pasta docs)*

### Teste 2: Rede com sub-divisão (/26)
* **Entrada:** IP `10.0.0.75` | Máscara `255.255.255.192`
* **Resultado Esperado:** Rede `10.0.0.64`, Broadcast `10.0.0.127`, 62 hosts.
![Teste Sub-rede](./docs/teste2.png.png)
*(Coloque a imagem do seu print na pasta docs)*

---

## 🚀 Como executar o projeto

**Back-end (Spring Boot):**
1. Abra o projeto na IDE de sua preferência.
2. Certifique-se de estar utilizando o Java 17.
3. Execute a classe principal `RedeApiApplication`. A API rodará na porta `8080`.

**Front-end (Angular 19):**
1. Acesse a pasta do front-end no terminal.
2. Execute `npm install` para instalar as dependências.
3. Execute `ng serve` e acesse `http://localhost:4200` no navegador.
