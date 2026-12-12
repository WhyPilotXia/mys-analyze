package v30;

/* renamed from: v30.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1649d {
    public static final java.util.logging.Logger f = java.util.logging.Logger.getLogger(v30.C1649d.class.getName());
    public final v30.C1648c a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public C1649d(v30.C1648c c1648c, int i, int i2, int i3, int i4) {
        this.a = c1648c;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    public void a() throws java.io.IOException {
        try {
            java.io.StringWriter stringWriter = new java.io.StringWriter();
            try {
                java.io.PrintWriter printWriter = new java.io.PrintWriter(stringWriter);
                try {
                    b(printWriter);
                    printWriter.flush();
                    stringWriter.flush();
                    f.fine(stringWriter.toString());
                    printWriter.close();
                    stringWriter.close();
                } finally {
                }
            } finally {
            }
        } catch (java.io.IOException e) {
            f.log(java.util.logging.Level.SEVERE, e.getMessage(), (java.lang.Throwable) e);
        }
    }

    public void b(java.io.PrintWriter printWriter) {
        printWriter.println("");
        printWriter.println("ImageContents");
        printWriter.println("Compression: " + this.e + " (" + java.lang.Integer.toHexString(this.e) + ")");
        printWriter.println("ColorModeDataLength: " + this.b + " (" + java.lang.Integer.toHexString(this.b) + ")");
        printWriter.println("ImageResourcesLength: " + this.c + " (" + java.lang.Integer.toHexString(this.c) + ")");
        printWriter.println("LayerAndMaskDataLength: " + this.d + " (" + java.lang.Integer.toHexString(this.d) + ")");
        printWriter.println("");
        printWriter.flush();
    }
}
