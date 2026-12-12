package U50;

/* renamed from: U50.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC0377a extends U50.AbstractC0394i0 {
    public final e60.N<U50.AbstractC0377a.C0066a> c;

    /* renamed from: U50.a$a, reason: collision with other inner class name */
    public static final class C0066a extends e60.N.b {
        public volatile java.lang.Object l;
        public final int m;

        public C0066a(e60.AbstractC0782b abstractC0782b, ee.m mVar, U50.AbstractC0377a.C0066a c0066a, int i) {
            super(abstractC0782b);
            this.l = c0066a != null ? new U50.AbstractC0377a.b(mVar, c0066a) : mVar;
            this.m = i;
        }

        public ee.m Q0() {
            ee.m mVarS0 = S0();
            this.l = mVarS0;
            return mVarS0;
        }

        public ee.m S0() {
            java.lang.Object obj = this.l;
            if (obj instanceof ee.m) {
                return (ee.m) obj;
            }
            U50.AbstractC0377a.b bVar = (U50.AbstractC0377a.b) obj;
            ee.m mVarN0 = bVar.a;
            while (true) {
                java.lang.Object obj2 = bVar.b.l;
                if (obj2 instanceof ee.m) {
                    ee.m mVarN02 = mVarN0.N0((ee.m) obj2);
                    mVarN02.M0();
                    return mVarN02;
                }
                bVar = (U50.AbstractC0377a.b) obj2;
                mVarN0 = mVarN0.N0(bVar.a);
            }
        }

        public int T0() {
            return this.m;
        }
    }

    /* renamed from: U50.a$b */
    public static final class b {
        public final ee.m a;
        public final U50.AbstractC0377a.C0066a b;

        public b(ee.m mVar, U50.AbstractC0377a.C0066a c0066a) {
            this.a = mVar;
            this.b = c0066a;
        }
    }

    public AbstractC0377a(e60.N<U50.AbstractC0377a.C0066a> n) {
        this.c = n;
    }

    @Override // U50.AbstractC0394i0
    public ee.m d(e60.AbstractC0782b abstractC0782b) {
        U50.AbstractC0377a.C0066a c0066a = (U50.AbstractC0377a.C0066a) this.c.i(abstractC0782b);
        if (c0066a != null) {
            return c0066a.Q0();
        }
        return null;
    }

    public e60.N<U50.AbstractC0377a.C0066a> n() {
        return this.c;
    }
}
