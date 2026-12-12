package c40;

@Q30.b
/* renamed from: c40.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0547b implements c40.InterfaceC0550e, java.lang.Cloneable {
    public static final P30.q[] g = new P30.q[0];
    public final P30.q a;
    public final java.net.InetAddress b;
    public final P30.q[] c;
    public final c40.InterfaceC0550e.b d;
    public final c40.InterfaceC0550e.a e;
    public final boolean f;

    public C0547b(java.net.InetAddress inetAddress, P30.q qVar, P30.q[] qVarArr, boolean z, c40.InterfaceC0550e.b bVar, c40.InterfaceC0550e.a aVar) {
        if (qVar == null) {
            throw new java.lang.IllegalArgumentException("Target host may not be null.");
        }
        if (qVarArr == null) {
            throw new java.lang.IllegalArgumentException("Proxies may not be null.");
        }
        if (bVar == c40.InterfaceC0550e.b.TUNNELLED && qVarArr.length == 0) {
            throw new java.lang.IllegalArgumentException("Proxy required if tunnelled.");
        }
        bVar = bVar == null ? c40.InterfaceC0550e.b.PLAIN : bVar;
        aVar = aVar == null ? c40.InterfaceC0550e.a.PLAIN : aVar;
        this.a = qVar;
        this.b = inetAddress;
        this.c = qVarArr;
        this.f = z;
        this.d = bVar;
        this.e = aVar;
    }

    public static P30.q[] i(P30.q qVar) {
        return qVar == null ? g : new P30.q[]{qVar};
    }

    public static P30.q[] j(P30.q[] qVarArr) {
        if (qVarArr == null || qVarArr.length < 1) {
            return g;
        }
        for (P30.q qVar : qVarArr) {
            if (qVar == null) {
                throw new java.lang.IllegalArgumentException("Proxy chain may not contain null elements.");
            }
        }
        P30.q[] qVarArr2 = new P30.q[qVarArr.length];
        java.lang.System.arraycopy(qVarArr, 0, qVarArr2, 0, qVarArr.length);
        return qVarArr2;
    }

    @Override // c40.InterfaceC0550e
    public final boolean a() {
        return this.d == c40.InterfaceC0550e.b.TUNNELLED;
    }

    @Override // c40.InterfaceC0550e
    public final P30.q b() {
        P30.q[] qVarArr = this.c;
        if (qVarArr.length == 0) {
            return null;
        }
        return qVarArr[0];
    }

    @Override // c40.InterfaceC0550e
    public final int c() {
        return this.c.length + 1;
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
            return i < iC + (-1) ? this.c[i] : this.a;
        }
        throw new java.lang.IllegalArgumentException("Hop index " + i + " exceeds route length " + iC);
    }

    @Override // c40.InterfaceC0550e
    public final c40.InterfaceC0550e.b e() {
        return this.d;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c40.C0547b)) {
            return false;
        }
        c40.C0547b c0547b = (c40.C0547b) obj;
        return this.f == c0547b.f && this.d == c0547b.d && this.e == c0547b.e && z40.f.a(this.a, c0547b.a) && z40.f.a(this.b, c0547b.b) && z40.f.b(this.c, c0547b.c);
    }

    @Override // c40.InterfaceC0550e
    public final c40.InterfaceC0550e.a f() {
        return this.e;
    }

    @Override // c40.InterfaceC0550e
    public final boolean g() {
        return this.e == c40.InterfaceC0550e.a.LAYERED;
    }

    @Override // c40.InterfaceC0550e
    public final java.net.InetAddress getLocalAddress() {
        return this.b;
    }

    @Override // c40.InterfaceC0550e
    public final boolean h() {
        return this.f;
    }

    public final int hashCode() {
        int iD = z40.f.d(z40.f.d(17, this.a), this.b);
        int i = 0;
        while (true) {
            P30.q[] qVarArr = this.c;
            if (i >= qVarArr.length) {
                return z40.f.d(z40.f.d(z40.f.e(iD, this.f), this.d), this.e);
            }
            iD = z40.f.d(iD, qVarArr[i]);
            i++;
        }
    }

    @Override // c40.InterfaceC0550e
    public final P30.q t() {
        return this.a;
    }

    public final java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder((c() * 30) + 50);
        java.net.InetAddress inetAddress = this.b;
        if (inetAddress != null) {
            sb.append(inetAddress);
            sb.append("->");
        }
        sb.append(org.slf4j.helpers.i.a);
        if (this.d == c40.InterfaceC0550e.b.TUNNELLED) {
            sb.append('t');
        }
        if (this.e == c40.InterfaceC0550e.a.LAYERED) {
            sb.append('l');
        }
        if (this.f) {
            sb.append('s');
        }
        sb.append("}->");
        for (P30.q qVar : this.c) {
            sb.append(qVar);
            sb.append("->");
        }
        sb.append(this.a);
        return sb.toString();
    }

    public C0547b(P30.q qVar, java.net.InetAddress inetAddress, P30.q[] qVarArr, boolean z, c40.InterfaceC0550e.b bVar, c40.InterfaceC0550e.a aVar) {
        this(inetAddress, qVar, j(qVarArr), z, bVar, aVar);
    }

    public C0547b(P30.q qVar, java.net.InetAddress inetAddress, P30.q qVar2, boolean z, c40.InterfaceC0550e.b bVar, c40.InterfaceC0550e.a aVar) {
        this(inetAddress, qVar, i(qVar2), z, bVar, aVar);
    }

    public C0547b(P30.q qVar, java.net.InetAddress inetAddress, boolean z) {
        this(inetAddress, qVar, g, z, c40.InterfaceC0550e.b.PLAIN, c40.InterfaceC0550e.a.PLAIN);
    }

    public C0547b(P30.q qVar) {
        this((java.net.InetAddress) null, qVar, g, false, c40.InterfaceC0550e.b.PLAIN, c40.InterfaceC0550e.a.PLAIN);
    }

    public C0547b(P30.q qVar, java.net.InetAddress inetAddress, P30.q qVar2, boolean z) {
        this(inetAddress, qVar, i(qVar2), z, z ? c40.InterfaceC0550e.b.TUNNELLED : c40.InterfaceC0550e.b.PLAIN, z ? c40.InterfaceC0550e.a.LAYERED : c40.InterfaceC0550e.a.PLAIN);
        if (qVar2 == null) {
            throw new java.lang.IllegalArgumentException("Proxy host may not be null.");
        }
    }
}
