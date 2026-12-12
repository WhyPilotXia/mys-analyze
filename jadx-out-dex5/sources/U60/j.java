package u60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class j extends u60.l {
    public final java.lang.String c;
    public final byte[] d;

    public j(java.lang.String str) {
        this.c = str;
        this.d = e60.C0805v.b(str);
    }

    public static u60.j f(java.lang.String str) {
        if (str.length() != 0) {
            return new u60.j(str);
        }
        throw new java.lang.IllegalArgumentException(P50.a.d().E3);
    }

    @Override // u60.l
    /* renamed from: a */
    public u60.l clone() {
        return this;
    }

    @Override // u60.l
    public boolean b(t60.C1601g c1601g) throws java.io.IOException {
        if (c1601g.e1()) {
            return true;
        }
        byte[] bArr = this.d;
        return c1601g.U0(bArr, bArr.length);
    }

    @Override // u60.l
    public boolean e() {
        return true;
    }
}
