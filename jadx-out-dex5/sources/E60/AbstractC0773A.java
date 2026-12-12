package e60;

/* renamed from: e60.A, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC0773A {
    public static final int d = 61440;
    public static final int e = 16384;
    public static final int f = 40960;
    public static final int g = 32768;
    public static final int i = 0;
    public final byte[] a;
    public final int b;
    public final int c;
    public static final e60.AbstractC0773A j = new e60.AbstractC0773A.a(16384, 2);
    public static final e60.AbstractC0773A k = new e60.AbstractC0773A.b(40960, 3);
    public static final e60.AbstractC0773A l = new e60.AbstractC0773A.c(33188, 3);
    public static final e60.AbstractC0773A m = new e60.AbstractC0773A.d(33261, 3);
    public static final int h = 57344;
    public static final e60.AbstractC0773A n = new e60.AbstractC0773A.e(h, 1);
    public static final e60.AbstractC0773A o = new e60.AbstractC0773A.f(0, -1);

    /* renamed from: e60.A$a */
    public class a extends e60.AbstractC0773A {
        public a(int i, int i2) {
            super(i, i2, null);
        }

        @Override // e60.AbstractC0773A
        public boolean d(int i) {
            return (i & 61440) == 16384;
        }
    }

    /* renamed from: e60.A$b */
    public class b extends e60.AbstractC0773A {
        public b(int i, int i2) {
            super(i, i2, null);
        }

        @Override // e60.AbstractC0773A
        public boolean d(int i) {
            return (i & 61440) == 40960;
        }
    }

    /* renamed from: e60.A$c */
    public class c extends e60.AbstractC0773A {
        public c(int i, int i2) {
            super(i, i2, null);
        }

        @Override // e60.AbstractC0773A
        public boolean d(int i) {
            return (61440 & i) == 32768 && (i & 73) == 0;
        }
    }

    /* renamed from: e60.A$d */
    public class d extends e60.AbstractC0773A {
        public d(int i, int i2) {
            super(i, i2, null);
        }

        @Override // e60.AbstractC0773A
        public boolean d(int i) {
            return (61440 & i) == 32768 && (i & 73) != 0;
        }
    }

    /* renamed from: e60.A$e */
    public class e extends e60.AbstractC0773A {
        public e(int i, int i2) {
            super(i, i2, null);
        }

        @Override // e60.AbstractC0773A
        public boolean d(int i) {
            return (i & 61440) == 57344;
        }
    }

    /* renamed from: e60.A$f */
    public class f extends e60.AbstractC0773A {
        public f(int i, int i2) {
            super(i, i2, null);
        }

        @Override // e60.AbstractC0773A
        public boolean d(int i) {
            return i == 0;
        }
    }

    /* renamed from: e60.A$g */
    public class g extends e60.AbstractC0773A {
        public final /* synthetic */ int p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i, int i2, int i3) {
            super(i, i2, null);
            this.p = i3;
        }

        @Override // e60.AbstractC0773A
        public boolean d(int i) {
            return this.p == i;
        }
    }

    public AbstractC0773A(int i2, int i3) {
        int i4 = 0;
        this.b = i2;
        this.c = i3;
        if (i2 == 0) {
            this.a = new byte[]{A20.i.Q0};
            return;
        }
        byte[] bArr = new byte[10];
        int i5 = 10;
        while (i2 != 0) {
            i5--;
            bArr[i5] = (byte) ((i2 & 7) + 48);
            i2 >>= 3;
        }
        this.a = new byte[10 - i5];
        while (true) {
            byte[] bArr2 = this.a;
            if (i4 >= bArr2.length) {
                return;
            }
            bArr2[i4] = bArr[i5 + i4];
            i4++;
        }
    }

    public static final e60.AbstractC0773A e(int i2) {
        int i3 = 61440 & i2;
        if (i3 != 0) {
            if (i3 == 16384) {
                return j;
            }
            if (i3 == 32768) {
                return (i2 & 73) != 0 ? m : l;
            }
            if (i3 == 40960) {
                return k;
            }
            if (i3 == 57344) {
                return n;
            }
        } else if (i2 == 0) {
            return o;
        }
        return new e60.AbstractC0773A.g(i2, -1, i2);
    }

    public void a(java.io.OutputStream outputStream) throws java.io.IOException {
        outputStream.write(this.a);
    }

    public void b(byte[] bArr, int i2) {
        byte[] bArr2 = this.a;
        java.lang.System.arraycopy(bArr2, 0, bArr, i2, bArr2.length);
    }

    public int c() {
        return this.a.length;
    }

    public abstract boolean d(int i2);

    public int f() {
        return this.b;
    }

    public int g() {
        return this.c;
    }

    public java.lang.String toString() {
        return java.lang.Integer.toOctalString(this.b);
    }

    public /* synthetic */ AbstractC0773A(int i2, int i3, e60.AbstractC0773A abstractC0773A) {
        this(i2, i3);
    }
}
