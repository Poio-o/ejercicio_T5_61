public class App {
    public static void main(String[] args) throws Exception {
        int altura = Integer
                .parseInt(System.console().readLine("Introduzca la altura de la V (un número mayor o igual a 3): "));
        for (int i = 0; i < altura; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print(" ");
            }
            System.out.print("***");
            for (int j = 0; j < (altura - i) * 2 - 2; j++) {
                System.out.print(" ");
            }
            System.out.print("***");
            System.out.println();
        }
    }
}
