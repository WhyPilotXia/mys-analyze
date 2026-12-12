package i40;

@Q30.c
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class k extends i40.AbstractC1013a {
    public static final int f = 2048;
    public final java.io.InputStream d;
    public final long e;

    public k(java.io.InputStream inputStream, long j) {
        this(inputStream, j, null);
    }

    @Override // P30.InterfaceC0313m
    public long b() {
        return this.e;
    }

    @Override // P30.InterfaceC0313m
    public boolean e() {
        return true;
    }

    @Override // i40.AbstractC1013a, P30.InterfaceC0313m
    @java.lang.Deprecated
    public void g() throws java.io.IOException {
        this.d.close();
    }

    @Override // P30.InterfaceC0313m
    public java.io.InputStream getContent() throws java.io.IOException {
        return this.d;
    }

    @Override // P30.InterfaceC0313m
    public boolean l() {
        return false;
    }

    @Override // P30.InterfaceC0313m
    public void writeTo(java.io.OutputStream outputStream) throws java.io.IOException {
        int i;
        if (outputStream == null) {
            throw new java.lang.IllegalArgumentException("Output stream may not be null");
        }
        java.io.InputStream inputStream = this.d;
        try {
            byte[] bArr = new byte[2048];
            long j = this.e;
            if (j < 0) {
                while (true) {
                    int i2 = inputStream.read(bArr);
                    if (i2 == -1) {
                        break;
                    } else {
                        outputStream.write(bArr, 0, i2);
                    }
                }
            } else {
                while (j > 0 && (i = inputStream.read(bArr, 0, (int) java.lang.Math.min(2048L, j))) != -1) {
                    outputStream.write(bArr, 0, i);
                    j -= i;
                }
            }
        } finally {
            inputStream.close();
        }
    }

    public k(java.io.InputStream inputStream, long j, i40.C1019g c1019g) {
        if (inputStream == null) {
            throw new java.lang.IllegalArgumentException("Source input stream may not be null");
        }
        this.d = inputStream;
        this.e = j;
        if (c1019g != null) {
            j(c1019g.toString());
        }
    }
}
