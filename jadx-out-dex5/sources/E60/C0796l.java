package e60;

/* renamed from: e60.l, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0796l extends e60.r {
    public C0796l(e60.r rVar, byte[] bArr) throws H50.C0246g {
        super(rVar);
        j(L(bArr) ? v60.O.g(java.nio.charset.StandardCharsets.UTF_8, bArr, 3, bArr.length) : v60.O.h(bArr));
    }

    public static e60.AbstractC0782b i0(e60.V v, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        if (abstractC0782b instanceof m60.N) {
            return abstractC0782b;
        }
        if (abstractC0782b instanceof m60.F) {
            m60.F f = (m60.F) abstractC0782b;
            if (f.z1() != null) {
                return f.z1();
            }
        }
        try {
            m60.O o = new m60.O(v);
            try {
                return o.H2(abstractC0782b).U0();
            } finally {
                o.close();
            }
        } finally {
        }
    }

    public static byte[] j0(e60.V v, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        return v.X(abstractC0782b, 3).f(Integer.MAX_VALUE);
    }

    /* JADX WARN: Finally extract failed */
    public static byte[] k0(e60.n0 n0Var, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        try {
            e60.V vM1 = n0Var.m1();
            try {
                byte[] bArrJ0 = j0(vM1, abstractC0782b);
                if (vM1 != null) {
                    vM1.close();
                }
                return bArrJ0;
            } catch (java.lang.Throwable th) {
                if (vM1 != null) {
                    vM1.close();
                }
                throw th;
            }
        } finally {
        }
    }

    public static byte[] l0(e60.n0 n0Var, e60.AbstractC0782b abstractC0782b, java.lang.String str) throws java.io.IOException {
        try {
            e60.V vM1 = n0Var.m1();
            try {
                t60.C1601g c1601gE = t60.C1601g.e(vM1, str, i0(vM1, abstractC0782b));
                if (c1601gE == null) {
                    throw new java.io.FileNotFoundException(java.text.MessageFormat.format(P50.a.d().J3, str));
                }
                byte[] bArrJ0 = j0(vM1, c1601gE.V(0));
                if (vM1 != null) {
                    vM1.close();
                }
                return bArrJ0;
            } finally {
            }
        } finally {
        }
    }

    public C0796l(e60.r rVar, e60.n0 n0Var, e60.AbstractC0782b abstractC0782b) throws H50.C0246g, java.io.IOException {
        this(rVar, k0(n0Var, abstractC0782b));
    }

    public C0796l(e60.r rVar, e60.n0 n0Var, e60.AbstractC0782b abstractC0782b, java.lang.String str) throws H50.C0246g, java.io.IOException {
        this(rVar, l0(n0Var, abstractC0782b, str));
    }
}
