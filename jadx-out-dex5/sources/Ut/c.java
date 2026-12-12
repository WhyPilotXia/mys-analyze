package ut;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class c implements android.app.Application.ActivityLifecycleCallbacks {

    @D60.l
    public final kotlin.Lazy a = Ky.G.c(ut.c.a.d);

    public static final class a extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<ut.d> {
        public static final ut.c.a d = new ut.c.a();

        public a() {
            super(0);
        }

        @D60.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ut.d invoke() {
            return new ut.d();
        }
    }

    public final ut.d a() {
        return (ut.d) this.a.getValue();
    }

    public final void b(@D60.l android.app.Activity activity, @D60.l android.content.Intent intent, @D60.m g.a<androidx.activity.result.ActivityResult> aVar) throws yt.f {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(intent, "intent");
        a().a(activity, intent, aVar);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@D60.l android.app.Activity activity, @D60.m android.os.Bundle bundle) {
        java.lang.String str;
        kotlin.jvm.internal.K.p(activity, "activity");
        if (activity instanceof androidx.activity.ComponentActivity) {
            java.lang.String canonicalName = activity.getClass().getCanonicalName();
            if (canonicalName != null) {
                str = canonicalName + java.util.UUID.randomUUID();
            } else {
                str = null;
            }
            java.lang.String strValueOf = java.lang.String.valueOf(str);
            ut.b bVar = new ut.b((g.b) activity, new h.b.m());
            ((androidx.activity.ComponentActivity) activity).getIntent().putExtra(ut.b.d, strValueOf);
            a().b(strValueOf, bVar);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@D60.l android.app.Activity activity) {
        java.lang.String stringExtra;
        kotlin.jvm.internal.K.p(activity, "activity");
        if (!(activity instanceof androidx.activity.ComponentActivity) || (stringExtra = ((androidx.activity.ComponentActivity) activity).getIntent().getStringExtra(ut.b.d)) == null || stringExtra.length() == 0) {
            return;
        }
        a().c(stringExtra);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@D60.l android.app.Activity activity) {
        kotlin.jvm.internal.K.p(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@D60.l android.app.Activity activity) {
        kotlin.jvm.internal.K.p(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@D60.l android.app.Activity activity, @D60.l android.os.Bundle bundle) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(bundle, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@D60.l android.app.Activity activity) {
        kotlin.jvm.internal.K.p(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@D60.l android.app.Activity activity) {
        kotlin.jvm.internal.K.p(activity, "activity");
    }
}
