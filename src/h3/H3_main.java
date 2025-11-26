package h3;

import java.util.Arrays;

public class H3_main {
    public static void main(String[] args) {
        int[] a = {1, 2, 3};
        int[] b = {2, 3, 1};
        System.out.println(compareArraysVal(a, b));
    }

    public static boolean compareArraysVal(int[] a, int[] b) {
        Arrays.sort(a);
        Arrays.sort(b);
        if (a.length == b.length) {
            for (int i = 0; i < a.length; i++) {
                if (a[i] != b[i]) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

}
