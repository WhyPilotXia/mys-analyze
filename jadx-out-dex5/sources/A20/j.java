package A20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class j implements java.io.Closeable {
    public static final int n = 256;
    public final byte[] a;
    public final java.nio.channels.SeekableByteChannel b;
    public final org.apache.commons.compress.archivers.zip.Y c;
    public final java.util.LinkedList<A20.c> d;
    public final int e;
    public final boolean f;
    public final int g;
    public final java.nio.ByteBuffer h;
    public final java.util.List<A20.h> i;
    public boolean j;
    public A20.c k;
    public java.util.Map<java.lang.String, java.lang.String> l;
    public final java.util.Map<java.lang.String, java.util.List<java.io.InputStream>> m;

    public final class a extends Y20.c {
        public final java.nio.channels.SeekableByteChannel d;
        public final A20.c e;
        public long f;
        public int g;

        public a(A20.c cVar, java.nio.channels.SeekableByteChannel seekableByteChannel) throws java.io.IOException {
            super(cVar.c(), cVar.A());
            if (seekableByteChannel.size() - cVar.getSize() < cVar.c()) {
                throw new java.io.IOException("entry size exceeds archive size");
            }
            this.e = cVar;
            this.d = seekableByteChannel;
        }

        @Override // Y20.c
        public int a(long j, java.nio.ByteBuffer byteBuffer) throws java.io.IOException {
            if (this.f >= this.e.A()) {
                return -1;
            }
            int iC = this.e.U() ? c(this.f, byteBuffer, byteBuffer.limit()) : b(j, byteBuffer);
            if (iC != -1) {
                this.f += iC;
                byteBuffer.flip();
            } else {
                if (byteBuffer.array().length > 0) {
                    throw new java.io.IOException("Truncated TAR archive");
                }
                A20.j.this.V(true);
            }
            return iC;
        }

        public final int b(long j, java.nio.ByteBuffer byteBuffer) throws java.io.IOException {
            this.d.position(j);
            return this.d.read(byteBuffer);
        }

        public final int c(long j, java.nio.ByteBuffer byteBuffer, int i) throws java.io.IOException {
            java.util.List list = (java.util.List) A20.j.this.m.get(this.e.getName());
            if (list == null || list.isEmpty()) {
                return b(this.e.c() + j, byteBuffer);
            }
            if (this.g >= list.size()) {
                return -1;
            }
            byte[] bArr = new byte[i];
            int i2 = ((java.io.InputStream) list.get(this.g)).read(bArr);
            if (i2 != -1) {
                byteBuffer.put(bArr, 0, i2);
            }
            if (this.g == list.size() - 1) {
                return i2;
            }
            if (i2 == -1) {
                this.g++;
                return c(j, byteBuffer, i);
            }
            if (i2 >= i) {
                return i2;
            }
            this.g++;
            int iC = c(j + i2, byteBuffer, i - i2);
            return iC == -1 ? i2 : i2 + iC;
        }
    }

    public j(byte[] bArr) throws java.io.IOException {
        this(new Y20.x(bArr));
    }

    public final void B() throws java.io.IOException {
        A20.f fVar;
        if (this.k.I()) {
            do {
                java.nio.ByteBuffer byteBufferO = o();
                if (byteBufferO == null) {
                    throw new java.io.IOException("premature end of tar archive. Didn't find extended_header after header with extended flag.");
                }
                fVar = new A20.f(byteBufferO.array());
                this.k.B().addAll(fVar.a());
                A20.c cVar = this.k;
                cVar.i0(cVar.c() + this.g);
            } while (fVar.b());
        }
        c();
    }

    public final java.nio.ByteBuffer P() throws java.io.IOException {
        this.h.rewind();
        if (this.b.read(this.h) != this.g) {
            return null;
        }
        return this.h;
    }

    public final void Q(long j) throws java.io.IOException {
        R(this.b.position() + j);
    }

    public final void R(long j) throws java.io.IOException {
        if (j < this.b.position()) {
            throw new java.io.IOException("trying to move backwards inside of the archive");
        }
        this.b.position(j);
    }

    public final void V(boolean z) {
        this.j = z;
    }

    public final void X() throws java.io.IOException {
        if (s() || this.k.getSize() <= 0 || this.k.getSize() % this.g == 0) {
            return;
        }
        long size = this.k.getSize();
        int i = this.g;
        Q((((size / i) + 1) * i) - this.k.getSize());
        a0();
    }

    public final void a0() throws java.io.IOException {
        if (this.b.size() < this.b.position()) {
            throw new java.io.IOException("Truncated TAR archive");
        }
    }

    public final void b(java.util.Map<java.lang.String, java.lang.String> map, java.util.List<A20.h> list) throws java.io.IOException, java.lang.NumberFormatException {
        this.k.B0(map);
        this.k.x0(list);
    }

    public final void c() throws java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.List<A20.h> listY = this.k.y();
        A20.g gVar = new A20.g();
        long jB = 0;
        long j = 0;
        for (A20.h hVar : listY) {
            long jB2 = hVar.b() - jB;
            if (jB2 < 0) {
                throw new java.io.IOException("Corrupted struct sparse detected");
            }
            if (jB2 > 0) {
                arrayList.add(new Y20.d(gVar, jB2));
                j += jB2;
            }
            if (hVar.a() > 0) {
                long jC = (this.k.c() + hVar.b()) - j;
                if (hVar.a() + jC < jC) {
                    throw new java.io.IOException("Unreadable TAR archive, sparse block offset or length too big");
                }
                arrayList.add(new Y20.e(jC, hVar.a(), this.b));
            }
            jB = hVar.b() + hVar.a();
        }
        this.m.put(this.k.getName(), arrayList);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        this.b.close();
    }

    public final void d() throws java.io.IOException {
        long jPosition = this.b.position();
        int i = this.e;
        long j = jPosition % i;
        if (j > 0) {
            Q(i - j);
        }
    }

    public java.util.List<A20.c> e() {
        return new java.util.ArrayList(this.d);
    }

    public java.io.InputStream f(A20.c cVar) throws java.io.IOException {
        try {
            return new A20.j.a(cVar, this.b);
        } catch (java.lang.RuntimeException e) {
            throw new java.io.IOException("Corrupted TAR archive. Can't read entry", e);
        }
    }

    public final byte[] g() throws java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        java.io.InputStream inputStreamF = f(this.k);
        while (true) {
            try {
                int i = inputStreamF.read(this.a);
                if (i < 0) {
                    break;
                }
                byteArrayOutputStream.write(this.a, 0, i);
            } catch (java.lang.Throwable th) {
                try {
                    throw th;
                } catch (java.lang.Throwable th2) {
                    if (inputStreamF != null) {
                        try {
                            inputStreamF.close();
                        } catch (java.lang.Throwable th3) {
                            th.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            }
        }
        inputStreamF.close();
        j();
        if (this.k == null) {
            return null;
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        int length = byteArray.length;
        while (length > 0 && byteArray[length - 1] == 0) {
            length--;
        }
        if (length == byteArray.length) {
            return byteArray;
        }
        byte[] bArr = new byte[length];
        java.lang.System.arraycopy(byteArray, 0, bArr, 0, length);
        return bArr;
    }

    public final A20.c j() throws java.io.IOException {
        if (r()) {
            return null;
        }
        A20.c cVar = this.k;
        if (cVar != null) {
            R(cVar.c() + this.k.getSize());
            a0();
            X();
        }
        java.nio.ByteBuffer byteBufferO = o();
        if (byteBufferO == null) {
            this.k = null;
            return null;
        }
        try {
            A20.c cVar2 = new A20.c(byteBufferO.array(), this.c, this.f, this.b.position());
            this.k = cVar2;
            if (cVar2.L()) {
                byte[] bArrG = g();
                if (bArrG == null) {
                    return null;
                }
                this.k.p0(this.c.decode(bArrG));
            }
            if (this.k.M()) {
                byte[] bArrG2 = g();
                if (bArrG2 == null) {
                    return null;
                }
                java.lang.String strDecode = this.c.decode(bArrG2);
                this.k.u0(strDecode);
                if (this.k.isDirectory() && !strDecode.endsWith(K50.c.r)) {
                    this.k.u0(strDecode + K50.c.r);
                }
            }
            if (this.k.O()) {
                z();
            }
            try {
                if (this.k.T()) {
                    x();
                } else if (!this.l.isEmpty()) {
                    b(this.l, this.i);
                }
                if (this.k.Q()) {
                    B();
                }
                return this.k;
            } catch (java.lang.NumberFormatException e) {
                throw new java.io.IOException("Error detected parsing the pax header", e);
            }
        } catch (java.lang.IllegalArgumentException e2) {
            throw new java.io.IOException("Error detected parsing the header", e2);
        }
    }

    public final void k0() throws java.io.IOException {
        try {
            if (w(P())) {
            }
        } finally {
            java.nio.channels.SeekableByteChannel seekableByteChannel = this.b;
            seekableByteChannel.position(seekableByteChannel.position() - this.g);
        }
    }

    public final java.nio.ByteBuffer o() throws java.io.IOException {
        java.nio.ByteBuffer byteBufferP = P();
        V(w(byteBufferP));
        if (!r() || byteBufferP == null) {
            return byteBufferP;
        }
        k0();
        d();
        return null;
    }

    public final boolean r() {
        return this.j;
    }

    public final boolean s() {
        A20.c cVar = this.k;
        return cVar != null && cVar.isDirectory();
    }

    public final boolean w(java.nio.ByteBuffer byteBuffer) {
        return byteBuffer == null || Y20.C0465a.a(byteBuffer.array(), this.g);
    }

    public final void x() throws java.io.IOException, java.lang.NumberFormatException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.io.InputStream inputStreamF = f(this.k);
        try {
            java.util.Map<java.lang.String, java.lang.String> mapW = A20.k.w(inputStreamF, arrayList, this.l, this.k.getSize());
            if (inputStreamF != null) {
                inputStreamF.close();
            }
            if (mapW.containsKey("GNU.sparse.map")) {
                arrayList = new java.util.ArrayList(A20.k.o(mapW.get("GNU.sparse.map")));
            }
            j();
            if (this.k == null) {
                throw new java.io.IOException("premature end of tar archive. Didn't find any entry after PAX header.");
            }
            b(mapW, arrayList);
            if (this.k.R()) {
                inputStreamF = f(this.k);
                try {
                    java.util.List<A20.h> listU = A20.k.u(inputStreamF, this.g);
                    if (inputStreamF != null) {
                        inputStreamF.close();
                    }
                    this.k.x0(listU);
                    A20.c cVar = this.k;
                    cVar.i0(cVar.c() + this.g);
                } finally {
                }
            }
            c();
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public final void z() throws java.io.IOException {
        java.io.InputStream inputStreamF = f(this.k);
        try {
            this.l = A20.k.w(inputStreamF, this.i, this.l, this.k.getSize());
            if (inputStreamF != null) {
                inputStreamF.close();
            }
            j();
            if (this.k == null) {
                throw new java.io.IOException("Error detected parsing the pax header");
            }
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                if (inputStreamF != null) {
                    try {
                        inputStreamF.close();
                    } catch (java.lang.Throwable th3) {
                        th.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
    }

    public j(byte[] bArr, java.lang.String str) throws java.io.IOException {
        this(new Y20.x(bArr), 10240, 512, str, false);
    }

    public j(byte[] bArr, boolean z) throws java.io.IOException {
        this(new Y20.x(bArr), 10240, 512, null, z);
    }

    public j(java.io.File file) throws java.io.IOException {
        this(file.toPath());
    }

    public j(java.io.File file, java.lang.String str) throws java.io.IOException {
        this(file.toPath(), str);
    }

    public j(java.io.File file, boolean z) throws java.io.IOException {
        this(file.toPath(), z);
    }

    public j(java.nio.file.Path path) throws java.io.IOException {
        this(java.nio.file.Files.newByteChannel(path, new java.nio.file.OpenOption[0]), 10240, 512, null, false);
    }

    public j(java.nio.file.Path path, java.lang.String str) throws java.io.IOException {
        this(java.nio.file.Files.newByteChannel(path, new java.nio.file.OpenOption[0]), 10240, 512, str, false);
    }

    public j(java.nio.file.Path path, boolean z) throws java.io.IOException {
        this(java.nio.file.Files.newByteChannel(path, new java.nio.file.OpenOption[0]), 10240, 512, null, z);
    }

    public j(java.nio.channels.SeekableByteChannel seekableByteChannel) throws java.io.IOException {
        this(seekableByteChannel, 10240, 512, null, false);
    }

    public j(java.nio.channels.SeekableByteChannel seekableByteChannel, int i, int i2, java.lang.String str, boolean z) throws java.io.IOException {
        this.a = new byte[256];
        this.d = new java.util.LinkedList<>();
        this.i = new java.util.ArrayList();
        this.l = new java.util.HashMap();
        this.m = new java.util.HashMap();
        this.b = seekableByteChannel;
        this.j = false;
        this.c = org.apache.commons.compress.archivers.zip.Z.a(str);
        this.g = i2;
        this.h = java.nio.ByteBuffer.allocate(i2);
        this.e = i;
        this.f = z;
        while (true) {
            A20.c cVarJ = j();
            if (cVarJ == null) {
                return;
            } else {
                this.d.add(cVarJ);
            }
        }
    }
}
