package f50;

@Lw.m
/* renamed from: f50.P, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0876P {
    public static final /* synthetic */ boolean b = false;
    public final java.util.Set<f50.C0876P.a<?>> a = java.util.Collections.newSetFromMap(new java.util.WeakHashMap());

    /* renamed from: f50.P$a */
    public static class a<T> {
        public static final /* synthetic */ boolean b = false;
        public T a;

        public final void b() {
            this.a = null;
        }

        public T c() {
            return this.a;
        }

        public a(T payload) {
            this.a = payload;
        }
    }

    public void a() {
        java.util.Iterator<f50.C0876P.a<?>> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
        this.a.clear();
    }

    public <T> f50.C0876P.a<T> b(T payload) {
        f50.C0876P.a<T> aVar = new f50.C0876P.a<>(payload);
        this.a.add(aVar);
        return aVar;
    }

    public void c(f50.C0876P.a<?> ref) {
        if (this.a.contains(ref)) {
            ref.b();
            this.a.remove(ref);
        }
    }
}
