package br.edu.projeto1;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Database db = new Database("data.db");
        StudentRepository studentRepository = new StudentRepository(db);

        boolean running = true;

        while (running) {

            System.out.println("\n--- MENU ESTUDANTES ---");
            System.out.println("0. Exit");
            System.out.println("1. Add Student");
            System.out.println("2. List Students");
            System.out.print("Escolha uma opção: ");

            String input = scanner.nextLine();

            try {

                int option = Integer.parseInt(input.trim());

                switch (option) {

                    case 0: {
                        System.out.println("Saindo do sistema...");
                        running = false;
                        break;
                    }

                    case 1: {
                        System.out.println("\n-- Cadastrar Estudante --");

                        System.out.print("Nome completo: ");
                        String name = scanner.nextLine();

                        System.out.print("Matrícula (número): ");
                        int registration =
                                Integer.parseInt(scanner.nextLine());

                        System.out.print("Data de Nascimento (dd/MM/yyyy): ");
                        String birthdayStr = scanner.nextLine();

                        Student newStudent =
                                new Student(
                                        name,
                                        registration,
                                        birthdayStr
                                );

                        studentRepository.create(newStudent);

                        System.out.println(
                                "Estudante cadastrado com sucesso!"
                        );

                        break;
                    }

                    case 2: {
                        System.out.println("\n-- Lista de Estudantes --");

                        for (Student student : studentRepository.loadAll()) {
                            System.out.println(student);
                        }

                        break;
                    }

                    default: {
                        System.out.println(
                                "Opção inválida! Tente novamente."
                        );
                        break;
                    }
                }

            } catch (NumberFormatException e) {

                System.out.println(
                        "Erro: Digite um valor numérico válido!"
                );

            } catch (Exception e) {

                System.out.println(
                        "Erro ao processar operação: " + e.getMessage()
                );
            }
        }

        scanner.close();
    }
}