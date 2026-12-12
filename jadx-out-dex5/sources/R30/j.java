package R30;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class j implements java.security.Principal, java.io.Serializable {
    public static final long b = -2266305184969850467L;
    public final java.lang.String a;

    public j(java.lang.String str) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("User name may not be null");
        }
        this.a = str;
    }

    @Override // java.security.Principal
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof R30.j) && z40.f.a(this.a, ((R30.j) obj).a);
    }

    @Override // java.security.Principal
    public java.lang.String getName() {
        return this.a;
    }

    @Override // java.security.Principal
    public int hashCode() {
        return z40.f.d(17, this.a);
    }

    @Override // java.security.Principal
    public java.lang.String toString() {
        return "[principal: " + this.a + "]";
    }
}
