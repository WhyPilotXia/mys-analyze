package org.apache.commons.compress.archivers.dump;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f extends t20.AbstractC1578c {
    public final org.apache.commons.compress.archivers.dump.g d;
    public org.apache.commons.compress.archivers.dump.c e;
    public boolean f;
    public boolean g;
    public long h;
    public long i;
    public int j;
    public final byte[] k;
    public byte[] l;
    public int m;
    public long n;
    public org.apache.commons.compress.archivers.dump.k o;
    public final java.util.Map<java.lang.Integer, org.apache.commons.compress.archivers.dump.a> p;
    public final java.util.Map<java.lang.Integer, org.apache.commons.compress.archivers.dump.c> q;
    public final java.util.Queue<org.apache.commons.compress.archivers.dump.c> r;
    public final org.apache.commons.compress.archivers.zip.Y s;
    public final java.lang.String t;

    public f(java.io.InputStream inputStream) throws t20.C1577b {
        this(inputStream, null);
    }

    public static boolean B(byte[] bArr, int i) {
        if (i < 32) {
            return false;
        }
        return i >= 1024 ? org.apache.commons.compress.archivers.dump.h.g(bArr) : 60012 == org.apache.commons.compress.archivers.dump.h.c(bArr, 24);
    }

    public static /* synthetic */ int z(org.apache.commons.compress.archivers.dump.c cVar, org.apache.commons.compress.archivers.dump.c cVar2) {
        if (cVar.n() == null || cVar2.n() == null) {
            return Integer.MAX_VALUE;
        }
        return cVar.n().compareTo(cVar2.n());
    }

    public final void P() throws java.io.IOException {
        byte[] bArrF = this.o.f();
        if (!org.apache.commons.compress.archivers.dump.h.g(bArrF)) {
            throw new org.apache.commons.compress.archivers.dump.i();
        }
        org.apache.commons.compress.archivers.dump.c cVarA = org.apache.commons.compress.archivers.dump.c.A(bArrF);
        this.e = cVarA;
        if (org.apache.commons.compress.archivers.dump.b.EnumC0153b.BITS != cVarA.i()) {
            throw new org.apache.commons.compress.archivers.dump.i();
        }
        if (this.o.skip(this.e.g() * e60.r.e) == -1) {
            throw new java.io.EOFException();
        }
        this.j = this.e.g();
    }

    public final void Q() throws java.io.IOException {
        byte[] bArrF = this.o.f();
        if (!org.apache.commons.compress.archivers.dump.h.g(bArrF)) {
            throw new org.apache.commons.compress.archivers.dump.i();
        }
        org.apache.commons.compress.archivers.dump.c cVarA = org.apache.commons.compress.archivers.dump.c.A(bArrF);
        this.e = cVarA;
        if (org.apache.commons.compress.archivers.dump.b.EnumC0153b.CLRI != cVarA.i()) {
            throw new org.apache.commons.compress.archivers.dump.i();
        }
        if (this.o.skip(this.e.g() * e60.r.e) == -1) {
            throw new java.io.EOFException();
        }
        this.j = this.e.g();
    }

    public final void R(org.apache.commons.compress.archivers.dump.c cVar) throws java.io.IOException {
        long jD = cVar.d();
        boolean z = true;
        while (true) {
            if (!z && org.apache.commons.compress.archivers.dump.b.EnumC0153b.ADDR != cVar.i()) {
                return;
            }
            if (!z) {
                this.o.f();
            }
            if (!this.p.containsKey(java.lang.Integer.valueOf(cVar.j())) && org.apache.commons.compress.archivers.dump.b.EnumC0153b.INODE == cVar.i()) {
                this.q.put(java.lang.Integer.valueOf(cVar.j()), cVar);
            }
            int iG = cVar.g() * 1024;
            byte[] bArr = this.l;
            if (bArr.length < iG) {
                byte[] bArrK = Y20.r.k(this.o, iG);
                this.l = bArrK;
                if (bArrK.length != iG) {
                    throw new java.io.EOFException();
                }
            } else if (this.o.read(bArr, 0, iG) != iG) {
                throw new java.io.EOFException();
            }
            int i = 0;
            while (i < iG - 8 && i < jD - 8) {
                int iC = org.apache.commons.compress.archivers.dump.h.c(this.l, i);
                int iB = org.apache.commons.compress.archivers.dump.h.b(this.l, i + 4);
                byte[] bArr2 = this.l;
                byte b = bArr2[i + 6];
                java.lang.String strE = org.apache.commons.compress.archivers.dump.h.e(this.s, bArr2, i + 8, bArr2[i + 7]);
                if (!".".equals(strE) && !Y50.c.d.equals(strE)) {
                    this.p.put(java.lang.Integer.valueOf(iC), new org.apache.commons.compress.archivers.dump.a(iC, cVar.j(), b, strE));
                    for (java.util.Map.Entry<java.lang.Integer, org.apache.commons.compress.archivers.dump.c> entry : this.q.entrySet()) {
                        java.lang.String strW = w(entry.getValue());
                        if (strW != null) {
                            entry.getValue().I(strW);
                            entry.getValue().L(this.p.get(entry.getKey()).b());
                            this.r.add(entry.getValue());
                        }
                    }
                    java.util.Iterator<org.apache.commons.compress.archivers.dump.c> it = this.r.iterator();
                    while (it.hasNext()) {
                        this.q.remove(java.lang.Integer.valueOf(it.next().j()));
                    }
                }
                i += iB;
            }
            byte[] bArrB = this.o.b();
            if (!org.apache.commons.compress.archivers.dump.h.g(bArrB)) {
                throw new org.apache.commons.compress.archivers.dump.i();
            }
            cVar = org.apache.commons.compress.archivers.dump.c.A(bArrB);
            jD -= e60.r.e;
            z = false;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        if (this.f) {
            return;
        }
        this.f = true;
        this.o.close();
    }

    @Override // t20.AbstractC1578c
    public long f() {
        return this.o.a();
    }

    @Override // t20.AbstractC1578c
    @java.lang.Deprecated
    public int getCount() {
        return (int) f();
    }

    public org.apache.commons.compress.archivers.dump.c r() throws java.io.IOException {
        return g();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (i2 == 0) {
            return 0;
        }
        if (this.g || this.f) {
            return -1;
        }
        long j = this.i;
        long j2 = this.h;
        if (j >= j2) {
            return -1;
        }
        if (this.e == null) {
            throw new java.lang.IllegalStateException("No current dump entry");
        }
        if (i2 + j > j2) {
            i2 = (int) (j2 - j);
        }
        int i3 = 0;
        while (i2 > 0) {
            byte[] bArr2 = this.k;
            int length = bArr2.length;
            int i4 = this.m;
            int length2 = i2 > length - i4 ? bArr2.length - i4 : i2;
            if (i4 + length2 <= bArr2.length) {
                java.lang.System.arraycopy(bArr2, i4, bArr, i, length2);
                i3 += length2;
                this.m += length2;
                i2 -= length2;
                i += length2;
            }
            if (i2 > 0) {
                if (this.j >= 512) {
                    byte[] bArrF = this.o.f();
                    if (!org.apache.commons.compress.archivers.dump.h.g(bArrF)) {
                        throw new org.apache.commons.compress.archivers.dump.i();
                    }
                    this.e = org.apache.commons.compress.archivers.dump.c.A(bArrF);
                    this.j = 0;
                }
                org.apache.commons.compress.archivers.dump.c cVar = this.e;
                int i5 = this.j;
                this.j = i5 + 1;
                if (cVar.z(i5)) {
                    java.util.Arrays.fill(this.k, (byte) 0);
                } else {
                    org.apache.commons.compress.archivers.dump.k kVar = this.o;
                    byte[] bArr3 = this.k;
                    if (kVar.read(bArr3, 0, bArr3.length) != this.k.length) {
                        throw new java.io.EOFException();
                    }
                }
                this.m = 0;
            }
        }
        this.i += i3;
        return i3;
    }

    @Override // t20.AbstractC1578c
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public org.apache.commons.compress.archivers.dump.c g() throws java.io.IOException {
        if (!this.r.isEmpty()) {
            return this.r.remove();
        }
        org.apache.commons.compress.archivers.dump.c cVar = null;
        java.lang.String str = null;
        while (cVar == null) {
            if (this.g) {
                return null;
            }
            while (this.j < this.e.g()) {
                org.apache.commons.compress.archivers.dump.c cVar2 = this.e;
                int i = this.j;
                this.j = i + 1;
                if (!cVar2.z(i) && this.o.skip(e60.r.e) == -1) {
                    throw new java.io.EOFException();
                }
            }
            this.j = 0;
            this.n = this.o.a();
            byte[] bArrF = this.o.f();
            if (!org.apache.commons.compress.archivers.dump.h.g(bArrF)) {
                throw new org.apache.commons.compress.archivers.dump.i();
            }
            this.e = org.apache.commons.compress.archivers.dump.c.A(bArrF);
            while (org.apache.commons.compress.archivers.dump.b.EnumC0153b.ADDR == this.e.i()) {
                if (this.o.skip((this.e.g() - this.e.h()) * e60.r.e) == -1) {
                    throw new java.io.EOFException();
                }
                this.n = this.o.a();
                byte[] bArrF2 = this.o.f();
                if (!org.apache.commons.compress.archivers.dump.h.g(bArrF2)) {
                    throw new org.apache.commons.compress.archivers.dump.i();
                }
                this.e = org.apache.commons.compress.archivers.dump.c.A(bArrF2);
            }
            if (org.apache.commons.compress.archivers.dump.b.EnumC0153b.END == this.e.i()) {
                this.g = true;
                return null;
            }
            org.apache.commons.compress.archivers.dump.c cVar3 = this.e;
            if (cVar3.isDirectory()) {
                R(this.e);
                this.i = 0L;
                this.h = 0L;
                this.j = this.e.g();
            } else {
                this.i = 0L;
                this.h = this.e.d();
                this.j = 0;
            }
            this.m = this.k.length;
            java.lang.String strW = w(cVar3);
            if (strW == null) {
                cVar3 = null;
            }
            org.apache.commons.compress.archivers.dump.c cVar4 = cVar3;
            str = strW;
            cVar = cVar4;
        }
        cVar.I(str);
        cVar.L(this.p.get(java.lang.Integer.valueOf(cVar.j())).b());
        cVar.K(this.n);
        return cVar;
    }

    public final java.lang.String w(org.apache.commons.compress.archivers.dump.c cVar) {
        java.util.Stack stack = new java.util.Stack();
        int iJ = cVar.j();
        while (true) {
            if (!this.p.containsKey(java.lang.Integer.valueOf(iJ))) {
                stack.clear();
                break;
            }
            org.apache.commons.compress.archivers.dump.a aVar = this.p.get(java.lang.Integer.valueOf(iJ));
            stack.push(aVar.b());
            if (aVar.a() == aVar.c()) {
                break;
            }
            iJ = aVar.c();
        }
        if (stack.isEmpty()) {
            this.q.put(java.lang.Integer.valueOf(cVar.j()), cVar);
            return null;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder((java.lang.String) stack.pop());
        while (!stack.isEmpty()) {
            sb.append('/');
            sb.append((java.lang.String) stack.pop());
        }
        return sb.toString();
    }

    public org.apache.commons.compress.archivers.dump.g x() {
        return this.d;
    }

    public f(java.io.InputStream inputStream, java.lang.String str) throws org.apache.commons.compress.archivers.dump.l, t20.C1577b {
        this.k = new byte[1024];
        java.util.HashMap map = new java.util.HashMap();
        this.p = map;
        this.q = new java.util.HashMap();
        this.o = new org.apache.commons.compress.archivers.dump.k(inputStream);
        this.g = false;
        this.t = str;
        org.apache.commons.compress.archivers.zip.Y yA = org.apache.commons.compress.archivers.zip.Z.a(str);
        this.s = yA;
        try {
            byte[] bArrF = this.o.f();
            if (!org.apache.commons.compress.archivers.dump.h.g(bArrF)) {
                throw new org.apache.commons.compress.archivers.dump.l();
            }
            org.apache.commons.compress.archivers.dump.g gVar = new org.apache.commons.compress.archivers.dump.g(bArrF, yA);
            this.d = gVar;
            this.o.g(gVar.i(), gVar.l());
            this.l = new byte[4096];
            Q();
            P();
            map.put(2, new org.apache.commons.compress.archivers.dump.a(2, 2, 4, "."));
            this.r = new java.util.PriorityQueue(10, new java.util.Comparator() { // from class: org.apache.commons.compress.archivers.dump.e
                @Override // java.util.Comparator
                public final int compare(java.lang.Object obj, java.lang.Object obj2) {
                    return org.apache.commons.compress.archivers.dump.f.z((org.apache.commons.compress.archivers.dump.c) obj, (org.apache.commons.compress.archivers.dump.c) obj2);
                }
            });
        } catch (java.io.IOException e) {
            throw new t20.C1577b(e.getMessage(), e);
        }
    }
}
