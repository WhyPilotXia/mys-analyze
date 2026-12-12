package Lt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class d {

    @D60.l
    public static final Lt.d a = new Lt.d();

    @D60.l
    public static final java.lang.String b = "mihoyo_lasion_pay_sdk";

    @D60.m
    public final java.lang.String a(@D60.m java.lang.String str) {
        android.content.Context contextC = It.c.d().c();
        return contextC == null ? "" : contextC.getSharedPreferences(b, 0).getString(str, "");
    }

    public final void b(@D60.m java.lang.String str) {
        android.content.Context contextC = It.c.d().c();
        if (contextC == null) {
            return;
        }
        contextC.getSharedPreferences(b, 0).edit().remove(str).apply();
    }

    public final void c(@D60.m java.lang.String str, @D60.m java.lang.String str2) {
        android.content.Context contextC = It.c.d().c();
        if (contextC == null) {
            return;
        }
        contextC.getSharedPreferences(b, 0).edit().putString(str, str2).apply();
    }
}
