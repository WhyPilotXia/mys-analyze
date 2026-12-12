package com.mihoyo.hyperion.views;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nInitChannelSelectView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InitChannelSelectView.kt\ncom/mihoyo/hyperion/views/InitChannelSelectView\n+ 2 ViewInitSelectItem.kt\nkotlinx/android/synthetic/main/view_init_select_item/view/ViewInitSelectItemKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,194:1\n17#2:195\n17#2:196\n14#2:197\n11#2:198\n11#2:199\n11#2:200\n11#2:201\n1#3:202\n*S KotlinDebug\n*F\n+ 1 InitChannelSelectView.kt\ncom/mihoyo/hyperion/views/InitChannelSelectView\n*L\n60#1:195\n63#1:196\n75#1:197\n95#1:198\n119#1:199\n125#1:200\n126#1:201\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class InitChannelSelectView extends android.widget.FrameLayout {
    public static final int d = 8;
    public boolean a;

    @D60.m
    public com.mihoyo.hyperion.views.InitChannelSelectView.a b;

    @D60.l
    public java.lang.String c;

    public interface a {
        void a(boolean z);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InitChannelSelectView(@D60.l android.content.Context context) {
        this(context, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    public static final void d(com.mihoyo.hyperion.views.InitChannelSelectView initChannelSelectView, com.mihoyo.hyperion.main.entities.MiHoYoGameInfoBean miHoYoGameInfoBean, java.lang.Integer num, long j, java.lang.String str) throws android.content.res.Resources.NotFoundException {
        initChannelSelectView.k(miHoYoGameInfoBean, num.intValue(), j, str);
    }

    public static final Ky.N0 j(com.mihoyo.hyperion.main.entities.MiHoYoGameInfoBean miHoYoGameInfoBean, com.mihoyo.hyperion.views.InitChannelSelectView initChannelSelectView) {
        nq.r.F(new nq.g0("Channel", (java.lang.String) null, (java.lang.String) null, (java.lang.Integer) null, (java.lang.String) null, (java.util.HashMap) null, nq.k0.a.a(), (qq.a.a) null, miHoYoGameInfoBean.getEnName(), (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 3774, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, 3, (java.lang.Object) null);
        boolean z = !initChannelSelectView.a;
        initChannelSelectView.a = z;
        initChannelSelectView.setPageStatus(z);
        com.mihoyo.hyperion.views.InitChannelSelectView.a aVar = initChannelSelectView.b;
        if (aVar != null) {
            aVar.a(initChannelSelectView.a);
        }
        return Ky.N0.a;
    }

    public final void c(final com.mihoyo.hyperion.main.entities.MiHoYoGameInfoBean miHoYoGameInfoBean, @i.v final java.lang.Integer num, final java.lang.String str) {
        cu.l.a(this, al.f1.j.KH, com.mihoyo.commlib.image.MiHoYoImageView.class).setCornerRadius(Re.P.Z(5));
        if (num == null) {
            return;
        }
        final long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        cu.l.a(this, al.f1.j.KH, com.mihoyo.commlib.image.MiHoYoImageView.class).setImageResource(num.intValue());
        cu.l.a(this, al.f1.j.KH, com.mihoyo.commlib.image.MiHoYoImageView.class).post(new java.lang.Runnable() { // from class: ds.m0
            @Override // java.lang.Runnable
            public final void run() throws android.content.res.Resources.NotFoundException {
                com.mihoyo.hyperion.views.InitChannelSelectView.d(this.a, miHoYoGameInfoBean, num, jElapsedRealtime, str);
            }
        });
    }

    public final android.graphics.drawable.Drawable e(@i.v java.lang.Integer num) {
        if (num == null) {
            return null;
        }
        return getContext().getDrawable(num.intValue());
    }

    public final void f(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        android.view.LayoutInflater.from(context).inflate(al.f1.m.vi, this);
    }

    public final boolean g() {
        return this.a;
    }

    @D60.l
    public final java.lang.String getMetricsId() {
        return this.c;
    }

    public final void h(com.mihoyo.hyperion.main.entities.MiHoYoGameInfoBean miHoYoGameInfoBean, @i.v java.lang.Integer num, java.lang.String str) {
        int iZ = Re.P.Z(72);
        com.mihoyo.commlib.image.MiHoYoImageView miHoYoImageViewA = cu.l.a(this, al.f1.j.KH, com.mihoyo.commlib.image.MiHoYoImageView.class);
        kotlin.jvm.internal.K.o(miHoYoImageViewA, "<get-mInitChannelItemIv>(...)");
        new Ie.p.a(miHoYoImageViewA, miHoYoGameInfoBean.getAppIcon(), new Ie.p.a.a.e(300, 300, 300, 300)).u(iZ).t(iZ).v(e(num)).h(e(num)).z(android.widget.ImageView.ScaleType.FIT_XY).D(ds.C0726n0.c).E("").r(str).f();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @i.v
    public final java.lang.Integer i(com.mihoyo.hyperion.main.entities.MiHoYoGameInfoBean miHoYoGameInfoBean) {
        java.lang.String gameId = miHoYoGameInfoBean.getGameId();
        int iHashCode = gameId.hashCode();
        if (iHashCode != 56) {
            if (iHashCode != 57) {
                if (iHashCode != 1567) {
                    switch (iHashCode) {
                        case 49:
                            if (gameId.equals("1")) {
                                return java.lang.Integer.valueOf(al.f1.h.EB);
                            }
                            break;
                        case 50:
                            if (gameId.equals("2")) {
                                return java.lang.Integer.valueOf(al.f1.h.KB);
                            }
                            break;
                        case 51:
                            if (gameId.equals("3")) {
                                return java.lang.Integer.valueOf(al.f1.h.DB);
                            }
                            break;
                        case 52:
                            if (gameId.equals("4")) {
                                return java.lang.Integer.valueOf(al.f1.h.JB);
                            }
                            break;
                        case 53:
                            if (gameId.equals("5")) {
                                return java.lang.Integer.valueOf(al.f1.h.FB);
                            }
                            break;
                        case 54:
                            if (gameId.equals("6")) {
                                return java.lang.Integer.valueOf(al.f1.h.IB);
                            }
                            break;
                    }
                } else if (gameId.equals(ds.C0726n0.f)) {
                    return java.lang.Integer.valueOf(al.f1.h.HB);
                }
            } else if (gameId.equals(ds.C0726n0.g)) {
                return java.lang.Integer.valueOf(al.f1.h.GB);
            }
        } else if (gameId.equals("8")) {
            return java.lang.Integer.valueOf(al.f1.h.LB);
        }
        return null;
    }

    public final void k(com.mihoyo.hyperion.main.entities.MiHoYoGameInfoBean miHoYoGameInfoBean, @i.v int i, long j, java.lang.String str) throws android.content.res.Resources.NotFoundException {
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        int iZ = Re.P.Z(72);
        Ks.a aVar = Ks.a.a;
        java.lang.Integer numValueOf = java.lang.Integer.valueOf(iZ);
        java.lang.Integer numValueOf2 = java.lang.Integer.valueOf(iZ);
        java.lang.String appIcon = miHoYoGameInfoBean.getAppIcon();
        if (JA.P.O3(appIcon)) {
            appIcon = "local://" + getResources().getResourceEntryName(i);
        }
        aVar.c(str, new com.mihoyo.metrics.bean.ImageLoadMetricsData(j, j, jElapsedRealtime, 0L, numValueOf, numValueOf2, ds.C0726n0.d, ds.C0726n0.c, e60.C0802s.k0, ds.C0726n0.e, "true", com.mihoyo.metrics.bean.PlatformConstant.NATIVE, 0L, appIcon));
    }

    public final void setDatas(@D60.l final com.mihoyo.hyperion.main.entities.MiHoYoGameInfoBean miHoYoGameInfoBean) {
        kotlin.jvm.internal.K.p(miHoYoGameInfoBean, "bean");
        this.c = com.mihoyo.hyperion.model.bean.MYSMetrics.Companion.generateMetricsId();
        java.lang.Integer numI = i(miHoYoGameInfoBean);
        java.lang.String str = numI == null ? this.c : "";
        c(miHoYoGameInfoBean, numI, this.c);
        h(miHoYoGameInfoBean, numI, str);
        ((android.widget.TextView) cu.l.a(this, al.f1.j.MH, android.widget.TextView.class)).setText(com.mihoyo.hyperion.utils.MiHoYoGamesHelperKt.getDisplayName(miHoYoGameInfoBean));
        Re.P.o0(this, new kotlin.jvm.functions.Function0() { // from class: ds.l0
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.InitChannelSelectView.j(miHoYoGameInfoBean, this);
            }
        });
    }

    public final void setInitChannelSelectListener(@D60.l com.mihoyo.hyperion.views.InitChannelSelectView.a aVar) {
        kotlin.jvm.internal.K.p(aVar, "initChannelSelectListener");
        this.b = aVar;
    }

    public final void setPageStatus(boolean z) {
        boolean z2;
        if (z) {
            ((android.widget.ImageView) cu.l.a(this, al.f1.j.JH, android.widget.ImageView.class)).setImageResource(al.f1.h.Ba);
            z2 = true;
        } else {
            ((android.widget.ImageView) cu.l.a(this, al.f1.j.JH, android.widget.ImageView.class)).setImageResource(al.f1.h.Aa);
            z2 = false;
        }
        this.a = z2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InitChannelSelectView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.K.p(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitChannelSelectView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.K.p(context, "context");
        this.c = "";
        f(context);
    }
}
