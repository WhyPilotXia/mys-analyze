package Qt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class c {

    @D60.l
    public static final Qt.c.a e = new Qt.c.a(null);

    @D60.l
    public final android.content.Context a;

    @D60.l
    public final Qt.b b;

    @D60.l
    public Rt.a c;
    public int d;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @kz.n
        @D60.l
        public final Qt.c a(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "context");
            return new Qt.c(context);
        }

        public a() {
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Ut.a.values().length];
            iArr[Ut.a.ALI_APP_PAY.ordinal()] = 1;
            iArr[Ut.a.WECHAT_APP_PAY.ordinal()] = 2;
            iArr[Ut.a.WECHAT_H5_PAY.ordinal()] = 3;
            a = iArr;
        }
    }

    public c(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        this.a = context;
        this.b = new Qt.b();
        this.c = Qt.a.a;
        this.d = 1000;
    }

    @kz.n
    @D60.l
    public static final Qt.c f(@D60.l android.content.Context context) {
        return e.a(context);
    }

    @D60.l
    public final Qt.c a(@D60.l com.mihoyo.sdk.thirdpay.bean.PayChannelBean payChannelBean, boolean z) {
        kotlin.jvm.internal.K.p(payChannelBean, ht.c.e);
        Rt.b bVarE = e(payChannelBean);
        if (!(bVarE instanceof Vt.a) || ((Vt.a) bVarE).d(payChannelBean)) {
            this.b.e(payChannelBean.getChannel(), bVarE);
        } else {
            if (z) {
                throw new java.lang.IllegalArgumentException("params:" + payChannelBean + " not allow access");
            }
            this.c.e("params:" + payChannelBean + " not allow access");
        }
        return this;
    }

    public final int b(@D60.l Rt.b bVar) {
        kotlin.jvm.internal.K.p(bVar, "customThirdPayChannel");
        this.b.d(this.d, bVar);
        int i = this.d;
        this.d = i + 1;
        return i;
    }

    @D60.l
    public final Qt.c c(@D60.l Rt.a aVar) {
        kotlin.jvm.internal.K.p(aVar, "logger");
        this.c = aVar;
        this.b.f(aVar);
        return this;
    }

    @D60.l
    public final Rt.b d() {
        this.b.i(this.a);
        return this.b.g();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: Ky.J */
    public final Rt.b e(com.mihoyo.sdk.thirdpay.bean.PayChannelBean payChannelBean) throws Ky.J {
        Vt.a fVar;
        int i = Qt.c.b.a[payChannelBean.getChannel().ordinal()];
        if (i == 1) {
            fVar = new Vt.f();
        } else if (i == 2) {
            fVar = new Vt.g();
        } else {
            if (i != 3) {
                throw new Ky.J();
            }
            fVar = new Vt.i();
        }
        fVar.g(this.a, payChannelBean);
        return fVar;
    }
}
