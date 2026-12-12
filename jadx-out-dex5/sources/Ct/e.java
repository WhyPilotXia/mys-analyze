package Ct;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class e implements Ct.a {

    @D60.l
    public final android.content.Context a;

    @D60.l
    public final kotlin.Lazy b;

    public e(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        this.a = context;
        this.b = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: Ct.d
            public final java.lang.Object invoke() {
                return Ct.e.e(this.a);
            }
        });
    }

    public static final android.content.SharedPreferences e(Ct.e eVar) {
        return eVar.a.getSharedPreferences(Ct.b.c, 0);
    }

    @Override // Ct.a
    public void a(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "flagsJson");
        d().edit().putString(Ct.b.d, str).apply();
    }

    @Override // Ct.a
    @D60.m
    public java.lang.String b() {
        return d().getString(Ct.b.d, null);
    }

    @Override // Ct.a
    public void clear() {
        d().edit().remove(Ct.b.d).apply();
    }

    public final android.content.SharedPreferences d() {
        return (android.content.SharedPreferences) this.b.getValue();
    }
}
