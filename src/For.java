void main() throws InterruptedException {
    int inicio = 10;
    for (int i = inicio; i > 0; i--){
        System.out.println(i);

        Thread.sleep(1000); // demorar a contagem do loop

    }


    System.out.println("Feliz Ano Novo");

}

//NÚMERO CONHECIDO DE REPETIÇÃO? USE FOR
//NÚMERO DESCONHECIDO? USE WHILE