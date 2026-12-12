package f50;

@Lw.m
/* renamed from: f50.E, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0865E {
    public static final java.lang.String a = "/data/local";
    public static final java.lang.String b = "/data/local/tmp";
    public static java.lang.String c;
    public static final /* synthetic */ boolean d = false;

    public static java.lang.String a(android.content.Context context) {
        if (android.provider.Settings.Global.getInt(context.getContentResolver(), "adb_enabled", 0) == 1) {
            return android.provider.Settings.Global.getString(context.getContentResolver(), "debug_app");
        }
        return null;
    }

    public static void b(java.lang.String fileName, java.util.function.Supplier<java.lang.Boolean> shouldUseDebugFlags) throws java.io.IOException {
        java.lang.String str = c;
        if (str != null) {
            fileName = str;
        }
        java.io.File file = new java.io.File(b, fileName);
        if (!file.exists() || !d(shouldUseDebugFlags)) {
            file = new java.io.File(a, fileName);
        }
        f50.C0864D.n(file.getPath());
    }

    public static void c(java.lang.String value) {
        c = value;
    }

    public static boolean d(java.util.function.Supplier<java.lang.Boolean> shouldUseDebugFlags) {
        if (shouldUseDebugFlags != null && shouldUseDebugFlags.get().booleanValue()) {
            return true;
        }
        android.content.Context contextF = f50.C0869I.f();
        return contextF.getPackageName().equals(a(contextF)) || org.chromium.base.AndroidInfo.d();
    }
}
