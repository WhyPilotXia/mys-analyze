package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a0 extends B50.C<e60.InterfaceC0783b0> {
    public java.lang.String c;
    public java.lang.String d;

    public a0(e60.n0 n0Var) {
        super(n0Var);
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public e60.InterfaceC0783b0 call() throws C50.AbstractC0228i {
        java.lang.String strQ;
        java.lang.String str;
        a();
        if (this.d == null) {
            throw new C50.m(java.text.MessageFormat.format(P50.a.d().S, "<null>"));
        }
        try {
            java.lang.String str2 = this.c;
            if (str2 != null) {
                e60.InterfaceC0783b0 interfaceC0783b0G = this.a.g(str2);
                if (interfaceC0783b0G == null) {
                    interfaceC0783b0G = this.a.g(e60.C0805v.B + this.c);
                    e60.InterfaceC0783b0 interfaceC0783b0G2 = this.a.g(e60.C0805v.C + this.c);
                    if (interfaceC0783b0G != null && interfaceC0783b0G2 != null) {
                        throw new C50.z(java.text.MessageFormat.format(P50.a.d().X9, this.c, interfaceC0783b0G.getName(), interfaceC0783b0G2.getName()));
                    }
                    if (interfaceC0783b0G == null) {
                        if (interfaceC0783b0G2 == null) {
                            throw new C50.z(java.text.MessageFormat.format(P50.a.d().O9, this.c));
                        }
                        interfaceC0783b0G = interfaceC0783b0G2;
                    }
                }
                strQ = interfaceC0783b0G.getName();
            } else {
                strQ = this.a.Q();
                if (strQ == null) {
                    throw new C50.s(P50.a.d().C6);
                }
                if (e60.M.L0(strQ)) {
                    throw new C50.C0225f();
                }
            }
            if (strQ.startsWith(e60.C0805v.C)) {
                str = e60.C0805v.C + this.d;
            } else {
                if (!strQ.startsWith(e60.C0805v.B)) {
                    throw new C50.z(java.text.MessageFormat.format(P50.a.d().Y9, strQ));
                }
                str = e60.C0805v.B + this.d;
            }
            if (!e60.n0.c1(str)) {
                throw new C50.m(java.text.MessageFormat.format(P50.a.d().S, str));
            }
            if (this.a.g(str) != null) {
                throw new C50.x(java.text.MessageFormat.format(P50.a.d().M9, str));
            }
            e60.i0.c cVarG = this.a.z2(strQ, str).g();
            c(false);
            if (e60.i0.c.RENAMED != cVarG) {
                throw new C50.p(java.text.MessageFormat.format(P50.a.d().aa, cVarG.name()));
            }
            if (str.startsWith(e60.C0805v.B)) {
                java.lang.String strSubstring = strQ.substring(11);
                e60.u0 u0VarZ = this.a.z();
                for (java.lang.String str3 : u0VarZ.x(e60.C0802s.b, strSubstring)) {
                    java.lang.String[] strArrH = u0VarZ.H(e60.C0802s.b, strSubstring, str3);
                    if (strArrH.length != 0) {
                        java.lang.String[] strArrH2 = u0VarZ.H(e60.C0802s.b, this.d, str3);
                        if (strArrH2.length > 0) {
                            java.lang.String[] strArr = new java.lang.String[strArrH.length + strArrH2.length];
                            java.lang.System.arraycopy(strArrH2, 0, strArr, 0, strArrH2.length);
                            java.lang.System.arraycopy(strArrH, 0, strArr, strArrH2.length, strArrH.length);
                            strArrH = strArr;
                        }
                        u0VarZ.a0(e60.C0802s.b, this.d, str3, java.util.Arrays.asList(strArrH));
                    }
                }
                u0VarZ.h0(e60.C0802s.b, strSubstring);
                u0VarZ.j0();
            }
            e60.InterfaceC0783b0 interfaceC0783b0G3 = this.a.g(str);
            if (interfaceC0783b0G3 != null) {
                return interfaceC0783b0G3;
            }
            throw new C50.p(P50.a.d().Z9);
        } catch (java.io.IOException e) {
            throw new C50.p(e.getMessage(), e);
        }
    }

    public B50.a0 f(java.lang.String str) {
        a();
        this.d = str;
        return this;
    }

    public B50.a0 g(java.lang.String str) {
        a();
        this.c = str;
        return this;
    }
}
