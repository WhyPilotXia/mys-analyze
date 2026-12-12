package C20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f implements C20.g {
    public static final java.lang.String g = "br";
    public static final java.lang.String h = "bzip2";
    public static final java.lang.String i = "gz";
    public static final java.lang.String j = "pack200";
    public static final java.lang.String k = "xz";
    public static final java.lang.String l = "lzma";
    public static final java.lang.String m = "snappy-framed";
    public static final java.lang.String n = "snappy-raw";
    public static final java.lang.String o = "z";
    public static final java.lang.String p = "deflate";
    public static final java.lang.String q = "deflate64";
    public static final java.lang.String r = "lz4-block";
    public static final java.lang.String s = "lz4-framed";
    public static final java.lang.String t = "zstd";
    public final java.lang.Boolean a;
    public java.util.SortedMap<java.lang.String, C20.g> b;
    public java.util.SortedMap<java.lang.String, C20.g> c;
    public volatile boolean d;
    public final int e;
    public static final C20.f f = new C20.f();
    public static final java.lang.String u = L("Google Brotli Dec", "https://github.com/google/brotli/");
    public static final java.lang.String v = L("XZ for Java", "https://tukaani.org/xz/java.html");
    public static final java.lang.String w = L("Zstd JNI", "https://github.com/luben/zstd-jni");

    public f() {
        this.a = null;
        this.e = -1;
    }

    public static java.lang.String A() {
        return m;
    }

    public static java.lang.String B() {
        return n;
    }

    public static java.lang.String C() {
        return k;
    }

    public static java.lang.String D() {
        return o;
    }

    public static java.lang.String E() {
        return t;
    }

    public static /* synthetic */ java.util.SortedMap F() {
        java.util.TreeMap treeMap = new java.util.TreeMap();
        C20.f fVar = f;
        H(fVar.d(), fVar, treeMap);
        java.util.Iterator<C20.g> it = l().iterator();
        while (it.hasNext()) {
            C20.g next = it.next();
            H(next.d(), next, treeMap);
        }
        return treeMap;
    }

    public static /* synthetic */ java.util.SortedMap G() {
        java.util.TreeMap treeMap = new java.util.TreeMap();
        C20.f fVar = f;
        H(fVar.c(), fVar, treeMap);
        java.util.Iterator<C20.g> it = l().iterator();
        while (it.hasNext()) {
            C20.g next = it.next();
            H(next.c(), next, treeMap);
        }
        return treeMap;
    }

    public static void H(java.util.Set<java.lang.String> set, C20.g gVar, java.util.TreeMap<java.lang.String, C20.g> treeMap) {
        java.util.Iterator<java.lang.String> it = set.iterator();
        while (it.hasNext()) {
            treeMap.put(K(it.next()), gVar);
        }
    }

    public static java.util.Iterator<C20.g> I() {
        return new Y20.y(C20.g.class);
    }

    public static java.lang.String K(java.lang.String str) {
        return str.toUpperCase(java.util.Locale.ROOT);
    }

    public static java.lang.String L(java.lang.String str, java.lang.String str2) {
        return " In addition to Apache Commons Compress you need the " + str + " library - see " + str2;
    }

    public static java.lang.String i(java.io.InputStream inputStream) throws C20.a, java.io.IOException {
        if (inputStream == null) {
            throw new java.lang.IllegalArgumentException("Stream must not be null.");
        }
        if (!inputStream.markSupported()) {
            throw new java.lang.IllegalArgumentException("Mark is not supported.");
        }
        byte[] bArr = new byte[12];
        inputStream.mark(12);
        try {
            int iH = Y20.r.h(inputStream, bArr);
            inputStream.reset();
            if (E20.a.a0(bArr, iH)) {
                return h;
            }
            if (H20.a.o(bArr, iH)) {
                return i;
            }
            if (M20.b.g(bArr, iH)) {
                return j;
            }
            if (N20.b.j(bArr, iH)) {
                return m;
            }
            if (P20.a.F0(bArr, iH)) {
                return o;
            }
            if (F20.a.g(bArr, iH)) {
                return p;
            }
            if (O20.c.g(bArr, iH)) {
                return k;
            }
            if (K20.c.g(bArr, iH)) {
                return l;
            }
            if (I20.e.s(bArr, iH)) {
                return s;
            }
            if (Q20.c.d(bArr, iH)) {
                return t;
            }
            throw new C20.a("No Compressor found for the stream signature.");
        } catch (java.io.IOException e) {
            throw new C20.a("IOException while reading signature.", e);
        }
    }

    public static java.util.SortedMap<java.lang.String, C20.g> j() {
        return (java.util.SortedMap) java.security.AccessController.doPrivileged(new java.security.PrivilegedAction() { // from class: C20.e
            @Override // java.security.PrivilegedAction
            public final java.lang.Object run() {
                return C20.f.F();
            }
        });
    }

    public static java.util.SortedMap<java.lang.String, C20.g> k() {
        return (java.util.SortedMap) java.security.AccessController.doPrivileged(new java.security.PrivilegedAction() { // from class: C20.d
            @Override // java.security.PrivilegedAction
            public final java.lang.Object run() {
                return C20.f.G();
            }
        });
    }

    public static java.util.ArrayList<C20.g> l() {
        return Y20.u.b(I());
    }

    public static java.lang.String m() {
        return g;
    }

    public static java.lang.String n() {
        return h;
    }

    public static java.lang.String s() {
        return p;
    }

    public static java.lang.String t() {
        return q;
    }

    public static java.lang.String u() {
        return i;
    }

    public static java.lang.String v() {
        return r;
    }

    public static java.lang.String w() {
        return s;
    }

    public static java.lang.String x() {
        return l;
    }

    public static java.lang.String y() {
        return j;
    }

    public static C20.f z() {
        return f;
    }

    @java.lang.Deprecated
    public void J(boolean z) {
        if (this.a != null) {
            throw new java.lang.IllegalStateException("Cannot override the setting defined by the constructor");
        }
        this.d = z;
    }

    @Override // C20.g
    public C20.b a(java.lang.String str, java.io.InputStream inputStream, boolean z) throws C20.a {
        if (str == null || inputStream == null) {
            throw new java.lang.IllegalArgumentException("Compressor name and stream must not be null.");
        }
        try {
            if (i.equalsIgnoreCase(str)) {
                return new H20.a(inputStream, z);
            }
            if (h.equalsIgnoreCase(str)) {
                return new E20.a(inputStream, z);
            }
            if (g.equalsIgnoreCase(str)) {
                if (D20.b.c()) {
                    return new D20.a(inputStream);
                }
                throw new C20.a("Brotli compression is not available." + u);
            }
            if (k.equalsIgnoreCase(str)) {
                if (O20.c.f()) {
                    return new O20.a(inputStream, z, this.e);
                }
                throw new C20.a("XZ compression is not available." + v);
            }
            if (t.equalsIgnoreCase(str)) {
                if (Q20.c.c()) {
                    return new Q20.a(inputStream);
                }
                throw new C20.a("Zstandard compression is not available." + w);
            }
            if (l.equalsIgnoreCase(str)) {
                if (K20.c.f()) {
                    return new K20.a(inputStream, this.e);
                }
                throw new C20.a("LZMA compression is not available" + v);
            }
            if (j.equalsIgnoreCase(str)) {
                return new M20.b(inputStream);
            }
            if (n.equalsIgnoreCase(str)) {
                return new N20.f(inputStream);
            }
            if (m.equalsIgnoreCase(str)) {
                return new N20.b(inputStream);
            }
            if (o.equalsIgnoreCase(str)) {
                return new P20.a(inputStream, this.e);
            }
            if (p.equalsIgnoreCase(str)) {
                return new F20.a(inputStream);
            }
            if (q.equalsIgnoreCase(str)) {
                return new G20.a(inputStream);
            }
            if (r.equalsIgnoreCase(str)) {
                return new I20.a(inputStream);
            }
            if (s.equalsIgnoreCase(str)) {
                return new I20.e(inputStream, z);
            }
            C20.g gVar = o().get(K(str));
            if (gVar != null) {
                return gVar.a(str, inputStream, z);
            }
            throw new C20.a("Compressor: " + str + " not found.");
        } catch (java.io.IOException e) {
            throw new C20.a("Could not create CompressorInputStream.", e);
        }
    }

    @Override // C20.g
    public C20.c b(java.lang.String str, java.io.OutputStream outputStream) throws C20.a {
        if (str == null || outputStream == null) {
            throw new java.lang.IllegalArgumentException("Compressor name and stream must not be null.");
        }
        try {
            if (i.equalsIgnoreCase(str)) {
                return new H20.b(outputStream);
            }
            if (h.equalsIgnoreCase(str)) {
                return new E20.b(outputStream);
            }
            if (k.equalsIgnoreCase(str)) {
                return new O20.b(outputStream);
            }
            if (j.equalsIgnoreCase(str)) {
                return new M20.c(outputStream);
            }
            if (l.equalsIgnoreCase(str)) {
                return new K20.b(outputStream);
            }
            if (p.equalsIgnoreCase(str)) {
                return new F20.b(outputStream);
            }
            if (m.equalsIgnoreCase(str)) {
                return new N20.c(outputStream);
            }
            if (r.equalsIgnoreCase(str)) {
                return new I20.c(outputStream);
            }
            if (s.equalsIgnoreCase(str)) {
                return new I20.f(outputStream);
            }
            if (t.equalsIgnoreCase(str)) {
                return new Q20.b(outputStream);
            }
            C20.g gVar = p().get(K(str));
            if (gVar != null) {
                return gVar.b(str, outputStream);
            }
            throw new C20.a("Compressor: " + str + " not found.");
        } catch (java.io.IOException e) {
            throw new C20.a("Could not create CompressorOutputStream", e);
        }
    }

    @Override // C20.g
    public java.util.Set<java.lang.String> c() {
        return Y20.z.a(i, h, k, l, j, p, m, r, s, t);
    }

    @Override // C20.g
    public java.util.Set<java.lang.String> d() {
        return Y20.z.a(i, g, h, k, l, j, p, n, m, o, r, s, t, q);
    }

    public C20.b g(java.io.InputStream inputStream) throws C20.a {
        return h(i(inputStream), inputStream);
    }

    public C20.b h(java.lang.String str, java.io.InputStream inputStream) throws C20.a {
        return a(str, inputStream, this.d);
    }

    public java.util.SortedMap<java.lang.String, C20.g> o() {
        if (this.b == null) {
            this.b = java.util.Collections.unmodifiableSortedMap(j());
        }
        return this.b;
    }

    public java.util.SortedMap<java.lang.String, C20.g> p() {
        if (this.c == null) {
            this.c = java.util.Collections.unmodifiableSortedMap(k());
        }
        return this.c;
    }

    public boolean q() {
        return this.d;
    }

    public java.lang.Boolean r() {
        return this.a;
    }

    public f(boolean z, int i2) {
        this.a = java.lang.Boolean.valueOf(z);
        this.d = z;
        this.e = i2;
    }

    public f(boolean z) {
        this(z, -1);
    }
}
