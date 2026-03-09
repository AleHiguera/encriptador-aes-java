/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package encriptador;

import java.util.Base64;
import java.util.Scanner;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/**
 *
 * @author al443
 */
public class Encriptador {
  private static final String CLAVE = "1234567890123456";

    public static String encriptar(String texto) {
        try {
            SecretKeySpec key = new SecretKeySpec(CLAVE.getBytes(), "AES");
            Cipher cipher = Cipher.getInstance("AES");

            cipher.init(Cipher.ENCRYPT_MODE, key);
            byte[] textoEncriptado = cipher.doFinal(texto.getBytes());

            return Base64.getEncoder().encodeToString(textoEncriptado);

        } catch (Exception e) {
            return null;
        }
    }

    public static String desencriptar(String textoEncriptado) {
        try {
            SecretKeySpec key = new SecretKeySpec(CLAVE.getBytes(), "AES");
            Cipher cipher = Cipher.getInstance("AES");

            cipher.init(Cipher.DECRYPT_MODE, key);
            byte[] textoDescifrado = cipher.doFinal(Base64.getDecoder().decode(textoEncriptado));

            return new String(textoDescifrado);

        } catch (Exception e) {
            return null;
        }
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        int opcion;

        do {

            System.out.println("\n=== MENÚ ENCRIPTADOR AES ===");
            System.out.println("1. Encriptar texto");
            System.out.println("2. Desencriptar texto");
            System.out.println("3. Salir");
            System.out.print("Elige una opción: ");

            opcion = teclado.nextInt();
            teclado.nextLine(); // limpiar buffer

            switch (opcion) {

                case 1:
                    System.out.print("Escribe el texto a encriptar: ");
                    String texto = teclado.nextLine();

                    String cifrado = encriptar(texto);

                    System.out.println("Texto encriptado: " + cifrado);
                    break;

                case 2:
                    System.out.print("Escribe el texto encriptado: ");
                    String textoEncriptado = teclado.nextLine();

                    String descifrado = desencriptar(textoEncriptado);

                    System.out.println("Texto desencriptado: " + descifrado);
                    break;

                case 3:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 3);

        teclado.close();
    }
}