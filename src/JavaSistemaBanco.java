import java.util.Scanner;

public class JavaSistemaBanco {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println();
        System.out.println("Olá. Seja Bem Vindo!!!");
        System.out.println();
        System.out.println("Vamos Validar alguns dados!!");


        System.out.println("Como Deseja Ser Chamado (a)?");
        System.out.println("Por favor Digite o Nome Completo");
        String validacaoDeUsuario = scanner.nextLine();

        if (validacaoDeUsuario.split(" ").length>1) {
            System.out.println("Digite Seu CPF");
        }else {
            System.out.println("Digite Corretamente");
            return;
            }

        String cpfUsuario = scanner.nextLine();
        if (cpfUsuario.length()== 11 && cpfUsuario.matches("\\d+")){
            System.out.println("Cpf Verificado");
        }else{
            System.out.println("Digite Novamente");

            return;
        }


        System.out.println("Digite a Data do Nascimento");
        String nascimentoUsuario = scanner.nextLine();
        String anoTexto = nascimentoUsuario.substring(6);
        int anoNascimento = Integer.parseInt(anoTexto);
        int anoAtual = 2026;
        int idade = anoAtual - anoNascimento;
        System.out.println("sua idade: " + idade);

        if (idade>=18) {
            System.out.println("Acesso Liberado");
        }else {
            System.out.println("Acesso negado");

            return;
        }

        System.out.println("Por favor. Digite sua senha !!!");
        String senhaUsuario = scanner.nextLine();

        if(senhaUsuario.length()==4 && senhaUsuario.matches("\\d+")){
            System.out.println("Senha Valida");
        }else {
            System.out.println("Restam 1 tentativa!!!");


            System.out.println("Digite Novamente a Senha com 4 Digitos ");
            String senhsCorreta = scanner.nextLine();

            if (senhsCorreta.length() == 4 && senhsCorreta.matches("\\d+")) {
                System.out.println("Senha confirmada");

            }else {
                System.out.println("Bloqueado!!");
                return;
            }

        }

        System.out.println("Seja Bem Vindo: " + validacaoDeUsuario + "!! Ao seu Menu: ");
        System.out.println();



        double saldo = 9000.0;
        while (true){
        System.out.println("Menu da Conta de " + validacaoDeUsuario);

        System.out.println(" 1 - SALDO ");
        System.out.println(" 2 - DEPOSITAR");
        System.out.println(" 3 - SACAR");
        System.out.println(" 4 - SIMULAR EMPRESTIMO");
        System.out.println(" 5 - RENEGOCIAR DIVIDAS");
        System.out.println(" 6 - SAIR DA PAGINA");

        int opcao = scanner.nextInt();
        switch (opcao) {
            case 1:
                System.out.println("Sr " + validacaoDeUsuario + " o saldo disponivel é:" + saldo);
                break;

            case 2:
                System.out.println("Digite o valor que deseja depositar: ");
                double deposito = scanner.nextDouble();
                saldo = saldo + deposito;
                System.out.println("Novo Saldo" + saldo);
                break;

            case 3:
                System.out.println("Digite o valor que deseja sacar");
                double saque = scanner.nextDouble();
                saldo = saldo - saque;
                System.out.println("Novo saldo:" + saldo);
                break;

            case 4:

                System.out.println("Simulação Emprestimo disponivel para " + validacaoDeUsuario + " !");
                System.out.println("Digite o Valor desejado!");
                double valor = scanner.nextDouble();

                System.out.println("Quantos meses deseja Pagar");
                int meses = scanner.nextInt();
                double taxa = 0.4; // 4% ao mes
                double total = valor * Math.pow(1 + taxa, meses);

                System.out.println("Valor Final : " + total);
                break;

            case 5:
                System.out.println("Renegociar divida ");


                System.out.println("Digite o valor da divida:");
                double divida = scanner.nextDouble();

                if (divida <= 0) {
                    System.out.println("Valor invalido!");
                    break;
                }

                System.out.println("Quantos meses deseja pagar?");
                int mesesDivida = scanner.nextInt();

                if (mesesDivida <= 0) {
                    System.out.println("Quantidade de meses invalida!");
                    break;
                }

                // Taxa de juros mensal (1.5%)
                double taxaDivida = 0.015;

                // Cálculo do total com juros compostos
                double totalDivida = divida * Math.pow(1 + taxaDivida, mesesDivida);

                // Cálculo da parcela mensal
                double parcela = totalDivida / mesesDivida;

                System.out.println("\n===== RESULTADO =====");
                System.out.println("Valor inicial da divida: " + divida);
                System.out.println("Quantidade de meses: " + mesesDivida);
                System.out.println("Taxa de juros: 1.5% ao mes");
                System.out.println("Total da divida com juros: " + totalDivida);
                System.out.printf("Valor da parcela mensal: %.2f\n " , parcela);

                break;

            case 6:
                System.out.println("Saindo da Pagina ......");
                return;
            default:
                System.out.println("Opção ínvalida");
        }
            {
        }
            }
        }

        }

















