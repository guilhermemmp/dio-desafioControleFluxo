
import java.util.Scanner;

public class Desafio {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int parametroUm = s.nextInt();
        int parametroDois = s.nextInt();
        s.close();
        try {
            contar(parametroUm, parametroDois);
        } catch (ParametrosInvalidosException e) {
            System.out.println("Erro: O segundo parâmetro deve ser maior que o primeiro");
        }
    }

    static void contar(int a, int b) throws ParametrosInvalidosException {
        if (a>b) {
           throw new ParametrosInvalidosException();
        }
        int contagem = b - a;
        for (int i = 1; i <= contagem; i++) {
            System.out.println(i);
        }
    }
}