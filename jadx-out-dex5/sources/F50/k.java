package F50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class k<S extends F50.t> {
    public final F50.u<? super S> a;
    public final S b;
    public final S c;
    public F50.i<S> d;
    public F50.i<S> e;

    public k(F50.u<? super S> uVar, S s, S s2) {
        this.a = uVar;
        this.b = s;
        this.c = s2;
    }

    public F50.i<S> a() {
        if (this.d == null) {
            this.d = d(this.b);
        }
        return this.d;
    }

    public F50.i<S> b() {
        if (this.e == null) {
            this.e = d(this.c);
        }
        return this.e;
    }

    public F50.j<S> c() {
        return new F50.j<>(this.a);
    }

    public final F50.i<S> d(S s) {
        int iA = s.a();
        int[] iArr = new int[iA];
        for (int i = 0; i < iA; i++) {
            iArr[i] = this.a.b(s, i);
        }
        return new F50.i<>(s, iArr);
    }
}
