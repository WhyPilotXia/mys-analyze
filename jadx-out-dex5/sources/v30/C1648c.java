package v30;

/* renamed from: v30.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1648c {
    public static final java.util.logging.Logger h = java.util.logging.Logger.getLogger(v30.C1648c.class.getName());
    public final int a;
    public final byte[] b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    public C1648c(int i, byte[] bArr, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.b = (byte[]) bArr.clone();
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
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
                    h.fine(stringWriter.toString());
                    printWriter.close();
                    stringWriter.close();
                } finally {
                }
            } finally {
            }
        } catch (java.io.IOException e) {
            h.log(java.util.logging.Level.SEVERE, e.getMessage(), (java.lang.Throwable) e);
        }
    }

    public void b(java.io.PrintWriter printWriter) {
        printWriter.println("");
        printWriter.println("Header");
        printWriter.println("Version: " + this.a + " (" + java.lang.Integer.toHexString(this.a) + ")");
        printWriter.println("Channels: " + this.c + " (" + java.lang.Integer.toHexString(this.c) + ")");
        printWriter.println("Rows: " + this.d + " (" + java.lang.Integer.toHexString(this.d) + ")");
        printWriter.println("Columns: " + this.e + " (" + java.lang.Integer.toHexString(this.e) + ")");
        printWriter.println("Depth: " + this.f + " (" + java.lang.Integer.toHexString(this.f) + ")");
        printWriter.println("Mode: " + this.g + " (" + java.lang.Integer.toHexString(this.g) + ")");
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("Reserved: ");
        sb.append(this.b.length);
        printWriter.println(sb.toString());
        printWriter.println("");
        printWriter.flush();
    }

    public byte[] c() {
        return (byte[]) this.b.clone();
    }
}
