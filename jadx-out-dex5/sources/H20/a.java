package H20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a extends C20.b implements Y20.s {
    public static final int l = 2;
    public static final int m = 4;
    public static final int n = 8;
    public static final int o = 16;
    public static final int p = 224;
    public static final /* synthetic */ boolean q = false;
    public final Y20.m b;
    public final java.io.InputStream c;
    public final boolean d;
    public final byte[] e;
    public int f;
    public java.util.zip.Inflater g;
    public final java.util.zip.CRC32 h;
    public boolean i;
    public final byte[] j;
    public final H20.c k;

    public a(java.io.InputStream inputStream) throws java.io.IOException {
        this(inputStream, false);
    }

    private boolean j(boolean z) throws java.io.IOException {
        int i = this.c.read();
        if (i == -1 && !z) {
            return false;
        }
        if (i != 31 || this.c.read() != 139) {
            throw new java.io.IOException(z ? "Input is not in the .gz format" : "Garbage after a valid .gz stream");
        }
        java.io.DataInputStream dataInputStream = new java.io.DataInputStream(this.c);
        int unsignedByte = dataInputStream.readUnsignedByte();
        if (unsignedByte != 8) {
            throw new java.io.IOException("Unsupported compression method " + unsignedByte + " in the .gz header");
        }
        int unsignedByte2 = dataInputStream.readUnsignedByte();
        if ((unsignedByte2 & 224) != 0) {
            throw new java.io.IOException("Reserved flags are set in the .gz header");
        }
        this.k.k(Y20.f.c(dataInputStream, 4) * 1000);
        int unsignedByte3 = dataInputStream.readUnsignedByte();
        if (unsignedByte3 == 2) {
            this.k.i(9);
        } else if (unsignedByte3 == 4) {
            this.k.i(1);
        }
        this.k.l(dataInputStream.readUnsignedByte());
        if ((unsignedByte2 & 4) != 0) {
            int unsignedByte4 = (dataInputStream.readUnsignedByte() << 8) | dataInputStream.readUnsignedByte();
            while (true) {
                int i2 = unsignedByte4 - 1;
                if (unsignedByte4 <= 0) {
                    break;
                }
                dataInputStream.readUnsignedByte();
                unsignedByte4 = i2;
            }
        }
        if ((unsignedByte2 & 8) != 0) {
            this.k.j(new java.lang.String(r(dataInputStream), java.nio.charset.StandardCharsets.ISO_8859_1));
        }
        if ((unsignedByte2 & 16) != 0) {
            this.k.h(new java.lang.String(r(dataInputStream), java.nio.charset.StandardCharsets.ISO_8859_1));
        }
        if ((unsignedByte2 & 2) != 0) {
            dataInputStream.readShort();
        }
        this.g.reset();
        this.h.reset();
        return true;
    }

    public static boolean o(byte[] bArr, int i) {
        return i >= 2 && bArr[0] == 31 && bArr[1] == -117;
    }

    public static byte[] r(java.io.DataInput dataInput) throws java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        while (true) {
            try {
                int unsignedByte = dataInput.readUnsignedByte();
                if (unsignedByte == 0) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    return byteArray;
                }
                byteArrayOutputStream.write(unsignedByte);
            } catch (java.lang.Throwable th) {
                try {
                    throw th;
                } catch (java.lang.Throwable th2) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (java.lang.Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        }
    }

    @Override // Y20.s
    public long a() {
        return this.b.d();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        java.util.zip.Inflater inflater = this.g;
        if (inflater != null) {
            inflater.end();
            this.g = null;
        }
        java.io.InputStream inputStream = this.c;
        if (inputStream != java.lang.System.in) {
            inputStream.close();
        }
    }

    public H20.c g() {
        return this.k;
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        if (read(this.j, 0, 1) == -1) {
            return -1;
        }
        return this.j[0] & v60.C1740a.b;
    }

    public a(java.io.InputStream inputStream, boolean z) throws java.io.IOException {
        this.e = new byte[8192];
        this.g = new java.util.zip.Inflater(true);
        this.h = new java.util.zip.CRC32();
        this.j = new byte[1];
        this.k = new H20.c();
        Y20.m mVar = new Y20.m(inputStream);
        this.b = mVar;
        if (mVar.markSupported()) {
            this.c = mVar;
        } else {
            this.c = new java.io.BufferedInputStream(mVar);
        }
        this.d = z;
        j(true);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.util.zip.DataFormatException, java.io.IOException {
        if (i2 == 0) {
            return 0;
        }
        if (this.i) {
            return -1;
        }
        int i3 = 0;
        while (i2 > 0) {
            if (this.g.needsInput()) {
                this.c.mark(this.e.length);
                int i4 = this.c.read(this.e);
                this.f = i4;
                if (i4 == -1) {
                    throw new java.io.EOFException();
                }
                this.g.setInput(this.e, 0, i4);
            }
            try {
                int iInflate = this.g.inflate(bArr, i, i2);
                this.h.update(bArr, i, iInflate);
                i += iInflate;
                i2 -= iInflate;
                i3 += iInflate;
                c(iInflate);
                if (this.g.finished()) {
                    this.c.reset();
                    long remaining = this.f - this.g.getRemaining();
                    if (Y20.r.m(this.c, remaining) != remaining) {
                        throw new java.io.IOException();
                    }
                    this.f = 0;
                    java.io.DataInputStream dataInputStream = new java.io.DataInputStream(this.c);
                    if (Y20.f.c(dataInputStream, 4) != this.h.getValue()) {
                        throw new java.io.IOException("Gzip-compressed data is corrupt (CRC32 error)");
                    }
                    if (Y20.f.c(dataInputStream, 4) != (this.g.getBytesWritten() & 4294967295L)) {
                        throw new java.io.IOException("Gzip-compressed data is corrupt(uncompressed size mismatch)");
                    }
                    if (!this.d || !j(false)) {
                        this.g.end();
                        this.g = null;
                        this.i = true;
                        if (i3 == 0) {
                            return -1;
                        }
                        return i3;
                    }
                }
            } catch (java.util.zip.DataFormatException unused) {
                throw new java.io.IOException("Gzip-compressed data is corrupt");
            }
        }
        return i3;
    }
}
