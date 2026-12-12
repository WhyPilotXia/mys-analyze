package U50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class Z0 {
    public static final e60.r.b<U50.Z0> d = new e60.r.b() { // from class: U50.Y0
        @Override // e60.r.b
        public final java.lang.Object a(e60.r rVar) {
            return U50.Z0.a(rVar);
        }
    };
    public final int a;
    public final boolean b;
    public final boolean c;

    public Z0(e60.r rVar) {
        this.a = ((e60.C0807x) rVar.l(e60.C0807x.f)).c();
        this.b = rVar.p(e60.C0802s.a, "fsyncobjectfiles", false);
        this.c = rVar.p(e60.C0802s.a, "fsyncreffiles", false);
    }

    public static /* synthetic */ U50.Z0 a(e60.r rVar) {
        return new U50.Z0(rVar);
    }

    public int b() {
        return this.a;
    }

    public boolean c() {
        return this.b;
    }

    public boolean d() {
        return this.c;
    }
}
