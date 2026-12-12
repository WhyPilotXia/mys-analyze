package M20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a extends M20.f {
    public a() {
        super(new java.io.ByteArrayOutputStream());
    }

    @Override // M20.f
    public java.io.InputStream b() throws java.io.IOException {
        return new java.io.ByteArrayInputStream(((java.io.ByteArrayOutputStream) ((java.io.FilterOutputStream) this).out).toByteArray());
    }
}
