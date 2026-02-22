import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        var pequenoPrincipe = new Livro
                (1,
                        "Pequeno Principe",
                        "Antoine de Saint-Exupéry",
                        "Editora Agir");

        var harryPotter = new Livro
                (2,
                        "Harry Potter e o Calice de Fogo",
                        "J.K Rowling",
                        "Rocco");

        var percyJackson = new Livro
                (3,
                        "Percy Jackson e o Ladrão de Raios",
                        "Rick Riordan",
                        "Editora Intrínseca");

        Scanner scanner = new Scanner(System.in);

        one:
        {
            for (; ;) {
                System.out.println("-------------");
                System.out.println("Gostaria de fazer o cadastro da nossa biblioteca?");
                String choice = scanner.nextLine().trim().toLowerCase();

                if (choice.equals("nao") || choice.equals("não")) {
                    System.out.println("Saindo do sistema...");
                    break;
                } else if (choice.equals("sim")) {

                    System.out.println("Informe seu email");
                    String email = scanner.nextLine().trim().toLowerCase();

                    System.out.println("Informe sua senha");
                    String password = scanner.nextLine().trim().toLowerCase();

                    System.out.println("Informe seu nome");
                    String nome = scanner.nextLine().trim().toLowerCase();

                    int id = (int) (Math.random() * 1_000_000);

                    Usuario user = new Usuario(id, nome, email, password, "");

                    for (; ;) {

                        System.out.println("-------------");

//                      com 3 aspas simples eu posso fazer a formatação do meu texto da forma que eu quiser
                        System.out.println("""
                                Escolha o que fazer agora %s
                                1. Acessar histórico
                                2. Empréstimo
                                3. Sair
                                """.formatted(user.getNome()));

//                        System.out.println("Escolha o que fazer agora \n" +
//                                "1. Acessar histórico \n" +
//                                "2. Empréstimo de livro \n" +
//                                "3. Sair");

                        int choice2 = scanner.nextInt();

                        switch (choice2) {
                            case 1:
                                System.out.println(user.historico);
                                break;

                            case 2:
                                System.out.println("-------------");
                                System.out.println(
                                        "Qual livro gostaria de alugar?\n" +
                                                "1. " + harryPotter.getTitulo() + "\n" +
                                                "2. " + pequenoPrincipe.getTitulo() + "\n" +
                                                "3. " + percyJackson.getTitulo()
                                );

                                int choice3 = scanner.nextInt();

                                switch (choice3) {
                                    case 1:
                                        user.addHistorico(harryPotter);
                                        System.out.println("Voce alugou " + harryPotter.getTitulo());
                                        break;

                                    case 2:
                                        user.addHistorico(pequenoPrincipe);
                                        System.out.println("Voce alugou " + pequenoPrincipe.getTitulo());
                                        break;

                                    case 3:
                                        user.addHistorico(percyJackson);
                                        System.out.println("Voce alugou " + percyJackson.getTitulo());
                                        break;
                                }

                                break;

                            case 3:
                                System.out.println("Saindo do sistema...");
                                break one;

                            default:
                                System.out.println("Opção inválida");
                                break;
                        }
                    }
                }
            }
        }
    }
}