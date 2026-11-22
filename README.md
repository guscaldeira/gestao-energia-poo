#  Sistema de Gestão de Consumo de Energia
 
Sistema de terminal em **Java** para registrar as unidades consumidoras de uma concessionária de energia elétrica e calcular o faturamento total estimado do mês. Projeto desenvolvido para a disciplina de **Programação Orientada a Objetos (POO)**, aplicando **herança**, **polimorfismo**, **abstração** e **encapsulamento**.
 
## Sobre o projeto
 
As instalações atendidas são divididas em duas categorias, cada uma com tarifa e regra próprias para o cálculo da fatura:
 
| Categoria | Cálculo do valor final |
|-----------|------------------------|
| **Residencial** | `consumoKwh × 0,80` (com tarifa social: `× 0,70`, ou seja, 30% de desconto) |
| **Comercial** | `(consumoKwh × 1,10) + taxaDemanda` |
 
##  Arquitetura
 
```
UnidadeConsumidora (abstrata)
├── UnidadeResidencial
└── UnidadeComercial
 
GerenciadorEnergia  →  guarda List<UnidadeConsumidora>
Main                →  menu interativo no terminal
```
 
| Classe | Responsabilidade |
|--------|------------------|
| `UnidadeConsumidora` | Superclasse abstrata com `codigo`, `titular` e `consumoKwh`. Valida que o consumo não seja negativo e declara `calcularValorFinal()` como método abstrato. |
| `UnidadeResidencial` | Adiciona o atributo `tarifaSocial` e sobrescreve `calcularValorFinal()` e `toString()`. |
| `UnidadeComercial` | Adiciona o atributo `taxaDemanda` e sobrescreve `calcularValorFinal()` e `toString()`. |
| `GerenciadorEnergia` | Armazena as unidades e oferece `adicionar`, `listarTodos`, `buscarPorCodigo` e `calcularTotalGeral`. |
| `Main` | Menu em laço `do-while` com leitura de dados via `Scanner`. |
 
### Conceitos de POO aplicados
 
- **Abstração:** `UnidadeConsumidora` não pode ser instanciada diretamente.
- **Herança:** as duas subclasses reaproveitam os atributos e métodos da superclasse via `super(...)`.
- **Polimorfismo:** `calcularTotalGeral()` apenas chama `calcularValorFinal()` de cada objeto, **sem** `instanceof`, `getClass()` ou cast. Cada unidade calcula o próprio valor.
- **Encapsulamento:** atributos privados, acesso por getters e setters, e validação no `setConsumoKwh`.
##  Menu
 
```
===== GESTÃO DE CONSUMO DE ENERGIA =====
[1] Cadastrar Unidade Residencial
[2] Cadastrar Unidade Comercial
[3] Listar Todas as Unidades Consumidoras
[4] Buscar Unidade por Código
[5] Calcular Faturamento Total de Energia
[9] Carregar Dados de Teste
[0] Sair
```
 
A opção **[9]** cadastra automaticamente 2 unidades residenciais e 2 comerciais para facilitar os testes:
 
| Código | Titular | Tipo | Consumo (kWh) | Detalhe | Valor final |
|--------|---------|------|---------------|---------|-------------|
| R001 | Maria Silva | Residencial | 150 | Tarifa social | R$ 84,00 |
| R002 | João Santos | Residencial | 300 | Sem tarifa social | R$ 240,00 |
| C001 | Padaria Bom Pão | Comercial | 800 | Taxa de demanda R$ 120,00 | R$ 1.000,00 |
| C002 | Loja Central | Comercial | 1200 | Taxa de demanda R$ 250,00 | R$ 1.570,00 |
 
Com esses dados, o faturamento total estimado (opção **[5]**) é de **R$ 2.894,00**.
 
##  Como executar
 
**Pré-requisito:** JDK 8 ou superior instalado.
 
```bash
# 1. Clone o repositório
git clone https://github.com/guscaldeira/gestao-energia-poo
cd gestao-energia-poo
 
# 2. Compile
javac src/*.java -d out
 
# 3. Execute
java -cp out Main
```
 
##  Estrutura do repositório
 
```
.
├── src/
│   ├── UnidadeConsumidora.java
│   ├── UnidadeResidencial.java
│   ├── UnidadeComercial.java
│   ├── GerenciadorEnergia.java
│   └── Main.java
├── .gitignore
└── README.md
```
 
##  Equipe
 
| Integrante | Responsabilidade |
|------------|------------------|
| Gustavo Caldeira | Superclasse `UnidadeConsumidora`, subclasses `UnidadeResidencial` e `UnidadeComercial`, encapsulamento e validação |
| Lara Fernandes | Classe `GerenciadorEnergia` |
| Paulo Gabriel | Classe `Main` e dados de teste |
 
 
##  Tecnologias
 
- Java
- Git e GitHub
 