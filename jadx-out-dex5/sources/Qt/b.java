package Qt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class b implements Rt.b {

    @D60.m
    public android.content.Context b;

    @D60.l
    public final java.util.Map<java.lang.Integer, Rt.b> a = new java.util.LinkedHashMap();

    @D60.l
    public Rt.a c = Qt.a.a;

    @D60.l
    public final kotlin.Lazy d = Ky.G.c(new Qt.b.a());

    public static final class a extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Qt.b.a.C0061a> {

        /* renamed from: Qt.b$a$a, reason: collision with other inner class name */
        public static final class C0061a implements St.a {
            public final /* synthetic */ Qt.b a;

            public C0061a(Qt.b bVar) {
                this.a = bVar;
            }

            @Override // St.a
            @D60.l
            public Rt.a getLogger() {
                return this.a.c;
            }
        }

        public a() {
            super(0);
        }

        @D60.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Qt.b.a.C0061a invoke() {
            return new Qt.b.a.C0061a(Qt.b.this);
        }
    }

    @Override // Rt.b
    public void a(int i, @D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.m Rt.c cVar, @D60.l Rt.d dVar) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, "payInfo");
        kotlin.jvm.internal.K.p(dVar, "payResultCallback");
        this.c.d(kotlin.jvm.internal.K.C("call startPay:", java.lang.Integer.valueOf(i)));
        Rt.b bVar = this.a.get(java.lang.Integer.valueOf(i));
        if (bVar == null) {
            return;
        }
        bVar.a(i, activity, str, cVar, dVar);
    }

    @Override // Rt.b
    public void b(@D60.l Ut.a aVar, @D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.m Rt.c cVar, @D60.l Rt.d dVar) {
        kotlin.jvm.internal.K.p(aVar, "payChannel");
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, "payInfo");
        kotlin.jvm.internal.K.p(dVar, "payResultCallback");
        this.c.d(kotlin.jvm.internal.K.C("call startPay:", aVar));
        Rt.b.a.a(this, aVar, activity, str, cVar, dVar);
    }

    public final void d(int i, @D60.l Rt.b bVar) {
        kotlin.jvm.internal.K.p(bVar, "thirdPay");
        this.a.put(java.lang.Integer.valueOf(i), bVar);
    }

    public final void e(@D60.l Ut.a aVar, @D60.l Rt.b bVar) {
        kotlin.jvm.internal.K.p(aVar, "channel");
        kotlin.jvm.internal.K.p(bVar, "thirdPay");
        this.a.put(java.lang.Integer.valueOf(aVar.ordinal()), bVar);
    }

    public final void f(@D60.l Rt.a aVar) {
        kotlin.jvm.internal.K.p(aVar, "logger");
        this.c = aVar;
    }

    @D60.l
    public final Qt.b g() {
        java.util.Iterator<java.util.Map.Entry<java.lang.Integer, Rt.b>> it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            Rt.b value = it.next().getValue();
            if (value instanceof Vt.a) {
                ((Vt.a) value).c(h());
            }
        }
        return this;
    }

    public final Qt.b.a.C0061a h() {
        return (Qt.b.a.C0061a) this.d.getValue();
    }

    public final void i(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        this.b = context;
    }
}
