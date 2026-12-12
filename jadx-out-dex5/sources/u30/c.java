package U30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c extends U30.a {
    public c(P30.InterfaceC0313m interfaceC0313m) {
        super(interfaceC0313m);
    }

    @Override // i40.j, P30.InterfaceC0313m
    public long b() {
        return -1L;
    }

    @Override // U30.a, i40.j, P30.InterfaceC0313m
    public /* bridge */ /* synthetic */ java.io.InputStream getContent() throws java.io.IOException {
        return super.getContent();
    }

    @Override // i40.j, P30.InterfaceC0313m
    public P30.InterfaceC0306f i() {
        return null;
    }

    @Override // U30.a
    public java.io.InputStream m(java.io.InputStream inputStream) throws java.io.IOException {
        return new java.util.zip.GZIPInputStream(inputStream);
    }

    @Override // U30.a, i40.j, P30.InterfaceC0313m
    public /* bridge */ /* synthetic */ void writeTo(java.io.OutputStream outputStream) throws java.io.IOException {
        super.writeTo(outputStream);
    }
}
