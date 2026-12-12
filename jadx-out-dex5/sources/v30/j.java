package V30;

@Q30.c
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class j extends v40.AbstractC1652a implements V30.l, V30.a, java.lang.Cloneable {
    public java.util.concurrent.locks.Lock c = new java.util.concurrent.locks.ReentrantLock();
    public volatile boolean d;
    public java.net.URI e;
    public a40.InterfaceC0498f f;
    public a40.InterfaceC0502j g;

    public final void D() {
        a40.InterfaceC0498f interfaceC0498f = this.f;
        if (interfaceC0498f != null) {
            interfaceC0498f.a();
            this.f = null;
        }
        a40.InterfaceC0502j interfaceC0502j = this.g;
        if (interfaceC0502j != null) {
            try {
                interfaceC0502j.d();
            } catch (java.io.IOException unused) {
            }
            this.g = null;
        }
    }

    public void E() {
        F();
    }

    public void F() {
        this.c.lock();
        try {
            D();
            this.d = false;
        } finally {
            this.c.unlock();
        }
    }

    public void G(java.net.URI uri) {
        this.e = uri;
    }

    @Override // P30.s
    public P30.I a() {
        return w40.l.f(getParams());
    }

    @Override // V30.l, V30.a
    public void abort() {
        if (this.d) {
            return;
        }
        this.c.lock();
        try {
            this.d = true;
            D();
        } finally {
            this.c.unlock();
        }
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        V30.j jVar = (V30.j) super.clone();
        jVar.c = new java.util.concurrent.locks.ReentrantLock();
        jVar.d = false;
        jVar.g = null;
        jVar.f = null;
        jVar.a = (v40.C1670s) Y30.a.a(this.a);
        jVar.b = (w40.i) Y30.a.a(this.b);
        return jVar;
    }

    @Override // V30.l
    public boolean g() {
        return this.d;
    }

    public abstract java.lang.String getMethod();

    @Override // V30.a
    public void h(a40.InterfaceC0502j interfaceC0502j) throws java.io.IOException {
        if (this.d) {
            throw new java.io.IOException("Request already aborted");
        }
        this.c.lock();
        try {
            this.g = interfaceC0502j;
        } finally {
            this.c.unlock();
        }
    }

    @Override // V30.l
    public java.net.URI k() {
        return this.e;
    }

    public java.lang.String toString() {
        return getMethod() + org.eclipse.jgit.transport.M.c + k() + org.eclipse.jgit.transport.M.c + a();
    }

    @Override // V30.a
    public void v(a40.InterfaceC0498f interfaceC0498f) throws java.io.IOException {
        if (this.d) {
            throw new java.io.IOException("Request already aborted");
        }
        this.c.lock();
        try {
            this.f = interfaceC0498f;
        } finally {
            this.c.unlock();
        }
    }

    @Override // P30.t
    public P30.K z() {
        java.lang.String method = getMethod();
        P30.I iA = a();
        java.net.URI uriK = k();
        java.lang.String aSCIIString = uriK != null ? uriK.toASCIIString() : null;
        if (aSCIIString == null || aSCIIString.length() == 0) {
            aSCIIString = K50.c.r;
        }
        return new v40.C1666o(method, aSCIIString, iA);
    }
}
