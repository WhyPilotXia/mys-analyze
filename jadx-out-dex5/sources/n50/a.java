package N50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a {
    public static final R60.c d = R60.e.l(N50.a.class);
    public static final char e = '/';
    public final N50.b a;
    public final boolean b;
    public final boolean c;

    public a(java.lang.String str) {
        N50.b bVarG;
        char cCharAt;
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Pattern must not be null!");
        }
        if (str.length() == 0) {
            this.c = false;
            this.b = false;
            this.a = N50.b.a;
            return;
        }
        boolean z = str.charAt(0) == '!';
        this.b = z;
        if (z) {
            str = str.substring(1);
            if (str.length() == 0) {
                this.c = false;
                this.a = N50.b.a;
                return;
            }
        }
        if (str.charAt(0) == '#') {
            this.a = N50.b.a;
            this.c = false;
            return;
        }
        if (str.charAt(0) == '\\' && str.length() > 1 && ((cCharAt = str.charAt(1)) == '!' || cCharAt == '#')) {
            str = str.substring(1);
        }
        boolean zI = O50.e.i(str);
        this.c = zI;
        if (zI) {
            str = O50.e.p(O50.e.q(str), '/');
            if (str.length() == 0) {
                this.a = N50.b.a;
                return;
            }
        }
        try {
            bVarG = O50.d.g(str, '/', zI);
        } catch (H50.r e2) {
            N50.b bVar = N50.b.a;
            d.b(e2.getMessage(), e2);
            bVarG = bVar;
        }
        this.a = bVarG;
    }

    public boolean a() {
        return this.c;
    }

    public boolean b() {
        return !(this.a instanceof O50.d);
    }

    public boolean c() {
        return this.b;
    }

    public boolean d() {
        return !this.b;
    }

    public boolean e() {
        return this.a == N50.b.a;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N50.a)) {
            return false;
        }
        N50.a aVar = (N50.a) obj;
        if (this.b == aVar.b && this.c == aVar.c) {
            return this.a.equals(aVar.a);
        }
        return false;
    }

    public boolean f(java.lang.String str, boolean z) {
        return g(str, z, false);
    }

    public boolean g(java.lang.String str, boolean z, boolean z2) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return this.a.b(str, z, z2);
    }

    public int hashCode() {
        int i = ((((this.b ? 1231 : 1237) + 31) * 31) + (this.c ? 1231 : 1237)) * 31;
        N50.b bVar = this.a;
        return i + (bVar == null ? 0 : bVar.hashCode());
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        if (this.b) {
            sb.append('!');
        }
        sb.append(this.a);
        if (this.c) {
            sb.append('/');
        }
        return sb.toString();
    }
}
