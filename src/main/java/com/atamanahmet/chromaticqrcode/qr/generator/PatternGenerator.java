package com.atamanahmet.chromaticqrcode.qr.generator;

import com.atamanahmet.chromaticqrcode.qr.model.QrMatrix;

public class PatternGenerator {

    public static void drawPatterns(QrMatrix matrix, int version) {
        drawPositionDetectionPatterns(matrix);
        drawTimingPatterns(matrix);

        // this patterns only for version 2+
        if (version >= 2) {
            drawAlignmentPatterns(matrix, version);
        }
    }

    private static void drawPositionDetectionPatterns(QrMatrix matrix) {
        int size = matrix.getSize();

        // top-left
        drawPositionPattern(matrix, 0, 0);

        // top-rigt
        drawPositionPattern(matrix, 0, size - 7);

        // bottom-left
        drawPositionPattern(matrix, size - 7, 0);
    }

    // eye pattern for position
    private static void drawPositionPattern(QrMatrix matrix, int row, int col) {

        // outer blackl border
        for (int i = 0; i < 7; i++) {
            matrix.setModule(row + 0, col + i, true); // top row
            matrix.setModule(row + 6, col + i, true); // bottom row
            matrix.setModule(row + i, col + 0, true); // left column
            matrix.setModule(row + i, col + 6, true); // right column
        }

        // inner white
        for (int i = 1; i < 6; i++) {
            for (int j = 1; j < 6; j++) {
                matrix.setModule(row + i, col + j, false);
            }
        }

        // center black
        for (int i = 2; i < 5; i++) {
            for (int j = 2; j < 5; j++) {
                matrix.setModule(row + i, col + j, true);
            }
        }
    }

    // starts from 8, after position detection pattern and separator
    private static void drawTimingPatterns(QrMatrix matrix) {
        int size = matrix.getSize();

        for (int i = 8; i < size - 8; i++) {
            boolean isBlack = (i % 2 == 0);

            matrix.setModule(6, i, isBlack); // horizontal timing

            matrix.setModule(i, 6, isBlack); // vertical timing
        }
    }

    // only for version 2
    private static void drawAlignmentPatterns(QrMatrix matrix, int version) {

        if (version == 2) {
            drawAlignmentPattern(matrix, 18, 18);
        }
    }

    private static void drawAlignmentPattern(QrMatrix matrix, int row, int col) {

        for (int i = -2; i <= 2; i++) {
            matrix.setModule(row - 2, col + i, true); // top
            matrix.setModule(row + 2, col + i, true); // bottom
            matrix.setModule(row + i, col - 2, true); // left
            matrix.setModule(row + i, col + 2, true); // right
        }

        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                matrix.setModule(row + i, col + j, false);
            }
        }

        matrix.setModule(row, col, true);
    }
}
