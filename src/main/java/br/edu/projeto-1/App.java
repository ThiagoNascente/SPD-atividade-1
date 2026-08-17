package br.edu.projeto1;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Database db = new Database("data.db");

        StudentRepository studentRepository =
                new StudentRepository(db);

        FuncionarioRepository funcionarioRepository =
                new FuncionarioRepository(db);

        boolean running = true;

        limparConsole();
        while (running) {

            System.out.println("\n========== MENU ==========");
            System.out.println("0. Sair");

            System.out.println("\n--- ESTUDANTES ---");
            System.out.println("1. Adicionar estudante");
            System.out.println("2. Listar estudantes");

            System.out.println("\n--- FUNCIONÁRIOS ---");
            System.out.println("3. Cadastrar funcionário");
            System.out.println("4. Listar funcionários");
            System.out.println("5. Buscar funcionário por ID");
            System.out.println("6. Atualizar funcionário");
            System.out.println("7. Excluir funcionário");

            System.out.print("\nEscolha uma opção: ");

            String input = scanner.nextLine();

            try {

                int option = Integer.parseInt(input.trim());

                switch (option) {

                    case 0: {

                        System.out.println("Saindo do sistema...");
                        running = false;
                        break;
                    }

                    // =========================
                    // ESTUDANTES
                    // =========================

                    case 1: {
                        limparConsole();
                        System.out.println(
                                "\n-- Cadastrar Estudante --"
                        );

                        System.out.print("Nome completo: ");
                        String name = scanner.nextLine();

                        System.out.print("Matrícula (número): ");
                        int registration =
                                Integer.parseInt(
                                        scanner.nextLine()
                                );

                        System.out.print(
                                "Data de Nascimento (dd/MM/yyyy): "
                        );

                        String birthdayStr =
                                scanner.nextLine();

                        Student newStudent =
                                new Student(
                                        name,
                                        registration,
                                        birthdayStr
                                );

                        studentRepository.create(newStudent);
                        
                        limparConsole();

                        System.out.println(
                                "Estudante cadastrado com sucesso!"
                        );

                        break;
                    }

                    case 2: {
                        limparConsole();
                        System.out.println(
                                "\n-- Lista de Estudantes --"
                        );

                        for (Student student :
                                studentRepository.loadAll()) {

                            System.out.println(student);
                        }

                        break;
                    }

                    // =========================
                    // FUNCIONÁRIOS
                    // =========================

                    // CREATE
                    case 3: {
                        limparConsole();
                        System.out.println(
                                "\n-- Cadastrar Funcionário --"
                        );

                        System.out.print("Nome: ");
                        String nome = scanner.nextLine();

                        System.out.print(
                                "Data de admissão (dd/MM/yyyy): "
                        );
                        String dataAdmissao =
                                scanner.nextLine();

                        System.out.print("Salário: R$ ");
                        double salario =
                                Double.parseDouble(
                                        scanner.nextLine()
                                                .replace(",", ".")
                                );

                        Funcionario funcionario =
                                new Funcionario(
                                        nome,
                                        dataAdmissao,
                                        salario
                                );

                        limparConsole();

                        funcionarioRepository.create(funcionario);

                        System.out.println(
                                "Funcionário cadastrado com sucesso!"
                        );

                        System.out.println(funcionario);

                        break;
                    }

                    // RETRIEVE - TODOS
                    case 4: {
                        limparConsole();
                        System.out.println(
                                "\n-- Lista de Funcionários --"
                        );

                        for (Funcionario funcionario :
                                funcionarioRepository.loadAll()) {

                            System.out.println(funcionario);
                        }

                        break;
                    }

                    // RETRIEVE - POR ID
                    case 5: {
                        limparConsole();
                        System.out.println(
                                "\n-- Buscar Funcionário --"
                        );

                        System.out.print("ID: ");

                        int id =
                                Integer.parseInt(
                                        scanner.nextLine()
                                );

                        Funcionario funcionario =
                                funcionarioRepository
                                        .loadFromId(id);

                        limparConsole();
                        if (funcionario != null) {

                            System.out.println(
                                    "Funcionário encontrado:"
                            );

                            System.out.println(funcionario);

                        } else {

                            System.out.println(
                                    "Funcionário não encontrado."
                            );
                        }

                        break;
                    }

                    // UPDATE
                    case 6: {
                        limparConsole();
                        System.out.println(
                                "\n-- Atualizar Funcionário --"
                        );

                        System.out.print(
                                "ID do funcionário: "
                        );

                        int id =
                                Integer.parseInt(
                                        scanner.nextLine()
                                );

                        Funcionario funcionario =
                                funcionarioRepository
                                        .loadFromId(id);

                        if (funcionario == null) {
                            System.out.println(
                                    "Funcionário não encontrado."
                            );
                            break;
                        }

                        System.out.println(
                                "Dados atuais:"
                        );

                        System.out.println(funcionario);

                        System.out.print("Novo nome: ");
                        String novoNome =
                                scanner.nextLine();

                        System.out.print(
                                "Nova data de admissão (dd/MM/yyyy): "
                        );
                        String novaData =
                                scanner.nextLine();

                        System.out.print(
                                "Novo salário: R$ "
                        );

                        double novoSalario =
                                Double.parseDouble(
                                        scanner.nextLine()
                                                .replace(",", ".")
                                );

                        funcionario.setNome(novoNome);
                        funcionario.setDataAdmissao(novaData);
                        funcionario.setSalario(novoSalario);

                        funcionarioRepository.update(funcionario);

                        limparConsole();

                        System.out.println(
                                "Funcionário atualizado com sucesso!"
                        );

                        System.out.println(funcionario);

                        break;
                    }

                    // DELETE
                    case 7: {
                        limparConsole();
                        System.out.println(
                                "\n-- Excluir Funcionário --"
                        );

                        System.out.print(
                                "ID do funcionário: "
                        );

                        int id =
                                Integer.parseInt(
                                        scanner.nextLine()
                                );

                        Funcionario funcionario =
                                funcionarioRepository
                                        .loadFromId(id);

                        limparConsole();
                        if (funcionario == null) {

                            System.out.println(
                                    "Funcionário não encontrado."
                            );

                            break;
                        }

                        System.out.println(
                                "Funcionário encontrado:"
                        );

                        System.out.println(funcionario);

                        funcionarioRepository.delete(funcionario);

                        System.out.println(
                                "Funcionário excluído com sucesso!"
                        );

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
                limparConsole();
                System.out.println(
                        "Erro: Digite um valor numérico válido!"
                );

            } catch (Exception e) {
                limparConsole();
                System.out.println(
                        "Erro ao processar operação: "
                                + e.getMessage()
                );
            }
        }

        db.close();
        scanner.close();
    }

    //Uma função para apagar o console entre intereções
    public static void limparConsole() {
    try {
        String os = System.getProperty("os.name");
        if (os.contains("Windows")) {
            new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        } else {
            System.out.print("\033[H\033[2J");
            System.out.flush();
        }
    } catch (Exception e) {
        System.out.println(
            "De alguma maneira, o comando para limpar o terminal não funcinou!\n" +
            "Observar a função limparConsole, em busca de problemas.\n"
        );
    }
}

}