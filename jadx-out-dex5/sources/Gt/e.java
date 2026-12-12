package Gt;

@kotlin.jvm.internal.r0({"SMAP\nHoYoFlagApiClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HoYoFlagApiClient.kt\ncom/mihoyo/sdk/featureflag/network/HoYoFlagApiClient\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 builders.kt\nio/ktor/client/request/BuildersKt\n+ 4 builders.kt\nio/ktor/client/request/BuildersKt$get$4\n+ 5 HttpClientCall.kt\nio/ktor/client/call/HttpClientCallKt\n+ 6 Type.kt\nio/ktor/util/reflect/TypeKt\n*L\n1#1,61:1\n1#2:62\n547#3,4:63\n359#3:67\n551#3,2:68\n553#3:71\n205#3,2:72\n43#3:74\n549#4:70\n162#5:75\n69#6:76\n84#6,8:77\n*S KotlinDebug\n*F\n+ 1 HoYoFlagApiClient.kt\ncom/mihoyo/sdk/featureflag/network/HoYoFlagApiClient\n*L\n50#1:63,4\n50#1:67\n50#1:68,2\n50#1:71\n50#1:72,2\n50#1:74\n50#1:70\n50#1:75\n50#1:76\n50#1:77,8\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class e {

    @D60.l
    public final com.mihoyo.sdk.featureflag.HoYoFeatureFlagConfig a;

    @D60.l
    public final x10.c b;

    @D60.l
    public final Pw.c c;

    @Zy.f(c = "com.mihoyo.sdk.featureflag.network.HoYoFlagApiClient", f = "HoYoFlagApiClient.kt", i = {}, l = {A30.f.t1, 74}, m = "fetchFlags", n = {}, s = {})
    public static final class a extends Zy.d {
        public /* synthetic */ java.lang.Object a;
        public int c;

        public a(Wy.f<? super Gt.e.a> fVar) {
            super(fVar);
        }

        @D60.m
        public final java.lang.Object invokeSuspend(@D60.l java.lang.Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            return Gt.e.this.i(this);
        }
    }

    public e(@D60.l com.mihoyo.sdk.featureflag.HoYoFeatureFlagConfig hoYoFeatureFlagConfig, @D60.m Sw.b bVar) {
        kotlin.jvm.internal.K.p(hoYoFeatureFlagConfig, "config");
        this.a = hoYoFeatureFlagConfig;
        this.b = x10.A.b((x10.c) null, new kotlin.jvm.functions.Function1() { // from class: Gt.c
            public final java.lang.Object invoke(java.lang.Object obj) {
                return Gt.e.k((x10.g) obj);
            }
        }, 1, (java.lang.Object) null);
        this.c = (bVar != null ? new Pw.c(bVar, (Pw.j) null, 2, (kotlin.jvm.internal.DefaultConstructorMarker) null) : Gt.i.d()).e(new kotlin.jvm.functions.Function1() { // from class: Gt.d
            public final java.lang.Object invoke(java.lang.Object obj) {
                return Gt.e.e(this.a, (Pw.j) obj);
            }
        });
    }

    public static final Ky.N0 e(final Gt.e eVar, Pw.j jVar) {
        kotlin.jvm.internal.K.p(jVar, "$this$config");
        jVar.r(Zw.e.k(), new kotlin.jvm.functions.Function1() { // from class: Gt.a
            public final java.lang.Object invoke(java.lang.Object obj) {
                return Gt.e.f(this.a, (Zw.b) obj);
            }
        });
        jVar.r(Vw.m0.s(), new kotlin.jvm.functions.Function1() { // from class: Gt.b
            public final java.lang.Object invoke(java.lang.Object obj) {
                return Gt.e.g(this.a, (Vw.j0) obj);
            }
        });
        return Ky.N0.a;
    }

    public static final Ky.N0 f(Gt.e eVar, Zw.b bVar) {
        kotlin.jvm.internal.K.p(bVar, "$this$install");
        xx.e.e(bVar, eVar.b, (lx.m) null, 2, (java.lang.Object) null);
        return Ky.N0.a;
    }

    public static final Ky.N0 g(Gt.e eVar, Vw.j0 j0Var) {
        kotlin.jvm.internal.K.p(j0Var, "$this$install");
        j0Var.g(java.lang.Long.valueOf(eVar.a.getTimeoutMs()));
        j0Var.f(java.lang.Long.valueOf(eVar.a.getTimeoutMs()));
        return Ky.N0.a;
    }

    public static final Ky.N0 k(x10.g gVar) {
        kotlin.jvm.internal.K.p(gVar, "$this$Json");
        gVar.J(true);
        gVar.K(true);
        gVar.F(true);
        return Ky.N0.a;
    }

    public final void h() {
        this.c.close();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|2|(2:4|(1:6)(1:7))(0)|8|(1:(1:(2:12|(2:27|28)(2:29|30))(2:13|14))(1:15))(2:16|(1:18))|19|31|20|23|(1:25)|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0073, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @D60.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object i(@D60.l Wy.f<? super com.mihoyo.sdk.featureflag.model.HoYoFlagData> fVar) {
        Gt.e.a aVar;
        if (fVar instanceof Gt.e.a) {
            aVar = (Gt.e.a) fVar;
            int i = aVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.c = i - Integer.MIN_VALUE;
            } else {
                aVar = new Gt.e.a(fVar);
            }
        }
        java.lang.Object objD = aVar.a;
        java.lang.Object objL = Yy.d.l();
        int i2 = aVar.c;
        if (i2 == 0) {
            Ky.f0.n(objD);
            Pw.c cVar = this.c;
            java.lang.String baseUrl = this.a.getBaseUrl();
            fx.y yVar = new fx.y();
            fx.D.p(yVar, baseUrl);
            yVar.q(lx.l0.b.c());
            hx.g gVar = new hx.g(yVar, cVar);
            aVar.c = 1;
            objD = gVar.d(aVar);
            if (objD == objL) {
                return objL;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ky.f0.n(objD);
                if (objD == null) {
                    return (com.mihoyo.sdk.featureflag.model.HoYoFlagData) objD;
                }
                throw new java.lang.NullPointerException("null cannot be cast to non-null type com.mihoyo.sdk.featureflag.model.HoYoFlagData");
            }
            Ky.f0.n(objD);
        }
        Qw.f fVarW = ((hx.c) objD).w();
        vz.d dVarD = kotlin.jvm.internal.l0.d(com.mihoyo.sdk.featureflag.model.HoYoFlagData.class);
        vz.s sVarA = kotlin.jvm.internal.l0.A(com.mihoyo.sdk.featureflag.model.HoYoFlagData.class);
        Jx.b bVar = new Jx.b(dVarD, sVarA);
        aVar.c = 2;
        objD = fVarW.b(bVar, aVar);
        if (objD == objL) {
            return objL;
        }
        if (objD == null) {
        }
    }

    @D60.l
    public final x10.c j() {
        return this.b;
    }

    public /* synthetic */ e(com.mihoyo.sdk.featureflag.HoYoFeatureFlagConfig hoYoFeatureFlagConfig, Sw.b bVar, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(hoYoFeatureFlagConfig, (i & 2) != 0 ? null : bVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(@D60.l com.mihoyo.sdk.featureflag.HoYoFeatureFlagConfig hoYoFeatureFlagConfig) {
        this(hoYoFeatureFlagConfig, null);
        kotlin.jvm.internal.K.p(hoYoFeatureFlagConfig, "config");
    }
}
