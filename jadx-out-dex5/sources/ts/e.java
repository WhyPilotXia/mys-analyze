package ts;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nWebApplication.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebApplication.kt\ncom/mihoyo/hyperion/web2/cachewrapper/WebApplication\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 RetrofitClient.kt\ncom/mihoyo/hyperion/net/RetrofitClient\n*L\n1#1,153:1\n1878#2,3:154\n161#3:157\n*S KotlinDebug\n*F\n+ 1 WebApplication.kt\ncom/mihoyo/hyperion/web2/cachewrapper/WebApplication\n*L\n144#1:154,3\n38#1:157\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class e implements Wk.e {
    public static final int c = 8;

    @D60.l
    public final kotlin.Lazy a = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: ts.b
        public final java.lang.Object invoke() {
            return ts.e.j();
        }
    });

    @D60.l
    public final kotlin.Lazy b = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: ts.c
        public final java.lang.Object invoke() {
            return ts.e.p();
        }
    });

    public static final class a implements Hu.c {
        public a() {
        }

        public java.lang.Object a(java.lang.String str, Wy.f<? super com.mihoyo.sora.web.webcache.WebCacheDataResponseInfo<Hu.g>> fVar) {
            return ts.e.this.m().a(str, fVar);
        }

        public long b() {
            return com.mihoyo.hyperion.manager.AppConfig.get().getH5PreloadQueryGapMin();
        }

        public okhttp3.OkHttpClient c(okhttp3.OkHttpClient.a aVar) {
            kotlin.jvm.internal.K.p(aVar, "builder");
            return bn.f.a(aVar);
        }

        public com.google.gson.Gson d() {
            return Me.e.b();
        }

        public void e(okhttp3.OkHttpClient.a aVar) {
            kotlin.jvm.internal.K.p(aVar, "builder");
            Me.d.a(aVar).c(new mn.t(true, false, 2, (kotlin.jvm.internal.DefaultConstructorMarker) null)).r(new nn.a(Ny.G.k(new nn.e(false, (kotlin.jvm.functions.Function0) null, 3, (kotlin.jvm.internal.DefaultConstructorMarker) null))));
        }

        public void f(java.lang.String str) {
            kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.e(str);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: Ju.c */
        public java.lang.String g(java.lang.String str, Hu.g.a.a aVar) throws Ju.c {
            kotlin.jvm.internal.K.p(str, "regex");
            kotlin.jvm.internal.K.p(aVar, "prefetch");
            int iHashCode = str.hashCode();
            if (iHashCode != -1459497673) {
                if (iHashCode != -1459497642) {
                    if (iHashCode == -1458611011 && str.equals("_{aid}")) {
                        return ts.e.this.i();
                    }
                } else if (str.equals("_{DS2}")) {
                    return ts.e.this.l(aVar);
                }
            } else if (str.equals("_{DS1}")) {
                return ts.e.this.k();
            }
            throw new Ju.c(str);
        }

        public long h() {
            return Hu.c.a.c(this);
        }

        public java.util.Map<java.lang.String, java.lang.String> i() {
            return Re.l0.a.t();
        }

        public boolean isLogin() {
            return Qq.e.a.k0();
        }

        public void j(java.lang.String str) {
            kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i(str);
        }

        public java.lang.Object k(Wy.f<? super com.mihoyo.sora.web.webcache.WebCacheDataResponseInfo<Hu.f>> fVar) {
            return ts.e.this.m().b(fVar);
        }

        public void logD(java.lang.String str) {
            kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(str);
        }
    }

    public static final void h(android.app.Application application, ts.e eVar) {
        Hu.i.f.a(new Hu.j(application, new Hu.b(true, true, false), eVar.new a()));
    }

    public static final ts.InterfaceC1605a j() {
        return (ts.InterfaceC1605a) bn.A.a.n(ts.InterfaceC1605a.class);
    }

    public static final android.os.Handler p() {
        return new android.os.Handler(android.os.Looper.getMainLooper());
    }

    public void afterOnAttachBaseContext(@D60.l android.content.Context context) {
        Wk.e.a.a(this, context);
    }

    public void afterOnConfigurationChanged(@D60.l android.app.Application application, @D60.l android.content.res.Configuration configuration) {
        Wk.e.a.b(this, application, configuration);
    }

    public void afterOnCreate(@D60.l final android.app.Application application) {
        kotlin.jvm.internal.K.p(application, "application");
        Wk.e.a.c(this, application);
        n().post(new java.lang.Runnable() { // from class: ts.d
            @Override // java.lang.Runnable
            public final void run() {
                ts.e.h(application, this);
            }
        });
    }

    public void afterOnLowMemory(@D60.l android.app.Application application) {
        Wk.e.a.d(this, application);
    }

    public void afterOnTerminate(@D60.l android.app.Application application) {
        Wk.e.a.e(this, application);
    }

    public void afterOnTrimMemory(@D60.l android.app.Application application, int i) {
        Wk.e.a.f(this, application, i);
    }

    public void beforeOnAttachBaseContext(@D60.l android.content.Context context) {
        Wk.e.a.g(this, context);
    }

    public void beforeOnConfigurationChanged(@D60.l android.app.Application application, @D60.l android.content.res.Configuration configuration) {
        Wk.e.a.h(this, application, configuration);
    }

    public void beforeOnCreate(@D60.l android.app.Application application) {
        Wk.e.a.i(this, application);
    }

    public void beforeOnLowMemory(@D60.l android.app.Application application) {
        Wk.e.a.j(this, application);
    }

    public void beforeOnTerminate(@D60.l android.app.Application application) {
        Wk.e.a.k(this, application);
    }

    public void beforeOnTrimMemory(@D60.l android.app.Application application, int i) {
        Wk.e.a.l(this, application, i);
    }

    public final java.lang.String i() {
        return Qq.e.a.B();
    }

    public final java.lang.String k() {
        java.lang.String strA2222 = com.mihoyo.hyperion.net.bbbbb.a2222(bn.a.a.b(mf.n.a.d()));
        kotlin.jvm.internal.K.o(strA2222, "a2222(...)");
        return strA2222;
    }

    public final java.lang.String l(Hu.g.a.a aVar) {
        java.lang.String strB5555 = com.mihoyo.hyperion.net.aaaaa.b5555(aVar.l(), o(aVar.o()));
        kotlin.jvm.internal.K.o(strB5555, "b5555(...)");
        return strB5555;
    }

    public final ts.InterfaceC1605a m() {
        return (ts.InterfaceC1605a) this.a.getValue();
    }

    public final android.os.Handler n() {
        return (android.os.Handler) this.b.getValue();
    }

    public final java.lang.String o(java.util.Map<java.lang.String, java.lang.String> map) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        int i = 0;
        for (java.lang.Object obj : Ny.S.t5(map.keySet())) {
            int i2 = i + 1;
            if (i < 0) {
                Ny.H.Z();
            }
            java.lang.String str = (java.lang.String) obj;
            if (i != 0) {
                sb.append(Y30.i.b);
            }
            sb.append(str);
            sb.append("=");
            sb.append(map.get(str));
            i = i2;
        }
        java.lang.String string = sb.toString();
        kotlin.jvm.internal.K.o(string, "toString(...)");
        return string;
    }
}
