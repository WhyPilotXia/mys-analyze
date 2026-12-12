package org.apache.commons.compress.archivers.zip;

/* renamed from: org.apache.commons.compress.archivers.zip.v, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1274v implements java.io.Closeable {
    public static final int h = 8192;
    public static final int i = 4096;
    public final java.util.zip.Deflater a;
    public long c;
    public long d;
    public long e;
    public final java.util.zip.CRC32 b = new java.util.zip.CRC32();
    public final byte[] f = new byte[4096];
    public final byte[] g = new byte[4096];

    /* renamed from: org.apache.commons.compress.archivers.zip.v$a */
    public static final class a extends org.apache.commons.compress.archivers.zip.AbstractC1274v {
        public final java.io.DataOutput j;

        public a(java.util.zip.Deflater deflater, java.io.DataOutput dataOutput) {
            super(deflater);
            this.j = dataOutput;
        }

        @Override // org.apache.commons.compress.archivers.zip.AbstractC1274v
        public void t2(byte[] bArr, int i, int i2) throws java.io.IOException {
            this.j.write(bArr, i, i2);
        }
    }

    /* renamed from: org.apache.commons.compress.archivers.zip.v$b */
    public static final class b extends org.apache.commons.compress.archivers.zip.AbstractC1274v {
        public final java.io.OutputStream j;

        public b(java.util.zip.Deflater deflater, java.io.OutputStream outputStream) {
            super(deflater);
            this.j = outputStream;
        }

        @Override // org.apache.commons.compress.archivers.zip.AbstractC1274v
        public void t2(byte[] bArr, int i, int i2) throws java.io.IOException {
            this.j.write(bArr, i, i2);
        }
    }

    /* renamed from: org.apache.commons.compress.archivers.zip.v$c */
    public static final class c extends org.apache.commons.compress.archivers.zip.AbstractC1274v {
        public final X20.c j;

        public c(java.util.zip.Deflater deflater, X20.c cVar) {
            super(deflater);
            this.j = cVar;
        }

        @Override // org.apache.commons.compress.archivers.zip.AbstractC1274v
        public void t2(byte[] bArr, int i, int i2) throws java.io.IOException {
            this.j.t2(bArr, i, i2);
        }
    }

    /* renamed from: org.apache.commons.compress.archivers.zip.v$d */
    public static final class d extends org.apache.commons.compress.archivers.zip.AbstractC1274v {
        public final java.nio.channels.SeekableByteChannel j;

        public d(java.util.zip.Deflater deflater, java.nio.channels.SeekableByteChannel seekableByteChannel) {
            super(deflater);
            this.j = seekableByteChannel;
        }

        @Override // org.apache.commons.compress.archivers.zip.AbstractC1274v
        public void t2(byte[] bArr, int i, int i2) throws java.io.IOException {
            this.j.write(java.nio.ByteBuffer.wrap(bArr, i, i2));
        }
    }

    public AbstractC1274v(java.util.zip.Deflater deflater) {
        this.a = deflater;
    }

    public static org.apache.commons.compress.archivers.zip.AbstractC1274v a(int i2, X20.c cVar) {
        return new org.apache.commons.compress.archivers.zip.AbstractC1274v.c(new java.util.zip.Deflater(i2, true), cVar);
    }

    public static org.apache.commons.compress.archivers.zip.AbstractC1274v b(X20.c cVar) {
        return a(-1, cVar);
    }

    public static org.apache.commons.compress.archivers.zip.AbstractC1274v c(java.io.DataOutput dataOutput, java.util.zip.Deflater deflater) {
        return new org.apache.commons.compress.archivers.zip.AbstractC1274v.a(deflater, dataOutput);
    }

    public static org.apache.commons.compress.archivers.zip.AbstractC1274v d(java.io.OutputStream outputStream) {
        return e(outputStream, new java.util.zip.Deflater(-1, true));
    }

    public static org.apache.commons.compress.archivers.zip.AbstractC1274v e(java.io.OutputStream outputStream, java.util.zip.Deflater deflater) {
        return new org.apache.commons.compress.archivers.zip.AbstractC1274v.b(deflater, outputStream);
    }

    public static org.apache.commons.compress.archivers.zip.AbstractC1274v f(java.nio.channels.SeekableByteChannel seekableByteChannel, java.util.zip.Deflater deflater) {
        return new org.apache.commons.compress.archivers.zip.AbstractC1274v.d(deflater, seekableByteChannel);
    }

    public void B() {
        this.b.reset();
        this.a.reset();
        this.d = 0L;
        this.c = 0L;
    }

    public long P(byte[] bArr, int i2, int i3, int i4) throws java.io.IOException {
        long j = this.c;
        this.b.update(bArr, i2, i3);
        if (i4 == 8) {
            V(bArr, i2, i3);
        } else {
            R(bArr, i2, i3);
        }
        this.d += i3;
        return this.c - j;
    }

    public void Q(byte[] bArr) throws java.io.IOException {
        R(bArr, 0, bArr.length);
    }

    public void R(byte[] bArr, int i2, int i3) throws java.io.IOException {
        t2(bArr, i2, i3);
        long j = i3;
        this.c += j;
        this.e += j;
    }

    public final void V(byte[] bArr, int i2, int i3) throws java.io.IOException {
        if (i3 <= 0 || this.a.finished()) {
            return;
        }
        if (i3 <= 8192) {
            this.a.setInput(bArr, i2, i3);
            o();
            return;
        }
        int i4 = i3 / 8192;
        for (int i5 = 0; i5 < i4; i5++) {
            this.a.setInput(bArr, (i5 * 8192) + i2, 8192);
            o();
        }
        int i6 = i4 * 8192;
        if (i6 < i3) {
            this.a.setInput(bArr, i2 + i6, i3 - i6);
            o();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        this.a.end();
    }

    public void g() throws java.io.IOException {
        java.util.zip.Deflater deflater = this.a;
        byte[] bArr = this.f;
        int iDeflate = deflater.deflate(bArr, 0, bArr.length);
        if (iDeflate > 0) {
            R(this.f, 0, iDeflate);
        }
    }

    public void j(java.io.InputStream inputStream, int i2) throws java.io.IOException {
        B();
        while (true) {
            byte[] bArr = this.g;
            int i3 = inputStream.read(bArr, 0, bArr.length);
            if (i3 < 0) {
                break;
            } else {
                P(this.g, 0, i3, i2);
            }
        }
        if (i2 == 8) {
            r();
        }
    }

    public final void o() throws java.io.IOException {
        while (!this.a.needsInput()) {
            g();
        }
    }

    public void r() throws java.io.IOException {
        this.a.finish();
        while (!this.a.finished()) {
            g();
        }
    }

    public long s() {
        return this.d;
    }

    public abstract void t2(byte[] bArr, int i2, int i3) throws java.io.IOException;

    public long w() {
        return this.c;
    }

    public long x() {
        return this.b.getValue();
    }

    public long z() {
        return this.e;
    }
}
