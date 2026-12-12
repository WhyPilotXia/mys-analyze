package ys;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nWebLoadStateReportImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebLoadStateReportImpl.kt\ncom/mihoyo/hyperion/web2/monitor/WebLoadStateReportImpl\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,252:1\n216#2,2:253\n216#2,2:255\n*S KotlinDebug\n*F\n+ 1 WebLoadStateReportImpl.kt\ncom/mihoyo/hyperion/web2/monitor/WebLoadStateReportImpl\n*L\n140#1:253,2\n208#1:255,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class f implements ys.InterfaceC1907a {

    @D60.l
    public static final ys.f.a A = new ys.f.a(null);
    public static final int B = 8;

    @D60.l
    public static final java.lang.String C = "webview_tti_v2";

    @D60.l
    public static final java.lang.String D = "webview_experiment_tti";

    @D60.l
    public final java.lang.String b;

    @D60.l
    public final java.lang.String c;

    @D60.l
    public final ys.InterfaceC1907a.b d;
    public boolean e;
    public boolean f;

    @D60.l
    public java.util.Map<java.lang.String, java.lang.Double> g;
    public double h;

    @D60.l
    public java.lang.String i;

    @D60.l
    public java.lang.String j;

    @D60.l
    public java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> k;
    public boolean l;
    public long m;
    public long n;
    public double o;
    public long p;
    public double q;
    public long r;
    public long s;

    @D60.l
    public final android.os.Handler t;
    public volatile boolean u;
    public boolean v;

    @D60.m
    public Hu.t w;
    public int x;
    public int y;

    @D60.l
    public final java.lang.Runnable z;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public f(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l ys.InterfaceC1907a.b bVar) {
        kotlin.jvm.internal.K.p(str, "url");
        kotlin.jvm.internal.K.p(str2, "clearUrl");
        kotlin.jvm.internal.K.p(bVar, "action");
        this.b = str;
        this.c = str2;
        this.d = bVar;
        this.g = Ny.o0.z();
        this.i = "";
        this.j = "";
        this.k = new java.util.concurrent.ConcurrentHashMap<>();
        this.t = new android.os.Handler(android.os.Looper.getMainLooper());
        this.z = new java.lang.Runnable() { // from class: ys.e
            @Override // java.lang.Runnable
            public final void run() {
                ys.f.h(this.a);
            }
        };
    }

    public static final void h(ys.f fVar) {
        fVar.z();
    }

    @Override // ys.InterfaceC1907a
    public void A(boolean z) {
        this.e = z;
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        this.m = jCurrentTimeMillis;
        this.n = jCurrentTimeMillis;
        this.s = jCurrentTimeMillis;
    }

    public final java.lang.String b(java.lang.String str) {
        if (JA.P.O3(str)) {
            return "";
        }
        java.lang.String string = android.net.Uri.parse(str).buildUpon().clearQuery().fragment(null).build().toString();
        kotlin.jvm.internal.K.o(string, "toString(...)");
        return string;
    }

    public final org.json.JSONObject c(ys.InterfaceC1907a.c cVar) throws org.json.JSONException {
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        for (java.util.Map.Entry<java.lang.String, java.lang.Object> entry : this.k.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        jSONObject.put("url", this.b);
        if (cVar != null) {
            jSONObject.put("jump_from_url", cVar.f());
        }
        return jSONObject;
    }

    public final java.util.HashMap<java.lang.String, java.lang.Double> d() {
        java.util.HashMap<java.lang.String, java.lang.Double> map = new java.util.HashMap<>();
        long j = this.m;
        java.lang.Double dValueOf = java.lang.Double.valueOf(0.0d);
        map.put("total_cost", java.lang.Double.valueOf(j > 0 ? this.q - j : 0.0d));
        map.put("fcp", java.lang.Double.valueOf(this.o));
        int i = this.x;
        if (i != 0) {
            map.put("web_cache_resource_count", java.lang.Double.valueOf(i));
            map.put("web_cache_local_resource_rate", java.lang.Double.valueOf((this.y * 100) / this.x));
        } else {
            map.put("web_cache_resource_count", dValueOf);
            map.put("web_cache_local_resource_rate", dValueOf);
        }
        map.put("create_webview_cost", java.lang.Double.valueOf(this.n - this.m));
        long j2 = this.r - this.p;
        map.put("webview_load_cost", java.lang.Double.valueOf(j2 > 0 ? j2 : 0.0d));
        map.putAll(this.g);
        return map;
    }

    @D60.l
    public final java.lang.String e() {
        return this.b;
    }

    public final void f() {
        if (this.u) {
            return;
        }
        this.u = true;
        g(C);
        if (v()) {
            g(D);
        }
    }

    public final void g(java.lang.String str) {
        java.lang.String strF;
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("report " + this.b);
        o().b(this);
        this.t.removeCallbacks(this.z);
        ys.InterfaceC1907a.c cVarA = o().a(this);
        Ky.V vA = Ky.r0.a("url_path", u());
        Ky.V vA2 = Ky.r0.a("hit_pool_cache", java.lang.String.valueOf(this.e));
        Ky.V vA3 = Ky.r0.a("hit_offline_cache", java.lang.String.valueOf(v()));
        Ky.V vA4 = Ky.r0.a(Xs.h.w, this.j);
        Ky.V vA5 = Ky.r0.a(Xs.h.v, this.i);
        Ky.V vA6 = Ky.r0.a("isSuccess", java.lang.String.valueOf(this.l));
        Ky.V vA7 = Ky.r0.a(Xs.h.u, java.lang.String.valueOf(this.l));
        Ky.V vA8 = Ky.r0.a("jump_count", java.lang.String.valueOf(cVarA != null ? cVarA.e() : 0));
        if (cVarA == null || (strF = cVarA.f()) == null) {
            strF = "";
        }
        aq.a.f(str, Ny.o0.M(new Ky.V[]{vA, vA2, vA3, vA4, vA5, vA6, vA7, vA8, Ky.r0.a("jump_from_url_path", b(strF))}), d(), c(cVarA));
    }

    @Override // ys.InterfaceC1907a
    public void l() {
        this.v = true;
        if (this.u) {
            return;
        }
        if (this.q <= 0.0d) {
            double dCurrentTimeMillis = this.h;
            if (dCurrentTimeMillis <= 0.0d) {
                dCurrentTimeMillis = java.lang.System.currentTimeMillis();
            }
            this.q = dCurrentTimeMillis;
        }
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("report by close page");
        f();
    }

    @Override // ys.InterfaceC1907a
    public void m(boolean z) {
        this.e = z;
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        this.n = jCurrentTimeMillis;
        this.s = jCurrentTimeMillis;
    }

    @Override // ys.InterfaceC1907a
    public void n(double d) {
        this.o = d;
    }

    @Override // ys.InterfaceC1907a
    @D60.l
    public ys.InterfaceC1907a.b o() {
        return this.d;
    }

    @Override // ys.InterfaceC1907a
    public void p(boolean z) {
        this.f = z;
    }

    @Override // ys.InterfaceC1907a
    public void q() {
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("onWebLoadEnd");
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        this.r = jCurrentTimeMillis;
        this.s = jCurrentTimeMillis;
        this.l = true;
        this.t.postDelayed(this.z, 10000L);
    }

    @Override // ys.InterfaceC1907a
    public void r(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "errorCode");
        kotlin.jvm.internal.K.p(str2, "errorMsg");
        if (this.u) {
            return;
        }
        this.i = str;
        this.j = str2;
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        this.s = jCurrentTimeMillis;
        this.q = jCurrentTimeMillis;
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("report by error " + str + ", errorMsg " + str2);
        f();
    }

    @Override // ys.InterfaceC1907a
    public void s(long j, boolean z) {
        if (this.u) {
            return;
        }
        this.q = j;
        this.s = j;
        this.l = z;
        Hu.t tVar = this.w;
        if (tVar != null) {
            java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
            for (java.util.Map.Entry entry : tVar.i().b().entrySet()) {
                java.lang.String str = (java.lang.String) entry.getKey();
                Hu.n.a aVar = (Hu.n.a) entry.getValue();
                stringBuffer.append(str + ": " + ((aVar.a().get() * 100) / aVar.b()) + "%\n");
            }
            eh.d.b.h(eh.a.c, "Prefetch命中率: " + ((java.lang.Object) stringBuffer), (java.lang.String) null, 2, (java.lang.Object) null);
        }
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("report by onWebFinishBridgeReceived " + j + org.eclipse.jgit.transport.M.c + z);
        f();
    }

    @Override // ys.InterfaceC1907a
    public void t(@D60.l java.util.Map<java.lang.String, java.lang.Double> map, double d) {
        kotlin.jvm.internal.K.p(map, "ttiData");
        this.g = map;
        Hu.t tVar = this.w;
        if (tVar != null) {
            this.x = tVar.i().c().get();
            int i = tVar.i().a().get();
            this.y = i;
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("totalCountInWhiteList " + this.x + ", interceptCountInWhiteList " + i);
        }
        this.h = d;
        if (d - this.s > 0.0d) {
            this.s = (long) d;
        }
    }

    @Override // ys.InterfaceC1907a
    @D60.l
    public java.lang.String u() {
        return this.c;
    }

    @Override // ys.InterfaceC1907a
    public boolean v() {
        return this.f;
    }

    @Override // ys.InterfaceC1907a
    public void w(boolean z) {
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        this.p = jCurrentTimeMillis;
        this.s = jCurrentTimeMillis;
        p(z);
    }

    @Override // ys.InterfaceC1907a
    public void x() {
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        this.m = jCurrentTimeMillis;
        this.s = jCurrentTimeMillis;
    }

    @Override // ys.InterfaceC1907a
    public void y(@D60.l Hu.t tVar) {
        kotlin.jvm.internal.K.p(tVar, "webViewWrapper");
        this.w = tVar;
    }

    @Override // ys.InterfaceC1907a
    public void z() {
        if (this.u) {
            return;
        }
        if (this.q <= 0.0d) {
            this.q = this.s;
        }
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("report by timeout");
        f();
    }
}
