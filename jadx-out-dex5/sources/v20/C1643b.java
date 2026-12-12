package v20;

/* renamed from: v20.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1643b extends t20.AbstractC1578c {
    public static final int i = 96;
    public static final int j = 234;
    public final java.io.DataInputStream d;
    public final java.lang.String e;
    public final v20.C1645d f;
    public v20.C1644c g;
    public java.io.InputStream h;

    public C1643b(java.io.InputStream inputStream, java.lang.String str) throws t20.C1577b {
        this.d = new java.io.DataInputStream(inputStream);
        this.e = str;
        try {
            v20.C1645d c1645dV = V();
            this.f = c1645dV;
            int i2 = c1645dV.d;
            if ((i2 & 1) != 0) {
                throw new t20.C1577b("Encrypted ARJ files are unsupported");
            }
            if ((i2 & 4) != 0) {
                throw new t20.C1577b("Multi-volume ARJ files are unsupported");
            }
        } catch (java.io.IOException e) {
            throw new t20.C1577b(e.getMessage(), e);
        }
    }

    public static boolean w(byte[] bArr, int i2) {
        return i2 >= 2 && (bArr[0] & v60.C1740a.b) == 96 && (bArr[1] & v60.C1740a.b) == 234;
    }

    public final int B(java.io.DataInputStream dataInputStream) throws java.io.IOException {
        int unsignedByte = dataInputStream.readUnsignedByte();
        d(1);
        return unsignedByte;
    }

    public final void P(int i2, java.io.DataInputStream dataInputStream, v20.C1644c c1644c) throws java.io.IOException {
        if (i2 >= 33) {
            c1644c.p = z(dataInputStream);
            if (i2 >= 45) {
                c1644c.q = z(dataInputStream);
                c1644c.r = z(dataInputStream);
                c1644c.s = z(dataInputStream);
                j(12L);
            }
            j(4L);
        }
    }

    public final byte[] Q() throws java.io.IOException {
        boolean z = false;
        byte[] bArrX = null;
        do {
            int iB = B(this.d);
            while (true) {
                int iB2 = B(this.d);
                if (iB == 96 || iB2 == 234) {
                    break;
                }
                iB = iB2;
            }
            int iX = x(this.d);
            if (iX == 0) {
                return null;
            }
            if (iX <= 2600) {
                bArrX = X(this.d, iX);
                long jZ = z(this.d) & 4294967295L;
                java.util.zip.CRC32 crc32 = new java.util.zip.CRC32();
                crc32.update(bArrX);
                if (jZ == crc32.getValue()) {
                    z = true;
                }
            }
        } while (!z);
        return bArrX;
    }

    public final v20.C1644c R() throws java.io.IOException {
        byte[] bArrQ = Q();
        if (bArrQ == null) {
            return null;
        }
        java.io.DataInputStream dataInputStream = new java.io.DataInputStream(new java.io.ByteArrayInputStream(bArrQ));
        try {
            int unsignedByte = dataInputStream.readUnsignedByte();
            byte[] bArrX = X(dataInputStream, unsignedByte - 1);
            j(bArrX.length);
            java.io.DataInputStream dataInputStream2 = new java.io.DataInputStream(new java.io.ByteArrayInputStream(bArrX));
            try {
                v20.C1644c c1644c = new v20.C1644c();
                c1644c.a = dataInputStream2.readUnsignedByte();
                c1644c.b = dataInputStream2.readUnsignedByte();
                c1644c.c = dataInputStream2.readUnsignedByte();
                c1644c.d = dataInputStream2.readUnsignedByte();
                c1644c.e = dataInputStream2.readUnsignedByte();
                c1644c.f = dataInputStream2.readUnsignedByte();
                c1644c.g = dataInputStream2.readUnsignedByte();
                c1644c.h = z(dataInputStream2);
                c1644c.i = z(dataInputStream2) & 4294967295L;
                c1644c.j = z(dataInputStream2) & 4294967295L;
                c1644c.k = z(dataInputStream2) & 4294967295L;
                c1644c.l = x(dataInputStream2);
                c1644c.m = x(dataInputStream2);
                j(20L);
                c1644c.n = dataInputStream2.readUnsignedByte();
                c1644c.o = dataInputStream2.readUnsignedByte();
                P(unsignedByte, dataInputStream2, c1644c);
                c1644c.t = a0(dataInputStream);
                c1644c.u = a0(dataInputStream);
                java.util.ArrayList arrayList = new java.util.ArrayList();
                while (true) {
                    int iX = x(this.d);
                    if (iX <= 0) {
                        c1644c.v = (byte[][]) arrayList.toArray(new byte[0][]);
                        dataInputStream2.close();
                        dataInputStream.close();
                        return c1644c;
                    }
                    byte[] bArrX2 = X(this.d, iX);
                    long jZ = z(this.d) & 4294967295L;
                    java.util.zip.CRC32 crc32 = new java.util.zip.CRC32();
                    crc32.update(bArrX2);
                    if (jZ != crc32.getValue()) {
                        throw new java.io.IOException("Extended header CRC32 verification failure");
                    }
                    arrayList.add(bArrX2);
                }
            } finally {
            }
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                try {
                    dataInputStream.close();
                } catch (java.lang.Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    public final v20.C1645d V() throws java.io.IOException {
        byte[] bArrQ = Q();
        if (bArrQ == null) {
            throw new java.io.IOException("Archive ends without any headers");
        }
        java.io.DataInputStream dataInputStream = new java.io.DataInputStream(new java.io.ByteArrayInputStream(bArrQ));
        int unsignedByte = dataInputStream.readUnsignedByte();
        byte[] bArrX = X(dataInputStream, unsignedByte - 1);
        j(bArrX.length);
        java.io.DataInputStream dataInputStream2 = new java.io.DataInputStream(new java.io.ByteArrayInputStream(bArrX));
        v20.C1645d c1645d = new v20.C1645d();
        c1645d.a = dataInputStream2.readUnsignedByte();
        c1645d.b = dataInputStream2.readUnsignedByte();
        c1645d.c = dataInputStream2.readUnsignedByte();
        c1645d.d = dataInputStream2.readUnsignedByte();
        c1645d.e = dataInputStream2.readUnsignedByte();
        c1645d.f = dataInputStream2.readUnsignedByte();
        c1645d.g = dataInputStream2.readUnsignedByte();
        c1645d.h = z(dataInputStream2);
        c1645d.i = z(dataInputStream2);
        c1645d.j = z(dataInputStream2) & 4294967295L;
        c1645d.k = z(dataInputStream2);
        c1645d.l = x(dataInputStream2);
        c1645d.m = x(dataInputStream2);
        j(20L);
        c1645d.n = dataInputStream2.readUnsignedByte();
        c1645d.o = dataInputStream2.readUnsignedByte();
        if (unsignedByte >= 33) {
            c1645d.p = dataInputStream2.readUnsignedByte();
            c1645d.q = dataInputStream2.readUnsignedByte();
            dataInputStream2.readUnsignedByte();
            dataInputStream2.readUnsignedByte();
        }
        c1645d.r = a0(dataInputStream);
        c1645d.s = a0(dataInputStream);
        int iX = x(this.d);
        if (iX > 0) {
            c1645d.t = X(this.d, iX);
            long jZ = z(this.d) & 4294967295L;
            java.util.zip.CRC32 crc32 = new java.util.zip.CRC32();
            crc32.update(c1645d.t);
            if (jZ != crc32.getValue()) {
                throw new java.io.IOException("Extended header CRC32 verification failure");
            }
        }
        return c1645d;
    }

    public final byte[] X(java.io.InputStream inputStream, int i2) throws java.io.IOException {
        byte[] bArrK = Y20.r.k(inputStream, i2);
        d(bArrK.length);
        if (bArrK.length >= i2) {
            return bArrK;
        }
        throw new java.io.EOFException();
    }

    public final java.lang.String a0(java.io.DataInputStream dataInputStream) throws java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        while (true) {
            try {
                int unsignedByte = dataInputStream.readUnsignedByte();
                if (unsignedByte == 0) {
                    break;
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
        java.lang.String str = this.e;
        if (str != null) {
            java.lang.String string = byteArrayOutputStream.toString(str);
            byteArrayOutputStream.close();
            return string;
        }
        java.lang.String string2 = byteArrayOutputStream.toString();
        byteArrayOutputStream.close();
        return string2;
    }

    @Override // t20.AbstractC1578c
    public boolean c(t20.InterfaceC1576a interfaceC1576a) {
        return (interfaceC1576a instanceof v20.C1642a) && ((v20.C1642a) interfaceC1576a).c() == 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        this.d.close();
    }

    public java.lang.String o() {
        return this.f.s;
    }

    public java.lang.String r() {
        return this.f.r;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) throws java.io.IOException {
        if (i3 == 0) {
            return 0;
        }
        v20.C1644c c1644c = this.g;
        if (c1644c == null) {
            throw new java.lang.IllegalStateException("No current arj entry");
        }
        if (c1644c.e == 0) {
            return this.h.read(bArr, i2, i3);
        }
        throw new java.io.IOException("Unsupported compression method " + this.g.e);
    }

    @Override // t20.AbstractC1578c
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public v20.C1642a g() throws java.io.IOException {
        java.io.InputStream inputStream = this.h;
        if (inputStream != null) {
            Y20.r.m(inputStream, Long.MAX_VALUE);
            this.h.close();
            this.g = null;
            this.h = null;
        }
        v20.C1644c c1644cR = R();
        this.g = c1644cR;
        if (c1644cR == null) {
            this.h = null;
            return null;
        }
        Y20.d dVar = new Y20.d(this.d, c1644cR.i);
        this.h = dVar;
        v20.C1644c c1644c = this.g;
        if (c1644c.e == 0) {
            this.h = new Y20.g(dVar, c1644c.j, c1644c.k);
        }
        return new v20.C1642a(this.g);
    }

    public final int x(java.io.DataInputStream dataInputStream) throws java.io.IOException {
        int unsignedShort = dataInputStream.readUnsignedShort();
        d(2);
        return java.lang.Integer.reverseBytes(unsignedShort) >>> 16;
    }

    public final int z(java.io.DataInputStream dataInputStream) throws java.io.IOException {
        int i2 = dataInputStream.readInt();
        d(4);
        return java.lang.Integer.reverseBytes(i2);
    }

    public C1643b(java.io.InputStream inputStream) throws t20.C1577b {
        this(inputStream, "CP437");
    }
}
