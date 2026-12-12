package K30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e {
    public static final java.util.logging.Logger h = java.util.logging.Logger.getLogger(K30.e.class.getName());
    public final int a;
    public final int b;
    public final int c;
    public final K30.h d;
    public byte[] e;
    public K30.f f;
    public int g;

    public e(int i, int i2, int i3, K30.h hVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = hVar;
    }

    public void a(java.io.PrintWriter printWriter, java.lang.String str) throws Z20.h, java.io.IOException {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(str);
        sb.append("tag signature: ");
        sb.append(java.lang.Integer.toHexString(this.a));
        sb.append(" (");
        int i = this.a;
        byte[] bArr = {(byte) ((i >> 24) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 8) & 255), (byte) (i & 255)};
        java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.US_ASCII;
        sb.append(new java.lang.String(bArr, charset));
        sb.append(")");
        printWriter.println(sb.toString());
        if (this.e == null) {
            printWriter.println(str + "data: " + java.util.Arrays.toString((byte[]) null));
        } else {
            printWriter.println(str + "data: " + this.e.length);
            java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
            sb2.append(str);
            sb2.append("data type signature: ");
            sb2.append(java.lang.Integer.toHexString(this.g));
            sb2.append(" (");
            int i2 = this.g;
            sb2.append(new java.lang.String(new byte[]{(byte) ((i2 >> 24) & 255), (byte) ((i2 >> 16) & 255), (byte) ((i2 >> 8) & 255), (byte) (i2 & 255)}, charset));
            sb2.append(")");
            printWriter.println(sb2.toString());
            if (this.f == null) {
                printWriter.println(str + "IccTagType : unknown");
            } else {
                printWriter.println(str + "IccTagType : " + this.f.getName());
                this.f.dump(str, this.e);
            }
        }
        printWriter.println("");
        printWriter.flush();
    }

    public void b(java.lang.String str) throws Z20.h, java.io.IOException {
        java.io.StringWriter stringWriter = new java.io.StringWriter();
        try {
            java.io.PrintWriter printWriter = new java.io.PrintWriter(stringWriter);
            try {
                a(printWriter, str);
                printWriter.flush();
                stringWriter.flush();
                h.fine(stringWriter.toString());
                printWriter.close();
                stringWriter.close();
            } finally {
            }
        } catch (java.lang.Throwable th) {
            try {
                stringWriter.close();
            } catch (java.lang.Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final K30.f c(int i) {
        for (K30.g gVar : K30.g.values()) {
            if (gVar.getSignature() == i) {
                return gVar;
            }
        }
        return null;
    }

    public void d(byte[] bArr) throws java.io.IOException {
        this.e = bArr;
        java.io.ByteArrayInputStream byteArrayInputStream = new java.io.ByteArrayInputStream(bArr);
        try {
            int iO = b30.C0522d.o("data type signature", byteArrayInputStream, "ICC: corrupt tag data", java.nio.ByteOrder.BIG_ENDIAN);
            this.g = iO;
            this.f = c(iO);
            byteArrayInputStream.close();
        } catch (java.lang.Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (java.lang.Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
