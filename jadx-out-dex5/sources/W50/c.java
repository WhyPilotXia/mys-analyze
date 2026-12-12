package W50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class c extends e60.M {
    public final boolean k;
    public final int l;
    public final boolean m;

    public static class a {
        public e60.AbstractC0782b a;
        public boolean b;
        public int c;
        public boolean d;

        public a() {
        }

        public W50.c a() {
            return new W50.c(this.a, this.b, this.c, this.d);
        }

        public W50.c.a b(boolean z) {
            this.d = z;
            return this;
        }

        public W50.c.a c(int i) {
            this.c = i;
            return this;
        }

        public W50.c.a d(e60.AbstractC0782b abstractC0782b) {
            this.a = abstractC0782b;
            return this;
        }

        public W50.c.a e(boolean z) {
            this.b = z;
            return this;
        }

        public /* synthetic */ a(W50.c.a aVar) {
            this();
        }
    }

    public c(e60.AbstractC0782b abstractC0782b, boolean z, int i) {
        super(abstractC0782b);
        this.k = z;
        this.l = i;
        this.m = false;
    }

    public static W50.c.a Q0(W50.c cVar) {
        return new W50.c.a(null).d(cVar).e(cVar.U0()).c(cVar.S0()).b(cVar.T0());
    }

    public static W50.c.a V0(e60.AbstractC0782b abstractC0782b) {
        return new W50.c.a(null).d(abstractC0782b);
    }

    public int S0() {
        return this.l;
    }

    public boolean T0() {
        return this.m;
    }

    public boolean U0() {
        return this.k;
    }

    public c(e60.AbstractC0782b abstractC0782b, boolean z, int i, boolean z2) {
        super(abstractC0782b);
        this.k = z;
        this.l = i;
        this.m = z2;
    }
}
