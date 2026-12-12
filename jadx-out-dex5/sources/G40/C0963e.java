package g40;

@Q30.b
/* renamed from: g40.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0963e {
    public final java.lang.String a;
    public final int b;
    public final java.lang.String c;
    public final boolean d;

    public C0963e(java.lang.String str, int i, java.lang.String str2, boolean z) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Host of origin may not be null");
        }
        if (str.trim().length() == 0) {
            throw new java.lang.IllegalArgumentException("Host of origin may not be blank");
        }
        if (i < 0) {
            throw new java.lang.IllegalArgumentException("Invalid port: " + i);
        }
        if (str2 == null) {
            throw new java.lang.IllegalArgumentException("Path of origin may not be null.");
        }
        this.a = str.toLowerCase(java.util.Locale.ENGLISH);
        this.b = i;
        if (str2.trim().length() != 0) {
            this.c = str2;
        } else {
            this.c = K50.c.r;
        }
        this.d = z;
    }

    public java.lang.String a() {
        return this.a;
    }

    public java.lang.String b() {
        return this.c;
    }

    public int c() {
        return this.b;
    }

    public boolean d() {
        return this.d;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append('[');
        if (this.d) {
            sb.append("(secure)");
        }
        sb.append(this.a);
        sb.append(f40.C0860a.d);
        sb.append(java.lang.Integer.toString(this.b));
        sb.append(this.c);
        sb.append(']');
        return sb.toString();
    }
}
