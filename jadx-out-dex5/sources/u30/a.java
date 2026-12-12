package U30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class a extends i40.j {
    public static final int c = 2048;
    public java.io.InputStream b;

    public a(P30.InterfaceC0313m interfaceC0313m) {
        super(interfaceC0313m);
    }

    @Override // i40.j, P30.InterfaceC0313m
    public java.io.InputStream getContent() throws java.io.IOException {
        if (!this.a.e()) {
            return p();
        }
        if (this.b == null) {
            this.b = p();
        }
        return this.b;
    }

    public abstract java.io.InputStream m(java.io.InputStream inputStream) throws java.io.IOException;

    public final java.io.InputStream p() throws java.lang.IllegalStateException, java.io.IOException {
        java.io.InputStream content = this.a.getContent();
        try {
            return m(content);
        } catch (java.io.IOException e) {
            content.close();
            throw e;
        }
    }

    @Override // i40.j, P30.InterfaceC0313m
    public void writeTo(java.io.OutputStream outputStream) throws java.io.IOException {
        if (outputStream == null) {
            throw new java.lang.IllegalArgumentException("Output stream may not be null");
        }
        java.io.InputStream content = getContent();
        try {
            byte[] bArr = new byte[2048];
            while (true) {
                int i = content.read(bArr);
                if (i == -1) {
                    return;
                } else {
                    outputStream.write(bArr, 0, i);
                }
            }
        } finally {
            content.close();
        }
    }
}
