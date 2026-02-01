package org.example.arrays;

public class MultiArrays {
    static void main(String[] args) {

        //1
//        int [][] house = new int [2][5];
//        house[0][0]=33;
//        house[0][1]=3;
//        house[0][2]=23;
//        house[0][3]=45;
//        house[1][0]=67;
//        house[1][1]=8;
//        house[1][2]=99;
//        house[1][3]=12;
//
//        System.out.println(java.util.Arrays.deepToString(house));




        //2

        int [][] house = new int [2][5];
        house[0][0]=33;
        house[0][1]=3;
        house[0][2]=23;
        house[0][3]=45;
        house[1][0]=67;
        house[1][1]=8;
        house[1][2]=99;
        house[1][3]=12;

        for (int i = 0; i < house.length ; i++) {
            for (int j = 0; j < house[i].length; j++) {
                System.out.print(house[i][j]+" ");
            }
        }


        //дз arrau array list  методы и вериаэблс , глобал локал , static variable ,final
        //новый пакет дз 4 класса или 2 обединить и писать туда приеры по глобал и локал / эррей лист черз стринг и через форай
    }
}
