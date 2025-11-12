package com.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;

public class MioThread extends Thread {
    Socket s;

    public MioThread(Socket mioSocket) throws NumberFormatException, IOException {
        this.s = mioSocket;
    }

    public void run() {

        try {
            System.out.println("Qualcuno si è collegato");
            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            PrintWriter out;
            out = new PrintWriter(s.getOutputStream(), true);

            out.println("Versione server: 1.0");

            do {

            } while (true);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}