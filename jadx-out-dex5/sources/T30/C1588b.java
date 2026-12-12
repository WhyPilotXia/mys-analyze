package t30;

/* renamed from: t30.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1588b extends t30.AbstractC1587a {
    public final int d;

    public C1588b(byte[] bArr) throws java.io.IOException {
        super(bArr);
        this.d = b30.C0522d.m("transparentColor", new java.io.ByteArrayInputStream(bArr), "tRNS: Missing transparentColor", j());
    }

    @Override // t30.AbstractC1587a
    public int o(int i, int i2) throws Z20.h, java.io.IOException {
        if (i2 != this.d) {
            return i;
        }
        return 0;
    }
}
