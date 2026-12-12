package W50;

/* renamed from: W50.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0464a {
    public static final int j = e60.AbstractC0773A.l.f();
    public static final int k = e60.AbstractC0773A.j.f();
    public final e60.Y a;
    public final e60.V b;
    public final e60.M[] c;
    public final e60.N<W50.p> d;
    public final java.util.List<W50.p> e;
    public final W50.n f = new W50.n();
    public final e60.N<W50.C0464a.C0075a> g = new e60.N<>();
    public final t60.C1596b h = new t60.C1596b();
    public final e60.I i = new e60.I();

    /* renamed from: W50.a$a, reason: collision with other inner class name */
    public static class C0075a extends e60.N.b {
        public final byte[] l;

        public C0075a(e60.AbstractC0782b abstractC0782b, byte[] bArr) {
            super(abstractC0782b);
            this.l = bArr;
        }
    }

    public C0464a(e60.Y y, java.util.Set<m60.N> set, e60.N<W50.p> n, java.util.List<W50.p> list, e60.V v) {
        this.a = y;
        this.b = v;
        this.c = (e60.M[]) set.toArray(new e60.M[0]);
        this.d = n;
        this.e = list;
    }

    public static int c(int i) {
        if (i == 2) {
            return k;
        }
        if (i != 3) {
            return 0;
        }
        return j;
    }

    public static int d(byte[] bArr, int i, int i2) {
        while (i < i2 && bArr[i] != 47) {
            i++;
        }
        return i;
    }

    public final void a(e60.AbstractC0782b abstractC0782b, int i, int i2) {
        W50.p pVar = new W50.p(abstractC0782b, i);
        pVar.D1();
        pVar.G1(i2);
        if (this.d.d(pVar) == pVar) {
            this.e.add(pVar);
            this.a.update(1);
        }
    }

    public void b(int i, byte[] bArr, int i2, int i3) throws java.io.IOException {
        int iC = c(i);
        if (iC != 0 && this.f.a(i3)) {
            int i4 = 0;
            if (i2 == 0) {
                e60.M[] mArr = this.c;
                int length = mArr.length;
                while (i4 < length) {
                    a(mArr[i4], 2, i3);
                    i4++;
                }
                return;
            }
            int iD = d(bArr, 0, i2);
            for (e60.M m : this.c) {
                int i5 = iD != i2 ? k : iC;
                this.h.W(e(m));
                int i6 = i4;
                int iD2 = iD;
                while (true) {
                    if (!this.h.g()) {
                        int iF = this.h.F(bArr, i6, iD2, i5);
                        if (iF < 0) {
                            this.h.S();
                        } else if (iF <= 0) {
                            if (iD2 != i2) {
                                if (!e60.AbstractC0773A.j.d(this.h.r())) {
                                    break;
                                }
                                i6 = iD2 + 1;
                                iD2 = d(bArr, i6, i2);
                                i5 = iD2 != i2 ? k : iC;
                                this.i.H0(this.h.x(), this.h.z());
                                this.h.W(e(this.i));
                                i4 = 0;
                            } else if (this.h.k().g() == i) {
                                this.i.H0(this.h.x(), this.h.z());
                                a(this.i, i, i3);
                            }
                        }
                    }
                }
            }
        }
    }

    public final byte[] e(e60.AbstractC0782b abstractC0782b) throws H50.C0257s, java.io.IOException {
        W50.C0464a.C0075a c0075a = (W50.C0464a.C0075a) this.g.i(abstractC0782b);
        if (c0075a != null) {
            return c0075a.l;
        }
        byte[] bArrF = this.b.X(abstractC0782b, 2).f(Integer.MAX_VALUE);
        this.g.c(new W50.C0464a.C0075a(abstractC0782b, bArrF));
        return bArrF;
    }
}
