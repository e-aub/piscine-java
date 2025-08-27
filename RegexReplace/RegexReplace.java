import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.Set;

public class RegexReplace {
    public static String removeUnits(String s) {
        return s.replaceAll("(?<=\\d+)(cm|€)(?=\s|$)", "");

    }

    public static String obfuscateEmail(String s) {
        Set<String> dontHide = Set.of("com", "org", "net");
        Pattern emailRegex = Pattern.compile("([\\p{Alpha}\\._-]+)@([\\p{Alpha}.]+)");
        Matcher matcher = emailRegex.matcher(s);
        if (!matcher.matches()) {
            return s;
        }

        Pattern beforeSeparatorRegex = Pattern.compile("^\\p{Alnum}+");
        Pattern afterSeparatorRegex = Pattern.compile("([._-]{1}\\p{Alnum}+)+");
        String userName = matcher.group(1);
        // System.err.println(userName);
        Matcher beforeSeparatorMatcher = beforeSeparatorRegex.matcher(userName);
        beforeSeparatorMatcher.find();
        Matcher afterSeparatorMatcher = afterSeparatorRegex.matcher(userName);
        StringBuilder obfuscatedUsername = new StringBuilder();
        // StringBuilder obfuscatedEmail = new StringBuilder();
        while (afterSeparatorMatcher.find()) {
            String group = afterSeparatorMatcher.group();
            // System.err.println(group);
            obfuscatedUsername.append(group.charAt(0) + "*".repeat(group.length() - 1));
        }

        if (obfuscatedUsername.length() == 0) {
            if (userName.length() <= 3) {
                obfuscatedUsername.insert(0, userName);
            } else {
                obfuscatedUsername.append(userName.substring(0, 3));
                obfuscatedUsername.append("*".repeat(userName.length() - 3));
            }
        } else {
            obfuscatedUsername.insert(0, beforeSeparatorMatcher.group());
        }

        Pattern LevelDomainRegex = Pattern.compile("(?:\\p{Alnum}+)(?:\\.\\p{Alnum}+)+");

        Matcher domainLevels = LevelDomainRegex.matcher(matcher.group(2));

        if (domainLevels.matches()) {
            String[] parts = domainLevels.group().split("\\.");

            obfuscatedUsername.append("@");
            if (parts.length == 3) {
                obfuscatedUsername.append("*".repeat(parts[0].length()));
                obfuscatedUsername.append(".");
                obfuscatedUsername.append(parts[1]);
                obfuscatedUsername.append(".");
                obfuscatedUsername.append("*".repeat(parts[2].length()));
            }else if (parts.length <= 2){
                for (int i = 0; i < parts.length; i++){
                    if (dontHide.contains(parts[i])){
                        obfuscatedUsername.append(parts[i]);
                    }else{
                        obfuscatedUsername.append("*".repeat(parts[i].length()));
                    }
                    if (i != parts.length -1){
                        obfuscatedUsername.append(".");
                    }
                }
            }

        }
        return obfuscatedUsername.toString();
    }

}