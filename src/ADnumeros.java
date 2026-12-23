void main() {
    Random gerar = new Random();
    Scanner leitor = new Scanner(System.in);

    int chutes = 0;
    int tentativas = 0;
    int min = 1;
    int max = 100;

    int randomNumber = gerar.nextInt(min, max + 1);


    System.out.println("----------------------------------------------------------");
    System.out.println("                   JOGO DA ADIVINHAÇÃO                    ");
    System.out.println("----------------------------------------------------------");

    System.out.printf("Adivinhe um número entre %d e %d\n", min, max);
    while (chutes != randomNumber){
        System.out.print("Digite um chute: ");
        chutes = leitor.nextInt();

        if( chutes < randomNumber){
            System.out.println("Muito baixo! Tente novamente ");
        } else if (chutes > randomNumber){
            System.out.println("Muito alto! Tente novamente ");
        }else {
            System.out.println(" CORRETO!");
        }

        tentativas++;
    }

    System.out.println(" O número era: " + randomNumber);
    System.out.println(" Tentativas " + tentativas);



    leitor.close();
}