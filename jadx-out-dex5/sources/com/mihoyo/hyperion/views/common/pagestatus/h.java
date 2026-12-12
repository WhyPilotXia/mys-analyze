package com.mihoyo.hyperion.views.common.pagestatus;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class h<T extends fs.InterfaceC0944a> {
    public static final int c = 8;

    @D60.l
    public final T a;

    @D60.m
    public java.lang.String b;

    @x0.v(parameters = 1)
    public static final class a extends com.mihoyo.hyperion.views.common.pagestatus.h<fs.C0943E> {

        @D60.l
        public static final com.mihoyo.hyperion.views.common.pagestatus.h.a d = new com.mihoyo.hyperion.views.common.pagestatus.h.a();
        public static final int e = 0;

        public a() {
            super(new fs.C0943E(), null);
        }
    }

    @x0.v(parameters = 1)
    public static final class b extends com.mihoyo.hyperion.views.common.pagestatus.h<com.mihoyo.hyperion.views.common.pagestatus.b> {
        public static final int d = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@D60.l com.mihoyo.hyperion.views.common.pagestatus.b bVar) {
            super(bVar, null);
            kotlin.jvm.internal.K.p(bVar, "config");
        }
    }

    @x0.v(parameters = 1)
    public static final class c extends com.mihoyo.hyperion.views.common.pagestatus.h<com.mihoyo.hyperion.views.common.pagestatus.c> {
        public static final int d = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@D60.l com.mihoyo.hyperion.views.common.pagestatus.c cVar) {
            super(cVar, null);
            kotlin.jvm.internal.K.p(cVar, "config");
        }
    }

    @x0.v(parameters = 1)
    public static final class d extends com.mihoyo.hyperion.views.common.pagestatus.h<com.mihoyo.hyperion.views.common.pagestatus.d> {
        public static final int d = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@D60.l com.mihoyo.hyperion.views.common.pagestatus.d dVar) {
            super(dVar, null);
            kotlin.jvm.internal.K.p(dVar, "config");
        }

        @Override // com.mihoyo.hyperion.views.common.pagestatus.h
        public boolean equals(@D60.m java.lang.Object obj) {
            com.mihoyo.hyperion.views.common.pagestatus.h.d dVar = obj instanceof com.mihoyo.hyperion.views.common.pagestatus.h.d ? (com.mihoyo.hyperion.views.common.pagestatus.h.d) obj : null;
            return super.equals(obj) && (dVar != null ? kotlin.jvm.internal.K.g(dVar.a().g(), a().g()) : false);
        }
    }

    @x0.v(parameters = 1)
    public static final class e extends com.mihoyo.hyperion.views.common.pagestatus.h<fs.InterfaceC0944a> {
        public static final int d = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(@D60.l fs.InterfaceC0944a interfaceC0944a) {
            super(interfaceC0944a, null);
            kotlin.jvm.internal.K.p(interfaceC0944a, "config");
        }
    }

    public /* synthetic */ h(fs.InterfaceC0944a interfaceC0944a, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC0944a);
    }

    @D60.l
    public final T a() {
        return this.a;
    }

    @D60.m
    public final java.lang.String b() {
        return this.b;
    }

    public final void c(@D60.m java.lang.String str) {
        this.b = str;
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (!super.equals(obj)) {
            if (!kotlin.jvm.internal.K.g(getClass().getName(), obj != null ? obj.getClass().getName() : null)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        java.lang.String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public h(T t) {
        this.a = t;
    }
}
