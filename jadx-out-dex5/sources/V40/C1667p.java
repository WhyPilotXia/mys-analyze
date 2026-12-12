package v40;

@Q30.b
/* renamed from: v40.p, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1667p implements P30.L, java.lang.Cloneable, java.io.Serializable {
    public static final long d = -2443303766890459269L;
    public final P30.I a;
    public final int b;
    public final java.lang.String c;

    public C1667p(P30.I i, int i2, java.lang.String str) {
        if (i == null) {
            throw new java.lang.IllegalArgumentException("Protocol version may not be null.");
        }
        if (i2 < 0) {
            throw new java.lang.IllegalArgumentException("Status code may not be negative.");
        }
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override // P30.L
    public P30.I a() {
        return this.a;
    }

    @Override // P30.L
    public java.lang.String b() {
        return this.c;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        return super.clone();
    }

    @Override // P30.L
    public int getStatusCode() {
        return this.b;
    }

    public java.lang.String toString() {
        return v40.C1662k.a.d(null, this).toString();
    }
}
