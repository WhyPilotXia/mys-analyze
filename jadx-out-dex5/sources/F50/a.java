package F50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class a {

    /* renamed from: F50.a$a, reason: collision with other inner class name */
    public static class C0020a extends F50.a {
        public final e60.V a;

        public C0020a(e60.V v) {
            this.a = v;
        }

        @Override // F50.a
        public e60.U c(java.lang.String str, e60.M m) throws java.io.IOException {
            return this.a.X(m, 3);
        }

        @Override // F50.a
        public long d(java.lang.String str, e60.M m) throws java.io.IOException {
            try {
                return this.a.s(m, 3);
            } catch (H50.C0260v unused) {
                return 0L;
            }
        }
    }

    public static final class b {
        public static volatile /* synthetic */ int[] c;
        public final F50.a a;
        public final F50.a b;

        public b(F50.a aVar, F50.a aVar2) {
            this.a = aVar;
            this.b = aVar2;
        }

        public static /* synthetic */ int[] a() {
            int[] iArr = c;
            if (iArr != null) {
                return iArr;
            }
            int[] iArr2 = new int[F50.e.b.valuesCustom().length];
            try {
                iArr2[F50.e.b.NEW.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr2[F50.e.b.OLD.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            c = iArr2;
            return iArr2;
        }

        public e60.U b(F50.e.b bVar, F50.e eVar) throws java.io.IOException {
            int i = a()[bVar.ordinal()];
            if (i == 1) {
                return this.a.c(eVar.a, eVar.h.p());
            }
            if (i == 2) {
                return this.b.c(eVar.b, eVar.i.p());
            }
            throw new java.lang.IllegalArgumentException();
        }

        public long c(F50.e.b bVar, F50.e eVar) throws java.io.IOException {
            int i = a()[bVar.ordinal()];
            if (i == 1) {
                return this.a.d(eVar.a, eVar.h.p());
            }
            if (i == 2) {
                return this.b.d(eVar.b, eVar.i.p());
            }
            throw new java.lang.IllegalArgumentException();
        }
    }

    public static class c extends F50.a {
        public final t60.C1601g a;
        public final t60.AbstractC1603i b;
        public java.lang.String c;
        public t60.AbstractC1603i d;

        /* renamed from: F50.a$c$a, reason: collision with other inner class name */
        public class C0021a extends e60.U {
            public final /* synthetic */ long b;

            public C0021a(long j) {
                this.b = j;
            }

            @Override // e60.U
            public byte[] e() throws H50.C0257s {
                throw new H50.C0257s();
            }

            @Override // e60.U
            public long g() {
                return this.b;
            }

            @Override // e60.U
            public int h() {
                return F50.a.c.this.d.k().g();
            }

            @Override // e60.U
            public boolean i() {
                return true;
            }

            @Override // e60.U
            public e60.W j() throws java.io.IOException {
                return new e60.W.a(h(), this.b, new java.io.BufferedInputStream(F50.a.c.this.d.B0()));
            }
        }

        public c(t60.AbstractC1603i abstractC1603i) {
            t60.C1601g c1601g = new t60.C1601g(abstractC1603i.k0(), null);
            this.a = c1601g;
            c1601g.f2(true);
            this.b = abstractC1603i;
        }

        @Override // F50.a
        public e60.U c(java.lang.String str, e60.M m) throws java.io.IOException {
            e(str);
            return new F50.a.c.C0021a(this.d.a0());
        }

        @Override // F50.a
        public long d(java.lang.String str, e60.M m) throws java.io.IOException {
            e(str);
            return this.d.d0();
        }

        public final void e(java.lang.String str) throws java.io.IOException {
            if (str.equals(this.c)) {
                return;
            }
            this.b.H();
            this.b.J0(true);
            this.b.I0(null, -1);
            this.a.E1();
            this.a.b(this.b);
            this.a.Q1(u60.h.g(str));
            this.c = str;
            if (!this.a.k1()) {
                throw new java.io.FileNotFoundException(str);
            }
            t60.AbstractC1603i abstractC1603i = (t60.AbstractC1603i) this.a.v0(0, t60.AbstractC1603i.class);
            this.d = abstractC1603i;
            if (abstractC1603i == null) {
                throw new java.io.FileNotFoundException(str);
            }
        }
    }

    public static F50.a a(e60.V v) {
        return new F50.a.C0020a(v);
    }

    public static F50.a b(t60.AbstractC1603i abstractC1603i) {
        return new F50.a.c(abstractC1603i);
    }

    public abstract e60.U c(java.lang.String str, e60.M m) throws java.io.IOException;

    public abstract long d(java.lang.String str, e60.M m) throws java.io.IOException;
}
