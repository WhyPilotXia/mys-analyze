package Vt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class a implements Rt.b {

    @D60.l
    public final Ut.a a;

    @D60.m
    public St.a b;

    @D60.m
    public Rt.c c;

    public a(@D60.l Ut.a aVar) {
        kotlin.jvm.internal.K.p(aVar, "payChannel");
        this.a = aVar;
    }

    @Override // Rt.b
    public void a(int i, @D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.m Rt.c cVar, @D60.l Rt.d dVar) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, "payInfo");
        kotlin.jvm.internal.K.p(dVar, "payResultCallback");
        this.c = cVar;
        e(i, activity, str, dVar);
    }

    @Override // Rt.b
    public void b(@D60.l Ut.a aVar, @D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.m Rt.c cVar, @D60.l Rt.d dVar) {
        Rt.b.a.a(this, aVar, activity, str, cVar, dVar);
    }

    public final void c(@D60.l St.a aVar) {
        kotlin.jvm.internal.K.p(aVar, "innerInterface");
        this.b = aVar;
    }

    public boolean d(@D60.l com.mihoyo.sdk.thirdpay.bean.PayChannelBean payChannelBean) {
        kotlin.jvm.internal.K.p(payChannelBean, ht.c.e);
        return payChannelBean.getChannel() == this.a;
    }

    public abstract void e(int i, @D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.l Rt.d dVar);

    @D60.m
    public final St.a f() {
        return this.b;
    }

    public void g(@D60.l android.content.Context context, @D60.l com.mihoyo.sdk.thirdpay.bean.PayChannelBean payChannelBean) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(payChannelBean, "payChannelBean");
    }

    @D60.l
    public final Rt.a h() {
        St.a aVar = this.b;
        Rt.a logger = aVar == null ? null : aVar.getLogger();
        return logger == null ? Qt.a.a : logger;
    }

    public final void i() {
        Rt.c cVar = this.c;
        if (cVar == null) {
            return;
        }
        cVar.b();
    }

    public final void j() {
        Rt.c cVar = this.c;
        if (cVar == null) {
            return;
        }
        cVar.a();
    }

    public final void k(@D60.m St.a aVar) {
        this.b = aVar;
    }
}
