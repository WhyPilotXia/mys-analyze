package v40;

@Q30.b
/* renamed from: v40.o, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1666o implements P30.K, java.lang.Cloneable, java.io.Serializable {
    public static final long d = 2810581718468737193L;
    public final P30.I a;
    public final java.lang.String b;
    public final java.lang.String c;

    public C1666o(java.lang.String str, java.lang.String str2, P30.I i) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Method must not be null.");
        }
        if (str2 == null) {
            throw new java.lang.IllegalArgumentException("URI must not be null.");
        }
        if (i == null) {
            throw new java.lang.IllegalArgumentException("Protocol version must not be null.");
        }
        this.b = str;
        this.c = str2;
        this.a = i;
    }

    @Override // P30.K
    public P30.I a() {
        return this.a;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        return super.clone();
    }

    @Override // P30.K
    public java.lang.String getMethod() {
        return this.b;
    }

    @Override // P30.K
    public java.lang.String getUri() {
        return this.c;
    }

    public java.lang.String toString() {
        return v40.C1662k.a.b(null, this).toString();
    }
}
