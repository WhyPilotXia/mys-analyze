package H20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b extends C20.c {
    public static final int f = 8;
    public static final int g = 16;
    public final java.io.OutputStream a;
    public final java.util.zip.Deflater b;
    public final byte[] c;
    public boolean d;
    public final java.util.zip.CRC32 e;

    public b(java.io.OutputStream outputStream) throws java.io.IOException {
        this(outputStream, new H20.c());
    }

    private void a() throws java.io.IOException {
        java.util.zip.Deflater deflater = this.b;
        byte[] bArr = this.c;
        int iDeflate = deflater.deflate(bArr, 0, bArr.length);
        if (iDeflate > 0) {
            this.a.write(this.c, 0, iDeflate);
        }
    }

    public void b() throws java.io.IOException {
        if (this.b.finished()) {
            return;
        }
        this.b.finish();
        while (!this.b.finished()) {
            a();
        }
        d();
    }

    public final void c(H20.c cVar) throws java.io.IOException {
        java.lang.String strD = cVar.d();
        java.lang.String strB = cVar.b();
        java.nio.ByteBuffer byteBufferAllocate = java.nio.ByteBuffer.allocate(10);
        byteBufferAllocate.order(java.nio.ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putShort((short) -29921);
        byteBufferAllocate.put((byte) 8);
        byteBufferAllocate.put((byte) ((strD == null ? 0 : 8) | (strB != null ? 16 : 0)));
        byteBufferAllocate.putInt((int) (cVar.e() / 1000));
        int iC = cVar.c();
        if (iC == 9) {
            byteBufferAllocate.put((byte) 2);
        } else if (iC == 1) {
            byteBufferAllocate.put((byte) 4);
        } else {
            byteBufferAllocate.put((byte) 0);
        }
        byteBufferAllocate.put((byte) cVar.f());
        this.a.write(byteBufferAllocate.array());
        if (strD != null) {
            this.a.write(strD.getBytes(java.nio.charset.StandardCharsets.ISO_8859_1));
            this.a.write(0);
        }
        if (strB != null) {
            this.a.write(strB.getBytes(java.nio.charset.StandardCharsets.ISO_8859_1));
            this.a.write(0);
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        if (this.d) {
            return;
        }
        try {
            b();
        } finally {
            this.b.end();
            this.a.close();
            this.d = true;
        }
    }

    public final void d() throws java.io.IOException {
        java.nio.ByteBuffer byteBufferAllocate = java.nio.ByteBuffer.allocate(8);
        byteBufferAllocate.order(java.nio.ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt((int) this.e.getValue());
        byteBufferAllocate.putInt(this.b.getTotalIn());
        this.a.write(byteBufferAllocate.array());
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws java.io.IOException {
        this.a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i) throws java.io.IOException {
        write(new byte[]{(byte) (i & 255)}, 0, 1);
    }

    public b(java.io.OutputStream outputStream, H20.c cVar) throws java.io.IOException {
        this.e = new java.util.zip.CRC32();
        this.a = outputStream;
        this.b = new java.util.zip.Deflater(cVar.c(), true);
        this.c = new byte[cVar.a()];
        c(cVar);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws java.io.IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (this.b.finished()) {
            throw new java.io.IOException("Cannot write more data, the end of the compressed data stream has been reached");
        }
        if (i2 > 0) {
            this.b.setInput(bArr, i, i2);
            while (!this.b.needsInput()) {
                a();
            }
            this.e.update(bArr, i, i2);
        }
    }
}
