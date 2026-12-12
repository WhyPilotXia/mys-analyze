package wt;

/* renamed from: wt.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1851a {

    @D60.l
    public final wt.e a;

    @Zy.f(c = "com.mihoyo.router.core.internal.tables.BaseTable$runOnBackground$1", f = "BaseTable.kt", i = {}, l = {19}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: wt.a$a, reason: collision with other inner class name */
    public static final class C0183a extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super Ky.N0>, java.lang.Object> {
        public int a;
        public final /* synthetic */ kotlin.jvm.functions.Function1<Wy.f<? super Ky.N0>, java.lang.Object> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0183a(kotlin.jvm.functions.Function1<? super Wy.f<? super Ky.N0>, ? extends java.lang.Object> function1, Wy.f<? super wt.C1851a.C0183a> fVar) {
            super(2, fVar);
            this.b = function1;
        }

        @D60.l
        public final Wy.f<Ky.N0> create(@D60.m java.lang.Object obj, @D60.l Wy.f<?> fVar) {
            return new wt.C1851a.C0183a(this.b, fVar);
        }

        @D60.m
        public final java.lang.Object invoke(@D60.l W00.T t, @D60.m Wy.f<? super Ky.N0> fVar) {
            return create(t, fVar).invokeSuspend(Ky.N0.a);
        }

        @D60.m
        public final java.lang.Object invokeSuspend(@D60.l java.lang.Object obj) {
            java.lang.Object objL = Yy.d.l();
            int i = this.a;
            if (i == 0) {
                Ky.f0.n(obj);
                kotlin.jvm.functions.Function1<Wy.f<? super Ky.N0>, java.lang.Object> function1 = this.b;
                this.a = 1;
                if (function1.invoke(this) == objL) {
                    return objL;
                }
            } else {
                if (i != 1) {
                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ky.f0.n(obj);
            }
            return Ky.N0.a;
        }
    }

    @Zy.f(c = "com.mihoyo.router.core.internal.tables.BaseTable$runOnBackgroundAsync$1", f = "BaseTable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: wt.a$b */
    public static final class b extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super Ky.N0>, java.lang.Object> {
        public int a;
        public final /* synthetic */ kotlin.jvm.functions.Function0<Ky.N0> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(kotlin.jvm.functions.Function0<Ky.N0> function0, Wy.f<? super wt.C1851a.b> fVar) {
            super(2, fVar);
            this.b = function0;
        }

        @D60.l
        public final Wy.f<Ky.N0> create(@D60.m java.lang.Object obj, @D60.l Wy.f<?> fVar) {
            return new wt.C1851a.b(this.b, fVar);
        }

        @D60.m
        public final java.lang.Object invoke(@D60.l W00.T t, @D60.m Wy.f<? super Ky.N0> fVar) {
            return create(t, fVar).invokeSuspend(Ky.N0.a);
        }

        @D60.m
        public final java.lang.Object invokeSuspend(@D60.l java.lang.Object obj) {
            Yy.d.l();
            if (this.a != 0) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ky.f0.n(obj);
            this.b.invoke();
            return Ky.N0.a;
        }
    }

    public C1851a(@D60.l wt.e eVar) {
        kotlin.jvm.internal.K.p(eVar, "dataProvider");
        this.a = eVar;
    }

    @D60.l
    public final Wy.j a() {
        return this.a.l();
    }

    @D60.l
    public final android.app.Application d() {
        return this.a.o();
    }

    public final void e(@D60.l kotlin.jvm.functions.Function1<? super Wy.f<? super Ky.N0>, ? extends java.lang.Object> function1) {
        kotlin.jvm.internal.K.p(function1, "block");
        W00.i.e(nt.j.b(), a(), (W00.V) null, new wt.C1851a.C0183a(function1, null), 2, (java.lang.Object) null);
    }

    public final void f(@D60.l kotlin.jvm.functions.Function0<Ky.N0> function0) {
        kotlin.jvm.internal.K.p(function0, "block");
        W00.i.b(nt.j.b(), a(), (W00.V) null, new wt.C1851a.b(function0, null), 2, (java.lang.Object) null);
    }
}
