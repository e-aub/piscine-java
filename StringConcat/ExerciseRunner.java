public class ExerciseRunner {
    public static void main(String[] args) {
        System.out.println(StringConcat.concat("Hello ", "étudiant !"));
        System.out.println(StringConcat.concat("", "Hello World !"));
    }
}


public class ComputeArray {
    public static int[] computeArray(int[] arr) {
        if (arr == null) return null;

        int[] res = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            int val = arr[i];
            int mod = val % 3;

            if (mod == 0) {
                res[i] = val * 5;
            } else if (mod == 1) {
                res[i] = val + 7;
            } else { // mod == 2
                res[i] = val;
            }
        }
        return res;
    }
}
