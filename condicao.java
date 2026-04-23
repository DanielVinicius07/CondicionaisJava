public class condicao {
    public static void main(String[] args) {
    boolean estaChovendo = true;
    boolean temGuardaChuva = true;

    if (estaChovendo == true && temGuardaChuva == true) {
        System.out.println("Boaa, não está molhado");
    } else if (estaChovendo == true) {
        System.out.println("Você pode dançar na chuva");
    } else {
        System.out.println("Não está chuvendo");
    }
}
}