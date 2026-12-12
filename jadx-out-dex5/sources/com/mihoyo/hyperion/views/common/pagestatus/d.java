package com.mihoyo.hyperion.views.common.pagestatus;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class d implements fs.InterfaceC0944a {

    @D60.l
    public static final com.mihoyo.hyperion.views.common.pagestatus.d.a f = new com.mihoyo.hyperion.views.common.pagestatus.d.a(null);
    public static final int g = 8;

    @D60.m
    public com.mihoyo.hyperion.views.common.pagestatus.e a;

    @D60.m
    public com.mihoyo.hyperion.views.common.pagestatus.f b;

    @D60.m
    public kotlin.jvm.functions.Function0<Ky.N0> c;
    public boolean d;

    @D60.m
    public com.mihoyo.hyperion.views.common.pagestatus.g e;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @D60.l
        public final com.mihoyo.hyperion.views.common.pagestatus.d a(@D60.l kotlin.jvm.functions.Function1<? super com.mihoyo.hyperion.views.common.pagestatus.d, Ky.N0> function1) {
            kotlin.jvm.internal.K.p(function1, "body");
            com.mihoyo.hyperion.views.common.pagestatus.d dVar = new com.mihoyo.hyperion.views.common.pagestatus.d(null);
            function1.invoke(dVar);
            return dVar;
        }

        public a() {
        }
    }

    public /* synthetic */ d(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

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

    @D60.m
    public final com.mihoyo.hyperion.views.common.pagestatus.g g() {
        return this.e;
    }

    public final boolean h() {
        return this.d;
    }

    public final void i(boolean z) {
        this.d = z;
    }

    public final void j(@D60.m com.mihoyo.hyperion.views.common.pagestatus.g gVar) {
        this.e = gVar;
    }

    public d() {
        this.d = true;
    }
}
