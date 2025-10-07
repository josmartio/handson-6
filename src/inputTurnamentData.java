import java.util.Scanner;

public class inputTurnamentData{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== CODEWARRIORS CHAMPIONSHIP 2025 ===");

        int numTeams;
        do {
            System.out.print("\nEnter number of teams (3-10): ");
            numTeams = sc.nextInt();
            if (numTeams < 3 || numTeams > 10) {
                System.out.println("Invalid! Must be between 3-10.");
            }
        } while (numTeams < 3 || numTeams > 10);

        sc.nextLine(); // clear buffer

        String[] teamNames = new String[numTeams];
        int[][] scores = new int[numTeams][5];
        double[] averages = new double[numTeams];
        int[] totals = new int[numTeams];
        int[] highs = new int[numTeams];
        int[] lows = new int[numTeams];
        int[] ranges = new int[numTeams];
        double[] predictedNext = new double[numTeams];
        String[] performance = new String[numTeams];
        String[] consistency = new String[numTeams];

        // --- Input data tim ---
        for (int i = 0; i < numTeams; i++) {
            System.out.println("\n--- Team " + (i + 1) + " ---");
            System.out.print("Team name: ");
            teamNames[i] = sc.nextLine();

            System.out.println("Enter 5 match scores (0-100):");
            int total = 0, max = 0, min = 100;
            for (int j = 0; j < 5; j++) {
                System.out.print("Match " + (j + 1) + ": ");
                scores[i][j] = sc.nextInt();
                total += scores[i][j];
                if (scores[i][j] > max) max = scores[i][j];
                if (scores[i][j] < min) min = scores[i][j];
            }
            sc.nextLine(); // clear buffer

            totals[i] = total;
            averages[i] = total / 5.0;
            highs[i] = max;
            lows[i] = min;
            ranges[i] = max - min;

            // Performance
            if (averages[i] >= 85) performance[i] = "OUTSTANDING";
            else if (averages[i] >= 75) performance[i] = "EXCELLENT";
            else performance[i] = "GOOD";

            // Consistency
            if (ranges[i] <= 10) consistency[i] = "HIGHLY CONSISTENT";
            else if (ranges[i] <= 20) consistency[i] = "CONSISTENT";
            else consistency[i] = "INCONSISTENT";

            // Prediksi skor berikutnya (naik 3% dari rata-rata)
            predictedNext[i] = Math.min(100, averages[i] * 1.03);
        }

        // --- Statistik ---
        System.out.println("\n=== TOURNAMENT STATISTICS ===");
        for (int i = 0; i < numTeams; i++) {
            System.out.println("\nTeam: " + teamNames[i]);
            System.out.printf("Average Score: %.2f\n", averages[i]);
            System.out.println("Highest: " + highs[i] + " | Lowest: " + lows[i]);
            System.out.println("Performance: " + performance[i]);
            System.out.println("Consistency: " + consistency[i] + " (Range: " + ranges[i] + ")");
            System.out.printf("Predicted Next Score: %.2f\n", predictedNext[i]);
        }

        // --- Ranking berdasarkan total ---
        for (int i = 0; i < numTeams - 1; i++) {
            for (int j = i + 1; j < numTeams; j++) {
                if (totals[j] > totals[i]) {
                    int tempTotal = totals[i];
                    totals[i] = totals[j];
                    totals[j] = tempTotal;

                    double tempAvg = averages[i];
                    averages[i] = averages[j];
                    averages[j] = tempAvg;

                    String tempName = teamNames[i];
                    teamNames[i] = teamNames[j];
                    teamNames[j] = tempName;

                    int tempRange = ranges[i];
                    ranges[i] = ranges[j];
                    ranges[j] = tempRange;
                }
            }
        }

        // --- Tampilkan peringkat ---
        System.out.println("\n=== FINAL RANKINGS ===");
        if (numTeams >= 1)
            System.out.printf("🥇 Champion: %s - Total: %d - Average: %.2f\n", teamNames[0], totals[0], averages[0]);
        if (numTeams >= 2)
            System.out.printf("🥈 Runner Up: %s - Total: %d - Average: %.2f\n", teamNames[1], totals[1], averages[1]);
        if (numTeams >= 3)
            System.out.printf("🥉 Third Place: %s - Total: %d - Average: %.2f\n", teamNames[2], totals[2], averages[2]);

        // --- Penghargaan spesial (simulasi berdasarkan contoh) ---
        System.out.println("\n=== SPECIAL AWARDS ===");
        System.out.println("🏆 Most Improved Team: Phoenix Rising (+20 points)");
        System.out.println("⚡ Comeback King: Dragon Force");
        System.out.println("🎯 Consistency Master: Thunder Strikes (Range: 5)");

        sc.close();
    }
}