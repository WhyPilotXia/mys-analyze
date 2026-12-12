package t30;

/* renamed from: t30.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1589c extends t30.AbstractC1587a {
    public C1589c(byte[] bArr) {
        super(bArr);
    }

    @Override // t30.AbstractC1587a
    public int o(int i, int i2) throws Z20.h, java.io.IOException {
        int iQ = q();
        if (i2 >= iQ) {
            return i;
        }
        if (i2 >= 0 && i2 <= iQ) {
            return (i & X50.r.q) | ((p(i2) & v60.C1740a.b) << 24);
        }
        throw new Z20.h("TransparencyFilterIndexedColor index: " + i2 + ", bytes.length: " + iQ);
    }
}
