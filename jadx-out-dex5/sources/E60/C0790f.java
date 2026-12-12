package e60;

/* renamed from: e60.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0790f<B extends e60.C0790f, R extends e60.n0> {
    public v60.AbstractC1745f a;
    public java.io.File b;
    public java.io.File c;
    public java.util.List<java.io.File> d;
    public java.io.File e;
    public java.io.File f;
    public java.util.List<java.io.File> g;
    public boolean h;
    public boolean i;
    public e60.r j;

    public static java.io.File p(java.io.File file, java.io.File file2, v60.AbstractC1745f abstractC1745f) throws java.io.IOException {
        byte[] bArrD = v60.A.d(file2);
        if (!u(bArrD)) {
            throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().I5, file2.getAbsolutePath()));
        }
        int iX = v60.O.x(bArrD, 8);
        while (true) {
            byte b = bArrD[iX - 1];
            if (b != 10 && (b != 13 || !v60.g0.i().w())) {
                break;
            }
            iX--;
        }
        if (iX == 8) {
            throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().I5, file2.getAbsolutePath()));
        }
        java.lang.String strI = v60.O.i(bArrD, 8, iX);
        java.io.File fileP = abstractC1745f.P(file, strI);
        return fileP.isAbsolute() ? fileP : new java.io.File(file, strI).getCanonicalFile();
    }

    public static boolean u(byte[] bArr) {
        return bArr.length >= 9 && bArr[0] == 103 && bArr[1] == 105 && bArr[2] == 116 && bArr[3] == 100 && bArr[4] == 105 && bArr[5] == 114 && bArr[6] == 58 && bArr[7] == 32;
    }

    public final B A() {
        return this;
    }

    public B B() {
        E(null);
        H(null);
        this.h = true;
        return (B) A();
    }

    public B C(v60.AbstractC1745f abstractC1745f) {
        this.a = abstractC1745f;
        return (B) A();
    }

    public B D(java.io.File file) {
        this.b = file;
        this.j = null;
        return (B) A();
    }

    public B E(java.io.File file) {
        this.e = file;
        return (B) A();
    }

    public B F(boolean z) {
        this.i = z;
        return (B) A();
    }

    public B G(java.io.File file) {
        this.c = file;
        return (B) A();
    }

    public B H(java.io.File file) {
        this.f = file;
        return (B) A();
    }

    public B I() throws java.io.IOException, java.lang.IllegalArgumentException {
        y();
        J();
        L();
        K();
        return (B) A();
    }

    public void J() throws java.io.IOException {
        if (m() != null || q() == null) {
            return;
        }
        java.io.File file = new java.io.File(q(), ".git");
        if (file.isFile()) {
            D(p(q(), file, z()));
        } else {
            D(file);
        }
    }

    public void K() throws java.io.IOException {
        if (o() != null || m() == null) {
            return;
        }
        G(z().P(m(), e60.C0805v.J));
    }

    public void L() throws java.io.IOException {
        if (l() == null) {
            C(v60.AbstractC1745f.f);
        }
        if (!s() && q() == null) {
            H(r());
        }
        if (s()) {
            return;
        }
        if (m() == null) {
            D(q().getParentFile());
        }
        if (n() == null) {
            E(new java.io.File(m(), e60.C0802s.B1));
        }
    }

    public B a(java.util.Collection<java.io.File> collection) {
        if (collection != null) {
            java.util.Iterator<java.io.File> it = collection.iterator();
            while (it.hasNext()) {
                c(it.next());
            }
        }
        return (B) A();
    }

    public B b(java.io.File[] fileArr) {
        if (fileArr != null) {
            for (java.io.File file : fileArr) {
                c(file);
            }
        }
        return (B) A();
    }

    public B c(java.io.File file) {
        if (file != null) {
            if (this.d == null) {
                this.d = new java.util.LinkedList();
            }
            this.d.add(file);
        }
        return (B) A();
    }

    public B d(java.util.Collection<java.io.File> collection) {
        if (collection != null) {
            java.util.Iterator<java.io.File> it = collection.iterator();
            while (it.hasNext()) {
                f(it.next());
            }
        }
        return (B) A();
    }

    public B e(java.io.File[] fileArr) {
        if (fileArr != null) {
            for (java.io.File file : fileArr) {
                f(file);
            }
        }
        return (B) A();
    }

    public B f(java.io.File file) {
        if (file != null) {
            if (this.g == null) {
                this.g = new java.util.LinkedList();
            }
            this.g.add(file);
        }
        return (B) A();
    }

    public R g() throws java.io.IOException {
        U50.F f = new U50.F(I());
        if (!t() || f.l0().c()) {
            return f;
        }
        throw new H50.H(m());
    }

    public B h() {
        if (m() == null) {
            i(new java.io.File("").getAbsoluteFile());
        }
        return (B) A();
    }

    public B i(java.io.File file) {
        java.util.List<java.io.File> list;
        if (m() == null) {
            v60.AbstractC1745f abstractC1745fZ = z();
            while (true) {
                if (file != null) {
                    java.io.File file2 = new java.io.File(file, ".git");
                    if (!e60.r0.a.e(file2, abstractC1745fZ)) {
                        if (!file2.isFile()) {
                            if (!e60.r0.a.e(file, abstractC1745fZ)) {
                                file = file.getParentFile();
                                if (file != null && (list = this.g) != null && list.contains(file)) {
                                    break;
                                }
                            } else {
                                D(file);
                                break;
                            }
                        } else {
                            try {
                                D(p(file, file2, abstractC1745fZ));
                                break;
                            } catch (java.io.IOException unused) {
                            }
                        }
                    } else {
                        D(file2);
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        return (B) A();
    }

    public java.io.File[] j() {
        java.util.List<java.io.File> list = this.d;
        if (list == null) {
            return null;
        }
        return (java.io.File[]) list.toArray(new java.io.File[0]);
    }

    public e60.r k() throws java.io.IOException {
        if (this.j == null) {
            this.j = v();
        }
        return this.j;
    }

    public v60.AbstractC1745f l() {
        return this.a;
    }

    public java.io.File m() {
        return this.b;
    }

    public java.io.File n() {
        return this.e;
    }

    public java.io.File o() {
        return this.c;
    }

    public java.io.File q() {
        return this.f;
    }

    public final java.io.File r() throws java.io.IOException {
        e60.r rVarK = k();
        java.lang.String strG = rVarK.G(e60.C0802s.a, null, e60.C0802s.L);
        if (strG != null) {
            return z().P(m(), strG).getCanonicalFile();
        }
        if (rVarK.G(e60.C0802s.a, null, e60.C0802s.F) != null) {
            if (!rVarK.p(e60.C0802s.a, e60.C0802s.F, true)) {
                return m().getParentFile();
            }
            B();
            return null;
        }
        if (m().getName().equals(".git")) {
            return m().getParentFile();
        }
        B();
        return null;
    }

    public boolean s() {
        return this.h;
    }

    public boolean t() {
        return this.i;
    }

    public e60.r v() throws java.io.IOException {
        if (m() == null) {
            return new e60.r();
        }
        java.io.File fileP = z().P(m(), "config");
        o60.C1253a c1253a = new o60.C1253a(fileP, z());
        try {
            c1253a.i0();
            return c1253a;
        } catch (H50.C0246g e) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().ja, fileP.getAbsolutePath(), e.getMessage()));
        }
    }

    public B w() {
        return (B) x(v60.g0.i());
    }

    public B x(v60.g0 g0Var) {
        java.lang.String strT;
        java.lang.String strT2;
        java.lang.String strT3;
        java.lang.String strT4;
        java.lang.String strT5;
        java.lang.String strT6;
        if (m() == null && (strT6 = g0Var.t(e60.C0805v.b0)) != null) {
            D(new java.io.File(strT6));
        }
        if (o() == null && (strT5 = g0Var.t(e60.C0805v.e0)) != null) {
            G(new java.io.File(strT5));
        }
        if (j() == null && (strT4 = g0Var.t(e60.C0805v.f0)) != null) {
            for (java.lang.String str : strT4.split(java.io.File.pathSeparator)) {
                c(new java.io.File(str));
            }
        }
        if (q() == null && (strT3 = g0Var.t(e60.C0805v.c0)) != null) {
            H(new java.io.File(strT3));
        }
        if (n() == null && (strT2 = g0Var.t(e60.C0805v.d0)) != null) {
            E(new java.io.File(strT2));
        }
        if (this.g == null && (strT = g0Var.t(e60.C0805v.a0)) != null) {
            for (java.lang.String str2 : strT.split(java.io.File.pathSeparator)) {
                f(new java.io.File(str2));
            }
        }
        return (B) A();
    }

    public void y() {
        if (m() == null && q() == null) {
            throw new java.lang.IllegalArgumentException(P50.a.d().C3);
        }
    }

    public v60.AbstractC1745f z() {
        return l() != null ? l() : v60.AbstractC1745f.f;
    }
}
