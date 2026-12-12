package org.chromium.base;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class BundleUtils {
    public static final java.lang.String a = "BundleUtils";
    public static final java.lang.String b = "split_compat_loaded_splits";
    public static final android.util.ArrayMap<java.lang.String, java.lang.ClassLoader> c = new android.util.ArrayMap<>();
    public static final java.util.Map<java.lang.String, java.lang.ClassLoader> d = java.util.Collections.synchronizedMap(new android.util.ArrayMap());
    public static org.chromium.base.BundleUtils.b e;
    public static java.util.ArrayList<java.lang.String> f;
    public static java.lang.Boolean g;
    public static final /* synthetic */ boolean h = false;

    public class a extends android.content.ContextWrapper {
        public final /* synthetic */ java.lang.ClassLoader a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(android.content.Context arg0, final java.lang.ClassLoader val$splitClassLoader) {
            super(arg0);
            this.a = val$splitClassLoader;
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public java.lang.ClassLoader getClassLoader() {
            return this.a;
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public java.lang.Object getSystemService(java.lang.String name) {
            java.lang.Object systemService = super.getSystemService(name);
            return "layout_inflater".equals(name) ? ((android.view.LayoutInflater) systemService).cloneInContext(this) : systemService;
        }
    }

    public static class b extends java.lang.ClassLoader {
        public static final java.lang.String a = "SplitCompatClassLoader";

        public b() {
            super(f50.C0869I.f().getClassLoader());
            f50.C0909l0.u(a, "Splits: %s", org.chromium.base.BundleUtils.f);
        }

        public final java.lang.Class<?> a(java.lang.String className) throws java.lang.ClassNotFoundException {
            java.util.Iterator it = org.chromium.base.BundleUtils.d.values().iterator();
            while (it.hasNext()) {
                try {
                    return ((java.lang.ClassLoader) it.next()).loadClass(className);
                } catch (java.lang.ClassNotFoundException unused) {
                }
            }
            return null;
        }

        public final void b() {
            java.util.Iterator it = ((java.util.ArrayList) Kw.b.b(org.chromium.base.BundleUtils.f)).iterator();
            while (it.hasNext()) {
                java.lang.String str = (java.lang.String) it.next();
                if (!org.chromium.base.BundleUtils.d.containsKey(str)) {
                    org.chromium.base.BundleUtils.r(str);
                }
            }
            org.chromium.base.BundleUtils.f = null;
        }

        @Override // java.lang.ClassLoader
        public java.lang.Class<?> findClass(java.lang.String cn) throws java.lang.ClassNotFoundException {
            java.lang.Class<?> clsA = a(cn);
            if (clsA != null) {
                return clsA;
            }
            if (!cn.startsWith("android.")) {
                if (org.chromium.base.BundleUtils.f != null) {
                    b();
                    java.lang.Class<?> clsA2 = a(cn);
                    if (clsA2 != null) {
                        return clsA2;
                    }
                }
                f50.C0909l0.N(a, "No class %s amongst %s", cn, android.text.TextUtils.join(b60.C0535b.h, org.chromium.base.BundleUtils.d.keySet()));
            }
            throw new java.lang.ClassNotFoundException(cn);
        }
    }

    public static void e(android.content.Context splitContext, java.lang.String splitName) {
        java.lang.ClassLoader parent = splitContext.getClassLoader().getParent();
        android.content.Context contextF = f50.C0869I.f();
        boolean z = true;
        boolean z2 = (parent.equals(org.chromium.base.BundleUtils.class.getClassLoader()) || contextF == null || parent.equals(contextF.getClassLoader())) ? false : true;
        android.util.ArrayMap<java.lang.String, java.lang.ClassLoader> arrayMap = c;
        synchronized (arrayMap) {
            if (z2) {
                try {
                    if (!arrayMap.containsKey(splitName)) {
                        arrayMap.put(splitName, new dalvik.system.PathClassLoader(m(splitName), contextF.getClassLoader()));
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
            java.lang.ClassLoader classLoader = arrayMap.get(splitName);
            if (classLoader == null) {
                arrayMap.put(splitName, splitContext.getClassLoader());
            } else if (!classLoader.equals(splitContext.getClassLoader())) {
                s(splitContext, classLoader);
            }
            z = z2;
        }
        i50.C1028g.f("Android.IsolatedSplits.ClassLoaderReplaced." + splitName, z);
    }

    public static boolean f(java.lang.ClassLoader classLoader, java.lang.String className) throws java.lang.ClassNotFoundException {
        try {
            java.lang.Class.forName(className, false, classLoader);
            return true;
        } catch (java.lang.ClassNotFoundException unused) {
            return false;
        }
    }

    public static void g(android.content.Context baseContext, android.app.Activity activity) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        android.os.Bundle extras;
        java.lang.ClassLoader classLoader = activity.getClass().getClassLoader();
        if (classLoader != baseContext.getClassLoader()) {
            f50.C0909l0.M(a, "Mismatched ClassLoaders between Activity and context (fixing): %s", activity.getClass());
            s(baseContext, classLoader);
            android.content.Intent intent = activity.getIntent();
            if (intent == null || (extras = intent.getExtras()) == null) {
                return;
            }
            extras.setClassLoader(classLoader);
        }
    }

    @internal.org.jni_zero.CalledByNative
    public static java.lang.String getNativeLibraryPath(java.lang.String libraryName, java.lang.String splitName) {
        f50.Q0 q0C = f50.Q0.c();
        try {
            java.lang.String strFindLibrary = ((dalvik.system.BaseDexClassLoader) org.chromium.base.BundleUtils.class.getClassLoader()).findLibrary(libraryName);
            if (strFindLibrary != null) {
                if (q0C != null) {
                    q0C.close();
                }
                return strFindLibrary;
            }
            java.lang.ClassLoader classLoader = f50.C0869I.f().getClassLoader();
            if (classLoader instanceof dalvik.system.BaseDexClassLoader) {
                strFindLibrary = ((dalvik.system.BaseDexClassLoader) classLoader).findLibrary(libraryName);
            } else if (classLoader instanceof f50.f1) {
                strFindLibrary = ((f50.f1) classLoader).findLibrary(libraryName);
            }
            if (strFindLibrary != null) {
                if (q0C != null) {
                    q0C.close();
                }
                return strFindLibrary;
            }
            java.lang.String strL = l(libraryName, splitName);
            if (q0C != null) {
                q0C.close();
            }
            return strL;
        } catch (java.lang.Throwable th) {
            if (q0C != null) {
                try {
                    q0C.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static android.content.Context h(android.content.Context context, java.lang.String splitName) {
        return !o(splitName) ? context : new org.chromium.base.BundleUtils.a(context, r(splitName));
    }

    @internal.org.jni_zero.CalledByNative
    public static boolean hasAnyInstalledSplits() {
        if (g == null) {
            java.lang.String[] strArr = f50.C0869I.f().getApplicationInfo().splitNames;
            g = java.lang.Boolean.valueOf(strArr != null && strArr.length > 0);
        }
        return g.booleanValue();
    }

    public static android.content.Context i(java.lang.String splitName) {
        if (!o(splitName)) {
            return f50.C0869I.f();
        }
        try {
            f50.Q0 q0C = f50.Q0.c();
            try {
                android.content.Context contextCreateContextForSplit = f50.C0869I.f().createContextForSplit(splitName);
                if (q0C != null) {
                    q0C.close();
                }
                e(contextCreateContextForSplit, splitName);
                return contextCreateContextForSplit;
            } finally {
            }
        } catch (android.content.pm.PackageManager.NameNotFoundException e2) {
            throw f50.C0899g0.a(e2);
        }
    }

    public static java.lang.String j() {
        return !hasAnyInstalledSplits() ? "<none>" : android.text.TextUtils.join(",", f50.C0869I.f().getApplicationInfo().splitNames);
    }

    public static java.lang.ClassLoader k(java.lang.String splitName) {
        java.lang.ClassLoader classLoader;
        if (!o(splitName)) {
            return org.chromium.base.BundleUtils.class.getClassLoader();
        }
        android.util.ArrayMap<java.lang.String, java.lang.ClassLoader> arrayMap = c;
        synchronized (arrayMap) {
            classLoader = arrayMap.get(splitName);
        }
        if (classLoader == null) {
            i(splitName);
            synchronized (arrayMap) {
                classLoader = arrayMap.get(splitName);
            }
        }
        return classLoader;
    }

    public static java.lang.String l(java.lang.String libraryName, java.lang.String splitName) {
        java.lang.String strM = m(splitName);
        if (strM == null) {
            return null;
        }
        try {
            android.content.pm.ApplicationInfo applicationInfo = f50.C0869I.f().getApplicationInfo();
            return strM + "!/lib/" + ((java.lang.String) applicationInfo.getClass().getField("primaryCpuAbi").get(applicationInfo)) + K50.c.r + java.lang.System.mapLibraryName(libraryName);
        } catch (java.lang.ReflectiveOperationException e2) {
            throw f50.C0899g0.a(e2);
        }
    }

    @i.Y(api = 26)
    public static java.lang.String m(java.lang.String splitName) {
        int iBinarySearch;
        android.content.pm.ApplicationInfo applicationInfo = f50.C0869I.f().getApplicationInfo();
        java.lang.String[] strArr = applicationInfo.splitNames;
        if (strArr != null && (iBinarySearch = java.util.Arrays.binarySearch(strArr, splitName)) >= 0) {
            return applicationInfo.splitSourceDirs[iBinarySearch];
        }
        return null;
    }

    public static java.lang.ClassLoader n() {
        if (e == null) {
            e = new org.chromium.base.BundleUtils.b();
        }
        return e;
    }

    public static boolean o(java.lang.String splitName) {
        return hasAnyInstalledSplits() && m(splitName) != null;
    }

    public static java.lang.Object q(java.lang.String className, java.lang.String splitName) {
        try {
            return k(splitName).loadClass(className).newInstance();
        } catch (java.lang.ReflectiveOperationException e2) {
            throw f50.C0899g0.a(e2);
        }
    }

    public static java.lang.ClassLoader r(java.lang.String splitName) {
        java.lang.ClassLoader classLoaderK = k(splitName);
        d.put(splitName, classLoaderK);
        return classLoaderK;
    }

    public static void s(android.content.Context baseContext, java.lang.ClassLoader classLoader) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        while (baseContext instanceof android.content.ContextWrapper) {
            baseContext = ((android.content.ContextWrapper) baseContext).getBaseContext();
        }
        try {
            java.lang.reflect.Field declaredField = baseContext.getClass().getDeclaredField("mClassLoader");
            declaredField.setAccessible(true);
            declaredField.set(baseContext, classLoader);
        } catch (java.lang.ReflectiveOperationException e2) {
            throw f50.C0899g0.a(e2);
        }
    }

    public static void t() {
        c.clear();
        d.clear();
        e = null;
        f = null;
    }

    public static void u(android.os.Bundle savedInstanceState) {
        if (savedInstanceState == null) {
            return;
        }
        java.util.ArrayList<java.lang.String> stringArrayList = savedInstanceState.getStringArrayList(b);
        f = stringArrayList;
        if (stringArrayList == null || !stringArrayList.contains("google3")) {
            return;
        }
        f.add("on_demand");
        f.remove("google3");
    }

    public static void v(android.os.Bundle outState) {
        outState.putStringArrayList(b, new java.util.ArrayList<>(d.keySet()));
    }

    public static void w(boolean newVal) {
        final java.lang.Boolean bool = g;
        g = java.lang.Boolean.valueOf(newVal);
        f50.N0.h(new java.lang.Runnable() { // from class: f50.r
            @Override // java.lang.Runnable
            public final void run() {
                org.chromium.base.BundleUtils.g = bool;
            }
        });
    }
}
