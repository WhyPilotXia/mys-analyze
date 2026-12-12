package R30;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g {
    public static final java.lang.String e = null;
    public static final int f = -1;
    public static final java.lang.String g = null;
    public static final java.lang.String h = null;
    public static final R30.g i = new R30.g(null, -1, null, null);
    public final java.lang.String a;
    public final java.lang.String b;
    public final java.lang.String c;
    public final int d;

    public g(java.lang.String str, int i2, java.lang.String str2, java.lang.String str3) {
        this.c = str == null ? e : str.toLowerCase(java.util.Locale.ENGLISH);
        this.d = i2 < 0 ? -1 : i2;
        this.b = str2 == null ? g : str2;
        this.a = str3 == null ? h : str3.toUpperCase(java.util.Locale.ENGLISH);
    }

    public java.lang.String a() {
        return this.c;
    }

    public int b() {
        return this.d;
    }

    public java.lang.String c() {
        return this.b;
    }

    public java.lang.String d() {
        return this.a;
    }

    public int e(R30.g gVar) {
        int i2;
        if (z40.f.a(this.a, gVar.a)) {
            i2 = 1;
        } else {
            java.lang.String str = this.a;
            java.lang.String str2 = h;
            if (str != str2 && gVar.a != str2) {
                return -1;
            }
            i2 = 0;
        }
        if (z40.f.a(this.b, gVar.b)) {
            i2 += 2;
        } else {
            java.lang.String str3 = this.b;
            java.lang.String str4 = g;
            if (str3 != str4 && gVar.b != str4) {
                return -1;
            }
        }
        int i3 = this.d;
        int i4 = gVar.d;
        if (i3 == i4) {
            i2 += 4;
        } else if (i3 != -1 && i4 != -1) {
            return -1;
        }
        if (z40.f.a(this.c, gVar.c)) {
            return i2 + 8;
        }
        java.lang.String str5 = this.c;
        java.lang.String str6 = e;
        if (str5 == str6 || gVar.c == str6) {
            return i2;
        }
        return -1;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof R30.g)) {
            return super.equals(obj);
        }
        R30.g gVar = (R30.g) obj;
        return z40.f.a(this.c, gVar.c) && this.d == gVar.d && z40.f.a(this.b, gVar.b) && z40.f.a(this.a, gVar.a);
    }

    public int hashCode() {
        return z40.f.d(z40.f.d(z40.f.c(z40.f.d(17, this.c), this.d), this.b), this.a);
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        java.lang.String str = this.a;
        if (str != null) {
            sb.append(str.toUpperCase(java.util.Locale.ENGLISH));
            sb.append(' ');
        }
        if (this.b != null) {
            sb.append('\'');
            sb.append(this.b);
            sb.append('\'');
        } else {
            sb.append("<any realm>");
        }
        if (this.c != null) {
            sb.append('@');
            sb.append(this.c);
            if (this.d >= 0) {
                sb.append(f40.C0860a.d);
                sb.append(this.d);
            }
        }
        return sb.toString();
    }

    public g(P30.q qVar, java.lang.String str, java.lang.String str2) {
        this(qVar.a(), qVar.b(), str, str2);
    }

    public g(P30.q qVar) {
        this(qVar, g, h);
    }

    public g(java.lang.String str, int i2, java.lang.String str2) {
        this(str, i2, str2, h);
    }

    public g(java.lang.String str, int i2) {
        this(str, i2, g, h);
    }

    public g(R30.g gVar) {
        if (gVar != null) {
            this.c = gVar.a();
            this.d = gVar.b();
            this.b = gVar.c();
            this.a = gVar.d();
            return;
        }
        throw new java.lang.IllegalArgumentException("Scope may not be null");
    }
}
