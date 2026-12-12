package n40;

@Q30.c
/* renamed from: n40.A, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1184A extends n40.C1191H implements P30.InterfaceC0314n {
    public P30.InterfaceC0313m h;
    public boolean i;

    /* renamed from: n40.A$a */
    public class a extends i40.j {
        public a(P30.InterfaceC0313m interfaceC0313m) {
            super(interfaceC0313m);
        }

        @Override // i40.j, P30.InterfaceC0313m
        public void g() throws java.io.IOException {
            n40.C1184A.this.i = true;
            super.g();
        }

        @Override // i40.j, P30.InterfaceC0313m
        public java.io.InputStream getContent() throws java.io.IOException {
            n40.C1184A.this.i = true;
            return super.getContent();
        }

        @Override // i40.j, P30.InterfaceC0313m
        public void writeTo(java.io.OutputStream outputStream) throws java.io.IOException {
            n40.C1184A.this.i = true;
            super.writeTo(outputStream);
        }
    }

    public C1184A(P30.InterfaceC0314n interfaceC0314n) throws P30.H {
        super(interfaceC0314n);
        b(interfaceC0314n.c());
    }

    @Override // n40.C1191H
    public boolean G() {
        P30.InterfaceC0313m interfaceC0313m = this.h;
        return interfaceC0313m == null || interfaceC0313m.l() || !this.i;
    }

    @Override // P30.InterfaceC0314n
    public void b(P30.InterfaceC0313m interfaceC0313m) {
        this.h = interfaceC0313m != null ? new n40.C1184A.a(interfaceC0313m) : null;
        this.i = false;
    }

    @Override // P30.InterfaceC0314n
    public P30.InterfaceC0313m c() {
        return this.h;
    }

    @Override // P30.InterfaceC0314n
    public boolean e() {
        P30.InterfaceC0306f interfaceC0306fB = B("Expect");
        return interfaceC0306fB != null && y40.C1889e.o.equalsIgnoreCase(interfaceC0306fB.getValue());
    }
}
