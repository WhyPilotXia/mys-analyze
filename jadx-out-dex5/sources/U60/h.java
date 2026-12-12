package u60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class h extends u60.l {
    public final java.lang.String c;
    public final byte[] d;

    public h(java.lang.String str) {
        this.c = str;
        this.d = e60.C0805v.b(str);
    }

    public static u60.h g(java.lang.String str) {
        while (str.endsWith(K50.c.r)) {
            str = str.substring(0, str.length() - 1);
        }
        if (str.length() != 0) {
            return new u60.h(str);
        }
        throw new java.lang.IllegalArgumentException(P50.a.d().E3);
    }

    @Override // u60.l
    public boolean b(t60.C1601g c1601g) {
        return c(c1601g) <= 0;
    }

    @Override // u60.l
    public int c(t60.C1601g c1601g) {
        byte[] bArr = this.d;
        return c1601g.M0(bArr, bArr.length);
    }

    @Override // u60.l
    public boolean e() {
        for (byte b : this.d) {
            if (b == 47) {
                return true;
            }
        }
        return false;
    }

    @Override // u60.l
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public u60.h clone() {
        return this;
    }

    public java.lang.String h() {
        return this.c;
    }

    public boolean i(t60.C1601g c1601g) {
        return this.d.length == c1601g.l0();
    }

    @Override // u60.l
    public java.lang.String toString() {
        return "PATH(\"" + this.c + "\")";
    }
}
