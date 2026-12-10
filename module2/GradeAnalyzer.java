import java.io.*;
import java.util.ArrayList;
import java.util.Locale;

public class GradeAnalyzer {
    private static int invalidLines = 0;

    public static void main(String[] args) {
        ArrayList<Integer> scores = readScores("scores.txt");
        double avg = calculateAverage(scores);

        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;

        for (int score : scores) {
            if (score > highest) {
                highest = score;
            }
            if (score < lowest) {
                lowest = score;
            }
        }

        if (scores.isEmpty()) {
            System.out.println("No valid scores found.");
        }

        writeReport(scores, avg, highest, lowest, "report.txt");
    }

    // Read valid scores and skip invalid entries.
    public static ArrayList<Integer> readScores(String filename) {
        ArrayList<Integer> scores = new ArrayList<>();
        invalidLines = 0;
        int lineNumber = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.trim();

                if (line.isEmpty()) {
                    invalidLines++;
                    System.out.println("Warning: line " + lineNumber + " is blank; skipped.");
                    continue;
                }

                try {
                    int score = Integer.parseInt(line);
                    if (score < 0 || score > 100) {
                        invalidLines++;
                        System.out.println("Warning: line " + lineNumber
                                + " is outside 0-100; skipped.");
                    } else {
                        scores.add(score);
                    }
                } catch (NumberFormatException e) {
                    invalidLines++;
                    System.out.println("Warning: line " + lineNumber
                            + " ('" + line + "') is not an integer; skipped.");
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return scores;
    }

    // Calculate the mean of the valid scores.
    public static double calculateAverage(ArrayList<Integer> scores) {
        if (scores.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (int score : scores) {
            total += score;
        }
        return total / scores.size();
    }

    // Count grade bands and write the same report to the file and terminal.
    public static void writeReport(ArrayList<Integer> scores,
                                   double avg, int high, int low,
                                   String outputFile) {
        int countA = 0, countB = 0, countC = 0, countD = 0, countF = 0;

        for (int score : scores) {
            if (score >= 90) {
                countA++;
            } else if (score >= 80) {
                countB++;
            } else if (score >= 70) {
                countC++;
            } else if (score >= 60) {
                countD++;
            } else {
                countF++;
            }
        }

        String highText = scores.isEmpty() ? "N/A" : String.valueOf(high);
        String lowText = scores.isEmpty() ? "N/A" : String.valueOf(low);

        String report = String.format(Locale.US,
                "=== Grade Analysis Report ===%n"
                + "Total scores processed: %4d%n"
                + "Invalid lines skipped:  %4d%n%n"
                + "Average score:          %7.2f%n"
                + "Highest score:          %7s%n"
                + "Lowest score:           %7s%n%n"
                + "Grade distribution:%n"
                + "  A (90-100): %3d%n"
                + "  B (80-89):  %3d%n"
                + "  C (70-79):  %3d%n"
                + "  D (60-69):  %3d%n"
                + "  F (0-59):   %3d%n",
                scores.size(), invalidLines, avg, highText, lowText,
                countA, countB, countC, countD, countF);

        System.out.println(report.trim());

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
            writer.write(report);
        } catch (IOException e) {
            System.out.println("Error writing report: " + e.getMessage());
        }
    }
}
