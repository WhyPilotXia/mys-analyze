package Yr;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nVideoUploadPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoUploadPresenter.kt\ncom/mihoyo/hyperion/video/upload/VideoUploadPresenter\n+ 2 RetrofitClient.kt\ncom/mihoyo/hyperion/net/RetrofitClient\n*L\n1#1,347:1\n161#2:348\n*S KotlinDebug\n*F\n+ 1 VideoUploadPresenter.kt\ncom/mihoyo/hyperion/video/upload/VideoUploadPresenter\n*L\n62#1:348\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class P extends Fs.d {

    @D60.l
    public static final Yr.P.a k = new Yr.P.a(null);
    public static final int l = 8;
    public static final int m = 10;
    public static final long n = 3000;

    @D60.l
    public final Yr.A a;

    @D60.l
    public final java.lang.String b;
    public final boolean c;

    @D60.l
    public final kotlin.Lazy d;

    @D60.l
    public java.lang.String e;
    public boolean f;

    @D60.m
    public java.lang.String g;

    @D60.l
    public final com.mihoyo.hyperion.video.api.VideoApiService h;

    @D60.l
    public final kotlin.Lazy i;

    @D60.l
    public final Yr.C0466a j;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public static final class b implements Jr.InterfaceC0292d {
        public final /* synthetic */ java.lang.String b;
        public final /* synthetic */ com.luck.picture.lib.entity.LocalMedia c;

        public b(java.lang.String str, com.luck.picture.lib.entity.LocalMedia localMedia) {
            this.b = str;
            this.c = localMedia;
        }

        @Override // Jr.InterfaceC0292d
        public void a(java.lang.String str) {
            java.lang.String strU = "";
            kotlin.jvm.internal.K.p(str, "errorMsg");
            Yr.P.this.f = false;
            Zr.h.a.a("upload failed errorMsg: " + str);
            Yr.P.this.I().d(str);
            try {
                Yr.P p = Yr.P.this;
                java.lang.String str2 = this.b;
                if (str2 == null) {
                    str2 = "";
                }
                android.net.Uri uri = android.net.Uri.parse(str2);
                kotlin.jvm.internal.K.o(uri, "parse(...)");
                Q10.z zVarE = p.E(uri, Re.p.b());
                strU = p.U(zVarE != null ? zVarE.k() : null);
            } catch (java.lang.Throwable unused) {
            }
            java.lang.String str3 = strU;
            Ps.b bVarH = Yr.P.this.H();
            java.lang.String strF = Yr.P.this.F();
            int width = this.c.getWidth();
            int height = this.c.getHeight();
            long duration = this.c.getDuration();
            java.lang.Long picSize = this.c.getPicSize();
            kotlin.jvm.internal.K.o(picSize, "getPicSize(...)");
            bVarH.c(new com.mihoyo.metrics.bean.VideoUploadMetricsData(width, height, duration, strF, false, str3, null, str, picSize.longValue()));
        }

        @Override // Jr.InterfaceC0292d
        public void b(java.lang.String str) {
            java.lang.String strU = "";
            kotlin.jvm.internal.K.p(str, "videoId");
            Yr.P.this.f = false;
            Yr.P p = Yr.P.this;
            p.w(str, p.e);
            try {
                Yr.P p2 = Yr.P.this;
                java.lang.String str2 = this.b;
                if (str2 == null) {
                    str2 = "";
                }
                android.net.Uri uri = android.net.Uri.parse(str2);
                kotlin.jvm.internal.K.o(uri, "parse(...)");
                Q10.z zVarE = p2.E(uri, Re.p.b());
                strU = p2.U(zVarE != null ? zVarE.k() : null);
            } catch (java.lang.Throwable unused) {
            }
            java.lang.String str3 = strU;
            Ps.b bVarH = Yr.P.this.H();
            java.lang.String strF = Yr.P.this.F();
            int width = this.c.getWidth();
            int height = this.c.getHeight();
            long duration = this.c.getDuration();
            java.lang.Long picSize = this.c.getPicSize();
            kotlin.jvm.internal.K.o(picSize, "getPicSize(...)");
            bVarH.c(new com.mihoyo.metrics.bean.VideoUploadMetricsData(width, height, duration, strF, true, str3, null, null, picSize.longValue()));
        }

        @Override // Jr.InterfaceC0292d
        public void c(long j, float f) {
            Yr.P.this.f = true;
            Yr.P.this.I().f((int) j, f);
        }

        @Override // Jr.InterfaceC0292d
        public void d() {
            Jr.InterfaceC0292d.a.a(this);
        }

        @Override // Jr.InterfaceC0292d
        public void e(java.lang.String str) {
            java.lang.String strU = "";
            kotlin.jvm.internal.K.p(str, "videoId");
            Yr.P.this.f = false;
            Yr.P p = Yr.P.this;
            p.w(str, p.e);
            try {
                Yr.P p2 = Yr.P.this;
                java.lang.String str2 = this.b;
                if (str2 == null) {
                    str2 = "";
                }
                android.net.Uri uri = android.net.Uri.parse(str2);
                kotlin.jvm.internal.K.o(uri, "parse(...)");
                Q10.z zVarE = p2.E(uri, Re.p.b());
                strU = p2.U(zVarE != null ? zVarE.k() : null);
            } catch (java.lang.Throwable unused) {
            }
            java.lang.String str3 = strU;
            Ps.b bVarH = Yr.P.this.H();
            int width = this.c.getWidth();
            java.lang.String strF = Yr.P.this.F();
            int height = this.c.getHeight();
            long duration = this.c.getDuration();
            java.lang.Long picSize = this.c.getPicSize();
            kotlin.jvm.internal.K.o(picSize, "getPicSize(...)");
            bVarH.c(new com.mihoyo.metrics.bean.VideoUploadMetricsData(width, height, duration, strF, true, str3, null, null, picSize.longValue()));
        }
    }

    public /* synthetic */ P(Yr.A a2, java.lang.String str, boolean z, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(a2, str, (i & 4) != 0 ? false : z);
    }

    public static final Wx.G A(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        kotlin.jvm.internal.K.p(obj, "p0");
        return (Wx.G) function1.invoke(obj);
    }

    public static final Ky.N0 B(Yr.P p, com.mihoyo.hyperion.net.model.bean.CommonResponseInfo commonResponseInfo) {
        p.a.b(((com.mihoyo.hyperion.model.bean.vo.VideoPreUploadBean) commonResponseInfo.getData()).getVideo_id());
        return Ky.N0.a;
    }

    public static final boolean C(Yr.P p, int i, java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        if (i > 16000) {
            com.mihoyo.hyperion.utils.AppUtils.INSTANCE.showToast(str);
        }
        Yr.A.a.a(p.a, null, 1, null);
        return true;
    }

    public static /* synthetic */ void K(Yr.P p, int i, java.lang.String str, androidx.appcompat.app.AppCompatActivity appCompatActivity, int i2, java.lang.Object obj) {
        if ((i2 & 4) != 0) {
            appCompatActivity = null;
        }
        p.J(i, str, appCompatActivity);
    }

    public static final Ky.N0 O(Yr.P p, com.luck.picture.lib.entity.LocalMedia localMedia, com.mihoyo.hyperion.net.model.bean.CommonResponseInfo commonResponseInfo) {
        kotlin.jvm.internal.K.p(commonResponseInfo, "it");
        p.H().e();
        p.V(((com.mihoyo.hyperion.model.bean.vo.VideoPreUploadBean) commonResponseInfo.getData()).getToken(), p.g, ((com.mihoyo.hyperion.model.bean.vo.VideoPreUploadBean) commonResponseInfo.getData()).getCallback_args(), localMedia);
        return Ky.N0.a;
    }

    public static final boolean P(Yr.P p, androidx.appcompat.app.AppCompatActivity appCompatActivity, int i, java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        p.J(i, str, appCompatActivity);
        return true;
    }

    public static final Wx.G Q(Yr.P p, java.io.File file, com.luck.picture.lib.entity.LocalMedia localMedia, com.mihoyo.hyperion.net.model.bean.CommonResponseInfo commonResponseInfo) {
        kotlin.jvm.internal.K.p(commonResponseInfo, "it");
        if (((com.mihoyo.hyperion.model.bean.vo.VideoPreUploadBean) commonResponseInfo.getData()).is_exist()) {
            Wx.B bM3 = Wx.B.m3(commonResponseInfo);
            kotlin.jvm.internal.K.m(bM3);
            return bM3;
        }
        com.mihoyo.hyperion.video.api.VideoApiService videoApiService = p.h;
        long length = file.length();
        long duration = localMedia.getDuration();
        java.lang.String name = file.getName();
        kotlin.jvm.internal.K.o(name, "getName(...)");
        return videoApiService.requestUploadToken(length, duration, name, p.e, p.G());
    }

    public static final Wx.G R(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        kotlin.jvm.internal.K.p(obj, "p0");
        return (Wx.G) function1.invoke(obj);
    }

    public static final Ky.N0 S(Yr.P p, com.luck.picture.lib.entity.LocalMedia localMedia, com.mihoyo.hyperion.net.model.bean.CommonResponseInfo commonResponseInfo) {
        if (((com.mihoyo.hyperion.model.bean.vo.VideoPreUploadBean) commonResponseInfo.getData()).is_exist()) {
            p.a.b(((com.mihoyo.hyperion.model.bean.vo.VideoPreUploadBean) commonResponseInfo.getData()).getVideo_id());
        } else {
            p.H().f();
            p.V(((com.mihoyo.hyperion.model.bean.vo.VideoPreUploadBean) commonResponseInfo.getData()).getToken(), p.g, ((com.mihoyo.hyperion.model.bean.vo.VideoPreUploadBean) commonResponseInfo.getData()).getCallback_args(), localMedia);
        }
        return Ky.N0.a;
    }

    public static final boolean T(Yr.P p, androidx.appcompat.app.AppCompatActivity appCompatActivity, int i, java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        p.J(i, str, appCompatActivity);
        return true;
    }

    public static final java.lang.String W() {
        return "1";
    }

    public static final Ps.b X() {
        return new Ps.b();
    }

    public static final Wx.G x(final kotlin.jvm.internal.k0.f fVar, Wx.B b2) {
        kotlin.jvm.internal.K.p(b2, "it");
        final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: Yr.B
            public final java.lang.Object invoke(java.lang.Object obj) {
                return Yr.P.y(fVar, (java.lang.Throwable) obj);
            }
        };
        return b2.l2(new fy.o() { // from class: Yr.G
            public final java.lang.Object apply(java.lang.Object obj) {
                return Yr.P.z(function1, obj);
            }
        });
    }

    public static final Wx.G y(kotlin.jvm.internal.k0.f fVar, java.lang.Throwable th) {
        kotlin.jvm.internal.K.p(th, "e");
        if ((th instanceof Be.a) && ((Be.a) th).a() == 16010) {
            return Wx.B.f2(th);
        }
        int i = fVar.a + 1;
        fVar.a = i;
        return i < 10 ? Wx.B.P6(n, java.util.concurrent.TimeUnit.MILLISECONDS) : Wx.B.f2(th);
    }

    public static final Wx.G z(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        kotlin.jvm.internal.K.p(obj, "p0");
        return (Wx.G) function1.invoke(obj);
    }

    @D60.m
    public final Q10.z D(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<this>");
        java.lang.String strSubstring = str.substring(JA.P.Y3(str, ".", 0, false, 6, (java.lang.Object) null) + 1);
        kotlin.jvm.internal.K.o(strSubstring, "substring(...)");
        java.lang.String strGuessContentTypeFromName = java.net.URLConnection.guessContentTypeFromName(strSubstring);
        if (strGuessContentTypeFromName != null) {
            return Q10.z.i.d(strGuessContentTypeFromName);
        }
        return null;
    }

    @D60.m
    public final Q10.z E(@D60.l android.net.Uri uri, @D60.l android.content.Context context) {
        java.lang.String scheme;
        kotlin.jvm.internal.K.p(uri, "<this>");
        kotlin.jvm.internal.K.p(context, "context");
        if (kotlin.jvm.internal.K.g(uri.getScheme(), "file") || (scheme = uri.getScheme()) == null || JA.P.O3(scheme)) {
            java.lang.String lastPathSegment = uri.getLastPathSegment();
            if (lastPathSegment != null) {
                return D(lastPathSegment);
            }
            return null;
        }
        java.lang.String type = context.getContentResolver().getType(uri);
        if (type != null) {
            return Q10.z.i.d(type);
        }
        return null;
    }

    @D60.l
    public final java.lang.String F() {
        return this.b;
    }

    public final java.lang.String G() {
        return (java.lang.String) this.d.getValue();
    }

    public final Ps.b H() {
        return (Ps.b) this.i.getValue();
    }

    @D60.l
    public final Yr.A I() {
        return this.a;
    }

    public final void J(int i, java.lang.String str, androidx.appcompat.app.AppCompatActivity appCompatActivity) {
        if (i == 16002) {
            com.mihoyo.hyperion.utils.AppUtils.INSTANCE.showToast("上传视频次数已达上限");
        } else if (i > 16000) {
            com.mihoyo.hyperion.utils.AppUtils.INSTANCE.showToast(str);
        }
        if (i == 1110) {
            if (appCompatActivity != null && !appCompatActivity.isDestroyed() && !appCompatActivity.isFinishing()) {
                new Dh.s1(appCompatActivity).e();
            } else if (this.a instanceof androidx.appcompat.app.AppCompatActivity) {
                androidx.appcompat.app.AppCompatActivity appCompatActivity2 = this.a;
                kotlin.jvm.internal.K.n(appCompatActivity2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                new Dh.s1(appCompatActivity2).e();
            } else {
                com.mihoyo.hyperion.utils.AppUtils.INSTANCE.showToast(str);
            }
        }
        Yr.A.a.a(this.a, null, 1, null);
    }

    public final boolean L() {
        return this.c;
    }

    public final void M() {
        H().d();
        Jr.e.a.f();
        this.a.e();
    }

    public final void N(@D60.l final com.luck.picture.lib.entity.LocalMedia localMedia, @D60.m final androidx.appcompat.app.AppCompatActivity appCompatActivity) {
        kotlin.jvm.internal.K.p(localMedia, "videoData");
        if (this.f) {
            java.io.File file = new java.io.File(localMedia.getPath());
            com.mihoyo.hyperion.video.api.VideoApiService videoApiService = this.h;
            long length = file.length();
            long duration = localMedia.getDuration();
            java.lang.String name = file.getName();
            kotlin.jvm.internal.K.o(name, "getName(...)");
            Fs.k.f(bn.r.j(videoApiService.requestUploadToken(length, duration, name, this.e, G()), new kotlin.jvm.functions.Function1() { // from class: Yr.H
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return Yr.P.O(this.a, localMedia, (com.mihoyo.hyperion.net.model.bean.CommonResponseInfo) obj);
                }
            }, new kotlin.jvm.functions.Function2() { // from class: Yr.I
                public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                    return java.lang.Boolean.valueOf(Yr.P.P(this.a, appCompatActivity, ((java.lang.Integer) obj).intValue(), (java.lang.String) obj2));
                }
            }, (kotlin.jvm.functions.Function0) null, 4, (java.lang.Object) null), getLifeOwner());
            return;
        }
        this.g = localMedia.getPath();
        this.e = localMedia.getMd5();
        final java.io.File file2 = new java.io.File(localMedia.getPath());
        com.mihoyo.hyperion.video.api.VideoApiService videoApiService2 = this.h;
        java.lang.String str = this.e;
        boolean z = this.c;
        Wx.B<com.mihoyo.hyperion.net.model.bean.CommonResponseInfo<com.mihoyo.hyperion.model.bean.vo.VideoPreUploadBean>> bIsVideoExist = videoApiService2.isVideoExist(str, z ? 1 : 0, G());
        final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: Yr.J
            public final java.lang.Object invoke(java.lang.Object obj) {
                return Yr.P.Q(this.a, file2, localMedia, (com.mihoyo.hyperion.net.model.bean.CommonResponseInfo) obj);
            }
        };
        Wx.B bL2 = bIsVideoExist.l2(new fy.o() { // from class: Yr.K
            public final java.lang.Object apply(java.lang.Object obj) {
                return Yr.P.R(function1, obj);
            }
        });
        kotlin.jvm.internal.K.o(bL2, "flatMap(...)");
        Fs.k.f(bn.r.j(bL2, new kotlin.jvm.functions.Function1() { // from class: Yr.L
            public final java.lang.Object invoke(java.lang.Object obj) {
                return Yr.P.S(this.a, localMedia, (com.mihoyo.hyperion.net.model.bean.CommonResponseInfo) obj);
            }
        }, new kotlin.jvm.functions.Function2() { // from class: Yr.M
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                return java.lang.Boolean.valueOf(Yr.P.T(this.a, appCompatActivity, ((java.lang.Integer) obj).intValue(), (java.lang.String) obj2));
            }
        }, (kotlin.jvm.functions.Function0) null, 4, (java.lang.Object) null), getLifeOwner());
    }

    public final java.lang.String U(java.lang.String str) {
        if (str == null) {
            return "unknown";
        }
        switch (str.hashCode()) {
            case -1526863359:
                return !str.equals("x-matroska") ? str : "mkv";
            case 50279198:
                return !str.equals("3gpp2") ? str : "3g2";
            case 104052142:
                return !str.equals("mp2ts") ? str : "m2ts";
            case 329091648:
                return !str.equals("x-msvideo") ? str : "avi";
            case 1301723706:
                return !str.equals("quicktime") ? str : "mov";
            default:
                return str;
        }
    }

    public final void V(java.lang.String str, java.lang.String str2, java.lang.String str3, com.luck.picture.lib.entity.LocalMedia localMedia) {
        this.j.a();
        Jr.e.a.g(str, str2, str3, new Yr.P.b(str2, localMedia));
    }

    @Override // Fs.f
    public void dispatch(@D60.l Fs.a aVar) {
        kotlin.jvm.internal.K.p(aVar, "action");
    }

    public final void u() {
        Jr.e.a.d();
    }

    public final void v() {
        Jr.e.a.e();
    }

    public final void w(java.lang.String str, java.lang.String str2) {
        this.a.a();
        final kotlin.jvm.internal.k0.f fVar = new kotlin.jvm.internal.k0.f();
        Wx.B<com.mihoyo.hyperion.net.model.bean.CommonResponseInfo<com.mihoyo.hyperion.model.bean.vo.VideoPreUploadBean>> bRequestVideoId = this.h.requestVideoId(str, str2, G());
        final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: Yr.N
            public final java.lang.Object invoke(java.lang.Object obj) {
                return Yr.P.x(fVar, (Wx.B) obj);
            }
        };
        Wx.B bS4 = bRequestVideoId.S4(new fy.o() { // from class: Yr.O
            public final java.lang.Object apply(java.lang.Object obj) {
                return Yr.P.A(function1, obj);
            }
        });
        kotlin.jvm.internal.K.o(bS4, "retryWhen(...)");
        Fs.k.f(bn.r.j(bS4, new kotlin.jvm.functions.Function1() { // from class: Yr.C
            public final java.lang.Object invoke(java.lang.Object obj) {
                return Yr.P.B(this.a, (com.mihoyo.hyperion.net.model.bean.CommonResponseInfo) obj);
            }
        }, new kotlin.jvm.functions.Function2() { // from class: Yr.D
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                return java.lang.Boolean.valueOf(Yr.P.C(this.a, ((java.lang.Integer) obj).intValue(), (java.lang.String) obj2));
            }
        }, (kotlin.jvm.functions.Function0) null, 4, (java.lang.Object) null), getLifeOwner());
    }

    public P(@D60.l Yr.A a2, @D60.l java.lang.String str, boolean z) {
        kotlin.jvm.internal.K.p(a2, "view");
        kotlin.jvm.internal.K.p(str, "page");
        this.a = a2;
        this.b = str;
        this.c = z;
        this.d = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: Yr.E
            public final java.lang.Object invoke() {
                return Yr.P.W();
            }
        });
        if (a2 instanceof androidx.appcompat.app.AppCompatActivity) {
            injectLifeOwner((androidx.lifecycle.K) a2);
        } else {
            androidx.fragment.app.FragmentActivity fragmentActivityFetchActivity = a2.fetchActivity();
            if (fragmentActivityFetchActivity != null) {
                injectLifeOwner(fragmentActivityFetchActivity);
            }
        }
        this.e = "";
        this.h = (com.mihoyo.hyperion.video.api.VideoApiService) bn.A.a.n(com.mihoyo.hyperion.video.api.VideoApiService.class);
        this.i = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: Yr.F
            public final java.lang.Object invoke() {
                return Yr.P.X();
            }
        });
        this.j = new Yr.C0466a(0, 1, null);
    }
}
