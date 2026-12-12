package i40;

@Q30.c
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class m extends i40.AbstractC1013a implements java.lang.Cloneable {
    public final byte[] d;

    public m(java.lang.String str, i40.C1019g c1019g) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Source string may not be null");
        }
        java.nio.charset.Charset charsetF = c1019g != null ? c1019g.f() : null;
        charsetF = charsetF == null ? y40.C1889e.t : charsetF;
        try {
            this.d = str.getBytes(charsetF.name());
            if (c1019g != null) {
                j(c1019g.toString());
            }
        } catch (java.io.UnsupportedEncodingException unused) {
            throw new java.nio.charset.UnsupportedCharsetException(charsetF.name());
        }
    }

    @Override // P30.InterfaceC0313m
    public long b() {
        return this.d.length;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        return super.clone();
    }

    @Override // P30.InterfaceC0313m
    public boolean e() {
        return false;
    }

    @Override // P30.InterfaceC0313m
    public java.io.InputStream getContent() throws java.io.IOException {
        return new java.io.ByteArrayInputStream(this.d);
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
        outputStream.write(this.d);
        outputStream.flush();
    }

    @java.lang.Deprecated
    public m(java.lang.String str, java.lang.String str2, java.lang.String str3) throws java.io.UnsupportedEncodingException {
        if (str != null) {
            str2 = str2 == null ? "text/plain" : str2;
            str3 = str3 == null ? "ISO-8859-1" : str3;
            this.d = str.getBytes(str3);
            j(str2 + y40.C1889e.E + str3);
            return;
        }
        throw new java.lang.IllegalArgumentException("Source string may not be null");
    }

    public m(java.lang.String str, java.lang.String str2) throws java.io.UnsupportedEncodingException {
        this(str, i40.C1019g.c(i40.C1019g.m.g(), str2));
    }

    public m(java.lang.String str, java.nio.charset.Charset charset) {
        this(str, i40.C1019g.d(i40.C1019g.m.g(), charset));
    }

    public m(java.lang.String str) throws java.io.UnsupportedEncodingException {
        this(str, i40.C1019g.p);
    }
}
