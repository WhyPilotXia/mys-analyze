package i40;

/* renamed from: i40.h, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1020h extends i40.AbstractC1013a {
    public final i40.InterfaceC1018f d;

    public C1020h(i40.InterfaceC1018f interfaceC1018f) {
        if (interfaceC1018f == null) {
            throw new java.lang.IllegalArgumentException("Content producer may not be null");
        }
        this.d = interfaceC1018f;
    }

    @Override // P30.InterfaceC0313m
    public long b() {
        return -1L;
    }

    @Override // P30.InterfaceC0313m
    public boolean e() {
        return false;
    }

    @Override // P30.InterfaceC0313m
    public java.io.InputStream getContent() throws java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        writeTo(byteArrayOutputStream);
        return new java.io.ByteArrayInputStream(byteArrayOutputStream.toByteArray());
    }

    @Override // P30.InterfaceC0313m
    public boolean l() {
        return true;
    }

    @Override // P30.InterfaceC0313m
    public void writeTo(java.io.OutputStream outputStream) throws java.io.IOException {
        if (outputStream == null) {
            throw new java.lang.IllegalArgumentException("Output stream may not be null");
        }
        this.d.writeTo(outputStream);
    }
}
