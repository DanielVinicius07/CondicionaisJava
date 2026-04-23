public class condicao2 {
    public static void main(String[] args) {
        String corFruta = "marrom escuro";

        if (corFruta == "vermelho") {
            System.out.println("Está madura");
        } else if (corFruta == "amarelo") {
            System.out.println("Está quase madura");
        } else if (corFruta ==  "verde") {
            System.out.println("Não está boa para comer");
        } else {
            System.out.println("Não come! Está podre");            
        }
    }
}
