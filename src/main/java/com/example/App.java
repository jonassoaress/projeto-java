package com.example;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.example.model.Funcionario;

// 3. Classe Principal
public class App {
    public static void main(String[] args) {
        // 3.1 Inicializar a lista de funcionários
        List<Funcionario> funcionarios = inicializarFuncionarios();
        // 3.2 Remover o funcionário "João"
        removerFuncionario(funcionarios, "João");
        // 3.3 Imprimir a lista de funcionários
        imprimirFuncionarios(funcionarios);
        // 3.4 Aumentar o salário de todos os funcionários em 10%
        aumentarSalarioFuncionarios(funcionarios, 10);
        // 3.5 Agrupar os funcionários por função
        Map<String, List<Funcionario>> funcionariosPorFuncao = agruparFuncionariosPorFuncao(funcionarios);
        // 3.6 Imprimir os funcionários agrupados por função
        imprimirFuncionariosAgrupadorPorFuncao(funcionariosPorFuncao);
        // 3.7 Imprimir os funcionários que fazem aniversário no mês 10 e 12
        imprimirAniversariantesMesDezEDoze(funcionarios);
        // 3.8 Imprimir o funcionário mais velho, imprimindo apenas nome e idade
        imprimirFuncionarioMaisVelho(funcionarios);
        // 3.9 Imprimir a lista de funcionários por ordem alfabética
        imprimirFuncionariosOrdemAlfabetica(funcionarios);
        // 3.10 Imprimir o total dos salários dos funcionários
        imprimirTotalSalarios(funcionarios);
        // 3.11 Imprimir quantos salários mínimos cada funcionário ganha, considerando o
        // salário mínimo de R$1212.00
        imprimirSalariosMinimos(funcionarios, new BigDecimal("1212.00"));
    }

    private static List<Funcionario> inicializarFuncionarios() {
        List<Funcionario> funcionarios = List.of(
                new Funcionario(
                        "Maria",
                        LocalDate.of(2000, 10, 8),
                        new BigDecimal("2009.4"),
                        "Operador"),
                new Funcionario(
                        "João",
                        LocalDate.of(1990, 5, 12),
                        new BigDecimal("2284.38"),
                        "Operador"),
                new Funcionario(
                        "Caio",
                        LocalDate.of(1961, 5, 2),
                        new BigDecimal("9836.14"),
                        "Coordenador"),
                new Funcionario(
                        "Miguel",
                        LocalDate.of(1988, 10, 14),
                        new BigDecimal("19119.88"),
                        "Diretor"),
                new Funcionario(
                        "Alice",
                        LocalDate.of(1995, 1, 5),
                        new BigDecimal("2234.68"),
                        "Recepcionista"),
                new Funcionario(
                        "Heitor",
                        LocalDate.of(1999, 11, 19),
                        new BigDecimal("1582.72"),
                        "Operador"),
                new Funcionario(
                        "Arthur",
                        LocalDate.of(1993, 3, 31),
                        new BigDecimal("4071.84"),
                        "Contador"),
                new Funcionario(
                        "Laura",
                        LocalDate.of(1994, 7, 8),
                        new BigDecimal("3017.45"),
                        "Gerente"),
                new Funcionario(
                        "Heloisa",
                        LocalDate.of(2003, 5, 24),
                        new BigDecimal("1606.85"),
                        "Eletricista"),
                new Funcionario(
                        "Helena",
                        LocalDate.of(1996, 9, 2),
                        new BigDecimal("2799.93"),
                        "Gerente"));
        return new ArrayList<>(funcionarios);
    }

    private static void removerFuncionario(List<Funcionario> funcionarios, String nome) {
        funcionarios.removeIf(funcionario -> funcionario.getNome().equals(nome));
    }

    private static void imprimirFuncionarios(List<Funcionario> funcionarios) {
        System.out.println("Lista de Funcionarios:");
        funcionarios.forEach(System.out::println);
    }

    private static void aumentarSalarioFuncionarios(List<Funcionario> funcionarios, double percentual) {
        funcionarios.forEach(funcionario -> {
            BigDecimal aumento = funcionario.getSalario()
                    .multiply(BigDecimal.valueOf(percentual / 100));
            funcionario.setSalario(funcionario.getSalario().add(aumento));
        });
    }

    private static Map<String, List<Funcionario>> agruparFuncionariosPorFuncao(List<Funcionario> funcionarios) {
        return funcionarios.stream()
                .collect(Collectors.groupingBy(Funcionario::getFuncao));
    }

    private static void imprimirFuncionariosAgrupadorPorFuncao(Map<String, List<Funcionario>> funcionariosPorFuncao) {
        System.out.println("\nFuncionarios agrupados por funcao:");
        funcionariosPorFuncao.forEach((funcao, listaFuncionarios) -> {
            System.out.println("\nFuncao: " + funcao);
            listaFuncionarios.forEach(funcionario -> System.out.println(funcionario.toString()));
        });
    }

    private static void imprimirAniversariantesMesDezEDoze(List<Funcionario> funcionarios) {
        System.out.println("\nFuncionarios que fazem aniversario no mes 10 e 12:");
        funcionarios.forEach(funcionario -> {
            int mesAniversario = funcionario.getDataNascimento().getMonthValue();
            if (mesAniversario == 10 || mesAniversario == 12) {
                System.out.println(funcionario.toString());
            }
        });
    }

    private static void imprimirFuncionarioMaisVelho(List<Funcionario> funcionarios) {
        Funcionario funcionarioMaisVelho = funcionarios.stream()
                .min(Comparator.comparing(Funcionario::getDataNascimento))
                .orElse(null);
        if (funcionarioMaisVelho != null) {
            System.out.println("\nFuncionario mais velho:");
            System.out.println("Nome: " + funcionarioMaisVelho.getNome() + ", Idade: "
                    + calcularIdade(funcionarioMaisVelho.getDataNascimento()));
        }
    }

    private static void imprimirFuncionariosOrdemAlfabetica(List<Funcionario> funcionarios) {
        System.out.println("\nFuncionarios por ordem alfabetica:");
        funcionarios.stream()
                .sorted(Comparator.comparing(Funcionario::getNome))
                .forEach(System.out::println);
    }

    private static void imprimirTotalSalarios(List<Funcionario> funcionarios) {
        BigDecimal totalSalarios = funcionarios.stream()
                .map(Funcionario::getSalario)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        System.out.println("\nTotal dos salarios: " + totalSalarios);
    }

    private static void imprimirSalariosMinimos(List<Funcionario> funcionarios, BigDecimal salarioMinimo) {
        System.out.println("\nSalarios em salarios minimos:");
        funcionarios.forEach(funcionario -> {
            BigDecimal salariosMinimos = funcionario.getSalario().divide(salarioMinimo, 2, RoundingMode.HALF_UP);
            System.out.println(funcionario.getNome() + " ganha " + salariosMinimos + " salarios minimos.");
        });
    }

    private static int calcularIdade(LocalDate dataNascimento) {
        return Period.between(dataNascimento, LocalDate.now()).getYears();
    }
}
