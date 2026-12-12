package U50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class K0 implements java.io.Serializable, e60.k0 {
    public static final long e = 1;
    public e60.M a;
    public e60.M b;
    public e60.X c;
    public java.lang.String d;

    public K0(byte[] bArr, int i) {
        this.a = e60.M.K0(bArr, i);
        int i2 = i + 41;
        if (bArr[i + 40] != 32) {
            throw new java.lang.IllegalArgumentException(P50.a.d().s9);
        }
        this.b = e60.M.K0(bArr, i2);
        int i3 = i + 81;
        int i4 = i + 82;
        if (bArr[i3] != 32) {
            throw new java.lang.IllegalArgumentException(P50.a.d().s9);
        }
        this.c = v60.O.J(bArr, i4);
        int iW = v60.O.w(bArr, i4, '\t');
        if (iW >= bArr.length) {
            this.d = "";
        } else {
            int iX = v60.O.x(bArr, iW);
            this.d = iX > iW ? v60.O.i(bArr, iW, iX - 1) : "";
        }
    }

    @Override // e60.k0
    public java.lang.String c() {
        return this.d;
    }

    @Override // e60.k0
    public e60.M d() {
        return this.b;
    }

    @Override // e60.k0
    public e60.M e() {
        return this.a;
    }

    @Override // e60.k0
    public e60.X f() {
        return this.c;
    }

    @Override // e60.k0
    public e60.InterfaceC0800p g() {
        if (c().startsWith(U50.C0391h.c)) {
            return new U50.C0391h(this);
        }
        return null;
    }

    public java.lang.String toString() {
        return "Entry[" + this.a.Q() + org.slf4j.helpers.c.f + this.b.Q() + org.slf4j.helpers.c.f + f() + org.slf4j.helpers.c.f + c() + "]";
    }
}
