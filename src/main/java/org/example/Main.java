package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Podaj tekst jawny: ");
        String tekstJawny = scanner.next();

        System.out.println("Podaj klucz: ");
        int klucz = scanner.nextInt();
        System.out.println("Tekst po szyfrowaniu: "+szyfrCezara(tekstJawny, klucz));
    }
    public static String szyfrCezara(String tekstJawny, int klucz){
        StringBuilder tekstNowy = new StringBuilder();

        for (char c :
                tekstJawny.toCharArray()) {
            if(c != ' '){
                if(klucz >= 0){
                    int modulo = klucz;
                    while(modulo>26){
                        modulo-=26;
                    }
                    if(modulo != 0){
                        int newAsciiChar = (int)c+modulo;
                        if((int)newAsciiChar > (int) 'z'){
                            newAsciiChar-=26;
                        }
                        tekstNowy.append((char)(newAsciiChar));
                    }else{
                        tekstNowy.append((char)((int)c+klucz));
                    }
                }else{
                    int modulo = Math.abs(klucz);
                    while(modulo>26){
                        modulo-=26;
                    }
                    modulo = modulo*-1;
                    if(modulo != 0){
                        int newAsciiChar = (int)c+modulo;
                        if((int)newAsciiChar < (int) 'a'){
                            newAsciiChar+=26;
                        }
                        tekstNowy.append((char)(newAsciiChar));
                    }else{
                        tekstNowy.append((char)((int)c+klucz));
                    }
                }
            }else{
                tekstNowy.append(c);
            }
        }
        return tekstNowy.toString();
    }
}