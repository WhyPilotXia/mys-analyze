package org.jsoup.parser;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class a {
    public static final char n = 65535;
    public static final int o = 12;
    public static final int p = 32768;
    public static final int q = 24576;
    public static final int r = 1024;
    public static final int s = 512;
    public char[] a;
    public java.io.Reader b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public java.lang.String[] h;

    @javax.annotation.Nullable
    public java.util.ArrayList<java.lang.Integer> i;
    public int j;
    public boolean k;

    @javax.annotation.Nullable
    public java.lang.String l;
    public int m;

    public a(java.io.Reader reader, int i) throws java.io.IOException {
        this.g = -1;
        this.h = new java.lang.String[512];
        this.i = null;
        this.j = 1;
        F60.f.m(reader);
        F60.f.f(reader.markSupported());
        this.b = reader;
        this.a = new char[java.lang.Math.min(i, 32768)];
        b();
    }

    public static boolean S(char[] cArr, int i, int i2, java.lang.String str) {
        if (i2 != str.length()) {
            return false;
        }
        int i3 = 0;
        while (true) {
            int i4 = i2 - 1;
            if (i2 == 0) {
                return true;
            }
            int i5 = i + 1;
            int i6 = i3 + 1;
            if (cArr[i] != str.charAt(i3)) {
                return false;
            }
            i = i5;
            i2 = i4;
            i3 = i6;
        }
    }

    public static java.lang.String c(char[] cArr, java.lang.String[] strArr, int i, int i2) {
        if (i2 > 12) {
            return new java.lang.String(cArr, i, i2);
        }
        if (i2 < 1) {
            return "";
        }
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            i3 = (i3 * 31) + cArr[i + i4];
        }
        int i5 = i3 & org.apache.commons.compress.archivers.zip.InterfaceC1277y.y4;
        java.lang.String str = strArr[i5];
        if (str != null && S(cArr, i, i2, str)) {
            return str;
        }
        java.lang.String str2 = new java.lang.String(cArr, i, i2);
        strArr[i5] = str2;
        return str2;
    }

    public final int A(int i) {
        if (!z()) {
            return 0;
        }
        int iBinarySearch = java.util.Collections.binarySearch(this.i, java.lang.Integer.valueOf(i));
        return iBinarySearch < -1 ? java.lang.Math.abs(iBinarySearch) - 2 : iBinarySearch;
    }

    public int B() {
        return C(Q());
    }

    public int C(int i) {
        if (!z()) {
            return 1;
        }
        int iA = A(i);
        return iA == -1 ? this.j : iA + this.j + 1;
    }

    public void D() throws java.io.IOException {
        if (this.c - this.e < 1024) {
            this.d = 0;
        }
        b();
        this.g = this.e;
    }

    public boolean E(java.lang.String str) throws java.io.IOException {
        b();
        if (!H(str)) {
            return false;
        }
        this.e += str.length();
        return true;
    }

    public boolean F(java.lang.String str) {
        if (!M(str)) {
            return false;
        }
        this.e += str.length();
        return true;
    }

    public boolean G(char c) {
        return !x() && this.a[this.e] == c;
    }

    public boolean H(java.lang.String str) throws java.io.IOException {
        b();
        int length = str.length();
        if (length > this.c - this.e) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (str.charAt(i) != this.a[this.e + i]) {
                return false;
            }
        }
        return true;
    }

    public boolean I(char... cArr) throws java.io.IOException {
        if (x()) {
            return false;
        }
        b();
        char c = this.a[this.e];
        for (char c2 : cArr) {
            if (c2 == c) {
                return true;
            }
        }
        return false;
    }

    public boolean J(char[] cArr) throws java.io.IOException {
        b();
        return !x() && java.util.Arrays.binarySearch(cArr, this.a[this.e]) >= 0;
    }

    public boolean K() {
        if (x()) {
            return false;
        }
        char c = this.a[this.e];
        return (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z');
    }

    public boolean L() {
        char c;
        return !x() && (c = this.a[this.e]) >= '0' && c <= '9';
    }

    public boolean M(java.lang.String str) throws java.io.IOException {
        b();
        int length = str.length();
        if (length > this.c - this.e) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (java.lang.Character.toUpperCase(str.charAt(i)) != java.lang.Character.toUpperCase(this.a[this.e + i])) {
                return false;
            }
        }
        return true;
    }

    public boolean N() {
        if (x()) {
            return false;
        }
        char c = this.a[this.e];
        return (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') || java.lang.Character.isLetter(c);
    }

    public int O(char c) throws java.io.IOException {
        b();
        for (int i = this.e; i < this.c; i++) {
            if (c == this.a[i]) {
                return i - this.e;
            }
        }
        return -1;
    }

    public int P(java.lang.CharSequence charSequence) throws java.io.IOException {
        b();
        char cCharAt = charSequence.charAt(0);
        int i = this.e;
        while (i < this.c) {
            if (cCharAt != this.a[i]) {
                do {
                    i++;
                    if (i >= this.c) {
                        break;
                    }
                } while (cCharAt != this.a[i]);
            }
            int i2 = i + 1;
            int length = (charSequence.length() + i2) - 1;
            int i3 = this.c;
            if (i < i3 && length <= i3) {
                int i4 = i2;
                for (int i5 = 1; i4 < length && charSequence.charAt(i5) == this.a[i4]; i5++) {
                    i4++;
                }
                if (i4 == length) {
                    return i - this.e;
                }
            }
            i = i2;
        }
        return -1;
    }

    public int Q() {
        return this.f + this.e;
    }

    public boolean R(int i, int i2, java.lang.String str) {
        return S(this.a, i, i2, str);
    }

    public void T() {
        int i = this.g;
        if (i == -1) {
            throw new E60.e(new java.io.IOException("Mark invalid"));
        }
        this.e = i;
        X();
    }

    public final void U() {
        if (z()) {
            if (this.i.size() > 0) {
                int iA = A(this.f);
                if (iA == -1) {
                    iA = 0;
                }
                java.lang.Integer num = this.i.get(iA);
                num.intValue();
                this.j += iA;
                this.i.clear();
                this.i.add(num);
            }
            for (int i = this.e; i < this.c; i++) {
                if (this.a[i] == '\n') {
                    this.i.add(java.lang.Integer.valueOf(this.f + 1 + i));
                }
            }
        }
    }

    public void V(boolean z) {
        if (z && this.i == null) {
            this.i = new java.util.ArrayList<>(P30.A.B);
            U();
        } else {
            if (z) {
                return;
            }
            this.i = null;
        }
    }

    public void W() {
        int i = this.e;
        if (i < 1) {
            throw new E60.e(new java.io.IOException("WTF: No buffer left to unconsume."));
        }
        this.e = i - 1;
    }

    public void X() {
        this.g = -1;
    }

    public void a() {
        this.e++;
    }

    public final void b() throws java.io.IOException {
        int i;
        int i2;
        boolean z;
        if (this.k || (i = this.e) < this.d) {
            return;
        }
        int i3 = this.g;
        if (i3 != -1) {
            i2 = i - i3;
            i = i3;
        } else {
            i2 = 0;
        }
        try {
            long j = i;
            long jSkip = this.b.skip(j);
            this.b.mark(32768);
            int i4 = 0;
            while (true) {
                z = true;
                if (i4 > 1024) {
                    break;
                }
                java.io.Reader reader = this.b;
                char[] cArr = this.a;
                int i5 = reader.read(cArr, i4, cArr.length - i4);
                if (i5 == -1) {
                    this.k = true;
                }
                if (i5 <= 0) {
                    break;
                } else {
                    i4 += i5;
                }
            }
            this.b.reset();
            if (i4 > 0) {
                if (jSkip != j) {
                    z = false;
                }
                F60.f.f(z);
                this.c = i4;
                this.f += i;
                this.e = i2;
                if (this.g != -1) {
                    this.g = 0;
                }
                this.d = java.lang.Math.min(i4, 24576);
            }
            U();
            this.l = null;
        } catch (java.io.IOException e) {
            throw new E60.e(e);
        }
    }

    public void d() {
        java.io.Reader reader = this.b;
        if (reader == null) {
            return;
        }
        try {
            reader.close();
        } catch (java.io.IOException unused) {
        } catch (java.lang.Throwable th) {
            this.b = null;
            this.a = null;
            this.h = null;
            throw th;
        }
        this.b = null;
        this.a = null;
        this.h = null;
    }

    public int e() {
        return f(Q());
    }

    public int f(int i) {
        int iA;
        if (z() && (iA = A(i)) != -1) {
            return (i - this.i.get(iA).intValue()) + 1;
        }
        return i + 1;
    }

    public char g() throws java.io.IOException {
        b();
        char c = y() ? n : this.a[this.e];
        this.e++;
        return c;
    }

    public java.lang.String h(boolean z) {
        int i = this.e;
        int i2 = this.c;
        char[] cArr = this.a;
        int i3 = i;
        while (i3 < i2) {
            char c = cArr[i3];
            if (c == 0) {
                break;
            }
            if (c != '\"') {
                if (c == '&') {
                    break;
                }
                if (c == '\'') {
                    if (!z) {
                        break;
                        break;
                    }
                    break;
                }
                continue;
                i3++;
            }
            if (!z) {
                break;
            }
            i3++;
        }
        this.e = i3;
        return i3 > i ? c(this.a, this.h, i, i3 - i) : "";
    }

    public java.lang.String i() {
        int i = this.e;
        int i2 = this.c;
        char[] cArr = this.a;
        int i3 = i;
        while (i3 < i2) {
            char c = cArr[i3];
            if (c == 0 || c == '&' || c == '<') {
                break;
            }
            i3++;
        }
        this.e = i3;
        return i3 > i ? c(this.a, this.h, i, i3 - i) : "";
    }

    public java.lang.String j() throws java.io.IOException {
        int i;
        char c;
        b();
        int i2 = this.e;
        while (true) {
            i = this.e;
            if (i >= this.c || (c = this.a[i]) < '0' || c > '9') {
                break;
            }
            this.e = i + 1;
        }
        return c(this.a, this.h, i2, i - i2);
    }

    public java.lang.String k() throws java.io.IOException {
        int i;
        char c;
        b();
        int i2 = this.e;
        while (true) {
            i = this.e;
            if (i >= this.c || (((c = this.a[i]) < '0' || c > '9') && ((c < 'A' || c > 'F') && (c < 'a' || c > 'f')))) {
                break;
            }
            this.e = i + 1;
        }
        return c(this.a, this.h, i2, i - i2);
    }

    public java.lang.String l() throws java.io.IOException {
        char c;
        b();
        int i = this.e;
        while (true) {
            int i2 = this.e;
            if (i2 >= this.c || (((c = this.a[i2]) < 'A' || c > 'Z') && ((c < 'a' || c > 'z') && !java.lang.Character.isLetter(c)))) {
                break;
            }
            this.e++;
        }
        return c(this.a, this.h, i, this.e - i);
    }

    public java.lang.String m() throws java.io.IOException {
        char c;
        b();
        int i = this.e;
        while (true) {
            int i2 = this.e;
            if (i2 >= this.c || (((c = this.a[i2]) < 'A' || c > 'Z') && ((c < 'a' || c > 'z') && !java.lang.Character.isLetter(c)))) {
                break;
            }
            this.e++;
        }
        while (!y()) {
            char[] cArr = this.a;
            int i3 = this.e;
            char c2 = cArr[i3];
            if (c2 < '0' || c2 > '9') {
                break;
            }
            this.e = i3 + 1;
        }
        return c(this.a, this.h, i, this.e - i);
    }

    public java.lang.String n() {
        int i = this.e;
        int i2 = this.c;
        char[] cArr = this.a;
        int i3 = i;
        while (i3 < i2) {
            char c = cArr[i3];
            if (c == 0 || c == '<') {
                break;
            }
            i3++;
        }
        this.e = i3;
        return i3 > i ? c(this.a, this.h, i, i3 - i) : "";
    }

    public java.lang.String o() throws java.io.IOException {
        b();
        int i = this.e;
        int i2 = this.c;
        char[] cArr = this.a;
        int i3 = i;
        while (i3 < i2) {
            char c = cArr[i3];
            if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ' || c == '/' || c == '<' || c == '>') {
                break;
            }
            i3++;
        }
        this.e = i3;
        return i3 > i ? c(this.a, this.h, i, i3 - i) : "";
    }

    public java.lang.String p(char c) throws java.io.IOException {
        int iO = O(c);
        if (iO == -1) {
            return t();
        }
        java.lang.String strC = c(this.a, this.h, this.e, iO);
        this.e += iO;
        return strC;
    }

    public java.lang.String q(java.lang.String str) throws java.io.IOException {
        int iP = P(str);
        if (iP != -1) {
            java.lang.String strC = c(this.a, this.h, this.e, iP);
            this.e += iP;
            return strC;
        }
        if (this.c - this.e < str.length()) {
            return t();
        }
        int length = (this.c - str.length()) + 1;
        char[] cArr = this.a;
        java.lang.String[] strArr = this.h;
        int i = this.e;
        java.lang.String strC2 = c(cArr, strArr, i, length - i);
        this.e = length;
        return strC2;
    }

    public java.lang.String r(char... cArr) throws java.io.IOException {
        b();
        int i = this.e;
        int i2 = this.c;
        char[] cArr2 = this.a;
        int i3 = i;
        loop0: while (i3 < i2) {
            for (char c : cArr) {
                if (cArr2[i3] == c) {
                    break loop0;
                }
            }
            i3++;
        }
        this.e = i3;
        return i3 > i ? c(this.a, this.h, i, i3 - i) : "";
    }

    public java.lang.String s(char... cArr) throws java.io.IOException {
        b();
        int i = this.e;
        int i2 = this.c;
        char[] cArr2 = this.a;
        int i3 = i;
        while (i3 < i2 && java.util.Arrays.binarySearch(cArr, cArr2[i3]) < 0) {
            i3++;
        }
        this.e = i3;
        return i3 > i ? c(this.a, this.h, i, i3 - i) : "";
    }

    public java.lang.String t() throws java.io.IOException {
        b();
        char[] cArr = this.a;
        java.lang.String[] strArr = this.h;
        int i = this.e;
        java.lang.String strC = c(cArr, strArr, i, this.c - i);
        this.e = this.c;
        return strC;
    }

    public java.lang.String toString() {
        int i = this.c;
        int i2 = this.e;
        return i - i2 < 0 ? "" : new java.lang.String(this.a, i2, i - i2);
    }

    public boolean u(java.lang.String str) throws java.io.IOException {
        if (str.equals(this.l)) {
            int i = this.m;
            if (i == -1) {
                return false;
            }
            if (i >= this.e) {
                return true;
            }
        }
        this.l = str;
        java.util.Locale locale = java.util.Locale.ENGLISH;
        int iP = P(str.toLowerCase(locale));
        if (iP > -1) {
            this.m = this.e + iP;
            return true;
        }
        int iP2 = P(str.toUpperCase(locale));
        boolean z = iP2 > -1;
        this.m = z ? this.e + iP2 : -1;
        return z;
    }

    public char v() throws java.io.IOException {
        b();
        return y() ? n : this.a[this.e];
    }

    public java.lang.String w() {
        return B() + ":" + e();
    }

    public boolean x() throws java.io.IOException {
        b();
        return this.e >= this.c;
    }

    public final boolean y() {
        return this.e >= this.c;
    }

    public boolean z() {
        return this.i != null;
    }

    public a(java.io.Reader reader) {
        this(reader, 32768);
    }

    public a(java.lang.String str) {
        this(new java.io.StringReader(str), str.length());
    }
}
