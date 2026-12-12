package a40;

@Q30.c
/* renamed from: a40.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0494b extends i40.j implements a40.InterfaceC0502j, a40.InterfaceC0505m {
    public a40.q b;
    public final boolean c;

    public C0494b(P30.InterfaceC0313m interfaceC0313m, a40.q qVar, boolean z) {
        super(interfaceC0313m);
        if (qVar == null) {
            throw new java.lang.IllegalArgumentException("Connection may not be null.");
        }
        this.b = qVar;
        this.c = z;
    }

    @Override // a40.InterfaceC0505m
    public boolean c(java.io.InputStream inputStream) throws java.io.IOException {
        try {
            a40.q qVar = this.b;
            if (qVar != null) {
                if (this.c) {
                    inputStream.close();
                    this.b.x1();
                } else {
                    qVar.z0();
                }
            }
            p();
            return false;
        } catch (java.lang.Throwable th) {
            p();
            throw th;
        }
    }

    @Override // a40.InterfaceC0502j
    public void d() throws java.io.IOException {
        a40.q qVar = this.b;
        if (qVar != null) {
            try {
                qVar.d();
            } finally {
                this.b = null;
            }
        }
    }

    @Override // a40.InterfaceC0505m
    public boolean f(java.io.InputStream inputStream) throws java.io.IOException {
        a40.q qVar = this.b;
        if (qVar == null) {
            return false;
        }
        qVar.d();
        return false;
    }

    @Override // i40.j, P30.InterfaceC0313m
    public void g() throws java.io.IOException {
        m();
    }

    @Override // i40.j, P30.InterfaceC0313m
    public java.io.InputStream getContent() throws java.io.IOException {
        return new a40.C0504l(this.a.getContent(), this);
    }

    @Override // a40.InterfaceC0505m
    public boolean j(java.io.InputStream inputStream) throws java.io.IOException {
        try {
            a40.q qVar = this.b;
            if (qVar != null) {
                if (this.c) {
                    boolean zIsOpen = qVar.isOpen();
                    try {
                        inputStream.close();
                        this.b.x1();
                    } catch (java.net.SocketException e) {
                        if (zIsOpen) {
                            throw e;
                        }
                    }
                } else {
                    qVar.z0();
                }
            }
            p();
            return false;
        } catch (java.lang.Throwable th) {
            p();
            throw th;
        }
    }

    @Override // i40.j, P30.InterfaceC0313m
    public boolean l() {
        return false;
    }

    public final void m() throws java.io.IOException {
        a40.q qVar = this.b;
        if (qVar == null) {
            return;
        }
        try {
            if (this.c) {
                z40.d.a(this.a);
                this.b.x1();
            } else {
                qVar.z0();
            }
            p();
        } catch (java.lang.Throwable th) {
            p();
            throw th;
        }
    }

    @Override // a40.InterfaceC0502j
    public void o() throws java.io.IOException {
        m();
    }

    public void p() throws java.io.IOException {
        a40.q qVar = this.b;
        if (qVar != null) {
            try {
                qVar.o();
            } finally {
                this.b = null;
            }
        }
    }

    @Override // i40.j, P30.InterfaceC0313m
    public void writeTo(java.io.OutputStream outputStream) throws java.io.IOException {
        super.writeTo(outputStream);
        m();
    }
}
