package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class D implements java.util.concurrent.Callable<B50.B> {
    public java.io.File a;
    public java.io.File b;
    public boolean c;
    public v60.AbstractC1745f d;

    public static void g(java.io.File file, java.io.File file2, boolean z) throws java.lang.IllegalStateException {
        if (file != null) {
            if (z) {
                if (file2 != null && !file2.equals(file)) {
                    throw new java.lang.IllegalStateException(java.text.MessageFormat.format(P50.a.d().n5, file2, file));
                }
            } else if (file2 != null && file2.equals(file)) {
                throw new java.lang.IllegalStateException(java.text.MessageFormat.format(P50.a.d().q5, file2, file));
            }
        }
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public B50.B call() throws C50.AbstractC0228i {
        try {
            e60.o0 o0Var = new e60.o0();
            if (this.c) {
                o0Var.B();
            }
            v60.AbstractC1745f abstractC1745f = this.d;
            if (abstractC1745f != null) {
                o0Var.C(abstractC1745f);
            }
            o0Var.w();
            java.io.File file = this.b;
            if (file != null) {
                o0Var.D(file);
            } else {
                this.b = o0Var.m();
            }
            java.io.File file2 = this.a;
            if (file2 == null) {
                java.lang.String str = ".";
                if (o0Var.m() == null) {
                    java.lang.String strM = v60.g0.i().m(e60.C0805v.S);
                    if (strM != null) {
                        str = strM;
                    }
                    java.io.File file3 = new java.io.File(str);
                    if (!this.c) {
                        file3 = new java.io.File(file3, ".git");
                    }
                    o0Var.D(file3);
                } else if (!this.c) {
                    java.lang.String strM2 = v60.g0.i().m(e60.C0805v.S);
                    if (strM2 != null) {
                        str = strM2;
                    }
                    o0Var.H(new java.io.File(str));
                }
            } else if (this.c) {
                o0Var.D(file2);
            } else {
                o0Var.H(file2);
                if (this.b == null) {
                    o0Var.D(new java.io.File(this.a, ".git"));
                }
            }
            e60.n0 n0VarG = o0Var.g();
            if (!n0VarG.l0().c()) {
                n0VarG.d(this.c);
            }
            return new B50.B(n0VarG, true);
        } catch (java.io.IOException e) {
            throw new C50.p(e.getMessage(), e);
        }
    }

    public B50.D b(boolean z) throws java.lang.IllegalStateException {
        g(this.a, this.b, z);
        this.c = z;
        return this;
    }

    public B50.D c(java.io.File file) throws java.lang.IllegalStateException {
        g(file, this.b, this.c);
        this.a = file;
        return this;
    }

    public B50.D e(v60.AbstractC1745f abstractC1745f) {
        this.d = abstractC1745f;
        return this;
    }

    public B50.D f(java.io.File file) throws java.lang.IllegalStateException {
        g(this.a, file, this.c);
        this.b = file;
        return this;
    }
}
