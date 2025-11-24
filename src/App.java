public class App {
    public static boolean esCapicua(long numero) {
        if (numero == voltea(numero)) {
            return true;
        } else
            return false;
    }

    public static long voltea(long numero) {
        long aux = (numero * 10) + 1;
        long volteado = 0;
        long contador = 0;
        while (aux > 0) {
            volteado = (volteado * 10) + (aux % 10);
            aux /= 10;
            contador++;
        }
        return quitarUnos(volteado, contador);
    }

    public static long quitarUnos(long volteado, long contador) {
        long volteadoSinUnos = volteado % (long) Math.pow(10, contador - 1);
        return volteadoSinUnos;
    }

    public static void main(String[] args) throws Exception {
        long numero = 2;
        while (numero < 9999){
            if (esCapicua(numero))
                System.out.print(numero+" ");
            numero++;
        }

    }
}
