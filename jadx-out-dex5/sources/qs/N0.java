package qs;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface N0 {

    @D60.l
    public static final qs.N0.a a = qs.N0.a.a;

    public static final class a {
        public static final /* synthetic */ qs.N0.a a;

        @D60.l
        public static final java.lang.String b = "https://webstatic-test.mihoyo.com";

        @D60.l
        public static final java.lang.String c = "https://webstatic-test.mihoyo.com";

        @D60.l
        public static final java.lang.String d = "https://user.mihoyo.com";

        @D60.l
        public static final java.lang.String e = "https://webstatic.mihoyo.com";

        @D60.l
        public static final java.lang.String f = "https://webstatic-pre.mihoyo.com";

        @D60.l
        public static final java.lang.String g = "https://webstatic-test.miyoushe.com";

        @D60.l
        public static final java.lang.String h = "https://webstatic-test.miyoushe.com";

        @D60.l
        public static final java.lang.String i = "https://user.miyoushe.com";

        @D60.l
        public static final java.lang.String j = "https://m.miyoushe.com";

        @D60.l
        public static final java.lang.String k = "https://webstatic.miyoushe.com";

        @D60.l
        public static final java.lang.String l = "https://webstatic-pre.miyoushe.com";

        @D60.l
        public static final java.lang.String m = "/community-shop/index.html?bbs_presentation_style=no_header";

        @D60.l
        public static final java.lang.String n;

        @D60.l
        public static final java.lang.String o = "/community-creator/index.html?bbs_presentation_style=no_header";

        @D60.l
        public static final java.lang.String p;

        /* renamed from: qs.N0$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0171a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[bn.b.values().length];
                try {
                    iArr[bn.b.QA.ordinal()] = 1;
                } catch (java.lang.NoSuchFieldError unused) {
                }
                try {
                    iArr[bn.b.BETA.ordinal()] = 2;
                } catch (java.lang.NoSuchFieldError unused2) {
                }
                try {
                    iArr[bn.b.SANDBOX.ordinal()] = 3;
                } catch (java.lang.NoSuchFieldError unused3) {
                }
                try {
                    iArr[bn.b.ONLINE.ordinal()] = 4;
                } catch (java.lang.NoSuchFieldError unused4) {
                }
                try {
                    iArr[bn.b.DEV.ordinal()] = 5;
                } catch (java.lang.NoSuchFieldError unused5) {
                }
                try {
                    iArr[bn.b.GAME_SANDBOX.ordinal()] = 6;
                } catch (java.lang.NoSuchFieldError unused6) {
                }
                try {
                    iArr[bn.b.GAME_BETA.ordinal()] = 7;
                } catch (java.lang.NoSuchFieldError unused7) {
                }
                try {
                    iArr[bn.b.QA_A.ordinal()] = 8;
                } catch (java.lang.NoSuchFieldError unused8) {
                }
                try {
                    iArr[bn.b.PTS.ordinal()] = 9;
                } catch (java.lang.NoSuchFieldError unused9) {
                }
                a = iArr;
            }
        }

        static {
            qs.N0.a aVar = new qs.N0.a();
            a = aVar;
            n = aVar.i() + "#/miyobCenter";
            p = aVar.i() + "#/redeem";
        }

        @D60.l
        public final java.lang.String a() {
            int i2 = qs.N0.a.C0171a.a[bn.e.a.c().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    return "https://webstatic-test.mihoyo.com/mihoyo/common/accountSystemPreFE/index.html?hideTitle=true&bbs_show_back=true#/accountSafety";
                }
                if (i2 != 3 && i2 != 5) {
                    return "https://user.mihoyo.com/?hideTitle=true&bbs_show_back=true#/accountSafety";
                }
            }
            return "https://webstatic-test.mihoyo.com/mihoyo/common/accountSystemFE/index.html?hideTitle=true&bbs_show_back=true#/accountSafety";
        }

        @D60.l
        public final java.lang.String b() {
            int i2 = qs.N0.a.C0171a.a[bn.e.a.c().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    return "https://webstatic-test.mihoyo.com/mihoyo/common/accountSystemPreFE/index.html?hideTitle=true&bbs_show_back=true#/addressManagement";
                }
                if (i2 != 3 && i2 != 5) {
                    return "https://user.mihoyo.com/?hideTitle=true&bbs_show_back=true#/addressManagement";
                }
            }
            return "https://webstatic-test.mihoyo.com/mihoyo/common/accountSystemFE/index.html?hideTitle=true&bbs_show_back=true#/addressManagement";
        }

        @D60.l
        public final java.lang.String c() {
            int i2 = qs.N0.a.C0171a.a[bn.e.a.c().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    return "https://prembbs.miyoushe.com/ys.html?type=noHeader&type=inApp#/agreement?type=summary_privacy";
                }
                if (i2 == 3) {
                    return "https://webstatic-test.mihoyo.com/mihoyo/common/community-sandbox/ys.html?type=noHeader&type=inApp#/agreement?type=summary_privacy";
                }
                if (i2 != 5) {
                    return "https://m.miyoushe.com/ys/?type=noHeader&type=inApp#/agreement?type=summary_privacy";
                }
            }
            return "https://testmbbs.miyoushe.com/ys.html?type=noHeader&type=inApp#/agreement?type=summary_privacy";
        }

        @D60.l
        public final java.lang.String d() {
            int i2 = qs.N0.a.C0171a.a[bn.e.a.c().ordinal()];
            java.lang.String str = "https://testmbbs.miyoushe.com/bh3.html";
            if (i2 != 1) {
                if (i2 == 2) {
                    str = "https://prembbs.miyoushe.com/bh3.html";
                } else if (i2 != 3 && i2 != 5) {
                    str = "https://m.miyoushe.com/bh3/";
                }
            }
            return str + "?type=noHeader&type=inApp#/agreement";
        }

        @D60.l
        public final java.lang.String e() {
            int i2 = qs.N0.a.C0171a.a[bn.e.a.c().ordinal()];
            return i2 != 1 ? i2 != 2 ? (i2 == 3 || i2 == 5) ? "https://testmbbs.miyoushe.com/ys.html#/agreement?type=bbs_lineup_algorithm_privacy&close=1" : "https://m.miyoushe.com/ys.html#/agreement?type=bbs_lineup_algorithm_privacy&close=1" : "https://prembbs.miyoushe.com/ys.html#/agreement?type=bbs_lineup_algorithm_privacy&close=1" : "https://testmbbs.miyoushe.com/ys.html#/agreement?type=bbs_lineup_algorithm_privacy&close=1";
        }

        @D60.l
        public final java.lang.String f() {
            int i2 = qs.N0.a.C0171a.a[bn.e.a.c().ordinal()];
            return i2 != 1 ? i2 != 2 ? (i2 == 3 || i2 == 5) ? "https://webstatic-test.mihoyo.com/mihoyo/common/accountSystemFE/index.html?hideTitle=true#/bindGameInfo" : "https://user.mihoyo.com/index.html?hideTitle=true#/bindGameInfo" : "https://webstatic-test.mihoyo.com/mihoyo/common/accountSystemPreFE/index.html?hideTitle=true#/bindGameInfo" : "https://webstatic-test.mihoyo.com/mihoyo/common/accountSystemFE/index.html?hideTitle=true#/bindGameInfo";
        }

        @D60.l
        public final java.lang.String g() {
            int i2 = qs.N0.a.C0171a.a[bn.e.a.c().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    return "https://webstatic-test.mihoyo.com/mihoyo/common/accountSystemPreFE/index.html?hideTitle=true&bbs_show_back=true#/changePassword";
                }
                if (i2 != 3 && i2 != 5) {
                    return "https://user.mihoyo.com/?hideTitle=true&bbs_show_back=true#/changePassword";
                }
            }
            return "https://webstatic-test.mihoyo.com/mihoyo/common/accountSystemFE/index.html?hideTitle=true&bbs_show_back=true#/changePassword";
        }

        @D60.l
        public final java.lang.String h() {
            int i2 = qs.N0.a.C0171a.a[bn.e.a.c().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    return "https://webstatic-test.mihoyo.com/mihoyo/common/accountSystemPreFE/close-account.html?hideTitle=true&bbs_show_back=true#/";
                }
                if (i2 != 3 && i2 != 5) {
                    return "https://user.mihoyo.com/close-account.html?hideTitle=true&bbs_show_back=true#/";
                }
            }
            return "https://webstatic-test.mihoyo.com/mihoyo/common/accountSystemFE/close-account.html?hideTitle=true&bbs_show_back=true#/";
        }

        @D60.l
        public final java.lang.String i() {
            int i2 = qs.N0.a.C0171a.a[bn.e.a.c().ordinal()];
            return (i2 != 1 ? i2 != 2 ? i2 != 3 ? "https://webstatic.miyoushe.com/app" : "https://webstatic-test.mihoyo.com/app" : "https://webstatic-pre.miyoushe.com/preapp" : "https://webstatic-test.miyoushe.com/app") + m;
        }

        @D60.l
        public final java.lang.String j() {
            switch (qs.N0.a.C0171a.a[bn.e.a.c().ordinal()]) {
                case 1:
                case 3:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    return "https://act-test.mihoyo.com/ys/team_building/index.html#/buildingDetail";
                case 2:
                    return "https://act-pre.miyoushe.com/ys/team_building/index.html#/buildingDetail";
                case 4:
                default:
                    return "https://act.miyoushe.com/ys/team_building/index.html#/buildingDetail";
            }
        }

        @D60.l
        public final java.lang.String k() {
            int i2 = qs.N0.a.C0171a.a[bn.e.a.c().ordinal()];
            return i2 != 1 ? i2 != 2 ? (i2 == 3 || i2 == 5) ? "https://webstatic-test.mihoyo.com/app/community-shop/index.html?bbs_presentation_style=no_header#/miyobCenter" : "https://webstatic.mihoyo.com/app/community-shop/index.html?bbs_presentation_style=no_header#/miyobCenter" : "https://webstatic.mihoyo.com/preapp/community-shop/index.html?bbs_presentation_style=no_header#/miyobCenter" : "https://webstatic-test.mihoyo.com/app/community-shop/index.html?bbs_presentation_style=no_header#/miyobCenter";
        }

        @D60.l
        public final java.lang.String l() {
            int i2 = qs.N0.a.C0171a.a[bn.e.a.c().ordinal()];
            return i2 != 1 ? i2 != 2 ? (i2 == 3 || i2 == 5) ? "https://testmbbs.miyoushe.com/bh3.html?type=noHeader&type=inApp#/agreement?type=nickname" : "https://m.miyoushe.com/bh3/?type=noHeader&type=inApp#/agreement?type=nickname" : "https://prembbs.miyoushe.com/bh3/?type=noHeader&type=inApp#/agreement?type=nickname" : "https://testmbbs.miyoushe.com/bh3.html?type=noHeader&type=inApp#/agreement?type=nickname";
        }

        @D60.l
        public final java.lang.String m() {
            int i2 = qs.N0.a.C0171a.a[bn.e.a.c().ordinal()];
            return i2 != 1 ? i2 != 2 ? (i2 == 3 || i2 == 5) ? "https://testmbbs.miyoushe.com/ys.html?type=noHeader&type=inApp#/agreement?type=collection" : "https://m.miyoushe.com/ys/?type=noHeader&type=inApp#/agreement?type=collection" : "https://prembbs.miyoushe.com/ys.html?type=noHeader&type=inApp#/agreement?type=collection" : "https://testmbbs.miyoushe.com/ys.html?type=noHeader&type=inApp#/agreement?type=collection";
        }

        @D60.l
        public final java.lang.String n() {
            int i2 = qs.N0.a.C0171a.a[bn.e.a.c().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    return "https://act-pre.miyoushe.com/ys/ugc_community/level-detail/?type=noHeader&mhy_presentation_style=fullscreen#/comment";
                }
                if (i2 != 3 && i2 != 5) {
                    return i2 != 6 ? i2 != 7 ? "https://act.miyoushe.com/ys/ugc_community/level-detail/?type=noHeader&mhy_presentation_style=fullscreen#/comment" : "https://act-test.mihoyo.com/ys_beta/ugc_community/level-detail/?type=noHeader&mhy_presentation_style=fullscreen#/comment" : "https://act-test.mihoyo.com/ys_sandbox/ugc_community/level-detail/?type=noHeader&mhy_presentation_style=fullscreen#/comment";
                }
            }
            return "https://act-test.miyoushe.com/ys/ugc_community/level-detail/?type=noHeader&mhy_presentation_style=fullscreen#/comment";
        }

        @D60.l
        public final java.lang.String o() {
            int i2 = qs.N0.a.C0171a.a[bn.e.a.c().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    return "https://act-pre.miyoushe.com/ys/ugc_community/level-detail/?type=noHeader&mhy_presentation_style=fullscreen#/update-log";
                }
                if (i2 != 3 && i2 != 5) {
                    return i2 != 6 ? i2 != 7 ? "https://act.miyoushe.com/ys/ugc_community/level-detail/?type=noHeader&mhy_presentation_style=fullscreen#/update-log" : "https://act-test.mihoyo.com/ys_beta/ugc_community/level-detail/?type=noHeader&mhy_presentation_style=fullscreen#/update-log" : "https://act-test.mihoyo.com/ys_sandbox/ugc_community/level-detail/?type=noHeader&mhy_presentation_style=fullscreen#/update-log";
                }
            }
            return "https://act-test.miyoushe.com/ys/ugc_community/level-detail/?type=noHeader&mhy_presentation_style=fullscreen#/update-log";
        }

        @D60.l
        public final java.lang.String p() {
            int i2 = qs.N0.a.C0171a.a[bn.e.a.c().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    return "https://act-pre.miyoushe.com/ys/ugc_community/ranking/?mhy_presentation_style=fullscreen#/hot";
                }
                if (i2 != 3 && i2 != 5) {
                    return i2 != 6 ? i2 != 7 ? "https://act.miyoushe.com/ys/ugc_community/ranking/?mhy_presentation_style=fullscreen#/hot" : "https://act-test.mihoyo.com/ys_beta/ugc_community/ranking/?mhy_presentation_style=fullscreen#/hot" : "https://act-test.mihoyo.com/ys_sandbox/ugc_community/ranking/?mhy_presentation_style=fullscreen#/hot";
                }
            }
            return "https://act-test.miyoushe.com/ys/ugc_community/ranking/?mhy_presentation_style=fullscreen#/hot";
        }

        @D60.l
        public final java.lang.String q() {
            int i2 = qs.N0.a.C0171a.a[bn.e.a.c().ordinal()];
            return (i2 != 1 ? i2 != 2 ? i2 != 3 ? "https://webstatic.miyoushe.com/app" : "https://webstatic-test.mihoyo.com/ueapp" : "https://webstatic-pre.miyoushe.com/preapp" : "https://webstatic-test.miyoushe.com/app") + o;
        }

        @D60.l
        public final java.lang.String r() {
            return p;
        }

        @D60.l
        public final java.lang.String s() {
            return n;
        }

        @D60.l
        public final java.lang.String t() {
            int i2 = qs.N0.a.C0171a.a[bn.e.a.c().ordinal()];
            return (i2 != 1 ? i2 != 2 ? i2 != 3 ? "https://m.miyoushe.com/ys/" : "https://testmbbs.miyoushe.com/bh3.html" : "https://prembbs.miyoushe.com/ys.html" : "https://testmbbs.miyoushe.com/ys.html") + "?type=noHeader&type=inApp#/agreement?type=sdk";
        }
    }
}
