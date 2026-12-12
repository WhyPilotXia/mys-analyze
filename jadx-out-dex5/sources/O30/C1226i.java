package o30;

/* renamed from: o30.i, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1226i extends o30.AbstractC1227j {
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;

    public C1226i(int i, byte[] bArr) throws Z20.h, java.io.IOException {
        this(i, bArr.length, new java.io.ByteArrayInputStream(bArr));
    }

    @Override // o30.AbstractC1227j
    public java.lang.String getDescription() {
        return "JFIF (" + p() + ")";
    }

    public C1226i(int i, int i2, java.io.InputStream inputStream) throws Z20.h, java.io.IOException {
        super(i, i2);
        b30.C0520b c0520b = k30.C1073a.b;
        byte[] bArrS = b30.C0522d.s(inputStream, c0520b.d());
        if (!c0520b.a(bArrS) && !k30.C1073a.c.a(bArrS)) {
            throw new Z20.h("Not a Valid JPEG File: missing JFIF string");
        }
        this.e = b30.C0522d.r("JFIF_major_version", inputStream, "Not a Valid JPEG File");
        this.f = b30.C0522d.r("JFIF_minor_version", inputStream, "Not a Valid JPEG File");
        this.g = b30.C0522d.r("density_units", inputStream, "Not a Valid JPEG File");
        this.h = b30.C0522d.m("x_density", inputStream, "Not a Valid JPEG File", j());
        this.i = b30.C0522d.m("y_density", inputStream, "Not a Valid JPEG File", j());
        byte bR = b30.C0522d.r("x_thumbnail", inputStream, "Not a Valid JPEG File");
        this.j = bR;
        byte bR2 = b30.C0522d.r("y_thumbnail", inputStream, "Not a Valid JPEG File");
        this.k = bR2;
        int i3 = bR * bR2;
        this.l = i3;
        if (i3 > 0) {
            b30.C0522d.y(inputStream, i3, "Not a Valid JPEG File: missing thumbnail");
        }
    }
}
