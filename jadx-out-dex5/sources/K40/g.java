package k40;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g extends k40.AbstractC1079a {
    public final byte[] d;
    public final java.nio.charset.Charset e;

    public g(java.lang.String str, java.lang.String str2, java.nio.charset.Charset charset) throws java.io.UnsupportedEncodingException {
        super(str2);
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Text may not be null");
        }
        charset = charset == null ? java.nio.charset.Charset.forName("US-ASCII") : charset;
        this.d = str.getBytes(charset.name());
        this.e = charset;
    }

    public static k40.g g(java.lang.String str) throws java.lang.IllegalArgumentException {
        return h(str, null, null);
    }

    public static k40.g h(java.lang.String str, java.lang.String str2, java.nio.charset.Charset charset) throws java.lang.IllegalArgumentException {
        try {
            return new k40.g(str, str2, charset);
        } catch (java.io.UnsupportedEncodingException e) {
            throw new java.lang.IllegalArgumentException("Charset " + charset + " is not supported", e);
        }
    }

    public static k40.g i(java.lang.String str, java.nio.charset.Charset charset) throws java.lang.IllegalArgumentException {
        return h(str, null, charset);
    }

    @Override // k40.InterfaceC1081c
    public java.lang.String a() {
        return null;
    }

    @Override // k40.InterfaceC1082d
    public long b() {
        return this.d.length;
    }

    @Override // k40.InterfaceC1082d
    public java.lang.String c() {
        return this.e.name();
    }

    @Override // k40.InterfaceC1082d
    public java.lang.String e() {
        return j40.C1046e.d;
    }

    public java.io.Reader j() {
        return new java.io.InputStreamReader(new java.io.ByteArrayInputStream(this.d), this.e);
    }

    @java.lang.Deprecated
    public void k(java.io.OutputStream outputStream, int i) throws java.io.IOException {
        writeTo(outputStream);
    }

    @Override // k40.InterfaceC1081c
    public void writeTo(java.io.OutputStream outputStream) throws java.io.IOException {
        if (outputStream == null) {
            throw new java.lang.IllegalArgumentException("Output stream may not be null");
        }
        java.io.ByteArrayInputStream byteArrayInputStream = new java.io.ByteArrayInputStream(this.d);
        byte[] bArr = new byte[4096];
        while (true) {
            int i = byteArrayInputStream.read(bArr);
            if (i == -1) {
                outputStream.flush();
                return;
            }
            outputStream.write(bArr, 0, i);
        }
    }

    public g(java.lang.String str, java.nio.charset.Charset charset) throws java.io.UnsupportedEncodingException {
        this(str, "text/plain", charset);
    }

    public g(java.lang.String str) throws java.io.UnsupportedEncodingException {
        this(str, "text/plain", null);
    }
}
