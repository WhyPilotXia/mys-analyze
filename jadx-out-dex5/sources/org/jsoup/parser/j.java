package org.jsoup.parser;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class j {
    public static final char c = '\\';
    public java.lang.String a;
    public int b = 0;

    public j(java.lang.String str) {
        F60.f.m(str);
        this.a = str;
    }

    public static java.lang.String x(java.lang.String str) {
        java.lang.StringBuilder sbB = G60.f.b();
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        int i = 0;
        char c2 = 0;
        while (i < length) {
            char c3 = charArray[i];
            if (c3 != '\\') {
                sbB.append(c3);
            } else if (c2 == '\\') {
                sbB.append(c3);
            }
            i++;
            c2 = c3;
        }
        return G60.f.q(sbB);
    }

    public void a(java.lang.String str) {
        this.a = str + this.a.substring(this.b);
        this.b = 0;
    }

    public void b() {
        if (o()) {
            return;
        }
        this.b++;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x007c A[LOOP:0: B:3:0x0009->B:44:0x007c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0055 A[EDGE_INSN: B:46:0x0055->B:38:0x0055 BREAK  A[LOOP:0: B:3:0x0009->B:44:0x007c], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public java.lang.String c(char c2, char c3) {
        int i = -1;
        int i2 = -1;
        char c4 = 0;
        boolean z = false;
        boolean z2 = false;
        int i3 = 0;
        boolean z3 = false;
        while (!o()) {
            char cF = f();
            if (c4 != '\\') {
                if (cF == '\'' && cF != c2 && !z) {
                    z2 = !z2;
                } else if (cF == '\"' && cF != c2 && !z2) {
                    z = !z;
                }
                if (!z2 && !z && !z3) {
                    if (cF == c2) {
                        i3++;
                        if (i == -1) {
                            i = this.b;
                        }
                    } else if (cF == c3) {
                        i3--;
                    }
                }
                if (i3 > 0) {
                    break;
                }
                c4 = cF;
            } else if (cF == 'Q') {
                z3 = true;
            } else if (cF == 'E') {
                z3 = false;
            }
            if (i3 > 0 && c4 != 0) {
                i2 = this.b;
            }
            if (i3 > 0) {
            }
        }
        java.lang.String strSubstring = i2 >= 0 ? this.a.substring(i, i2) : "";
        if (i3 > 0) {
            F60.f.c("Did not find balanced marker at '" + strSubstring + "'");
        }
        return strSubstring;
    }

    public java.lang.String d(java.lang.String str) {
        java.lang.String strJ = j(str);
        p(str);
        return strJ;
    }

    public java.lang.String e(java.lang.String str) {
        java.lang.String strL = l(str);
        p(str);
        return strL;
    }

    public char f() {
        java.lang.String str = this.a;
        int i = this.b;
        this.b = i + 1;
        return str.charAt(i);
    }

    public void g(java.lang.String str) {
        if (!q(str)) {
            throw new java.lang.IllegalStateException("Queue did not match expected sequence");
        }
        int length = str.length();
        if (length > w()) {
            throw new java.lang.IllegalStateException("Queue not long enough to consume sequence");
        }
        this.b += length;
    }

    public java.lang.String h() {
        int i = this.b;
        while (!o() && (u() || r(Y30.f.h, '_'))) {
            this.b++;
        }
        return this.a.substring(i, this.b);
    }

    public java.lang.String i() {
        int i = this.b;
        while (!o() && (u() || s("*|", "|", "_", "-"))) {
            this.b++;
        }
        return this.a.substring(i, this.b);
    }

    public java.lang.String j(java.lang.String str) {
        int iIndexOf = this.a.indexOf(str, this.b);
        if (iIndexOf == -1) {
            return v();
        }
        java.lang.String strSubstring = this.a.substring(this.b, iIndexOf);
        this.b += strSubstring.length();
        return strSubstring;
    }

    public java.lang.String k(java.lang.String... strArr) {
        int i = this.b;
        while (!o() && !s(strArr)) {
            this.b++;
        }
        return this.a.substring(i, this.b);
    }

    public java.lang.String l(java.lang.String str) {
        int i = this.b;
        java.lang.String strSubstring = str.substring(0, 1);
        boolean zEquals = strSubstring.toLowerCase().equals(strSubstring.toUpperCase());
        while (!o() && !q(str)) {
            if (zEquals) {
                int iIndexOf = this.a.indexOf(strSubstring, this.b);
                int i2 = this.b;
                int i3 = iIndexOf - i2;
                if (i3 == 0) {
                    this.b = i2 + 1;
                } else if (i3 < 0) {
                    this.b = this.a.length();
                } else {
                    this.b = i2 + i3;
                }
            } else {
                this.b++;
            }
        }
        return this.a.substring(i, this.b);
    }

    public boolean m() {
        boolean z = false;
        while (t()) {
            this.b++;
            z = true;
        }
        return z;
    }

    public java.lang.String n() {
        int i = this.b;
        while (u()) {
            this.b++;
        }
        return this.a.substring(i, this.b);
    }

    public boolean o() {
        return w() == 0;
    }

    public boolean p(java.lang.String str) {
        if (!q(str)) {
            return false;
        }
        this.b += str.length();
        return true;
    }

    public boolean q(java.lang.String str) {
        return this.a.regionMatches(true, this.b, str, 0, str.length());
    }

    public boolean r(char... cArr) {
        if (o()) {
            return false;
        }
        for (char c2 : cArr) {
            if (this.a.charAt(this.b) == c2) {
                return true;
            }
        }
        return false;
    }

    public boolean s(java.lang.String... strArr) {
        for (java.lang.String str : strArr) {
            if (q(str)) {
                return true;
            }
        }
        return false;
    }

    public boolean t() {
        return !o() && G60.f.j(this.a.charAt(this.b));
    }

    public java.lang.String toString() {
        return this.a.substring(this.b);
    }

    public boolean u() {
        return !o() && java.lang.Character.isLetterOrDigit(this.a.charAt(this.b));
    }

    public java.lang.String v() {
        java.lang.String strSubstring = this.a.substring(this.b);
        this.b = this.a.length();
        return strSubstring;
    }

    public final int w() {
        return this.a.length() - this.b;
    }
}
