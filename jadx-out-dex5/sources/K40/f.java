package k40;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f extends k40.AbstractC1079a {
    public final java.io.InputStream d;
    public final java.lang.String e;

    public f(java.io.InputStream inputStream, java.lang.String str, java.lang.String str2) {
        super(str);
        if (inputStream == null) {
            throw new java.lang.IllegalArgumentException("Input stream may not be null");
        }
        this.d = inputStream;
        this.e = str2;
    }

    @Override // k40.InterfaceC1081c
    public java.lang.String a() {
        return this.e;
    }

    @Override // k40.InterfaceC1082d
    public long b() {
        return -1L;
    }

    @Override // k40.InterfaceC1082d
    public java.lang.String c() {
        return null;
    }

    @Override // k40.InterfaceC1082d
    public java.lang.String e() {
        return "binary";
    }

    public java.io.InputStream g() {
        return this.d;
    }

    @java.lang.Deprecated
    public void h(java.io.OutputStream outputStream, int i) throws java.io.IOException {
        writeTo(outputStream);
    }

    @Override // k40.InterfaceC1081c
    public void writeTo(java.io.OutputStream outputStream) throws java.io.IOException {
        if (outputStream == null) {
            throw new java.lang.IllegalArgumentException("Output stream may not be null");
        }
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int i = this.d.read(bArr);
                if (i == -1) {
                    outputStream.flush();
                    this.d.close();
                    return;
                }
                outputStream.write(bArr, 0, i);
            }
        } catch (java.lang.Throwable th) {
            this.d.close();
            throw th;
        }
    }

    public f(java.io.InputStream inputStream, java.lang.String str) {
        this(inputStream, "application/octet-stream", str);
    }
}
