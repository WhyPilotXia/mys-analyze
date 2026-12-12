package q40;

@Q30.c
/* renamed from: q40.k, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1457k implements g40.InterfaceC0966h {
    public final java.lang.String[] a;
    public final boolean b;
    public q40.I c;
    public q40.C1445B d;
    public q40.m e;

    public C1457k(java.lang.String[] strArr, boolean z) {
        this.a = strArr == null ? null : (java.lang.String[]) strArr.clone();
        this.b = z;
    }

    @Override // g40.InterfaceC0966h
    public void a(g40.InterfaceC0960b interfaceC0960b, g40.C0963e c0963e) throws g40.k {
        if (interfaceC0960b == null) {
            throw new java.lang.IllegalArgumentException("Cookie may not be null");
        }
        if (c0963e == null) {
            throw new java.lang.IllegalArgumentException("Cookie origin may not be null");
        }
        if (interfaceC0960b.getVersion() <= 0) {
            f().a(interfaceC0960b, c0963e);
        } else if (interfaceC0960b instanceof g40.m) {
            h().a(interfaceC0960b, c0963e);
        } else {
            g().a(interfaceC0960b, c0963e);
        }
    }

    @Override // g40.InterfaceC0966h
    public boolean b(g40.InterfaceC0960b interfaceC0960b, g40.C0963e c0963e) {
        if (interfaceC0960b == null) {
            throw new java.lang.IllegalArgumentException("Cookie may not be null");
        }
        if (c0963e != null) {
            return interfaceC0960b.getVersion() > 0 ? interfaceC0960b instanceof g40.m ? h().b(interfaceC0960b, c0963e) : g().b(interfaceC0960b, c0963e) : f().b(interfaceC0960b, c0963e);
        }
        throw new java.lang.IllegalArgumentException("Cookie origin may not be null");
    }

    @Override // g40.InterfaceC0966h
    public P30.InterfaceC0306f c() {
        return h().c();
    }

    @Override // g40.InterfaceC0966h
    public java.util.List<g40.InterfaceC0960b> d(P30.InterfaceC0306f interfaceC0306f, g40.C0963e c0963e) throws g40.k, P30.G {
        z40.C1928b c1928b;
        v40.C1675x c1675x;
        if (interfaceC0306f == null) {
            throw new java.lang.IllegalArgumentException("Header may not be null");
        }
        if (c0963e == null) {
            throw new java.lang.IllegalArgumentException("Cookie origin may not be null");
        }
        P30.InterfaceC0307g[] interfaceC0307gArrA = interfaceC0306f.a();
        boolean z = false;
        boolean z2 = false;
        for (P30.InterfaceC0307g interfaceC0307g : interfaceC0307gArrA) {
            if (interfaceC0307g.b("version") != null) {
                z2 = true;
            }
            if (interfaceC0307g.b(g40.InterfaceC0959a.c4) != null) {
                z = true;
            }
        }
        if (!z && z2) {
            return "Set-Cookie2".equals(interfaceC0306f.getName()) ? h().l(interfaceC0307gArrA, c0963e) : g().l(interfaceC0307gArrA, c0963e);
        }
        q40.v vVar = q40.v.a;
        if (interfaceC0306f instanceof P30.InterfaceC0305e) {
            P30.InterfaceC0305e interfaceC0305e = (P30.InterfaceC0305e) interfaceC0306f;
            c1928b = interfaceC0305e.getBuffer();
            c1675x = new v40.C1675x(interfaceC0305e.b(), c1928b.s());
        } else {
            java.lang.String value = interfaceC0306f.getValue();
            if (value == null) {
                throw new g40.k("Header value is null");
            }
            c1928b = new z40.C1928b(value.length());
            c1928b.c(value);
            c1675x = new v40.C1675x(0, c1928b.s());
        }
        return f().l(new P30.InterfaceC0307g[]{vVar.a(c1928b, c1675x)}, c0963e);
    }

    @Override // g40.InterfaceC0966h
    public java.util.List<P30.InterfaceC0306f> e(java.util.List<g40.InterfaceC0960b> list) {
        if (list == null) {
            throw new java.lang.IllegalArgumentException("List of cookies may not be null");
        }
        int version = Integer.MAX_VALUE;
        boolean z = true;
        for (g40.InterfaceC0960b interfaceC0960b : list) {
            if (!(interfaceC0960b instanceof g40.m)) {
                z = false;
            }
            if (interfaceC0960b.getVersion() < version) {
                version = interfaceC0960b.getVersion();
            }
        }
        return version > 0 ? z ? h().e(list) : g().e(list) : f().e(list);
    }

    public final q40.m f() {
        if (this.e == null) {
            this.e = new q40.m(this.a);
        }
        return this.e;
    }

    public final q40.C1445B g() {
        if (this.d == null) {
            this.d = new q40.C1445B(this.a, this.b);
        }
        return this.d;
    }

    @Override // g40.InterfaceC0966h
    public int getVersion() {
        return h().getVersion();
    }

    public final q40.I h() {
        if (this.c == null) {
            this.c = new q40.I(this.a, this.b);
        }
        return this.c;
    }

    public java.lang.String toString() {
        return W30.e.e;
    }

    public C1457k() {
        this(null, false);
    }
}
