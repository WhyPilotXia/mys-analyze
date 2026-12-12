package J20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class d {
    public static final int j = 3;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final boolean i;

    public static class b {
        public final int a;
        public int b;
        public int c;
        public int d;
        public int e;
        public java.lang.Integer f;
        public java.lang.Integer g;
        public java.lang.Integer h;
        public java.lang.Boolean i;

        public J20.d a() {
            int iIntValue;
            int i;
            java.lang.Integer num = this.f;
            int iIntValue2 = num != null ? num.intValue() : java.lang.Math.max(this.b, this.c / 2);
            java.lang.Integer num2 = this.g;
            int iIntValue3 = num2 != null ? num2.intValue() : java.lang.Math.max(256, this.a / 128);
            java.lang.Boolean bool = this.i;
            boolean z = bool == null || bool.booleanValue();
            if (z) {
                java.lang.Integer num3 = this.h;
                if (num3 == null) {
                    i = iIntValue2;
                    return new J20.d(this.a, this.b, this.c, this.d, this.e, iIntValue2, iIntValue3, z, i);
                }
                iIntValue = num3.intValue();
            } else {
                iIntValue = this.b;
            }
            i = iIntValue;
            return new J20.d(this.a, this.b, this.c, this.d, this.e, iIntValue2, iIntValue3, z, i);
        }

        public J20.d.b b() {
            java.lang.Integer numValueOf = java.lang.Integer.valueOf(this.c);
            this.h = numValueOf;
            this.f = numValueOf;
            this.g = java.lang.Integer.valueOf(java.lang.Math.max(32, this.a / 16));
            this.i = java.lang.Boolean.TRUE;
            return this;
        }

        public J20.d.b c() {
            this.f = java.lang.Integer.valueOf(java.lang.Math.max(this.b, this.c / 8));
            this.g = java.lang.Integer.valueOf(java.lang.Math.max(32, this.a / 1024));
            this.i = java.lang.Boolean.FALSE;
            this.h = java.lang.Integer.valueOf(this.b);
            return this;
        }

        public J20.d.b d(boolean z) {
            this.i = java.lang.Boolean.valueOf(z);
            return this;
        }

        public J20.d.b e(int i) {
            this.h = java.lang.Integer.valueOf(i);
            return this;
        }

        public J20.d.b f(int i) {
            int iMin = this.b;
            if (i >= iMin) {
                iMin = java.lang.Math.min(i, this.a - 1);
            }
            this.c = iMin;
            return this;
        }

        public J20.d.b g(int i) {
            this.e = i < 1 ? this.a : java.lang.Math.min(i, this.a);
            return this;
        }

        public J20.d.b h(int i) {
            this.g = java.lang.Integer.valueOf(i);
            return this;
        }

        public J20.d.b i(int i) {
            this.d = i < 1 ? this.a - 1 : java.lang.Math.min(i, this.a - 1);
            return this;
        }

        public J20.d.b j(int i) {
            int iMax = java.lang.Math.max(3, i);
            this.b = iMax;
            if (this.a < iMax) {
                throw new java.lang.IllegalArgumentException("minBackReferenceLength can't be bigger than windowSize");
            }
            if (this.c < iMax) {
                this.c = iMax;
            }
            return this;
        }

        public J20.d.b k(int i) {
            this.f = java.lang.Integer.valueOf(i);
            return this;
        }

        public b(int i) {
            if (i < 2 || !J20.d.l(i)) {
                throw new java.lang.IllegalArgumentException("windowSize must be a power of two");
            }
            this.a = i;
            this.b = 3;
            int i2 = i - 1;
            this.c = i2;
            this.d = i2;
            this.e = i;
        }
    }

    public static J20.d.b b(int i) {
        return new J20.d.b(i);
    }

    public static boolean l(int i) {
        return (i & (i + (-1))) == 0;
    }

    public boolean c() {
        return this.i;
    }

    public int d() {
        return this.h;
    }

    public int e() {
        return this.c;
    }

    public int f() {
        return this.g;
    }

    public int g() {
        return this.e;
    }

    public int h() {
        return this.d;
    }

    public int i() {
        return this.b;
    }

    public int j() {
        return this.f;
    }

    public int k() {
        return this.a;
    }

    public d(int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z, int i8) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
        this.i = z;
        this.h = i8;
    }
}
