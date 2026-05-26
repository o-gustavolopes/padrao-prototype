package com.example.prototype;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        PrototypeRegistry<Employee> registry = new PrototypeRegistry<>();

        Address hqAddress = new Address("Rua Halfeld, 123", "Juiz de Fora", "Brasil");

        registry.register("junior-dev",
                new Employee("Funcionário Júnior", "Dev Júnior", 4500,
                        hqAddress.cloneDeep(),
                        Arrays.asList("Java", "Git")));

        registry.register("senior-dev",
                new Employee("Funcionário Sênior", "Dev Sênior", 12000,
                        hqAddress.cloneDeep(),
                        Arrays.asList("Java", "Git", "Arquitetura", "Code Review")));

        registry.register("manager",
                new Employee("Gerente Padrão", "Gerente de Engenharia", 18000,
                        hqAddress.cloneDeep(),
                        Arrays.asList("Liderança", "Planejamento", "1:1")));

        System.out.println("=== Protótipos registrados: " + registry.keys());

        Employee ana   = registry.get("senior-dev");
        Employee bruno = registry.get("senior-dev");

        ana.setName("Ana Silva");
        ana.addSkill("Kubernetes");
        ana.getAddress().setStreet("Av. Rio Branco, 500");

        bruno.setName("Bruno Costa");
        bruno.addSkill("PostgreSQL");

        System.out.println();
        System.out.println("Ana   -> " + ana);
        System.out.println("Bruno -> " + bruno);

        Employee proto = registry.get("senior-dev");
        System.out.println();
        System.out.println("Protótipo original (intacto): " + proto);

        System.out.println();
        System.out.println("Skills da Ana incluem Kubernetes?  " + ana.getSkills().contains("Kubernetes"));
        System.out.println("Skills do Bruno incluem Kubernetes? " + bruno.getSkills().contains("Kubernetes"));

        System.out.println();
        System.out.println("=== Comparando clone raso e profundo ===");
        Employee original = registry.get("junior-dev");
        Employee shallow  = original.cloneShallow();
        Employee deep     = original.cloneDeep();

        shallow.getAddress().setCity("CIDADE-MODIFICADA-VIA-SHALLOW");
        System.out.println("Após mudar a cidade via clone RASO:");
        System.out.println("  cidade do original = " + original.getAddress().getCity()
                + "  (foi afetada - referência compartilhada)");
        System.out.println("  cidade do shallow  = " + shallow.getAddress().getCity());
        System.out.println("  cidade do deep     = " + deep.getAddress().getCity()
                + " (intacta - referência independente)");
    }
}
