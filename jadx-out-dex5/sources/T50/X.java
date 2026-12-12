package T50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class X implements java.lang.AutoCloseable {
    public final java.util.List<T50.U> a;
    public final java.util.List<X50.u> b;

    public X(int i) {
        this.a = new java.util.ArrayList(i);
        this.b = new java.util.ArrayList(i);
    }

    public static T50.X b(T50.M m, java.util.List<T50.U> list) throws java.io.IOException {
        T50.X x = new T50.X(list.size());
        try {
            for (T50.U u : list) {
                x.a.add(u);
                x.b.add(u.l(m));
            }
            return x;
        } catch (java.lang.Throwable th) {
            x.close();
            throw th;
        }
    }

    public java.util.List<T50.U> a() {
        return java.util.Collections.unmodifiableList(this.a);
    }

    public java.util.List<X50.u> c() {
        return java.util.Collections.unmodifiableList(this.b);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        java.util.Iterator<X50.u> it = this.b.iterator();
        while (it.hasNext()) {
            try {
                it.next().close();
            } catch (java.io.IOException unused) {
            }
        }
    }
}
