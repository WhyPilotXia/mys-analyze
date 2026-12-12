package i40;

@Q30.c
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class j implements P30.InterfaceC0313m {
    public P30.InterfaceC0313m a;

    public j(P30.InterfaceC0313m interfaceC0313m) {
        if (interfaceC0313m == null) {
            throw new java.lang.IllegalArgumentException("wrapped entity must not be null");
        }
        this.a = interfaceC0313m;
    }

    @Override // P30.InterfaceC0313m
    public P30.InterfaceC0306f a() {
        return this.a.a();
    }

    @Override // P30.InterfaceC0313m
    public long b() {
        return this.a.b();
    }

    @Override // P30.InterfaceC0313m
    public boolean e() {
        return this.a.e();
    }

    @Override // P30.InterfaceC0313m
    @java.lang.Deprecated
    public void g() throws java.io.IOException {
        this.a.g();
    }

    @Override // P30.InterfaceC0313m
    public java.io.InputStream getContent() throws java.io.IOException {
        return this.a.getContent();
    }

    @Override // P30.InterfaceC0313m
    public P30.InterfaceC0306f i() {
        return this.a.i();
    }

    @Override // P30.InterfaceC0313m
    public boolean k() {
        return this.a.k();
    }

    @Override // P30.InterfaceC0313m
    public boolean l() {
        return this.a.l();
    }

    @Override // P30.InterfaceC0313m
    public void writeTo(java.io.OutputStream outputStream) throws java.io.IOException {
        this.a.writeTo(outputStream);
    }
}
