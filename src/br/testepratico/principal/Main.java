package br.testepratico.principal;

import br.testepratico.modelos.Funcionario;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    static void main() {
        List<Funcionario> funcionarios = new ArrayList<>();

        funcionarios.add(new Funcionario("Maria",   LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"),  "Operador"));
        funcionarios.add(new Funcionario("João",    LocalDate.of(1990,  5, 12), new BigDecimal("2284.38"),  "Operador"));
        funcionarios.add(new Funcionario("Caio",    LocalDate.of(1961,  5,  2), new BigDecimal("9836.14"),  "Coordenador"));
        funcionarios.add(new Funcionario("Miguel",  LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
        funcionarios.add(new Funcionario("Alice",   LocalDate.of(1995,  1,  5), new BigDecimal("2234.68"),  "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor",  LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"),  "Operador"));
        funcionarios.add(new Funcionario("Arthur",  LocalDate.of(1993,  3, 31), new BigDecimal("4071.84"),  "Contador"));
        funcionarios.add(new Funcionario("Laura",   LocalDate.of(1994,  7,  8), new BigDecimal("3017.45"),  "Gerente"));
        funcionarios.add(new Funcionario("Heloísa", LocalDate.of(2003,  5, 24), new BigDecimal("1606.85"),  "Eletricista"));
        funcionarios.add(new Funcionario("Helena",  LocalDate.of(1996,  9,  2), new BigDecimal("2799.93"),  "Gerente"));

        funcionarios.removeIf(f -> f.getNome().equals("João"));

        DateTimeFormatter formataData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        NumberFormat formatNum = NumberFormat.getInstance(new Locale("pt", "BR"));

        formatNum.setMinimumFractionDigits(2);
        formatNum.setMaximumFractionDigits(2);

        System.out.println("\nTodos os funcionários");
        funcionarios.forEach(f ->
                System.out.printf("Nome: %-10s | Nascimento: %s | Salário: R$ %s | Função: %s%n",
                        f.getNome(),
                        f.getDataDeNascimento().format(formataData),
                        formatNum.format(f.getSalario()),
                        f.getFuncao())
        );


        funcionarios.forEach(f ->
                f.setSalario(f.getSalario().multiply(new BigDecimal("1.10")))
        );
        System.out.println("\nSalários após 10% de aumento");
        funcionarios.forEach(f ->
                System.out.printf("%-10s -> R$ %s%n", f.getNome(), formatNum.format(f.getSalario()))
        );
        //Agrupa os funcionários em um Map onde a chave é a função e o valor é a lista de funcionários daquela função
        Map<String, List<Funcionario>> funcao = funcionarios.stream().collect(Collectors.groupingBy(Funcionario::getFuncao));

        System.out.println("\nFuncionarios agrupados por funcao");
        funcao.forEach((func, lista) -> {
            System.out.println("\n[" + func + "]");
            lista.forEach(f ->
                    System.out.printf("  %-10s | %s | R$ %s%n",
                            f.getNome(),
                            f.getDataDeNascimento().format(formataData),
                            formatNum.format(f.getSalario()))
            );
        });

        // Period.between calcula a diferença entre a data de nascimento e hoje, retornando a idade em anos
        System.out.println("\nFuncionário com maior idade");
        Funcionario maisVelho = funcionarios.stream()
                .min(Comparator.comparing(Funcionario::getDataDeNascimento))
                .orElseThrow();
        int idade = Period.between(maisVelho.getDataDeNascimento(), LocalDate.now()).getYears();
        System.out.printf("Nome: %s | Idade: %d anos%n", maisVelho.getNome(), idade);

        System.out.println("\nFuncionarios ordenados por ordem alfabética");
        funcionarios.stream().sorted(Comparator.comparing(Funcionario::getNome)).forEach(f -> System.out.printf(
                "%-10s | %s | R$ %s | %s%n",
                f.getNome(),
                f.getDataDeNascimento().format(formataData),
                formatNum.format(f.getSalario()),
                f.getFuncao())
            );

        //Soma todos os salários da lista usando reduce, partindo de ZERO e acumulando cada salário
        System.out.println("\nTotal dos salarios");
        BigDecimal totalSalarios = funcionarios.stream().map(Funcionario::getSalario).reduce(BigDecimal.ZERO,
                BigDecimal::add);
        System.out.println("Total: R$ " + formatNum.format(totalSalarios));

        //Divide o salário de cada funcionário pelo salário mínimo (R$1212,00)
        //RoundingMode.HALF_UP arredonda normalmente (ex: 2.455 -> 2.46)
        System.out.println("\nSalario minimo por funcionario");
        BigDecimal salarioMinimo = new BigDecimal("1212.00");
        funcionarios.forEach(f ->{
            BigDecimal qtdSalario = f.getSalario().divide(salarioMinimo, 2, RoundingMode.HALF_UP);
            System.out.printf("%-10s -> %.2f salários mínimos%n",
                    f.getNome(), qtdSalario);
        });
    }
}
