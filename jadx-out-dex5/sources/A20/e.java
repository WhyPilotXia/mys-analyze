package A20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e extends t20.AbstractC1579d {
    public static final int A = 512;
    public static final org.apache.commons.compress.archivers.zip.Y B = org.apache.commons.compress.archivers.zip.Z.a("ASCII");
    public static final int C = -511;
    public static final int t = 0;
    public static final int u = 1;
    public static final int v = 2;
    public static final int w = 3;
    public static final int x = 0;
    public static final int y = 1;
    public static final int z = 2;
    public long d;
    public java.lang.String e;
    public long f;
    public final byte[] g;
    public int h;
    public int i;
    public int j;
    public final int k;
    public boolean l;
    public boolean m;
    public boolean n;
    public final Y20.p o;
    public final Y20.n p;
    public final org.apache.commons.compress.archivers.zip.Y q;
    public final java.lang.String r;
    public boolean s;

    public e(java.io.OutputStream outputStream) {
        this(outputStream, C);
    }

    public final void B(java.lang.String str, long j, long j2) {
        z(str, j, j2, " Use STAR or POSIX extensions to overcome this limit");
    }

    public final void P(A20.c cVar) {
        x("entry size", cVar.getSize(), A20.i.o0);
        B("group id", cVar.u(), A20.i.j0);
        x("last modification time", cVar.w().getTime() / 1000, A20.i.o0);
        x("user id", cVar.v(), A20.i.j0);
        x("mode", cVar.x(), A20.i.j0);
        x("major device number", cVar.l(), A20.i.j0);
        x("minor device number", cVar.m(), A20.i.j0);
    }

    @java.lang.Deprecated
    public int Q() {
        return 512;
    }

    public final boolean R(A20.c cVar, java.lang.String str, java.util.Map<java.lang.String, java.lang.String> map, java.lang.String str2, byte b, java.lang.String str3) throws java.io.IOException {
        java.nio.ByteBuffer byteBufferE = this.q.e(str);
        int iLimit = byteBufferE.limit() - byteBufferE.position();
        if (iLimit >= 100) {
            int i = this.h;
            if (i == 3) {
                map.put(str2, str);
                return true;
            }
            if (i == 2) {
                A20.c cVar2 = new A20.c(A20.i.o1, b);
                cVar2.w0(iLimit + 1);
                o0(cVar, cVar2);
                o(cVar2);
                write(byteBufferE.array(), byteBufferE.arrayOffset(), iLimit);
                write(0);
                b();
            } else if (i != 1) {
                throw new java.lang.IllegalArgumentException(str3 + " '" + str + "' is too long ( > 100 bytes)");
            }
        }
        return false;
    }

    public final void V() throws java.io.IOException {
        int i = this.j % this.k;
        if (i != 0) {
            while (i < this.k) {
                p0();
                i++;
            }
        }
    }

    public void X(boolean z2) {
        this.s = z2;
    }

    public void a0(int i) {
        this.i = i;
    }

    @Override // t20.AbstractC1579d
    public void b() throws java.io.IOException {
        if (this.n) {
            throw new java.io.IOException("Stream has already been finished");
        }
        if (!this.m) {
            throw new java.io.IOException("No current entry to close");
        }
        this.o.a();
        long j = this.f;
        long j2 = this.d;
        if (j >= j2) {
            int i = (int) (this.j + (j2 / 512));
            this.j = i;
            if (0 != j2 % 512) {
                this.j = i + 1;
            }
            this.m = false;
            return;
        }
        throw new java.io.IOException("Entry '" + this.e + "' closed at '" + this.f + "' before the '" + this.d + "' bytes specified in the header were written");
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        try {
            if (!this.n) {
                g();
            }
        } finally {
            if (!this.l) {
                this.o.close();
                this.l = true;
            }
        }
    }

    @Override // t20.AbstractC1579d
    public t20.InterfaceC1576a e(java.io.File file, java.lang.String str) throws java.io.IOException {
        if (this.n) {
            throw new java.io.IOException("Stream has already been finished");
        }
        return new A20.c(file, str);
    }

    @Override // t20.AbstractC1579d
    public t20.InterfaceC1576a f(java.nio.file.Path path, java.lang.String str, java.nio.file.LinkOption... linkOptionArr) throws java.io.IOException {
        if (this.n) {
            throw new java.io.IOException("Stream has already been finished");
        }
        return new A20.c(path, str, linkOptionArr);
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws java.io.IOException {
        this.o.flush();
    }

    @Override // t20.AbstractC1579d
    public void g() throws java.io.IOException {
        if (this.n) {
            throw new java.io.IOException("This archive has already been finished");
        }
        if (this.m) {
            throw new java.io.IOException("This archive contains unclosed entries.");
        }
        p0();
        p0();
        V();
        this.o.flush();
        this.n = true;
    }

    @Override // t20.AbstractC1579d
    @java.lang.Deprecated
    public int getCount() {
        return (int) j();
    }

    @Override // t20.AbstractC1579d
    public long j() {
        return this.p.b();
    }

    public void k0(int i) {
        this.h = i;
    }

    public final boolean l0(char c) {
        return c == 0 || c == '/' || c == '\\';
    }

    public final java.lang.String m0(java.lang.String str) {
        int length = str.length();
        java.lang.StringBuilder sb = new java.lang.StringBuilder(length);
        for (int i = 0; i < length; i++) {
            char cCharAt = (char) (str.charAt(i) & 127);
            if (l0(cCharAt)) {
                sb.append("_");
            } else {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ef  */
    @Override // t20.AbstractC1579d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void o(t20.InterfaceC1576a interfaceC1576a) throws java.io.IOException {
        java.lang.String str;
        int i;
        if (this.n) {
            throw new java.io.IOException("Stream has already been finished");
        }
        A20.c cVar = (A20.c) interfaceC1576a;
        if (cVar.O()) {
            byte[] bArrW = w(cVar.p());
            cVar.w0(bArrW.length);
            cVar.D0(this.g, this.q, this.i == 1);
            w0(this.g);
            this.d = cVar.getSize();
            this.f = 0L;
            this.m = true;
            write(bArrW);
            b();
            return;
        }
        java.util.HashMap map = new java.util.HashMap();
        java.lang.String name = cVar.getName();
        boolean zR = R(cVar, name, map, "path", A20.i.b1, "file name");
        java.lang.String strT = cVar.t();
        if (strT != null && !strT.isEmpty()) {
            str = strT;
            boolean z2 = R(cVar, strT, map, "linkpath", A20.i.a1, "link name");
            i = this.i;
            if (i != 2) {
                s(map, cVar);
            } else if (i != 1) {
                P(cVar);
            }
            if (this.s && !zR && !B.a(name)) {
                map.put("path", name);
            }
            if (this.s && !z2 && ((cVar.P() || cVar.W()) && !B.a(str))) {
                map.put("linkpath", str);
            }
            map.putAll(cVar.p());
            if (!map.isEmpty()) {
                v0(cVar, name, map);
            }
            cVar.D0(this.g, this.q, this.i != 1);
            w0(this.g);
            this.f = 0L;
            if (cVar.isDirectory()) {
                this.d = cVar.getSize();
            } else {
                this.d = 0L;
            }
            this.e = name;
            this.m = true;
        }
        str = strT;
        i = this.i;
        if (i != 2) {
        }
        if (this.s) {
            map.put("path", name);
        }
        if (this.s) {
            map.put("linkpath", str);
        }
        map.putAll(cVar.p());
        if (!map.isEmpty()) {
        }
        cVar.D0(this.g, this.q, this.i != 1);
        w0(this.g);
        this.f = 0L;
        if (cVar.isDirectory()) {
        }
        this.e = name;
        this.m = true;
    }

    public final void o0(A20.c cVar, A20.c cVar2) {
        java.util.Date dateW = cVar.w();
        long time = dateW.getTime() / 1000;
        if (time < 0 || time > A20.i.o0) {
            dateW = new java.util.Date(0L);
        }
        cVar2.s0(dateW);
    }

    public final void p0() throws java.io.IOException {
        java.util.Arrays.fill(this.g, (byte) 0);
        w0(this.g);
    }

    public final void r(java.util.Map<java.lang.String, java.lang.String> map, java.lang.String str, long j, long j2) {
        if (j < 0 || j > j2) {
            map.put(str, java.lang.String.valueOf(j));
        }
    }

    public final void s(java.util.Map<java.lang.String, java.lang.String> map, A20.c cVar) {
        r(map, "size", cVar.getSize(), A20.i.o0);
        r(map, "gid", cVar.u(), A20.i.j0);
        r(map, "mtime", cVar.w().getTime() / 1000, A20.i.o0);
        r(map, "uid", cVar.v(), A20.i.j0);
        r(map, "SCHILY.devmajor", cVar.l(), A20.i.j0);
        r(map, "SCHILY.devminor", cVar.m(), A20.i.j0);
        x("mode", cVar.x(), A20.i.j0);
    }

    public void v0(A20.c cVar, java.lang.String str, java.util.Map<java.lang.String, java.lang.String> map) throws java.io.IOException {
        java.lang.String strSubstring = "./PaxHeaders.X/" + m0(str);
        if (strSubstring.length() >= 100) {
            strSubstring = strSubstring.substring(0, 99);
        }
        A20.c cVar2 = new A20.c(strSubstring, A20.i.d1);
        o0(cVar, cVar2);
        byte[] bArrW = w(map);
        cVar2.w0(bArrW.length);
        o(cVar2);
        write(bArrW);
        b();
    }

    public final byte[] w(java.util.Map<java.lang.String, java.lang.String> map) {
        java.io.StringWriter stringWriter = new java.io.StringWriter();
        for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : map.entrySet()) {
            java.lang.String key = entry.getKey();
            java.lang.String value = entry.getValue();
            int length = key.length() + value.length() + 5;
            java.lang.String str = length + org.eclipse.jgit.transport.M.c + key + "=" + value + b60.C0535b.h;
            int length2 = str.getBytes(java.nio.charset.StandardCharsets.UTF_8).length;
            while (length != length2) {
                str = length2 + org.eclipse.jgit.transport.M.c + key + "=" + value + b60.C0535b.h;
                int i = length2;
                length2 = str.getBytes(java.nio.charset.StandardCharsets.UTF_8).length;
                length = i;
            }
            stringWriter.write(str);
        }
        return stringWriter.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public final void w0(byte[] bArr) throws java.io.IOException {
        if (bArr.length == 512) {
            this.o.write(bArr);
            this.j++;
            return;
        }
        throw new java.io.IOException("Record to write has length '" + bArr.length + "' which is not the record size of '512'");
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (!this.m) {
            throw new java.lang.IllegalStateException("No current tar entry");
        }
        long j = i2;
        if (this.f + j <= this.d) {
            this.o.write(bArr, i, i2);
            this.f += j;
            return;
        }
        throw new java.io.IOException("Request to write '" + i2 + "' bytes exceeds size in header of '" + this.d + "' bytes for entry '" + this.e + "'");
    }

    public final void x(java.lang.String str, long j, long j2) {
        z(str, j, j2, "");
    }

    public final void z(java.lang.String str, long j, long j2, java.lang.String str2) {
        if (j < 0 || j > j2) {
            throw new java.lang.IllegalArgumentException(str + " '" + j + "' is too big ( > " + j2 + " )." + str2);
        }
    }

    public e(java.io.OutputStream outputStream, java.lang.String str) {
        this(outputStream, C, str);
    }

    public e(java.io.OutputStream outputStream, int i) {
        this(outputStream, i, (java.lang.String) null);
    }

    @java.lang.Deprecated
    public e(java.io.OutputStream outputStream, int i, int i2) {
        this(outputStream, i, i2, null);
    }

    @java.lang.Deprecated
    public e(java.io.OutputStream outputStream, int i, int i2, java.lang.String str) {
        this(outputStream, i, str);
        if (i2 == 512) {
            return;
        }
        throw new java.lang.IllegalArgumentException("Tar record size must always be 512 bytes. Attempt to set size of " + i2);
    }

    public e(java.io.OutputStream outputStream, int i, java.lang.String str) {
        this.h = 0;
        this.i = 0;
        int i2 = -511 == i ? 512 : i;
        if (i2 > 0 && i2 % 512 == 0) {
            Y20.n nVar = new Y20.n(outputStream);
            this.p = nVar;
            this.o = new Y20.p(nVar, 512);
            this.r = str;
            this.q = org.apache.commons.compress.archivers.zip.Z.a(str);
            this.g = new byte[512];
            this.k = i2 / 512;
            return;
        }
        throw new java.lang.IllegalArgumentException("Block size must be a multiple of 512 bytes. Attempt to use set size of " + i);
    }
}
