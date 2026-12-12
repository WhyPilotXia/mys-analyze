package org.apache.commons.compress.archivers.dump;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c implements t20.InterfaceC1576a {
    public java.lang.String a;
    public int c;
    public long e;
    public long f;
    public long g;
    public int h;
    public int i;
    public java.lang.String l;
    public java.lang.String m;
    public int n;
    public long o;
    public int p;
    public int q;
    public long r;
    public int s;
    public boolean t;
    public org.apache.commons.compress.archivers.dump.c.b b = org.apache.commons.compress.archivers.dump.c.b.UNKNOWN;
    public java.util.Set<org.apache.commons.compress.archivers.dump.c.a> d = java.util.Collections.emptySet();
    public final org.apache.commons.compress.archivers.dump.g j = null;
    public final org.apache.commons.compress.archivers.dump.c.C0154c k = new org.apache.commons.compress.archivers.dump.c.C0154c();

    public enum a {
        SETUID(2048),
        SETGUI(1024),
        STICKY(512),
        USER_READ(256),
        USER_WRITE(128),
        USER_EXEC(64),
        GROUP_READ(32),
        GROUP_WRITE(16),
        GROUP_EXEC(8),
        WORLD_READ(4),
        WORLD_WRITE(2),
        WORLD_EXEC(1);

        private final int code;

        a(int i) {
            this.code = i;
        }

        public static java.util.Set<org.apache.commons.compress.archivers.dump.c.a> find(int i) {
            java.util.HashSet hashSet = new java.util.HashSet();
            for (org.apache.commons.compress.archivers.dump.c.a aVar : values()) {
                int i2 = aVar.code;
                if ((i & i2) == i2) {
                    hashSet.add(aVar);
                }
            }
            return hashSet.isEmpty() ? java.util.Collections.emptySet() : java.util.EnumSet.copyOf((java.util.Collection) hashSet);
        }
    }

    public enum b {
        WHITEOUT(14),
        SOCKET(12),
        LINK(10),
        FILE(8),
        BLKDEV(6),
        DIRECTORY(4),
        CHRDEV(2),
        FIFO(1),
        UNKNOWN(15);

        private final int code;

        b(int i) {
            this.code = i;
        }

        public static org.apache.commons.compress.archivers.dump.c.b find(int i) {
            org.apache.commons.compress.archivers.dump.c.b bVar = UNKNOWN;
            for (org.apache.commons.compress.archivers.dump.c.b bVar2 : values()) {
                if (i == bVar2.code) {
                    bVar = bVar2;
                }
            }
            return bVar;
        }
    }

    /* renamed from: org.apache.commons.compress.archivers.dump.c$c, reason: collision with other inner class name */
    public static class C0154c {
        public org.apache.commons.compress.archivers.dump.b.EnumC0153b a;
        public int b;
        public int c;
        public int d;
        public int e;
        public final byte[] f = new byte[512];

        public static /* synthetic */ int g(org.apache.commons.compress.archivers.dump.c.C0154c c0154c) {
            int i = c0154c.e;
            c0154c.e = i + 1;
            return i;
        }

        public int i(int i) {
            return this.f[i];
        }

        public int j() {
            return this.d;
        }

        public int k() {
            return this.e;
        }

        public int l() {
            return this.c;
        }

        public org.apache.commons.compress.archivers.dump.b.EnumC0153b m() {
            return this.a;
        }

        public int n() {
            return this.b;
        }

        public void o(int i) {
            this.c = i;
        }
    }

    public c() {
    }

    public static org.apache.commons.compress.archivers.dump.c A(byte[] bArr) {
        org.apache.commons.compress.archivers.dump.c cVar = new org.apache.commons.compress.archivers.dump.c();
        org.apache.commons.compress.archivers.dump.c.C0154c c0154c = cVar.k;
        c0154c.a = org.apache.commons.compress.archivers.dump.b.EnumC0153b.find(org.apache.commons.compress.archivers.dump.h.c(bArr, 0));
        c0154c.b = org.apache.commons.compress.archivers.dump.h.c(bArr, 12);
        cVar.p = c0154c.c = org.apache.commons.compress.archivers.dump.h.c(bArr, 20);
        int iB = org.apache.commons.compress.archivers.dump.h.b(bArr, 32);
        cVar.N(org.apache.commons.compress.archivers.dump.c.b.find((iB >> 12) & 15));
        cVar.H(iB);
        cVar.q = org.apache.commons.compress.archivers.dump.h.b(bArr, 34);
        cVar.M(org.apache.commons.compress.archivers.dump.h.d(bArr, 40));
        cVar.B(new java.util.Date((org.apache.commons.compress.archivers.dump.h.c(bArr, 48) * 1000) + (org.apache.commons.compress.archivers.dump.h.c(bArr, 52) / 1000)));
        cVar.G(new java.util.Date((org.apache.commons.compress.archivers.dump.h.c(bArr, 56) * 1000) + (org.apache.commons.compress.archivers.dump.h.c(bArr, 60) / 1000)));
        cVar.r = (org.apache.commons.compress.archivers.dump.h.c(bArr, 64) * 1000) + (org.apache.commons.compress.archivers.dump.h.c(bArr, 68) / 1000);
        cVar.s = org.apache.commons.compress.archivers.dump.h.c(bArr, 140);
        cVar.O(org.apache.commons.compress.archivers.dump.h.c(bArr, 144));
        cVar.F(org.apache.commons.compress.archivers.dump.h.c(bArr, A20.i.m0));
        c0154c.d = org.apache.commons.compress.archivers.dump.h.c(bArr, 160);
        c0154c.e = 0;
        for (int i = 0; i < 512 && i < c0154c.d; i++) {
            if (bArr[i + 164] == 0) {
                org.apache.commons.compress.archivers.dump.c.C0154c.g(c0154c);
            }
        }
        java.lang.System.arraycopy(bArr, 164, c0154c.f, 0, 512);
        cVar.n = c0154c.n();
        return cVar;
    }

    public void B(java.util.Date date) {
        this.f = date.getTime();
    }

    public void C(java.util.Date date) {
        this.r = date.getTime();
    }

    public void D(boolean z) {
        this.t = z;
    }

    public void E(int i) {
        this.s = i;
    }

    public void F(int i) {
        this.i = i;
    }

    public void G(java.util.Date date) {
        this.g = date.getTime();
    }

    public void H(int i) {
        this.c = i & 4095;
        this.d = org.apache.commons.compress.archivers.dump.c.a.find(i);
    }

    public final void I(java.lang.String str) {
        this.m = str;
        if (str != null) {
            if (isDirectory() && !str.endsWith(K50.c.r)) {
                str = str + K50.c.r;
            }
            if (str.startsWith("./")) {
                str = str.substring(2);
            }
        }
        this.a = str;
    }

    public void J(int i) {
        this.q = i;
    }

    public void K(long j) {
        this.o = j;
    }

    public void L(java.lang.String str) {
        this.l = str;
    }

    public void M(long j) {
        this.e = j;
    }

    public void N(org.apache.commons.compress.archivers.dump.c.b bVar) {
        this.b = bVar;
    }

    public void O(int i) {
        this.h = i;
    }

    public void P(int i) {
        this.n = i;
    }

    public void Q(byte[] bArr) {
        this.k.b = org.apache.commons.compress.archivers.dump.h.c(bArr, 16);
        this.k.d = org.apache.commons.compress.archivers.dump.h.c(bArr, 160);
        this.k.e = 0;
        for (int i = 0; i < 512 && i < this.k.d; i++) {
            if (bArr[i + 164] == 0) {
                org.apache.commons.compress.archivers.dump.c.C0154c.g(this.k);
            }
        }
        java.lang.System.arraycopy(bArr, 164, this.k.f, 0, 512);
    }

    public java.util.Date a() {
        return new java.util.Date(this.f);
    }

    @Override // t20.InterfaceC1576a
    public java.util.Date b() {
        return new java.util.Date(this.g);
    }

    public java.util.Date c() {
        return new java.util.Date(this.r);
    }

    public long d() {
        return this.e;
    }

    public int e() {
        return this.s;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        org.apache.commons.compress.archivers.dump.c cVar = (org.apache.commons.compress.archivers.dump.c) obj;
        if (cVar.k == null || this.p != cVar.p) {
            return false;
        }
        org.apache.commons.compress.archivers.dump.g gVar = this.j;
        return (gVar != null || cVar.j == null) && (gVar == null || gVar.equals(cVar.j));
    }

    public int f() {
        return this.i;
    }

    public int g() {
        return this.k.j();
    }

    @Override // t20.InterfaceC1576a
    public java.lang.String getName() {
        return this.a;
    }

    @Override // t20.InterfaceC1576a
    public long getSize() {
        if (isDirectory()) {
            return -1L;
        }
        return this.e;
    }

    public int h() {
        return this.k.k();
    }

    public int hashCode() {
        return this.p;
    }

    public org.apache.commons.compress.archivers.dump.b.EnumC0153b i() {
        return this.k.m();
    }

    @Override // t20.InterfaceC1576a
    public boolean isDirectory() {
        return this.b == org.apache.commons.compress.archivers.dump.c.b.DIRECTORY;
    }

    public int j() {
        return this.k.l();
    }

    public int k() {
        return this.c;
    }

    public int l() {
        return this.q;
    }

    public long m() {
        return this.o;
    }

    public java.lang.String n() {
        return this.m;
    }

    public java.util.Set<org.apache.commons.compress.archivers.dump.c.a> o() {
        return this.d;
    }

    public java.lang.String p() {
        return this.l;
    }

    public org.apache.commons.compress.archivers.dump.c.b q() {
        return this.b;
    }

    public int r() {
        return this.h;
    }

    public int s() {
        return this.n;
    }

    public boolean t() {
        return this.b == org.apache.commons.compress.archivers.dump.c.b.BLKDEV;
    }

    public java.lang.String toString() {
        return getName();
    }

    public boolean u() {
        return this.b == org.apache.commons.compress.archivers.dump.c.b.CHRDEV;
    }

    public boolean v() {
        return this.t;
    }

    public boolean w() {
        return this.b == org.apache.commons.compress.archivers.dump.c.b.FIFO;
    }

    public boolean x() {
        return this.b == org.apache.commons.compress.archivers.dump.c.b.FILE;
    }

    public boolean y() {
        return this.b == org.apache.commons.compress.archivers.dump.c.b.SOCKET;
    }

    public boolean z(int i) {
        return (this.k.i(i) & 1) == 0;
    }

    public c(java.lang.String str, java.lang.String str2) {
        I(str);
        this.l = str2;
    }

    public c(java.lang.String str, java.lang.String str2, int i, org.apache.commons.compress.archivers.dump.c.b bVar) {
        N(bVar);
        I(str);
        this.l = str2;
        this.p = i;
        this.o = 0L;
    }
}
