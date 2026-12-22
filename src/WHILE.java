void main() {
    // ESTRUTURA DE REPETIÇÃO;
    // REPETE UM BLOCO DE CÓDIGO ENQUANTO UMA CONDIÇÃO FOR VERDADEIRA

  Scanner leitor = new Scanner(System.in);

  int idade;
    System.out.println("Digite sua idade: ");
    idade = leitor.nextInt();
  while (idade < 0){
      System.out.println("idade não pode ser negativa");
      System.out.println("Digite novamente");
      idade = leitor.nextInt();
  }

    System.out.println( "Você tem " + idade + " anos");

    leitor.close();
}