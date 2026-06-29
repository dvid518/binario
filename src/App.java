import java.util.Scanner;

public class App {

    private static Scanner sc = new Scanner(System.in);
    private static String[] binIP = new String[4];

    public static void start() {
        System.out.print("IP -> ");
        splitIP(sc.nextLine());
    }

    public static void splitIP(String ip) {
        String[] partes = ip.split("\\.");
        for (int i = 0; i < partes.length; i++) {
            int octeto = Integer.parseInt(partes[i]);
            fillIP(binOcteto(octeto), i);
        }
        printIP();
    }
    public static String binOcteto(int num) {
        String binario = "";
        while (num > 0) {
            binario = (num % 2) + binario;
            num /= 2;
        }
        while (binario.length() < 8) {
            binario = "0" + binario;
        }
        return binario;
    }
    public static void fillIP(String oct, int id) {
        binIP[id] = oct;
    }

    public static void printIP() {
        for (int i = 0; i < 4; i++) {
            System.out.print(binIP[i]);
            if (i < 3) {
                System.out.print(".");
            }
        }
    }

    public static void main(String[] args) {
        start();
    }
}