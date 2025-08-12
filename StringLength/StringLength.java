public class StringLength {
    public static int getStringLength(String s) {
        if (s == null){
            return 0;
        }
        return s.codePointCount(0, s.length());
    }
}