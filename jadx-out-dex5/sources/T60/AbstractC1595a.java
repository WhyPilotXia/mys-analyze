package t60;

/* renamed from: t60.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1595a {
    public static final int i = 128;
    public static final byte[] j = new byte[20];
    public final t60.AbstractC1595a a;
    public t60.AbstractC1595a b;
    public D50.d c;
    public int d;
    public int e;
    public byte[] f;
    public final int g;
    public int h;

    public AbstractC1595a() {
        this.a = null;
        this.f = new byte[128];
        this.g = 0;
    }

    public static int a(t60.AbstractC1595a abstractC1595a, t60.AbstractC1595a abstractC1595a2) {
        while (true) {
            t60.AbstractC1595a abstractC1595a3 = abstractC1595a.a;
            abstractC1595a2 = abstractC1595a2.a;
            if (abstractC1595a3 == null || abstractC1595a2 == null) {
                return 0;
            }
            if (abstractC1595a3.b == abstractC1595a2.b) {
                return abstractC1595a.g;
            }
            abstractC1595a = abstractC1595a3;
        }
    }

    public boolean A() {
        return false;
    }

    public boolean B() {
        return false;
    }

    public abstract void C(int i2) throws H50.C0247h;

    public int D(t60.AbstractC1595a abstractC1595a) {
        return E(abstractC1595a, abstractC1595a.e);
    }

    public int E(t60.AbstractC1595a abstractC1595a, int i2) {
        int iA = a(this, abstractC1595a);
        return G(abstractC1595a.f, iA, abstractC1595a.h, i2, iA);
    }

    public int F(byte[] bArr, int i2, int i3, int i4) {
        return G(bArr, i2, i3, i4, 0);
    }

    public final int G(byte[] bArr, int i2, int i3, int i4, int i5) {
        return v60.J.a(this.f, i5, this.h, this.e, bArr, i2, i3, i4);
    }

    public void H() throws H50.C0247h {
        while (!j()) {
            b(1);
        }
    }

    public final void I(int i2, int i3) {
        byte[] bArr = this.f;
        byte[] bArr2 = new byte[i2];
        java.lang.System.arraycopy(bArr, 0, bArr2, 0, i3);
        for (t60.AbstractC1595a abstractC1595a = this; abstractC1595a != null && abstractC1595a.f == bArr; abstractC1595a = abstractC1595a.a) {
            abstractC1595a.f = bArr2;
        }
    }

    public void J() throws H50.C0247h {
        C(1);
    }

    public void K() {
    }

    public abstract void b(int i2) throws H50.C0247h;

    public t60.C1597c c() {
        return new t60.C1597c(this);
    }

    public abstract t60.AbstractC1595a d(e60.V v) throws java.io.IOException;

    public t60.AbstractC1595a e(e60.V v, e60.I i2) throws java.io.IOException {
        return d(v);
    }

    public void f(int i2, int i3) {
        byte[] bArr = this.f;
        if (bArr.length >= i2) {
            return;
        }
        int length = bArr.length;
        while (length < i2 && length > 0) {
            length <<= 1;
        }
        I(length, i3);
    }

    public abstract boolean g();

    public boolean h(java.lang.String str) throws H50.C0247h {
        return i(e60.C0805v.b(str));
    }

    public boolean i(byte[] bArr) throws H50.C0247h {
        while (!g()) {
            int iG = G(bArr, 0, bArr.length, 0, this.g);
            if (iG == 0) {
                return true;
            }
            if (iG > 0) {
                return false;
            }
            C(1);
        }
        return false;
    }

    public abstract boolean j();

    public e60.AbstractC0773A k() {
        return e60.AbstractC0773A.e(this.e);
    }

    public e60.M l() {
        return e60.M.w0(x(), z());
    }

    public void m(e60.I i2) {
        i2.H0(x(), z());
    }

    public byte[] n() {
        return this.f;
    }

    public int o() {
        int i2 = 0;
        for (int iMax = java.lang.Math.max(0, this.h - 16); iMax < this.h; iMax++) {
            byte b = this.f[iMax];
            if (b != 32) {
                i2 = (i2 >>> 2) + (b << 24);
            }
        }
        return i2;
    }

    public int p() {
        return this.h;
    }

    public java.lang.String q() {
        return t60.C1601g.u1(this);
    }

    public int r() {
        return this.e;
    }

    public void s(byte[] bArr, int i2) {
        byte[] bArr2 = this.f;
        int i3 = this.g;
        java.lang.System.arraycopy(bArr2, i3, bArr, i2, this.h - i3);
    }

    public int t() {
        return this.h - this.g;
    }

    public java.lang.String toString() {
        return getClass().getSimpleName() + "[" + q() + "]";
    }

    public int u() {
        return this.g;
    }

    public void v(int i2) {
        I(this.f.length << 1, i2);
    }

    public abstract boolean w();

    public abstract byte[] x();

    public boolean y(t60.AbstractC1595a abstractC1595a) {
        return e60.M.l0(x(), z(), abstractC1595a.x(), abstractC1595a.z());
    }

    public abstract int z();

    public AbstractC1595a(java.lang.String str) {
        this.a = null;
        if (str != null && str.length() > 0) {
            java.nio.ByteBuffer byteBufferEncode = java.nio.charset.StandardCharsets.UTF_8.encode(java.nio.CharBuffer.wrap(str));
            int iLimit = byteBufferEncode.limit();
            this.h = iLimit;
            byte[] bArr = new byte[java.lang.Math.max(128, iLimit + 1)];
            this.f = bArr;
            byteBufferEncode.get(bArr, 0, this.h);
            byte[] bArr2 = this.f;
            int i2 = this.h;
            if (bArr2[i2 - 1] != 47) {
                this.h = i2 + 1;
                bArr2[i2] = 47;
            }
            this.g = this.h;
            return;
        }
        this.f = new byte[128];
        this.g = 0;
    }

    public AbstractC1595a(byte[] bArr) {
        this.a = null;
        if (bArr != null && bArr.length > 0) {
            int length = bArr.length;
            this.h = length;
            byte[] bArr2 = new byte[java.lang.Math.max(128, length + 1)];
            this.f = bArr2;
            java.lang.System.arraycopy(bArr, 0, bArr2, 0, this.h);
            byte[] bArr3 = this.f;
            int i2 = this.h;
            if (bArr3[i2 - 1] != 47) {
                this.h = i2 + 1;
                bArr3[i2] = 47;
            }
            this.g = this.h;
            return;
        }
        this.f = new byte[128];
        this.g = 0;
    }

    public AbstractC1595a(t60.AbstractC1595a abstractC1595a) {
        this.a = abstractC1595a;
        byte[] bArr = abstractC1595a.f;
        this.f = bArr;
        int i2 = abstractC1595a.h;
        int i3 = i2 + 1;
        this.g = i3;
        if (i3 > bArr.length) {
            v(i2);
        }
        this.f[i2] = 47;
    }

    public AbstractC1595a(t60.AbstractC1595a abstractC1595a, byte[] bArr, int i2) {
        this.a = abstractC1595a;
        this.f = bArr;
        this.g = i2;
    }
}
