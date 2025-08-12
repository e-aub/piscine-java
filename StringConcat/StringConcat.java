public class StringConcat {
    public static String concat(String s1, String s2) {
        if (s1 == null && s2 == null) {
            return null;
        }else if (s1 == null || s1.isEmpty()){
            return s2;
        }else if (s2 == null || s2.isEmpty()){
            return s1;
        }else if (s1.isEmpty() && s2.isEmpty()){
            return "";
        }
        return s1.concat(s2);
    }
}