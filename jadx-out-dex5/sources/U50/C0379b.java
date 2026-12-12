package U50;

/* renamed from: U50.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0379b {
    public long[] a;

    public C0379b(int i) {
        this.a = new long[a(i) + 1];
    }

    public static final int a(int i) {
        return i >> 6;
    }

    public static final long e(int i) {
        return 1 << i;
    }

    public final void b() {
        java.util.Arrays.fill(this.a, 0L);
    }

    public final void c(int i) {
        int iA = a(i);
        long[] jArr = this.a;
        if (iA < jArr.length) {
            jArr[iA] = jArr[iA] & (~e(i));
        }
    }

    public final boolean d(int i) {
        int iA = a(i);
        long[] jArr = this.a;
        return iA < jArr.length && (jArr[iA] & e(i)) != 0;
    }

    public final void f(int i) {
        int iA = a(i);
        if (iA >= this.a.length) {
            long[] jArr = new long[a(i) * 2];
            long[] jArr2 = this.a;
            java.lang.System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            this.a = jArr;
        }
        long[] jArr3 = this.a;
        jArr3[iA] = jArr3[iA] | e(i);
    }

    public final ee.m g() {
        ee.m mVar = new ee.m(this.a.length);
        int i = 0;
        long j = 0;
        for (long j2 : this.a) {
            if (j2 == 0) {
                i++;
            } else {
                if (j != 0) {
                    mVar.m(j);
                }
                if (i > 0) {
                    mVar.u(false, i);
                    i = 0;
                }
                j = j2;
            }
        }
        int iNumberOfLeadingZeros = 64 - java.lang.Long.numberOfLeadingZeros(j);
        if (iNumberOfLeadingZeros > 0) {
            mVar.y(j, iNumberOfLeadingZeros);
        }
        return mVar;
    }
}
