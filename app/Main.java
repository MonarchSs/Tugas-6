package app;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== PILIH LAPTOP ===");
        System.out.println("1. Asus");
        System.out.println("2. Toshiba");
        System.out.println("3. MacBook");
        System.out.print("Pilih laptop: ");

        int pilih = input.nextInt();
        input.nextLine();

        Laptop laptop;

        switch (pilih) {

            case 1:
                laptop = new Asus();
                break;

            case 2:
                laptop = new Toshiba();
                break;

            case 3:
                laptop = new MacBook();
                break;

            default:
                System.out.println("Pilihan tidak tersedia!");
                return;
        }

        boolean running = true;

        while (running) {

            System.out.println("\n=== MENU ===");
            System.out.println("ON");
            System.out.println("OFF");
            System.out.println("UP");
            System.out.println("DOWN");
            System.out.println("EXIT");

            System.out.print("Masukkan perintah: ");

            String command = input.nextLine().toUpperCase();

            switch (command) {

                case "ON":
                    laptop.powerOn();
                    break;

                case "OFF":
                    laptop.powerOff();
                    break;

                case "UP":
                    laptop.volumeUp();
                    break;

                case "DOWN":
                    laptop.volumeDown();
                    break;

                case "EXIT":
                    running = false;
                    System.out.println("Program selesai...");
                    break;

                default:
                    System.out.println("Perintah tidak dikenali!");
            }
        }

        input.close();
    }
}