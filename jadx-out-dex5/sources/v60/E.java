package v60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class E {
    public long[] a;
    public int b;

    public E() {
        this(10);
    }

    public void a(long j) {
        if (this.b == this.a.length) {
            f();
        }
        long[] jArr = this.a;
        int i = this.b;
        this.b = i + 1;
        jArr[i] = j;
    }

    public void b() {
        this.b = 0;
    }

    public boolean c(long j) {
        for (int i = 0; i < this.b; i++) {
            if (this.a[i] == j) {
                return true;
            }
        }
        return false;
    }

    public void d(int i, long j) {
        while (this.b < i) {
            a(j);
        }
    }

    public long e(int i) {
        if (this.b > i) {
            return this.a[i];
        }
        throw new java.lang.ArrayIndexOutOfBoundsException(i);
    }

    public final void f() {
        long[] jArr = this.a;
        long[] jArr2 = new long[((jArr.length + 16) * 3) / 2];
        java.lang.System.arraycopy(jArr, 0, jArr2, 0, this.b);
        this.a = jArr2;
    }

    public void g(int i, long j) {
        int i2 = this.b;
        if (i2 < i) {
            throw new java.lang.ArrayIndexOutOfBoundsException(i);
        }
        if (i2 == i) {
            a(j);
        } else {
            this.a[i] = j;
        }
    }

    public int h() {
        return this.b;
    }

    public void i() {
        java.util.Arrays.sort(this.a, 0, this.b);
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append('[');
        for (int i = 0; i < this.b; i++) {
            if (i > 0) {
                sb.append(org.slf4j.helpers.c.f);
            }
            sb.append(this.a[i]);
        }
        sb.append(']');
        return sb.toString();
    }

    public E(int i) {
        this.a = new long[i];
    }
}
