class Solution {
    public boolean findRotation(int[][] mat, int[][] target) {
        int n = mat.length;

        // Try all 4 orientations: 0°, 90°, 180°, 270°
        for (int rot = 0; rot < 4; rot++) {
            // 1. Check if current mat matches target
            boolean match = true;
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (mat[i][j] != target[i][j]) {
                        match = false;
                        break;
                    }
                }
                if (!match) break;
            }
            if (match) return true;

            // 2. Rotate 90° clockwise for the next check
            for (int i = 0; i < n; i++) {
                for (int j = i + 1; j < n; j++) {
                    int temp = mat[i][j];
                    mat[i][j] = mat[j][i];
                    mat[j][i] = temp;
                }
            }
            for (int i = 0; i < n; i++) {
                int l = 0, r = n - 1;
                while (l < r) {
                    int temp = mat[i][l];
                    mat[i][l] = mat[i][r];
                    mat[i][r] = temp;
                    l++;
                    r--;
                }
            }
        }

        return false;
    }
}
