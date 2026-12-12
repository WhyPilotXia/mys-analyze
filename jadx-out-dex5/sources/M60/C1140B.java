package m60;

/* renamed from: m60.B, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1140B extends m60.AbstractC1161u {
    public static final int n = 1;
    public static final int o = 2;
    public static final int p = 4;
    public static final int q = 6;
    public static final m60.F r;
    public final m60.O g;
    public final m60.C1152k h;
    public final n60.k i;
    public final int j;
    public m60.F k;
    public int l;
    public boolean m;

    static {
        m60.F f = new m60.F(e60.M.P0());
        r = f;
        f.p = Integer.MAX_VALUE;
    }

    public C1140B(m60.O o2, m60.C1152k c1152k, n60.k kVar, int i) {
        super(o2.E1());
        this.k = r;
        this.l = 6;
        this.g = o2;
        this.h = c1152k;
        this.i = kVar;
        this.j = i;
        this.m = true;
    }

    @Override // m60.AbstractC1161u
    public m60.F a() throws H50.C0257s, java.io.IOException {
        boolean zB;
        while (true) {
            try {
                m60.F fA = this.h.a();
                if (fA == null) {
                    return null;
                }
                int i = 0;
                if ((fA.l & 4) != 0) {
                    zB = false;
                } else {
                    if (this.i.d()) {
                        fA.Z0(this.g);
                    }
                    zB = this.i.b(this.g, fA);
                }
                while (true) {
                    m60.F[] fArr = fA.o;
                    if (i >= fArr.length) {
                        break;
                    }
                    m60.F f = fArr[i];
                    if (!this.a || i <= 0 || (fA.l & 4) != 0) {
                        int i2 = f.l;
                        if ((i2 & 2) == 0) {
                            if ((i2 & 1) == 0) {
                                f.a1(this.g);
                            }
                            f.l |= 2;
                            this.h.d(f);
                        }
                    }
                    i++;
                }
                this.g.o0(fA);
                if ((fA.l & 4) != 0) {
                    if (this.h.j(4)) {
                        m60.F fN = this.h.n();
                        if (fN == null || fN.p < this.k.p) {
                            int i3 = this.l - 1;
                            this.l = i3;
                            if (i3 == 0) {
                                throw H50.K.b;
                            }
                        } else {
                            this.l = 6;
                        }
                    } else {
                        this.l = 6;
                    }
                    if (this.m) {
                        fA.j1();
                    }
                } else {
                    if (zB) {
                        this.k = fA;
                        return fA;
                    }
                    if (this.m) {
                        fA.j1();
                    }
                }
            } catch (H50.K unused) {
                this.h.h();
                return null;
            }
        }
    }

    @Override // m60.AbstractC1161u
    public int b() {
        return this.j | 1;
    }
}
