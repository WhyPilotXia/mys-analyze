package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class X0 {
    public e60.M a;
    public final e60.M b;
    public final java.lang.String c;
    public final org.eclipse.jgit.transport.C1357o1 d;
    public final java.lang.String e;
    public final boolean f;
    public org.eclipse.jgit.transport.X0.a g;
    public boolean h;
    public java.lang.String i;
    public final e60.n0 j;
    public e60.i0 k;

    public enum a {
        NOT_ATTEMPTED,
        UP_TO_DATE,
        REJECTED_NONFASTFORWARD,
        REJECTED_NODELETE,
        REJECTED_REMOTE_CHANGED,
        REJECTED_OTHER_REASON,
        NON_EXISTING,
        AWAITING_REPORT,
        OK;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static org.eclipse.jgit.transport.X0.a[] valuesCustom() {
            org.eclipse.jgit.transport.X0.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            org.eclipse.jgit.transport.X0.a[] aVarArr = new org.eclipse.jgit.transport.X0.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    public X0(e60.n0 n0Var, java.lang.String str, java.lang.String str2, boolean z, java.lang.String str3, e60.M m) throws java.io.IOException {
        this(n0Var, str, str != null ? n0Var.A2(str) : e60.M.P0(), str2, z, str3, m);
    }

    public e60.M a() {
        return this.a;
    }

    public java.lang.String b() {
        return this.i;
    }

    public e60.M c() {
        return this.b;
    }

    public java.lang.String d() {
        return this.c;
    }

    public java.lang.String e() {
        return this.e;
    }

    public org.eclipse.jgit.transport.X0.a f() {
        return this.g;
    }

    public org.eclipse.jgit.transport.C1357o1 g() {
        return this.d;
    }

    public boolean h() {
        return this.d != null;
    }

    public boolean i() {
        return e60.M.P0().w(this.b);
    }

    public boolean j() {
        return this.a != null;
    }

    public boolean k() {
        return this.h;
    }

    public boolean l() {
        return this.f;
    }

    public void m(e60.M m) {
        this.a = m;
    }

    public void n(boolean z) {
        this.h = z;
    }

    public void o(java.lang.String str) {
        this.i = str;
    }

    public void p(org.eclipse.jgit.transport.X0.a aVar) {
        this.g = aVar;
    }

    public void q(m60.O o) throws java.io.IOException {
        if (i()) {
            this.d.h(this.k.b(o));
        } else {
            this.d.h(this.k.N(o));
        }
    }

    public java.lang.String toString() {
        java.lang.String str;
        java.lang.StringBuilder sb = new java.lang.StringBuilder("RemoteRefUpdate[remoteName=");
        sb.append(this.c);
        sb.append(org.slf4j.helpers.c.f);
        sb.append(this.g);
        sb.append(org.slf4j.helpers.c.f);
        e60.M m = this.a;
        sb.append(m != null ? m.Q() : "(null)");
        sb.append("...");
        e60.M m2 = this.b;
        sb.append(m2 != null ? m2.Q() : "(null)");
        sb.append(this.h ? ", fastForward" : "");
        sb.append(", srcRef=");
        sb.append(this.e);
        sb.append(this.f ? ", forceUpdate" : "");
        sb.append(", message=");
        if (this.i != null) {
            str = q20.g.g + this.i + q20.g.g;
        } else {
            str = "null";
        }
        sb.append(str);
        sb.append("]");
        return sb.toString();
    }

    public X0(e60.n0 n0Var, e60.InterfaceC0783b0 interfaceC0783b0, java.lang.String str, boolean z, java.lang.String str2, e60.M m) throws java.io.IOException {
        this(n0Var, interfaceC0783b0 != null ? interfaceC0783b0.getName() : null, interfaceC0783b0 != null ? interfaceC0783b0.a() : null, str, z, str2, m);
    }

    public X0(e60.n0 n0Var, java.lang.String str, e60.M m, java.lang.String str2, boolean z, java.lang.String str3, e60.M m2) throws java.io.IOException {
        e60.M mP0;
        if (str2 == null) {
            throw new java.lang.IllegalArgumentException(P50.a.d().W9);
        }
        if (m == null && str != null) {
            throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().cb, str));
        }
        if (str != null) {
            this.e = str;
        } else if (m != null && !m.w(e60.M.P0())) {
            this.e = m.Q();
        } else {
            this.e = null;
        }
        if (m != null) {
            this.b = m;
        } else {
            this.b = e60.M.P0();
        }
        this.c = str2;
        this.f = z;
        if (str3 != null && n0Var != null) {
            e60.i0 i0VarM2 = n0Var.M2(str3);
            this.k = i0VarM2;
            i0VarM2.E(true);
            this.k.J(org.eclipse.jgit.transport.W0.p, true);
            this.k.F(this.b);
            if (this.k.k() != null) {
                mP0 = this.k.k();
            } else {
                mP0 = e60.M.P0();
            }
            this.d = new org.eclipse.jgit.transport.C1357o1(true, str2, str3, mP0, this.b);
        } else {
            this.d = null;
        }
        this.j = n0Var;
        this.a = m2;
        this.g = org.eclipse.jgit.transport.X0.a.NOT_ATTEMPTED;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public X0(org.eclipse.jgit.transport.X0 x0, e60.M m) throws java.io.IOException {
        e60.n0 n0Var = x0.j;
        java.lang.String str = x0.e;
        java.lang.String str2 = x0.c;
        boolean z = x0.f;
        org.eclipse.jgit.transport.C1357o1 c1357o1 = x0.d;
        this(n0Var, str, str2, z, c1357o1 == null ? null : c1357o1.c(), m);
    }
}
