package org.apache.commons.imaging.formats.png;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d {
    public static final java.util.logging.Logger b = java.util.logging.Logger.getLogger(org.apache.commons.imaging.formats.png.d.class.getName());
    public final int[] a;

    public d(double d, double d2) {
        java.util.logging.Logger logger = b;
        if (logger.isLoggable(java.util.logging.Level.FINEST)) {
            logger.finest("src_gamma: " + d);
            logger.finest("dst_gamma: " + d2);
        }
        this.a = new int[256];
        for (int i = 0; i < 256; i++) {
            this.a[i] = c(i, d, d2);
            java.util.logging.Logger logger2 = b;
            if (logger2.isLoggable(java.util.logging.Level.FINEST)) {
                logger2.finest("lookup_table[" + i + "]: " + this.a[i]);
            }
        }
    }

    public int a(int i) {
        int i2 = (-16777216) & i;
        int iB = b((i >> 16) & 255);
        int iB2 = b((i >> 8) & 255);
        return (b(i & 255) & 255) | i2 | ((iB & 255) << 16) | ((iB2 & 255) << 8);
    }

    public int b(int i) {
        return this.a[i];
    }

    public final int c(int i, double d, double d2) {
        return (int) java.lang.Math.round(java.lang.Math.pow(i / 255.0d, d / d2) * 255.0d);
    }
}
