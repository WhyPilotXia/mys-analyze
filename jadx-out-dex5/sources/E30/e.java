package E30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e extends D30.a {
    public java.util.ArrayList<E30.a> f;
    public java.util.ArrayList<E30.a> g;
    public float h;
    public float i;
    public int j;
    public int k;
    public int l;
    public int m;
    public double n;
    public int o;

    public e(float f, float f2) {
        super(1, new int[]{32}, 0, 32, 32);
        this.f = new java.util.ArrayList<>();
        this.g = new java.util.ArrayList<>();
        this.h = Float.POSITIVE_INFINITY;
        this.i = Float.NEGATIVE_INFINITY;
        if (f2 > f) {
            this.f.add(new E30.b(f, f2, java.awt.Color.black, java.awt.Color.white));
        } else {
            this.f.add(new E30.b(f2, f, java.awt.Color.white, java.awt.Color.black));
        }
    }

    public static /* synthetic */ int i(E30.a aVar, E30.a aVar2) {
        return aVar.e() == aVar2.e() ? java.lang.Double.compare(aVar.a(), aVar2.a()) : java.lang.Double.compare(aVar.e(), aVar2.e());
    }

    @Override // D30.a
    public void b(b30.j jVar, int[] iArr, int i, int i2) throws Z20.h, java.io.IOException {
        float fIntBitsToFloat = java.lang.Float.intBitsToFloat(iArr[0]);
        java.util.Iterator<E30.a> it = this.g.iterator();
        while (it.hasNext()) {
            E30.a next = it.next();
            if (next.d(fIntBitsToFloat)) {
                jVar.j(i, i2, next.b(fIntBitsToFloat));
                return;
            }
        }
        if (java.lang.Float.isNaN(fIntBitsToFloat)) {
            return;
        }
        if (fIntBitsToFloat < this.h) {
            this.h = fIntBitsToFloat;
            this.j = i;
            this.k = i2;
        }
        if (fIntBitsToFloat > this.i) {
            this.i = fIntBitsToFloat;
            this.l = i;
            this.m = i2;
        }
        this.o++;
        this.n += fIntBitsToFloat;
        java.util.Iterator<E30.a> it2 = this.g.iterator();
        while (it2.hasNext()) {
            E30.a next2 = it2.next();
            if (next2.d(fIntBitsToFloat)) {
                jVar.j(i, i2, next2.b(fIntBitsToFloat));
                return;
            }
        }
        java.util.Iterator<E30.a> it3 = this.f.iterator();
        while (it3.hasNext()) {
            E30.a next3 = it3.next();
            if (next3.d(fIntBitsToFloat)) {
                jVar.j(i, i2, next3.b(fIntBitsToFloat));
                return;
            }
        }
    }

    public float d() {
        return this.i;
    }

    public int[] e() {
        return new int[]{this.l, this.m};
    }

    public float f() {
        int i = this.o;
        if (i == 0) {
            return 0.0f;
        }
        return (float) (this.n / i);
    }

    public float g() {
        return this.h;
    }

    public int[] h() {
        return new int[]{this.j, this.k};
    }

    public int j(float f) {
        java.util.Iterator<E30.a> it = this.g.iterator();
        while (it.hasNext()) {
            E30.a next = it.next();
            if (next.d(f)) {
                return next.b(f);
            }
        }
        if (java.lang.Float.isNaN(f)) {
            return 0;
        }
        java.util.Iterator<E30.a> it2 = this.f.iterator();
        while (it2.hasNext()) {
            E30.a next2 = it2.next();
            if (next2.d(f)) {
                return next2.b(f);
            }
        }
        return 0;
    }

    public e(java.util.List<E30.a> list) {
        super(1, new int[]{32}, 0, 32, 32);
        this.f = new java.util.ArrayList<>();
        this.g = new java.util.ArrayList<>();
        this.h = Float.POSITIVE_INFINITY;
        this.i = Float.NEGATIVE_INFINITY;
        if (list != null && !list.isEmpty()) {
            for (E30.a aVar : list) {
                if (aVar.c()) {
                    this.g.add(aVar);
                } else {
                    this.f.add(aVar);
                }
            }
            java.util.Comparator<? super E30.a> comparator = new java.util.Comparator() { // from class: E30.d
                @Override // java.util.Comparator
                public final int compare(java.lang.Object obj, java.lang.Object obj2) {
                    return E30.e.i((E30.a) obj, (E30.a) obj2);
                }
            };
            this.f.sort(comparator);
            this.g.sort(comparator);
            return;
        }
        throw new java.lang.IllegalArgumentException("Palette entries list must be non-null and non-empty");
    }
}
