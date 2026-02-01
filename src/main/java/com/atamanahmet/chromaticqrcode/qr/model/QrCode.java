package com.atamanahmet.chromaticqrcode.qr.model;

import lombok.Data;
// import lombok.Getter;
// import lombok.Setter;

@Data
public class QrCode {

    private final QrMatrix matrix;

    // size calculated with version
    // for now only vewrsion 2
    private final int version;

    private String data;

    public QrCode(int version) {
        if (version < 1 || version > 10) {
            throw new IllegalArgumentException("Version must be between 1 and 10");
        }

        this.version = version;
        this.matrix = new QrMatrix(calculateSize(version));
        this.data = "";
    }

    private int calculateSize(int version) {
        return 21 + (version - 1) * 4;
    }

    public void print() {
        System.out.println(
                "QR Code - Version " + version +
                        " (" + this.matrix.getSize() + "x" + this.matrix.getSize() + ")");

        System.out.println("Data: " + (data.isEmpty() ? "(empty data)" : data));

        matrix.print();
    }
}
