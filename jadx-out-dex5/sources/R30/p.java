package R30;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class p implements R30.m, java.io.Serializable {
    public static final long d = -7385699315228907265L;
    public final R30.q a;
    public final java.lang.String b;
    public final java.lang.String c;

    public p(java.lang.String str) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Username:password string may not be null");
        }
        int iIndexOf = str.indexOf(58);
        if (iIndexOf >= 0) {
            java.lang.String strSubstring = str.substring(0, iIndexOf);
            this.b = str.substring(iIndexOf + 1);
            str = strSubstring;
        } else {
            this.b = null;
        }
        int iIndexOf2 = str.indexOf(47);
        if (iIndexOf2 >= 0) {
            this.a = new R30.q(str.substring(0, iIndexOf2).toUpperCase(java.util.Locale.ENGLISH), str.substring(iIndexOf2 + 1));
        } else {
            this.a = new R30.q(null, str.substring(iIndexOf2 + 1));
        }
        this.c = null;
    }

    @Override // R30.m
    public java.lang.String a() {
        return this.b;
    }

    @Override // R30.m
    public java.security.Principal b() {
        return this.a;
    }

    public java.lang.String c() {
        return this.a.a();
    }

    public java.lang.String d() {
        return this.a.b();
    }

    public java.lang.String e() {
        return this.c;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof R30.p)) {
            return false;
        }
        R30.p pVar = (R30.p) obj;
        return z40.f.a(this.a, pVar.a) && z40.f.a(this.c, pVar.c);
    }

    public int hashCode() {
        return z40.f.d(z40.f.d(17, this.a), this.c);
    }

    public java.lang.String toString() {
        return "[principal: " + this.a + "][workstation: " + this.c + "]";
    }

    public p(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4) {
        if (str != null) {
            this.a = new R30.q(str4, str);
            this.b = str2;
            if (str3 != null) {
                this.c = str3.toUpperCase(java.util.Locale.ENGLISH);
                return;
            } else {
                this.c = null;
                return;
            }
        }
        throw new java.lang.IllegalArgumentException("User name may not be null");
    }
}
