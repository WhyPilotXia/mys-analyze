package v40;

@Q30.c
/* renamed from: v40.x, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1675x {
    public final int a;
    public final int b;
    public int c;

    public C1675x(int i, int i2) {
        if (i < 0) {
            throw new java.lang.IndexOutOfBoundsException("Lower bound cannot be negative");
        }
        if (i > i2) {
            throw new java.lang.IndexOutOfBoundsException("Lower bound cannot be greater then upper bound");
        }
        this.a = i;
        this.b = i2;
        this.c = i;
    }

    public boolean a() {
        return this.c >= this.b;
    }

    public int b() {
        return this.a;
    }

    public int c() {
        return this.c;
    }

    public int d() {
        return this.b;
    }

    public void e(int i) {
        if (i < this.a) {
            throw new java.lang.IndexOutOfBoundsException("pos: " + i + " < lowerBound: " + this.a);
        }
        if (i <= this.b) {
            this.c = i;
            return;
        }
        throw new java.lang.IndexOutOfBoundsException("pos: " + i + " > upperBound: " + this.b);
    }

    public java.lang.String toString() {
        return '[' + java.lang.Integer.toString(this.a) + '>' + java.lang.Integer.toString(this.c) + '>' + java.lang.Integer.toString(this.b) + ']';
    }
}
