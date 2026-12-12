package z20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class t implements java.io.Closeable {
    public final java.nio.channels.SeekableByteChannel a;
    public final java.util.List<z20.C1921n> b;
    public int c;
    public final java.util.zip.CRC32 d;
    public final java.util.zip.CRC32 e;
    public long f;
    public boolean g;
    public Y20.n h;
    public Y20.n[] i;
    public java.lang.Iterable<? extends z20.s> j;
    public final java.util.Map<z20.C1921n, long[]> k;

    public t(java.io.File file) throws java.io.IOException {
        this(java.nio.file.Files.newByteChannel(file.toPath(), java.util.EnumSet.of(java.nio.file.StandardOpenOption.CREATE, java.nio.file.StandardOpenOption.WRITE, java.nio.file.StandardOpenOption.TRUNCATE_EXISTING), new java.nio.file.attribute.FileAttribute[0]));
    }

    public static /* synthetic */ long f(z20.t tVar) {
        long j = tVar.f;
        tVar.f = 1 + j;
        return j;
    }

    public static <T> java.lang.Iterable<T> z(java.lang.Iterable<T> iterable) {
        java.util.LinkedList linkedList = new java.util.LinkedList();
        java.util.Iterator<T> it = iterable.iterator();
        while (it.hasNext()) {
            linkedList.addFirst(it.next());
        }
        return linkedList;
    }

    public void B(z20.r rVar) {
        P(java.util.Collections.singletonList(new z20.s(rVar)));
    }

    public final void F0(java.io.DataOutput dataOutput) throws java.io.IOException {
        dataOutput.write(17);
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        java.io.DataOutputStream dataOutputStream = new java.io.DataOutputStream(byteArrayOutputStream);
        dataOutputStream.write(0);
        java.util.Iterator<z20.C1921n> it = this.b.iterator();
        while (it.hasNext()) {
            dataOutputStream.write(it.next().getName().getBytes(java.nio.charset.StandardCharsets.UTF_16LE));
            dataOutputStream.writeShort(0);
        }
        dataOutputStream.flush();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        g1(dataOutput, byteArray.length);
        dataOutput.write(byteArray);
    }

    public final void I0(java.io.DataOutput dataOutput) throws java.io.IOException {
        java.util.Iterator<z20.C1921n> it = this.b.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().o()) {
                i++;
            }
        }
        if (i > 0) {
            dataOutput.write(21);
            java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
            java.io.DataOutputStream dataOutputStream = new java.io.DataOutputStream(byteArrayOutputStream);
            if (i != this.b.size()) {
                dataOutputStream.write(0);
                java.util.BitSet bitSet = new java.util.BitSet(this.b.size());
                for (int i2 = 0; i2 < this.b.size(); i2++) {
                    bitSet.set(i2, this.b.get(i2).o());
                }
                k0(dataOutputStream, bitSet, this.b.size());
            } else {
                dataOutputStream.write(1);
            }
            dataOutputStream.write(0);
            for (z20.C1921n c1921n : this.b) {
                if (c1921n.o()) {
                    dataOutputStream.writeInt(java.lang.Integer.reverseBytes(c1921n.p()));
                }
            }
            dataOutputStream.flush();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            g1(dataOutput, byteArray.length);
            dataOutput.write(byteArray);
        }
    }

    public final void M0(java.io.DataOutput dataOutput) throws java.io.IOException {
        dataOutput.write(5);
        g1(dataOutput, this.b.size());
        v0(dataOutput);
        p0(dataOutput);
        m0(dataOutput);
        F0(dataOutput);
        o0(dataOutput);
        l0(dataOutput);
        w0(dataOutput);
        I0(dataOutput);
        dataOutput.write(0);
    }

    public void P(java.lang.Iterable<? extends z20.s> iterable) {
        this.j = z(iterable);
    }

    public final Y20.n Q() throws java.io.IOException {
        if (this.b.isEmpty()) {
            throw new java.lang.IllegalStateException("No current 7z entry");
        }
        java.io.OutputStream bVar = new z20.t.b(this, null);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.List<z20.C1921n> list = this.b;
        boolean z = true;
        for (z20.s sVar : s(list.get(list.size() - 1))) {
            if (!z) {
                Y20.n nVar = new Y20.n(bVar);
                arrayList.add(nVar);
                bVar = nVar;
            }
            bVar = z20.C1915h.b(bVar, sVar.a(), sVar.b());
            z = false;
        }
        if (!arrayList.isEmpty()) {
            this.i = (Y20.n[]) arrayList.toArray(new Y20.n[0]);
        }
        return new z20.t.a(bVar);
    }

    public void R(int i) throws java.io.IOException {
        w().write(i);
    }

    public final void R0(java.io.DataOutput dataOutput, z20.C1921n c1921n) throws java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        java.util.Iterator<? extends z20.s> it = s(c1921n).iterator();
        int i = 0;
        while (it.hasNext()) {
            i++;
            a1(it.next(), byteArrayOutputStream);
        }
        g1(dataOutput, i);
        dataOutput.write(byteArrayOutputStream.toByteArray());
        long j = 0;
        while (j < i - 1) {
            long j2 = 1 + j;
            g1(dataOutput, j2);
            g1(dataOutput, j);
            j = j2;
        }
    }

    public final void U0(java.io.DataOutput dataOutput) throws java.io.IOException {
        dataOutput.write(1);
        dataOutput.write(4);
        c1(dataOutput);
        M0(dataOutput);
        dataOutput.write(0);
    }

    public void V(java.io.InputStream inputStream) throws java.io.IOException {
        byte[] bArr = new byte[Y20.r.a];
        while (true) {
            int i = inputStream.read(bArr);
            if (-1 == i) {
                return;
            } else {
                write(bArr, 0, i);
            }
        }
    }

    public final void W0(java.io.DataOutput dataOutput) throws java.io.IOException {
        dataOutput.write(6);
        g1(dataOutput, 0L);
        g1(dataOutput, this.c & 4294967295L);
        dataOutput.write(9);
        for (z20.C1921n c1921n : this.b) {
            if (c1921n.q()) {
                g1(dataOutput, c1921n.f());
            }
        }
        dataOutput.write(10);
        dataOutput.write(1);
        for (z20.C1921n c1921n2 : this.b) {
            if (c1921n2.q()) {
                dataOutput.writeInt(java.lang.Integer.reverseBytes((int) c1921n2.e()));
            }
        }
        dataOutput.write(0);
    }

    public void X(java.nio.file.Path path, java.nio.file.OpenOption... openOptionArr) throws java.io.IOException {
        java.io.BufferedInputStream bufferedInputStream = new java.io.BufferedInputStream(java.nio.file.Files.newInputStream(path, openOptionArr));
        try {
            V(bufferedInputStream);
            bufferedInputStream.close();
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                try {
                    bufferedInputStream.close();
                } catch (java.lang.Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    public void a0(byte[] bArr) throws java.io.IOException {
        write(bArr, 0, bArr.length);
    }

    public final void a1(z20.s sVar, java.io.OutputStream outputStream) throws java.io.IOException {
        byte[] id = sVar.a().getId();
        byte[] bArrD = z20.C1915h.c(sVar.a()).d(sVar.b());
        int length = id.length;
        if (bArrD.length > 0) {
            length |= 32;
        }
        outputStream.write(length);
        outputStream.write(id);
        if (bArrD.length > 0) {
            outputStream.write(bArrD.length);
            outputStream.write(bArrD);
        }
    }

    public final void c1(java.io.DataOutput dataOutput) throws java.io.IOException {
        if (this.c > 0) {
            W0(dataOutput);
            k1(dataOutput);
        }
        e1(dataOutput);
        dataOutput.write(0);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        try {
            if (!this.g) {
                r();
            }
        } finally {
            this.a.close();
        }
    }

    public final void e1(java.io.DataOutput dataOutput) throws java.io.IOException {
        dataOutput.write(8);
        dataOutput.write(0);
    }

    public void g() throws java.io.IOException {
        Y20.n nVar = this.h;
        if (nVar != null) {
            nVar.flush();
            this.h.close();
        }
        java.util.List<z20.C1921n> list = this.b;
        z20.C1921n c1921n = list.get(list.size() - 1);
        int i = 0;
        if (this.f > 0) {
            c1921n.K(true);
            this.c++;
            c1921n.P(this.h.b());
            c1921n.z(this.f);
            c1921n.C(this.d.getValue());
            c1921n.y(this.e.getValue());
            c1921n.H(true);
            Y20.n[] nVarArr = this.i;
            if (nVarArr != null) {
                long[] jArr = new long[nVarArr.length];
                while (true) {
                    Y20.n[] nVarArr2 = this.i;
                    if (i >= nVarArr2.length) {
                        break;
                    }
                    jArr[i] = nVarArr2[i].b();
                    i++;
                }
                this.k.put(c1921n, jArr);
            }
        } else {
            c1921n.K(false);
            c1921n.P(0L);
            c1921n.z(0L);
            c1921n.H(false);
        }
        this.h = null;
        this.i = null;
        this.d.reset();
        this.e.reset();
        this.f = 0L;
    }

    public final void g1(java.io.DataOutput dataOutput, long j) throws java.io.IOException {
        int i = 0;
        int i2 = 128;
        int i3 = 0;
        while (true) {
            if (i >= 8) {
                break;
            }
            int i4 = i + 1;
            if (j < (1 << (i4 * 7))) {
                i3 = (int) (i3 | (j >>> (i * 8)));
                break;
            } else {
                i3 |= i2;
                i2 >>>= 1;
                i = i4;
            }
        }
        dataOutput.write(i3);
        while (i > 0) {
            dataOutput.write((int) (255 & j));
            j >>>= 8;
            i--;
        }
    }

    public z20.C1921n j(java.io.File file, java.lang.String str) throws java.io.IOException {
        z20.C1921n c1921n = new z20.C1921n();
        c1921n.F(file.isDirectory());
        c1921n.O(str);
        c1921n.N(new java.util.Date(file.lastModified()));
        return c1921n;
    }

    public final void k0(java.io.DataOutput dataOutput, java.util.BitSet bitSet, int i) throws java.io.IOException {
        int i2 = 0;
        int i3 = 7;
        for (int i4 = 0; i4 < i; i4++) {
            i2 |= (bitSet.get(i4) ? 1 : 0) << i3;
            i3--;
            if (i3 < 0) {
                dataOutput.write(i2);
                i2 = 0;
                i3 = 7;
            }
        }
        if (i3 != 7) {
            dataOutput.write(i2);
        }
    }

    public final void k1(java.io.DataOutput dataOutput) throws java.io.IOException {
        dataOutput.write(7);
        dataOutput.write(11);
        g1(dataOutput, this.c);
        dataOutput.write(0);
        for (z20.C1921n c1921n : this.b) {
            if (c1921n.q()) {
                R0(dataOutput, c1921n);
            }
        }
        dataOutput.write(12);
        for (z20.C1921n c1921n2 : this.b) {
            if (c1921n2.q()) {
                long[] jArr = this.k.get(c1921n2);
                if (jArr != null) {
                    for (long j : jArr) {
                        g1(dataOutput, j);
                    }
                }
                g1(dataOutput, c1921n2.getSize());
            }
        }
        dataOutput.write(10);
        dataOutput.write(1);
        for (z20.C1921n c1921n3 : this.b) {
            if (c1921n3.q()) {
                dataOutput.writeInt(java.lang.Integer.reverseBytes((int) c1921n3.i()));
            }
        }
        dataOutput.write(0);
    }

    public final void l0(java.io.DataOutput dataOutput) throws java.io.IOException {
        java.util.Iterator<z20.C1921n> it = this.b.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().k()) {
                i++;
            }
        }
        if (i > 0) {
            dataOutput.write(19);
            java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
            java.io.DataOutputStream dataOutputStream = new java.io.DataOutputStream(byteArrayOutputStream);
            if (i != this.b.size()) {
                dataOutputStream.write(0);
                java.util.BitSet bitSet = new java.util.BitSet(this.b.size());
                for (int i2 = 0; i2 < this.b.size(); i2++) {
                    bitSet.set(i2, this.b.get(i2).k());
                }
                k0(dataOutputStream, bitSet, this.b.size());
            } else {
                dataOutputStream.write(1);
            }
            dataOutputStream.write(0);
            for (z20.C1921n c1921n : this.b) {
                if (c1921n.k()) {
                    dataOutputStream.writeLong(java.lang.Long.reverseBytes(z20.C1921n.s(c1921n.c())));
                }
            }
            dataOutputStream.flush();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            g1(dataOutput, byteArray.length);
            dataOutput.write(byteArray);
        }
    }

    public final void m0(java.io.DataOutput dataOutput) throws java.io.IOException {
        boolean z = false;
        java.util.BitSet bitSet = new java.util.BitSet(0);
        int i = 0;
        for (z20.C1921n c1921n : this.b) {
            if (!c1921n.q()) {
                boolean zR = c1921n.r();
                bitSet.set(i, zR);
                z |= zR;
                i++;
            }
        }
        if (z) {
            dataOutput.write(16);
            java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
            java.io.DataOutputStream dataOutputStream = new java.io.DataOutputStream(byteArrayOutputStream);
            k0(dataOutputStream, bitSet, i);
            dataOutputStream.flush();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            g1(dataOutput, byteArray.length);
            dataOutput.write(byteArray);
        }
    }

    public z20.C1921n o(java.nio.file.Path path, java.lang.String str, java.nio.file.LinkOption... linkOptionArr) throws java.io.IOException {
        z20.C1921n c1921n = new z20.C1921n();
        c1921n.F(java.nio.file.Files.isDirectory(path, linkOptionArr));
        c1921n.O(str);
        c1921n.N(new java.util.Date(java.nio.file.Files.getLastModifiedTime(path, linkOptionArr).toMillis()));
        return c1921n;
    }

    public final void o0(java.io.DataOutput dataOutput) throws java.io.IOException {
        java.util.Iterator<z20.C1921n> it = this.b.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().m()) {
                i++;
            }
        }
        if (i > 0) {
            dataOutput.write(18);
            java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
            java.io.DataOutputStream dataOutputStream = new java.io.DataOutputStream(byteArrayOutputStream);
            if (i != this.b.size()) {
                dataOutputStream.write(0);
                java.util.BitSet bitSet = new java.util.BitSet(this.b.size());
                for (int i2 = 0; i2 < this.b.size(); i2++) {
                    bitSet.set(i2, this.b.get(i2).m());
                }
                k0(dataOutputStream, bitSet, this.b.size());
            } else {
                dataOutputStream.write(1);
            }
            dataOutputStream.write(0);
            for (z20.C1921n c1921n : this.b) {
                if (c1921n.m()) {
                    dataOutputStream.writeLong(java.lang.Long.reverseBytes(z20.C1921n.s(c1921n.j())));
                }
            }
            dataOutputStream.flush();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            g1(dataOutput, byteArray.length);
            dataOutput.write(byteArray);
        }
    }

    public final void p0(java.io.DataOutput dataOutput) throws java.io.IOException {
        boolean z = false;
        java.util.BitSet bitSet = new java.util.BitSet(0);
        int i = 0;
        for (z20.C1921n c1921n : this.b) {
            if (!c1921n.q()) {
                boolean zIsDirectory = c1921n.isDirectory();
                bitSet.set(i, !zIsDirectory);
                z |= !zIsDirectory;
                i++;
            }
        }
        if (z) {
            dataOutput.write(15);
            java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
            java.io.DataOutputStream dataOutputStream = new java.io.DataOutputStream(byteArrayOutputStream);
            k0(dataOutputStream, bitSet, i);
            dataOutputStream.flush();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            g1(dataOutput, byteArray.length);
            dataOutput.write(byteArray);
        }
    }

    public void r() throws java.io.IOException {
        if (this.g) {
            throw new java.io.IOException("This archive has already been finished");
        }
        this.g = true;
        long jPosition = this.a.position();
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        java.io.DataOutputStream dataOutputStream = new java.io.DataOutputStream(byteArrayOutputStream);
        U0(dataOutputStream);
        dataOutputStream.flush();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        this.a.write(java.nio.ByteBuffer.wrap(byteArray));
        java.util.zip.CRC32 crc32 = new java.util.zip.CRC32();
        crc32.update(byteArray);
        byte[] bArr = z20.C1923p.n;
        java.nio.ByteBuffer byteBufferOrder = java.nio.ByteBuffer.allocate(bArr.length + 26).order(java.nio.ByteOrder.LITTLE_ENDIAN);
        this.a.position(0L);
        byteBufferOrder.put(bArr);
        byteBufferOrder.put((byte) 0).put((byte) 2);
        byteBufferOrder.putInt(0);
        byteBufferOrder.putLong(jPosition - 32).putLong(byteArray.length & 4294967295L).putInt((int) crc32.getValue());
        crc32.reset();
        crc32.update(byteBufferOrder.array(), bArr.length + 6, 20);
        byteBufferOrder.putInt(bArr.length + 2, (int) crc32.getValue());
        byteBufferOrder.flip();
        this.a.write(byteBufferOrder);
    }

    public final java.lang.Iterable<? extends z20.s> s(z20.C1921n c1921n) {
        java.lang.Iterable<? extends z20.s> iterableG = c1921n.g();
        return iterableG == null ? this.j : iterableG;
    }

    public final void v0(java.io.DataOutput dataOutput) throws java.io.IOException {
        java.util.Iterator<z20.C1921n> it = this.b.iterator();
        while (it.hasNext()) {
            if (!it.next().q()) {
                dataOutput.write(14);
                java.util.BitSet bitSet = new java.util.BitSet(this.b.size());
                for (int i = 0; i < this.b.size(); i++) {
                    bitSet.set(i, !this.b.get(i).q());
                }
                java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
                java.io.DataOutputStream dataOutputStream = new java.io.DataOutputStream(byteArrayOutputStream);
                k0(dataOutputStream, bitSet, this.b.size());
                dataOutputStream.flush();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                g1(dataOutput, byteArray.length);
                dataOutput.write(byteArray);
                return;
            }
        }
    }

    public final java.io.OutputStream w() throws java.io.IOException {
        if (this.h == null) {
            this.h = Q();
        }
        return this.h;
    }

    public final void w0(java.io.DataOutput dataOutput) throws java.io.IOException {
        java.util.Iterator<z20.C1921n> it = this.b.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().n()) {
                i++;
            }
        }
        if (i > 0) {
            dataOutput.write(20);
            java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
            java.io.DataOutputStream dataOutputStream = new java.io.DataOutputStream(byteArrayOutputStream);
            if (i != this.b.size()) {
                dataOutputStream.write(0);
                java.util.BitSet bitSet = new java.util.BitSet(this.b.size());
                for (int i2 = 0; i2 < this.b.size(); i2++) {
                    bitSet.set(i2, this.b.get(i2).n());
                }
                k0(dataOutputStream, bitSet, this.b.size());
            } else {
                dataOutputStream.write(1);
            }
            dataOutputStream.write(0);
            for (z20.C1921n c1921n : this.b) {
                if (c1921n.n()) {
                    dataOutputStream.writeLong(java.lang.Long.reverseBytes(z20.C1921n.s(c1921n.b())));
                }
            }
            dataOutputStream.flush();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            g1(dataOutput, byteArray.length);
            dataOutput.write(byteArray);
        }
    }

    public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (i2 > 0) {
            w().write(bArr, i, i2);
        }
    }

    public void x(t20.InterfaceC1576a interfaceC1576a) throws java.io.IOException {
        this.b.add((z20.C1921n) interfaceC1576a);
    }

    public class a extends Y20.n {
        public a(java.io.OutputStream outputStream) {
            super(outputStream);
        }

        @Override // Y20.n, java.io.FilterOutputStream, java.io.OutputStream
        public void write(int i) throws java.io.IOException {
            super.write(i);
            z20.t.this.d.update(i);
        }

        @Override // Y20.n, java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr) throws java.io.IOException {
            super.write(bArr);
            z20.t.this.d.update(bArr);
        }

        @Override // Y20.n, java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
            super.write(bArr, i, i2);
            z20.t.this.d.update(bArr, i, i2);
        }
    }

    public class b extends java.io.OutputStream {
        public static final int c = 8192;
        public final java.nio.ByteBuffer a;

        public b() {
            this.a = java.nio.ByteBuffer.allocate(8192);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws java.io.IOException {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws java.io.IOException {
        }

        @Override // java.io.OutputStream
        public void write(int i) throws java.io.IOException {
            this.a.clear();
            this.a.put((byte) i).flip();
            z20.t.this.a.write(this.a);
            z20.t.this.e.update(i);
            z20.t.f(z20.t.this);
        }

        public /* synthetic */ b(z20.t tVar, z20.t.a aVar) {
            this();
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) throws java.io.IOException {
            write(bArr, 0, bArr.length);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
            if (i2 > 8192) {
                z20.t.this.a.write(java.nio.ByteBuffer.wrap(bArr, i, i2));
            } else {
                this.a.clear();
                this.a.put(bArr, i, i2).flip();
                z20.t.this.a.write(this.a);
            }
            z20.t.this.e.update(bArr, i, i2);
            z20.t.this.f += i2;
        }
    }

    public t(java.nio.channels.SeekableByteChannel seekableByteChannel) throws java.io.IOException {
        this.b = new java.util.ArrayList();
        this.d = new java.util.zip.CRC32();
        this.e = new java.util.zip.CRC32();
        this.j = java.util.Collections.singletonList(new z20.s(z20.r.LZMA2));
        this.k = new java.util.HashMap();
        this.a = seekableByteChannel;
        seekableByteChannel.position(32L);
    }
}
