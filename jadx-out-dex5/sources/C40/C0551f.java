package c40;

@Q30.c
/* renamed from: c40.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0551f implements c40.InterfaceC0550e, java.lang.Cloneable {
    public final P30.q a;
    public final java.net.InetAddress b;
    public boolean c;
    public P30.q[] d;
    public c40.InterfaceC0550e.b e;
    public c40.InterfaceC0550e.a f;
    public boolean g;

    public C0551f(P30.q qVar, java.net.InetAddress inetAddress) {
        if (qVar == null) {
            throw new java.lang.IllegalArgumentException("Target host may not be null.");
        }
        this.a = qVar;
        this.b = inetAddress;
        this.e = c40.InterfaceC0550e.b.PLAIN;
        this.f = c40.InterfaceC0550e.a.PLAIN;
    }

    @Override // c40.InterfaceC0550e
    public final boolean a() {
        return this.e == c40.InterfaceC0550e.b.TUNNELLED;
    }

    @Override // c40.InterfaceC0550e
    public final P30.q b() {
        P30.q[] qVarArr = this.d;
        if (qVarArr == null) {
            return null;
        }
        return qVarArr[0];
    }

    @Override // c40.InterfaceC0550e
    public final int c() {
        if (!this.c) {
            return 0;
        }
        P30.q[] qVarArr = this.d;
        if (qVarArr == null) {
            return 1;
        }
        return 1 + qVarArr.length;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        return super.clone();
    }

    @Override // c40.InterfaceC0550e
    public final P30.q d(int i) {
        if (i < 0) {
            throw new java.lang.IllegalArgumentException("Hop index must not be negative: " + i);
        }
        int iC = c();
        if (i < iC) {
            return i < iC + (-1) ? this.d[i] : this.a;
        }
        throw new java.lang.IllegalArgumentException("Hop index " + i + " exceeds tracked route length " + iC + ".");
    }

    @Override // c40.InterfaceC0550e
    public final c40.InterfaceC0550e.b e() {
        return this.e;
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c40.C0551f)) {
            return false;
        }
        c40.C0551f c0551f = (c40.C0551f) obj;
        return this.c == c0551f.c && this.g == c0551f.g && this.e == c0551f.e && this.f == c0551f.f && z40.f.a(this.a, c0551f.a) && z40.f.a(this.b, c0551f.b) && z40.f.b(this.d, c0551f.d);
    }

    @Override // c40.InterfaceC0550e
    public final c40.InterfaceC0550e.a f() {
        return this.f;
    }

    @Override // c40.InterfaceC0550e
    public final boolean g() {
        return this.f == c40.InterfaceC0550e.a.LAYERED;
    }

    @Override // c40.InterfaceC0550e
    public final java.net.InetAddress getLocalAddress() {
        return this.b;
    }

    @Override // c40.InterfaceC0550e
    public final boolean h() {
        return this.g;
    }

    public final int hashCode() {
        int iD = z40.f.d(z40.f.d(17, this.a), this.b);
        if (this.d != null) {
            int i = 0;
            while (true) {
                P30.q[] qVarArr = this.d;
                if (i >= qVarArr.length) {
                    break;
                }
                iD = z40.f.d(iD, qVarArr[i]);
                i++;
            }
        }
        return z40.f.d(z40.f.d(z40.f.e(z40.f.e(iD, this.c), this.g), this.e), this.f);
    }

    public final void i(P30.q qVar, boolean z) {
        if (qVar == null) {
            throw new java.lang.IllegalArgumentException("Proxy host may not be null.");
        }
        if (this.c) {
            throw new java.lang.IllegalStateException("Already connected.");
        }
        this.c = true;
        this.d = new P30.q[]{qVar};
        this.g = z;
    }

    public final void j(boolean z) {
        if (this.c) {
            throw new java.lang.IllegalStateException("Already connected.");
        }
        this.c = true;
        this.g = z;
    }

    public final boolean k() {
        return this.c;
    }

    public final void l(boolean z) {
        if (!this.c) {
            throw new java.lang.IllegalStateException("No layered protocol unless connected.");
        }
        this.f = c40.InterfaceC0550e.a.LAYERED;
        this.g = z;
    }

    public void m() {
        this.c = false;
        this.d = null;
        this.e = c40.InterfaceC0550e.b.PLAIN;
        this.f = c40.InterfaceC0550e.a.PLAIN;
        this.g = false;
    }

    public final c40.C0547b n() {
        if (this.c) {
            return new c40.C0547b(this.a, this.b, this.d, this.g, this.e, this.f);
        }
        return null;
    }

    public final void o(P30.q qVar, boolean z) {
        if (qVar == null) {
            throw new java.lang.IllegalArgumentException("Proxy host may not be null.");
        }
        if (!this.c) {
            throw new java.lang.IllegalStateException("No tunnel unless connected.");
        }
        P30.q[] qVarArr = this.d;
        if (qVarArr == null) {
            throw new java.lang.IllegalStateException("No proxy tunnel without proxy.");
        }
        int length = qVarArr.length;
        P30.q[] qVarArr2 = new P30.q[length + 1];
        java.lang.System.arraycopy(qVarArr, 0, qVarArr2, 0, qVarArr.length);
        qVarArr2[length] = qVar;
        this.d = qVarArr2;
        this.g = z;
    }

    public final void p(boolean z) {
        if (!this.c) {
            throw new java.lang.IllegalStateException("No tunnel unless connected.");
        }
        if (this.d == null) {
            throw new java.lang.IllegalStateException("No tunnel without proxy.");
        }
        this.e = c40.InterfaceC0550e.b.TUNNELLED;
        this.g = z;
    }

    @Override // c40.InterfaceC0550e
    public final P30.q t() {
        return this.a;
    }

    public final java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder((c() * 30) + 50);
        sb.append("RouteTracker[");
        java.net.InetAddress inetAddress = this.b;
        if (inetAddress != null) {
            sb.append(inetAddress);
            sb.append("->");
        }
        sb.append(org.slf4j.helpers.i.a);
        if (this.c) {
            sb.append('c');
        }
        if (this.e == c40.InterfaceC0550e.b.TUNNELLED) {
            sb.append('t');
        }
        if (this.f == c40.InterfaceC0550e.a.LAYERED) {
            sb.append('l');
        }
        if (this.g) {
            sb.append('s');
        }
        sb.append("}->");
        if (this.d != null) {
            int i = 0;
            while (true) {
                P30.q[] qVarArr = this.d;
                if (i >= qVarArr.length) {
                    break;
                }
                sb.append(qVarArr[i]);
                sb.append("->");
                i++;
            }
        }
        sb.append(this.a);
        sb.append(']');
        return sb.toString();
    }

    public C0551f(c40.C0547b c0547b) {
        this(c0547b.t(), c0547b.getLocalAddress());
    }
}
