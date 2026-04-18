# 🏧 Caixa Eletrônico (TDD & Mockito)

**Desenvolvedores:** Misael Francisco Pardo, Caio Samuel do Espirito Santo Montes e Luís Eduardo Aguiar.

Este projeto é uma simulação de um sistema de Caixa Eletrônico desenvolvido em Java 23. O foco central foi a aplicação da metodologia **TDD (Test-Driven Development)** e o uso de **Mocks** para garantir o isolamento da lógica de negócio.

## 📋 Regras de Negócio
O sistema recebe um valor inteiro e calcula a entrega das cédulas priorizando a **menor quantidade de notas possível**.

* **Notas disponíveis:** R$ 100, R$ 50, R$ 20 e R$ 10.
* **Validações:**
    * Não é permitido sacar valores negativos ou zerados.
    * O sistema rejeita valores que não sejam múltiplos das notas disponíveis (ex: R$ 35).
* **Dependências:** O sistema utiliza a interface `ImpressoraResultado` para emissão de recibos, injetada via construtor.

## 🛠️ Tecnologias Utilizadas
* **Java 23**
* **Maven** (Gerenciador de dependências e build)
* **JUnit 5** (Framework de testes unitários)
* **Mockito** (Isolamento de dependências/Mocks)

## 🧪 Estratégia de Testes (Padrão AAA)
A suíte de testes utiliza o padrão **Arrange, Act e Assert** para validar 100% das regras:
* **Caminho Feliz:** Saques de R$ 380, R$ 120, R$ 110 e R$ 30.
* **Tratamento de Erros:** Validação de `IllegalArgumentException` para valores inválidos (R$ 35, zero ou negativos).
* **Isolamento:** Uso do Mockito para verificar se a impressora é chamada corretamente e garantir que o sistema é resiliente mesmo se a impressora for `null`.

## 🚀 Como executar o projeto

### Pré-requisitos
* **Java JDK 23** ou superior.
* **Apache Maven** instalado e configurado no PATH do sistema.

1. **Clone:** `git clone https://github.com/MisaelPardo/caixa-eletronico-tdd.git`
2. **Entrar na pasta:** `cd caixa-eletronico-tdd`
3. **Testar:** `mvn clean test`
