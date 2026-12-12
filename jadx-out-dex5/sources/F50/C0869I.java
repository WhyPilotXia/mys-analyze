package f50;

@Lw.m
@Mw.d("base::android")
/* renamed from: f50.I, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0869I {
    public static final java.lang.String a = "ContextUtils";
    public static android.content.Context b;
    public static final /* synthetic */ boolean c = false;

    /* renamed from: f50.I$a */
    public static class a {
        public static android.content.SharedPreferences a = f50.C0869I.d();
    }

    public static android.app.Activity c(android.content.Context context) {
        while (context instanceof android.content.ContextWrapper) {
            if (context instanceof android.app.Activity) {
                return (android.app.Activity) context;
            }
            context = ((android.content.ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    public static android.content.SharedPreferences d() {
        f50.Q0 q0D = f50.Q0.d();
        try {
            android.content.SharedPreferences defaultSharedPreferences = android.preference.PreferenceManager.getDefaultSharedPreferences(f());
            if (q0D != null) {
                q0D.close();
            }
            return defaultSharedPreferences;
        } catch (java.lang.Throwable th) {
            if (q0D != null) {
                try {
                    q0D.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static android.content.SharedPreferences e() {
        return f50.C0869I.a.a;
    }

    public static android.content.Context f() {
        return b;
    }

    public static java.lang.String g() {
        return android.app.Application.getProcessName();
    }

    public static void h(android.content.Context appContext) {
        j(appContext);
    }

    public static void i(android.content.Context appContext) {
        final android.content.Context context = b;
        j(appContext);
        final android.content.SharedPreferences sharedPreferences = f50.C0869I.a.a;
        f50.C0869I.a.a = d();
        f50.N0.h(new java.lang.Runnable() { // from class: f50.H
            @Override // java.lang.Runnable
            public final void run() {
                f50.C0869I.n(context, sharedPreferences);
            }
        });
    }

    public static void j(android.content.Context appContext) {
        if (Kw.a.a && (appContext instanceof android.app.Application)) {
            appContext = new android.content.ContextWrapper(appContext);
        }
        b = appContext;
    }

    public static boolean k() {
        return android.os.Process.isIsolated();
    }

    public static boolean l() {
        return android.os.Process.is64Bit();
    }

    public static boolean m() {
        if (android.os.Build.VERSION.SDK_INT >= 33) {
            return android.os.Process.isSdkSandbox();
        }
        return false;
    }

    public static /* synthetic */ void n(android.content.Context context, android.content.SharedPreferences sharedPreferences) {
        b = context;
        f50.C0869I.a.a = sharedPreferences;
    }

    public static android.content.Intent o(android.content.Context context, android.content.BroadcastReceiver receiver, android.content.IntentFilter filter, java.lang.String permission, android.os.Handler scheduler, int flags) {
        return context.registerReceiver(receiver, filter, permission, scheduler, flags);
    }

    public static android.content.Intent p(android.content.Context context, android.content.BroadcastReceiver receiver, android.content.IntentFilter filter, java.lang.String permission) {
        return o(context, receiver, filter, permission, null, 2);
    }

    public static android.content.Intent q(android.content.Context context, android.content.BroadcastReceiver receiver, android.content.IntentFilter filter) {
        return o(context, receiver, filter, null, null, 4);
    }

    public static android.content.Intent r(android.content.Context context, android.content.BroadcastReceiver receiver, android.content.IntentFilter filter, android.os.Handler scheduler) {
        return o(context, receiver, filter, null, scheduler, 4);
    }

    public static android.content.Intent s(android.content.Context context, android.content.BroadcastReceiver receiver, android.content.IntentFilter filter) {
        return o(context, receiver, filter, null, null, 0);
    }

    public static android.content.Intent t(android.content.Context context, android.content.BroadcastReceiver receiver, android.content.IntentFilter filter, android.os.Handler scheduler) {
        return o(context, receiver, filter, null, scheduler, 0);
    }
}
