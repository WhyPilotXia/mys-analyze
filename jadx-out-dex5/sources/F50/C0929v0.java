package f50;

@Lw.m
/* renamed from: f50.v0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0929v0 {
    public static final java.lang.String a = "android.software.xr.api.openxr";
    public static final java.lang.String b = "PackageManagerUtils";
    public static final android.content.Intent c = new android.content.Intent().setAction("android.intent.action.VIEW").addCategory("android.intent.category.BROWSABLE").setData(android.net.Uri.fromParts("http", "", null));

    public static boolean a(android.content.Intent intent) {
        return b(intent, 0);
    }

    public static boolean b(android.content.Intent intent, int flags) {
        return !h(intent, flags).isEmpty();
    }

    public static android.content.Intent c() {
        return new android.content.Intent("android.intent.action.MAIN").addCategory("android.intent.category.HOME");
    }

    public static void d(java.lang.RuntimeException e, android.content.Intent intent) {
        if (!(e instanceof java.lang.NullPointerException) && !(e.getCause() instanceof android.os.TransactionTooLargeException)) {
            throw e;
        }
        f50.C0909l0.o(b, "Could not resolve Activity for intent " + intent.toString(), e);
    }

    public static boolean e(java.lang.String feature) {
        return f50.C0869I.f().getPackageManager().hasSystemFeature(feature);
    }

    public static java.util.List<android.content.pm.ResolveInfo> f() {
        return h(c(), 131072);
    }

    public static java.util.List<android.content.pm.ResolveInfo> g() {
        return h(c, 983040);
    }

    public static java.util.List<android.content.pm.ResolveInfo> h(android.content.Intent intent, int flags) {
        try {
            f50.Q0 q0C = f50.Q0.c();
            try {
                java.util.List<android.content.pm.ResolveInfo> listQueryIntentActivities = f50.C0869I.f().getPackageManager().queryIntentActivities(intent, flags);
                if (q0C != null) {
                    q0C.close();
                }
                return listQueryIntentActivities;
            } finally {
            }
        } catch (java.lang.RuntimeException e) {
            d(e, intent);
            return java.util.Collections.emptyList();
        }
    }

    public static android.content.pm.ResolveInfo i(android.content.Intent intent, int flags) {
        try {
            f50.Q0 q0D = f50.Q0.d();
            try {
                android.content.pm.ResolveInfo resolveInfoResolveActivity = f50.C0869I.f().getPackageManager().resolveActivity(intent, flags);
                if (q0D != null) {
                    q0D.close();
                }
                return resolveInfoResolveActivity;
            } finally {
            }
        } catch (java.lang.RuntimeException e) {
            d(e, intent);
            return null;
        }
    }

    public static android.content.pm.ResolveInfo j() {
        return i(c, 65536);
    }
}
