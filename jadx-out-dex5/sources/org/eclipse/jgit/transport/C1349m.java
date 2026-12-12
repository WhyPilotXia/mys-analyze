package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.m, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1349m extends org.eclipse.jgit.transport.AbstractC1334h {
    public final org.eclipse.jgit.transport.AbstractC1365r1 e;
    public java.io.InputStream f;
    public final java.util.Map<e60.M, java.lang.String> g = new java.util.HashMap();
    public java.lang.String h;
    public U50.C0427z0 i;

    public C1349m(org.eclipse.jgit.transport.AbstractC1365r1 abstractC1365r1, java.io.InputStream inputStream) throws H50.T {
        this.e = abstractC1365r1;
        this.f = new java.io.BufferedInputStream(inputStream);
        try {
            if (r() != 2) {
                throw new H50.T(abstractC1365r1.b, P50.a.d().X7);
            }
            j();
        } catch (H50.T e) {
            close();
            throw e;
        } catch (java.io.IOException e2) {
            e = e2;
            close();
            throw new H50.T(this.e.b, e.getMessage(), e);
        } catch (java.lang.RuntimeException e3) {
            e = e3;
            close();
            throw new H50.T(this.e.b, e.getMessage(), e);
        }
    }

    @Override // org.eclipse.jgit.transport.B
    public boolean I1() {
        return false;
    }

    @Override // org.eclipse.jgit.transport.B
    public void X0(java.lang.String str) {
        this.h = str;
    }

    @Override // org.eclipse.jgit.transport.AbstractC1331g, org.eclipse.jgit.transport.InterfaceC1361q, java.lang.AutoCloseable
    public void close() {
        java.io.InputStream inputStream = this.f;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (java.io.IOException unused) {
            } catch (java.lang.Throwable th) {
                this.f = null;
                throw th;
            }
            this.f = null;
        }
    }

    @Override // org.eclipse.jgit.transport.B
    public java.util.Collection<U50.C0427z0> d1() {
        U50.C0427z0 c0427z0 = this.i;
        return c0427z0 != null ? java.util.Collections.singleton(c0427z0) : java.util.Collections.emptyList();
    }

    @Override // org.eclipse.jgit.transport.AbstractC1334h
    public void f(e60.Y y, java.util.Collection<e60.InterfaceC0783b0> collection, java.util.Set<e60.M> set) throws H50.T {
        s();
        java.lang.Throwable th = null;
        try {
            e60.T tK1 = this.e.a.k1();
            try {
                org.eclipse.jgit.transport.AbstractC1314a0 abstractC1314a0X = tK1.x(this.f);
                abstractC1314a0X.j0(true);
                abstractC1314a0X.s0(this.e.B());
                abstractC1314a0X.o0(this.h);
                this.i = abstractC1314a0X.T(e60.J.b);
                tK1.flush();
                tK1.close();
            } catch (java.lang.Throwable th2) {
                if (tK1 != null) {
                    tK1.close();
                }
                throw th2;
            }
        } catch (java.lang.Throwable th3) {
            if (0 == 0) {
                throw th3;
            }
            if (null == th3) {
                throw null;
            }
            try {
                th.addSuppressed(th3);
            } catch (java.io.IOException e) {
                e = e;
                close();
                throw new H50.T(this.e.b, e.getMessage(), e);
            } catch (java.lang.RuntimeException e2) {
                e = e2;
                close();
                throw new H50.T(this.e.b, e.getMessage(), e);
            }
        }
    }

    public final H50.F g(java.lang.String str) {
        return new H50.F(this.e.b, java.text.MessageFormat.format(P50.a.d().y3, str));
    }

    public final void j() throws java.io.IOException {
        byte[] bArr = new byte[1024];
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        while (true) {
            java.lang.String strO = o(bArr);
            if (strO.length() == 0) {
                a(linkedHashMap);
                return;
            } else if (strO.charAt(0) == '-') {
                this.g.put(e60.M.J0(strO.substring(1, 41)), strO.length() > 42 ? strO.substring(42) : null);
            } else {
                java.lang.String strSubstring = strO.substring(41, strO.length());
                if (((e60.InterfaceC0783b0) linkedHashMap.put(strSubstring, new e60.O.c(e60.InterfaceC0783b0.a.NETWORK, strSubstring, e60.M.J0(strO.substring(0, 40))))) != null) {
                    throw g(strSubstring);
                }
            }
        }
    }

    public final java.lang.String o(byte[] bArr) throws java.io.IOException {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        boolean z = false;
        while (!z) {
            this.f.mark(bArr.length);
            int i = this.f.read(bArr);
            if (i < 0) {
                throw new java.io.EOFException(P50.a.d().Ra);
            }
            int i2 = 0;
            while (i2 < i && bArr[i2] != 10) {
                i2++;
            }
            this.f.reset();
            v60.A.k(this.f, i2);
            if (i2 < i && bArr[i2] == 10) {
                v60.A.k(this.f, 1L);
                z = true;
            }
            sb.append(v60.O.g(java.nio.charset.StandardCharsets.UTF_8, bArr, 0, i2));
        }
        return sb.toString();
    }

    public final int r() throws java.io.IOException {
        if (org.eclipse.jgit.transport.InterfaceC1371t1.C4.equals(o(new byte[1024]))) {
            return 2;
        }
        throw new H50.T(this.e.b, P50.a.d().X7);
    }

    public final void s() throws H50.T {
        if (this.g.isEmpty()) {
            return;
        }
        java.lang.Throwable th = null;
        try {
            m60.O o = new m60.O(this.e.a);
            try {
                m60.H hX2 = o.x2("PREREQ");
                m60.H hX22 = o.x2("SEEN");
                java.util.HashMap map = new java.util.HashMap();
                java.util.ArrayList<m60.J> arrayList = new java.util.ArrayList();
                for (java.util.Map.Entry<e60.M, java.lang.String> entry : this.g.entrySet()) {
                    e60.M key = entry.getKey();
                    try {
                        try {
                            m60.F fD2 = o.D2(key);
                            if (!fD2.W0(hX2)) {
                                fD2.Q0(hX2);
                                arrayList.add(fD2);
                            }
                        } catch (java.io.IOException e) {
                            throw new H50.T(this.e.b, java.text.MessageFormat.format(P50.a.d().P0, key.Q()), e);
                        }
                    } catch (H50.C0260v unused) {
                        map.put(key, entry.getValue());
                    }
                }
                if (!map.isEmpty()) {
                    throw new H50.C0259u(this.e.b, map);
                }
                try {
                    java.util.Iterator<e60.InterfaceC0783b0> it = this.e.a.m0().n().iterator();
                    while (it.hasNext()) {
                        try {
                            o.v2(o.D2(it.next().a()));
                        } catch (java.io.IOException unused2) {
                        }
                    }
                    int size = arrayList.size();
                    while (true) {
                        try {
                            m60.F fY2 = o.y2();
                            if (fY2 == null) {
                                break;
                            }
                            if (fY2.W0(hX2)) {
                                fY2.Q0(hX22);
                                size--;
                                if (size == 0) {
                                    break;
                                }
                            }
                        } catch (java.io.IOException e2) {
                            throw new H50.T(this.e.b, P50.a.d().T0, e2);
                        }
                    }
                    if (size <= 0) {
                        o.close();
                        return;
                    }
                    for (m60.J j : arrayList) {
                        if (!j.W0(hX22)) {
                            map.put(j, this.g.get(j));
                        }
                    }
                    throw new H50.C0259u(this.e.b, map);
                } catch (java.io.IOException e3) {
                    throw new H50.T(this.e.b, e3.getMessage(), e3);
                }
            } catch (java.lang.Throwable th2) {
                o.close();
                throw th2;
            }
        } catch (java.lang.Throwable th3) {
            if (0 == 0) {
                throw th3;
            }
            if (null == th3) {
                throw null;
            }
            th.addSuppressed(th3);
        }
    }
}
