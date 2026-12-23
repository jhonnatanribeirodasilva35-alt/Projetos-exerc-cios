void main() {
    Scanner leitor = new Scanner(System.in);
    String email ="jhonnatanribeirodasilva35@gmail.com";
    String senha = "jh140906*";
    String emailDigitado = "";
    String senhaDigitada = "";
    String Emailnovo = "";
    String Senhanova = "";

    System.out.println("-----------------------------");
    System.out.println("Bem vindo ao site");
    System.out.println("-----------------------------");
    System.out.println("Por favor caso tenha login digite sua senha e email, senão coloque seu email e crie uma senha");
    System.out.println("1 - já tenho conta\n2 - Criar conta");
    int opcao = leitor.nextInt();
    leitor.nextLine();
    if (opcao == 1){
        System.out.println("Digite seu email: \n");
        emailDigitado = leitor.nextLine();
        System.out.println("Digite senha: ");
        senhaDigitada = leitor.nextLine();



        while(!email.equals(emailDigitado) || !senha.equals(senhaDigitada)) // "se o texto do email NÃO for igual ao passou1
        { System.out.println("você errou a senha ou email, por favor digite novamente.");

            System.out.println("Digite seu email: \n");
            emailDigitado = leitor.nextLine();
            System.out.println("Digite senha: ");
            senhaDigitada = leitor.nextLine();

        }

        System.out.println("Login realizado com sucesso!");
    } else if (opcao == 2){
        System.out.println("Coloque um email para uso: ");
        Emailnovo = leitor.nextLine();
        System.out.println("Crie uma senha: ");
        Senhanova = leitor.nextLine();

        System.out.println("Parabéns sua conta foi criada com Sucesso!\n\nGuarde com segurança suas informações a seguir:\nEmail: " + Emailnovo + "\n\nSenha: " + Senhanova);
    }


    leitor.close();
}