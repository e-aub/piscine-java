public class StringLength {
    public static int getStringLength(String s) {
        return s.codePointCount(0, s.length());
    }
}