package X50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class v implements e60.l0 {
    public final java.util.concurrent.locks.Lock a;
    public final X50.j b;
    public final java.lang.String c;

    public v(java.util.concurrent.locks.Lock lock, X50.j jVar, java.lang.String str) {
        this.a = lock;
        this.b = jVar;
        this.c = str;
    }

    @Override // e60.l0
    public e60.k0 a(int i) throws java.io.IOException {
        this.a.lock();
        try {
            X50.e eVarZ = this.b.z(this.c);
            while (eVarZ.d() && i >= 0) {
                if (i == 0) {
                    return eVarZ.b();
                }
                i--;
            }
            this.a.unlock();
            return null;
        } finally {
            this.a.unlock();
        }
    }

    @Override // e60.l0
    public e60.k0 b() throws java.io.IOException {
        this.a.lock();
        try {
            X50.e eVarZ = this.b.z(this.c);
            return eVarZ.d() ? eVarZ.b() : null;
        } finally {
            this.a.unlock();
        }
    }

    @Override // e60.l0
    public java.util.List<e60.k0> c(int i) throws java.io.IOException {
        this.a.lock();
        try {
            X50.e eVarZ = this.b.z(this.c);
            java.util.ArrayList arrayList = new java.util.ArrayList();
            while (eVarZ.d() && arrayList.size() < i) {
                arrayList.add(eVarZ.b());
            }
            return arrayList;
        } finally {
            this.a.unlock();
        }
    }

    @Override // e60.l0
    public java.util.List<e60.k0> d() throws java.io.IOException {
        return c(Integer.MAX_VALUE);
    }
}
