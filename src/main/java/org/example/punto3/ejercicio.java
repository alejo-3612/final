package org.example.punto3;

public class ejercicio {
    import java.util.Scanner;

    public class Desbordamiento {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            double MAX_INT = 2147483647;

            while (sc.hasNextLine()) {
                String linea = sc.nextLine().trim();
                if (linea.isEmpty()) continue;

                System.out.println(linea);

                char operador = ' ';
                int pos = 0;

                for (int i = 0; i < linea.length(); i++) {
                    if (linea.charAt(i) == '+' || linea.charAt(i) == '*') {
                        operador = linea.charAt(i);
                        pos = i;
                        break;
                    }
                }

                if (operador == ' ') continue;

                String num1Str = linea.substring(0, pos).trim();
                String num2Str = linea.substring(pos + 1).trim();

                double num1 = Double.parseDouble(num1Str);
                double num2 = Double.parseDouble(num2Str);

                if (num1 > MAX_INT) {
                    System.out.println("first number too big");
                }
                if (num2 > MAX_INT) {
                    System.out.println("second number too big");
                }

                double resultado = 0;
                if (operador == '+') {
                    resultado = num1 + num2;
                } else if (operador == '*') {
                    resultado = num1 * num2;
                }

                if (resultado > MAX_INT) {
                    System.out.println("result too big");
                }
            }
        }
    }

}
