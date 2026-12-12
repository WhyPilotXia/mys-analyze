package ut;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class b {

    @D60.l
    public static final ut.b.a c = new ut.b.a(null);

    @D60.l
    public static final java.lang.String d = "ActivityResultContractKey";

    @D60.m
    public g.a<androidx.activity.result.ActivityResult> a;

    @D60.l
    public final g.h<android.content.Intent> b;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public b(@D60.l g.b bVar, @D60.l h.a<android.content.Intent, androidx.activity.result.ActivityResult> aVar) {
        kotlin.jvm.internal.K.p(bVar, "activityResultCaller");
        kotlin.jvm.internal.K.p(aVar, "activityResultContract");
        g.h<android.content.Intent> hVarRegisterForActivityResult = bVar.registerForActivityResult(aVar, new g.a() { // from class: ut.a
            public final void a(java.lang.Object obj) {
                ut.b.c(this.a, (androidx.activity.result.ActivityResult) obj);
            }
        });
        kotlin.jvm.internal.K.o(hVarRegisterForActivityResult, "activityResultCaller.reg…nActivityResult(it)\n    }");
        this.b = hVarRegisterForActivityResult;
    }

    public static final void c(ut.b bVar, androidx.activity.result.ActivityResult activityResult) {
        kotlin.jvm.internal.K.p(bVar, "this$0");
        g.a<androidx.activity.result.ActivityResult> aVar = bVar.a;
        if (aVar != null) {
            aVar.a(activityResult);
        }
    }

    public final void b(@D60.l android.content.Intent intent, @D60.m g.a<androidx.activity.result.ActivityResult> aVar) {
        kotlin.jvm.internal.K.p(intent, "intent");
        this.a = aVar;
        this.b.b(intent);
    }

    public final void d() {
        this.b.d();
    }
}
