package B50;

/* renamed from: B50.q, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0211q extends B50.C<java.util.List<java.lang.String>> {
    public static volatile /* synthetic */ int[] d;
    public final java.util.Set<java.lang.String> c;

    public C0211q(e60.n0 n0Var) {
        super(n0Var);
        this.c = new java.util.HashSet();
    }

    public static /* synthetic */ int[] e() {
        int[] iArr = d;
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
        d = iArr2;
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
            c(false);
            for (java.lang.String str : this.c) {
                if (str != null && (interfaceC0783b0J = this.a.j(str)) != null) {
                    java.lang.String name = interfaceC0783b0J.getName();
                    e60.i0 i0VarM2 = this.a.M2(name);
                    i0VarM2.E(true);
                    e60.i0.c cVarA = i0VarM2.a();
                    int i = e()[cVarA.ordinal()];
                    if (i == 2 || i == 7 || i == 9) {
                        throw new C50.p(java.text.MessageFormat.format(P50.a.d().i3, cVarA.name()));
                    }
                    arrayList.add(name);
                }
            }
            return arrayList;
        } catch (java.io.IOException e) {
            throw new C50.p(e.getMessage(), e);
        }
    }

    public B50.C0211q g(java.lang.String... strArr) {
        a();
        this.c.clear();
        this.c.addAll(java.util.Arrays.asList(strArr));
        return this;
    }
}
