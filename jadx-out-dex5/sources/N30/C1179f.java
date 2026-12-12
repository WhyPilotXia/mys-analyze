package n30;

/* renamed from: n30.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1179f {
    public static final java.util.Comparator<n30.C1179f> c = java.util.Comparator.comparingInt(new java.util.function.ToIntFunction() { // from class: n30.e
        @Override // java.util.function.ToIntFunction
        public final int applyAsInt(java.lang.Object obj) {
            return n30.C1179f.d((n30.C1179f) obj);
        }
    });
    public final n30.InterfaceC1180g a;
    public final java.lang.String b;

    public C1179f(n30.InterfaceC1180g interfaceC1180g, java.lang.String str) {
        this.a = interfaceC1180g;
        this.b = str;
    }

    public static /* synthetic */ int d(n30.C1179f c1179f) {
        return c1179f.a.getType();
    }

    public java.lang.String b() {
        return this.a.getName();
    }

    public java.lang.String c() {
        return this.b;
    }
}
