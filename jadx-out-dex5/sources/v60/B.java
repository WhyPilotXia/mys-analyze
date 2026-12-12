package v60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class B {
    public int[] a;
    public int b;

    public B() {
        this(10);
    }

    public void a(int i) {
        if (this.b == this.a.length) {
            f();
        }
        int[] iArr = this.a;
        int i2 = this.b;
        this.b = i2 + 1;
        iArr[i2] = i;
    }

    public void b() {
        this.b = 0;
    }

    public boolean c(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.a[i2] == i) {
                return true;
            }
        }
        return false;
    }

    public void d(int i, int i2) {
        while (this.b < i) {
            a(i2);
        }
    }

    public int e(int i) {
        if (this.b > i) {
            return this.a[i];
        }
        throw new java.lang.ArrayIndexOutOfBoundsException(i);
    }

    public final void f() {
        int[] iArr = this.a;
        int[] iArr2 = new int[((iArr.length + 16) * 3) / 2];
        java.lang.System.arraycopy(iArr, 0, iArr2, 0, this.b);
        this.a = iArr2;
    }

    public void g(int i, int i2) {
        int i3 = this.b;
        if (i3 < i) {
            throw new java.lang.ArrayIndexOutOfBoundsException(i);
        }
        if (i3 == i) {
            a(i2);
        } else {
            this.a[i] = i2;
        }
    }

    public int h() {
        return this.b;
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

    public B(int i) {
        this.a = new int[i];
    }
}
