package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class V0 implements java.io.Serializable {
    public static final long f = 1;
    public static final java.lang.String g = "/*";
    public boolean a;
    public boolean b;
    public org.eclipse.jgit.transport.V0.a c;
    public java.lang.String d;
    public java.lang.String e;

    public enum a {
        REQUIRE_MATCH,
        ALLOW_MISMATCH;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static org.eclipse.jgit.transport.V0.a[] valuesCustom() {
            org.eclipse.jgit.transport.V0.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            org.eclipse.jgit.transport.V0.a[] aVarArr = new org.eclipse.jgit.transport.V0.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    public V0() {
        this.a = false;
        this.b = false;
        this.d = "HEAD";
        this.e = null;
        this.c = org.eclipse.jgit.transport.V0.a.REQUIRE_MATCH;
    }

    public static java.lang.String a(java.lang.String str) {
        if (str == null || m(str)) {
            return str;
        }
        throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().B6, str));
    }

    public static boolean b(java.lang.String str, java.lang.String str2) {
        if (v60.Y.a(str, str2)) {
            return true;
        }
        if (str == null || str2 == null) {
            return false;
        }
        return str.equals(str2);
    }

    public static java.lang.String i(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        int iIndexOf = str2.indexOf(42);
        int length = str2.length() - (iIndexOf + 1);
        int iIndexOf2 = str3.indexOf(42);
        return java.lang.String.valueOf(str3.substring(0, iIndexOf2)) + str.substring(iIndexOf, str.length() - length) + str3.substring(iIndexOf2 + 1);
    }

    public static boolean m(java.lang.String str) {
        if (str.startsWith(K50.c.r) || str.contains("//") || str.endsWith(K50.c.r)) {
            return false;
        }
        int iIndexOf = str.indexOf(42);
        return iIndexOf == -1 || str.indexOf(42, iIndexOf + 1) <= iIndexOf;
    }

    public static boolean o(java.lang.String str) {
        return str != null && str.contains(R60.h.X1);
    }

    public org.eclipse.jgit.transport.V0 c(e60.InterfaceC0783b0 interfaceC0783b0) {
        return d(interfaceC0783b0.getName());
    }

    public org.eclipse.jgit.transport.V0 d(java.lang.String str) {
        if (this.c == org.eclipse.jgit.transport.V0.a.REQUIRE_MATCH) {
            return n() ? new org.eclipse.jgit.transport.V0(this).e(str) : this;
        }
        throw new java.lang.IllegalStateException(P50.a.d().G5);
    }

    public final org.eclipse.jgit.transport.V0 e(java.lang.String str) {
        java.lang.String str2 = this.d;
        java.lang.String str3 = this.e;
        this.b = false;
        this.d = i(str, str3, str2);
        this.e = str;
        return this;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof org.eclipse.jgit.transport.V0)) {
            return false;
        }
        org.eclipse.jgit.transport.V0 v0 = (org.eclipse.jgit.transport.V0) obj;
        return l() == v0.l() && n() == v0.n() && b(k(), v0.k()) && b(j(), v0.j());
    }

    public org.eclipse.jgit.transport.V0 f(e60.InterfaceC0783b0 interfaceC0783b0) {
        return g(interfaceC0783b0.getName());
    }

    public org.eclipse.jgit.transport.V0 g(java.lang.String str) {
        if (this.c == org.eclipse.jgit.transport.V0.a.REQUIRE_MATCH) {
            return n() ? new org.eclipse.jgit.transport.V0(this).h(str) : this;
        }
        throw new java.lang.IllegalStateException(P50.a.d().G5);
    }

    public final org.eclipse.jgit.transport.V0 h(java.lang.String str) {
        java.lang.String str2 = this.d;
        java.lang.String str3 = this.e;
        this.b = false;
        this.d = str;
        this.e = i(str, str2, str3);
        return this;
    }

    public int hashCode() {
        int iHashCode = k() != null ? k().hashCode() : 0;
        return j() != null ? (iHashCode * 31) + j().hashCode() : iHashCode;
    }

    public java.lang.String j() {
        return this.e;
    }

    public java.lang.String k() {
        return this.d;
    }

    public boolean l() {
        return this.a;
    }

    public boolean n() {
        return this.b;
    }

    public final boolean p(java.lang.String str, java.lang.String str2) {
        if (str2 == null) {
            return false;
        }
        if (!o(str2)) {
            return str.equals(str2);
        }
        int iIndexOf = str2.indexOf(42);
        java.lang.String strSubstring = str2.substring(0, iIndexOf);
        java.lang.String strSubstring2 = str2.substring(iIndexOf + 1);
        return str.length() > strSubstring.length() + strSubstring2.length() && str.startsWith(strSubstring) && str.endsWith(strSubstring2);
    }

    public boolean q(e60.InterfaceC0783b0 interfaceC0783b0) {
        return p(interfaceC0783b0.getName(), j());
    }

    public boolean r(java.lang.String str) {
        return p(str, j());
    }

    public boolean s(e60.InterfaceC0783b0 interfaceC0783b0) {
        return p(interfaceC0783b0.getName(), k());
    }

    public boolean t(java.lang.String str) {
        return p(str, k());
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        if (l()) {
            sb.append('+');
        }
        if (k() != null) {
            sb.append(k());
        }
        if (j() != null) {
            sb.append(f40.C0860a.d);
            sb.append(j());
        }
        return sb.toString();
    }

    public org.eclipse.jgit.transport.V0 u(java.lang.String str) {
        org.eclipse.jgit.transport.V0 v0 = new org.eclipse.jgit.transport.V0(this);
        java.lang.String strA = a(str);
        v0.e = strA;
        if (o(strA) && v0.d == null) {
            throw new java.lang.IllegalStateException(P50.a.d().bb);
        }
        if (o(v0.d) == o(v0.e)) {
            return v0;
        }
        throw new java.lang.IllegalStateException(P50.a.d().ab);
    }

    public org.eclipse.jgit.transport.V0 v(boolean z) {
        org.eclipse.jgit.transport.V0 v0 = new org.eclipse.jgit.transport.V0(this);
        v0.a = z;
        return v0;
    }

    public org.eclipse.jgit.transport.V0 w(java.lang.String str) {
        org.eclipse.jgit.transport.V0 v0 = new org.eclipse.jgit.transport.V0(this);
        java.lang.String strA = a(str);
        v0.d = strA;
        if (o(strA) && v0.e == null) {
            throw new java.lang.IllegalStateException(P50.a.d().k3);
        }
        if (o(v0.d) == o(v0.e)) {
            return v0;
        }
        throw new java.lang.IllegalStateException(P50.a.d().ab);
    }

    public org.eclipse.jgit.transport.V0 x(java.lang.String str, java.lang.String str2) {
        if (o(str) != o(str2)) {
            throw new java.lang.IllegalStateException(P50.a.d().ab);
        }
        org.eclipse.jgit.transport.V0 v0 = new org.eclipse.jgit.transport.V0(this);
        v0.b = o(str);
        v0.d = str;
        v0.e = str2;
        return v0;
    }

    public V0(java.lang.String str, org.eclipse.jgit.transport.V0.a aVar) {
        java.lang.String strSubstring;
        this.c = aVar;
        if (str.startsWith(R60.h.Y1)) {
            this.a = true;
            strSubstring = str.substring(1);
        } else {
            strSubstring = str;
        }
        int iLastIndexOf = strSubstring.lastIndexOf(58);
        if (iLastIndexOf == 0) {
            java.lang.String strSubstring2 = strSubstring.substring(1);
            if (o(strSubstring2)) {
                this.b = true;
                if (aVar == org.eclipse.jgit.transport.V0.a.REQUIRE_MATCH) {
                    throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().A6, str));
                }
            }
            this.e = a(strSubstring2);
            return;
        }
        if (iLastIndexOf > 0) {
            java.lang.String strSubstring3 = strSubstring.substring(0, iLastIndexOf);
            java.lang.String strSubstring4 = strSubstring.substring(iLastIndexOf + 1);
            if (o(strSubstring3) && o(strSubstring4)) {
                this.b = true;
            } else if (o(strSubstring3) || o(strSubstring4)) {
                this.b = true;
                if (aVar == org.eclipse.jgit.transport.V0.a.REQUIRE_MATCH) {
                    throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().A6, str));
                }
            }
            this.d = a(strSubstring3);
            this.e = a(strSubstring4);
            return;
        }
        if (o(strSubstring)) {
            if (aVar != org.eclipse.jgit.transport.V0.a.REQUIRE_MATCH) {
                this.b = true;
            } else {
                throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().A6, str));
            }
        }
        this.d = a(strSubstring);
    }

    public V0(java.lang.String str) {
        this(str, org.eclipse.jgit.transport.V0.a.REQUIRE_MATCH);
    }

    public V0(org.eclipse.jgit.transport.V0 v0) {
        this.a = v0.l();
        this.b = v0.n();
        this.d = v0.k();
        this.e = v0.j();
        this.c = v0.c;
    }
}
