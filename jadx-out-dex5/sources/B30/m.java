package b30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class m extends java.lang.Number {
    public static final long d = -8412262656468158691L;
    public static final double e = 1.0E-8d;
    public final long a;
    public final long b;
    public final boolean c;

    public static final class a {
        public final b30.m a;
        public final double b;

        public a(b30.m mVar, double d) {
            this.a = mVar;
            this.b = d;
        }

        public static b30.m.a a(b30.m mVar, double d) {
            return new b30.m.a(mVar, java.lang.Math.abs(mVar.doubleValue() - d));
        }

        public java.lang.String toString() {
            return this.a.toString();
        }
    }

    public m(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = false;
    }

    public static b30.m a(long j, long j2) {
        if (j > 2147483647L || j < -2147483648L || j2 > 2147483647L || j2 < -2147483648L) {
            while (true) {
                if ((j <= 2147483647L && j >= -2147483648L && j2 <= 2147483647L && j2 >= -2147483648L) || java.lang.Math.abs(j) <= 1 || java.lang.Math.abs(j2) <= 1) {
                    break;
                }
                j >>= 1;
                j2 >>= 1;
            }
            if (j2 == 0) {
                throw new java.lang.NumberFormatException("Invalid value, numerator: " + j + ", divisor: " + j2);
            }
        }
        long jB = b(j, j2);
        return new b30.m((int) (j / jB), (int) (j2 / jB));
    }

    public static long b(long j, long j2) {
        return j2 == 0 ? j : b(j2, j % j2);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e3 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b30.m e(double d2) {
        boolean z;
        b30.m mVar;
        b30.m mVar2;
        b30.m mVar3;
        if (d2 >= 2.147483647E9d) {
            return new b30.m(Integer.MAX_VALUE, 1);
        }
        if (d2 <= -2.147483647E9d) {
            return new b30.m(-2147483647, 1);
        }
        if (d2 < 0.0d) {
            d2 = java.lang.Math.abs(d2);
            z = true;
        } else {
            z = false;
        }
        if (d2 == 0.0d) {
            return new b30.m(0, 1);
        }
        if (d2 >= 1.0d) {
            int i = (int) d2;
            if (i < d2) {
                mVar = new b30.m(i, 1);
                mVar3 = new b30.m(i + 1, 1);
            } else {
                mVar = new b30.m(i - 1, 1);
                mVar3 = new b30.m(i, 1);
            }
        } else {
            int i2 = (int) (1.0d / d2);
            if (1.0d / i2 < d2) {
                mVar = new b30.m(1, i2);
                mVar2 = new b30.m(1, i2 - 1);
            } else {
                mVar = new b30.m(1, i2 + 1);
                mVar2 = new b30.m(1, i2);
            }
            mVar3 = mVar2;
        }
        b30.m.a aVarA = b30.m.a.a(mVar, d2);
        b30.m.a aVarA2 = b30.m.a.a(mVar3, d2);
        b30.m.a aVar = aVarA.b < aVarA2.b ? aVarA : aVarA2;
        for (int i3 = 0; aVar.b > 1.0E-8d && i3 < 100; i3++) {
            b30.m mVar4 = aVarA.a;
            long j = mVar4.a;
            b30.m mVar5 = aVarA2.a;
            b30.m mVarA = a(j + mVar5.a, mVar4.b + mVar5.b);
            b30.m.a aVarA3 = b30.m.a.a(mVarA, d2);
            if (d2 < mVarA.doubleValue()) {
                if (aVarA2.b <= aVarA3.b) {
                    break;
                }
                aVarA2 = aVarA3;
                if (aVarA3.b >= aVar.b) {
                    aVar = aVarA3;
                }
            } else {
                if (aVarA.b <= aVarA3.b) {
                    break;
                }
                aVarA = aVarA3;
                if (aVarA3.b >= aVar.b) {
                }
            }
        }
        return z ? aVar.a.c() : aVar.a;
    }

    public b30.m c() {
        long j = this.a;
        long j2 = this.b;
        if (this.c && (j >> 31) == 1) {
            long jB = b(j, j2);
            if (jB != 0) {
                j /= jB;
                j2 /= jB;
            }
            if ((j >> 31) == 1) {
                throw new java.lang.NumberFormatException("Unsigned numerator is too large to negate " + this.a);
            }
        }
        return new b30.m(-j, j2, false);
    }

    public java.lang.String d() {
        long j = this.a;
        long j2 = this.b;
        if (j % j2 == 0) {
            return java.lang.Long.toString(j / j2);
        }
        java.text.NumberFormat numberFormat = java.text.NumberFormat.getInstance();
        numberFormat.setMaximumFractionDigits(3);
        return numberFormat.format(this.a / this.b);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.a / this.b;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return (float) doubleValue();
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) (this.a / this.b);
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.a / this.b;
    }

    public java.lang.String toString() {
        if (this.b == 0) {
            return "Invalid rational (" + this.a + K50.c.r + this.b + ")";
        }
        java.text.NumberFormat numberFormat = java.text.NumberFormat.getInstance();
        long j = this.a;
        long j2 = this.b;
        if (j % j2 == 0) {
            return numberFormat.format(j / j2);
        }
        return this.a + K50.c.r + this.b + " (" + numberFormat.format(this.a / this.b) + ")";
    }

    public m(int i, int i2, boolean z) {
        this.c = z;
        if (z) {
            this.a = i & 4294967295L;
            this.b = i2 & 4294967295L;
        } else {
            this.a = i;
            this.b = i2;
        }
    }

    public m(long j, long j2, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = z;
    }
}
