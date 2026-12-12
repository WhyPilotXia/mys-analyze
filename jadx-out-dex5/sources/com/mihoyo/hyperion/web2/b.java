package com.mihoyo.hyperion.web2;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class b {
    public static boolean c;
    public static boolean d;

    @D60.l
    public static final com.mihoyo.hyperion.web2.b a = new com.mihoyo.hyperion.web2.b();

    @D60.l
    public static final com.mihoyo.hyperion.web2.b.a b = new com.mihoyo.hyperion.web2.b.a(false, false, false, false, false, false, 63, null);

    @D60.l
    public static final yi.j.a e = new yi.j.a() { // from class: qs.K0
        public final void onThemeChanged(yi.y yVar) {
            com.mihoyo.hyperion.web2.b.r(yVar);
        }
    };

    @D60.l
    public static final java.lang.Class<? extends xs.AbstractC1873a>[] f = {ws.C1800a.class, ws.C1822l.class, ws.C1832q.class, ws.C1837t.class, ws.C1839u.class, ws.C1843w.class, ws.C1849z.class, ws.C1797F.class, ws.C1798G.class, ws.I.class, ws.J.class, ws.V.class, ws.C1813g0.class, ws.C1821k0.class, ws.C1831p0.class, ws.C1836s0.class, ws.C1842v0.class, ws.C1850z0.class, ws.H0.class, ws.N0.class, ws.S0.class, ws.V0.class, ws.i1.class, ws.e1.class, zp.y.class, ws.A0.class, ws.C1803b0.class, hg.d.class, ws.y1.class, ws.w1.class, ws.C1840u0.class, ws.z1.class, com.mihoyo.hyperion.web2.jsBridge.ClipboardMethodImpl.class, ws.j1.class, ws.W0.class, ws.r1.class, ws.a1.class};

    @D60.l
    public static final java.lang.Class<? extends Au.b>[] g = {vs.C1766b.class, vs.d.class};

    public static final class a implements java.io.Serializable {
        public boolean a;
        public boolean b;
        public boolean c;
        public boolean d;
        public boolean e;
        public boolean f;

        public a() {
            this(false, false, false, false, false, false, 63, null);
        }

        public static /* synthetic */ com.mihoyo.hyperion.web2.b.a b(com.mihoyo.hyperion.web2.b.a aVar, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                z = aVar.a;
            }
            if ((i & 2) != 0) {
                z2 = aVar.b;
            }
            boolean z7 = z2;
            if ((i & 4) != 0) {
                z3 = aVar.c;
            }
            boolean z8 = z3;
            if ((i & 8) != 0) {
                z4 = aVar.d;
            }
            boolean z9 = z4;
            if ((i & 16) != 0) {
                z5 = aVar.e;
            }
            boolean z10 = z5;
            if ((i & 32) != 0) {
                z6 = aVar.f;
            }
            return aVar.a(z, z7, z8, z9, z10, z6);
        }

        @D60.l
        public final com.mihoyo.hyperion.web2.b.a a(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
            return new com.mihoyo.hyperion.web2.b.a(z, z2, z3, z4, z5, z6);
        }

        public final boolean c() {
            return this.a;
        }

        public final boolean d() {
            return this.c;
        }

        public final boolean e() {
            return this.b;
        }

        public final boolean f() {
            return this.d;
        }

        public final boolean g() {
            return this.e;
        }

        public final boolean h() {
            return this.f;
        }

        public final void i(boolean z) {
            this.a = z;
        }

        public final void j(boolean z) {
            this.c = z;
        }

        public final void k(boolean z) {
            this.b = z;
        }

        public final void l(boolean z) {
            this.d = z;
        }

        public final void m(boolean z) {
            this.e = z;
        }

        public final void n(boolean z) {
            this.f = z;
        }

        @D60.l
        public final Du.a o() {
            Du.a aVar = new Du.a();
            aVar.h(this.a);
            aVar.l(this.b);
            aVar.j(this.c);
            aVar.n(this.d);
            aVar.p(this.e);
            aVar.r(this.f);
            return aVar;
        }

        public a(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
            this.a = z;
            this.b = z2;
            this.c = z3;
            this.d = z4;
            this.e = z5;
            this.f = z6;
        }

        public /* synthetic */ a(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? false : z4, (i & 16) != 0 ? false : z5, (i & 32) != 0 ? false : z6);
        }
    }

    @kotlin.jvm.internal.r0({"SMAP\nWebConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebConfig.kt\ncom/mihoyo/hyperion/web2/WebConfig$WebInitTask\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,258:1\n13472#2,2:259\n*S KotlinDebug\n*F\n+ 1 WebConfig.kt\ncom/mihoyo/hyperion/web2/WebConfig$WebInitTask\n*L\n228#1:259,2\n*E\n"})
    /* renamed from: com.mihoyo.hyperion.web2.b$b, reason: collision with other inner class name */
    public static final class C0099b extends Ee.c {

        /* renamed from: com.mihoyo.hyperion.web2.b$b$a */
        public static final class a extends Du.c {

            /* renamed from: com.mihoyo.hyperion.web2.b$b$a$a, reason: collision with other inner class name */
            public static final class C0100a implements Du.c.a {
                public void a(android.content.Context context) {
                    kotlin.jvm.internal.K.p(context, "context");
                }
            }

            public java.lang.String a() {
                return "miHoYoBBS";
            }

            public java.util.Map<java.lang.String, java.lang.String> b() {
                return com.mihoyo.hyperion.web2.b.a.h();
            }

            public Du.c.a c() {
                return new com.mihoyo.hyperion.web2.b.C0099b.a.C0100a();
            }

            public java.lang.String[] d() {
                return vs.C1766b.a.a();
            }

            public Du.c.b e() {
                return Du.c.b.SCROLL;
            }

            public Du.c.c f() {
                return new bg.e();
            }

            public Du.c.d g() {
                return Du.c.d.WEB_CORE_SYS;
            }

            public Du.a h() {
                return com.mihoyo.hyperion.web2.b.a.j().o();
            }

            public boolean i(java.lang.String str) {
                return vs.C1766b.a.b(str);
            }
        }

        public static final yu.f c(android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "context");
            yu.f fVarF = qs.Q0.a.f(context, qs.Q0.c);
            return fVarF == null ? new com.mihoyo.sora.web.core.sys.CommWebView(context) : fVarF;
        }

        public static final yu.f d(android.content.Context context, java.lang.String str) {
            kotlin.jvm.internal.K.p(context, "context");
            kotlin.jvm.internal.K.p(str, "type");
            return kotlin.jvm.internal.K.g(str, qs.Q0.c) ? new com.mihoyo.sora.web.core.sys.CommWebView(context) : new com.mihoyo.sora.web.core.sys.CommWebView(context);
        }

        public void run() {
            if (com.mihoyo.hyperion.web2.b.a.k()) {
                return;
            }
            com.mihoyo.hyperion.web2.b.c = true;
            com.mihoyo.hyperion.utils.JsonParserInitHelper.INSTANCE.init();
            Du.d.a.i(new com.mihoyo.hyperion.web2.b.C0099b.a(), new kotlin.jvm.functions.Function1() { // from class: qs.L0
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.mihoyo.hyperion.web2.b.C0099b.c((android.content.Context) obj);
                }
            });
            for (java.lang.Class cls : com.mihoyo.hyperion.web2.b.f) {
                zu.d.a.c(cls);
            }
            zu.d.a.d(new Au.a((java.util.List) null, 1, (kotlin.jvm.internal.DefaultConstructorMarker) null).q(com.mihoyo.hyperion.web2.b.g));
            java.util.HashMap mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a(qs.Q0.c, 1)});
            qs.Q0 q0 = qs.Q0.a;
            q0.g(Re.p.b(), mapM, new kotlin.jvm.functions.Function2() { // from class: qs.M0
                public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                    return com.mihoyo.hyperion.web2.b.C0099b.d((android.content.Context) obj, (java.lang.String) obj2);
                }
            });
            com.mihoyo.hyperion.web2.b.a.l();
            q0.j();
        }
    }

    public static /* synthetic */ void p(com.mihoyo.hyperion.web2.b bVar, android.content.Context context, java.lang.String str, com.mihoyo.hyperion.web2.b.a aVar, boolean z, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            aVar = null;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        bVar.o(context, str, aVar, z);
    }

    public static final void r(yi.y yVar) {
        kotlin.jvm.internal.K.p(yVar, "it");
        qs.Q0.a.i();
    }

    public final void f() {
        if (c) {
            return;
        }
        new com.mihoyo.hyperion.web2.b.C0099b().run();
    }

    public final java.util.Map<java.lang.String, java.lang.String> g() {
        return bg.c.a.d();
    }

    @D60.l
    public final java.util.Map<java.lang.String, java.lang.String> h() {
        return g();
    }

    @D60.l
    public final Ee.c i() {
        return new com.mihoyo.hyperion.web2.b.C0099b();
    }

    @D60.l
    public final com.mihoyo.hyperion.web2.b.a j() {
        return b;
    }

    public final boolean k() {
        return c;
    }

    public final void l() {
        yi.j jVar = yi.j.a;
        if (!jVar.E() || d) {
            return;
        }
        yi.j.k(jVar, e, false, 2, (java.lang.Object) null);
        d = true;
    }

    public final void m(@D60.l android.content.Context context, @D60.l com.mihoyo.hyperion.game.center.bean.GameOrderBean gameOrderBean, @D60.l java.lang.String str, @D60.l Ji.k0.a aVar, boolean z, boolean z2) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(gameOrderBean, "data");
        kotlin.jvm.internal.K.p(str, "url");
        kotlin.jvm.internal.K.p(aVar, "action");
        com.mihoyo.hyperion.game.center.ui.GameWebViewActivity2.a.b(com.mihoyo.hyperion.game.center.ui.GameWebViewActivity2.V2, context, gameOrderBean, str, aVar, z, z2, (java.lang.String) null, 64, (java.lang.Object) null);
    }

    @Ky.l(message = "该方法已被废弃，使用MiHoYoWebView，请直接使用后述方式", replaceWith = @Ky.c0(expression = "MiHoYoWebActivity.start(context, url)", imports = {}))
    public final void o(@D60.l android.content.Context context, @D60.l java.lang.String str, @D60.m com.mihoyo.hyperion.web2.b.a aVar, boolean z) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "url");
        com.mihoyo.hyperion.web2.MiHoYoWebActivity.U.c(context, str);
    }

    public final void q() {
        Gu.c.a.k();
    }
}
