package u60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class l {
    public static final u60.l a = new u60.l.a(null);
    public static final u60.l b = new u60.l.b(0 == true ? 1 : 0);

    public static final class a extends u60.l {
        public a() {
        }

        @Override // u60.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public u60.l clone() {
            return this;
        }

        @Override // u60.l
        public boolean b(t60.C1601g c1601g) {
            return true;
        }

        @Override // u60.l
        public boolean e() {
            return false;
        }

        @Override // u60.l
        public java.lang.String toString() {
            return q20.g.f;
        }

        public /* synthetic */ a(u60.l.a aVar) {
            this();
        }
    }

    public static final class b extends u60.l {
        public static final int c = 0;

        public b() {
        }

        @Override // u60.l
        /* renamed from: a */
        public u60.l clone() {
            return this;
        }

        @Override // u60.l
        public boolean b(t60.C1601g c1601g) {
            int iF0 = c1601g.F0();
            if (iF0 == 1) {
                return true;
            }
            int iO0 = c1601g.o0(0);
            for (int i = 1; i < iF0; i++) {
                if (c1601g.o0(i) != iO0 || !c1601g.I0(i, 0)) {
                    return true;
                }
            }
            return false;
        }

        @Override // u60.l
        public boolean e() {
            return false;
        }

        @Override // u60.l
        public java.lang.String toString() {
            return "ANY_DIFF";
        }

        public /* synthetic */ b(u60.l.b bVar) {
            this();
        }
    }

    @Override // 
    /* renamed from: a */
    public abstract u60.l clone();

    public abstract boolean b(t60.C1601g c1601g) throws java.io.IOException;

    public int c(t60.C1601g c1601g) throws java.io.IOException {
        return !b(c1601g) ? 1 : 0;
    }

    public u60.l d() {
        return u60.f.f(this);
    }

    public abstract boolean e();

    public java.lang.String toString() {
        java.lang.String name = getClass().getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            name = name.substring(iLastIndexOf + 1);
        }
        return name.replace('$', '.');
    }
}
