package com.mohirdev;

import java.util.Arrays;

public class TestUchun {
    public static void main(String[] args) {
        String s = "codeleet";
        int[] indices = {4,5,6,7,0,2,1,3};
        char[] result = new char[indices.length];
        for (int i = 0; i < indices.length; i++) {
            int n = indices[i];
            result[n] = s.charAt(i);
        }
        String r = new String(result);
        System.out.println(Arrays.toString(result));
    }
}
