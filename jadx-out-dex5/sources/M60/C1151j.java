package m60;

/* renamed from: m60.j, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1151j extends m60.AbstractC1161u {
    public static final int h = 4;
    public m60.AbstractC1161u g;

    /* renamed from: m60.j$a */
    public class a extends m60.AbstractC1161u {
        public static final int k = 1;
        public static final int l = 16;
        public final m60.O g;
        public final m60.C1157p h;
        public final m60.AbstractC1161u i;

        public a(m60.O o, m60.AbstractC1161u abstractC1161u) {
            super(abstractC1161u.a);
            this.g = o;
            m60.C1157p c1157p = new m60.C1157p(this.a);
            this.h = c1157p;
            this.i = abstractC1161u;
            abstractC1161u.c(c1157p);
        }

        @Override // m60.AbstractC1161u
        public m60.F a() throws java.io.IOException {
            m60.F fA = this.i.a();
            if (fA != null) {
                int i = 0;
                while (true) {
                    m60.F[] fArr = fA.o;
                    if (i >= fArr.length || (this.a && i > 0)) {
                        break;
                    }
                    m60.F f = fArr[i];
                    if ((f.l & 4) != 0) {
                        this.h.d(f);
                    }
                    i++;
                }
                return fA;
            }
            m60.C1157p c1157p = new m60.C1157p(this.a);
            c1157p.c(this.h);
            while (true) {
                m60.F fA2 = this.h.a();
                if (fA2 == null) {
                    c1157p.k(16);
                    m60.C1151j.this.g = c1157p;
                    return c1157p.a();
                }
                int i2 = fA2.l;
                if ((i2 & 16) == 0) {
                    if ((i2 & 1) == 0) {
                        fA2.a1(this.g);
                    }
                    fA2.l = 16 | fA2.l;
                    c1157p.d(fA2);
                }
            }
        }

        @Override // m60.AbstractC1161u
        public int b() {
            return this.i.b();
        }

        @Override // m60.AbstractC1161u
        public void c(m60.AbstractC1150i abstractC1150i) {
            abstractC1150i.c(this.h);
        }
    }

    public C1151j(m60.O o, m60.AbstractC1161u abstractC1161u) {
        super(abstractC1161u.a);
        this.g = new m60.C1151j.a(o, abstractC1161u);
    }

    @Override // m60.AbstractC1161u
    public m60.F a() throws java.io.IOException {
        return this.g.a();
    }

    @Override // m60.AbstractC1161u
    public int b() {
        return this.g.b() | 16;
    }

    @Override // m60.AbstractC1161u
    public void c(m60.AbstractC1150i abstractC1150i) {
        this.g.c(abstractC1150i);
    }
}
