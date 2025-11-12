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
            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            PrintWriter out;
            out = new PrintWriter(s.getOutputStream(), true);
            
            out.println("WELCOME INDOVINA v1 RANGE a b");

            do {

            } while (true);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}