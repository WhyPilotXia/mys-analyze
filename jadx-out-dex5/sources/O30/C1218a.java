package o30;

/* renamed from: o30.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1218a extends o30.C1221d {
    public C1218a(int i, byte[] bArr) throws java.io.IOException {
        this(i, bArr.length, new java.io.ByteArrayInputStream(bArr));
    }

    public boolean v() {
        return new n30.C1177d().q(s());
    }

    public n30.k w(Z20.o oVar) throws Z20.h, java.io.IOException {
        if (v()) {
            return new n30.C1177d().v(s(), oVar);
        }
        return null;
    }

    public C1218a(int i, int i2, java.io.InputStream inputStream) throws java.io.IOException {
        super(i, i2, inputStream);
    }
}
