package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class C1 {
    public static volatile /* synthetic */ int[] a;

    public enum a {
        USER,
        PASS,
        HOST,
        PORT,
        PATH;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static org.eclipse.jgit.transport.C1.a[] valuesCustom() {
            org.eclipse.jgit.transport.C1.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            org.eclipse.jgit.transport.C1.a[] aVarArr = new org.eclipse.jgit.transport.C1.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    public static /* synthetic */ int[] a() {
        int[] iArr = a;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[org.eclipse.jgit.transport.C1.a.valuesCustom().length];
        try {
            iArr2[org.eclipse.jgit.transport.C1.a.HOST.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.C1.a.PASS.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.C1.a.PATH.ordinal()] = 5;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.C1.a.PORT.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.C1.a.USER.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused5) {
        }
        a = iArr2;
        return iArr2;
    }

    public boolean b(org.eclipse.jgit.transport.G1 g1) {
        return c(g1, null, null);
    }

    public boolean c(org.eclipse.jgit.transport.G1 g1, e60.n0 n0Var, java.lang.String str) {
        if (!h().isEmpty() && !h().contains(g1.k())) {
            return false;
        }
        java.util.Iterator<org.eclipse.jgit.transport.C1.a> it = g().iterator();
        while (it.hasNext()) {
            int i = a()[it.next().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5 || g1.h() == null || g1.h().length() == 0) {
                                return false;
                            }
                        } else if (g1.i() <= 0) {
                            return false;
                        }
                    } else if (g1.e() == null || g1.e().length() == 0) {
                        return false;
                    }
                } else if (g1.g() == null || g1.g().length() == 0) {
                    return false;
                }
            } else if (g1.l() == null || g1.l().length() == 0) {
                return false;
            }
        }
        java.util.EnumSet enumSetCopyOf = java.util.EnumSet.copyOf((java.util.Collection) g());
        enumSetCopyOf.addAll(f());
        if (g1.l() != null && !enumSetCopyOf.contains(org.eclipse.jgit.transport.C1.a.USER)) {
            return false;
        }
        if (g1.g() != null && !enumSetCopyOf.contains(org.eclipse.jgit.transport.C1.a.PASS)) {
            return false;
        }
        if (g1.e() != null && !enumSetCopyOf.contains(org.eclipse.jgit.transport.C1.a.HOST)) {
            return false;
        }
        if (g1.i() <= 0 || enumSetCopyOf.contains(org.eclipse.jgit.transport.C1.a.PORT)) {
            return g1.h() == null || enumSetCopyOf.contains(org.eclipse.jgit.transport.C1.a.PATH);
        }
        return false;
    }

    public int d() {
        return -1;
    }

    public abstract java.lang.String e();

    public java.util.Set<org.eclipse.jgit.transport.C1.a> f() {
        return java.util.Collections.emptySet();
    }

    public java.util.Set<org.eclipse.jgit.transport.C1.a> g() {
        return java.util.Collections.unmodifiableSet(java.util.EnumSet.of(org.eclipse.jgit.transport.C1.a.PATH));
    }

    public java.util.Set<java.lang.String> h() {
        return java.util.Collections.emptySet();
    }

    public org.eclipse.jgit.transport.AbstractC1365r1 i(org.eclipse.jgit.transport.G1 g1) throws H50.T, H50.B {
        throw new H50.B(P50.a.d().fc);
    }

    public abstract org.eclipse.jgit.transport.AbstractC1365r1 j(org.eclipse.jgit.transport.G1 g1, e60.n0 n0Var, java.lang.String str) throws H50.T, H50.B;
}
