package R30;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class r implements R30.m, java.io.Serializable {
    public static final long c = 243343858802739403L;
    public final R30.j a;
    public final java.lang.String b;

    public r(java.lang.String str) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Username:password string may not be null");
        }
        int iIndexOf = str.indexOf(58);
        if (iIndexOf >= 0) {
            this.a = new R30.j(str.substring(0, iIndexOf));
            this.b = str.substring(iIndexOf + 1);
        } else {
            this.a = new R30.j(str);
            this.b = null;
        }
    }

    @Override // R30.m
    public java.lang.String a() {
        return this.b;
    }

    @Override // R30.m
    public java.security.Principal b() {
        return this.a;
    }

    public java.lang.String c() {
        return this.a.getName();
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof R30.r) && z40.f.a(this.a, ((R30.r) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public java.lang.String toString() {
        return this.a.toString();
    }

    public r(java.lang.String str, java.lang.String str2) {
        if (str != null) {
            this.a = new R30.j(str);
            this.b = str2;
            return;
        }
        throw new java.lang.IllegalArgumentException("Username may not be null");
    }
}
