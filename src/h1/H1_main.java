package h1;

public class H1_main {
    public static void main(String[] args) {
        int[] a = {5, 0, 9};
        int[] b = {9, 0, 5};
        System.out.println(isMirrorArray(a, b));
    }
    public static boolean isMirrorArray(int[] a, int[] b) {
        if (a.length == b.length) {
            for (int i = 0; i < a.length; i++) {
                if (a[i] != b[b.length - i - 1]) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
}
