package U50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class W {
    public static final long[] f = new long[0];
    public final ee.m a;
    public ee.p b;
    public long[] c;
    public int d;
    public final int e;

    public W(ee.m mVar) {
        this(mVar, f);
    }

    public static final int b(int i) {
        return i >> 6;
    }

    public static final long g(int i) {
        return 1 << i;
    }

    public final U50.W a(ee.m mVar) {
        return f() ? this : new U50.W(this.a.D(mVar));
    }

    public final boolean c(int i) {
        if (d(i)) {
            return true;
        }
        int i2 = this.d;
        if (i <= i2 || i >= this.e) {
            return i == i2;
        }
        ee.p pVar = this.b;
        if (pVar == null) {
            ee.p pVarF0 = this.a.f0();
            this.b = pVarF0;
            if (!pVarF0.hasNext()) {
                return false;
            }
            this.d = this.b.next();
        } else if (!pVar.hasNext()) {
            return false;
        }
        int iB = b(i);
        if (iB >= this.c.length) {
            long[] jArr = new long[b(this.e) + 1];
            long[] jArr2 = this.c;
            java.lang.System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            this.c = jArr;
        }
        int iB2 = b(this.d);
        long jG = g(this.d);
        int iMax = java.lang.Math.max(this.d, i) | 63;
        while (this.b.hasNext()) {
            int next = this.b.next();
            this.d = next;
            if (iMax < next) {
                break;
            }
            int iB3 = b(next);
            long jG2 = g(this.d);
            if (iB2 == iB3) {
                jG |= jG2;
            } else {
                this.c[iB2] = jG;
                iB2 = iB3;
                jG = jG2;
            }
        }
        this.c[iB2] = jG;
        return iB2 == iB && (jG & g(i)) != 0;
    }

    public final boolean d(int i) {
        int iB = b(i);
        long[] jArr = this.c;
        return iB < jArr.length && (jArr[iB] & g(i)) != 0;
    }

    public final ee.m e() {
        return this.a;
    }

    public final boolean f() {
        return this.e == 0;
    }

    public final boolean h(int i) {
        if (d(i)) {
            return true;
        }
        return this.d <= i && i < this.e;
    }

    public final U50.W i(ee.m mVar) {
        return mVar.n() == 0 ? this : new U50.W(this.a.m0(mVar), this.c);
    }

    public final U50.W j(ee.m mVar) {
        return f() ? mVar.n() == 0 ? this : new U50.W(mVar) : new U50.W(this.a.N0(mVar));
    }

    public W(ee.m mVar, long[] jArr) {
        this.d = -1;
        this.a = mVar;
        this.c = jArr;
        this.e = mVar.n();
    }
}
