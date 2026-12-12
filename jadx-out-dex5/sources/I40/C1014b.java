package i40;

@Q30.c
/* renamed from: i40.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1014b extends i40.AbstractC1013a {
    public java.io.InputStream d;
    public long e = -1;

    @Override // P30.InterfaceC0313m
    public long b() {
        return this.e;
    }

    @Override // P30.InterfaceC0313m
    public boolean e() {
        return this.d != null;
    }

    @Override // i40.AbstractC1013a, P30.InterfaceC0313m
    @java.lang.Deprecated
    public void g() throws java.io.IOException {
        java.io.InputStream inputStream = this.d;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // P30.InterfaceC0313m
    public java.io.InputStream getContent() throws java.lang.IllegalStateException {
        java.io.InputStream inputStream = this.d;
        if (inputStream != null) {
            return inputStream;
        }
        throw new java.lang.IllegalStateException("Content has not been provided");
    }

    @Override // P30.InterfaceC0313m
    public boolean l() {
        return false;
    }

    public void m(java.io.InputStream inputStream) {
        this.d = inputStream;
    }

    public void n(long j) {
        this.e = j;
    }

    @Override // P30.InterfaceC0313m
    public void writeTo(java.io.OutputStream outputStream) throws java.lang.IllegalStateException, java.io.IOException {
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
