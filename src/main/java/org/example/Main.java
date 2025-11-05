package org.example;

import java.util.Scanner;

public class Main {

        public static void menu(){

            System.out.println("----MENU----");
        System.out.println("Ingrese la opcion que desea");
        System.out.println("1. Insertar Cliente");
        System.out.println("2. Insertar Administrador");
        System.out.println("3. Salir");
    }
    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int opcion = 0;
            menu();
            opcion = Integer.parseInt(sc.nextLine());
            boolean salir = false;
            while(!salir){
                switch (opcion){
                    case 1:
                        System.out.println("Ingrese el nombre del Cliente");
                        String nombre = sc.nextLine();
                        System.out.println();
                        break;
                    case 2:
                        System.out.println("Ingrese el nombre del Administrador");
                        String nombreAdmin = sc.nextLine();
                        break;
                    case 3:
                        salir = true;
                        break;
                        default:
                            System.out.println("opcion invalida");
                }
            }




    }
}