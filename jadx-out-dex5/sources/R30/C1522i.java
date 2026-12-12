package r30;

/* renamed from: r30.i, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1522i extends r30.C1514a {
    public final double l;
    public final double m;
    public final int n;

    public C1522i(int i, int i2, int i3, byte[] bArr) throws Z20.h {
        super(i, i2, i3, bArr);
        byte b = bArr[0];
        this.n = b;
        if (b != 1 && b != 2) {
            throw new Z20.h("PNG sCAL invalid unit specifier: " + ((int) b));
        }
        int iD = b30.C0522d.d(bArr);
        if (iD < 0) {
            throw new Z20.h("PNG sCAL x and y axis value separator not found.");
        }
        java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.ISO_8859_1;
        this.l = r(new java.lang.String(bArr, 1, iD - 1, charset));
        int i4 = iD + 1;
        if (i4 >= i) {
            throw new Z20.h("PNG sCAL chunk missing the y axis value.");
        }
        this.m = r(new java.lang.String(bArr, i4, i - i4, charset));
    }

    public final double r(java.lang.String str) throws Z20.h {
        try {
            return java.lang.Double.parseDouble(str);
        } catch (java.lang.NumberFormatException unused) {
            throw new Z20.h("PNG sCAL error reading axis value - " + str);
        }
    }
}
