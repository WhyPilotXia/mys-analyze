package org.apache.commons.compress.archivers.zip;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class P extends java.util.zip.ZipEntry implements t20.InterfaceC1576a, t20.InterfaceC1584i {
    public static final int u = 3;
    public static final int v = 0;
    public static final int w = -1;
    public static final int x = 65535;
    public static final int y = 16;
    public static final org.apache.commons.compress.archivers.zip.P[] z = new org.apache.commons.compress.archivers.zip.P[0];
    public int a;
    public long b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public long h;
    public int i;
    public org.apache.commons.compress.archivers.zip.a0[] j;
    public org.apache.commons.compress.archivers.zip.A k;
    public java.lang.String l;
    public byte[] m;
    public org.apache.commons.compress.archivers.zip.C1263j n;
    public long o;
    public long p;
    public boolean q;
    public org.apache.commons.compress.archivers.zip.P.d r;
    public org.apache.commons.compress.archivers.zip.P.b s;
    public long t;

    public enum b {
        COMMENT,
        UNICODE_EXTRA_FIELD
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static class c implements org.apache.commons.compress.archivers.zip.InterfaceC1261h {
        private static final /* synthetic */ org.apache.commons.compress.archivers.zip.P.c[] $VALUES;
        public static final org.apache.commons.compress.archivers.zip.P.c BEST_EFFORT;
        public static final org.apache.commons.compress.archivers.zip.P.c DRACONIC;
        public static final org.apache.commons.compress.archivers.zip.P.c ONLY_PARSEABLE_LENIENT;
        public static final org.apache.commons.compress.archivers.zip.P.c ONLY_PARSEABLE_STRICT;
        public static final org.apache.commons.compress.archivers.zip.P.c STRICT_FOR_KNOW_EXTRA_FIELDS;
        private final org.apache.commons.compress.archivers.zip.C1262i.b onUnparseableData;

        public enum a extends org.apache.commons.compress.archivers.zip.P.c {
            public a(java.lang.String str, int i, org.apache.commons.compress.archivers.zip.C1262i.b bVar) {
                super(str, i, bVar);
            }

            @Override // org.apache.commons.compress.archivers.zip.P.c, org.apache.commons.compress.archivers.zip.InterfaceC1261h
            public org.apache.commons.compress.archivers.zip.a0 fill(org.apache.commons.compress.archivers.zip.a0 a0Var, byte[] bArr, int i, int i2, boolean z) {
                return org.apache.commons.compress.archivers.zip.P.c.fillAndMakeUnrecognizedOnError(a0Var, bArr, i, i2, z);
            }
        }

        public enum b extends org.apache.commons.compress.archivers.zip.P.c {
            public b(java.lang.String str, int i, org.apache.commons.compress.archivers.zip.C1262i.b bVar) {
                super(str, i, bVar);
            }

            @Override // org.apache.commons.compress.archivers.zip.P.c, org.apache.commons.compress.archivers.zip.InterfaceC1261h
            public org.apache.commons.compress.archivers.zip.a0 fill(org.apache.commons.compress.archivers.zip.a0 a0Var, byte[] bArr, int i, int i2, boolean z) {
                return org.apache.commons.compress.archivers.zip.P.c.fillAndMakeUnrecognizedOnError(a0Var, bArr, i, i2, z);
            }
        }

        static {
            org.apache.commons.compress.archivers.zip.C1262i.b bVar = org.apache.commons.compress.archivers.zip.C1262i.b.g;
            org.apache.commons.compress.archivers.zip.P.c.a aVar = new org.apache.commons.compress.archivers.zip.P.c.a("BEST_EFFORT", 0, bVar);
            BEST_EFFORT = aVar;
            org.apache.commons.compress.archivers.zip.P.c cVar = new org.apache.commons.compress.archivers.zip.P.c("STRICT_FOR_KNOW_EXTRA_FIELDS", 1, bVar);
            STRICT_FOR_KNOW_EXTRA_FIELDS = cVar;
            org.apache.commons.compress.archivers.zip.C1262i.b bVar2 = org.apache.commons.compress.archivers.zip.C1262i.b.f;
            org.apache.commons.compress.archivers.zip.P.c.b bVar3 = new org.apache.commons.compress.archivers.zip.P.c.b("ONLY_PARSEABLE_LENIENT", 2, bVar2);
            ONLY_PARSEABLE_LENIENT = bVar3;
            org.apache.commons.compress.archivers.zip.P.c cVar2 = new org.apache.commons.compress.archivers.zip.P.c("ONLY_PARSEABLE_STRICT", 3, bVar2);
            ONLY_PARSEABLE_STRICT = cVar2;
            org.apache.commons.compress.archivers.zip.P.c cVar3 = new org.apache.commons.compress.archivers.zip.P.c("DRACONIC", 4, org.apache.commons.compress.archivers.zip.C1262i.b.e);
            DRACONIC = cVar3;
            $VALUES = new org.apache.commons.compress.archivers.zip.P.c[]{aVar, cVar, bVar3, cVar2, cVar3};
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static org.apache.commons.compress.archivers.zip.a0 fillAndMakeUnrecognizedOnError(org.apache.commons.compress.archivers.zip.a0 a0Var, byte[] bArr, int i, int i2, boolean z) {
            try {
                return org.apache.commons.compress.archivers.zip.C1262i.c(a0Var, bArr, i, i2, z);
            } catch (java.util.zip.ZipException unused) {
                org.apache.commons.compress.archivers.zip.B b2 = new org.apache.commons.compress.archivers.zip.B();
                b2.i(a0Var.d());
                if (z) {
                    b2.j(java.util.Arrays.copyOfRange(bArr, i, i2 + i));
                } else {
                    b2.h(java.util.Arrays.copyOfRange(bArr, i, i2 + i));
                }
                return b2;
            }
        }

        public static org.apache.commons.compress.archivers.zip.P.c valueOf(java.lang.String str) {
            return (org.apache.commons.compress.archivers.zip.P.c) java.lang.Enum.valueOf(org.apache.commons.compress.archivers.zip.P.c.class, str);
        }

        public static org.apache.commons.compress.archivers.zip.P.c[] values() {
            return (org.apache.commons.compress.archivers.zip.P.c[]) $VALUES.clone();
        }

        @Override // org.apache.commons.compress.archivers.zip.InterfaceC1261h
        public org.apache.commons.compress.archivers.zip.a0 createExtraField(org.apache.commons.compress.archivers.zip.h0 h0Var) throws java.lang.IllegalAccessException, java.util.zip.ZipException, java.lang.InstantiationException {
            return org.apache.commons.compress.archivers.zip.C1262i.a(h0Var);
        }

        @Override // org.apache.commons.compress.archivers.zip.InterfaceC1261h
        public org.apache.commons.compress.archivers.zip.a0 fill(org.apache.commons.compress.archivers.zip.a0 a0Var, byte[] bArr, int i, int i2, boolean z) throws java.util.zip.ZipException {
            return org.apache.commons.compress.archivers.zip.C1262i.c(a0Var, bArr, i, i2, z);
        }

        @Override // org.apache.commons.compress.archivers.zip.InterfaceC1278z
        public org.apache.commons.compress.archivers.zip.a0 onUnparseableExtraField(byte[] bArr, int i, int i2, boolean z, int i3) throws java.util.zip.ZipException {
            return this.onUnparseableData.onUnparseableExtraField(bArr, i, i2, z, i3);
        }

        private c(java.lang.String str, int i, org.apache.commons.compress.archivers.zip.C1262i.b bVar) {
            this.onUnparseableData = bVar;
        }
    }

    public enum d {
        NAME,
        NAME_WITH_EFS_FLAG,
        UNICODE_EXTRA_FIELD
    }

    public P(java.lang.String str) {
        super(str);
        this.a = -1;
        this.b = -1L;
        this.f = 0;
        this.n = new org.apache.commons.compress.archivers.zip.C1263j();
        this.o = -1L;
        this.p = -1L;
        this.r = org.apache.commons.compress.archivers.zip.P.d.NAME;
        this.s = org.apache.commons.compress.archivers.zip.P.b.COMMENT;
        Y(str);
    }

    public final org.apache.commons.compress.archivers.zip.a0[] A() {
        org.apache.commons.compress.archivers.zip.a0[] a0VarArr = this.j;
        return a0VarArr == null ? org.apache.commons.compress.archivers.zip.C1262i.c : a0VarArr;
    }

    public int B() {
        return this.f;
    }

    public int C() {
        return this.g;
    }

    public byte[] D() {
        byte[] bArr = this.m;
        if (bArr != null) {
            return java.util.Arrays.copyOf(bArr, bArr.length);
        }
        return null;
    }

    public int E() {
        if (this.f != 3) {
            return 0;
        }
        return (int) ((o() >> 16) & 65535);
    }

    public org.apache.commons.compress.archivers.zip.A F() {
        return this.k;
    }

    public final org.apache.commons.compress.archivers.zip.a0[] G() {
        org.apache.commons.compress.archivers.zip.A a2 = this.k;
        return a2 == null ? org.apache.commons.compress.archivers.zip.C1262i.c : new org.apache.commons.compress.archivers.zip.a0[]{a2};
    }

    public int H() {
        return this.e;
    }

    public int I() {
        return this.d;
    }

    public boolean J() {
        return (E() & 61440) == 40960;
    }

    public final void K(org.apache.commons.compress.archivers.zip.a0[] a0VarArr, boolean z2) {
        if (this.j == null) {
            U(a0VarArr);
            return;
        }
        for (org.apache.commons.compress.archivers.zip.a0 a0Var : a0VarArr) {
            org.apache.commons.compress.archivers.zip.a0 a0VarP = a0Var instanceof org.apache.commons.compress.archivers.zip.A ? this.k : p(a0Var.d());
            if (a0VarP == null) {
                e(a0Var);
            } else {
                byte[] bArrE = z2 ? a0Var.e() : a0Var.a();
                if (z2) {
                    try {
                        a0VarP.g(bArrE, 0, bArrE.length);
                    } catch (java.util.zip.ZipException unused) {
                        org.apache.commons.compress.archivers.zip.B b2 = new org.apache.commons.compress.archivers.zip.B();
                        b2.i(a0VarP.d());
                        if (z2) {
                            b2.j(bArrE);
                            b2.h(a0VarP.a());
                        } else {
                            b2.j(a0VarP.e());
                            b2.h(bArrE);
                        }
                        L(a0VarP.d());
                        e(b2);
                    }
                } else {
                    a0VarP.b(bArrE, 0, bArrE.length);
                }
            }
        }
        T();
    }

    public void L(org.apache.commons.compress.archivers.zip.h0 h0Var) {
        if (this.j == null) {
            throw new java.util.NoSuchElementException();
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (org.apache.commons.compress.archivers.zip.a0 a0Var : this.j) {
            if (!h0Var.equals(a0Var.d())) {
                arrayList.add(a0Var);
            }
        }
        if (this.j.length == arrayList.size()) {
            throw new java.util.NoSuchElementException();
        }
        this.j = (org.apache.commons.compress.archivers.zip.a0[]) arrayList.toArray(org.apache.commons.compress.archivers.zip.C1262i.c);
        T();
    }

    public void M() {
        if (this.k == null) {
            throw new java.util.NoSuchElementException();
        }
        this.k = null;
        T();
    }

    public void N(int i) {
        if (((i - 1) & i) == 0 && i <= 65535) {
            this.i = i;
            return;
        }
        throw new java.lang.IllegalArgumentException("Invalid value for alignment, must be power of two and no bigger than 65535 but is " + i);
    }

    public void O(byte[] bArr) {
        try {
            K(org.apache.commons.compress.archivers.zip.C1262i.h(bArr, false, org.apache.commons.compress.archivers.zip.P.c.BEST_EFFORT), false);
        } catch (java.util.zip.ZipException e) {
            throw new java.lang.RuntimeException(e.getMessage(), e);
        }
    }

    public void P(org.apache.commons.compress.archivers.zip.P.b bVar) {
        this.s = bVar;
    }

    public void Q(long j) {
        this.p = j;
    }

    public void R(long j) {
        this.t = j;
    }

    public void S(long j) {
        this.h = j;
    }

    public void T() {
        super.setExtra(org.apache.commons.compress.archivers.zip.C1262i.e(k()));
    }

    public void U(org.apache.commons.compress.archivers.zip.a0[] a0VarArr) {
        this.k = null;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        if (a0VarArr != null) {
            for (org.apache.commons.compress.archivers.zip.a0 a0Var : a0VarArr) {
                if (a0Var instanceof org.apache.commons.compress.archivers.zip.A) {
                    this.k = (org.apache.commons.compress.archivers.zip.A) a0Var;
                } else {
                    arrayList.add(a0Var);
                }
            }
        }
        this.j = (org.apache.commons.compress.archivers.zip.a0[]) arrayList.toArray(org.apache.commons.compress.archivers.zip.C1262i.c);
        T();
    }

    public void V(org.apache.commons.compress.archivers.zip.C1263j c1263j) {
        this.n = c1263j;
    }

    public void W(int i) {
        this.c = i;
    }

    public void X(long j) {
        this.o = j;
    }

    public void Y(java.lang.String str) {
        if (str != null && B() == 0 && !str.contains(K50.c.r)) {
            str = str.replace('\\', '/');
        }
        this.l = str;
    }

    public void Z(java.lang.String str, byte[] bArr) {
        Y(str);
        this.m = bArr;
    }

    @Override // t20.InterfaceC1584i
    public boolean a() {
        return this.q;
    }

    public void a0(org.apache.commons.compress.archivers.zip.P.d dVar) {
        this.r = dVar;
    }

    @Override // t20.InterfaceC1576a
    public java.util.Date b() {
        return new java.util.Date(getTime());
    }

    public void b0(int i) {
        this.f = i;
    }

    @Override // t20.InterfaceC1584i
    public long c() {
        return this.p;
    }

    public void c0(int i) {
        this.g = i;
    }

    @Override // java.util.zip.ZipEntry
    public java.lang.Object clone() {
        org.apache.commons.compress.archivers.zip.P p = (org.apache.commons.compress.archivers.zip.P) super.clone();
        p.W(u());
        p.S(o());
        p.U(k());
        return p;
    }

    public void d(org.apache.commons.compress.archivers.zip.a0 a0Var) {
        if (a0Var instanceof org.apache.commons.compress.archivers.zip.A) {
            this.k = (org.apache.commons.compress.archivers.zip.A) a0Var;
        } else {
            if (p(a0Var.d()) != null) {
                L(a0Var.d());
            }
            org.apache.commons.compress.archivers.zip.a0[] a0VarArr = this.j;
            org.apache.commons.compress.archivers.zip.a0[] a0VarArr2 = new org.apache.commons.compress.archivers.zip.a0[a0VarArr != null ? a0VarArr.length + 1 : 1];
            this.j = a0VarArr2;
            a0VarArr2[0] = a0Var;
            if (a0VarArr != null) {
                java.lang.System.arraycopy(a0VarArr, 0, a0VarArr2, 1, a0VarArr2.length - 1);
            }
        }
        T();
    }

    public void d0(boolean z2) {
        this.q = z2;
    }

    public void e(org.apache.commons.compress.archivers.zip.a0 a0Var) {
        if (a0Var instanceof org.apache.commons.compress.archivers.zip.A) {
            this.k = (org.apache.commons.compress.archivers.zip.A) a0Var;
        } else if (this.j == null) {
            this.j = new org.apache.commons.compress.archivers.zip.a0[]{a0Var};
        } else {
            if (p(a0Var.d()) != null) {
                L(a0Var.d());
            }
            org.apache.commons.compress.archivers.zip.a0[] a0VarArr = this.j;
            org.apache.commons.compress.archivers.zip.a0[] a0VarArrF = f(a0VarArr, a0VarArr.length + 1);
            a0VarArrF[a0VarArrF.length - 1] = a0Var;
            this.j = a0VarArrF;
        }
        T();
    }

    public void e0(java.nio.file.attribute.FileTime fileTime) {
        setTime(fileTime.toMillis());
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        org.apache.commons.compress.archivers.zip.P p = (org.apache.commons.compress.archivers.zip.P) obj;
        if (!java.util.Objects.equals(getName(), p.getName())) {
            return false;
        }
        java.lang.String comment = getComment();
        java.lang.String comment2 = p.getComment();
        if (comment == null) {
            comment = "";
        }
        if (comment2 == null) {
            comment2 = "";
        }
        return getTime() == p.getTime() && comment.equals(comment2) && u() == p.u() && B() == p.B() && o() == p.o() && getMethod() == p.getMethod() && getSize() == p.getSize() && getCrc() == p.getCrc() && getCompressedSize() == p.getCompressedSize() && java.util.Arrays.equals(l(), p.l()) && java.util.Arrays.equals(v(), p.v()) && this.o == p.o && this.p == p.p && this.n.equals(p.n);
    }

    public final org.apache.commons.compress.archivers.zip.a0[] f(org.apache.commons.compress.archivers.zip.a0[] a0VarArr, int i) {
        org.apache.commons.compress.archivers.zip.a0[] a0VarArr2 = new org.apache.commons.compress.archivers.zip.a0[i];
        java.lang.System.arraycopy(a0VarArr, 0, a0VarArr2, 0, java.lang.Math.min(a0VarArr.length, i));
        return a0VarArr2;
    }

    public void f0(int i) {
        S(((i & 128) == 0 ? 1 : 0) | (i << 16) | (isDirectory() ? 16 : 0));
        this.f = 3;
    }

    public final org.apache.commons.compress.archivers.zip.a0 g(org.apache.commons.compress.archivers.zip.h0 h0Var, java.util.List<org.apache.commons.compress.archivers.zip.a0> list) {
        for (org.apache.commons.compress.archivers.zip.a0 a0Var : list) {
            if (h0Var.equals(a0Var.d())) {
                return a0Var;
            }
        }
        return null;
    }

    public void g0(int i) {
        this.e = i;
    }

    @Override // java.util.zip.ZipEntry
    public int getMethod() {
        return this.a;
    }

    @Override // java.util.zip.ZipEntry, t20.InterfaceC1576a
    public java.lang.String getName() {
        java.lang.String str = this.l;
        return str == null ? super.getName() : str;
    }

    @Override // java.util.zip.ZipEntry, t20.InterfaceC1576a
    public long getSize() {
        return this.b;
    }

    public final org.apache.commons.compress.archivers.zip.a0 h(java.util.List<org.apache.commons.compress.archivers.zip.a0> list) {
        for (org.apache.commons.compress.archivers.zip.a0 a0Var : list) {
            if (a0Var instanceof org.apache.commons.compress.archivers.zip.A) {
                return a0Var;
            }
        }
        return null;
    }

    public void h0(int i) {
        this.d = i;
    }

    @Override // java.util.zip.ZipEntry
    public int hashCode() {
        java.lang.String name = getName();
        if (name == null) {
            name = "";
        }
        return name.hashCode();
    }

    public int i() {
        return this.i;
    }

    @Override // java.util.zip.ZipEntry, t20.InterfaceC1576a
    public boolean isDirectory() {
        java.lang.String name = getName();
        return name != null && name.endsWith(K50.c.r);
    }

    public final org.apache.commons.compress.archivers.zip.a0[] j() {
        org.apache.commons.compress.archivers.zip.a0[] a0VarArrK = k();
        return a0VarArrK == this.j ? f(a0VarArrK, a0VarArrK.length) : a0VarArrK;
    }

    public final org.apache.commons.compress.archivers.zip.a0[] k() {
        org.apache.commons.compress.archivers.zip.a0[] a0VarArr = this.j;
        return a0VarArr == null ? G() : this.k != null ? x() : a0VarArr;
    }

    public byte[] l() {
        return org.apache.commons.compress.archivers.zip.C1262i.d(k());
    }

    public org.apache.commons.compress.archivers.zip.P.b m() {
        return this.s;
    }

    public long n() {
        return this.t;
    }

    public long o() {
        return this.h;
    }

    public org.apache.commons.compress.archivers.zip.a0 p(org.apache.commons.compress.archivers.zip.h0 h0Var) {
        org.apache.commons.compress.archivers.zip.a0[] a0VarArr = this.j;
        if (a0VarArr == null) {
            return null;
        }
        for (org.apache.commons.compress.archivers.zip.a0 a0Var : a0VarArr) {
            if (h0Var.equals(a0Var.d())) {
                return a0Var;
            }
        }
        return null;
    }

    public org.apache.commons.compress.archivers.zip.a0[] q() {
        return z();
    }

    public org.apache.commons.compress.archivers.zip.a0[] r(org.apache.commons.compress.archivers.zip.InterfaceC1261h interfaceC1261h) throws java.util.zip.ZipException {
        if (interfaceC1261h == org.apache.commons.compress.archivers.zip.P.c.BEST_EFFORT) {
            return s(true);
        }
        if (interfaceC1261h == org.apache.commons.compress.archivers.zip.P.c.ONLY_PARSEABLE_LENIENT) {
            return s(false);
        }
        java.util.ArrayList<org.apache.commons.compress.archivers.zip.a0> arrayList = new java.util.ArrayList(java.util.Arrays.asList(org.apache.commons.compress.archivers.zip.C1262i.h(getExtra(), true, interfaceC1261h)));
        java.util.ArrayList arrayList2 = new java.util.ArrayList(java.util.Arrays.asList(org.apache.commons.compress.archivers.zip.C1262i.h(l(), false, interfaceC1261h)));
        java.util.ArrayList arrayList3 = new java.util.ArrayList();
        for (org.apache.commons.compress.archivers.zip.a0 a0Var : arrayList) {
            org.apache.commons.compress.archivers.zip.a0 a0VarH = a0Var instanceof org.apache.commons.compress.archivers.zip.A ? h(arrayList2) : g(a0Var.d(), arrayList2);
            if (a0VarH != null) {
                byte[] bArrA = a0VarH.a();
                if (bArrA != null && bArrA.length > 0) {
                    a0Var.b(bArrA, 0, bArrA.length);
                }
                arrayList2.remove(a0VarH);
            }
            arrayList3.add(a0Var);
        }
        arrayList3.addAll(arrayList2);
        return (org.apache.commons.compress.archivers.zip.a0[]) arrayList3.toArray(org.apache.commons.compress.archivers.zip.C1262i.c);
    }

    public org.apache.commons.compress.archivers.zip.a0[] s(boolean z2) {
        return z2 ? j() : z();
    }

    @Override // java.util.zip.ZipEntry
    public void setExtra(byte[] bArr) throws java.lang.RuntimeException {
        try {
            K(org.apache.commons.compress.archivers.zip.C1262i.h(bArr, true, org.apache.commons.compress.archivers.zip.P.c.BEST_EFFORT), true);
        } catch (java.util.zip.ZipException e) {
            throw new java.lang.RuntimeException("Error parsing extra fields for entry: " + getName() + " - " + e.getMessage(), e);
        }
    }

    @Override // java.util.zip.ZipEntry
    public void setMethod(int i) {
        if (i >= 0) {
            this.a = i;
            return;
        }
        throw new java.lang.IllegalArgumentException("ZIP compression method can not be negative: " + i);
    }

    @Override // java.util.zip.ZipEntry
    public void setSize(long j) {
        if (j < 0) {
            throw new java.lang.IllegalArgumentException("Invalid entry size");
        }
        this.b = j;
    }

    public org.apache.commons.compress.archivers.zip.C1263j t() {
        return this.n;
    }

    public int u() {
        return this.c;
    }

    public byte[] v() {
        byte[] extra = getExtra();
        return extra != null ? extra : Y20.f.a;
    }

    public long w() {
        return this.o;
    }

    public final org.apache.commons.compress.archivers.zip.a0[] x() {
        org.apache.commons.compress.archivers.zip.a0[] a0VarArr = this.j;
        org.apache.commons.compress.archivers.zip.a0[] a0VarArrF = f(a0VarArr, a0VarArr.length + 1);
        a0VarArrF[this.j.length] = this.k;
        return a0VarArrF;
    }

    public org.apache.commons.compress.archivers.zip.P.d y() {
        return this.r;
    }

    public final org.apache.commons.compress.archivers.zip.a0[] z() {
        org.apache.commons.compress.archivers.zip.a0[] a0VarArrA = A();
        return a0VarArrA == this.j ? f(a0VarArrA, a0VarArrA.length) : a0VarArrA;
    }

    public P(java.util.zip.ZipEntry zipEntry) throws java.util.zip.ZipException {
        super(zipEntry);
        this.a = -1;
        this.b = -1L;
        this.f = 0;
        this.n = new org.apache.commons.compress.archivers.zip.C1263j();
        this.o = -1L;
        this.p = -1L;
        this.r = org.apache.commons.compress.archivers.zip.P.d.NAME;
        this.s = org.apache.commons.compress.archivers.zip.P.b.COMMENT;
        Y(zipEntry.getName());
        byte[] extra = zipEntry.getExtra();
        if (extra != null) {
            U(org.apache.commons.compress.archivers.zip.C1262i.h(extra, true, org.apache.commons.compress.archivers.zip.P.c.BEST_EFFORT));
        } else {
            T();
        }
        setMethod(zipEntry.getMethod());
        this.b = zipEntry.getSize();
    }

    public P(org.apache.commons.compress.archivers.zip.P p) throws java.util.zip.ZipException {
        this((java.util.zip.ZipEntry) p);
        W(p.u());
        S(p.o());
        U(k());
        b0(p.B());
        org.apache.commons.compress.archivers.zip.C1263j c1263jT = p.t();
        V(c1263jT == null ? null : (org.apache.commons.compress.archivers.zip.C1263j) c1263jT.clone());
    }

    public P() {
        this("");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public P(java.io.File file, java.lang.String str) {
        if (file.isDirectory() && !str.endsWith(K50.c.r)) {
            str = str + K50.c.r;
        }
        this(str);
        if (file.isFile()) {
            setSize(file.length());
        }
        setTime(file.lastModified());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public P(java.nio.file.Path path, java.lang.String str, java.nio.file.LinkOption... linkOptionArr) throws java.io.IOException {
        if (java.nio.file.Files.isDirectory(path, linkOptionArr) && !str.endsWith(K50.c.r)) {
            str = str + K50.c.r;
        }
        this(str);
        if (java.nio.file.Files.isRegularFile(path, linkOptionArr)) {
            setSize(java.nio.file.Files.size(path));
        }
        e0(java.nio.file.Files.getLastModifiedTime(path, linkOptionArr));
    }
}
