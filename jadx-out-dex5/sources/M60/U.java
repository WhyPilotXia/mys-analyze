package m60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class U extends m60.AbstractC1161u {
    public static final int i = 32;
    public final m60.C1157p g;
    public final int h;

    public U(m60.AbstractC1161u abstractC1161u) throws java.io.IOException {
        super(abstractC1161u.a);
        m60.C1157p c1157p = new m60.C1157p(this.a);
        this.g = c1157p;
        this.h = abstractC1161u.b() | 8;
        abstractC1161u.c(c1157p);
        while (true) {
            m60.F fA = abstractC1161u.a();
            if (fA == null) {
                return;
            }
            for (m60.F f : fA.o) {
                f.q++;
                if (this.a) {
                    break;
                }
            }
            this.g.d(fA);
        }
    }

    @Override // m60.AbstractC1161u
    public m60.F a() throws java.io.IOException {
        while (true) {
            m60.F fA = this.g.a();
            if (fA == null) {
                return null;
            }
            if (fA.q <= 0) {
                for (m60.F f : fA.o) {
                    int i2 = f.q - 1;
                    f.q = i2;
                    if (i2 == 0) {
                        int i3 = f.l;
                        if ((i3 & 32) != 0) {
                            f.l = i3 & (-33);
                            this.g.l(f);
                        }
                    }
                    if (this.a) {
                        break;
                    }
                }
                return fA;
            }
            fA.l |= 32;
        }
    }

    @Override // m60.AbstractC1161u
    public int b() {
        return this.h;
    }

    @Override // m60.AbstractC1161u
    public void c(m60.AbstractC1150i abstractC1150i) {
        abstractC1150i.c(this.g);
    }
}
