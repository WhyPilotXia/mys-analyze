package o30;

/* renamed from: o30.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1219b extends o30.C1221d {
    public static final byte[] f = "Adobe".getBytes(java.nio.charset.StandardCharsets.US_ASCII);
    public static final int g = 0;
    public static final int h = 1;
    public static final int i = 2;

    public C1219b(int i2, byte[] bArr) throws java.io.IOException {
        this(i2, bArr.length, new java.io.ByteArrayInputStream(bArr));
    }

    public int v() {
        return r(11) & v60.C1740a.b;
    }

    public boolean w() {
        return b30.C0522d.B(s(), f);
    }

    public C1219b(int i2, int i3, java.io.InputStream inputStream) throws java.io.IOException {
        super(i2, i3, inputStream);
    }
}
