package P30;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class q implements java.lang.Cloneable, java.io.Serializable {
    public static final long e = -7529410654042457626L;
    public static final java.lang.String f = "http";
    public final java.lang.String a;
    public final java.lang.String b;
    public final int c;
    public final java.lang.String d;

    public q(java.lang.String str, int i, java.lang.String str2) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Host name may not be null");
        }
        this.a = str;
        java.util.Locale locale = java.util.Locale.ENGLISH;
        this.b = str.toLowerCase(locale);
        if (str2 != null) {
            this.d = str2.toLowerCase(locale);
        } else {
            this.d = "http";
        }
        this.c = i;
    }

    public java.lang.String a() {
        return this.a;
    }

    public int b() {
        return this.c;
    }

    public java.lang.String c() {
        return this.d;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        return super.clone();
    }

    public java.lang.String d() {
        if (this.c == -1) {
            return this.a;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(this.a.length() + 6);
        sb.append(this.a);
        sb.append(":");
        sb.append(java.lang.Integer.toString(this.c));
        return sb.toString();
    }

    public java.lang.String e() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(this.d);
        sb.append("://");
        sb.append(this.a);
        if (this.c != -1) {
            sb.append(f40.C0860a.d);
            sb.append(java.lang.Integer.toString(this.c));
        }
        return sb.toString();
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P30.q)) {
            return false;
        }
        P30.q qVar = (P30.q) obj;
        return this.b.equals(qVar.b) && this.c == qVar.c && this.d.equals(qVar.d);
    }

    public int hashCode() {
        return z40.f.d(z40.f.c(z40.f.d(17, this.b), this.c), this.d);
    }

    public java.lang.String toString() {
        return e();
    }

    public q(java.lang.String str, int i) {
        this(str, i, null);
    }

    public q(java.lang.String str) {
        this(str, -1, null);
    }

    public q(P30.q qVar) {
        this(qVar.a, qVar.c, qVar.d);
    }
}
