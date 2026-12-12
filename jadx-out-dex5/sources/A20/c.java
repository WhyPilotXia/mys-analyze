package A20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c implements t20.InterfaceC1576a, A20.i, t20.InterfaceC1584i {
    public static final A20.c[] A = new A20.c[0];
    public static final long B = -1;
    public static final int C = 31;
    public static final int D = 16877;
    public static final int E = 33188;
    public static final int F = 1000;
    public java.lang.String a;
    public final boolean b;
    public int c;
    public long d;
    public long e;
    public long f;
    public long g;
    public boolean h;
    public byte i;
    public java.lang.String j;
    public java.lang.String k;
    public java.lang.String l;
    public java.lang.String m;
    public java.lang.String n;
    public int o;
    public int p;
    public java.util.List<A20.h> q;
    public boolean r;
    public long s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final java.nio.file.Path w;
    public final java.nio.file.LinkOption[] x;
    public final java.util.Map<java.lang.String, java.lang.String> y;
    public long z;

    public c(boolean z) {
        this.a = "";
        this.j = "";
        this.k = "ustar\u0000";
        this.l = A20.i.h1;
        this.n = "";
        this.y = new java.util.HashMap();
        this.z = -1L;
        java.lang.String property = java.lang.System.getProperty(e60.C0805v.T, "");
        this.m = property.length() > 31 ? property.substring(0, 31) : property;
        this.w = null;
        this.x = Y20.r.c;
        this.b = z;
    }

    public static /* synthetic */ boolean X(A20.h hVar) {
        return hVar.b() > 0 || hVar.a() > 0;
    }

    public static java.lang.String Y(java.lang.String str, boolean z) {
        java.lang.String lowerCase;
        int iIndexOf;
        if (!z && (lowerCase = java.lang.System.getProperty("os.name").toLowerCase(java.util.Locale.ENGLISH)) != null) {
            if (lowerCase.startsWith("windows")) {
                if (str.length() > 2) {
                    char cCharAt = str.charAt(0);
                    if (str.charAt(1) == ':' && ((cCharAt >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z'))) {
                        str = str.substring(2);
                    }
                }
            } else if (lowerCase.contains("netware") && (iIndexOf = str.indexOf(58)) != -1) {
                str = str.substring(iIndexOf + 1);
            }
        }
        java.lang.String strReplace = str.replace(java.io.File.separatorChar, '/');
        while (!z && strReplace.startsWith(K50.c.r)) {
            strReplace = strReplace.substring(1);
        }
        return strReplace;
    }

    public long A() {
        return !U() ? getSize() : this.s;
    }

    public void A0(java.lang.String str) {
        this.m = str;
    }

    public java.util.List<A20.h> B() {
        return this.q;
    }

    public void B0(java.util.Map<java.lang.String, java.lang.String> map) throws java.io.IOException, java.lang.NumberFormatException {
        for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : map.entrySet()) {
            f0(entry.getKey(), entry.getValue(), map);
        }
    }

    @java.lang.Deprecated
    public int C() {
        return (int) this.d;
    }

    public void C0(byte[] bArr) {
        try {
            try {
                D0(bArr, A20.k.b, false);
            } catch (java.io.IOException unused) {
                D0(bArr, A20.k.c, false);
            }
        } catch (java.io.IOException e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    public java.lang.String D() {
        return this.m;
    }

    public void D0(byte[] bArr, org.apache.commons.compress.archivers.zip.Y y, boolean z) throws java.io.IOException {
        int iE0 = E0(this.g, bArr, E0(this.f, bArr, E0(this.e, bArr, E0(this.d, bArr, E0(this.c, bArr, A20.k.i(this.a, bArr, 0, 100, y), 8, z), 8, z), 8, z), 12, z), 12, z);
        int i = 0;
        int i2 = iE0;
        while (i < 8) {
            bArr[i2] = 32;
            i++;
            i2++;
        }
        bArr[i2] = this.i;
        for (int iE02 = E0(this.p, bArr, E0(this.o, bArr, A20.k.i(this.n, bArr, A20.k.i(this.m, bArr, A20.k.h(this.l, bArr, A20.k.h(this.k, bArr, A20.k.i(this.j, bArr, i2 + 1, 100, y), 6), 2), 32, y), 32, y), 8, z), 8, z); iE02 < bArr.length; iE02++) {
            bArr[iE02] = 0;
        }
        A20.k.d(A20.k.a(bArr), bArr, iE0, 8);
    }

    public boolean E() {
        return this.i == 52;
    }

    public final int E0(long j, byte[] bArr, int i, int i2, boolean z) {
        return (z || (j >= 0 && j < (1 << ((i2 + (-1)) * 3)))) ? A20.k.g(j, bArr, i, i2) : A20.k.f(0L, bArr, i, i2);
    }

    public boolean F() {
        return this.i == 51;
    }

    public boolean G() {
        return this.h;
    }

    public boolean H(A20.c cVar) {
        return cVar.getName().startsWith(getName());
    }

    public boolean I() {
        return this.r;
    }

    public boolean J() {
        return this.i == 54;
    }

    public boolean K() {
        java.nio.file.Path path = this.w;
        if (path != null) {
            return java.nio.file.Files.isRegularFile(path, this.x);
        }
        byte b = this.i;
        if (b == 0 || b == 48) {
            return true;
        }
        return !getName().endsWith(K50.c.r);
    }

    public boolean L() {
        return this.i == 75;
    }

    public boolean M() {
        return this.i == 76;
    }

    public boolean N() {
        return Q() || S();
    }

    public boolean O() {
        return this.i == 103;
    }

    public boolean P() {
        return this.i == 49;
    }

    public boolean Q() {
        return this.i == 83;
    }

    public boolean R() {
        return this.u;
    }

    public boolean S() {
        return this.t;
    }

    public boolean T() {
        byte b = this.i;
        return b == 120 || b == 88;
    }

    public boolean U() {
        return N() || V();
    }

    public boolean V() {
        return this.v;
    }

    public boolean W() {
        return this.i == 50;
    }

    public final long Z(byte[] bArr, int i, int i2, boolean z) {
        if (!z) {
            return A20.k.s(bArr, i, i2);
        }
        try {
            return A20.k.s(bArr, i, i2);
        } catch (java.lang.IllegalArgumentException unused) {
            return -1L;
        }
    }

    @Override // t20.InterfaceC1584i
    public boolean a() {
        return true;
    }

    public void a0(byte[] bArr) {
        try {
            try {
                b0(bArr, A20.k.b);
            } catch (java.io.IOException unused) {
                c0(bArr, A20.k.b, true, false);
            }
        } catch (java.io.IOException e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    @Override // t20.InterfaceC1576a
    public java.util.Date b() {
        return w();
    }

    public void b0(byte[] bArr, org.apache.commons.compress.archivers.zip.Y y) throws java.io.IOException {
        c0(bArr, y, false, false);
    }

    @Override // t20.InterfaceC1584i
    public long c() {
        return this.z;
    }

    public final void c0(byte[] bArr, org.apache.commons.compress.archivers.zip.Y y, boolean z, boolean z2) throws java.io.IOException {
        try {
            d0(bArr, y, z, z2);
        } catch (java.lang.IllegalArgumentException e) {
            throw new java.io.IOException("Corrupted TAR archive.", e);
        }
    }

    public final void d0(byte[] bArr, org.apache.commons.compress.archivers.zip.Y y, boolean z, boolean z2) throws java.io.IOException {
        this.a = z ? A20.k.p(bArr, 0, 100) : A20.k.q(bArr, 0, 100, y);
        this.c = (int) Z(bArr, 100, 8, z2);
        this.d = (int) Z(bArr, 108, 8, z2);
        this.e = (int) Z(bArr, 116, 8, z2);
        long jS = A20.k.s(bArr, 124, 12);
        this.f = jS;
        if (jS < 0) {
            throw new java.io.IOException("broken archive, entry with negative size");
        }
        this.g = Z(bArr, 136, 12, z2);
        this.h = A20.k.A(bArr);
        this.i = bArr[156];
        this.j = z ? A20.k.p(bArr, P20.a.s, 100) : A20.k.q(bArr, P20.a.s, 100, y);
        this.k = A20.k.p(bArr, A20.i.p0, 6);
        this.l = A20.k.p(bArr, A20.i.r0, 2);
        this.m = z ? A20.k.p(bArr, 265, 32) : A20.k.q(bArr, 265, 32, y);
        this.n = z ? A20.k.p(bArr, 297, 32) : A20.k.q(bArr, 297, 32, y);
        byte b = this.i;
        if (b == 51 || b == 52) {
            this.o = (int) Z(bArr, 329, 8, z2);
            this.p = (int) Z(bArr, 337, 8, z2);
        }
        int iH = h(bArr);
        if (iH == 2) {
            this.q = new java.util.ArrayList(A20.k.z(bArr, 386, 4));
            this.r = A20.k.n(bArr, 482);
            this.s = A20.k.r(bArr, 483, 12);
            return;
        }
        if (iH == 4) {
            java.lang.String strP = z ? A20.k.p(bArr, 345, 131) : A20.k.q(bArr, 345, 131, y);
            if (strP.isEmpty()) {
                return;
            }
            this.a = strP + K50.c.r + this.a;
            return;
        }
        java.lang.String strP2 = z ? A20.k.p(bArr, 345, A20.i.x0) : A20.k.q(bArr, 345, A20.i.x0, y);
        if (isDirectory() && !this.a.endsWith(K50.c.r)) {
            this.a += K50.c.r;
        }
        if (strP2.isEmpty()) {
            return;
        }
        this.a = strP2 + K50.c.r + this.a;
    }

    public void e(java.lang.String str, java.lang.String str2) throws java.lang.NumberFormatException {
        try {
            e0(str, str2);
        } catch (java.io.IOException e) {
            throw new java.lang.IllegalArgumentException("Invalid input", e);
        }
    }

    public final void e0(java.lang.String str, java.lang.String str2) throws java.io.IOException, java.lang.NumberFormatException {
        f0(str, str2, this.y);
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return g((A20.c) obj);
    }

    public void f() {
        this.y.clear();
    }

    public final void f0(java.lang.String str, java.lang.String str2, java.util.Map<java.lang.String, java.lang.String> map) throws java.io.IOException, java.lang.NumberFormatException {
        str.hashCode();
        switch (str) {
            case "SCHILY.devmajor":
                int i = java.lang.Integer.parseInt(str2);
                if (i < 0) {
                    throw new java.io.IOException("Corrupted TAR archive. Dev-Major is negative");
                }
                j0(i);
                return;
            case "SCHILY.devminor":
                int i2 = java.lang.Integer.parseInt(str2);
                if (i2 < 0) {
                    throw new java.io.IOException("Corrupted TAR archive. Dev-Minor is negative");
                }
                k0(i2);
                return;
            case "GNU.sparse.realsize":
                j(map);
                return;
            case "GNU.sparse.size":
                i(map);
                return;
            case "gid":
                m0(java.lang.Long.parseLong(str2));
                return;
            case "uid":
                z0(java.lang.Long.parseLong(str2));
                return;
            case "path":
                u0(str2);
                return;
            case "size":
                long j = java.lang.Long.parseLong(str2);
                if (j < 0) {
                    throw new java.io.IOException("Corrupted TAR archive. Entry size is negative");
                }
                w0(j);
                return;
            case "gname":
                n0(str2);
                return;
            case "mtime":
                q0((long) (java.lang.Double.parseDouble(str2) * 1000.0d));
                return;
            case "uname":
                A0(str2);
                return;
            case "SCHILY.filetype":
                if ("sparse".equals(str2)) {
                    k(map);
                    return;
                }
                return;
            case "linkpath":
                p0(str2);
                return;
            default:
                this.y.put(str, str2);
                return;
        }
    }

    public boolean g(A20.c cVar) {
        return cVar != null && getName().equals(cVar.getName());
    }

    public final void g0(java.nio.file.Path path, java.lang.String str, java.nio.file.LinkOption... linkOptionArr) throws java.io.IOException {
        if (!java.nio.file.Files.isDirectory(path, linkOptionArr)) {
            this.c = 33188;
            this.i = A20.i.Q0;
            this.a = str;
            this.f = java.nio.file.Files.size(path);
            return;
        }
        this.c = D;
        this.i = (byte) 53;
        int length = str.length();
        if (length != 0 && str.charAt(length - 1) == '/') {
            this.a = str;
            return;
        }
        this.a = str + K50.c.r;
    }

    @Override // t20.InterfaceC1576a
    public java.lang.String getName() {
        return this.a;
    }

    @Override // t20.InterfaceC1576a
    public long getSize() {
        return this.f;
    }

    public final int h(byte[] bArr) {
        if (Y20.C0465a.h(A20.i.i1, bArr, A20.i.p0, 6)) {
            return 2;
        }
        if (Y20.C0465a.h("ustar\u0000", bArr, A20.i.p0, 6)) {
            return Y20.C0465a.h(A20.i.p1, bArr, A20.i.q1, 4) ? 4 : 3;
        }
        return 0;
    }

    public final void h0(java.nio.file.Path path, java.nio.file.LinkOption... linkOptionArr) throws java.io.IOException {
        java.util.Set<java.lang.String> setSupportedFileAttributeViews = path.getFileSystem().supportedFileAttributeViews();
        if (!setSupportedFileAttributeViews.contains("posix")) {
            if (setSupportedFileAttributeViews.contains("dos")) {
                r0(((java.nio.file.attribute.DosFileAttributes) java.nio.file.Files.readAttributes(path, java.nio.file.attribute.DosFileAttributes.class, linkOptionArr)).lastModifiedTime());
                this.m = java.nio.file.Files.getOwner(path, linkOptionArr).getName();
                return;
            } else {
                r0(java.nio.file.Files.readAttributes(path, java.nio.file.attribute.BasicFileAttributes.class, linkOptionArr).lastModifiedTime());
                this.m = java.nio.file.Files.getOwner(path, linkOptionArr).getName();
                return;
            }
        }
        java.nio.file.attribute.PosixFileAttributes posixFileAttributes = (java.nio.file.attribute.PosixFileAttributes) java.nio.file.Files.readAttributes(path, java.nio.file.attribute.PosixFileAttributes.class, linkOptionArr);
        r0(posixFileAttributes.lastModifiedTime());
        this.m = posixFileAttributes.owner().getName();
        this.n = posixFileAttributes.group().getName();
        if (setSupportedFileAttributeViews.contains("unix")) {
            this.d = ((java.lang.Number) java.nio.file.Files.getAttribute(path, "unix:uid", linkOptionArr)).longValue();
            this.e = ((java.lang.Number) java.nio.file.Files.getAttribute(path, "unix:gid", linkOptionArr)).longValue();
        }
    }

    public int hashCode() {
        return getName().hashCode();
    }

    public void i(java.util.Map<java.lang.String, java.lang.String> map) {
        this.t = true;
        this.s = java.lang.Integer.parseInt(map.get("GNU.sparse.size"));
        if (map.containsKey("GNU.sparse.name")) {
            this.a = map.get("GNU.sparse.name");
        }
    }

    public void i0(long j) {
        if (j < 0) {
            throw new java.lang.IllegalArgumentException("The offset can not be smaller than 0");
        }
        this.z = j;
    }

    @Override // t20.InterfaceC1576a
    public boolean isDirectory() {
        java.nio.file.Path path = this.w;
        if (path != null) {
            return java.nio.file.Files.isDirectory(path, this.x);
        }
        if (this.i == 53) {
            return true;
        }
        return (T() || O() || !getName().endsWith(K50.c.r)) ? false : true;
    }

    public void j(java.util.Map<java.lang.String, java.lang.String> map) throws java.io.IOException {
        this.t = true;
        this.u = true;
        if (map.containsKey("GNU.sparse.name")) {
            this.a = map.get("GNU.sparse.name");
        }
        if (map.containsKey("GNU.sparse.realsize")) {
            try {
                this.s = java.lang.Integer.parseInt(map.get("GNU.sparse.realsize"));
            } catch (java.lang.NumberFormatException unused) {
                throw new java.io.IOException("Corrupted TAR archive. GNU.sparse.realsize header for " + this.a + " contains non-numeric value");
            }
        }
    }

    public void j0(int i) {
        if (i >= 0) {
            this.o = i;
            return;
        }
        throw new java.lang.IllegalArgumentException("Major device number is out of range: " + i);
    }

    public void k(java.util.Map<java.lang.String, java.lang.String> map) throws java.io.IOException {
        this.v = true;
        if (map.containsKey("SCHILY.realsize")) {
            try {
                this.s = java.lang.Long.parseLong(map.get("SCHILY.realsize"));
            } catch (java.lang.NumberFormatException unused) {
                throw new java.io.IOException("Corrupted TAR archive. SCHILY.realsize header for " + this.a + " contains non-numeric value");
            }
        }
    }

    public void k0(int i) {
        if (i >= 0) {
            this.p = i;
            return;
        }
        throw new java.lang.IllegalArgumentException("Minor device number is out of range: " + i);
    }

    public int l() {
        return this.o;
    }

    public void l0(int i) {
        m0(i);
    }

    public int m() {
        return this.p;
    }

    public void m0(long j) {
        this.e = j;
    }

    public A20.c[] n() throws java.io.IOException {
        if (this.w == null || !isDirectory()) {
            return A;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        try {
            java.nio.file.DirectoryStream<java.nio.file.Path> directoryStreamNewDirectoryStream = java.nio.file.Files.newDirectoryStream(this.w);
            try {
                java.util.Iterator<java.nio.file.Path> it = directoryStreamNewDirectoryStream.iterator();
                while (it.hasNext()) {
                    arrayList.add(new A20.c(it.next()));
                }
                directoryStreamNewDirectoryStream.close();
                return (A20.c[]) arrayList.toArray(A);
            } finally {
            }
        } catch (java.io.IOException unused) {
            return A;
        }
    }

    public void n0(java.lang.String str) {
        this.n = str;
    }

    public java.lang.String o(java.lang.String str) {
        return this.y.get(str);
    }

    public void o0(int i, int i2) {
        y0(i);
        l0(i2);
    }

    public java.util.Map<java.lang.String, java.lang.String> p() {
        return java.util.Collections.unmodifiableMap(this.y);
    }

    public void p0(java.lang.String str) {
        this.j = str;
    }

    public java.io.File q() {
        java.nio.file.Path path = this.w;
        if (path == null) {
            return null;
        }
        return path.toFile();
    }

    public void q0(long j) {
        this.g = j / 1000;
    }

    @java.lang.Deprecated
    public int r() {
        return (int) this.e;
    }

    public void r0(java.nio.file.attribute.FileTime fileTime) {
        this.g = fileTime.to(java.util.concurrent.TimeUnit.SECONDS);
    }

    public java.lang.String s() {
        return this.n;
    }

    public void s0(java.util.Date date) {
        this.g = date.getTime() / 1000;
    }

    public java.lang.String t() {
        return this.j;
    }

    public void t0(int i) {
        this.c = i;
    }

    public long u() {
        return this.e;
    }

    public void u0(java.lang.String str) {
        this.a = Y(str, this.b);
    }

    public long v() {
        return this.d;
    }

    public void v0(java.lang.String str, java.lang.String str2) {
        A0(str);
        n0(str2);
    }

    public java.util.Date w() {
        return new java.util.Date(this.g * 1000);
    }

    public void w0(long j) {
        if (j >= 0) {
            this.f = j;
            return;
        }
        throw new java.lang.IllegalArgumentException("Size is out of range: " + j);
    }

    public int x() {
        return this.c;
    }

    public void x0(java.util.List<A20.h> list) {
        this.q = list;
    }

    public java.util.List<A20.h> y() throws java.io.IOException {
        java.util.List<A20.h> list = this.q;
        if (list == null || list.isEmpty()) {
            return java.util.Collections.emptyList();
        }
        java.util.List<A20.h> list2 = (java.util.List) this.q.stream().filter(new java.util.function.Predicate() { // from class: A20.a
            @Override // java.util.function.Predicate
            public final boolean test(java.lang.Object obj) {
                return A20.c.X((A20.h) obj);
            }
        }).sorted(java.util.Comparator.comparingLong(new java.util.function.ToLongFunction() { // from class: A20.b
            @Override // java.util.function.ToLongFunction
            public final long applyAsLong(java.lang.Object obj) {
                return ((A20.h) obj).b();
            }
        })).collect(java.util.stream.Collectors.toList());
        int size = list2.size();
        int i = 0;
        while (i < size) {
            A20.h hVar = list2.get(i);
            i++;
            if (i < size && hVar.b() + hVar.a() > list2.get(i).b()) {
                throw new java.io.IOException("Corrupted TAR archive. Sparse blocks for " + getName() + " overlap each other.");
            }
            if (hVar.b() + hVar.a() < 0) {
                throw new java.io.IOException("Unreadable TAR archive. Offset and numbytes for sparse block in " + getName() + " too large.");
            }
        }
        if (!list2.isEmpty()) {
            A20.h hVar2 = list2.get(size - 1);
            if (hVar2.b() + hVar2.a() > A()) {
                throw new java.io.IOException("Corrupted TAR archive. Sparse block extends beyond real size of the entry");
            }
        }
        return list2;
    }

    public void y0(int i) {
        z0(i);
    }

    public java.nio.file.Path z() {
        return this.w;
    }

    public void z0(long j) {
        this.d = j;
    }

    public c(java.lang.String str) {
        this(str, false);
    }

    public c(java.lang.String str, boolean z) {
        this(z);
        java.lang.String strY = Y(str, z);
        boolean zEndsWith = strY.endsWith(K50.c.r);
        this.a = strY;
        this.c = zEndsWith ? D : 33188;
        this.i = zEndsWith ? (byte) 53 : A20.i.Q0;
        this.g = java.lang.System.currentTimeMillis() / 1000;
        this.m = "";
    }

    public c(java.lang.String str, byte b) {
        this(str, b, false);
    }

    public c(java.lang.String str, byte b, boolean z) {
        this(str, z);
        this.i = b;
        if (b == 76) {
            this.k = A20.i.i1;
            this.l = A20.i.j1;
        }
    }

    public c(java.io.File file) {
        this(file, file.getPath());
    }

    public c(java.nio.file.Path path) throws java.io.IOException {
        this(path, path.toString(), new java.nio.file.LinkOption[0]);
    }

    public c(java.io.File file, java.lang.String str) {
        this.a = "";
        this.j = "";
        this.k = "ustar\u0000";
        this.l = A20.i.h1;
        this.n = "";
        this.y = new java.util.HashMap();
        this.z = -1L;
        java.lang.String strY = Y(str, false);
        java.nio.file.Path path = file.toPath();
        this.w = path;
        this.x = Y20.r.c;
        try {
            g0(path, strY, new java.nio.file.LinkOption[0]);
        } catch (java.io.IOException unused) {
            if (!file.isDirectory()) {
                this.f = file.length();
            }
        }
        this.m = "";
        try {
            h0(this.w, new java.nio.file.LinkOption[0]);
        } catch (java.io.IOException unused2) {
            this.g = file.lastModified() / 1000;
        }
        this.b = false;
    }

    public c(java.nio.file.Path path, java.lang.String str, java.nio.file.LinkOption... linkOptionArr) throws java.io.IOException {
        this.a = "";
        this.j = "";
        this.k = "ustar\u0000";
        this.l = A20.i.h1;
        this.n = "";
        this.y = new java.util.HashMap();
        this.z = -1L;
        java.lang.String strY = Y(str, false);
        this.w = path;
        this.x = linkOptionArr == null ? Y20.r.c : linkOptionArr;
        g0(path, strY, linkOptionArr);
        this.m = "";
        h0(path, new java.nio.file.LinkOption[0]);
        this.b = false;
    }

    public c(byte[] bArr) {
        this(false);
        a0(bArr);
    }

    public c(byte[] bArr, org.apache.commons.compress.archivers.zip.Y y) throws java.io.IOException {
        this(bArr, y, false);
    }

    public c(byte[] bArr, org.apache.commons.compress.archivers.zip.Y y, boolean z) throws java.io.IOException {
        this(false);
        c0(bArr, y, false, z);
    }

    public c(byte[] bArr, org.apache.commons.compress.archivers.zip.Y y, boolean z, long j) throws java.io.IOException {
        this(bArr, y, z);
        i0(j);
    }
}
