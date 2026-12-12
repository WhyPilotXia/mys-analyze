package v40;

@Q30.b
/* renamed from: v40.n, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1665n implements P30.E, java.lang.Cloneable, java.io.Serializable {
    public static final long c = -6437800749411518984L;
    public final java.lang.String a;
    public final java.lang.String b;

    public C1665n(java.lang.String str, java.lang.String str2) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Name may not be null");
        }
        this.a = str;
        this.b = str2;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        return super.clone();
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P30.E)) {
            return false;
        }
        v40.C1665n c1665n = (v40.C1665n) obj;
        return this.a.equals(c1665n.a) && z40.f.a(this.b, c1665n.b);
    }

    @Override // P30.E
    public java.lang.String getName() {
        return this.a;
    }

    @Override // P30.E
    public java.lang.String getValue() {
        return this.b;
    }

    public int hashCode() {
        return z40.f.d(z40.f.d(17, this.a), this.b);
    }

    public java.lang.String toString() {
        if (this.b == null) {
            return this.a;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(this.a.length() + 1 + this.b.length());
        sb.append(this.a);
        sb.append("=");
        sb.append(this.b);
        return sb.toString();
    }
}
