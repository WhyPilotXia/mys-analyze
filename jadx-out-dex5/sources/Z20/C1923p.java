package z20;

/* renamed from: z20.p, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1923p implements java.io.Closeable {
    public static final int l = 32;
    public static final java.lang.String m = "unknown archive";
    public static final byte[] n = {55, 122, -68, -81, 39, 28};
    public static final java.nio.charset.CharsetEncoder o = java.nio.charset.StandardCharsets.UTF_16LE.newEncoder();
    public final java.lang.String a;
    public java.nio.channels.SeekableByteChannel b;
    public final z20.C1909b c;
    public int d;
    public int e;
    public java.io.InputStream f;
    public byte[] g;
    public final z20.q h;
    public long i;
    public long j;
    public final java.util.ArrayList<java.io.InputStream> k;

    /* renamed from: z20.p$b */
    public class b implements Y20.s {
        public b() {
        }

        @Override // Y20.s
        public long a() {
            return z20.C1923p.this.i;
        }

        @Override // Y20.s
        public long b() {
            return z20.C1923p.this.j;
        }
    }

    /* renamed from: z20.p$c */
    public static class c {
        public int a;
        public long b;
        public long c;
        public long d;
        public long e;
        public int f;
        public java.util.BitSet g;
        public int h;
        public int i;

        public c() {
        }

        public void r(int i) throws java.io.IOException {
            int i2 = this.i;
            if (i2 > 0 && this.f == 0) {
                throw new java.io.IOException("archive with entries but no folders");
            }
            if (i2 > this.e) {
                throw new java.io.IOException("archive doesn't contain enough substreams for entries");
            }
            long jV = v() / e60.r.e;
            if (i < jV) {
                throw new s20.C1542a(jV, i);
            }
        }

        public final long s() {
            return 16L;
        }

        public final long t() {
            return 22L;
        }

        public java.lang.String toString() {
            return "Archive with " + this.h + " entries in " + this.f + " folders. Estimated size " + (v() / e60.r.e) + " kB.";
        }

        public final long u() {
            return 100L;
        }

        public long v() {
            long jW = (this.a * 16) + (r0 / 8) + (this.f * w()) + (this.b * t()) + ((this.c - this.f) * s());
            long j = this.d;
            long j2 = this.c;
            return (jW + (((j - j2) + this.f) * 8) + (j2 * 8) + (this.h * u()) + x()) * 2;
        }

        public final long w() {
            return 30L;
        }

        public final long x() {
            return (this.f * 8) + (this.a * 8) + (this.h * 4);
        }

        public /* synthetic */ c(z20.C1923p.a aVar) {
            this();
        }
    }

    public C1923p(java.io.File file, char[] cArr) throws java.io.IOException {
        this(file, cArr, z20.q.g);
    }

    public static int B(java.nio.ByteBuffer byteBuffer) throws java.io.IOException {
        if (byteBuffer.remaining() >= 4) {
            return byteBuffer.getInt();
        }
        throw new java.io.EOFException();
    }

    public static long O1(java.nio.ByteBuffer byteBuffer, long j) throws java.io.IOException {
        if (j < 1) {
            return 0L;
        }
        int iPosition = byteBuffer.position();
        long jRemaining = byteBuffer.remaining();
        if (jRemaining < j) {
            j = jRemaining;
        }
        byteBuffer.position(iPosition + ((int) j));
        return j;
    }

    public static long P(java.nio.ByteBuffer byteBuffer) throws java.io.IOException {
        if (byteBuffer.remaining() >= 8) {
            return byteBuffer.getLong();
        }
        throw new java.io.EOFException();
    }

    public static int V(java.nio.ByteBuffer byteBuffer) throws java.io.IOException {
        if (byteBuffer.hasRemaining()) {
            return byteBuffer.get() & v60.C1740a.b;
        }
        throw new java.io.EOFException();
    }

    public static byte[] b2(char[] cArr) throws java.io.IOException {
        if (cArr == null) {
            return null;
        }
        java.nio.ByteBuffer byteBufferEncode = o.encode(java.nio.CharBuffer.wrap(cArr));
        if (byteBufferEncode.hasArray()) {
            return byteBufferEncode.array();
        }
        byte[] bArr = new byte[byteBufferEncode.remaining()];
        byteBufferEncode.get(bArr);
        return bArr;
    }

    public static long c1(java.nio.ByteBuffer byteBuffer) throws java.io.IOException {
        long jV = V(byteBuffer);
        int i = 128;
        long jV2 = 0;
        for (int i2 = 0; i2 < 8; i2++) {
            if ((i & jV) == 0) {
                return ((jV & (i - 1)) << (i2 * 8)) | jV2;
            }
            jV2 |= V(byteBuffer) << (i2 * 8);
            i >>>= 1;
        }
        return jV2;
    }

    public static int d(java.lang.String str, long j) throws java.io.IOException {
        if (j <= 2147483647L && j >= 0) {
            return (int) j;
        }
        throw new java.io.IOException("Cannot handle " + str + org.eclipse.jgit.transport.M.c + j);
    }

    public static boolean k0(byte[] bArr, int i) {
        if (i < n.length) {
            return false;
        }
        int i2 = 0;
        while (true) {
            byte[] bArr2 = n;
            if (i2 >= bArr2.length) {
                return true;
            }
            if (bArr[i2] != bArr2[i2]) {
                return false;
            }
            i2++;
        }
    }

    public static void o(java.nio.ByteBuffer byteBuffer, byte[] bArr) throws java.io.IOException {
        if (byteBuffer.remaining() < bArr.length) {
            throw new java.io.EOFException();
        }
        byteBuffer.get(bArr);
    }

    public static char r(java.nio.ByteBuffer byteBuffer) throws java.io.IOException {
        if (byteBuffer.remaining() >= 2) {
            return byteBuffer.getChar();
        }
        throw new java.io.EOFException();
    }

    public final void B1(java.nio.ByteBuffer byteBuffer, z20.C1923p.c cVar) throws java.io.IOException {
        long jC1 = c1(byteBuffer);
        long j = 0;
        if (jC1 >= 0) {
            long j2 = 32 + jC1;
            if (j2 <= this.b.size() && j2 >= 0) {
                cVar.a = d("numPackStreams", c1(byteBuffer));
                int iV = V(byteBuffer);
                if (iV == 9) {
                    int i = 0;
                    long j3 = 0;
                    while (i < cVar.a) {
                        long jC12 = c1(byteBuffer);
                        j3 += jC12;
                        long j4 = j2 + j3;
                        if (jC12 < j || j4 > this.b.size() || j4 < jC1) {
                            throw new java.io.IOException("packSize (" + jC12 + ") is out of range");
                        }
                        i++;
                        j = 0;
                    }
                    iV = V(byteBuffer);
                }
                if (iV == 10) {
                    long jCardinality = l0(byteBuffer, cVar.a).cardinality() * 4;
                    if (O1(byteBuffer, jCardinality) < jCardinality) {
                        throw new java.io.IOException("invalid number of CRCs in PackInfo");
                    }
                    iV = V(byteBuffer);
                }
                if (iV == 0) {
                    return;
                }
                throw new java.io.IOException("Badly terminated PackInfo (" + iV + ")");
            }
        }
        throw new java.io.IOException("packPos (" + jC1 + ") is out of range");
    }

    public final void E1(java.nio.ByteBuffer byteBuffer, z20.C1923p.c cVar) throws java.io.IOException {
        int iV = V(byteBuffer);
        if (iV == 6) {
            B1(byteBuffer, cVar);
            iV = V(byteBuffer);
        }
        if (iV == 7) {
            H1(byteBuffer, cVar);
            iV = V(byteBuffer);
        }
        if (iV == 8) {
            F1(byteBuffer, cVar);
            iV = V(byteBuffer);
        }
        if (iV != 0) {
            throw new java.io.IOException("Badly terminated StreamsInfo");
        }
    }

    public final void F0(java.nio.ByteBuffer byteBuffer) throws java.io.IOException {
        byteBuffer.rewind();
        Y20.r.j(this.b, byteBuffer);
        byteBuffer.flip();
    }

    public final void F1(java.nio.ByteBuffer byteBuffer, z20.C1923p.c cVar) throws java.io.IOException {
        int iCardinality;
        int iV = V(byteBuffer);
        java.util.LinkedList linkedList = new java.util.LinkedList();
        int i = 0;
        if (iV == 13) {
            for (int i2 = 0; i2 < cVar.f; i2++) {
                linkedList.add(java.lang.Integer.valueOf(d("numStreams", c1(byteBuffer))));
            }
            cVar.e = ((java.lang.Long) linkedList.stream().collect(java.util.stream.Collectors.summingLong(new java.util.function.ToLongFunction() { // from class: z20.o
                @Override // java.util.function.ToLongFunction
                public final long applyAsLong(java.lang.Object obj) {
                    return ((java.lang.Integer) obj).longValue();
                }
            }))).longValue();
            iV = V(byteBuffer);
        } else {
            cVar.e = cVar.f;
        }
        d("totalUnpackStreams", cVar.e);
        if (iV == 9) {
            java.util.Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                int iIntValue = ((java.lang.Integer) it.next()).intValue();
                if (iIntValue != 0) {
                    for (int i3 = 0; i3 < iIntValue - 1; i3++) {
                        if (c1(byteBuffer) < 0) {
                            throw new java.io.IOException("negative unpackSize");
                        }
                    }
                }
            }
            iV = V(byteBuffer);
        }
        if (linkedList.isEmpty()) {
            iCardinality = cVar.g == null ? cVar.f : cVar.f - cVar.g.cardinality();
        } else {
            java.util.Iterator it2 = linkedList.iterator();
            int i4 = 0;
            while (it2.hasNext()) {
                int iIntValue2 = ((java.lang.Integer) it2.next()).intValue();
                if (iIntValue2 == 1 && cVar.g != null) {
                    int i5 = i4 + 1;
                    if (cVar.g.get(i4)) {
                        i4 = i5;
                    } else {
                        i4 = i5;
                    }
                }
                i += iIntValue2;
            }
            iCardinality = i;
        }
        if (iV == 10) {
            d("numDigests", iCardinality);
            long jCardinality = l0(byteBuffer, iCardinality).cardinality() * 4;
            if (O1(byteBuffer, jCardinality) < jCardinality) {
                throw new java.io.IOException("invalid number of missing CRCs in SubStreamInfo");
            }
            iV = V(byteBuffer);
        }
        if (iV != 0) {
            throw new java.io.IOException("Badly terminated SubStreamsInfo");
        }
    }

    public final void H1(java.nio.ByteBuffer byteBuffer, z20.C1923p.c cVar) throws java.io.IOException {
        int iV = V(byteBuffer);
        if (iV != 11) {
            throw new java.io.IOException("Expected kFolder, got " + iV);
        }
        cVar.f = d("numFolders", c1(byteBuffer));
        if (V(byteBuffer) != 0) {
            throw new java.io.IOException("External unsupported");
        }
        java.util.LinkedList linkedList = new java.util.LinkedList();
        for (int i = 0; i < cVar.f; i++) {
            linkedList.add(java.lang.Integer.valueOf(w1(byteBuffer, cVar)));
        }
        if (cVar.d - (cVar.c - cVar.f) < cVar.a) {
            throw new java.io.IOException("archive doesn't contain enough packed streams");
        }
        int iV2 = V(byteBuffer);
        if (iV2 != 12) {
            throw new java.io.IOException("Expected kCodersUnpackSize, got " + iV2);
        }
        java.util.Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            int iIntValue = ((java.lang.Integer) it.next()).intValue();
            for (int i2 = 0; i2 < iIntValue; i2++) {
                if (c1(byteBuffer) < 0) {
                    throw new java.lang.IllegalArgumentException("negative unpackSize");
                }
            }
        }
        int iV3 = V(byteBuffer);
        if (iV3 == 10) {
            cVar.g = l0(byteBuffer, cVar.f);
            long jCardinality = cVar.g.cardinality() * 4;
            if (O1(byteBuffer, jCardinality) < jCardinality) {
                throw new java.io.IOException("invalid number of CRCs in UnpackInfo");
            }
            iV3 = V(byteBuffer);
        }
        if (iV3 != 0) {
            throw new java.io.IOException("Badly terminated UnpackInfo");
        }
    }

    public final void I0(java.nio.ByteBuffer byteBuffer, z20.C1909b c1909b) throws java.io.IOException {
        int iPosition = byteBuffer.position();
        k1(byteBuffer).r(this.h.b());
        byteBuffer.position(iPosition);
        int iV = V(byteBuffer);
        if (iV == 2) {
            m0(byteBuffer);
            iV = V(byteBuffer);
        }
        if (iV == 3) {
            throw new java.io.IOException("Additional streams unsupported");
        }
        if (iV == 4) {
            W0(byteBuffer, c1909b);
            iV = V(byteBuffer);
        }
        if (iV == 5) {
            v0(byteBuffer, c1909b);
            V(byteBuffer);
        }
    }

    public final z20.C1909b M0(byte[] bArr) throws java.io.IOException {
        java.nio.ByteBuffer byteBufferOrder = java.nio.ByteBuffer.allocate(12).order(java.nio.ByteOrder.LITTLE_ENDIAN);
        F0(byteBufferOrder);
        byte[] bArr2 = new byte[6];
        byteBufferOrder.get(bArr2);
        if (!java.util.Arrays.equals(bArr2, n)) {
            throw new java.io.IOException("Bad 7z signature");
        }
        byte b2 = byteBufferOrder.get();
        byte b3 = byteBufferOrder.get();
        if (b2 != 0) {
            throw new java.io.IOException(java.lang.String.format("Unsupported 7z version (%d,%d)", java.lang.Byte.valueOf(b2), java.lang.Byte.valueOf(b3)));
        }
        long j = byteBufferOrder.getInt() & 4294967295L;
        if (j == 0) {
            long jPosition = this.b.position();
            java.nio.ByteBuffer byteBufferAllocate = java.nio.ByteBuffer.allocate(20);
            F0(byteBufferAllocate);
            this.b.position(jPosition);
            while (byteBufferAllocate.hasRemaining()) {
                if (byteBufferAllocate.get() != 0) {
                }
            }
            if (this.h.c()) {
                return Y1(bArr);
            }
            throw new java.io.IOException("archive seems to be invalid.\nYou may want to retry and enable the tryToRecoverBrokenArchives if the archive could be a multi volume archive that has been closed prematurely.");
        }
        return a0(U0(j), bArr, true);
    }

    public z20.C1921n Q() throws java.io.IOException {
        int i = this.d;
        z20.C1921n[] c1921nArr = this.c.g;
        if (i >= c1921nArr.length - 1) {
            return null;
        }
        int i2 = i + 1;
        this.d = i2;
        z20.C1921n c1921n = c1921nArr[i2];
        if (c1921n.getName() == null && this.h.d()) {
            c1921n.O(w());
        }
        f(this.d, false);
        this.i = 0L;
        this.j = 0L;
        return c1921n;
    }

    public final boolean Q1(int i, boolean z, int i2) throws java.io.IOException {
        z20.C1921n c1921n = this.c.g[i];
        if (this.d == i && !X()) {
            return false;
        }
        int i3 = this.c.h.c[this.e];
        if (z) {
            int i4 = this.d;
            if (i4 < i) {
                i3 = i4 + 1;
            } else {
                g1(i2, c1921n);
            }
        }
        while (i3 < i) {
            z20.C1921n c1921n2 = this.c.g[i3];
            java.io.InputStream dVar = new Y20.d(this.f, c1921n2.getSize());
            if (c1921n2.l()) {
                dVar = new Y20.g(dVar, c1921n2.getSize(), c1921n2.i());
            }
            this.k.add(dVar);
            c1921n2.A(c1921n.g());
            i3++;
        }
        return true;
    }

    public Y20.s R() {
        return new z20.C1923p.b();
    }

    public final void R0(java.nio.ByteBuffer byteBuffer, z20.C1909b c1909b) throws java.io.IOException {
        c1909b.a = c1(byteBuffer);
        int iC1 = (int) c1(byteBuffer);
        int iV = V(byteBuffer);
        if (iV == 9) {
            c1909b.b = new long[iC1];
            int i = 0;
            while (true) {
                long[] jArr = c1909b.b;
                if (i >= jArr.length) {
                    break;
                }
                jArr[i] = c1(byteBuffer);
                i++;
            }
            iV = V(byteBuffer);
        }
        if (iV == 10) {
            c1909b.c = l0(byteBuffer, iC1);
            c1909b.d = new long[iC1];
            for (int i2 = 0; i2 < iC1; i2++) {
                if (c1909b.c.get(i2)) {
                    c1909b.d[i2] = B(byteBuffer) & 4294967295L;
                }
            }
            V(byteBuffer);
        }
    }

    public final z20.u U0(long j) throws java.io.IOException {
        z20.u uVar = new z20.u();
        java.io.DataInputStream dataInputStream = new java.io.DataInputStream(new Y20.g(new z20.C1911d(this.b, 20L), 20L, j));
        try {
            long jReverseBytes = java.lang.Long.reverseBytes(dataInputStream.readLong());
            uVar.a = jReverseBytes;
            if (jReverseBytes < 0 || jReverseBytes + 32 > this.b.size()) {
                throw new java.io.IOException("nextHeaderOffset is out of bounds");
            }
            long jReverseBytes2 = java.lang.Long.reverseBytes(dataInputStream.readLong());
            uVar.b = jReverseBytes2;
            long j2 = uVar.a;
            long j3 = jReverseBytes2 + j2;
            if (j3 < j2 || j3 + 32 > this.b.size()) {
                throw new java.io.IOException("nextHeaderSize is out of bounds");
            }
            uVar.c = java.lang.Integer.reverseBytes(dataInputStream.readInt()) & 4294967295L;
            dataInputStream.close();
            return uVar;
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

    public final void W0(java.nio.ByteBuffer byteBuffer, z20.C1909b c1909b) throws java.io.IOException {
        int iV = V(byteBuffer);
        if (iV == 6) {
            R0(byteBuffer, c1909b);
            iV = V(byteBuffer);
        }
        if (iV == 7) {
            e1(byteBuffer, c1909b);
            iV = V(byteBuffer);
        } else {
            c1909b.e = z20.C1917j.j;
        }
        if (iV == 8) {
            a1(byteBuffer, c1909b);
            V(byteBuffer);
        }
    }

    public final boolean X() {
        if (this.k.isEmpty()) {
            return false;
        }
        java.util.ArrayList<java.io.InputStream> arrayList = this.k;
        java.io.InputStream inputStream = arrayList.get(arrayList.size() - 1);
        return inputStream instanceof Y20.d ? ((Y20.d) inputStream).a() != this.c.g[this.d].getSize() : (inputStream instanceof Y20.g) && ((Y20.g) inputStream).a() != this.c.g[this.d].getSize();
    }

    public final z20.C1909b Y1(byte[] bArr) throws java.io.IOException {
        java.nio.ByteBuffer byteBufferAllocate = java.nio.ByteBuffer.allocate(1);
        long jPosition = this.b.position() + 20;
        long jPosition2 = this.b.position() + e60.r.f > this.b.size() ? this.b.position() : this.b.size() - e60.r.f;
        long size = this.b.size() - 1;
        while (size > jPosition2) {
            size--;
            this.b.position(size);
            byteBufferAllocate.rewind();
            if (this.b.read(byteBufferAllocate) < 1) {
                throw new java.io.EOFException();
            }
            byte b2 = byteBufferAllocate.array()[0];
            if (b2 == 23 || b2 == 1) {
                try {
                    z20.u uVar = new z20.u();
                    uVar.a = size - jPosition;
                    uVar.b = this.b.size() - size;
                    z20.C1909b c1909bA0 = a0(uVar, bArr, false);
                    if (c1909bA0.b.length > 0 && c1909bA0.g.length > 0) {
                        return c1909bA0;
                    }
                } catch (java.lang.Exception unused) {
                    continue;
                }
            }
        }
        throw new java.io.IOException("Start header corrupt and unable to guess end header");
    }

    public final z20.C1909b a0(z20.u uVar, byte[] bArr, boolean z) throws java.io.IOException {
        d("nextHeaderSize", uVar.b);
        int i = (int) uVar.b;
        this.b.position(uVar.a + 32);
        java.nio.ByteBuffer byteBufferOrder = java.nio.ByteBuffer.allocate(i).order(java.nio.ByteOrder.LITTLE_ENDIAN);
        F0(byteBufferOrder);
        if (z) {
            java.util.zip.CRC32 crc32 = new java.util.zip.CRC32();
            crc32.update(byteBufferOrder.array());
            if (uVar.c != crc32.getValue()) {
                throw new java.io.IOException("NextHeader CRC mismatch");
            }
        }
        z20.C1909b c1909b = new z20.C1909b();
        int iV = V(byteBufferOrder);
        if (iV == 23) {
            byteBufferOrder = p0(byteBufferOrder, c1909b, bArr);
            c1909b = new z20.C1909b();
            iV = V(byteBufferOrder);
        }
        if (iV != 1) {
            throw new java.io.IOException("Broken or unsupported archive: no Header");
        }
        I0(byteBufferOrder, c1909b);
        c1909b.f = null;
        return c1909b;
    }

    public final void a1(java.nio.ByteBuffer byteBuffer, z20.C1909b c1909b) throws java.io.IOException {
        for (z20.C1917j c1917j : c1909b.e) {
            c1917j.i = 1;
        }
        long length = c1909b.e.length;
        int iV = V(byteBuffer);
        if (iV == 13) {
            long j = 0;
            for (z20.C1917j c1917j2 : c1909b.e) {
                long jC1 = c1(byteBuffer);
                c1917j2.i = (int) jC1;
                j += jC1;
            }
            iV = V(byteBuffer);
            length = j;
        }
        int i = (int) length;
        z20.w wVar = new z20.w();
        wVar.a = new long[i];
        wVar.b = new java.util.BitSet(i);
        wVar.c = new long[i];
        int i2 = 0;
        for (z20.C1917j c1917j3 : c1909b.e) {
            if (c1917j3.i != 0) {
                long j2 = 0;
                if (iV == 9) {
                    int i3 = 0;
                    while (i3 < c1917j3.i - 1) {
                        long jC12 = c1(byteBuffer);
                        wVar.a[i2] = jC12;
                        j2 += jC12;
                        i3++;
                        i2++;
                    }
                }
                if (j2 > c1917j3.d()) {
                    throw new java.io.IOException("sum of unpack sizes of folder exceeds total unpack size");
                }
                wVar.a[i2] = c1917j3.d() - j2;
                i2++;
            }
        }
        if (iV == 9) {
            iV = V(byteBuffer);
        }
        int i4 = 0;
        for (z20.C1917j c1917j4 : c1909b.e) {
            int i5 = c1917j4.i;
            if (i5 != 1 || !c1917j4.g) {
                i4 += i5;
            }
        }
        if (iV == 10) {
            java.util.BitSet bitSetL0 = l0(byteBuffer, i4);
            long[] jArr = new long[i4];
            for (int i6 = 0; i6 < i4; i6++) {
                if (bitSetL0.get(i6)) {
                    jArr[i6] = B(byteBuffer) & 4294967295L;
                }
            }
            int i7 = 0;
            int i8 = 0;
            for (z20.C1917j c1917j5 : c1909b.e) {
                if (c1917j5.i == 1 && c1917j5.g) {
                    wVar.b.set(i7, true);
                    wVar.c[i7] = c1917j5.h;
                    i7++;
                } else {
                    for (int i9 = 0; i9 < c1917j5.i; i9++) {
                        wVar.b.set(i7, bitSetL0.get(i8));
                        wVar.c[i7] = jArr[i8];
                        i7++;
                        i8++;
                    }
                }
            }
            V(byteBuffer);
        }
        c1909b.f = wVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        java.nio.channels.SeekableByteChannel seekableByteChannel = this.b;
        if (seekableByteChannel != null) {
            try {
                seekableByteChannel.close();
            } finally {
                this.b = null;
                byte[] bArr = this.g;
                if (bArr != null) {
                    java.util.Arrays.fill(bArr, (byte) 0);
                }
                this.g = null;
            }
        }
    }

    public final java.io.InputStream e(z20.C1917j c1917j, long j, int i, z20.C1921n c1921n) throws java.io.IOException {
        this.b.position(j);
        z20.C1923p.a aVar = new z20.C1923p.a(new java.io.BufferedInputStream(new z20.C1911d(this.b, this.c.b[i])));
        java.util.LinkedList linkedList = new java.util.LinkedList();
        java.io.InputStream inputStreamA = aVar;
        for (z20.C1913f c1913f : c1917j.c()) {
            if (c1913f.b != 1 || c1913f.c != 1) {
                throw new java.io.IOException("Multi input/output stream coders are not yet supported");
            }
            z20.r rVarById = z20.r.byId(c1913f.a);
            inputStreamA = z20.C1915h.a(this.a, inputStreamA, c1917j.e(c1913f), c1913f, this.g, this.h.b());
            linkedList.addFirst(new z20.s(rVarById, z20.C1915h.c(rVarById).e(c1913f, inputStreamA)));
        }
        c1921n.A(linkedList);
        return c1917j.g ? new Y20.g(inputStreamA, c1917j.d(), c1917j.h) : inputStreamA;
    }

    public final void e1(java.nio.ByteBuffer byteBuffer, z20.C1909b c1909b) throws java.io.IOException {
        V(byteBuffer);
        int iC1 = (int) c1(byteBuffer);
        z20.C1917j[] c1917jArr = new z20.C1917j[iC1];
        c1909b.e = c1917jArr;
        V(byteBuffer);
        for (int i = 0; i < iC1; i++) {
            c1917jArr[i] = w0(byteBuffer);
        }
        V(byteBuffer);
        for (int i2 = 0; i2 < iC1; i2++) {
            z20.C1917j c1917j = c1917jArr[i2];
            d("totalOutputStreams", c1917j.c);
            c1917j.f = new long[(int) c1917j.c];
            for (int i3 = 0; i3 < c1917j.c; i3++) {
                c1917j.f[i3] = c1(byteBuffer);
            }
        }
        if (V(byteBuffer) == 10) {
            java.util.BitSet bitSetL0 = l0(byteBuffer, iC1);
            for (int i4 = 0; i4 < iC1; i4++) {
                if (bitSetL0.get(i4)) {
                    z20.C1917j c1917j2 = c1917jArr[i4];
                    c1917j2.g = true;
                    c1917j2.h = B(byteBuffer) & 4294967295L;
                } else {
                    c1917jArr[i4].g = false;
                }
            }
            V(byteBuffer);
        }
    }

    public final void f(int i, boolean z) throws java.io.IOException {
        boolean z2;
        z20.C1909b c1909b = this.c;
        z20.v vVar = c1909b.h;
        if (vVar == null) {
            throw new java.io.IOException("Archive doesn't contain stream information to read entries");
        }
        int i2 = vVar.d[i];
        if (i2 < 0) {
            this.k.clear();
            return;
        }
        z20.C1921n[] c1921nArr = c1909b.g;
        z20.C1921n c1921n = c1921nArr[i];
        if (this.e == i2) {
            if (i > 0) {
                c1921n.A(c1921nArr[i - 1].g());
            }
            if (z && c1921n.g() == null) {
                z20.C1909b c1909b2 = this.c;
                c1921n.A(c1909b2.g[c1909b2.h.c[i2]].g());
            }
            z2 = true;
        } else {
            this.e = i2;
            g1(i2, c1921n);
            z2 = false;
        }
        boolean zQ1 = z ? Q1(i, z2, i2) : false;
        if (z && this.d == i && !zQ1) {
            return;
        }
        java.io.InputStream dVar = new Y20.d(this.f, c1921n.getSize());
        if (c1921n.l()) {
            dVar = new Y20.g(dVar, c1921n.getSize(), c1921n.i());
        }
        this.k.add(dVar);
    }

    public final void g(z20.C1909b c1909b) throws java.io.IOException {
        z20.C1917j[] c1917jArr;
        z20.v vVar = new z20.v();
        z20.C1917j[] c1917jArr2 = c1909b.e;
        int length = c1917jArr2 != null ? c1917jArr2.length : 0;
        vVar.a = new int[length];
        int length2 = 0;
        for (int i = 0; i < length; i++) {
            vVar.a[i] = length2;
            length2 += c1909b.e[i].e.length;
        }
        int length3 = c1909b.b.length;
        vVar.b = new long[length3];
        long j = 0;
        for (int i2 = 0; i2 < length3; i2++) {
            vVar.b[i2] = j;
            j += c1909b.b[i2];
        }
        vVar.c = new int[length];
        vVar.d = new int[c1909b.g.length];
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            z20.C1921n[] c1921nArr = c1909b.g;
            if (i3 >= c1921nArr.length) {
                c1909b.h = vVar;
                return;
            }
            if (c1921nArr[i3].q() || i4 != 0) {
                if (i4 == 0) {
                    while (true) {
                        c1917jArr = c1909b.e;
                        if (i5 >= c1917jArr.length) {
                            break;
                        }
                        vVar.c[i5] = i3;
                        if (c1917jArr[i5].i > 0) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                    if (i5 >= c1917jArr.length) {
                        throw new java.io.IOException("Too few folders in archive");
                    }
                }
                vVar.d[i3] = i5;
                if (c1909b.g[i3].q() && (i4 = i4 + 1) >= c1909b.e[i5].i) {
                    i5++;
                    i4 = 0;
                }
            } else {
                vVar.d[i3] = -1;
            }
            i3++;
        }
    }

    public final void g1(int i, z20.C1921n c1921n) throws java.io.IOException {
        this.k.clear();
        java.io.InputStream inputStream = this.f;
        if (inputStream != null) {
            inputStream.close();
            this.f = null;
        }
        z20.C1909b c1909b = this.c;
        z20.C1917j c1917j = c1909b.e[i];
        z20.v vVar = c1909b.h;
        int i2 = vVar.a[i];
        this.f = e(c1917j, c1909b.a + 32 + vVar.b[i2], i2, c1921n);
    }

    public final void j(java.util.Map<java.lang.Integer, z20.C1921n> map, int i) {
        if (map.get(java.lang.Integer.valueOf(i)) == null) {
            map.put(java.lang.Integer.valueOf(i), new z20.C1921n());
        }
    }

    public final z20.C1923p.c k1(java.nio.ByteBuffer byteBuffer) throws java.io.IOException {
        z20.C1923p.c cVar = new z20.C1923p.c(null);
        int iV = V(byteBuffer);
        if (iV == 2) {
            m1(byteBuffer);
            iV = V(byteBuffer);
        }
        if (iV == 3) {
            throw new java.io.IOException("Additional streams unsupported");
        }
        if (iV == 4) {
            E1(byteBuffer, cVar);
            iV = V(byteBuffer);
        }
        if (iV == 5) {
            u1(byteBuffer, cVar);
            iV = V(byteBuffer);
        }
        if (iV == 0) {
            return cVar;
        }
        throw new java.io.IOException("Badly terminated header, found " + iV);
    }

    public final java.util.BitSet l0(java.nio.ByteBuffer byteBuffer, int i) throws java.io.IOException {
        if (V(byteBuffer) == 0) {
            return o0(byteBuffer, i);
        }
        java.util.BitSet bitSet = new java.util.BitSet(i);
        for (int i2 = 0; i2 < i; i2++) {
            bitSet.set(i2, true);
        }
        return bitSet;
    }

    public final void m0(java.nio.ByteBuffer byteBuffer) throws java.io.IOException {
        int iV = V(byteBuffer);
        while (iV != 0) {
            o(byteBuffer, new byte[(int) c1(byteBuffer)]);
            iV = V(byteBuffer);
        }
    }

    public final void m1(java.nio.ByteBuffer byteBuffer) throws java.io.IOException {
        int iV = V(byteBuffer);
        while (iV != 0) {
            long jD = d("propertySize", c1(byteBuffer));
            if (O1(byteBuffer, jD) < jD) {
                throw new java.io.IOException("invalid property size");
            }
            iV = V(byteBuffer);
        }
    }

    public final java.util.BitSet o0(java.nio.ByteBuffer byteBuffer, int i) throws java.io.IOException {
        java.util.BitSet bitSet = new java.util.BitSet(i);
        int i2 = 0;
        int iV = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (i2 == 0) {
                iV = V(byteBuffer);
                i2 = 128;
            }
            bitSet.set(i3, (iV & i2) != 0);
            i2 >>>= 1;
        }
        return bitSet;
    }

    public final java.nio.ByteBuffer p0(java.nio.ByteBuffer byteBuffer, z20.C1909b c1909b, byte[] bArr) throws java.io.IOException {
        int iPosition = byteBuffer.position();
        z20.C1923p.c cVar = new z20.C1923p.c(null);
        E1(byteBuffer, cVar);
        cVar.r(this.h.b());
        byteBuffer.position(iPosition);
        W0(byteBuffer, c1909b);
        z20.C1917j[] c1917jArr = c1909b.e;
        if (c1917jArr == null || c1917jArr.length == 0) {
            throw new java.io.IOException("no folders, can't read encoded header");
        }
        long[] jArr = c1909b.b;
        if (jArr == null || jArr.length == 0) {
            throw new java.io.IOException("no packed streams, can't read encoded header");
        }
        z20.C1917j c1917j = c1917jArr[0];
        this.b.position(c1909b.a + 32);
        z20.C1911d c1911d = new z20.C1911d(this.b, c1909b.b[0]);
        java.io.InputStream gVar = c1911d;
        for (z20.C1913f c1913f : c1917j.c()) {
            if (c1913f.b != 1 || c1913f.c != 1) {
                throw new java.io.IOException("Multi input/output stream coders are not yet supported");
            }
            gVar = z20.C1915h.a(this.a, gVar, c1917j.e(c1913f), c1913f, bArr, this.h.b());
        }
        if (c1917j.g) {
            gVar = new Y20.g(gVar, c1917j.d(), c1917j.h);
        }
        int iD = d("unpackSize", c1917j.d());
        byte[] bArrK = Y20.r.k(gVar, iD);
        if (bArrK.length < iD) {
            throw new java.io.IOException("premature end of stream");
        }
        gVar.close();
        return java.nio.ByteBuffer.wrap(bArrK).order(java.nio.ByteOrder.LITTLE_ENDIAN);
    }

    public int read() throws java.io.IOException {
        int i = s().read();
        if (i >= 0) {
            this.j++;
        }
        return i;
    }

    public final java.io.InputStream s() throws java.io.IOException {
        if (this.c.g[this.d].getSize() == 0) {
            return new java.io.ByteArrayInputStream(Y20.f.a);
        }
        if (this.k.isEmpty()) {
            throw new java.lang.IllegalStateException("No current 7z entry (call getNextEntry() first).");
        }
        while (this.k.size() > 1) {
            java.io.InputStream inputStreamRemove = this.k.remove(0);
            try {
                Y20.r.m(inputStreamRemove, Long.MAX_VALUE);
                if (inputStreamRemove != null) {
                    inputStreamRemove.close();
                }
                this.i = 0L;
            } finally {
            }
        }
        return this.k.get(0);
    }

    public java.lang.String toString() {
        return this.c.toString();
    }

    public final void u1(java.nio.ByteBuffer byteBuffer, z20.C1923p.c cVar) throws java.io.IOException {
        cVar.h = d("numFiles", c1(byteBuffer));
        int iCardinality = -1;
        while (true) {
            int iV = V(byteBuffer);
            if (iV == 0) {
                int i = cVar.h;
                if (iCardinality <= 0) {
                    iCardinality = 0;
                }
                cVar.i = i - iCardinality;
                return;
            }
            long jC1 = c1(byteBuffer);
            switch (iV) {
                case 14:
                    iCardinality = o0(byteBuffer, cVar.h).cardinality();
                    break;
                case 15:
                    if (iCardinality == -1) {
                        throw new java.io.IOException("Header format error: kEmptyStream must appear before kEmptyFile");
                    }
                    o0(byteBuffer, iCardinality);
                    break;
                case 16:
                    if (iCardinality == -1) {
                        throw new java.io.IOException("Header format error: kEmptyStream must appear before kAnti");
                    }
                    o0(byteBuffer, iCardinality);
                    break;
                case 17:
                    if (V(byteBuffer) != 0) {
                        throw new java.io.IOException("Not implemented");
                    }
                    int iD = d("file names length", jC1 - 1);
                    if ((iD & 1) != 0) {
                        throw new java.io.IOException("File names length invalid");
                    }
                    int i2 = 0;
                    for (int i3 = 0; i3 < iD; i3 += 2) {
                        if (r(byteBuffer) == 0) {
                            i2++;
                        }
                    }
                    if (i2 != cVar.h) {
                        throw new java.io.IOException("Invalid number of file names (" + i2 + " instead of " + cVar.h + ")");
                    }
                    break;
                case 18:
                    int iCardinality2 = l0(byteBuffer, cVar.h).cardinality();
                    if (V(byteBuffer) != 0) {
                        throw new java.io.IOException("Not implemented");
                    }
                    long j = iCardinality2 * 8;
                    if (O1(byteBuffer, j) < j) {
                        throw new java.io.IOException("invalid creation dates size");
                    }
                    break;
                case 19:
                    int iCardinality3 = l0(byteBuffer, cVar.h).cardinality();
                    if (V(byteBuffer) != 0) {
                        throw new java.io.IOException("Not implemented");
                    }
                    long j2 = iCardinality3 * 8;
                    if (O1(byteBuffer, j2) < j2) {
                        throw new java.io.IOException("invalid access dates size");
                    }
                    break;
                case 20:
                    int iCardinality4 = l0(byteBuffer, cVar.h).cardinality();
                    if (V(byteBuffer) != 0) {
                        throw new java.io.IOException("Not implemented");
                    }
                    long j3 = iCardinality4 * 8;
                    if (O1(byteBuffer, j3) < j3) {
                        throw new java.io.IOException("invalid modification dates size");
                    }
                    break;
                case 21:
                    int iCardinality5 = l0(byteBuffer, cVar.h).cardinality();
                    if (V(byteBuffer) != 0) {
                        throw new java.io.IOException("Not implemented");
                    }
                    long j4 = iCardinality5 * 4;
                    if (O1(byteBuffer, j4) < j4) {
                        throw new java.io.IOException("invalid windows attributes size");
                    }
                    break;
                case 22:
                case 23:
                default:
                    if (O1(byteBuffer, jC1) < jC1) {
                        throw new java.io.IOException("Incomplete property of type " + iV);
                    }
                    break;
                case 24:
                    throw new java.io.IOException("kStartPos is unsupported, please report");
                case 25:
                    if (O1(byteBuffer, jC1) < jC1) {
                        throw new java.io.IOException("Incomplete kDummy property");
                    }
                    break;
            }
        }
    }

    public final void v0(java.nio.ByteBuffer byteBuffer, z20.C1909b c1909b) throws java.io.IOException {
        z20.C1909b c1909b2 = c1909b;
        int iC1 = (int) c1(byteBuffer);
        java.util.HashMap map = new java.util.HashMap();
        java.util.BitSet bitSetO0 = null;
        java.util.BitSet bitSetO02 = null;
        java.util.BitSet bitSetO03 = null;
        while (true) {
            int iV = V(byteBuffer);
            int i = 0;
            if (iV == 0) {
                int i2 = 0;
                int i3 = 0;
                for (int i4 = 0; i4 < iC1; i4++) {
                    z20.C1921n c1921n = map.get(java.lang.Integer.valueOf(i4));
                    if (c1921n != null) {
                        c1921n.K(bitSetO0 == null || !bitSetO0.get(i4));
                        if (!c1921n.q()) {
                            c1921n.F(bitSetO02 == null || !bitSetO02.get(i2));
                            c1921n.w(bitSetO03 != null && bitSetO03.get(i2));
                            c1921n.H(false);
                            c1921n.P(0L);
                            i2++;
                        } else {
                            if (c1909b2.f == null) {
                                throw new java.io.IOException("Archive contains file with streams but no subStreamsInfo");
                            }
                            c1921n.F(false);
                            c1921n.w(false);
                            c1921n.H(c1909b2.f.b.get(i3));
                            c1921n.C(c1909b2.f.c[i3]);
                            c1921n.P(c1909b2.f.a[i3]);
                            if (c1921n.getSize() < 0) {
                                throw new java.io.IOException("broken archive, entry with negative size");
                            }
                            i3++;
                        }
                    }
                }
                java.util.ArrayList arrayList = new java.util.ArrayList();
                for (z20.C1921n c1921n2 : map.values()) {
                    if (c1921n2 != null) {
                        arrayList.add(c1921n2);
                    }
                }
                c1909b2.g = (z20.C1921n[]) arrayList.toArray(z20.C1921n.s);
                g(c1909b2);
                return;
            }
            long jC1 = c1(byteBuffer);
            if (iV != 25) {
                switch (iV) {
                    case 14:
                        bitSetO0 = o0(byteBuffer, iC1);
                        break;
                    case 15:
                        bitSetO02 = o0(byteBuffer, bitSetO0.cardinality());
                        break;
                    case 16:
                        bitSetO03 = o0(byteBuffer, bitSetO0.cardinality());
                        break;
                    case 17:
                        V(byteBuffer);
                        int i5 = (int) (jC1 - 1);
                        byte[] bArr = new byte[i5];
                        o(byteBuffer, bArr);
                        int i6 = 0;
                        int i7 = 0;
                        while (i < i5) {
                            if (bArr[i] == 0 && bArr[i + 1] == 0) {
                                j(map, i7);
                                map.get(java.lang.Integer.valueOf(i7)).O(new java.lang.String(bArr, i6, i - i6, java.nio.charset.StandardCharsets.UTF_16LE));
                                i7++;
                                i6 = i + 2;
                            }
                            i += 2;
                        }
                        if (i6 != i5 || i7 != iC1) {
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        java.util.BitSet bitSetL0 = l0(byteBuffer, iC1);
                        V(byteBuffer);
                        while (i < iC1) {
                            j(map, i);
                            z20.C1921n c1921n3 = map.get(java.lang.Integer.valueOf(i));
                            c1921n3.I(bitSetL0.get(i));
                            if (c1921n3.m()) {
                                c1921n3.D(P(byteBuffer));
                            }
                            i++;
                        }
                        break;
                    case 19:
                        java.util.BitSet bitSetL02 = l0(byteBuffer, iC1);
                        V(byteBuffer);
                        while (i < iC1) {
                            j(map, i);
                            z20.C1921n c1921n4 = map.get(java.lang.Integer.valueOf(i));
                            c1921n4.G(bitSetL02.get(i));
                            if (c1921n4.k()) {
                                c1921n4.u(P(byteBuffer));
                            }
                            i++;
                        }
                        break;
                    case 20:
                        java.util.BitSet bitSetL03 = l0(byteBuffer, iC1);
                        V(byteBuffer);
                        while (i < iC1) {
                            j(map, i);
                            z20.C1921n c1921n5 = map.get(java.lang.Integer.valueOf(i));
                            c1921n5.J(bitSetL03.get(i));
                            if (c1921n5.n()) {
                                c1921n5.M(P(byteBuffer));
                            }
                            i++;
                        }
                        break;
                    case 21:
                        java.util.BitSet bitSetL04 = l0(byteBuffer, iC1);
                        V(byteBuffer);
                        while (i < iC1) {
                            j(map, i);
                            z20.C1921n c1921n6 = map.get(java.lang.Integer.valueOf(i));
                            c1921n6.L(bitSetL04.get(i));
                            if (c1921n6.o()) {
                                c1921n6.Q(B(byteBuffer));
                            }
                            i++;
                        }
                        break;
                    default:
                        O1(byteBuffer, jC1);
                        break;
                }
            } else {
                O1(byteBuffer, jC1);
            }
            c1909b2 = c1909b;
        }
        throw new java.io.IOException("Error parsing file names");
    }

    public java.lang.String w() {
        if (m.equals(this.a) || this.a == null) {
            return null;
        }
        java.lang.String name = new java.io.File(this.a).getName();
        int iLastIndexOf = name.lastIndexOf(".");
        if (iLastIndexOf > 0) {
            return name.substring(0, iLastIndexOf);
        }
        return name + "~";
    }

    public final z20.C1917j w0(java.nio.ByteBuffer byteBuffer) throws java.io.IOException {
        z20.C1917j c1917j = new z20.C1917j();
        int iC1 = (int) c1(byteBuffer);
        z20.C1913f[] c1913fArr = new z20.C1913f[iC1];
        long j = 0;
        long j2 = 0;
        for (int i = 0; i < iC1; i++) {
            c1913fArr[i] = new z20.C1913f();
            int iV = V(byteBuffer);
            int i2 = iV & 15;
            boolean z = (iV & 16) == 0;
            boolean z2 = (iV & 32) != 0;
            boolean z3 = (iV & 128) != 0;
            byte[] bArr = new byte[i2];
            c1913fArr[i].a = bArr;
            o(byteBuffer, bArr);
            if (z) {
                z20.C1913f c1913f = c1913fArr[i];
                c1913f.b = 1L;
                c1913f.c = 1L;
            } else {
                c1913fArr[i].b = c1(byteBuffer);
                c1913fArr[i].c = c1(byteBuffer);
            }
            z20.C1913f c1913f2 = c1913fArr[i];
            j += c1913f2.b;
            j2 += c1913f2.c;
            if (z2) {
                byte[] bArr2 = new byte[(int) c1(byteBuffer)];
                c1913fArr[i].d = bArr2;
                o(byteBuffer, bArr2);
            }
            if (z3) {
                throw new java.io.IOException("Alternative methods are unsupported, please report. The reference implementation doesn't support them either.");
            }
        }
        c1917j.a = c1913fArr;
        c1917j.b = j;
        c1917j.c = j2;
        long j3 = j2 - 1;
        int i3 = (int) j3;
        z20.C1910c[] c1910cArr = new z20.C1910c[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            z20.C1910c c1910c = new z20.C1910c();
            c1910cArr[i4] = c1910c;
            c1910c.a = c1(byteBuffer);
            c1910cArr[i4].b = c1(byteBuffer);
        }
        c1917j.d = c1910cArr;
        long j4 = j - j3;
        int i5 = (int) j4;
        long[] jArr = new long[i5];
        if (j4 == 1) {
            int i6 = 0;
            while (i6 < ((int) j) && c1917j.a(i6) >= 0) {
                i6++;
            }
            jArr[0] = i6;
        } else {
            for (int i7 = 0; i7 < i5; i7++) {
                jArr[i7] = c1(byteBuffer);
            }
        }
        c1917j.e = jArr;
        return c1917j;
    }

    public final int w1(java.nio.ByteBuffer byteBuffer, z20.C1923p.c cVar) throws java.io.IOException {
        int iD = d("numCoders", c1(byteBuffer));
        if (iD == 0) {
            throw new java.io.IOException("Folder without coders");
        }
        cVar.b += iD;
        long jD = 0;
        long j = 0;
        int i = 0;
        while (true) {
            long jD2 = 1;
            if (i >= iD) {
                d("totalInStreams", jD);
                d("totalOutStreams", j);
                cVar.c += j;
                cVar.d += jD;
                if (j == 0) {
                    throw new java.io.IOException("Total output streams can't be 0");
                }
                int iD2 = d("numBindPairs", j - 1);
                long j2 = iD2;
                if (jD < j2) {
                    throw new java.io.IOException("Total input streams can't be less than the number of bind pairs");
                }
                java.util.BitSet bitSet = new java.util.BitSet((int) jD);
                for (int i2 = 0; i2 < iD2; i2++) {
                    int iD3 = d("inIndex", c1(byteBuffer));
                    if (jD <= iD3) {
                        throw new java.io.IOException("inIndex is bigger than number of inStreams");
                    }
                    bitSet.set(iD3);
                    if (j <= d("outIndex", c1(byteBuffer))) {
                        throw new java.io.IOException("outIndex is bigger than number of outStreams");
                    }
                }
                int iD4 = d("numPackedStreams", jD - j2);
                if (iD4 != 1) {
                    for (int i3 = 0; i3 < iD4; i3++) {
                        if (d("packedStreamIndex", c1(byteBuffer)) >= jD) {
                            throw new java.io.IOException("packedStreamIndex is bigger than number of totalInStreams");
                        }
                    }
                } else if (bitSet.nextClearBit(0) == -1) {
                    throw new java.io.IOException("Couldn't find stream's bind pair index");
                }
                return (int) j;
            }
            int iV = V(byteBuffer);
            o(byteBuffer, new byte[iV & 15]);
            boolean z = (iV & 16) == 0;
            boolean z2 = (iV & 32) != 0;
            if ((iV & 128) != 0) {
                throw new java.io.IOException("Alternative methods are unsupported, please report. The reference implementation doesn't support them either.");
            }
            if (z) {
                jD++;
            } else {
                jD += d("numInStreams", c1(byteBuffer));
                jD2 = d("numOutStreams", c1(byteBuffer));
            }
            j += jD2;
            if (z2) {
                long jD3 = d("propertiesSize", c1(byteBuffer));
                if (O1(byteBuffer, jD3) < jD3) {
                    throw new java.io.IOException("invalid propertiesSize in folder");
                }
            }
            i++;
        }
    }

    public java.lang.Iterable<z20.C1921n> x() {
        return new java.util.ArrayList(java.util.Arrays.asList(this.c.g));
    }

    public java.io.InputStream z(z20.C1921n c1921n) throws java.io.IOException {
        int i = 0;
        while (true) {
            z20.C1921n[] c1921nArr = this.c.g;
            if (i >= c1921nArr.length) {
                i = -1;
                break;
            }
            if (c1921n == c1921nArr[i]) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            f(i, true);
            this.d = i;
            this.e = this.c.h.d[i];
            return s();
        }
        throw new java.lang.IllegalArgumentException("Can not find " + c1921n.getName() + " in " + this.a);
    }

    /* renamed from: z20.p$a */
    public class a extends java.io.FilterInputStream {
        public a(java.io.InputStream inputStream) {
            super(inputStream);
        }

        public final void a(int i) {
            z20.C1923p.this.i += i;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws java.io.IOException {
            int i = ((java.io.FilterInputStream) this).in.read();
            if (i >= 0) {
                a(1);
            }
            return i;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr) throws java.io.IOException {
            return read(bArr, 0, bArr.length);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
            if (i2 == 0) {
                return 0;
            }
            int i3 = ((java.io.FilterInputStream) this).in.read(bArr, i, i2);
            if (i3 >= 0) {
                a(i3);
            }
            return i3;
        }
    }

    public C1923p(java.io.File file, char[] cArr, z20.q qVar) throws java.io.IOException {
        this(java.nio.file.Files.newByteChannel(file.toPath(), java.util.EnumSet.of(java.nio.file.StandardOpenOption.READ), new java.nio.file.attribute.FileAttribute[0]), file.getAbsolutePath(), b2(cArr), true, qVar);
    }

    public int read(byte[] bArr) throws java.io.IOException {
        return read(bArr, 0, bArr.length);
    }

    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (i2 == 0) {
            return 0;
        }
        int i3 = s().read(bArr, i, i2);
        if (i3 > 0) {
            this.j += i3;
        }
        return i3;
    }

    @java.lang.Deprecated
    public C1923p(java.io.File file, byte[] bArr) throws java.io.IOException {
        this(java.nio.file.Files.newByteChannel(file.toPath(), java.util.EnumSet.of(java.nio.file.StandardOpenOption.READ), new java.nio.file.attribute.FileAttribute[0]), file.getAbsolutePath(), bArr, true, z20.q.g);
    }

    public C1923p(java.nio.channels.SeekableByteChannel seekableByteChannel) throws java.io.IOException {
        this(seekableByteChannel, z20.q.g);
    }

    public C1923p(java.nio.channels.SeekableByteChannel seekableByteChannel, z20.q qVar) throws java.io.IOException {
        this(seekableByteChannel, m, null, qVar);
    }

    public C1923p(java.nio.channels.SeekableByteChannel seekableByteChannel, char[] cArr) throws java.io.IOException {
        this(seekableByteChannel, cArr, z20.q.g);
    }

    public C1923p(java.nio.channels.SeekableByteChannel seekableByteChannel, char[] cArr, z20.q qVar) throws java.io.IOException {
        this(seekableByteChannel, m, cArr, qVar);
    }

    public C1923p(java.nio.channels.SeekableByteChannel seekableByteChannel, java.lang.String str, char[] cArr) throws java.io.IOException {
        this(seekableByteChannel, str, cArr, z20.q.g);
    }

    public C1923p(java.nio.channels.SeekableByteChannel seekableByteChannel, java.lang.String str, char[] cArr, z20.q qVar) throws java.io.IOException {
        this(seekableByteChannel, str, b2(cArr), false, qVar);
    }

    public C1923p(java.nio.channels.SeekableByteChannel seekableByteChannel, java.lang.String str) throws java.io.IOException {
        this(seekableByteChannel, str, z20.q.g);
    }

    public C1923p(java.nio.channels.SeekableByteChannel seekableByteChannel, java.lang.String str, z20.q qVar) throws java.io.IOException {
        this(seekableByteChannel, str, null, false, qVar);
    }

    @java.lang.Deprecated
    public C1923p(java.nio.channels.SeekableByteChannel seekableByteChannel, byte[] bArr) throws java.io.IOException {
        this(seekableByteChannel, m, bArr);
    }

    @java.lang.Deprecated
    public C1923p(java.nio.channels.SeekableByteChannel seekableByteChannel, java.lang.String str, byte[] bArr) throws java.io.IOException {
        this(seekableByteChannel, str, bArr, false, z20.q.g);
    }

    public C1923p(java.nio.channels.SeekableByteChannel seekableByteChannel, java.lang.String str, byte[] bArr, boolean z, z20.q qVar) throws java.io.IOException {
        this.d = -1;
        this.e = -1;
        this.k = new java.util.ArrayList<>();
        this.b = seekableByteChannel;
        this.a = str;
        this.h = qVar;
        try {
            this.c = M0(bArr);
            if (bArr != null) {
                this.g = java.util.Arrays.copyOf(bArr, bArr.length);
            } else {
                this.g = null;
            }
        } catch (java.lang.Throwable th) {
            if (z) {
                this.b.close();
            }
            throw th;
        }
    }

    public C1923p(java.io.File file) throws java.io.IOException {
        this(file, z20.q.g);
    }

    public C1923p(java.io.File file, z20.q qVar) throws java.io.IOException {
        this(file, (char[]) null, qVar);
    }
}
