package o30;

/* renamed from: o30.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1220c extends o30.C1221d implements java.lang.Comparable<o30.C1220c> {
    public final byte[] f;
    public final int g;
    public final int h;

    public C1220c(int i, byte[] bArr) throws Z20.h, java.io.IOException {
        this(i, bArr.length, new java.io.ByteArrayInputStream(bArr));
    }

    public boolean equals(java.lang.Object obj) {
        return (obj instanceof o30.C1220c) && this.g == ((o30.C1220c) obj).g;
    }

    public int hashCode() {
        return this.g;
    }

    @Override // java.lang.Comparable
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public int compareTo(o30.C1220c c1220c) {
        return this.g - c1220c.g;
    }

    public byte[] w() {
        return (byte[]) this.f.clone();
    }

    public C1220c(int i, int i2, java.io.InputStream inputStream) throws Z20.h, java.io.IOException {
        super(i, i2, inputStream);
        byte[] bArrS = s();
        b30.C0520b c0520b = k30.C1073a.U;
        if (!b30.C0522d.A(bArrS, c0520b)) {
            this.g = -1;
            this.h = -1;
            this.f = null;
        } else {
            java.io.ByteArrayInputStream byteArrayInputStream = new java.io.ByteArrayInputStream(s());
            b30.C0522d.p(byteArrayInputStream, c0520b, "Not a Valid App2 Segment: missing ICC Profile label");
            this.g = b30.C0522d.r("curMarker", byteArrayInputStream, "Not a valid App2 Marker");
            this.h = b30.C0522d.r("numMarkers", byteArrayInputStream, "Not a valid App2 Marker");
            this.f = b30.C0522d.u("App2 Data", byteArrayInputStream, (i2 - c0520b.d()) - 2, "Invalid App2 Segment: insufficient data");
        }
    }
}
