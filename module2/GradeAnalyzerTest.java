import java.util.ArrayList;
import java.util.Arrays;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class GradeAnalyzerTest {
    private static final double DELTA = 0.0001;

    @Test
    void calculateAverage_multipleScores_returnsMean() {
        ArrayList<Integer> scores = new ArrayList<>(Arrays.asList(80, 90, 100));
        assertEquals(90.0, GradeAnalyzer.calculateAverage(scores), DELTA);
    }

    @Test
    void calculateAverage_emptyList_returnsZero() {
        assertEquals(0.0, GradeAnalyzer.calculateAverage(new ArrayList<Integer>()), DELTA);
    }

    @Test
    void calculateAverage_singleScore_returnsThatScore() {
        ArrayList<Integer> scores = new ArrayList<>(Arrays.asList(85));
        assertEquals(85.0, GradeAnalyzer.calculateAverage(scores), DELTA);
    }

    @Test
    void calculateAverage_allZeros_returnsZero() {
        ArrayList<Integer> scores = new ArrayList<>(Arrays.asList(0, 0, 0));
        assertEquals(0.0, GradeAnalyzer.calculateAverage(scores), DELTA);
    }

    @Test
    void calculateAverage_fractionalMean_preservesDecimal() {
        ArrayList<Integer> scores = new ArrayList<>(Arrays.asList(80, 81));
        assertEquals(80.5, GradeAnalyzer.calculateAverage(scores), DELTA);
    }

    @Test
    void calculateAverage_tenScores_returnsExactMean() {
        ArrayList<Integer> scores = new ArrayList<>(Arrays.asList(
                55, 60, 65, 70, 75, 80, 85, 90, 95, 100));
        assertEquals(77.5, GradeAnalyzer.calculateAverage(scores), DELTA);
    }
}
