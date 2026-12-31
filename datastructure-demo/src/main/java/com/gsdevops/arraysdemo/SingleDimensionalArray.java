package com.gsdevops.arraysdemo;

import java.util.Arrays;

public class SingleDimensionalArray {
    //static int []a, b;

    static int []a[], b[];
    static void main() {
        a = new int[5][7];
        b = new int[5][5];
        int []myints = new int[]{1,2,4};
        System.out.println(a instanceof int[][]);
        System.out.println(b instanceof int[][]);
        System.out.println(Arrays.toString(myints));
        SingleDimensionalArray sdm = new SingleDimensionalArray();
        SingleDimensionalArray[] sdmArray = new SingleDimensionalArray[5];
    }

}
