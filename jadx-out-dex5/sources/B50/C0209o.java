package B50;

/* renamed from: B50.o, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0209o extends B50.C<e60.InterfaceC0783b0> {
    public static volatile /* synthetic */ int[] h;
    public java.lang.String c;
    public boolean d;
    public B50.C0209o.a e;
    public java.lang.String f;
    public m60.F g;

    /* renamed from: B50.o$a */
    public enum a {
        TRACK,
        NOTRACK,
        SET_UPSTREAM;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static B50.C0209o.a[] valuesCustom() {
            B50.C0209o.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            B50.C0209o.a[] aVarArr = new B50.C0209o.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    public C0209o(e60.n0 n0Var) {
        super(n0Var);
        this.d = false;
        this.f = "HEAD";
    }

    public static /* synthetic */ int[] e() {
        int[] iArr = h;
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
        h = iArr2;
        return iArr2;
    }

    private e60.M g() throws H50.J, C50.z, java.io.IOException {
        m60.F f = this.g;
        if (f != null) {
            return f.U0();
        }
        java.lang.String strH = h();
        e60.M mA2 = this.a.A2(strH);
        if (mA2 != null) {
            return mA2;
        }
        throw new C50.z(java.text.MessageFormat.format(P50.a.d().O9, strH));
    }

    public static boolean i(java.lang.String str) {
        if ("HEAD".equals(str)) {
            return false;
        }
        return !str.startsWith("-");
    }

    private void j() throws C50.m {
        if (this.c != null) {
            if (e60.n0.c1(e60.C0805v.B + this.c) && i(this.c)) {
                return;
            }
        }
        java.lang.String str = P50.a.d().S;
        java.lang.String str2 = this.c;
        if (str2 == null) {
            str2 = "<null>";
        }
        throw new C50.m(java.text.MessageFormat.format(str, str2));
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public e60.InterfaceC0783b0 call() throws C50.AbstractC0228i {
        java.lang.String str;
        java.lang.String str2;
        e60.InterfaceC0783b0 interfaceC0783b0J;
        a();
        j();
        java.lang.Throwable th = null;
        try {
            m60.O o = new m60.O(this.a);
            try {
                e60.InterfaceC0783b0 interfaceC0783b0J2 = this.a.j(this.c);
                boolean zStartsWith = true;
                boolean z = interfaceC0783b0J2 != null && interfaceC0783b0J2.getName().startsWith(e60.C0805v.B);
                if (!this.d && z) {
                    throw new C50.x(java.text.MessageFormat.format(P50.a.d().M9, this.c));
                }
                e60.M mG = g();
                java.lang.String str3 = this.f;
                java.lang.String name = (str3 == null || (interfaceC0783b0J = this.a.j(str3)) == null) ? null : interfaceC0783b0J.getName();
                java.lang.String str4 = "";
                if (name == null) {
                    m60.F f = this.g;
                    java.lang.String strY1 = f != null ? f.y1() : o.D2(this.a.A2(h())).y1();
                    if (z) {
                        str2 = "branch: Reset start-point to commit " + strY1;
                    } else {
                        str2 = "branch: Created from commit " + strY1;
                    }
                } else if (name.startsWith(e60.C0805v.B) || name.startsWith(e60.C0805v.C)) {
                    if (z) {
                        str = "branch: Reset start-point to branch " + name;
                    } else {
                        str = "branch: Created from branch " + name;
                    }
                    java.lang.String str5 = str;
                    str4 = name;
                    str2 = str5;
                } else {
                    mG = o.I2(o.B2(mG));
                    if (z) {
                        str2 = "branch: Reset start-point to tag " + name;
                    } else {
                        str2 = "branch: Created from tag " + name;
                    }
                }
                e60.i0 i0VarM2 = this.a.M2(e60.C0805v.B + this.c);
                i0VarM2.F(mG);
                i0VarM2.J(str2, false);
                e60.i0.c cVarG = (z && this.d) ? i0VarM2.g() : i0VarM2.M();
                c(false);
                int i = e()[cVarG.ordinal()];
                if (i != 3) {
                    if (i == 4) {
                        z = !z;
                    } else if (i != 5 && i != 6) {
                        z = false;
                    }
                }
                if (!z) {
                    throw new C50.p(java.text.MessageFormat.format(P50.a.d().U2, cVarG.name()));
                }
                e60.InterfaceC0783b0 interfaceC0783b0J3 = this.a.j(this.c);
                if (interfaceC0783b0J3 == null) {
                    throw new C50.p(P50.a.d().T2);
                }
                if (str4.length() == 0) {
                    o.close();
                    return interfaceC0783b0J3;
                }
                B50.C0209o.a aVar = this.e;
                if (aVar != B50.C0209o.a.SET_UPSTREAM && aVar != B50.C0209o.a.TRACK) {
                    if (aVar == B50.C0209o.a.NOTRACK) {
                        zStartsWith = false;
                    } else {
                        java.lang.String strG = this.a.z().G(e60.C0802s.b, null, e60.C0802s.b0);
                        if ("false".equals(strG)) {
                            zStartsWith = false;
                        } else if (!e60.C0802s.i0.equals(strG)) {
                            zStartsWith = str4.startsWith(e60.C0805v.C);
                        }
                    }
                }
                if (zStartsWith) {
                    e60.u0 u0VarZ = this.a.z();
                    java.lang.String strP0 = this.a.p0(str4);
                    if (strP0 != null) {
                        java.lang.String strJ2 = this.a.J2(str4);
                        u0VarZ.Z(e60.C0802s.b, this.c, "remote", strP0);
                        u0VarZ.Z(e60.C0802s.b, this.c, "merge", e60.C0805v.B + strJ2);
                    } else {
                        u0VarZ.Z(e60.C0802s.b, this.c, "remote", ".");
                        u0VarZ.Z(e60.C0802s.b, this.c, "merge", str4);
                    }
                    u0VarZ.j0();
                }
                o.close();
                return interfaceC0783b0J3;
            } catch (java.lang.Throwable th2) {
                o.close();
                throw th2;
            }
        } catch (java.lang.Throwable th3) {
            if (0 == 0) {
                throw th3;
            }
            if (null == th3) {
                throw null;
            }
            try {
                th.addSuppressed(th3);
                throw null;
            } catch (java.io.IOException e) {
                throw new C50.p(e.getMessage(), e);
            }
            throw new C50.p(e.getMessage(), e);
        }
    }

    public final java.lang.String h() {
        java.lang.String str = this.f;
        return str != null ? str : "HEAD";
    }

    public B50.C0209o k(boolean z) {
        a();
        this.d = z;
        return this;
    }

    public B50.C0209o l(java.lang.String str) {
        a();
        this.c = str;
        return this;
    }

    public B50.C0209o m(java.lang.String str) {
        a();
        this.f = str;
        this.g = null;
        return this;
    }

    public B50.C0209o n(m60.F f) {
        a();
        this.g = f;
        this.f = null;
        return this;
    }

    public B50.C0209o o(B50.C0209o.a aVar) {
        a();
        this.e = aVar;
        return this;
    }
}
