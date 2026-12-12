package Jr;

@x0.v(parameters = 1)
@kotlin.jvm.internal.r0({"SMAP\nVideoPlayerPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoPlayerPresenter.kt\ncom/mihoyo/hyperion/video/VideoPlayerPresenter\n+ 2 RetrofitClient.kt\ncom/mihoyo/hyperion/net/RetrofitClient\n*L\n1#1,69:1\n161#2:70\n*S KotlinDebug\n*F\n+ 1 VideoPlayerPresenter.kt\ncom/mihoyo/hyperion/video/VideoPlayerPresenter\n*L\n23#1:70\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class y extends Fs.d {
    public static final int e = 0;

    @D60.l
    public final Jr.z a;

    @D60.l
    public final java.lang.String b;

    @D60.l
    public final java.lang.String c;

    @D60.l
    public final Kr.a d;

    @x0.v(parameters = 1)
    public static final class a implements Fs.a {
        public static final int b = 0;

        @D60.l
        public final java.lang.String a;

        public a(@D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(str, "url");
            this.a = str;
        }

        @D60.l
        public final java.lang.String b() {
            return this.a;
        }
    }

    public y(@D60.l Jr.z zVar) {
        kotlin.jvm.internal.K.p(zVar, "view");
        this.a = zVar;
        this.b = com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_AID;
        this.c = "bvid";
        this.d = (Kr.a) bn.A.a.n(Kr.a.class);
    }

    public static final Ky.N0 k(Jr.y yVar, com.mihoyo.hyperion.model.bean.vo.BilibiliMp4Bean bilibiliMp4Bean) {
        kotlin.jvm.internal.K.p(bilibiliMp4Bean, "it");
        yVar.a.b(((com.mihoyo.hyperion.model.bean.vo.Durl) bilibiliMp4Bean.getData().getDurl().get(0)).getUrl());
        return Ky.N0.a;
    }

    public static final boolean l(Jr.y yVar, int i, java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        yVar.a.c();
        return false;
    }

    public static final Ky.N0 n(Jr.y yVar, com.mihoyo.hyperion.model.bean.vo.BilibiliVid bilibiliVid, com.mihoyo.hyperion.model.bean.BilibiliCidBean bilibiliCidBean) {
        yVar.a.a("https://images.weserv.nl/?url=" + bilibiliCidBean.getData().getPic(), bilibiliVid);
        return Ky.N0.a;
    }

    public static final void o(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final Ky.N0 p(Jr.y yVar, java.lang.Throwable th) {
        yVar.a.c();
        return Ky.N0.a;
    }

    public static final void q(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    @Override // Fs.f
    public void dispatch(@D60.l Fs.a aVar) {
        kotlin.jvm.internal.K.p(aVar, "action");
        if (aVar instanceof Jr.y.a) {
            Jr.y.a aVar2 = (Jr.y.a) aVar;
            if (i(aVar2.b())) {
                m(aVar2.b());
            }
        }
    }

    @D60.l
    public final Jr.z h() {
        return this.a;
    }

    public final boolean i(java.lang.String str) {
        java.lang.String strT;
        com.mihoyo.commlib.utils.b bVar = com.mihoyo.commlib.utils.b.a;
        java.lang.String strT2 = bVar.t(str, this.b);
        return ((strT2 == null || strT2.length() == 0) && ((strT = bVar.t(str, this.c)) == null || strT.length() == 0)) ? false : true;
    }

    public final void j(com.mihoyo.hyperion.model.bean.vo.BilibiliVid bilibiliVid, java.lang.String str) {
        Fs.k.f(bn.r.j(bilibiliVid.isAv() ? Kr.a.C0046a.a(this.d, bilibiliVid.getVid(), str, 0, null, null, 0, 0, null, 0, 0, n30.C1175b.u, null) : Kr.a.C0046a.b(this.d, bilibiliVid.getVid(), str, 0, null, null, 0, 0, null, 0, 0, n30.C1175b.u, null), new kotlin.jvm.functions.Function1() { // from class: Jr.w
            public final java.lang.Object invoke(java.lang.Object obj) {
                return Jr.y.k(this.a, (com.mihoyo.hyperion.model.bean.vo.BilibiliMp4Bean) obj);
            }
        }, new kotlin.jvm.functions.Function2() { // from class: Jr.x
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                return java.lang.Boolean.valueOf(Jr.y.l(this.a, ((java.lang.Integer) obj).intValue(), (java.lang.String) obj2));
            }
        }, (kotlin.jvm.functions.Function0) null, 4, (java.lang.Object) null), getLifeOwner());
    }

    public final void m(java.lang.String str) {
        final com.mihoyo.hyperion.model.bean.vo.BilibiliVid bilibiliVidIsBilibiliAidOrBvid = com.mihoyo.hyperion.utils.AppUtils.INSTANCE.isBilibiliAidOrBvid(str);
        Wx.B bE = Re.P.E(bilibiliVidIsBilibiliAidOrBvid.isAv() ? this.d.b(bilibiliVidIsBilibiliAidOrBvid.getVid()) : this.d.d(bilibiliVidIsBilibiliAidOrBvid.getVid()));
        final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: Jr.s
            public final java.lang.Object invoke(java.lang.Object obj) {
                return Jr.y.n(this.a, bilibiliVidIsBilibiliAidOrBvid, (com.mihoyo.hyperion.model.bean.BilibiliCidBean) obj);
            }
        };
        fy.g gVar = new fy.g() { // from class: Jr.t
            public final void accept(java.lang.Object obj) {
                Jr.y.o(function1, obj);
            }
        };
        final kotlin.jvm.functions.Function1 function12 = new kotlin.jvm.functions.Function1() { // from class: Jr.u
            public final java.lang.Object invoke(java.lang.Object obj) {
                return Jr.y.p(this.a, (java.lang.Throwable) obj);
            }
        };
        cy.c cVarF5 = bE.F5(gVar, new fy.g() { // from class: Jr.v
            public final void accept(java.lang.Object obj) {
                Jr.y.q(function12, obj);
            }
        });
        kotlin.jvm.internal.K.o(cVarF5, "subscribe(...)");
        Fs.k.f(cVarF5, getLifeOwner());
    }
}
