package task11;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StudentFilterTest {

    private Path inputFile;
    private Path outputFile;

    @BeforeEach
    void setUp() throws IOException {
        List<String> students = List.of("Acikgoz\tEnes\t5", "Adem\tAdil\t5", "Aksoy\tMuhammed\t4", "Aksoy\tFatih\t3");

        inputFile = Files.createTempFile("students", ".txt");
        Files.write(inputFile, students);

        outputFile = Files.createTempFile("studentsGrade5", ".txt");
    }

    @Test
    void shouldWriteOnlyStudentsWithGradeFive() throws IOException {
        StudentFilter.filterStudentsWithGradeFive(inputFile.toString(), outputFile.toString());

        List<String> expected = List.of("Acikgoz\tEnes\t5", "Adem\tAdil\t5");
        assertEquals(expected, Files.readAllLines(outputFile));
    }
}
