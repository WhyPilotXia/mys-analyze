package e60;

/* renamed from: e60.o, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0799o {
    public final java.lang.String a;
    public final int b;
    public final int c;

    public C0799o(java.lang.String str, int i, int i2) {
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public static e60.C0799o d(e60.n0 n0Var, java.lang.String str) throws java.io.IOException {
        e60.InterfaceC0783b0 interfaceC0783b0G;
        e60.InterfaceC0783b0 interfaceC0783b0G2;
        java.lang.String strI2 = e60.n0.I2(str);
        java.lang.String str2 = e60.C0805v.B + strI2;
        java.lang.String strG = new e60.C0798n(n0Var.z(), strI2).g();
        if (strG == null || (interfaceC0783b0G = n0Var.g(strG)) == null || (interfaceC0783b0G2 = n0Var.g(str2)) == null) {
            return null;
        }
        try {
            m60.O o = new m60.O(n0Var);
            try {
                m60.F fD2 = o.D2(interfaceC0783b0G2.a());
                m60.F fD22 = o.D2(interfaceC0783b0G.a());
                o.R2(n60.k.e);
                o.v2(fD2);
                o.v2(fD22);
                m60.F fY2 = o.y2();
                o.J2();
                o.R2(n60.k.a);
                return new e60.C0799o(strG, m60.P.a(o, fD2, fY2), m60.P.a(o, fD22, fY2));
            } finally {
                o.close();
            }
        } finally {
        }
    }

    public int a() {
        return this.b;
    }

    public int b() {
        return this.c;
    }

    public java.lang.String c() {
        return this.a;
    }
}
