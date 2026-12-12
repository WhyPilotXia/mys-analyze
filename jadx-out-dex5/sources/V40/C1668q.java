package v40;

@Q30.c
/* renamed from: v40.q, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1668q implements P30.M {
    public static final java.lang.String e = " ,;=()<>@:\\\"/[]?{}\t";
    public final P30.InterfaceC0309i a;
    public java.lang.String b;
    public java.lang.String c;
    public int d;

    public C1668q(P30.InterfaceC0309i interfaceC0309i) {
        if (interfaceC0309i == null) {
            throw new java.lang.IllegalArgumentException("Header iterator must not be null.");
        }
        this.a = interfaceC0309i;
        this.d = b(-1);
    }

    public java.lang.String a(java.lang.String str, int i, int i2) {
        return str.substring(i, i2);
    }

    public int b(int i) throws P30.G {
        int iD;
        if (i >= 0) {
            iD = d(i);
        } else {
            if (!this.a.hasNext()) {
                return -1;
            }
            this.b = this.a.a0().getValue();
            iD = 0;
        }
        int iE = e(iD);
        if (iE < 0) {
            this.c = null;
            return -1;
        }
        int iC = c(iE);
        this.c = a(this.b, iE, iC);
        return iC;
    }

    public int c(int i) {
        if (i < 0) {
            throw new java.lang.IllegalArgumentException("Token start position must not be negative: " + i);
        }
        int length = this.b.length();
        do {
            i++;
            if (i >= length) {
                break;
            }
        } while (g(this.b.charAt(i)));
        return i;
    }

    public int d(int i) {
        if (i < 0) {
            throw new java.lang.IllegalArgumentException("Search position must not be negative: " + i);
        }
        int length = this.b.length();
        boolean z = false;
        while (!z && i < length) {
            char cCharAt = this.b.charAt(i);
            if (h(cCharAt)) {
                z = true;
            } else {
                if (!i(cCharAt)) {
                    if (g(cCharAt)) {
                        throw new P30.G("Tokens without separator (pos " + i + "): " + this.b);
                    }
                    throw new P30.G("Invalid character after token (pos " + i + "): " + this.b);
                }
                i++;
            }
        }
        return i;
    }

    public int e(int i) {
        if (i < 0) {
            throw new java.lang.IllegalArgumentException("Search position must not be negative: " + i);
        }
        boolean z = false;
        while (!z) {
            java.lang.String str = this.b;
            if (str == null) {
                break;
            }
            int length = str.length();
            while (!z && i < length) {
                char cCharAt = this.b.charAt(i);
                if (h(cCharAt) || i(cCharAt)) {
                    i++;
                } else {
                    if (!g(this.b.charAt(i))) {
                        throw new P30.G("Invalid character before token (pos " + i + "): " + this.b);
                    }
                    z = true;
                }
            }
            if (!z) {
                if (this.a.hasNext()) {
                    this.b = this.a.a0().getValue();
                    i = 0;
                } else {
                    this.b = null;
                }
            }
        }
        if (z) {
            return i;
        }
        return -1;
    }

    public boolean f(char c) {
        return e.indexOf(c) >= 0;
    }

    public boolean g(char c) {
        if (java.lang.Character.isLetterOrDigit(c)) {
            return true;
        }
        return (java.lang.Character.isISOControl(c) || f(c)) ? false : true;
    }

    public boolean h(char c) {
        return c == ',';
    }

    @Override // P30.M, java.util.Iterator
    public boolean hasNext() {
        return this.c != null;
    }

    public boolean i(char c) {
        return c == '\t' || java.lang.Character.isSpaceChar(c);
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() throws P30.G, java.util.NoSuchElementException {
        return nextToken();
    }

    @Override // P30.M
    public java.lang.String nextToken() throws P30.G, java.util.NoSuchElementException {
        java.lang.String str = this.c;
        if (str == null) {
            throw new java.util.NoSuchElementException("Iteration already finished.");
        }
        this.d = b(this.d);
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() throws java.lang.UnsupportedOperationException {
        throw new java.lang.UnsupportedOperationException("Removing tokens is not supported.");
    }
}
