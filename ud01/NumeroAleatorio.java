import java.util.Random;

public class NumeroAleatorio {

    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Uso: java NumeroAleatorio <maximo>");
            return;
        }

        int maximo = Integer.parseInt(args[0]);

        if (maximo < 1) {
            System.out.println("O máximo debe ser maior que 0.");
            return;
        }

        Random random = new Random();
        int numero = random.nextInt(maximo) + 1;

        System.out.println(numero);
    }
}