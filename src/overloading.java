void main() {
    // sobrecarga de métodos
    //  overloading = mesmo nome + parâmetros diferentes

    System.out.println(fazerPizza("Massa fina",
            "Mussarela",
            "calabresa"));

}

    static String fazerPizza(String massa ){
        return massa + " pizza";
    }

    static String fazerPizza(String massa, String queijo){
        return queijo + " " + massa + " pizza";
    }

    static String fazerPizza(String massa, String queijo, String cobertura) {
        return cobertura + " " + queijo " " + massa + " pizza";
    }