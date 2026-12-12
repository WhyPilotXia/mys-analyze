package i40;

@Q30.c
/* renamed from: i40.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1015c extends i40.j {
    public final byte[] b;

    public C1015c(P30.InterfaceC0313m interfaceC0313m) throws java.io.IOException {
        super(interfaceC0313m);
        if (!interfaceC0313m.l() || interfaceC0313m.b() < 0) {
            this.b = z40.d.e(interfaceC0313m);
        } else {
            this.b = null;
        }
    }

    @Override // i40.j, P30.InterfaceC0313m
    public long b() {
        return this.b != null ? r0.length : this.a.b();
    }

    @Override // i40.j, P30.InterfaceC0313m
    public boolean e() {
        return this.b == null && this.a.e();
    }

    @Override // i40.j, P30.InterfaceC0313m
    public java.io.InputStream getContent() throws java.io.IOException {
        return this.b != null ? new java.io.ByteArrayInputStream(this.b) : this.a.getContent();
    }

    @Override // i40.j, P30.InterfaceC0313m
    public boolean k() {
        return this.b == null && this.a.k();
    }

    @Override // i40.j, P30.InterfaceC0313m
    public boolean l() {
        return true;
    }

    @Override // i40.j, P30.InterfaceC0313m
    public void writeTo(java.io.OutputStream outputStream) throws java.io.IOException {
        if (outputStream == null) {
            throw new java.lang.IllegalArgumentException("Output stream may not be null");
        }
        byte[] bArr = this.b;
        if (bArr != null) {
            outputStream.write(bArr);
        } else {
            this.a.writeTo(outputStream);
        }
    }
}
