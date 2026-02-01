package com.atamanahmet.chromaticqrcode;

import com.atamanahmet.chromaticqrcode.qr.generator.PatternGenerator;
import com.atamanahmet.chromaticqrcode.qr.model.QrCode;

public class PatternTest {

    public static void main(String[] args) {

        // test version 1 (21x21)
        System.out.println("Version 1 QR Code: ");
        QrCode qr1 = new QrCode(1);
        PatternGenerator.drawPatterns(qr1.getMatrix(), qr1.getVersion());
        qr1.print();

        System.out.println("\n" + "-".repeat(50) + "\n");

        // test version 2 (25x25)
        System.out.println("Version 2 QR Code: ");
        QrCode qr2 = new QrCode(2);
        PatternGenerator.drawPatterns(qr2.getMatrix(), qr2.getVersion());
        qr2.print();

        System.out.println("\n" + "-".repeat(50) + "\n");

        // test version 5 (37x37) - bigger
        System.out.println("Version 5 QR Code: ");
        QrCode qr5 = new QrCode(5);
        PatternGenerator.drawPatterns(qr5.getMatrix(), qr5.getVersion());
        qr5.print();
    }
}