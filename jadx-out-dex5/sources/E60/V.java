package e60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class V implements java.lang.AutoCloseable {
    public static final int b = -1;
    public int a;

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class a<T> implements e60.InterfaceC0784c<T> {

        /* JADX INFO: Incorrect field signature: TT; */
        public e60.M a;
        public final /* synthetic */ java.util.Iterator c;

        public a(java.util.Iterator it) {
            this.c = it;
        }

        @Override // e60.InterfaceC0784c
        public e60.M a() {
            return this.a;
        }

        @Override // e60.InterfaceC0788e
        public boolean cancel(boolean z) {
            return true;
        }

        /* JADX WARN: Incorrect return type in method signature: ()TT; */
        @Override // e60.InterfaceC0784c
        public e60.M getCurrent() {
            return this.a;
        }

        @Override // e60.InterfaceC0784c
        public boolean next() throws java.io.IOException {
            if (!this.c.hasNext()) {
                return false;
            }
            this.a = (e60.M) this.c.next();
            return true;
        }

        @Override // e60.InterfaceC0784c
        public e60.U open() throws java.io.IOException {
            return e60.V.this.X(this.a, -1);
        }

        @Override // e60.InterfaceC0788e
        public void release() {
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class b<T> implements e60.InterfaceC0786d<T> {

        /* JADX INFO: Incorrect field signature: TT; */
        public e60.M a;
        public long b;
        public final /* synthetic */ java.util.Iterator d;

        public b(java.util.Iterator it) {
            this.d = it;
        }

        @Override // e60.InterfaceC0786d
        public e60.M a() {
            return this.a;
        }

        @Override // e60.InterfaceC0788e
        public boolean cancel(boolean z) {
            return true;
        }

        /* JADX WARN: Incorrect return type in method signature: ()TT; */
        @Override // e60.InterfaceC0786d
        public e60.M getCurrent() {
            return this.a;
        }

        @Override // e60.InterfaceC0786d
        public long getSize() {
            return this.b;
        }

        @Override // e60.InterfaceC0786d
        public boolean next() throws java.io.IOException {
            if (!this.d.hasNext()) {
                return false;
            }
            e60.M m = (e60.M) this.d.next();
            this.a = m;
            this.b = e60.V.this.s(m, -1);
            return true;
        }

        @Override // e60.InterfaceC0788e
        public void release() {
        }
    }

    public static abstract class c extends e60.V {
        @Override // e60.V
        public boolean B(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
            return m0().B(abstractC0782b);
        }

        @Override // e60.V
        public boolean P(e60.AbstractC0782b abstractC0782b, int i) throws java.io.IOException {
            return m0().P(abstractC0782b, i);
        }

        @Override // e60.V
        public e60.V Q() {
            return m0().Q();
        }

        @Override // e60.V
        public <T extends e60.M> e60.InterfaceC0784c<T> R(java.lang.Iterable<T> iterable, boolean z) {
            return m0().R(iterable, z);
        }

        @Override // e60.V
        public e60.U V(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
            return m0().V(abstractC0782b);
        }

        @Override // e60.V
        public e60.U X(e60.AbstractC0782b abstractC0782b, int i) throws java.io.IOException {
            return m0().X(abstractC0782b, i);
        }

        @Override // e60.V
        public java.util.Collection<e60.M> a0(e60.C0780a c0780a) throws java.io.IOException {
            return m0().a0(c0780a);
        }

        @Override // e60.V, java.lang.AutoCloseable
        public void close() {
            m0().close();
        }

        @Override // e60.V
        public e60.C0780a g(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
            return m0().g(abstractC0782b);
        }

        @Override // e60.V
        public e60.C0780a j(e60.AbstractC0782b abstractC0782b, int i) throws java.io.IOException {
            return m0().j(abstractC0782b, i);
        }

        @Override // e60.V
        public void k0(boolean z) {
            m0().k0(z);
        }

        public abstract e60.V m0();

        @Override // e60.V
        public e60.InterfaceC0794j o() throws java.io.IOException {
            return m0().o();
        }

        @Override // e60.V
        @A50.b
        public e60.T r() {
            return m0().r();
        }

        @Override // e60.V
        public long s(e60.AbstractC0782b abstractC0782b, int i) throws java.io.IOException {
            return m0().s(abstractC0782b, i);
        }

        @Override // e60.V
        public <T extends e60.M> e60.InterfaceC0786d<T> w(java.lang.Iterable<T> iterable, boolean z) {
            return m0().w(iterable, z);
        }

        @Override // e60.V
        public java.util.Set<e60.M> x() throws java.io.IOException {
            return m0().x();
        }
    }

    public boolean B(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        return P(abstractC0782b, -1);
    }

    public boolean P(e60.AbstractC0782b abstractC0782b, int i) throws java.io.IOException {
        try {
            X(abstractC0782b, i);
            return true;
        } catch (H50.C0260v unused) {
            return false;
        }
    }

    public abstract e60.V Q();

    public <T extends e60.M> e60.InterfaceC0784c<T> R(java.lang.Iterable<T> iterable, boolean z) {
        return new e60.V.a(iterable.iterator());
    }

    public e60.U V(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        return X(abstractC0782b, -1);
    }

    public abstract e60.U X(e60.AbstractC0782b abstractC0782b, int i) throws java.io.IOException;

    public abstract java.util.Collection<e60.M> a0(e60.C0780a c0780a) throws java.io.IOException;

    @Override // java.lang.AutoCloseable
    public abstract void close();

    public e60.C0780a g(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        return j(abstractC0782b, 7);
    }

    public e60.C0780a j(e60.AbstractC0782b abstractC0782b, int i) throws java.io.IOException {
        if (i == 40) {
            return e60.C0780a.b(abstractC0782b);
        }
        e60.C0780a c0780aA = abstractC0782b.a(i);
        java.util.Collection<e60.M> collectionA0 = a0(c0780aA);
        while (1 < collectionA0.size() && i < 40) {
            i++;
            e60.C0780a c0780aA2 = abstractC0782b.a(i);
            java.util.ArrayList arrayList = new java.util.ArrayList(8);
            for (e60.M m : collectionA0) {
                if (c0780aA2.m(m) == 0) {
                    arrayList.add(m);
                }
            }
            if (1 < arrayList.size()) {
                c0780aA = c0780aA2;
                collectionA0 = arrayList;
            } else {
                collectionA0 = a0(c0780aA2);
                c0780aA = c0780aA2;
            }
        }
        return c0780aA;
    }

    public void k0(boolean z) {
    }

    public void l0(int i) {
        this.a = i;
    }

    public e60.InterfaceC0794j o() throws java.io.IOException {
        return null;
    }

    @A50.b
    public e60.T r() {
        return null;
    }

    public long s(e60.AbstractC0782b abstractC0782b, int i) throws java.io.IOException {
        return X(abstractC0782b, i).g();
    }

    public <T extends e60.M> e60.InterfaceC0786d<T> w(java.lang.Iterable<T> iterable, boolean z) {
        return new e60.V.b(iterable.iterator());
    }

    public abstract java.util.Set<e60.M> x() throws java.io.IOException;

    public int z() {
        return this.a;
    }
}
