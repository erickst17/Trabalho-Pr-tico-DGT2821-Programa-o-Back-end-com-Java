Procedimento 2
package CadastroPOO;

import java.io.IOException;
import java.util.Scanner;

import model.PessoaFisica;
import model.PessoaFisicaRepo;
import model.PessoaJuridica;
import model.PessoaJuridicaRepo;

public class CadastroPOO {

    private static final Scanner sc = new Scanner(System.in);

    private static final PessoaFisicaRepo repoFisica = new PessoaFisicaRepo();
    private static final PessoaJuridicaRepo repoJuridica = new PessoaJuridicaRepo();

    public static void main(String[] args) {

        try (sc) {
            int opcao;
            
            do {
                exibirMenu();
                opcao = lerInteiro("Escolha uma opção: ");
                
                switch (opcao) {
                    case 1 -> incluir();
                    case 2 -> alterar();
                    case 3 -> excluir();
                    case 4 -> obterPorId();
                    case 5 -> obterTodos();
                    case 6 -> salvar();
                    case 7 -> recuperar();
                    case 0 -> System.out.println("Sistema finalizado.");
                    default -> System.out.println("Opção inválida.");
                }
                
            } while (opcao != 0);
        }
    }

    private static void exibirMenu() {
        System.out.println("\n==============================");
        System.out.println(" CADASTRO DE PESSOAS");
        System.out.println("==============================");
        System.out.println("1 - Incluir");
        System.out.println("2 - Alterar");
        System.out.println("3 - Excluir");
        System.out.println("4 - Exibir pelo ID");
        System.out.println("5 - Exibir todos");
        System.out.println("6 - Salvar dados");
        System.out.println("7 - Recuperar dados");
        System.out.println("0 - Sair");
        System.out.println("==============================");
    }

    private static int escolherTipo() {
        System.out.println("\nTipo de pessoa:");
        System.out.println("1 - Pessoa Física");
        System.out.println("2 - Pessoa Jurídica");
        return lerInteiro("Escolha o tipo: ");
    }

    private static void incluir() {
        int tipo = escolherTipo();

        int id = lerInteiro("ID: ");
        String nome = lerTexto("Nome: ");

        switch (tipo) {
            case 1 -> {
                String cpf = lerTexto("CPF: ");
                int idade = lerInteiro("Idade: ");
                PessoaFisica pf = new PessoaFisica(id, nome, cpf, idade);
                repoFisica.inserir(pf);
                System.out.println("Pessoa física incluída com sucesso.");
            }
            case 2 -> {
                String cnpj = lerTexto("CNPJ: ");
                PessoaJuridica pj = new PessoaJuridica(id, nome, cnpj);
                repoJuridica.inserir(pj);
                System.out.println("Pessoa jurídica incluída com sucesso.");
            }
            default -> System.out.println("Tipo inválido.");
        }
    }

    private static void alterar() {
        int tipo = escolherTipo();
        int id = lerInteiro("Informe o ID para alteração: ");

        switch (tipo) {
            case 1 ->                 {
                    PessoaFisica pfAtual = repoFisica.obter(id);
                    if (pfAtual == null) {
                        System.out.println("Pessoa física não encontrada.");
                        return;
                    }       System.out.println("\nDados atuais:");
                    pfAtual.exibir();
                    String nome = lerTexto("Novo nome: ");
                    String cpf = lerTexto("Novo CPF: ");
                    int idade = lerInteiro("Nova idade: ");
                    PessoaFisica pfNova = new PessoaFisica(id, nome, cpf, idade);
                    repoFisica.alterar(pfNova);
                    System.out.println("Pessoa física alterada com sucesso.");
                }
            case 2 ->                 {
                    PessoaJuridica pjAtual = repoJuridica.obter(id);
                    if (pjAtual == null) {
                        System.out.println("Pessoa jurídica não encontrada.");
                        return;
                    }       System.out.println("\nDados atuais:");
                    pjAtual.exibir();
                    String nome = lerTexto("Novo nome: ");
                    String cnpj = lerTexto("Novo CNPJ: ");
                    PessoaJuridica pjNova = new PessoaJuridica(id, nome, cnpj);
                    repoJuridica.alterar(pjNova);
                    System.out.println("Pessoa jurídica alterada com sucesso.");
                }
            default -> System.out.println("Tipo inválido.");
        }
    }

    private static void excluir() {
        int tipo = escolherTipo();
        int id = lerInteiro("Informe o ID para exclusão: ");

        switch (tipo) {
            case 1 -> {
                repoFisica.excluir(id);
                System.out.println("Pessoa física excluída, caso existisse no repositório.");
            }
            case 2 -> {
                repoJuridica.excluir(id);
                System.out.println("Pessoa jurídica excluída, caso existisse no repositório.");
            }
            default -> System.out.println("Tipo inválido.");
        }
    }

    private static void obterPorId() {
        int tipo = escolherTipo();
        int id = lerInteiro("Informe o ID para consulta: ");

        switch (tipo) {
            case 1 -> {
                PessoaFisica pf = repoFisica.obter(id);
                if (pf != null) {
                    pf.exibir();
                } else {
                    System.out.println("Pessoa física não encontrada.");
                }
            }
            case 2 -> {
                PessoaJuridica pj = repoJuridica.obter(id);
                if (pj != null) {
                    pj.exibir();
                } else {
                    System.out.println("Pessoa jurídica não encontrada.");
                }
            }
            default -> System.out.println("Tipo inválido.");
        }
    }

    private static void obterTodos() {
        int tipo = escolherTipo();

        switch (tipo) {
            case 1 -> {
                System.out.println("\nPESSOAS FÍSICAS CADASTRADAS");
                for (PessoaFisica pf : repoFisica.obterTodos()) {
                    pf.exibir();
                    System.out.println("---------------------------");
                }
            }
            case 2 -> {
                System.out.println("\nPESSOAS JURÍDICAS CADASTRADAS");
                for (PessoaJuridica pj : repoJuridica.obterTodos()) {
                    pj.exibir();
                    System.out.println("---------------------------");
                }
            }
            default -> System.out.println("Tipo inválido.");
        }
    }

    private static void salvar() {
        String prefixo = lerTexto("Informe o prefixo dos arquivos: ");

        try {
            repoFisica.persistir(prefixo + ".fisica.bin");
            repoJuridica.persistir(prefixo + ".juridica.bin");

            System.out.println("Dados salvos com sucesso.");

        } catch (IOException e) {
            System.out.println("Erro ao salvar os dados: " + e.getMessage());
        }
    }

    private static void recuperar() {
        String prefixo = lerTexto("Informe o prefixo dos arquivos: ");

        try {
            repoFisica.recuperar(prefixo + ".fisica.bin");
            repoJuridica.recuperar(prefixo + ".juridica.bin");

            System.out.println("Dados recuperados com sucesso.");

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Erro ao recuperar os dados: " + e.getMessage());
        }
    }

    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return sc.nextLine();
    }

    private static int lerInteiro(String mensagem) {
        System.out.print(mensagem);
        int valor = sc.nextInt();
        sc.nextLine();
        return valor;
    }
}
