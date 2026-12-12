package S20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class A {
    public int[] a;
    public int b;
    public int c;
    public int d;

    public A() {
        this(10);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(int i, int i2) {
        int i3 = this.c;
        int i4 = this.b;
        int i5 = i3 - i4;
        if (i > 0 && i < i5) {
            if (i4 == 0 && i3 == this.a.length) {
                h(i, 1);
            } else if (i >= i5 / 2 || i4 <= 0) {
                int[] iArr = this.a;
                if (i3 == iArr.length) {
                    int[] iArr2 = this.a;
                    int i6 = i4 - 1;
                    this.b = i6;
                    java.lang.System.arraycopy(iArr2, i4, iArr2, i6, i);
                } else {
                    int i7 = i4 + i;
                    java.lang.System.arraycopy(iArr, i7, iArr, i7 + 1, i5 - i);
                    this.c++;
                }
            }
            this.a[i + this.b] = i2;
        } else if (i == 0) {
            if (i4 == 0) {
                g(1);
            }
            int[] iArr3 = this.a;
            int i8 = this.b - 1;
            this.b = i8;
            iArr3[i8] = i2;
        } else {
            if (i != i5) {
                throw new java.lang.IndexOutOfBoundsException();
            }
            if (i3 == this.a.length) {
                f(1);
            }
            int[] iArr4 = this.a;
            int i9 = this.c;
            this.c = i9 + 1;
            iArr4[i9] = i2;
        }
        this.d++;
    }

    public boolean b(int i) {
        if (this.c == this.a.length) {
            f(1);
        }
        int[] iArr = this.a;
        int i2 = this.c;
        this.c = i2 + 1;
        iArr[i2] = i;
        this.d++;
        return true;
    }

    public void c(S20.A a) {
        f(a.l());
        for (int i = 0; i < a.l(); i++) {
            b(a.e(i));
        }
    }

    public void d() {
        int i = this.b;
        int i2 = this.c;
        if (i != i2) {
            java.util.Arrays.fill(this.a, i, i2, -1);
            this.c = 0;
            this.b = 0;
            this.d++;
        }
    }

    public int e(int i) {
        if (i >= 0) {
            int i2 = this.c;
            int i3 = this.b;
            if (i < i2 - i3) {
                return this.a[i3 + i];
            }
        }
        throw new java.lang.IndexOutOfBoundsException("" + i);
    }

    public final void f(int i) {
        int i2 = this.c;
        int i3 = this.b;
        int i4 = i2 - i3;
        int[] iArr = this.a;
        if (i3 >= i - (iArr.length - i2)) {
            int i5 = i2 - i3;
            if (i4 > 0) {
                java.lang.System.arraycopy(iArr, i3, iArr, 0, i4);
            }
            this.b = 0;
            this.c = i5;
            return;
        }
        int i6 = i4 / 2;
        if (i <= i6) {
            i = i6;
        }
        if (i < 12) {
            i = 12;
        }
        int[] iArr2 = new int[i + i4];
        if (i4 > 0) {
            java.lang.System.arraycopy(iArr, i3, iArr2, 0, i4);
            this.b = 0;
            this.c = i4;
        }
        this.a = iArr2;
    }

    public final void g(int i) {
        int i2 = this.c;
        int i3 = this.b;
        int i4 = i2 - i3;
        int[] iArr = this.a;
        if ((iArr.length - i2) + i3 >= i) {
            int length = iArr.length - i4;
            if (i4 > 0) {
                java.lang.System.arraycopy(iArr, i3, iArr, length, i4);
            }
            this.b = length;
            this.c = this.a.length;
            return;
        }
        int i5 = i4 / 2;
        if (i <= i5) {
            i = i5;
        }
        if (i < 12) {
            i = 12;
        }
        int i6 = i + i4;
        int[] iArr2 = new int[i6];
        if (i4 > 0) {
            java.lang.System.arraycopy(iArr, i3, iArr2, i6 - i4, i4);
        }
        this.b = i6 - i4;
        this.c = i6;
        this.a = iArr2;
    }

    public final void h(int i, int i2) {
        int i3 = this.c;
        int i4 = this.b;
        int i5 = i3 - i4;
        int i6 = i5 / 2;
        if (i2 > i6) {
            i6 = i2;
        }
        if (i6 < 12) {
            i6 = 12;
        }
        int i7 = i5 + i6;
        int[] iArr = new int[i7];
        int i8 = i6 - i2;
        java.lang.System.arraycopy(this.a, i4 + i, iArr, i8 + i + i2, i5 - i);
        java.lang.System.arraycopy(this.a, this.b, iArr, i8, i);
        this.b = i8;
        this.c = i7;
        this.a = iArr;
    }

    public void i(int i) {
        if (i >= 0) {
            int i2 = this.c;
            int i3 = this.b;
            if (i < i2 - i3) {
                int[] iArr = this.a;
                int i4 = i3 + i;
                iArr[i4] = iArr[i4] + 1;
                return;
            }
        }
        throw new java.lang.IndexOutOfBoundsException("" + i);
    }

    public boolean j() {
        return this.c == this.b;
    }

    public int k(int i) {
        int i2;
        int i3 = this.c;
        int i4 = this.b;
        int i5 = i3 - i4;
        if (i < 0 || i >= i5) {
            throw new java.lang.IndexOutOfBoundsException();
        }
        if (i == i5 - 1) {
            int[] iArr = this.a;
            int i6 = i3 - 1;
            this.c = i6;
            i2 = iArr[i6];
            iArr[i6] = 0;
        } else if (i == 0) {
            int[] iArr2 = this.a;
            int i7 = iArr2[i4];
            this.b = i4 + 1;
            iArr2[i4] = 0;
            i2 = i7;
        } else {
            int i8 = i4 + i;
            int[] iArr3 = this.a;
            int i9 = iArr3[i8];
            if (i < i5 / 2) {
                java.lang.System.arraycopy(iArr3, i4, iArr3, i4 + 1, i);
                int[] iArr4 = this.a;
                int i10 = this.b;
                this.b = i10 + 1;
                iArr4[i10] = 0;
            } else {
                java.lang.System.arraycopy(iArr3, i8 + 1, iArr3, i8, (i5 - i) - 1);
                int[] iArr5 = this.a;
                int i11 = this.c - 1;
                this.c = i11;
                iArr5[i11] = 0;
            }
            i2 = i9;
        }
        if (this.b == this.c) {
            this.c = 0;
            this.b = 0;
        }
        this.d++;
        return i2;
    }

    public int l() {
        return this.c - this.b;
    }

    public int[] m() {
        int i = this.c;
        int i2 = this.b;
        int i3 = i - i2;
        int[] iArr = new int[i3];
        java.lang.System.arraycopy(this.a, i2, iArr, 0, i3);
        return iArr;
    }

    public A(int i) {
        if (i < 0) {
            throw new java.lang.IllegalArgumentException();
        }
        this.c = 0;
        this.b = 0;
        this.a = new int[i];
    }
}
