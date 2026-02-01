package org.example.homework;

import java.util.Arrays;
import java.util.Scanner;

public class ListStringEx {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[][] text = new String[2][4];
        for (int i = 0; i < text.length ; i++) {
            for (int j = 0; j <text[i].length ; j++) {
                text[i][j]= sc.nextLine();

            }

        }
        System.out.println(Arrays.deepToString(text));
    }
}
