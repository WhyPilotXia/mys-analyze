package f50;

@Lw.m
/* renamed from: f50.h, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0900h {
    public static final java.lang.String a = "ApiCompatUtil";
    public static final /* synthetic */ boolean b = false;

    public static int a(android.content.Context context, java.lang.String permission, int pid, int uid) {
        try {
            return context.checkPermission(permission, pid, uid);
        } catch (java.lang.RuntimeException unused) {
            return -1;
        }
    }

    public static void b(android.view.View view) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        if (android.os.Build.VERSION.SDK_INT < 34) {
            return;
        }
        try {
            java.lang.Float f = (java.lang.Float) android.view.View.class.getMethod("getHandwritingBoundsOffsetTop", null).invoke(view, null);
            f.floatValue();
            java.lang.Float f2 = (java.lang.Float) android.view.View.class.getMethod("getHandwritingBoundsOffsetLeft", null).invoke(view, null);
            f2.floatValue();
            java.lang.Float f3 = (java.lang.Float) android.view.View.class.getMethod("getHandwritingBoundsOffsetRight", null).invoke(view, null);
            f3.floatValue();
            java.lang.Class cls = java.lang.Float.TYPE;
            android.view.View.class.getMethod("setHandwritingBoundsOffsets", cls, cls, cls, cls).invoke(view, f2, f, f3, 0);
        } catch (java.lang.IllegalAccessException | java.lang.NoSuchMethodException | java.lang.NullPointerException | java.lang.reflect.InvocationTargetException unused) {
        }
    }

    public static int c() throws java.lang.NoSuchFieldException, java.lang.SecurityException {
        try {
            java.lang.reflect.Field declaredField = android.app.ActivityOptions.class.getDeclaredField("MODE_BACKGROUND_ACTIVITY_START_ALLOW_ALWAYS");
            declaredField.setAccessible(true);
            return declaredField.getInt(null);
        } catch (java.lang.IllegalAccessException | java.lang.NoSuchFieldException e) {
            throw new java.lang.RuntimeException("Background start mode cannot be found.", e);
        }
    }

    public static android.graphics.Bitmap d(android.content.ContentResolver cr, android.net.Uri uri) throws java.io.IOException {
        return android.graphics.ImageDecoder.decodeBitmap(android.graphics.ImageDecoder.createSource(cr, uri));
    }

    public static byte[] e(java.lang.String str) {
        return str.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public static android.graphics.drawable.Drawable f(android.content.res.Resources res, int id) throws android.content.res.Resources.NotFoundException {
        return g(res, id, 0);
    }

    public static android.graphics.drawable.Drawable g(android.content.res.Resources res, int id, int density) {
        android.os.StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = android.os.StrictMode.allowThreadDiskReads();
        try {
            android.graphics.drawable.Drawable drawable = density == 0 ? res.getDrawable(id, null) : res.getDrawableForDensity(id, density, null);
            android.os.StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return drawable;
        } catch (java.lang.Throwable th) {
            android.os.StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th;
        }
    }

    public static java.util.List<java.lang.Integer> h(android.app.Activity activity) {
        android.hardware.display.DisplayManager displayManager;
        if (android.os.Build.VERSION.SDK_INT < 29) {
            return new java.util.ArrayList();
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        if (activity == null || (displayManager = (android.hardware.display.DisplayManager) activity.getSystemService("display")) == null) {
            return arrayList;
        }
        android.view.Display[] displays = displayManager.getDisplays();
        android.app.ActivityManager activityManager = (android.app.ActivityManager) activity.getSystemService("activity");
        for (android.view.Display display : displays) {
            if (display.getState() == 2 && activityManager.isActivityStartAllowedOnDisplay(activity, display.getDisplayId(), new android.content.Intent(activity, activity.getClass()))) {
                arrayList.add(java.lang.Integer.valueOf(display.getDisplayId()));
            }
        }
        return arrayList;
    }

    public static boolean i() {
        if (android.os.Build.VERSION.SDK_INT >= 29) {
            return android.app.ActivityManager.isRunningInUserTestHarness();
        }
        return false;
    }

    public static void j(android.app.ActivityOptions options) {
        int i = android.os.Build.VERSION.SDK_INT;
        if (i < 34) {
            return;
        }
        if (i <= 35) {
            options.setPendingIntentBackgroundActivityStartMode(1);
        } else {
            options.setPendingIntentBackgroundActivityStartMode(c());
        }
    }

    public static void k(android.app.ActivityOptions options) {
        if (android.os.Build.VERSION.SDK_INT < 34) {
            return;
        }
        options.setPendingIntentCreatorBackgroundActivityStartMode(1);
    }
}
