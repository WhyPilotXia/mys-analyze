package com.mihoyo.hyperion.widget;

@x0.v(parameters = 1)
@kotlin.jvm.internal.r0({"SMAP\nGenshinWidgetProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenshinWidgetProvider.kt\ncom/mihoyo/hyperion/widget/GenshinWidgetProvider\n+ 2 WorkerUtil.kt\ncom/mihoyo/hyperion/biz/miniwidget/WorkerUtil\n*L\n1#1,153:1\n20#2,2:154\n20#2,2:156\n48#2,2:158\n52#2,4:160\n*S KotlinDebug\n*F\n+ 1 GenshinWidgetProvider.kt\ncom/mihoyo/hyperion/widget/GenshinWidgetProvider\n*L\n41#1:154,2\n55#1:156,2\n108#1:158,2\n120#1:160,4\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class GenshinWidgetProvider extends hg.j {
    public static final int b = 0;

    private final boolean a(android.content.Context context, android.content.Intent intent) {
        java.lang.String action = intent.getAction();
        if (action == null) {
            return false;
        }
        switch (action.hashCode()) {
            case -807469167:
                if (!action.equals("com.mihoyo.hyperion.widget.genshin.ACTION_OPEN_APP")) {
                    return false;
                }
                c("Mys", true);
                hg.i.j(context);
                break;
            case 244351254:
                if (!action.equals("com.mihoyo.hyperion.widget.genshin.ACTION_REFRESH")) {
                    return false;
                }
                c("Refresh", false);
                hg.l.a.a(context, Ny.G.k(hg.k.GENSHIN));
                break;
            case 738646114:
                if (!action.equals("com.mihoyo.hyperion.widget.genshin.ACTION_OPEN_NOTE")) {
                    return false;
                }
                c("DailyNote", true);
                b(context, intent);
                break;
            case 738788909:
                if (!action.equals("com.mihoyo.hyperion.widget.genshin.ACTION_OPEN_SIGN")) {
                    return false;
                }
                c("Sign", true);
                b(context, intent);
                break;
            case 1274098881:
                if (!action.equals("com.mihoyo.hyperion.widget.genshin.ACTION_OPEN_RECORD")) {
                    return false;
                }
                c("GameRecord", true);
                b(context, intent);
                break;
            default:
                return false;
        }
        return true;
    }

    private final void b(android.content.Context context, android.content.Intent intent) {
        java.lang.String stringExtra = intent.getStringExtra("url");
        if (stringExtra == null) {
            stringExtra = "";
        }
        if (stringExtra.length() > 0) {
            hg.i.l(context, stringExtra);
        } else {
            hg.i.j(context);
        }
    }

    private final void c(java.lang.String str, boolean z) {
        nq.g0 g0Var = new nq.g0(str, hg.k.GENSHIN.getGameId(), "DeskModule", (java.lang.Integer) null, (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (qq.a.a) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 4088, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        g0Var.f().put("api_version", "v2");
        if (z) {
            long jTimeAfterAppInitEnd = com.mihoyo.hyperion.utils.ColdBootTimer.INSTANCE.timeAfterAppInitEnd();
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("widget-genshin", "launch app, boot time=" + jTimeAfterAppInitEnd);
            g0Var.f().put("is_coldboot", jTimeAfterAppInitEnd < 300 ? "1" : "0");
        }
        nq.r.F(g0Var, (java.lang.Object) null, (java.lang.String) null, 3, (java.lang.Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAppWidgetOptionsChanged(@D60.l android.content.Context context, @D60.m android.appwidget.AppWidgetManager appWidgetManager, int i, @D60.m android.os.Bundle bundle) {
        kotlin.jvm.internal.K.p(context, "context");
        super/*android.appwidget.AppWidgetProvider*/.onAppWidgetOptionsChanged(context, appWidgetManager, i, bundle);
        if (!hg.o.a.e(hg.k.GENSHIN)) {
            com.mihoyo.hyperion.biz.miniwidget.genshin.GenshinWidgetWorker.k.b(context, appWidgetManager, i);
        }
        hg.p.a.c(context, com.mihoyo.hyperion.biz.miniwidget.genshin.GenshinWidgetWorker.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDisabled(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        super/*android.appwidget.AppWidgetProvider*/.onDisabled(context);
        com.mihoyo.commlib.utils.LogUtils logUtils = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
        logUtils.i("widget-genshin", "onDisabled");
        c("Delete", false);
        ig.c cVar = ig.c.a;
        hg.k kVar = hg.k.GENSHIN;
        cVar.b(kVar);
        hg.o.a.b(kVar);
        hg.p pVar = hg.p.a;
        java.lang.String simpleName = com.mihoyo.hyperion.biz.miniwidget.genshin.GenshinWidgetWorker.class.getSimpleName();
        logUtils.i("widget-scheduler", "cancel: " + simpleName);
        w5.D.p(context).g(simpleName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onEnabled(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        super/*android.appwidget.AppWidgetProvider*/.onEnabled(context);
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.i("widget-genshin", "onEnabled");
        c("Start", false);
    }

    public void onReceive(@D60.l android.content.Context context, @D60.l android.content.Intent intent) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(intent, "intent");
        super.onReceive(context, intent);
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("widget-genshin", "onReceive: " + intent.getAction() + ", url=" + intent.getStringExtra("url"));
        if (a(context, intent)) {
            hg.p.a.c(context, com.mihoyo.hyperion.biz.miniwidget.genshin.GenshinWidgetWorker.class);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onUpdate(@D60.m android.content.Context context, @D60.m android.appwidget.AppWidgetManager appWidgetManager, @D60.m int[] iArr) {
        super/*android.appwidget.AppWidgetProvider*/.onUpdate(context, appWidgetManager, iArr);
        if (context == null || appWidgetManager == null || iArr == null) {
            return;
        }
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.i("widget-genshin", "onUpdate");
        hg.p.a.e(context, com.mihoyo.hyperion.biz.miniwidget.genshin.GenshinWidgetWorker.class);
        hg.l.a.c(context, hg.k.GENSHIN);
    }
}
