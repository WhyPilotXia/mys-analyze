package Is;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class a {

    @D60.l
    public final kotlin.Lazy a;

    /* renamed from: Is.a$a, reason: collision with other inner class name */
    public static final class C0033a extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<android.view.GestureDetector> {
        public final /* synthetic */ android.content.Context d;

        /* renamed from: Is.a$a$a, reason: collision with other inner class name */
        public static final class C0034a extends android.view.GestureDetector.SimpleOnGestureListener {
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(@D60.l android.view.MotionEvent motionEvent) {
                kotlin.jvm.internal.K.p(motionEvent, "e");
                Is.b.a.c(true);
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(@D60.m android.view.MotionEvent motionEvent, @D60.l android.view.MotionEvent motionEvent2, float f, float f2) {
                kotlin.jvm.internal.K.p(motionEvent2, "e2");
                Is.b.a.c(true);
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(@D60.m android.view.MotionEvent motionEvent, @D60.l android.view.MotionEvent motionEvent2, float f, float f2) {
                kotlin.jvm.internal.K.p(motionEvent2, "e2");
                Is.b.a.c(true);
                return false;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0033a(android.content.Context context) {
            super(0);
            this.d = context;
        }

        @D60.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final android.view.GestureDetector invoke() {
            return new android.view.GestureDetector(this.d, new Is.a.C0033a.C0034a());
        }
    }

    public a(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        this.a = Ky.G.c(new Is.a.C0033a(context));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(@D60.l android.view.MotionEvent motionEvent) {
        kotlin.jvm.internal.K.p(motionEvent, "ev");
        if (Js.f.a.e()) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                Is.b.a.c(true);
            } else if (actionMasked == 1) {
                Is.b.a.c(false);
            } else if (actionMasked == 2) {
                Is.b.a.c(true);
            } else if (actionMasked == 3) {
            }
            b().onTouchEvent(motionEvent);
        }
    }

    public final android.view.GestureDetector b() {
        return (android.view.GestureDetector) this.a.getValue();
    }
}
