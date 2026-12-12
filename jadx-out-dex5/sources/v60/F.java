package v60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class F<V> {
    public static final float d = 0.75f;
    public v60.F.a<V>[] a = b(64);
    public int b;
    public int c;

    public static class a<V> {
        public final long a;
        public V b;
        public v60.F.a<V> c;

        public a(long j, V v) {
            this.a = j;
            this.b = v;
        }
    }

    public F() {
        this.c = (int) (r0.length * 0.75f);
    }

    public static final <V> v60.F.a<V>[] b(int i) {
        return new v60.F.a[i];
    }

    public boolean a(long j) {
        return c(j) != null;
    }

    public V c(long j) {
        for (v60.F.a<V> aVar = this.a[e(j)]; aVar != null; aVar = aVar.c) {
            if (aVar.a == j) {
                return aVar.b;
            }
        }
        return null;
    }

    public final void d() {
        v60.F.a<V>[] aVarArr = this.a;
        this.a = b(aVarArr.length << 1);
        this.c = (int) (r2.length * 0.75f);
        for (v60.F.a<V> aVar : aVarArr) {
            while (aVar != null) {
                v60.F.a<V> aVar2 = aVar.c;
                f(aVar);
                aVar = aVar2;
            }
        }
    }

    public final int e(long j) {
        int i = (int) j;
        return (((i >>> 13) ^ (i >>> 21)) ^ (i >>> 1)) & (this.a.length - 1);
    }

    public final void f(v60.F.a<V> aVar) {
        int iE = e(aVar.a);
        v60.F.a<V>[] aVarArr = this.a;
        aVar.c = aVarArr[iE];
        aVarArr[iE] = aVar;
    }

    public V g(long j, V v) {
        for (v60.F.a<V> aVar = this.a[e(j)]; aVar != null; aVar = aVar.c) {
            if (aVar.a == j) {
                V v2 = aVar.b;
                aVar.b = v;
                return v2;
            }
        }
        int i = this.b + 1;
        this.b = i;
        if (i == this.c) {
            d();
        }
        f(new v60.F.a<>(j, v));
        return null;
    }

    public V h(long j) {
        v60.F.a<V> aVar = null;
        for (v60.F.a<V> aVar2 = this.a[e(j)]; aVar2 != null; aVar2 = aVar2.c) {
            if (aVar2.a == j) {
                if (aVar == null) {
                    this.a[e(j)] = aVar2.c;
                } else {
                    aVar.c = aVar2.c;
                }
                this.b--;
                return aVar2.b;
            }
            aVar = aVar2;
        }
        return null;
    }
}
