import java.util.Scanner;

public class PendakianSemeru {

    static boolean[][] grid = {
        {  true, false, false, false, false, false, false, false,  true,  true,  true },
        {  true, false,  true,  true,  true, false, false,  true, false,  true, false },
        {  true, false, false,  true, false,  true,  true,  true,  true,  true, false },
        {  true,  true,  true,  true,  true, false,  true, false, false, false,  true },
        {  true,  true, false,  true,  true, false,  true, false, false, false,  true },
        {  true,  true, false, false,  true, false,  true,  true,  true,  true,  true },
    };

    static int[][] checkpoints = {
        {0, 0},
        {1, 7},
        {2, 5},
        {3, 0},
        {4, 6},
        {5, 0},
        {5, 3},
        {5, 10},
    };

    static String[] checkpointNames = {
        "Puncak Mahameru", "Pos 3 (P3)", "Pos 4 (P4)",
        "Tanjakan Cinta (TC)", "Pos 2 (P2)",
        "P5", "Ranu Kumbolo (RK)", "P1"
    };

    static int GOAL_ROW = 0;
    static int GOAL_COL = 0;

    static int START_ROW = 5;
    static int START_COL = 10;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan tenaga awal: ");
        int tenaga = sc.nextInt();
        sc.nextLine();

        System.out.print("Masukkan jalur (contoh: LLLLUUU): ");
        String jalur = sc.nextLine().trim();

        System.out.println();
        simulasi(tenaga, jalur);
        sc.close();
    }

    static boolean isCheckpoint(int row, int col) {
        for (int[] cp : checkpoints) {
            if (cp[0] == row && cp[1] == col) return true;
        }
        return false;
    }

    static String getCheckpointName(int row, int col) {
        for (int i = 0; i < checkpoints.length; i++) {
            if (checkpoints[i][0] == row && checkpoints[i][1] == col) {
                return checkpointNames[i];
            }
        }
        return "";
    }

    static void simulasi(int tenaga, String jalur) {
        int row = START_ROW;
        int col = START_COL;
        int rows = grid.length;
        int cols = grid[0].length;

        System.out.println("=== SIMULASI PENDAKIAN SEMERU ===");
        System.out.println("Posisi awal : P1 [" + row + "][" + col + "]");
        System.out.println("Tenaga awal : " + tenaga);
        System.out.println("Jalur       : " + jalur);
        System.out.println("---------------------------------");

        for (int i = 0; i < jalur.length(); i++) {
            char langkah = jalur.charAt(i);
            int newRow = row;
            int newCol = col;

            if (langkah == 'r') {
                if (!isCheckpoint(row, col)) {
                    System.out.println("Langkah ke-" + (i+1) + " [r]: Mohon maaf, istirahat hanya diperbolehkan di Pos-pos yang tersedia");
                    return;
                } else {
                    tenaga += 10;
                    System.out.println("Langkah ke-" + (i+1) + " [r]: Istirahat di " + getCheckpointName(row, col) + " | Tenaga bertambah 10 -> Tenaga: " + tenaga);
                    continue;
                }
            }

            switch (langkah) {
                case 'L': newCol = col - 1; break;
                case 'R': newCol = col + 1; break;
                case 'U': newRow = row - 1; break;
                case 'D': newRow = row + 1; break;
                default:
                    System.out.println("Langkah ke-" + (i+1) + ": Perintah tidak dikenal '" + langkah + "'");
                    return;
            }

            if (newRow < 0 || newRow >= rows || newCol < 0 || newCol >= cols) {
                System.out.println("Langkah ke-" + (i+1) + " [" + langkah + "]: Jalur anda salah, anda masuk ke jurang/blank " +
                        (newRow * cols + newCol + 1));
                return;
            }

            if (!grid[newRow][newCol]) {
                int blankNumber = newRow * cols + newCol + 1;
                System.out.println("Langkah ke-" + (i+1) + " [" + langkah + "]: Jalur anda salah, anda masuk ke jurang/blank " + blankNumber);
                return;
            }

            tenaga -= 1;
            row = newRow;
            col = newCol;

            String posInfo = isCheckpoint(row, col) ? " (" + getCheckpointName(row, col) + ")" : "";
            System.out.println("Langkah ke-" + (i+1) + " [" + langkah + "]: Posisi -> [" + row + "][" + col + "]" + posInfo + " | Tenaga: " + tenaga);

            if (tenaga <= 0) {
                System.out.println("\nJalur anda benar, tapi tenaga anda tidak akan kuat, coba jalur lain atau sempatkan istirahat terlebih dahulu");
                return;
            }

            if (row == GOAL_ROW && col == GOAL_COL) {
                System.out.println("\nSelamat! Pendakian anda berhasil mencapai Puncak Mahameru, sisa tenaga anda " + tenaga);
                return;
            }
        }

        System.out.println("\nJalur selesai dieksekusi namun belum mencapai Puncak Mahameru.");
        System.out.println("Posisi terakhir: [" + row + "][" + col + "] | Sisa tenaga: " + tenaga);
    }
}
