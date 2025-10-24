
# OrderStatePatternProject

Projeto Java que demonstra o uso do **Padrão State** em um sistema de gestão de pedidos online.

## Estrutura
```
OrderStatePatternProject/
├── src/
│   └── orderstate/
│       ├── Order.java
│       ├── OrderState.java
│       ├── NovoState.java
│       ├── PagoState.java
│       ├── EnviadoState.java
│       ├── EntregueState.java
│       ├── CanceladoState.java
│       └── Main.java
└── README.md
```

## Como compilar e executar
1. Acesse a pasta `src`:
   ```bash
   cd src
   ```
2. Compile o projeto:
   ```bash
   javac orderstate/*.java
   ```
3. Execute o programa:
   ```bash
   java orderstate.Main
   ```
