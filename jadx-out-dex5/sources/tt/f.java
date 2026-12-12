package tt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class f {

    @D60.l
    public final tt.InterfaceC1607b a;

    @D60.m
    public tt.f b;

    public f(@D60.l tt.InterfaceC1607b interfaceC1607b) {
        kotlin.jvm.internal.K.p(interfaceC1607b, "segment");
        this.a = interfaceC1607b;
    }

    @D60.m
    public final tt.f a() {
        return this.b;
    }

    @D60.l
    public final tt.InterfaceC1607b b() {
        return this.a;
    }

    public final int c() {
        int i = 1;
        for (tt.f fVar = this.b; fVar != null; fVar = fVar.b) {
            i++;
        }
        return i;
    }

    public final void d(@D60.m tt.f fVar) {
        this.b = fVar;
    }
}
