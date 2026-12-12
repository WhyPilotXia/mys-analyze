package F50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g {
    public int a;
    public int b;
    public int c;
    public int d;

    public enum a {
        INSERT,
        DELETE,
        REPLACE,
        EMPTY;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static F50.g.a[] valuesCustom() {
            F50.g.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            F50.g.a[] aVarArr = new F50.g.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    public g(int i, int i2) {
        this(i, i, i2, i2);
    }

    public final F50.g a(F50.g gVar) {
        return new F50.g(gVar.b, this.b, gVar.d, this.d);
    }

    public final F50.g b(F50.g gVar) {
        return new F50.g(this.a, gVar.a, this.c, gVar.c);
    }

    public void c() {
        this.b++;
    }

    public void d() {
        this.d++;
    }

    public final int e() {
        return this.a;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj instanceof F50.g) {
            F50.g gVar = (F50.g) obj;
            if (this.a == gVar.a && this.b == gVar.b && this.c == gVar.c && this.d == gVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int f() {
        return this.c;
    }

    public final int g() {
        return this.b;
    }

    public final int h() {
        return this.d;
    }

    public int hashCode() {
        return this.a ^ this.b;
    }

    public final int i() {
        return this.b - this.a;
    }

    public final int j() {
        return this.d - this.c;
    }

    public final F50.g.a k() {
        return this.a < this.b ? this.c < this.d ? F50.g.a.REPLACE : F50.g.a.DELETE : this.c < this.d ? F50.g.a.INSERT : F50.g.a.EMPTY;
    }

    public final boolean l() {
        return this.a == this.b && this.c == this.d;
    }

    public final void m(int i) {
        this.a += i;
        this.b += i;
        this.c += i;
        this.d += i;
    }

    public void n() {
        int i = this.a;
        int i2 = this.b;
        this.a = this.c;
        this.b = this.d;
        this.c = i;
        this.d = i2;
    }

    public java.lang.String toString() {
        return k() + "(" + this.a + "-" + this.b + "," + this.c + "-" + this.d + ")";
    }

    public g(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }
}
