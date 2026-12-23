void main() {
    Scanner leitor = new Scanner(System.in);

    int linhas;
    int colunas;
    char simbolo;


    System.out.println("Digite o número de linhas: ");
    linhas = leitor.nextInt();


    System.out.println("Digite o número de colunas: ");
    colunas = leitor.nextInt();

    System.out.println("Digite o símbolo: ");
    simbolo = leitor.next().charAt(0);

    for ( int i = 0; i < linhas; i++){

        for ( int j = 0; j < colunas; j++){
            System.out.print(simbolo);
        }
        System.out.println();
    }

    leitor.close();
}