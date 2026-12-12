package b30;

/* renamed from: b30.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0521c {
    public static final java.util.logging.Logger b = java.util.logging.Logger.getLogger(b30.C0521c.class.getName());
    public java.nio.ByteOrder a;

    public C0521c(java.nio.ByteOrder byteOrder) {
        java.nio.ByteOrder byteOrder2 = java.nio.ByteOrder.BIG_ENDIAN;
        this.a = byteOrder;
    }

    public final void e(java.io.PrintWriter printWriter, java.lang.String str, int i, int i2) {
        printWriter.print(str + ": " + i + " (");
        int i3 = i;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 > 0) {
                printWriter.print(",");
            }
            int i5 = i3 & 255;
            printWriter.print(((char) i5) + " [" + i5 + "]");
            i3 >>= 8;
        }
        printWriter.println(") [0x" + java.lang.Integer.toHexString(i) + org.slf4j.helpers.c.f + java.lang.Integer.toBinaryString(i) + "]");
        printWriter.flush();
    }

    public final void f(java.lang.String str, int i, int i2) throws java.io.IOException {
        try {
            java.io.StringWriter stringWriter = new java.io.StringWriter();
            try {
                java.io.PrintWriter printWriter = new java.io.PrintWriter(stringWriter);
                try {
                    e(printWriter, str, i, i2);
                    printWriter.flush();
                    stringWriter.flush();
                    b.fine(stringWriter.toString());
                    printWriter.close();
                    stringWriter.close();
                } finally {
                }
            } finally {
            }
        } catch (java.io.IOException e) {
            b.log(java.util.logging.Level.SEVERE, e.getMessage(), (java.lang.Throwable) e);
        }
    }

    public java.nio.ByteOrder j() {
        return this.a;
    }

    public void n(java.nio.ByteOrder byteOrder) {
        this.a = byteOrder;
    }

    public C0521c() {
        this.a = java.nio.ByteOrder.BIG_ENDIAN;
    }
}
