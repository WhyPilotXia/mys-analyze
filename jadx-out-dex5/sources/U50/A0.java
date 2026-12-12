package U50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class A0 {
    public final U50.AbstractC0411r0 a;
    public final long b;
    public final int[] c;
    public final int[] d;

    public A0(U50.AbstractC0411r0 abstractC0411r0) {
        this.a = abstractC0411r0;
        long jH = abstractC0411r0.h();
        if (jH + 1 > 2147483647L) {
            throw new java.lang.IllegalArgumentException(P50.a.d().Z4);
        }
        long j = 0;
        if (jH == 0) {
            this.b = Long.MAX_VALUE;
            this.c = new int[1];
            this.d = new int[0];
            return;
        }
        int i = (int) jH;
        long[] jArr = new long[i];
        java.util.Iterator<U50.AbstractC0411r0.b> it = abstractC0411r0.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            long jC = it.next().c();
            int i3 = i2 + 1;
            jArr[i2] = jC;
            if (jC > j) {
                j = jC;
            }
            i2 = i3;
        }
        this.b = (j / jH) + 1;
        int[] iArr = new int[i];
        int[] iArr2 = new int[i + 1];
        int i4 = 0;
        while (i4 < i) {
            int i5 = (int) (jArr[i4] / this.b);
            i4++;
            int i6 = iArr[i5];
            iArr[i5] = i4;
            iArr2[i4] = i6;
        }
        this.d = new int[i];
        this.c = iArr;
        int i7 = 0;
        int i8 = 0;
        while (i7 < i) {
            int i9 = iArr[i7];
            int i10 = i8;
            while (i9 > 0) {
                int i11 = i9 - 1;
                long j2 = jArr[i11];
                int i12 = i10 + 1;
                while (i8 < i10) {
                    int[] iArr3 = this.d;
                    int i13 = iArr3[i10 - 1];
                    if (j2 > jArr[i13]) {
                        break;
                    }
                    iArr3[i10] = i13;
                    i10--;
                }
                this.d[i10] = i11;
                i9 = iArr2[i9];
                i10 = i12;
            }
            this.c[i7] = i10;
            i7++;
            i8 = i10;
        }
    }

    public final int a(long j) {
        int i = (int) (j / this.b);
        int i2 = i == 0 ? 0 : this.c[i - 1];
        int i3 = this.c[i];
        while (i2 < i3) {
            int i4 = (i2 + i3) >>> 1;
            long jL = this.a.l(this.d[i4]);
            if (j < jL) {
                i3 = i4;
            } else {
                if (j == jL) {
                    return i4;
                }
                i2 = i4 + 1;
            }
        }
        return -1;
    }

    public long b(long j, long j2) throws H50.C0247h {
        int iA = a(j);
        if (iA < 0) {
            throw new H50.C0247h(java.text.MessageFormat.format(P50.a.d().g1, java.lang.Long.valueOf(j)));
        }
        return iA + 1 == this.d.length ? j2 : this.a.l(r2[r0]);
    }

    public e60.M c(long j) {
        int iA = a(j);
        if (iA < 0) {
            return null;
        }
        return this.a.i(this.d[iA]);
    }

    public e60.M d(int i) {
        return this.a.i(this.d[i]);
    }

    public int e(long j) {
        return a(j);
    }
}
