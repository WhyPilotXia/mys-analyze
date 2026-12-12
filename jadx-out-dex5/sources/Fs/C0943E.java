package fs;

@x0.v(parameters = 0)
/* renamed from: fs.E, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0943E implements fs.InterfaceC0944a {
    public static final int d = 8;

    @D60.m
    public com.mihoyo.hyperion.views.common.pagestatus.e a;

    @D60.m
    public com.mihoyo.hyperion.views.common.pagestatus.f b;

    @D60.m
    public kotlin.jvm.functions.Function0<Ky.N0> c;

    @Override // fs.InterfaceC0944a
    public void a(@D60.m com.mihoyo.hyperion.views.common.pagestatus.f fVar) {
        this.b = fVar;
    }

    @Override // fs.InterfaceC0944a
    public void b(@D60.m com.mihoyo.hyperion.views.common.pagestatus.e eVar) {
        this.a = eVar;
    }

    @Override // fs.InterfaceC0944a
    public void c(@D60.m kotlin.jvm.functions.Function0<Ky.N0> function0) {
        this.c = function0;
    }

    @Override // fs.InterfaceC0944a
    @D60.m
    public com.mihoyo.hyperion.views.common.pagestatus.e d() {
        return this.a;
    }

    @Override // fs.InterfaceC0944a
    @D60.m
    public com.mihoyo.hyperion.views.common.pagestatus.f e() {
        return this.b;
    }

    @Override // fs.InterfaceC0944a
    @D60.m
    public kotlin.jvm.functions.Function0<Ky.N0> f() {
        return this.c;
    }
}
