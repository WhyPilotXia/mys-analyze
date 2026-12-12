package U50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class I0 extends e60.h0 {
    public static final R60.c h = R60.e.l(U50.I0.class);
    public static volatile /* synthetic */ int[] i;
    public final U50.H0 d;
    public e60.M e;
    public boolean f;
    public U50.J0 g;

    public I0(U50.J0 j0, U50.J0 j02) {
        super(j0, j02);
        this.d = j0.n();
    }

    public static /* synthetic */ int[] j() {
        int[] iArr = i;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[e60.i0.c.valuesCustom().length];
        try {
            iArr2[e60.i0.c.FAST_FORWARD.ordinal()] = 6;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[e60.i0.c.FORCED.ordinal()] = 5;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[e60.i0.c.IO_FAILURE.ordinal()] = 9;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[e60.i0.c.LOCK_FAILURE.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        try {
            iArr2[e60.i0.c.NEW.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused5) {
        }
        try {
            iArr2[e60.i0.c.NOT_ATTEMPTED.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused6) {
        }
        try {
            iArr2[e60.i0.c.NO_CHANGE.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused7) {
        }
        try {
            iArr2[e60.i0.c.REJECTED.ordinal()] = 7;
        } catch (java.lang.NoSuchFieldError unused8) {
        }
        try {
            iArr2[e60.i0.c.REJECTED_CURRENT_BRANCH.ordinal()] = 8;
        } catch (java.lang.NoSuchFieldError unused9) {
        }
        try {
            iArr2[e60.i0.c.REJECTED_MISSING_OBJECT.ordinal()] = 11;
        } catch (java.lang.NoSuchFieldError unused10) {
        }
        try {
            iArr2[e60.i0.c.REJECTED_OTHER_REASON.ordinal()] = 12;
        } catch (java.lang.NoSuchFieldError unused11) {
        }
        try {
            iArr2[e60.i0.c.RENAMED.ordinal()] = 10;
        } catch (java.lang.NoSuchFieldError unused12) {
        }
        i = iArr2;
        return iArr2;
    }

    public static boolean l(java.io.File file, java.io.File file2) {
        java.io.File parentFile;
        try {
            v60.C1758t.I(file, file2, java.nio.file.StandardCopyOption.ATOMIC_MOVE);
            return true;
        } catch (java.nio.file.AtomicMoveNotSupportedException e) {
            h.b(e.getMessage(), e);
            parentFile = file2.getParentFile();
            if ((parentFile.exists() && parentFile.mkdirs()) || parentFile.isDirectory()) {
                try {
                    v60.C1758t.I(file, file2, java.nio.file.StandardCopyOption.ATOMIC_MOVE);
                    return true;
                } catch (java.io.IOException e2) {
                    h.b(e2.getMessage(), e2);
                    return false;
                }
            }
        } catch (java.io.IOException unused) {
            parentFile = file2.getParentFile();
            return parentFile.exists() ? false : false;
            v60.C1758t.I(file, file2, java.nio.file.StandardCopyOption.ATOMIC_MOVE);
            return true;
        }
    }

    @Override // e60.h0
    public e60.i0.c b() throws java.io.IOException {
        if (this.a.m().i()) {
            return e60.i0.c.IO_FAILURE;
        }
        this.e = this.a.k();
        this.f = f();
        this.g = this.d.i0();
        java.lang.Throwable th = null;
        try {
            m60.O o = new m60.O(this.d.S());
            try {
                this.g.F(this.e);
                this.g.E(true);
                this.g.c();
                int i2 = j()[this.g.N(o).ordinal()];
                if (i2 != 3 && i2 != 4 && i2 != 5) {
                    e60.i0.c cVarR = this.g.r();
                    try {
                        this.d.K(this.g);
                    } catch (java.io.IOException unused) {
                        v60.C1758t.g(this.d.O(this.g.i()));
                    }
                    return cVarR;
                }
                if (!m(this.a, this.g)) {
                    e60.i0.c cVar = e60.i0.c.IO_FAILURE;
                    try {
                        this.d.K(this.g);
                    } catch (java.io.IOException unused2) {
                        v60.C1758t.g(this.d.O(this.g.i()));
                    }
                    return cVar;
                }
                e60.i0 i0VarB = this.b;
                if (this.f) {
                    if (!k(i0VarB)) {
                        m(this.g, this.a);
                        e60.i0.c cVar2 = e60.i0.c.LOCK_FAILURE;
                        try {
                            this.d.K(this.g);
                        } catch (java.io.IOException unused3) {
                            v60.C1758t.g(this.d.O(this.g.i()));
                        }
                        return cVar2;
                    }
                    i0VarB = this.d.B("HEAD", false);
                    i0VarB.I(this.b.o());
                    i0VarB.J(this.b.p(), false);
                }
                this.a.C(this.e);
                this.a.E(true);
                this.a.c();
                if (this.a.b(o) != e60.i0.c.FORCED) {
                    m(this.g, this.a);
                    if (this.f) {
                        k(this.a);
                    }
                    e60.i0.c cVarR2 = this.a.r();
                    try {
                        this.d.K(this.g);
                    } catch (java.io.IOException unused4) {
                        v60.C1758t.g(this.d.O(this.g.i()));
                    }
                    return cVarR2;
                }
                if (!m(this.g, this.b)) {
                    m(this.g, this.a);
                    this.a.C(e60.M.P0());
                    this.a.F(this.e);
                    this.a.N(o);
                    if (this.f) {
                        k(this.a);
                    }
                    e60.i0.c cVar3 = e60.i0.c.IO_FAILURE;
                    try {
                        this.d.K(this.g);
                    } catch (java.io.IOException unused5) {
                        v60.C1758t.g(this.d.O(this.g.i()));
                    }
                    return cVar3;
                }
                i0VarB.C(e60.M.P0());
                i0VarB.F(this.e);
                if (i0VarB.N(o) == e60.i0.c.NEW) {
                    e60.i0.c cVar4 = e60.i0.c.RENAMED;
                    try {
                        this.d.K(this.g);
                    } catch (java.io.IOException unused6) {
                        v60.C1758t.g(this.d.O(this.g.i()));
                    }
                    return cVar4;
                }
                if (m(this.b, this.g)) {
                    m(this.g, this.a);
                }
                this.a.C(e60.M.P0());
                this.a.F(this.e);
                this.a.N(o);
                if (this.f) {
                    k(this.a);
                }
                e60.i0.c cVarR3 = i0VarB.r();
                try {
                    this.d.K(this.g);
                } catch (java.io.IOException unused7) {
                    v60.C1758t.g(this.d.O(this.g.i()));
                }
                return cVarR3;
            } finally {
                o.close();
            }
        } catch (java.lang.Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            if (null == th2) {
                throw null;
            }
            try {
                th.addSuppressed(th2);
                throw null;
            } catch (java.lang.Throwable th3) {
                this.d.K(this.g);
                throw th3;
            }
            try {
                this.d.K(this.g);
            } catch (java.io.IOException unused8) {
                v60.C1758t.g(this.d.O(this.g.i()));
            }
            throw th3;
        }
    }

    public final boolean k(e60.i0 i0Var) {
        try {
            U50.J0 j0B = this.d.B("HEAD", false);
            j0B.c();
            int i2 = j()[j0B.w(i0Var.i()).ordinal()];
            return i2 == 3 || i2 == 4 || i2 == 5;
        } catch (java.io.IOException unused) {
            return false;
        }
    }

    public final boolean m(e60.i0 i0Var, e60.i0 i0Var2) {
        java.io.File fileD0 = this.d.d0(i0Var.i());
        java.io.File fileD02 = this.d.d0(i0Var2.i());
        if (!fileD0.exists()) {
            return true;
        }
        if (!l(fileD0, fileD02)) {
            return false;
        }
        try {
            U50.H0.L(fileD0, U50.H0.Z(i0Var.i()) - 2);
            return true;
        } catch (java.io.IOException unused) {
            l(fileD02, fileD0);
            return false;
        }
    }
}
