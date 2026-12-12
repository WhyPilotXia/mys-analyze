package com.mihoyo.hyperion.views.common.pagestatus;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class c implements fs.InterfaceC0944a {

    @D60.l
    public static final com.mihoyo.hyperion.views.common.pagestatus.c.a d = new com.mihoyo.hyperion.views.common.pagestatus.c.a(null);
    public static final int e = 8;

    @D60.m
    public com.mihoyo.hyperion.views.common.pagestatus.e a;

    @D60.m
    public com.mihoyo.hyperion.views.common.pagestatus.f b;

    @D60.m
    public kotlin.jvm.functions.Function0<Ky.N0> c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @D60.l
        public final com.mihoyo.hyperion.views.common.pagestatus.c a(@D60.l kotlin.jvm.functions.Function1<? super com.mihoyo.hyperion.views.common.pagestatus.c, Ky.N0> function1) {
            kotlin.jvm.internal.K.p(function1, "body");
            com.mihoyo.hyperion.views.common.pagestatus.c cVar = new com.mihoyo.hyperion.views.common.pagestatus.c(null);
            function1.invoke(cVar);
            return cVar;
        }

        public a() {
        }
    }

    public /* synthetic */ c(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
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

    public c() {
    }
}
