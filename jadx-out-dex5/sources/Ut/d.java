package ut;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class d {

    @D60.l
    public final java.util.concurrent.ConcurrentHashMap<java.lang.String, ut.b> a = new java.util.concurrent.ConcurrentHashMap<>();

    public final void a(@D60.l android.app.Activity activity, @D60.l android.content.Intent intent, @D60.m g.a<androidx.activity.result.ActivityResult> aVar) throws yt.f {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(intent, "intent");
        if (!(activity instanceof androidx.activity.ComponentActivity)) {
            throw new yt.f("current activity must be a ActivityResultCaller...");
        }
        ut.b orDefault = this.a.getOrDefault(((androidx.activity.ComponentActivity) activity).getIntent().getStringExtra(ut.b.d), null);
        if (orDefault != null) {
            orDefault.b(intent, aVar);
        }
    }

    public final void b(@D60.l java.lang.String str, @D60.l ut.b bVar) {
        kotlin.jvm.internal.K.p(str, "activityResultContractKey");
        kotlin.jvm.internal.K.p(bVar, "activityResultContract");
        this.a.put(str, bVar);
    }

    public final void c(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "activityResultContractKey");
        ut.b bVar = this.a.get(str);
        if (bVar != null) {
            bVar.d();
        }
        this.a.remove(str);
    }
}
