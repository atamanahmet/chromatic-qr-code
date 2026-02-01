package com.atamanahmet.chromaticqrcode.qr.model;

import lombok.Getter;

@Getter
public class QrMatrix {

    private final boolean[][] modules;

    private final int size;

    public QrMatrix(int size) {
        this.size = size;
        this.modules = new boolean[size][size]; // default all white- 0/false
    }

    public void setModule(int row, int col, boolean isBlack) {

        if (isValidPosition(row, col)) {
            modules[row][col] = isBlack;
        } else {
            throw new IllegalArgumentException(
                    String.format("Invalid position: (%d, %d) for size %d", row, col, size));
        }
    }

    public boolean[][] getModules() {
        boolean[][] copyModule = new boolean[size][size];
        for (int i = 0; i < size; i++) {
            System.arraycopy(modules[i], 0, copyModule[i], 0, size);
        }
        return copyModule;
    }

    public boolean getModule(int row, int col) {
        if (isValidPosition(row, col)) {
            return modules[row][col];
        }
        return false;
    }

    private boolean isValidPosition(int row, int col) {
        return row >= 0 && row < size && col >= 0 && col < size;
    }

    public void print() {

        for (int row = 0; row < size; row++) {

            for (int col = 0; col < size; col++) {

                System.out.print(modules[row][col] ? "██" : "░░");
            }
            System.out.println();
        }
    }

    public void clear() {
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                modules[row][col] = false;
            }
        }
    }
}
