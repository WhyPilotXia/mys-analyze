package v40;

@Q30.c
/* renamed from: v40.i, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1660i extends v40.AbstractC1652a implements P30.t {
    public final java.lang.String c;
    public final java.lang.String d;
    public P30.K e;

    public C1660i(java.lang.String str, java.lang.String str2) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Method name may not be null");
        }
        if (str2 == null) {
            throw new java.lang.IllegalArgumentException("Request URI may not be null");
        }
        this.c = str;
        this.d = str2;
        this.e = null;
    }

    @Override // P30.s
    public P30.I a() {
        return z().a();
    }

    public java.lang.String toString() {
        return this.c + org.eclipse.jgit.transport.M.c + this.d + org.eclipse.jgit.transport.M.c + this.a;
    }

    @Override // P30.t
    public P30.K z() {
        if (this.e == null) {
            this.e = new v40.C1666o(this.c, this.d, w40.l.f(getParams()));
        }
        return this.e;
    }

    public C1660i(java.lang.String str, java.lang.String str2, P30.I i) {
        this(new v40.C1666o(str, str2, i));
    }

    public C1660i(P30.K k) {
        if (k != null) {
            this.e = k;
            this.c = k.getMethod();
            this.d = k.getUri();
            return;
        }
        throw new java.lang.IllegalArgumentException("Request line may not be null");
    }
}
