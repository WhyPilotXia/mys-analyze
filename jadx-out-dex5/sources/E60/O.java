package e60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class O implements e60.InterfaceC0783b0 {
    public final java.lang.String b;
    public final e60.InterfaceC0783b0.a c;
    public final e60.M d;
    public final long e;

    public static class a extends e60.O {
        public a(@A50.a e60.InterfaceC0783b0.a aVar, @A50.a java.lang.String str, @A50.b e60.M m) {
            super(aVar, str, m, -1L);
        }

        @Override // e60.InterfaceC0783b0
        @A50.b
        public e60.M d() {
            return null;
        }

        @Override // e60.InterfaceC0783b0
        public boolean e() {
            return true;
        }

        public a(@A50.a e60.InterfaceC0783b0.a aVar, @A50.a java.lang.String str, @A50.b e60.M m, long j) {
            super(aVar, str, m, j);
        }
    }

    public static class c extends e60.O {
        public c(@A50.a e60.InterfaceC0783b0.a aVar, @A50.a java.lang.String str, @A50.b e60.M m) {
            super(aVar, str, m, -1L);
        }

        @Override // e60.InterfaceC0783b0
        @A50.b
        public e60.M d() {
            return null;
        }

        @Override // e60.InterfaceC0783b0
        public boolean e() {
            return false;
        }

        public c(@A50.a e60.InterfaceC0783b0.a aVar, @A50.a java.lang.String str, @A50.b e60.M m, long j) {
            super(aVar, str, m, j);
        }
    }

    public O(@A50.a e60.InterfaceC0783b0.a aVar, @A50.a java.lang.String str, @A50.b e60.M m, long j) {
        this.b = str;
        this.c = aVar;
        this.d = m;
        this.e = j;
    }

    @Override // e60.InterfaceC0783b0
    @A50.b
    public e60.M a() {
        return this.d;
    }

    @Override // e60.InterfaceC0783b0
    @A50.a
    public e60.InterfaceC0783b0.a c() {
        return this.c;
    }

    @Override // e60.InterfaceC0783b0
    @A50.a
    public e60.InterfaceC0783b0 g() {
        return this;
    }

    @Override // e60.InterfaceC0783b0
    @A50.a
    public java.lang.String getName() {
        return this.b;
    }

    @Override // e60.InterfaceC0783b0
    @A50.a
    public e60.InterfaceC0783b0 getTarget() {
        return this;
    }

    @Override // e60.InterfaceC0783b0
    public long h() {
        long j = this.e;
        if (j != -1) {
            return j;
        }
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // e60.InterfaceC0783b0
    public boolean i() {
        return false;
    }

    @A50.a
    public java.lang.String toString() {
        return "Ref[" + getName() + '=' + e60.M.N0(a()) + '(' + this.e + ")]";
    }

    public static class b extends e60.O {
        public final e60.M f;

        public b(@A50.a e60.InterfaceC0783b0.a aVar, @A50.a java.lang.String str, @A50.b e60.M m, @A50.a e60.M m2) {
            super(aVar, str, m, -1L);
            this.f = m2;
        }

        @Override // e60.InterfaceC0783b0
        @A50.a
        public e60.M d() {
            return this.f;
        }

        @Override // e60.InterfaceC0783b0
        public boolean e() {
            return true;
        }

        public b(@A50.a e60.InterfaceC0783b0.a aVar, @A50.a java.lang.String str, @A50.b e60.M m, @A50.a e60.M m2, long j) {
            super(aVar, str, m, j);
            this.f = m2;
        }
    }
}
