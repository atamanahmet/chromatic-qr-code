package com.atamanahmet.chromaticqrcode;

import com.atamanahmet.chromaticqrcode.qr.model.QrMatrix;

public class QrMatrixTest {
    public static void main(String[] args) {

        int testSize = 25;

        int lastIndex = testSize - 1;

        QrMatrix matrix = new QrMatrix(testSize);

        System.out.println("emnpty matrix:");
        matrix.print();

        System.out.println("\n black diagonal line:");
        for (int i = 0; i <= lastIndex; i++) {
            matrix.setModule(i, i, true);
        }
        matrix.print();

        System.out.println("\n black border:");
        matrix.clear();
        for (int i = 0; i <= lastIndex; i++) {
            matrix.setModule(0, i, true); // top
            matrix.setModule(lastIndex, i, true); // bottom
            matrix.setModule(i, 0, true); // left
            matrix.setModule(i, lastIndex, true); // right
        }
        matrix.print();

        System.out.println("\n checkboard:");
        matrix.clear();
        for (int row = 0; row <= lastIndex; row++) {
            for (int col = 0; col <= lastIndex; col++) {

                boolean isBlack = (row + col) % 2 == 0;
                matrix.setModule(row, col, isBlack);
            }
        }
        matrix.print();

        System.out.println("\n vertical only:");
        matrix.clear();
        for (int row = 0; row <= lastIndex; row++) {
            for (int col = 0; col <= lastIndex; col++) {
                boolean isBlack = col % 2 == 0;
                matrix.setModule(row, col, isBlack);
            }
        }
        matrix.print();

        System.out.println("\n getModule test:");
        System.out.println("Position [0][0] is black: " + matrix.getModule(0, 0));
        System.out.println("Position [" + lastIndex / 2 + "][" + lastIndex / 2 + "] is black: "
                + matrix.getModule(lastIndex / 2, lastIndex / 2));
    }
}
