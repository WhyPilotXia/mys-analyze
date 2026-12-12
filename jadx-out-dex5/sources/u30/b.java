package U30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b extends U30.a {

    public static class a extends java.util.zip.InflaterInputStream {
        public boolean a;

        public a(java.io.InputStream inputStream, java.util.zip.Inflater inflater) {
            super(inputStream, inflater);
            this.a = false;
        }

        @Override // java.util.zip.InflaterInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws java.io.IOException {
            if (this.a) {
                return;
            }
            this.a = true;
            ((java.util.zip.InflaterInputStream) this).inf.end();
            super.close();
        }
    }

    public b(P30.InterfaceC0313m interfaceC0313m) {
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
        int iInflate;
        byte[] bArr = new byte[6];
        java.io.PushbackInputStream pushbackInputStream = new java.io.PushbackInputStream(inputStream, 6);
        int i = pushbackInputStream.read(bArr);
        if (i == -1) {
            throw new java.io.IOException("Unable to read the response");
        }
        byte[] bArr2 = new byte[1];
        java.util.zip.Inflater inflater = new java.util.zip.Inflater();
        while (true) {
            try {
                try {
                    iInflate = inflater.inflate(bArr2);
                    if (iInflate != 0) {
                        break;
                    }
                    if (inflater.finished()) {
                        throw new java.io.IOException("Unable to read the response");
                    }
                    if (inflater.needsDictionary()) {
                        break;
                    }
                    if (inflater.needsInput()) {
                        inflater.setInput(bArr);
                    }
                } catch (java.util.zip.DataFormatException unused) {
                    pushbackInputStream.unread(bArr, 0, i);
                    U30.b.a aVar = new U30.b.a(pushbackInputStream, new java.util.zip.Inflater(true));
                    inflater.end();
                    return aVar;
                }
            } catch (java.lang.Throwable th) {
                inflater.end();
                throw th;
            }
        }
        if (iInflate == -1) {
            throw new java.io.IOException("Unable to read the response");
        }
        pushbackInputStream.unread(bArr, 0, i);
        U30.b.a aVar2 = new U30.b.a(pushbackInputStream, new java.util.zip.Inflater());
        inflater.end();
        return aVar2;
    }

    @Override // U30.a, i40.j, P30.InterfaceC0313m
    public /* bridge */ /* synthetic */ void writeTo(java.io.OutputStream outputStream) throws java.io.IOException {
        super.writeTo(outputStream);
    }
}
