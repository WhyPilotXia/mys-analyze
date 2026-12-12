package o30;

/* renamed from: o30.h, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1225h extends o30.AbstractC1227j {
    public final byte[] e;

    public AbstractC1225h(int i, int i2, java.io.InputStream inputStream) throws java.io.IOException {
        super(i, i2);
        this.e = b30.C0522d.u("Segment Data", inputStream, i2, "Invalid Segment: insufficient data");
    }

    @Override // o30.AbstractC1227j
    public void o(java.io.PrintWriter printWriter) {
        q(printWriter, 0);
    }

    public void q(java.io.PrintWriter printWriter, int i) {
        int i2;
        for (int i3 = 0; i3 < 50 && (i2 = i3 + i) < this.e.length; i3++) {
            e(printWriter, b60.C0535b.g + i2, this.e[i2], 1);
        }
    }

    public byte r(int i) {
        return this.e[i];
    }

    public byte[] s() {
        return (byte[]) this.e.clone();
    }

    public java.lang.String u(java.lang.String str) throws java.io.UnsupportedEncodingException {
        return new java.lang.String(this.e, str);
    }

    public AbstractC1225h(int i, byte[] bArr) {
        super(i, bArr.length);
        this.e = (byte[]) bArr.clone();
    }
}
