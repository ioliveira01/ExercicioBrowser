/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.exerciciobrowser;

import java.net.*;
import java.io.*;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

       
 System.out.print("Digite o endereço (ex: www.google.com.br): ");
        String endereco = scanner.nextLine();

 System.out.print("Digite a porta (ex: 80): ");
        int porta = scanner.nextInt();
        scanner.nextLine(); 

        try {

 Socket sock = new Socket(endereco, porta);
            PrintWriter out = new PrintWriter(sock.getOutputStream(), true);
 BufferedReader in = new BufferedReader
      (new InputStreamReader(sock.getInputStream()));

            out.println("GET / HTTP/1.1");
            out.println("Host: " + endereco);
            out.println("User-Agent: JavaSocket");
            out.println("Connection: close");
            out.println(); 

           
            String linha;
            while ((linha = in.readLine()) != null) {
                System.out.println("echo: " + linha);
            }


            in.close();
            out.close();
            sock.close();
        } catch (IOException e) {
            System.err.println("Problemas de IO: " + e.getMessage());
        }

        scanner.close();
    }
}