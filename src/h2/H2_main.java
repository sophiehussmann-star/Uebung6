package h2;

public class H2_main {
    public static void main(String[] args) {
        int[] a = {5,0,9};
        int[] b = {5,0,9};
        System.out.println(compareArrays(a, b));
    }
    public static boolean compareArrays (int[] a, int[] b) {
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
