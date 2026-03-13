package javaproject;

import java.util.Scanner;

public class TypeSpeed {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = "Type this first..";
        System.out.printf("Start Typing: " + text);

        long start = System.currentTimeMillis();
        String input = sc.nextLine();
        long end = System.currentTimeMillis();

        if(input.equals(text)){
            double timeSec = (end - start) / 1000.0;
            System.out.printf("Correct! Time Taken: " + timeSec + "Seconds");
        }else{
            System.out.printf("Incorrect Typing");
        }
    }
}
