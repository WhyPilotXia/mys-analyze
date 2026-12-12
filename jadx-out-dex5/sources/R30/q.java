package R30;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class q implements java.security.Principal, java.io.Serializable {
    public static final long d = -6870169797924406894L;
    public final java.lang.String a;
    public final java.lang.String b;
    public final java.lang.String c;

    public q(java.lang.String str, java.lang.String str2) {
        if (str2 == null) {
            throw new java.lang.IllegalArgumentException("User name may not be null");
        }
        this.a = str2;
        if (str != null) {
            this.b = str.toUpperCase(java.util.Locale.ENGLISH);
        } else {
            this.b = null;
        }
        java.lang.String str3 = this.b;
        if (str3 == null || str3.length() <= 0) {
            this.c = str2;
            return;
        }
        this.c = this.b + '\\' + str2;
    }

    public java.lang.String a() {
        return this.b;
    }

    public java.lang.String b() {
        return this.a;
    }

    @Override // java.security.Principal
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof R30.q)) {
            return false;
        }
        R30.q qVar = (R30.q) obj;
        return z40.f.a(this.a, qVar.a) && z40.f.a(this.b, qVar.b);
    }

    @Override // java.security.Principal
    public java.lang.String getName() {
        return this.c;
    }

    @Override // java.security.Principal
    public int hashCode() {
        return z40.f.d(z40.f.d(17, this.a), this.b);
    }

    @Override // java.security.Principal
    public java.lang.String toString() {
        return this.c;
    }
}
