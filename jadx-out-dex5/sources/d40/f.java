package d40;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class f {
    public final java.lang.String a;
    public final d40.k b;
    public final int c;
    public final boolean d;
    public java.lang.String e;

    public f(java.lang.String str, int i, d40.k kVar) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Scheme name may not be null");
        }
        if (i <= 0 || i > 65535) {
            throw new java.lang.IllegalArgumentException("Port is invalid: " + i);
        }
        if (kVar == null) {
            throw new java.lang.IllegalArgumentException("Socket factory may not be null");
        }
        this.a = str.toLowerCase(java.util.Locale.ENGLISH);
        this.c = i;
        if (kVar instanceof d40.g) {
            this.d = true;
            this.b = kVar;
        } else if (kVar instanceof d40.InterfaceC0686b) {
            this.d = true;
            this.b = new d40.h((d40.InterfaceC0686b) kVar);
        } else {
            this.d = false;
            this.b = kVar;
        }
    }

    public final int a() {
        return this.c;
    }

    public final java.lang.String b() {
        return this.a;
    }

    public final d40.k c() {
        return this.b;
    }

    @java.lang.Deprecated
    public final d40.m d() {
        d40.k kVar = this.b;
        return kVar instanceof d40.l ? ((d40.l) kVar).a() : this.d ? new d40.d((d40.InterfaceC0686b) kVar) : new d40.n(kVar);
    }

    public final boolean e() {
        return this.d;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d40.f)) {
            return false;
        }
        d40.f fVar = (d40.f) obj;
        return this.a.equals(fVar.a) && this.c == fVar.c && this.d == fVar.d;
    }

    public final int f(int i) {
        return i <= 0 ? this.c : i;
    }

    public int hashCode() {
        return z40.f.e(z40.f.d(z40.f.c(17, this.c), this.a), this.d);
    }

    public final java.lang.String toString() {
        if (this.e == null) {
            this.e = this.a + f40.C0860a.d + java.lang.Integer.toString(this.c);
        }
        return this.e;
    }

    @java.lang.Deprecated
    public f(java.lang.String str, d40.m mVar, int i) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Scheme name may not be null");
        }
        if (mVar == null) {
            throw new java.lang.IllegalArgumentException("Socket factory may not be null");
        }
        if (i > 0 && i <= 65535) {
            this.a = str.toLowerCase(java.util.Locale.ENGLISH);
            if (mVar instanceof d40.InterfaceC0687c) {
                this.b = new d40.i((d40.InterfaceC0687c) mVar);
                this.d = true;
            } else {
                this.b = new d40.l(mVar);
                this.d = false;
            }
            this.c = i;
            return;
        }
        throw new java.lang.IllegalArgumentException("Port is invalid: " + i);
    }
}
