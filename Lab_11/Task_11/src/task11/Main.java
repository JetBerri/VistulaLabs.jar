package task11;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) throws IOException {

        Pattern pattern = Pattern.compile(
                "(MON|TUE|WED|THU|FRI) ([01]\\d|2[0-3]):([0-5]\\d)-([01]\\d|2[0-3]):([0-5]\\d) (\\d{3}) ([A-Z][a-zA-Z]+( [a-zA-Z]+)*)");

        try (BufferedReader reader = new BufferedReader(new FileReader("Lab_11/Task_11/src/task11/lessons.txt"))) {

            String line;
            while ((line = reader.readLine()) != null) {
                Matcher matcher = pattern.matcher(line);

                if (matcher.matches()) {
                    int start = Integer.parseInt(matcher.group(2)) * 60 + Integer.parseInt(matcher.group(3));
                    int end = Integer.parseInt(matcher.group(4)) * 60 + Integer.parseInt(matcher.group(5));

                    if (end > start) {
                        System.out.println(line + " -> VALID");
                        continue;
                    }
                }
                System.out.println(line + " -> INVALID");
            }
        }
    }
}
