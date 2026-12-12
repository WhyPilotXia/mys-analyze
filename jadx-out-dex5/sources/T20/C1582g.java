package t20;

/* renamed from: t20.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1582g implements t20.InterfaceC1583h {
    public static final int e = 512;
    public static final int f = 32;
    public static final int g = 12;
    public static final t20.C1582g h = new t20.C1582g();
    public static final java.lang.String i = "ar";
    public static final java.lang.String j = "arj";
    public static final java.lang.String k = "cpio";
    public static final java.lang.String l = "dump";
    public static final java.lang.String m = "jar";
    public static final java.lang.String n = "tar";
    public static final java.lang.String o = "zip";
    public static final java.lang.String p = "7z";
    public final java.lang.String a;
    public volatile java.lang.String b;
    public java.util.SortedMap<java.lang.String, t20.InterfaceC1583h> c;
    public java.util.SortedMap<java.lang.String, t20.InterfaceC1583h> d;

    public C1582g() {
        this(null);
    }

    public static java.lang.String j(java.io.InputStream inputStream) throws java.lang.Throwable {
        A20.d dVar;
        java.lang.Throwable th;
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
            if (org.apache.commons.compress.archivers.zip.U.m0(bArr, iH)) {
                return o;
            }
            if (y20.C1876b.m0(bArr, iH)) {
                return m;
            }
            if (u20.C1610b.X(bArr, iH)) {
                return i;
            }
            if (w20.b.w(bArr, iH)) {
                return k;
            }
            if (v20.C1643b.w(bArr, iH)) {
                return j;
            }
            if (z20.C1923p.k0(bArr, iH)) {
                return p;
            }
            byte[] bArr2 = new byte[32];
            inputStream.mark(32);
            try {
                int iH2 = Y20.r.h(inputStream, bArr2);
                inputStream.reset();
                if (org.apache.commons.compress.archivers.dump.f.B(bArr2, iH2)) {
                    return l;
                }
                byte[] bArr3 = new byte[512];
                inputStream.mark(512);
                try {
                    int iH3 = Y20.r.h(inputStream, bArr3);
                    inputStream.reset();
                    if (A20.d.a0(bArr3, iH3)) {
                        return n;
                    }
                    if (iH3 >= 512) {
                        A20.d dVar2 = null;
                        try {
                            dVar = new A20.d(new java.io.ByteArrayInputStream(bArr3));
                            try {
                                if (dVar.B().G()) {
                                    Y20.r.a(dVar);
                                    return n;
                                }
                                Y20.r.a(dVar);
                            } catch (java.lang.Exception unused) {
                                dVar2 = dVar;
                                Y20.r.a(dVar2);
                                throw new t20.C1577b("No Archiver found for the stream signature");
                            } catch (java.lang.Throwable th2) {
                                th = th2;
                                Y20.r.a(dVar);
                                throw th;
                            }
                        } catch (java.lang.Exception unused2) {
                        } catch (java.lang.Throwable th3) {
                            dVar = null;
                            th = th3;
                        }
                    }
                    throw new t20.C1577b("No Archiver found for the stream signature");
                } catch (java.io.IOException e2) {
                    throw new t20.C1577b("IOException while reading tar signature", e2);
                }
            } catch (java.io.IOException e3) {
                throw new t20.C1577b("IOException while reading dump signature", e3);
            }
        } catch (java.io.IOException e4) {
            throw new t20.C1577b("IOException while reading signature.", e4);
        }
    }

    public static java.util.ArrayList<t20.InterfaceC1583h> k() {
        return Y20.u.b(t());
    }

    public static java.util.SortedMap<java.lang.String, t20.InterfaceC1583h> l() {
        return (java.util.SortedMap) java.security.AccessController.doPrivileged(new java.security.PrivilegedAction() { // from class: t20.f
            @Override // java.security.PrivilegedAction
            public final java.lang.Object run() {
                return t20.C1582g.q();
            }
        });
    }

    public static java.util.SortedMap<java.lang.String, t20.InterfaceC1583h> m() {
        return (java.util.SortedMap) java.security.AccessController.doPrivileged(new java.security.PrivilegedAction() { // from class: t20.e
            @Override // java.security.PrivilegedAction
            public final java.lang.Object run() {
                return t20.C1582g.r();
            }
        });
    }

    public static /* synthetic */ java.util.SortedMap q() {
        java.util.TreeMap treeMap = new java.util.TreeMap();
        t20.C1582g c1582g = h;
        s(c1582g.d(), c1582g, treeMap);
        java.util.Iterator<t20.InterfaceC1583h> it = k().iterator();
        while (it.hasNext()) {
            t20.InterfaceC1583h next = it.next();
            s(next.d(), next, treeMap);
        }
        return treeMap;
    }

    public static /* synthetic */ java.util.SortedMap r() {
        java.util.TreeMap treeMap = new java.util.TreeMap();
        t20.C1582g c1582g = h;
        s(c1582g.b(), c1582g, treeMap);
        java.util.Iterator<t20.InterfaceC1583h> it = k().iterator();
        while (it.hasNext()) {
            t20.InterfaceC1583h next = it.next();
            s(next.b(), next, treeMap);
        }
        return treeMap;
    }

    public static void s(java.util.Set<java.lang.String> set, t20.InterfaceC1583h interfaceC1583h, java.util.TreeMap<java.lang.String, t20.InterfaceC1583h> treeMap) {
        java.util.Iterator<java.lang.String> it = set.iterator();
        while (it.hasNext()) {
            treeMap.put(v(it.next()), interfaceC1583h);
        }
    }

    public static java.util.Iterator<t20.InterfaceC1583h> t() {
        return new Y20.y(t20.InterfaceC1583h.class);
    }

    public static java.lang.String v(java.lang.String str) {
        return str.toUpperCase(java.util.Locale.ROOT);
    }

    @Override // t20.InterfaceC1583h
    public t20.AbstractC1579d a(java.lang.String str, java.io.OutputStream outputStream, java.lang.String str2) throws t20.C1577b {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Archivername must not be null.");
        }
        if (outputStream == null) {
            throw new java.lang.IllegalArgumentException("OutputStream must not be null.");
        }
        if (i.equalsIgnoreCase(str)) {
            return new u20.C1611c(outputStream);
        }
        if (o.equalsIgnoreCase(str)) {
            org.apache.commons.compress.archivers.zip.V v = new org.apache.commons.compress.archivers.zip.V(outputStream);
            if (str2 != null) {
                v.m1(str2);
            }
            return v;
        }
        if (n.equalsIgnoreCase(str)) {
            return str2 != null ? new A20.e(outputStream, str2) : new A20.e(outputStream);
        }
        if (m.equalsIgnoreCase(str)) {
            return str2 != null ? new y20.C1877c(outputStream, str2) : new y20.C1877c(outputStream);
        }
        if (k.equalsIgnoreCase(str)) {
            return str2 != null ? new w20.c(outputStream, str2) : new w20.c(outputStream);
        }
        if (p.equalsIgnoreCase(str)) {
            throw new t20.C1586k(p);
        }
        t20.InterfaceC1583h interfaceC1583h = o().get(v(str));
        if (interfaceC1583h != null) {
            return interfaceC1583h.a(str, outputStream, str2);
        }
        throw new t20.C1577b("Archiver: " + str + " not found.");
    }

    @Override // t20.InterfaceC1583h
    public java.util.Set<java.lang.String> b() {
        return Y20.z.a(i, o, n, m, k, p);
    }

    @Override // t20.InterfaceC1583h
    public t20.AbstractC1578c c(java.lang.String str, java.io.InputStream inputStream, java.lang.String str2) throws t20.C1577b {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Archivername must not be null.");
        }
        if (inputStream == null) {
            throw new java.lang.IllegalArgumentException("InputStream must not be null.");
        }
        if (i.equalsIgnoreCase(str)) {
            return new u20.C1610b(inputStream);
        }
        if (j.equalsIgnoreCase(str)) {
            return str2 != null ? new v20.C1643b(inputStream, str2) : new v20.C1643b(inputStream);
        }
        if (o.equalsIgnoreCase(str)) {
            return str2 != null ? new org.apache.commons.compress.archivers.zip.U(inputStream, str2) : new org.apache.commons.compress.archivers.zip.U(inputStream);
        }
        if (n.equalsIgnoreCase(str)) {
            return str2 != null ? new A20.d(inputStream, str2) : new A20.d(inputStream);
        }
        if (m.equalsIgnoreCase(str)) {
            return str2 != null ? new y20.C1876b(inputStream, str2) : new y20.C1876b(inputStream);
        }
        if (k.equalsIgnoreCase(str)) {
            return str2 != null ? new w20.b(inputStream, str2) : new w20.b(inputStream);
        }
        if (l.equalsIgnoreCase(str)) {
            return str2 != null ? new org.apache.commons.compress.archivers.dump.f(inputStream, str2) : new org.apache.commons.compress.archivers.dump.f(inputStream);
        }
        if (p.equalsIgnoreCase(str)) {
            throw new t20.C1586k(p);
        }
        t20.InterfaceC1583h interfaceC1583h = n().get(v(str));
        if (interfaceC1583h != null) {
            return interfaceC1583h.c(str, inputStream, str2);
        }
        throw new t20.C1577b("Archiver: " + str + " not found.");
    }

    @Override // t20.InterfaceC1583h
    public java.util.Set<java.lang.String> d() {
        return Y20.z.a(i, j, o, n, m, k, l, p);
    }

    public t20.AbstractC1578c g(java.io.InputStream inputStream) throws t20.C1577b {
        return h(j(inputStream), inputStream);
    }

    public t20.AbstractC1578c h(java.lang.String str, java.io.InputStream inputStream) throws t20.C1577b {
        return c(str, inputStream, this.b);
    }

    public t20.AbstractC1579d i(java.lang.String str, java.io.OutputStream outputStream) throws t20.C1577b {
        return a(str, outputStream, this.b);
    }

    public java.util.SortedMap<java.lang.String, t20.InterfaceC1583h> n() {
        if (this.c == null) {
            this.c = java.util.Collections.unmodifiableSortedMap(l());
        }
        return this.c;
    }

    public java.util.SortedMap<java.lang.String, t20.InterfaceC1583h> o() {
        if (this.d == null) {
            this.d = java.util.Collections.unmodifiableSortedMap(m());
        }
        return this.d;
    }

    public java.lang.String p() {
        return this.b;
    }

    @java.lang.Deprecated
    public void u(java.lang.String str) {
        if (this.a != null) {
            throw new java.lang.IllegalStateException("Cannot overide encoding set by the constructor");
        }
        this.b = str;
    }

    public C1582g(java.lang.String str) {
        this.a = str;
        this.b = str;
    }
}
