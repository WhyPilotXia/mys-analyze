package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.i, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1337i extends org.eclipse.jgit.transport.AbstractC1331g {
    public static final java.lang.String s = "symref=";
    public final e60.n0 e;
    public final org.eclipse.jgit.transport.G1 f;
    public final org.eclipse.jgit.transport.AbstractC1365r1 g;
    public w60.w h;
    public w60.x i;
    public w60.h j;
    public java.io.InputStream k;
    public java.io.OutputStream l;
    public org.eclipse.jgit.transport.C1323d0 m;
    public org.eclipse.jgit.transport.C1326e0 n;
    public boolean o;
    public boolean p;
    public final java.util.Set<java.lang.String> q = new java.util.HashSet();
    public final java.util.Set<e60.M> r = new java.util.HashSet();

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC1337i(org.eclipse.jgit.transport.InterfaceC1317b0 interfaceC1317b0) {
        org.eclipse.jgit.transport.AbstractC1365r1 abstractC1365r1 = (org.eclipse.jgit.transport.AbstractC1365r1) interfaceC1317b0;
        this.g = abstractC1365r1;
        this.e = abstractC1365r1.a;
        this.f = abstractC1365r1.b;
    }

    public static void P(java.util.Map<java.lang.String, e60.InterfaceC0783b0> map, java.util.Map<java.lang.String, java.lang.String> map2) {
        boolean z;
        e60.InterfaceC0783b0 interfaceC0783b0;
        for (boolean z2 = !map.isEmpty(); !map2.isEmpty() && z2; z2 = z) {
            java.util.Iterator<java.util.Map.Entry<java.lang.String, java.lang.String>> it = map2.entrySet().iterator();
            z = false;
            while (it.hasNext()) {
                java.util.Map.Entry<java.lang.String, java.lang.String> next = it.next();
                if (!map2.containsKey(next.getValue()) && (interfaceC0783b0 = map.get(next.getValue())) != null) {
                    map.put(next.getKey(), new e60.w0(next.getKey(), interfaceC0783b0));
                    it.remove();
                    z = true;
                }
            }
        }
    }

    private H50.F g(java.lang.String str) {
        return new H50.F(this.f, java.text.MessageFormat.format(P50.a.d().y3, str));
    }

    public static java.util.Map<java.lang.String, java.lang.String> o(java.util.Collection<java.lang.String> collection) {
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        for (java.lang.String str : collection) {
            if (str.startsWith(s)) {
                java.lang.String[] strArrSplit = str.substring(7).split(":", 2);
                if (strArrSplit.length == 2) {
                    linkedHashMap.put(strArrSplit[0], strArrSplit[1]);
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x010a, code lost:
    
        throw s(r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B() throws java.io.IOException {
        int iIndexOf;
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        while (true) {
            try {
                java.lang.String strJ = this.m.j();
                if (org.eclipse.jgit.transport.C1323d0.g(strJ)) {
                    P(linkedHashMap, o(this.q));
                    a(linkedHashMap);
                    return;
                }
                if (strJ.startsWith("ERR ")) {
                    throw new H50.G(this.f, strJ.substring(4));
                }
                if (linkedHashMap.isEmpty() && (iIndexOf = strJ.indexOf(0)) >= 0) {
                    this.q.addAll(java.util.Arrays.asList(strJ.substring(iIndexOf + 1).split(org.eclipse.jgit.transport.M.c)));
                    strJ = strJ.substring(0, iIndexOf);
                }
                if (strJ.length() < 41 || strJ.charAt(40) != ' ') {
                    break;
                }
                java.lang.String strSubstring = strJ.substring(41, strJ.length());
                if (!linkedHashMap.isEmpty() || !strSubstring.equals("capabilities^{}")) {
                    try {
                        e60.M mJ0 = e60.M.J0(strJ.substring(0, 40));
                        if (strSubstring.equals(".have")) {
                            this.r.add(mJ0);
                        } else if (strSubstring.endsWith("^{}")) {
                            java.lang.String strSubstring2 = strSubstring.substring(0, strSubstring.length() - 3);
                            e60.InterfaceC0783b0 interfaceC0783b0 = (e60.InterfaceC0783b0) linkedHashMap.get(strSubstring2);
                            if (interfaceC0783b0 == null) {
                                throw new H50.F(this.f, java.text.MessageFormat.format(P50.a.d().g, strSubstring2, strSubstring2));
                            }
                            if (interfaceC0783b0.d() != null) {
                                throw g(java.lang.String.valueOf(strSubstring2) + "^{}");
                            }
                            linkedHashMap.put(strSubstring2, new e60.O.b(e60.InterfaceC0783b0.a.NETWORK, strSubstring2, interfaceC0783b0.a(), mJ0));
                        } else if (((e60.InterfaceC0783b0) linkedHashMap.put(strSubstring, new e60.O.a(e60.InterfaceC0783b0.a.NETWORK, strSubstring, mJ0))) != null) {
                            throw g(strSubstring);
                        }
                    } catch (H50.C0256q e) {
                        H50.F fS = s(strJ);
                        fS.initCause(e);
                        throw fS;
                    }
                }
            } catch (java.io.EOFException e2) {
                if (!linkedHashMap.isEmpty()) {
                    throw e2;
                }
                throw x();
            }
        }
    }

    public boolean Q(java.lang.StringBuilder sb, java.lang.String str) {
        if (!w(str)) {
            return false;
        }
        sb.append(' ');
        sb.append(str);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.eclipse.jgit.transport.AbstractC1331g, org.eclipse.jgit.transport.InterfaceC1361q, java.lang.AutoCloseable
    public void close() {
        if (this.l != null) {
            try {
                if (this.o) {
                    this.o = false;
                    this.n.a();
                }
                this.l.close();
            } catch (java.io.IOException unused) {
            } catch (java.lang.Throwable th) {
                this.l = null;
                this.n = null;
                throw th;
            }
            this.l = null;
            this.n = null;
        }
        java.io.InputStream inputStream = this.k;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (java.io.IOException unused2) {
            } catch (java.lang.Throwable th2) {
                this.k = null;
                this.m = null;
                throw th2;
            }
            this.k = null;
            this.m = null;
        }
        w60.h hVar = this.j;
        if (hVar != null) {
            try {
                hVar.c();
            } finally {
                this.j = null;
                this.h = null;
                this.i = null;
            }
        }
    }

    public void f(java.lang.StringBuilder sb) {
        java.lang.String strD = org.eclipse.jgit.transport.h2.d();
        if (strD == null || !org.eclipse.jgit.transport.h2.f(this.q)) {
            return;
        }
        sb.append(' ');
        sb.append(org.eclipse.jgit.transport.K.z);
        sb.append('=');
        sb.append(strD);
    }

    public void j() {
        if (!this.o || this.l == null) {
            return;
        }
        try {
            this.o = false;
            this.n.a();
        } catch (java.io.IOException unused) {
            try {
                this.l.close();
            } catch (java.io.IOException unused2) {
            } catch (java.lang.Throwable th) {
                this.l = null;
                this.n = null;
                throw th;
            }
            this.l = null;
            this.n = null;
        }
    }

    public final void r(java.io.InputStream inputStream, java.io.OutputStream outputStream) {
        int iA0 = this.g.a0();
        if (iA0 > 0) {
            java.lang.Thread threadCurrentThread = java.lang.Thread.currentThread();
            if (this.j == null) {
                this.j = new w60.h(java.lang.String.valueOf(threadCurrentThread.getName()) + "-Timer");
            }
            this.h = new w60.w(inputStream, this.j);
            this.i = new w60.x(outputStream, this.j);
            int i = iA0 * 1000;
            this.h.e(i);
            this.i.d(i);
            inputStream = this.h;
            outputStream = this.i;
        }
        this.k = inputStream;
        this.l = outputStream;
        this.m = new org.eclipse.jgit.transport.C1323d0(this.k);
        this.n = new org.eclipse.jgit.transport.C1326e0(this.l);
        this.o = true;
    }

    public final H50.F s(java.lang.String str) {
        return new H50.F(this.f, java.text.MessageFormat.format(P50.a.d().j6, str));
    }

    @Override // org.eclipse.jgit.transport.AbstractC1331g, org.eclipse.jgit.transport.InterfaceC1361q
    public java.lang.String u0() {
        return org.eclipse.jgit.transport.h2.e(this.q, super.u0());
    }

    public boolean w(java.lang.String str) {
        return this.q.contains(str);
    }

    public H50.T x() {
        return new H50.C0264z(this.f, P50.a.d().f8);
    }

    public void z() throws H50.T {
        try {
            B();
        } catch (H50.T e) {
            close();
            throw e;
        } catch (java.io.IOException e2) {
            e = e2;
            close();
            throw new H50.T(e.getMessage(), e);
        } catch (java.lang.RuntimeException e3) {
            e = e3;
            close();
            throw new H50.T(e.getMessage(), e);
        }
    }
}
