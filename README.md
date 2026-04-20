# 👥 Gestão de Funcionários

Projeto Java desenvolvido como teste prático. O sistema realiza o gerenciamento de funcionários de uma indústria, aplicando conceitos de Orientação a Objetos, Collections, Streams e formatação de dados.

---

## 🗂️ Estrutura do Projeto

```
src/br/testepratico/
├── modelos/
│   ├── Pessoa.java        # Classe base com nome e data de nascimento
│   └── Funcionario.java   # Estende Pessoa, adiciona salário e função
└── principal/
    └── Main.java          # Classe principal com todas as operações
```

---

## ✅ Funcionalidades

- **Inserção** de funcionários com nome, data de nascimento, salário e função
- **Remoção** de funcionário pelo nome
- **Listagem** completa com data formatada (`dd/MM/yyyy`) e salário no padrão brasileiro (`1.000,00`)
- **Aumento salarial** de 10% para todos os funcionários
- **Agrupamento** por função utilizando `Map`
- **Aniversariantes** filtrados por mês
- **Funcionário mais velho** com nome e idade calculada
- **Ordenação** alfabética pelo nome
- **Total** de salários da empresa
- **Equivalência salarial** em salários mínimos (R$ 1.212,00)

---

## 🛠️ Tecnologias Utilizadas

- Java 8+
- `LocalDate` e `DateTimeFormatter` para datas
- `BigDecimal` para precisão em valores monetários
- `Stream API` e `Collectors` para operações funcionais
- `NumberFormat` com `Locale pt-BR` para formatação de valores
- `Collections` e `Map` para agrupamento de dados

---

## ▶️ Como Executar

1. Clone o repositório:
```bash
git clone https://github.com/gustavogaldinojj/teste-gestao-funcionarios.git
```

2. Abra o projeto na sua IDE (IntelliJ IDEA, Eclipse ou NetBeans)

3. Execute a classe `Main.java` localizada em `src/br/testepratico/principal/`

> Não há dependências externas. Apenas Java 8 ou superior é necessário.

---

## 👨‍💻 Autor

**Gustavo Alves**  
[github.com/gustavogaldinojj](https://github.com/gustavogaldinojj)
