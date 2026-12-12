package J60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class b extends J60.d {
    public final java.util.ArrayList<J60.d> a;
    public int b;

    public static final class a extends J60.b {
        public a(java.util.Collection<J60.d> collection) {
            super(collection);
        }

        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            for (int i = this.b - 1; i >= 0; i--) {
                if (!this.a.get(i).a(jVar, jVar2)) {
                    return false;
                }
            }
            return true;
        }

        public java.lang.String toString() {
            return G60.f.k(this.a, "");
        }

        public a(J60.d... dVarArr) {
            this(java.util.Arrays.asList(dVarArr));
        }
    }

    public b() {
        this.b = 0;
        this.a = new java.util.ArrayList<>();
    }

    public void b(J60.d dVar) {
        this.a.set(this.b - 1, dVar);
    }

    @javax.annotation.Nullable
    public J60.d c() {
        int i = this.b;
        if (i > 0) {
            return this.a.get(i - 1);
        }
        return null;
    }

    public void d() {
        this.b = this.a.size();
    }

    public b(java.util.Collection<J60.d> collection) {
        this();
        this.a.addAll(collection);
        d();
    }

    /* renamed from: J60.b$b, reason: collision with other inner class name */
    public static final class C0041b extends J60.b {
        public C0041b(java.util.Collection<J60.d> collection) {
            if (this.b > 1) {
                this.a.add(new J60.b.a(collection));
            } else {
                this.a.addAll(collection);
            }
            d();
        }

        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            for (int i = 0; i < this.b; i++) {
                if (this.a.get(i).a(jVar, jVar2)) {
                    return true;
                }
            }
            return false;
        }

        public void e(J60.d dVar) {
            this.a.add(dVar);
            d();
        }

        public java.lang.String toString() {
            return G60.f.k(this.a, org.slf4j.helpers.c.f);
        }

        public C0041b(J60.d... dVarArr) {
            this(java.util.Arrays.asList(dVarArr));
        }

        public C0041b() {
        }
    }
}
