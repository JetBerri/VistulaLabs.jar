package task11;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StudentFilter {

    public static void filterStudentsWithGradeFive(String inputFile, String outputFile) throws IOException {

        Pattern pattern = Pattern.compile("5");

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             FileWriter writer = new FileWriter(outputFile)) {

            String line;
            while ((line = reader.readLine()) != null) {
                Matcher matcher = pattern.matcher(line);
                if (matcher.find()) {
                    writer.write(line + "\n");
                }
            }
        }
    }
}
