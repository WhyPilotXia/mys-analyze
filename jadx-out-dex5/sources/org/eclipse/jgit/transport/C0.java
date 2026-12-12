package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0 {
    public final java.lang.String a;
    public final org.eclipse.jgit.transport.D0 b;
    public final java.lang.String c;
    public final java.lang.String d;
    public final org.eclipse.jgit.transport.C0.a e;
    public final java.util.List<org.eclipse.jgit.transport.M0> f;
    public final java.lang.String g;

    public enum a {
        UNSOLICITED,
        BAD,
        MISSING,
        OK,
        SLOP;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static org.eclipse.jgit.transport.C0.a[] valuesCustom() {
            org.eclipse.jgit.transport.C0.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            org.eclipse.jgit.transport.C0.a[] aVarArr = new org.eclipse.jgit.transport.C0.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    public C0(java.lang.String str, org.eclipse.jgit.transport.D0 d0, java.lang.String str2, java.lang.String str3, org.eclipse.jgit.transport.C0.a aVar, java.util.List<org.eclipse.jgit.transport.M0> list, java.lang.String str4) {
        if (str == null || str.isEmpty()) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().l9, org.eclipse.jgit.transport.E0.p));
        }
        if (d0 == null) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().l9, org.eclipse.jgit.transport.E0.q));
        }
        if (str3 == null || str3.isEmpty()) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().l9, org.eclipse.jgit.transport.E0.s));
        }
        if (aVar == null) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().l9, "nonce status"));
        }
        if (list == null || list.isEmpty()) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().l9, "command"));
        }
        if (str4 == null || str4.isEmpty()) {
            throw new java.lang.IllegalArgumentException(P50.a.d().o9);
        }
        if (!str4.startsWith(org.eclipse.jgit.transport.E0.n) || !str4.endsWith("-----END PGP SIGNATURE-----\n")) {
            throw new java.lang.IllegalArgumentException(P50.a.d().o9);
        }
        this.a = str;
        this.b = d0;
        this.c = str2;
        this.d = str3;
        this.e = aVar;
        this.f = list;
        this.g = str4;
    }

    public static boolean a(org.eclipse.jgit.transport.C0 c0, org.eclipse.jgit.transport.C0 c02) {
        if (c0.f.size() != c02.f.size()) {
            return false;
        }
        for (int i = 0; i < c0.f.size(); i++) {
            org.eclipse.jgit.transport.M0 m0 = c0.f.get(i);
            org.eclipse.jgit.transport.M0 m02 = c02.f.get(i);
            if (!m0.k().w(m02.k()) || !m0.i().w(m02.i()) || !m0.o().equals(m02.o())) {
                return false;
            }
        }
        return true;
    }

    public java.util.List<org.eclipse.jgit.transport.M0> b() {
        return this.f;
    }

    public java.lang.String c() {
        return this.d;
    }

    public org.eclipse.jgit.transport.C0.a d() {
        return this.e;
    }

    public java.lang.String e() {
        return this.c;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof org.eclipse.jgit.transport.C0)) {
            return false;
        }
        org.eclipse.jgit.transport.C0 c0 = (org.eclipse.jgit.transport.C0) obj;
        return this.a.equals(c0.a) && this.b.equals(c0.b) && java.util.Objects.equals(this.c, c0.c) && this.e == c0.e && this.g.equals(c0.g) && a(this, c0);
    }

    public java.lang.String f() {
        return this.b.c();
    }

    public org.eclipse.jgit.transport.D0 g() {
        return this.b;
    }

    public java.lang.String h() {
        return this.g;
    }

    public int hashCode() {
        return this.g.hashCode();
    }

    public java.lang.String i() {
        return this.a;
    }

    public final java.lang.StringBuilder j() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(org.eclipse.jgit.transport.E0.p);
        sb.append(' ');
        sb.append(this.a);
        sb.append('\n');
        sb.append(org.eclipse.jgit.transport.E0.q);
        sb.append(' ');
        sb.append(f());
        sb.append('\n');
        if (this.c != null) {
            sb.append(org.eclipse.jgit.transport.E0.r);
            sb.append(' ');
            sb.append(this.c);
            sb.append('\n');
        }
        sb.append(org.eclipse.jgit.transport.E0.s);
        sb.append(' ');
        sb.append(this.d);
        sb.append('\n');
        sb.append('\n');
        for (org.eclipse.jgit.transport.M0 m0 : this.f) {
            sb.append(m0.k().Q());
            sb.append(' ');
            sb.append(m0.i().Q());
            sb.append(' ');
            sb.append(m0.o());
            sb.append('\n');
        }
        return sb;
    }

    public java.lang.String k() {
        return j().toString();
    }

    public java.lang.String l() {
        java.lang.StringBuilder sbJ = j();
        sbJ.append(this.g);
        return sbJ.toString();
    }

    public java.lang.String toString() {
        return getClass().getSimpleName() + '[' + l() + ']';
    }
}
