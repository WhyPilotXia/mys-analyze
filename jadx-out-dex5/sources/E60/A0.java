package e60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class A0 {
    public byte[] a;
    public int b;
    public v60.h0.d c;

    public A0() {
        this(8192);
    }

    public static int j(e60.AbstractC0773A abstractC0773A, int i) {
        return abstractC0773A.c() + i + 22;
    }

    public void a(java.lang.String str, e60.AbstractC0773A abstractC0773A, e60.AbstractC0782b abstractC0782b) {
        h(e60.C0805v.b(str), abstractC0773A, abstractC0782b);
    }

    public void b(java.lang.String str, m60.E e) {
        a(str, e60.AbstractC0773A.l, e);
    }

    public void c(java.lang.String str, m60.F f) {
        a(str, e60.AbstractC0773A.n, f);
    }

    public void d(java.lang.String str, m60.N n) {
        a(str, e60.AbstractC0773A.j, n);
    }

    public void e(byte[] bArr, int i, int i2, e60.AbstractC0773A abstractC0773A, e60.AbstractC0782b abstractC0782b) {
        f(bArr, i, i2, abstractC0773A, abstractC0782b, false);
    }

    public void f(byte[] bArr, int i, int i2, e60.AbstractC0773A abstractC0773A, e60.AbstractC0782b abstractC0782b, boolean z) {
        if (i2 == 0 && !z) {
            throw new java.lang.IllegalArgumentException(P50.a.d().y6);
        }
        if (k(bArr, i, i2, abstractC0773A)) {
            abstractC0782b.n(this.a, this.b);
            this.b += 20;
        } else {
            try {
                l(bArr, i, i2, abstractC0773A);
                abstractC0782b.f(this.c);
            } catch (java.io.IOException e) {
                throw new java.lang.RuntimeException(e);
            }
        }
    }

    public void g(byte[] bArr, int i, int i2, e60.AbstractC0773A abstractC0773A, byte[] bArr2, int i3) {
        if (k(bArr, i, i2, abstractC0773A)) {
            java.lang.System.arraycopy(bArr2, i3, this.a, this.b, 20);
            this.b += 20;
        } else {
            try {
                l(bArr, i, i2, abstractC0773A);
                this.c.write(bArr2, i3, 20);
            } catch (java.io.IOException e) {
                throw new java.lang.RuntimeException(e);
            }
        }
    }

    public void h(byte[] bArr, e60.AbstractC0773A abstractC0773A, e60.AbstractC0782b abstractC0782b) {
        e(bArr, 0, bArr.length, abstractC0773A, abstractC0782b);
    }

    public e60.M i(e60.T t) {
        byte[] bArr = this.a;
        if (bArr != null) {
            return t.e(2, bArr, 0, this.b);
        }
        try {
            return t.c(2, this.c.f(), this.c.g());
        } catch (java.io.IOException e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    public final boolean k(byte[] bArr, int i, int i2, e60.AbstractC0773A abstractC0773A) {
        byte[] bArr2 = this.a;
        if (bArr2 == null || bArr2.length < this.b + j(abstractC0773A, i2)) {
            return false;
        }
        abstractC0773A.b(this.a, this.b);
        int iC = this.b + abstractC0773A.c();
        byte[] bArr3 = this.a;
        int i3 = iC + 1;
        this.b = i3;
        bArr3[iC] = 32;
        java.lang.System.arraycopy(bArr, i, bArr3, i3, i2);
        int i4 = this.b + i2;
        byte[] bArr4 = this.a;
        this.b = i4 + 1;
        bArr4[i4] = 0;
        return true;
    }

    public final void l(byte[] bArr, int i, int i2, e60.AbstractC0773A abstractC0773A) throws java.io.IOException {
        if (this.a != null) {
            v60.h0.d dVar = new v60.h0.d(Integer.MAX_VALUE);
            this.c = dVar;
            dVar.write(this.a, 0, this.b);
            this.a = null;
        }
        abstractC0773A.a(this.c);
        this.c.write(32);
        this.c.write(bArr, i, i2);
        this.c.write(0);
    }

    public e60.M m(e60.T t) throws java.io.IOException {
        byte[] bArr = this.a;
        return bArr != null ? t.o(2, bArr, 0, this.b) : t.g(2, this.c.f(), this.c.g());
    }

    public byte[] n() {
        byte[] bArr = this.a;
        if (bArr == null) {
            try {
                return this.c.x();
            } catch (java.io.IOException e) {
                throw new java.lang.RuntimeException(e);
            }
        }
        int i = this.b;
        byte[] bArr2 = new byte[i];
        java.lang.System.arraycopy(bArr, 0, bArr2, 0, i);
        return bArr2;
    }

    public java.lang.String toString() {
        byte[] bArrN = n();
        t60.C1596b c1596b = new t60.C1596b();
        c1596b.W(bArrN);
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("Tree={");
        if (!c1596b.g()) {
            sb.append('\n');
            try {
                new e60.K().p(bArrN);
            } catch (H50.C0247h e) {
                sb.append("*** ERROR: ");
                sb.append(e.getMessage());
                sb.append(b60.C0535b.h);
                sb.append('\n');
            }
        }
        while (!c1596b.g()) {
            e60.AbstractC0773A abstractC0773AK = c1596b.k();
            sb.append(abstractC0773AK);
            sb.append(' ');
            sb.append(e60.C0805v.g(abstractC0773AK.g()));
            sb.append(' ');
            sb.append(c1596b.l().Q());
            sb.append(' ');
            sb.append(c1596b.q());
            sb.append('\n');
            c1596b.S();
        }
        sb.append("}");
        return sb.toString();
    }

    public A0(int i) {
        this.a = new byte[i];
    }
}
