package U20;

/* renamed from: U20.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0362e extends U20.B {
    public static U20.C0362e[] i = new U20.C0362e[255];
    public final V20.AbstractC0428a c;
    public U20.B[] d;
    public int[][] e;
    public int[] f;
    public int g;
    public int[] h;

    public C0362e(int i2) {
        this(i2, U20.B.b);
    }

    public static U20.C0362e h(int i2) {
        int i3 = i2 & 255;
        if (!V20.AbstractC0428a.d(i3).j()) {
            return new U20.C0362e(i3);
        }
        U20.C0362e[] c0362eArr = i;
        if (c0362eArr[i3] == null) {
            c0362eArr[i3] = new U20.C0362e(i3);
        }
        return i[i3];
    }

    public void A(int i2, int i3) {
        if (i2 >= 0) {
            x(i2, i3);
        } else {
            x(i2 + 65536, i3);
        }
    }

    public void B(int[] iArr) {
        this.f = iArr;
    }

    @Override // U20.B
    public void a(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
        int i2 = 0;
        while (true) {
            int[] iArr = this.f;
            if (i2 >= iArr.length) {
                return;
            }
            dataOutputStream.writeByte(iArr[i2]);
            i2++;
        }
    }

    @Override // U20.B
    public U20.B[] b() {
        return this.d;
    }

    @Override // U20.B
    public void d(U20.z zVar) {
        super.d(zVar);
        if (this.d.length > 0) {
            for (int i2 = 0; i2 < this.d.length; i2++) {
                int i3 = n(i2)[1];
                if (i3 == 1) {
                    y(zVar.i(this.d[i2]), n(i2)[0]);
                } else {
                    if (i3 != 2) {
                        throw new java.lang.Error("Unhandled resolve " + this);
                    }
                    x(zVar.i(this.d[i2]), n(i2)[0]);
                }
            }
        }
    }

    @Override // U20.B
    public boolean equals(java.lang.Object obj) {
        return this == obj;
    }

    public void f(U20.C c) {
        i().c(this, c);
    }

    public void g(U20.O o, T20.q qVar, int i2) {
        i().m(this, o, i2);
    }

    @Override // U20.B
    public int hashCode() {
        return c();
    }

    public V20.AbstractC0428a i() {
        return this.c;
    }

    public int j() {
        return this.g;
    }

    public int[] k() {
        return this.h;
    }

    public int l() {
        return this.f.length;
    }

    public java.lang.String m() {
        return i().e();
    }

    public int[] n(int i2) {
        return o()[i2];
    }

    public int[][] o() {
        return this.e;
    }

    public int p() {
        return i().f();
    }

    public int[] q() {
        return this.f;
    }

    public boolean r() {
        return i().i();
    }

    public boolean s() {
        return this.c.k();
    }

    public void t(int i2) {
        this.g = i2;
    }

    @Override // U20.B
    public java.lang.String toString() {
        return i().e();
    }

    public void u(int[] iArr) {
        this.h = iArr;
    }

    public void v(U20.B[] bArr) {
        this.d = bArr;
    }

    public void w(int[][] iArr) {
        this.e = iArr;
    }

    public void x(int i2, int i3) {
        int iB = i().b();
        int length = i().g().length;
        if (iB < 1) {
            throw new java.lang.Error("Trying to rewrite " + this + " that has no rewrite");
        }
        int i4 = iB + i3;
        int i5 = i4 + 1;
        if (i5 <= length) {
            int[] iArr = this.f;
            iArr[i4] = (65280 & i2) >> 8;
            iArr[i5] = i2 & 255;
        } else {
            throw new java.lang.Error("Trying to rewrite " + this + " with an int at position " + i3 + " but this won't fit in the rewrite array");
        }
    }

    public void y(int i2, int i3) {
        int iB = i().b();
        int iL = i().l();
        if (iB < 1) {
            throw new java.lang.Error("Trying to rewrite " + this + " that has no rewrite");
        }
        int i4 = iB + i3;
        if (i4 <= iL) {
            this.f[i4] = i2 & 255;
            return;
        }
        throw new java.lang.Error("Trying to rewrite " + this + " with an byte at position " + i3 + " but this won't fit in the rewrite array");
    }

    public void z(int[] iArr) {
        int iB = i().b();
        int iL = i().l();
        if (iB < 1) {
            throw new java.lang.Error("Trying to rewrite " + this + " that has no rewrite");
        }
        if (iL == iArr.length) {
            for (int i2 = 0; i2 < iL; i2++) {
                this.f[i2 + iB] = iArr[i2] & 255;
            }
            return;
        }
        throw new java.lang.Error("Trying to rewrite " + this + " with " + iArr.length + " but bytecode has length " + this.c.l());
    }

    public C0362e(int i2, U20.B[] bArr) {
        this.g = -1;
        V20.AbstractC0428a abstractC0428aD = V20.AbstractC0428a.d(i2);
        this.c = abstractC0428aD;
        this.f = abstractC0428aD.h();
        this.d = bArr;
    }
}
