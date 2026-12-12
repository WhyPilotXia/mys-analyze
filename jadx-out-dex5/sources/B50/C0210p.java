package B50;

/* renamed from: B50.p, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0210p extends B50.C<java.util.List<java.lang.String>> {
    public static volatile /* synthetic */ int[] e;
    public final java.util.Set<java.lang.String> c;
    public boolean d;

    public C0210p(e60.n0 n0Var) {
        super(n0Var);
        this.c = new java.util.HashSet();
    }

    public static /* synthetic */ int[] e() {
        int[] iArr = e;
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
        e = iArr2;
        return iArr2;
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public java.util.List<java.lang.String> call() throws C50.AbstractC0228i {
        e60.InterfaceC0783b0 interfaceC0783b0J;
        a();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        if (this.c.isEmpty()) {
            return arrayList;
        }
        try {
            java.lang.String strQ = this.a.Q();
            if (!this.d) {
                try {
                    m60.O o = new m60.O(this.a);
                    try {
                        m60.F fD2 = o.D2(this.a.A2("HEAD"));
                        for (java.lang.String str : this.c) {
                            if (str != null && this.a.j(str) != null && !o.F1(o.D2(this.a.A2(str)), fD2)) {
                                throw new C50.u();
                            }
                        }
                    } finally {
                        o.close();
                    }
                } finally {
                }
            }
            c(false);
            for (java.lang.String str2 : this.c) {
                if (str2 != null && (interfaceC0783b0J = this.a.j(str2)) != null) {
                    java.lang.String name = interfaceC0783b0J.getName();
                    if (name.equals(strQ)) {
                        throw new C50.C0222c(java.text.MessageFormat.format(P50.a.d().o0, str2));
                    }
                    e60.i0 i0VarM2 = this.a.M2(name);
                    i0VarM2.J("branch deleted", false);
                    i0VarM2.E(true);
                    e60.i0.c cVarA = i0VarM2.a();
                    int i = e()[cVarA.ordinal()];
                    if (i == 2 || i == 7 || i == 9) {
                        throw new C50.p(java.text.MessageFormat.format(P50.a.d().e3, cVarA.name()));
                    }
                    arrayList.add(name);
                    if (name.startsWith(e60.C0805v.B)) {
                        java.lang.String strSubstring = name.substring(11);
                        e60.u0 u0VarZ = this.a.z();
                        u0VarZ.h0(e60.C0802s.b, strSubstring);
                        u0VarZ.j0();
                    }
                }
            }
            return arrayList;
        } catch (java.io.IOException e2) {
            throw new C50.p(e2.getMessage(), e2);
        }
    }

    public B50.C0210p g(java.lang.String... strArr) {
        a();
        this.c.clear();
        this.c.addAll(java.util.Arrays.asList(strArr));
        return this;
    }

    public B50.C0210p h(boolean z) {
        a();
        this.d = z;
        return this;
    }
}
