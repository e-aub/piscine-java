public class CleanExtract {
    public static String extract(String input) {
        if (input == null) {
            return null;
        }

        String[] segments = input.split("\\|");
        StringBuilder output = new StringBuilder();

        for (String segment : segments) {
            segment = segment.trim();
            int firstDotIndex = segment.indexOf('.');
            int lastDotIndex = segment.lastIndexOf('.');

            if (!segment.contains(".")) {
                if (output.length() > 0) output.append(" ");
                output.append(segment);
                continue;
            }

            String extracted = "";
            if (firstDotIndex != -1 && lastDotIndex != -1 && firstDotIndex != lastDotIndex) {
                extracted = segment.substring(firstDotIndex + 1, lastDotIndex);
            } else {
                extracted = segment.substring(firstDotIndex + 1);
            }

            if (extracted.isEmpty()) {
                extracted = " ";
            }

            if (output.length() > 0) output.append(" ");
            output.append(extracted);
        }

        String result = output.toString().replaceAll("\\s+", " ").trim();
        return result;
    }
}
