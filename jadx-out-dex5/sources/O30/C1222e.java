package o30;

/* renamed from: o30.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1222e extends o30.AbstractC1225h {
    public C1222e(int i, byte[] bArr) {
        super(i, bArr);
    }

    @Override // o30.AbstractC1227j
    public java.lang.String getDescription() {
        java.lang.String strU;
        try {
            strU = u("UTF-8");
        } catch (java.io.UnsupportedEncodingException unused) {
            strU = "";
        }
        return "COM (" + strU + ")";
    }

    public byte[] v() {
        return s();
    }

    public C1222e(int i, int i2, java.io.InputStream inputStream) throws java.io.IOException {
        super(i, i2, inputStream);
    }
}
