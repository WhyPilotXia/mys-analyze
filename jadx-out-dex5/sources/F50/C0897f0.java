package f50;

@Lw.m
/* renamed from: f50.f0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0897f0 {
    public static final java.lang.String a = "IntentUtils";
    public static final java.lang.String b = "android-app";
    public static final java.lang.String c = "trusted_application_code_extra";
    public static android.content.ComponentName d;
    public static final java.lang.Object e = new java.lang.Object();
    public static boolean f;
    public static final /* synthetic */ boolean g = false;

    public static long A(android.os.Bundle bundle, java.lang.String name, long defaultValue) {
        try {
            return bundle.getLong(name, defaultValue);
        } catch (java.lang.Throwable unused) {
            f50.C0909l0.b(a, "getLong failed on bundle " + java.lang.String.valueOf(bundle));
            return defaultValue;
        }
    }

    public static long B(android.content.Intent intent, java.lang.String name, long defaultValue) {
        try {
            return intent.getLongExtra(name, defaultValue);
        } catch (java.lang.Throwable unused) {
            f50.C0909l0.b(a, "getLongExtra failed on intent " + java.lang.String.valueOf(intent));
            return defaultValue;
        }
    }

    public static <T extends android.os.Parcelable> T C(android.os.Bundle bundle, java.lang.String str) {
        try {
            return (T) bundle.getParcelable(str);
        } catch (java.lang.Throwable unused) {
            f50.C0909l0.b(a, "getParcelable failed on bundle " + java.lang.String.valueOf(bundle));
            return null;
        }
    }

    public static android.os.Parcelable[] D(android.content.Intent intent, java.lang.String name) {
        try {
            return intent.getParcelableArrayExtra(name);
        } catch (java.lang.Throwable unused) {
            f50.C0909l0.b(a, "getParcelableArrayExtra failed on intent " + java.lang.String.valueOf(intent));
            return null;
        }
    }

    public static <T extends android.os.Parcelable> java.util.ArrayList<T> E(android.os.Bundle bundle, java.lang.String name) {
        try {
            return bundle.getParcelableArrayList(name);
        } catch (java.lang.Throwable unused) {
            f50.C0909l0.b(a, "getParcelableArrayList failed on bundle " + java.lang.String.valueOf(bundle));
            return null;
        }
    }

    public static <T extends android.os.Parcelable> T F(android.content.Intent intent, java.lang.String str) {
        try {
            return (T) intent.getParcelableExtra(str);
        } catch (java.lang.Throwable unused) {
            f50.C0909l0.b(a, "getParcelableExtra failed on intent " + java.lang.String.valueOf(intent));
            return null;
        }
    }

    public static <T extends java.io.Serializable> T G(android.content.Intent intent, java.lang.String str) {
        try {
            return (T) intent.getSerializableExtra(str);
        } catch (java.lang.ClassCastException e2) {
            f50.C0909l0.o(a, "Invalide class for Serializable: " + str, e2);
            return null;
        } catch (java.lang.Throwable unused) {
            f50.C0909l0.b(a, "getSerializableExtra failed on intent " + java.lang.String.valueOf(intent));
            return null;
        }
    }

    public static java.lang.String H(android.os.Bundle bundle, java.lang.String name) {
        try {
            return bundle.getString(name);
        } catch (java.lang.Throwable unused) {
            f50.C0909l0.b(a, "getString failed on bundle " + java.lang.String.valueOf(bundle));
            return null;
        }
    }

    public static java.util.ArrayList<java.lang.String> I(android.content.Intent intent, java.lang.String name) {
        try {
            return intent.getStringArrayListExtra(name);
        } catch (java.lang.Throwable unused) {
            f50.C0909l0.b(a, "getStringArrayListExtra failed on intent " + java.lang.String.valueOf(intent));
            return null;
        }
    }

    public static java.lang.String J(android.content.Intent intent, java.lang.String name) {
        try {
            return intent.getStringExtra(name);
        } catch (java.lang.Throwable unused) {
            f50.C0909l0.b(a, "getStringExtra failed on intent " + java.lang.String.valueOf(intent));
            return null;
        }
    }

    public static boolean K(android.content.Intent intent, java.lang.String name) {
        try {
            return intent.hasExtra(name);
        } catch (java.lang.Throwable unused) {
            f50.C0909l0.b(a, "hasExtra failed on intent " + java.lang.String.valueOf(intent));
            return false;
        }
    }

    public static void L(android.content.Intent intent, java.lang.String name, android.os.IBinder binder) {
        if (intent == null) {
            return;
        }
        android.os.Bundle bundle = new android.os.Bundle();
        try {
            bundle.putBinder(name, binder);
        } catch (java.lang.Throwable unused) {
            f50.C0909l0.b(a, "putBinder failed on bundle " + java.lang.String.valueOf(bundle));
        }
        intent.putExtras(bundle);
    }

    public static void M(android.content.Intent intent, java.lang.String name) {
        try {
            intent.removeExtra(name);
        } catch (java.lang.Throwable unused) {
            f50.C0909l0.b(a, "removeExtra failed on intent " + java.lang.String.valueOf(intent));
        }
    }

    public static boolean N(android.content.Context context, android.content.Intent intent) {
        return O(context, intent, null);
    }

    public static boolean O(android.content.Context context, android.content.Intent intent, android.os.Bundle bundle) {
        try {
            context.startActivity(intent, bundle);
            return true;
        } catch (android.content.ActivityNotFoundException unused) {
            return false;
        }
    }

    public static android.content.Intent P(final android.content.Intent incomingIntent) {
        if (android.os.Build.VERSION.SDK_INT >= 33) {
            return incomingIntent;
        }
        if (incomingIntent == null) {
            return null;
        }
        try {
            incomingIntent.getBooleanExtra("TriggerUnparcel", false);
            return incomingIntent;
        } catch (android.os.BadParcelableException e2) {
            return m(incomingIntent, e2);
        } catch (java.lang.RuntimeException e3) {
            if (e3.getCause() instanceof java.lang.ClassNotFoundException) {
                return m(incomingIntent, e3);
            }
            throw e3;
        }
    }

    public static void Q(boolean isTrusted) {
        f = isTrusted;
        f50.N0.h(new java.lang.Runnable() { // from class: f50.e0
            @Override // java.lang.Runnable
            public final void run() {
                f50.C0897f0.f = false;
            }
        });
    }

    public static void b(android.content.Intent intent) {
        if (h(intent)) {
            intent.putExtra(c, c());
        }
    }

    public static android.app.PendingIntent c() {
        android.content.Intent intent = new android.content.Intent();
        android.content.Context contextF = f50.C0869I.f();
        intent.setComponent(d(contextF.getPackageName()));
        return android.app.PendingIntent.getActivity(contextF, 0, intent, g(false));
    }

    public static android.content.ComponentName d(java.lang.String packageName) {
        synchronized (e) {
            try {
                if (d == null) {
                    d = new android.content.ComponentName(packageName, "FakeClass");
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return d;
    }

    public static <T extends android.os.Parcelable> java.util.ArrayList<T> e(android.content.Intent intent, java.lang.String name) {
        try {
            return intent.getParcelableArrayListExtra(name);
        } catch (java.lang.Throwable unused) {
            f50.C0909l0.b(a, "getParcelableArrayListExtra failed on intent " + java.lang.String.valueOf(intent));
            return null;
        }
    }

    public static int f(android.content.Intent intent) {
        android.os.Parcel parcelObtain = android.os.Parcel.obtain();
        intent.writeToParcel(parcelObtain, 0);
        return parcelObtain.dataSize();
    }

    public static int g(boolean mutable) {
        return !mutable ? x60.c.A : android.os.Build.VERSION.SDK_INT >= 31 ? 33554432 : 0;
    }

    public static boolean h(android.content.Intent intent) {
        boolean zIsEmpty = android.text.TextUtils.isEmpty(intent.getPackage());
        java.lang.String strD = org.chromium.base.ApkInfo.d();
        boolean z = !zIsEmpty && strD.equals(intent.getPackage());
        android.content.ComponentName component = intent.getComponent();
        if (component == null || !strD.equals(component.getPackageName())) {
            return z;
        }
        if (zIsEmpty) {
            return true;
        }
        return z;
    }

    public static boolean i(android.content.Intent intent) {
        return (intent.getFlags() & 268959744) != 0;
    }

    public static boolean j(android.content.Intent intent) {
        return intent != null && android.text.TextUtils.equals(intent.getAction(), "android.intent.action.MAIN") && intent.hasCategory("android.intent.category.LAUNCHER") && (intent.getFlags() & 1048576) == 0;
    }

    @Lw.c("null -> false")
    public static boolean k(android.content.Intent intent) {
        if (intent == null) {
            return false;
        }
        if (f) {
            return true;
        }
        android.app.PendingIntent pendingIntent = (android.app.PendingIntent) F(intent, c);
        if (pendingIntent == null) {
            return false;
        }
        return c().equals(pendingIntent);
    }

    public static android.content.Intent m(android.content.Intent intent, java.lang.Exception e2) {
        f50.C0909l0.o(a, "Invalid incoming intent.", e2);
        return intent.replaceExtras((android.os.Bundle) null);
    }

    public static void n(java.lang.RuntimeException e2, android.content.Intent intent) {
        if (!(e2.getCause() instanceof android.os.TransactionTooLargeException)) {
            throw e2;
        }
        f50.C0909l0.o(a, "Could not resolve Activity for intent " + intent.toString(), e2);
    }

    public static android.os.IBinder o(android.os.Bundle bundle, java.lang.String name) {
        if (bundle == null) {
            return null;
        }
        try {
            return bundle.getBinder(name);
        } catch (java.lang.Throwable unused) {
            f50.C0909l0.b(a, "getBinder failed on bundle " + java.lang.String.valueOf(bundle));
            return null;
        }
    }

    public static android.os.IBinder p(android.content.Intent intent, java.lang.String name) {
        if (intent.hasExtra(name)) {
            return o(intent.getExtras(), name);
        }
        return null;
    }

    public static boolean q(android.os.Bundle bundle, java.lang.String name, boolean defaultValue) {
        try {
            return bundle.getBoolean(name, defaultValue);
        } catch (java.lang.Throwable unused) {
            f50.C0909l0.b(a, "getBoolean failed on bundle " + java.lang.String.valueOf(bundle));
            return defaultValue;
        }
    }

    public static boolean r(android.content.Intent intent, java.lang.String name, boolean defaultValue) {
        try {
            return intent.getBooleanExtra(name, defaultValue);
        } catch (java.lang.Throwable unused) {
            f50.C0909l0.b(a, "getBooleanExtra failed on intent " + java.lang.String.valueOf(intent));
            return defaultValue;
        }
    }

    public static android.os.Bundle s(android.os.Bundle bundle, java.lang.String name) {
        try {
            return bundle.getBundle(name);
        } catch (java.lang.Throwable unused) {
            f50.C0909l0.b(a, "getBundle failed on bundle " + java.lang.String.valueOf(bundle));
            return null;
        }
    }

    public static android.os.Bundle t(android.content.Intent intent, java.lang.String name) {
        try {
            return intent.getBundleExtra(name);
        } catch (java.lang.Throwable unused) {
            f50.C0909l0.b(a, "getBundleExtra failed on intent " + java.lang.String.valueOf(intent));
            return null;
        }
    }

    public static byte[] u(android.content.Intent intent, java.lang.String name) {
        try {
            return intent.getByteArrayExtra(name);
        } catch (java.lang.Throwable unused) {
            f50.C0909l0.b(a, "getByteArrayExtra failed on intent " + java.lang.String.valueOf(intent));
            return null;
        }
    }

    public static float[] v(android.os.Bundle bundle, java.lang.String name) {
        try {
            return bundle.getFloatArray(name);
        } catch (java.lang.Throwable unused) {
            f50.C0909l0.b(a, "getFloatArray failed on bundle " + java.lang.String.valueOf(bundle));
            return null;
        }
    }

    public static int w(android.os.Bundle bundle, java.lang.String name, int defaultValue) {
        try {
            return bundle.getInt(name, defaultValue);
        } catch (java.lang.Throwable unused) {
            f50.C0909l0.b(a, "getInt failed on bundle " + java.lang.String.valueOf(bundle));
            return defaultValue;
        }
    }

    public static int[] x(android.os.Bundle bundle, java.lang.String name) {
        try {
            return bundle.getIntArray(name);
        } catch (java.lang.Throwable unused) {
            f50.C0909l0.b(a, "getIntArray failed on bundle " + java.lang.String.valueOf(bundle));
            return null;
        }
    }

    public static int[] y(android.content.Intent intent, java.lang.String name) {
        try {
            return intent.getIntArrayExtra(name);
        } catch (java.lang.Throwable unused) {
            f50.C0909l0.b(a, "getIntArrayExtra failed on intent " + java.lang.String.valueOf(intent));
            return null;
        }
    }

    public static int z(android.content.Intent intent, java.lang.String name, int defaultValue) {
        try {
            return intent.getIntExtra(name, defaultValue);
        } catch (java.lang.Throwable unused) {
            f50.C0909l0.b(a, "getIntExtra failed on intent " + java.lang.String.valueOf(intent));
            return defaultValue;
        }
    }
}
