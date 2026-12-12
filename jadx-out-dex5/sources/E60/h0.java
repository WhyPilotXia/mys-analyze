package e60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class h0 {
    public final e60.i0 a;
    public final e60.i0 b;
    public e60.i0.c c = e60.i0.c.NOT_ATTEMPTED;

    public h0(e60.i0 i0Var, e60.i0 i0Var2) {
        this.a = i0Var;
        this.b = i0Var2;
        i(((i0Var.i().startsWith(e60.C0805v.B) && i0Var2.i().startsWith(e60.C0805v.B)) ? "Branch: " : "") + "renamed " + e60.n0.I2(i0Var.i()) + " to " + e60.n0.I2(i0Var2.i()));
    }

    public void a() {
        this.b.J("", false);
    }

    public abstract e60.i0.c b() throws java.io.IOException;

    public e60.X c() {
        return this.b.o();
    }

    public java.lang.String d() {
        return this.b.p();
    }

    public e60.i0.c e() {
        return this.c;
    }

    public boolean f() throws java.io.IOException {
        e60.InterfaceC0783b0 interfaceC0783b0F = this.a.n().f("HEAD");
        if (interfaceC0783b0F == null || !interfaceC0783b0F.i()) {
            return false;
        }
        return interfaceC0783b0F.getTarget().getName().equals(this.a.i());
    }

    public e60.i0.c g() throws java.io.IOException {
        try {
            e60.i0.c cVarB = b();
            this.c = cVarB;
            return cVarB;
        } catch (java.io.IOException e) {
            this.c = e60.i0.c.IO_FAILURE;
            throw e;
        }
    }

    public void h(e60.X x) {
        this.b.I(x);
    }

    public void i(java.lang.String str) {
        if (str == null) {
            a();
        } else {
            this.b.J(str, false);
        }
    }
}
