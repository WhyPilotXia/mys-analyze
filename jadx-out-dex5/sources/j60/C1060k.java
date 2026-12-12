package j60;

/* renamed from: j60.k, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1060k extends t60.C1596b {
    public final int q;
    public final int r;
    public j60.C1054e s;
    public j60.C1054e t;

    public C1060k(e60.C0780a c0780a, e60.V v, e60.M m) throws java.io.IOException {
        super(e60.C0805v.d(c0780a.l()), v, m);
        int i = c0780a.i();
        this.q = i;
        int i2 = i > 0 ? 1 : 0;
        this.r = i2;
        if (i2 > 0) {
            byte[] bArr = this.f;
            java.lang.System.arraycopy(bArr, 0, bArr, i2, i);
        }
    }

    public static j60.AbstractC1052c b0(e60.C0780a c0780a, e60.M m, e60.V v) throws java.io.IOException {
        return new j60.C1060k(c0780a, v, m).a0();
    }

    public final boolean Y() {
        try {
            for (int i = this.g; i < this.h; i++) {
                v60.O.E(this.f[i]);
            }
            return true;
        } catch (java.lang.ArrayIndexOutOfBoundsException unused) {
            return false;
        }
    }

    public final boolean Z() {
        return e60.AbstractC0773A.j.d(this.e);
    }

    public final j60.AbstractC1052c a0() {
        j60.AbstractC1052c abstractC1052cG0 = g0();
        abstractC1052cG0.b = this.s;
        return abstractC1052cG0;
    }

    public final int c0() {
        if (t() == 2 && Z()) {
            try {
                return (v60.O.E(this.f[this.g]) << 4) | v60.O.E(this.f[this.g + 1]);
            } catch (java.lang.ArrayIndexOutOfBoundsException unused) {
            }
        }
        return -1;
    }

    public final j60.C1051b d0() {
        j60.C1051b c1051b = new j60.C1051b(this.q);
        while (!g()) {
            int iC0 = c0();
            if (iC0 >= 0) {
                c1051b.o(iC0, l());
            } else {
                h0();
            }
            C(1);
        }
        return c1051b;
    }

    public final j60.C1053d e0() {
        j60.C1053d c1053d = new j60.C1053d(this.q);
        e60.I i = new e60.I();
        while (!g()) {
            if (f0(i)) {
                c1053d.m(i, l());
            } else {
                h0();
            }
            C(1);
        }
        return c1053d;
    }

    public final boolean f0(e60.I i) {
        int i2 = this.h;
        int i3 = this.r;
        if (i2 == i3 + 40) {
            try {
                i.L0(this.f, i3);
                return true;
            } catch (java.lang.ArrayIndexOutOfBoundsException unused) {
            }
        }
        return false;
    }

    public final j60.AbstractC1052c g0() {
        while (!g()) {
            if (this.h == this.r + 40 && Y()) {
                return e0();
            }
            if (t() == 2 && Y() && Z()) {
                return d0();
            }
            h0();
            C(1);
        }
        return new j60.C1053d(this.q);
    }

    public final void h0() {
        e60.M mL = l();
        e60.AbstractC0773A abstractC0773AK = k();
        byte[] bArr = new byte[t()];
        s(bArr, 0);
        j60.C1054e c1054e = new j60.C1054e(bArr, abstractC0773AK, mL);
        if (this.s == null) {
            this.s = c1054e;
        }
        j60.C1054e c1054e2 = this.t;
        if (c1054e2 != null) {
            c1054e2.m = c1054e;
        }
        this.t = c1054e;
    }
}
