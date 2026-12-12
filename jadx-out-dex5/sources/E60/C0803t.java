package e60;

/* renamed from: e60.t, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0803t {
    public java.lang.String a;
    public java.lang.String b;
    public java.lang.String c;
    public java.lang.String d;
    public java.lang.String e;
    public java.lang.String f;
    public java.lang.String g;

    public static boolean a(java.lang.String str, java.lang.String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str == null || str2 == null) {
            return false;
        }
        return v60.e0.d(str, str2);
    }

    public static boolean b(java.lang.String str, java.lang.String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str == null || str2 == null) {
            return false;
        }
        return str.equals(str2);
    }

    public e60.C0803t c(java.lang.String str) {
        e60.C0803t c0803t = new e60.C0803t();
        c0803t.a = this.a;
        c0803t.b = this.b;
        c0803t.c = this.c;
        c0803t.d = this.d;
        c0803t.e = str;
        c0803t.f = this.f;
        c0803t.g = this.g;
        return c0803t;
    }

    public boolean d(java.lang.String str, java.lang.String str2) {
        return a(this.b, str) && b(this.c, str2);
    }

    public boolean e(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        return a(this.b, str) && b(this.c, str2) && a(this.d, str3);
    }

    public java.lang.String toString() {
        java.lang.String str = this.b;
        if (str == null) {
            return "<empty>";
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(str);
        if (this.c != null) {
            sb.append(".");
            sb.append(this.c);
        }
        if (this.d != null) {
            sb.append(".");
            sb.append(this.d);
        }
        if (this.e != null) {
            sb.append("=");
            sb.append(this.e);
        }
        return sb.toString();
    }
}
