package org.chromium.base;

@Lw.m
@Mw.d("base::android")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class ApplicationStatus {
    public static final java.lang.String a = "androidx.appcompat.app.ToolbarActionBar$ToolbarCallbackWrapper";
    public static final java.lang.String d = "cache_activity_taskid_enabled";

    @android.annotation.SuppressLint({"StaticFieldLeak"})
    public static android.app.Activity f;
    public static org.chromium.base.ApplicationStatus.f g;
    public static org.chromium.base.j<org.chromium.base.ApplicationStatus.e> h;
    public static org.chromium.base.j<org.chromium.base.ApplicationStatus.f> i;
    public static org.chromium.base.j<org.chromium.base.ApplicationStatus.j> j;
    public static org.chromium.base.j<org.chromium.base.ApplicationStatus.h> k;
    public static final /* synthetic */ boolean l = false;
    public static final java.util.Map<android.app.Activity, org.chromium.base.ApplicationStatus.d> b = java.util.Collections.synchronizedMap(new java.util.HashMap());
    public static final java.util.Map<android.app.Activity, java.lang.Integer> c = java.util.Collections.synchronizedMap(new java.util.HashMap());

    @javax.annotation.concurrent.GuardedBy("sActivityInfo")
    @android.annotation.SuppressLint({"SupportAnnotationUsage"})
    public static int e = 0;

    public class a implements org.chromium.base.ApplicationStatus.j {
        @Override // org.chromium.base.ApplicationStatus.j
        public void a(android.app.Activity activity, boolean hasFocus) {
            int iN;
            if (!hasFocus || activity == org.chromium.base.ApplicationStatus.f || (iN = org.chromium.base.ApplicationStatus.n(activity)) == 6 || iN == 5) {
                return;
            }
            org.chromium.base.ApplicationStatus.f = activity;
        }
    }

    public class b extends f50.AbstractC0886a {
        public static final /* synthetic */ boolean a = false;

        @Override // f50.AbstractC0886a
        public void a(android.app.Activity activity, int newState) {
            if (newState == 1) {
                activity.getWindow().setCallback(org.chromium.base.ApplicationStatus.h(activity, activity.getWindow().getCallback()));
            }
            org.chromium.base.ApplicationStatus.u(activity, newState);
        }
    }

    public class c implements java.lang.Runnable {

        public class a implements org.chromium.base.ApplicationStatus.f {
            public a() {
            }

            @Override // org.chromium.base.ApplicationStatus.f
            public void a(int newState) {
                org.chromium.base.c.b().a(newState);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (org.chromium.base.ApplicationStatus.g != null) {
                return;
            }
            org.chromium.base.ApplicationStatus.g = new org.chromium.base.ApplicationStatus.c.a();
            org.chromium.base.ApplicationStatus.x(org.chromium.base.ApplicationStatus.g);
        }
    }

    public static class d {
        public int a;
        public final org.chromium.base.j<org.chromium.base.ApplicationStatus.e> b;

        public org.chromium.base.j<org.chromium.base.ApplicationStatus.e> a() {
            return this.b;
        }

        public int b() {
            return this.a;
        }

        public void c(int status) {
            this.a = status;
        }

        public d() {
            this.a = 6;
            this.b = new org.chromium.base.j<>();
        }
    }

    public interface e {
        void a(android.app.Activity activity, int newState);
    }

    public interface f {
        void a(int newState);
    }

    public interface g {
        void a(int newState);
    }

    public interface h {
        void a(int taskId, boolean isVisible);
    }

    @i.n0
    public static class i implements java.lang.reflect.InvocationHandler {
        public final android.view.Window.Callback a;
        public final android.app.Activity b;

        public i(android.app.Activity activity, android.view.Window.Callback callback) {
            this.a = callback;
            this.b = activity;
        }

        public void a(boolean hasFocus) {
            this.a.onWindowFocusChanged(hasFocus);
            if (org.chromium.base.ApplicationStatus.j != null) {
                java.util.Iterator it = org.chromium.base.ApplicationStatus.j.iterator();
                while (it.hasNext()) {
                    ((org.chromium.base.ApplicationStatus.j) it.next()).a(this.b, hasFocus);
                }
            }
        }

        @Override // java.lang.reflect.InvocationHandler
        public java.lang.Object invoke(java.lang.Object proxy, java.lang.reflect.Method method, java.lang.Object[] args) throws java.lang.Throwable {
            if (method.getName().equals("onWindowFocusChanged") && args.length == 1) {
                java.lang.Object obj = args[0];
                if (obj instanceof java.lang.Boolean) {
                    a(((java.lang.Boolean) obj).booleanValue());
                    return null;
                }
            }
            try {
                return method.invoke(this.a, args);
            } catch (java.lang.reflect.InvocationTargetException e) {
                if (e.getCause() instanceof java.lang.AbstractMethodError) {
                    throw e.getCause();
                }
                throw e;
            }
        }
    }

    public interface j {
        void a(android.app.Activity activity, boolean hasFocus);
    }

    @i.L
    public static void A(org.chromium.base.ApplicationStatus.h listener) {
        if (k == null) {
            k = new org.chromium.base.j<>();
        }
        k.k(listener);
    }

    @i.L
    public static void B(org.chromium.base.ApplicationStatus.j listener) {
        if (j == null) {
            j = new org.chromium.base.j<>();
        }
        j.k(listener);
    }

    @i.L
    public static void C() {
        java.util.Map<android.app.Activity, org.chromium.base.ApplicationStatus.d> map = b;
        synchronized (map) {
            try {
                java.util.Iterator it = new java.util.HashSet(map.keySet()).iterator();
                while (it.hasNext()) {
                    v((android.app.Activity) it.next(), 6);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public static void D(boolean enabled) {
        f50.C0869I.e().edit().putBoolean(d, enabled).apply();
    }

    @i.L
    public static void E(org.chromium.base.ApplicationStatus.e listener) {
        org.chromium.base.j<org.chromium.base.ApplicationStatus.e> jVar = h;
        if (jVar != null) {
            jVar.v(listener);
        }
        java.util.Map<android.app.Activity, org.chromium.base.ApplicationStatus.d> map = b;
        synchronized (map) {
            try {
                java.util.Iterator<org.chromium.base.ApplicationStatus.d> it = map.values().iterator();
                while (it.hasNext()) {
                    it.next().a().v(listener);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @i.L
    public static void F(org.chromium.base.ApplicationStatus.f listener) {
        org.chromium.base.j<org.chromium.base.ApplicationStatus.f> jVar = i;
        if (jVar == null) {
            return;
        }
        jVar.v(listener);
    }

    @i.L
    public static void G(org.chromium.base.ApplicationStatus.h listener) {
        org.chromium.base.j<org.chromium.base.ApplicationStatus.h> jVar = k;
        if (jVar == null) {
            return;
        }
        jVar.v(listener);
    }

    @i.L
    public static void H(org.chromium.base.ApplicationStatus.j listener) {
        org.chromium.base.j<org.chromium.base.ApplicationStatus.j> jVar = j;
        if (jVar == null) {
            return;
        }
        jVar.v(listener);
    }

    public static boolean g(int taskId) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.util.Map.Entry<android.app.Activity, java.lang.Integer> entry : c.entrySet()) {
            if (taskId == entry.getValue().intValue()) {
                arrayList.add(entry.getKey());
            }
        }
        java.util.Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            u((android.app.Activity) it.next(), 6);
        }
        return !arrayList.isEmpty();
    }

    @internal.org.jni_zero.CalledByNative
    @i.d
    public static int getStateForApplication() {
        int i2;
        synchronized (b) {
            i2 = e;
        }
        return i2;
    }

    @i.n0
    public static android.view.Window.Callback h(android.app.Activity activity, android.view.Window.Callback callback) {
        return (android.view.Window.Callback) java.lang.reflect.Proxy.newProxyInstance(android.view.Window.Callback.class.getClassLoader(), new java.lang.Class[]{android.view.Window.Callback.class}, new org.chromium.base.ApplicationStatus.i(activity, callback));
    }

    @internal.org.jni_zero.CalledByNative
    @i.d
    public static boolean hasVisibleActivities() {
        int stateForApplication = getStateForApplication();
        return stateForApplication == 1 || stateForApplication == 2;
    }

    @i.L
    public static void i() {
        java.util.Map<android.app.Activity, org.chromium.base.ApplicationStatus.d> map = b;
        synchronized (map) {
            try {
                org.chromium.base.j<org.chromium.base.ApplicationStatus.f> jVar = i;
                if (jVar != null) {
                    jVar.clear();
                }
                org.chromium.base.j<org.chromium.base.ApplicationStatus.e> jVar2 = h;
                if (jVar2 != null) {
                    jVar2.clear();
                }
                org.chromium.base.j<org.chromium.base.ApplicationStatus.h> jVar3 = k;
                if (jVar3 != null) {
                    jVar3.clear();
                }
                map.clear();
                c.clear();
                org.chromium.base.j<org.chromium.base.ApplicationStatus.j> jVar4 = j;
                if (jVar4 != null) {
                    jVar4.clear();
                }
                e = 0;
                f = null;
                g = null;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @javax.annotation.concurrent.GuardedBy("sActivityInfo")
    public static int j() {
        java.util.Iterator<org.chromium.base.ApplicationStatus.d> it = b.values().iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            int iB = it.next().b();
            if (iB != 4 && iB != 5 && iB != 6) {
                return 1;
            }
            if (iB == 4) {
                z = true;
            } else if (iB == 5) {
                z2 = true;
            }
        }
        if (z) {
            return 2;
        }
        return z2 ? 3 : 4;
    }

    public static int k() {
        org.chromium.base.j<org.chromium.base.ApplicationStatus.f> jVar = i;
        if (jVar == null) {
            return 0;
        }
        return jVar.size();
    }

    @i.L
    public static android.app.Activity l() {
        return f;
    }

    @i.d
    public static java.util.List<android.app.Activity> m() {
        java.util.ArrayList arrayList;
        java.util.Map<android.app.Activity, org.chromium.base.ApplicationStatus.d> map = b;
        synchronized (map) {
            arrayList = new java.util.ArrayList(map.keySet());
        }
        return arrayList;
    }

    @i.d
    public static int n(android.app.Activity activity) {
        org.chromium.base.ApplicationStatus.d dVar;
        if (activity == null || (dVar = b.get(activity)) == null) {
            return 6;
        }
        return dVar.b();
    }

    public static int o(android.app.Activity activity) {
        if (!q()) {
            return activity.getTaskId();
        }
        java.util.Map<android.app.Activity, java.lang.Integer> map = c;
        if (!map.containsKey(activity)) {
            synchronized (map) {
                map.put(activity, java.lang.Integer.valueOf(activity.getTaskId()));
            }
        }
        return map.get(activity).intValue();
    }

    @i.L
    public static void p(android.app.Application application) {
        synchronized (b) {
            e = 4;
        }
        B(new org.chromium.base.ApplicationStatus.a());
        application.registerActivityLifecycleCallbacks(new org.chromium.base.ApplicationStatus.b());
    }

    public static boolean q() {
        f50.Q0 q0C = f50.Q0.c();
        try {
            boolean z = f50.C0869I.e().getBoolean(d, false);
            if (q0C != null) {
                q0C.close();
            }
            return z;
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

    @i.d
    public static boolean r() {
        return b.isEmpty();
    }

    @internal.org.jni_zero.CalledByNative
    public static void registerThreadSafeNativeApplicationStateListener() {
        org.chromium.base.ThreadUtils.q(new org.chromium.base.ApplicationStatus.c());
    }

    public static boolean s() {
        boolean z;
        synchronized (b) {
            z = e != 0;
        }
        return z;
    }

    @i.d
    public static boolean t(int taskId) {
        int iB;
        for (java.util.Map.Entry<android.app.Activity, org.chromium.base.ApplicationStatus.d> entry : b.entrySet()) {
            if (o(entry.getKey()) == taskId && ((iB = entry.getValue().b()) == 3 || iB == 4)) {
                return true;
            }
        }
        return false;
    }

    public static void u(android.app.Activity activity, int newState) {
        org.chromium.base.ApplicationStatus.d dVar;
        org.chromium.base.j<org.chromium.base.ApplicationStatus.f> jVar;
        org.chromium.base.j<org.chromium.base.ApplicationStatus.h> jVar2;
        if (f == null || newState == 1 || newState == 3 || newState == 2) {
            f = activity;
        }
        int stateForApplication = getStateForApplication();
        boolean zT = t(o(activity));
        java.util.Map<android.app.Activity, org.chromium.base.ApplicationStatus.d> map = b;
        synchronized (map) {
            if (newState == 1) {
                try {
                    map.put(activity, new org.chromium.base.ApplicationStatus.d());
                } finally {
                }
            }
            dVar = (org.chromium.base.ApplicationStatus.d) Kw.b.b(map.get(activity));
            dVar.c(newState);
            if (newState == 6) {
                map.remove(activity);
                if (activity == f) {
                    f = null;
                }
            }
            e = j();
        }
        java.util.Iterator<org.chromium.base.ApplicationStatus.e> it = dVar.a().iterator();
        while (it.hasNext()) {
            it.next().a(activity, newState);
        }
        org.chromium.base.j<org.chromium.base.ApplicationStatus.e> jVar3 = h;
        if (jVar3 != null) {
            java.util.Iterator<org.chromium.base.ApplicationStatus.e> it2 = jVar3.iterator();
            while (it2.hasNext()) {
                it2.next().a(activity, newState);
            }
        }
        boolean zT2 = t(o(activity));
        if (zT2 != zT && (jVar2 = k) != null) {
            java.util.Iterator<org.chromium.base.ApplicationStatus.h> it3 = jVar2.iterator();
            while (it3.hasNext()) {
                it3.next().a(o(activity), zT2);
            }
        }
        int stateForApplication2 = getStateForApplication();
        if (stateForApplication2 != stateForApplication && (jVar = i) != null) {
            java.util.Iterator<org.chromium.base.ApplicationStatus.f> it4 = jVar.iterator();
            while (it4.hasNext()) {
                it4.next().a(stateForApplication2);
            }
        }
        java.util.Map<android.app.Activity, java.lang.Integer> map2 = c;
        synchronized (map2) {
            if (newState == 6) {
                try {
                    map2.remove(activity);
                } finally {
                }
            }
        }
    }

    @i.n0
    @i.L
    public static void v(android.app.Activity activity, int newState) {
        u(activity, newState);
    }

    @i.n0
    public static boolean w(android.view.Window.Callback callback) throws java.lang.SecurityException {
        if (callback == null) {
            return false;
        }
        if (callback.getClass().getName().equals(a)) {
            return true;
        }
        if (java.lang.reflect.Proxy.isProxyClass(callback.getClass())) {
            return java.lang.reflect.Proxy.getInvocationHandler(callback) instanceof org.chromium.base.ApplicationStatus.i;
        }
        for (java.lang.Class<?> superclass = callback.getClass(); superclass != java.lang.Object.class; superclass = superclass.getSuperclass()) {
            for (java.lang.reflect.Field field : superclass.getDeclaredFields()) {
                if (field.getType().isAssignableFrom(android.view.Window.Callback.class)) {
                    boolean zIsAccessible = field.isAccessible();
                    field.setAccessible(true);
                    try {
                        android.view.Window.Callback callback2 = (android.view.Window.Callback) field.get(callback);
                        field.setAccessible(zIsAccessible);
                        if (w(callback2)) {
                            return true;
                        }
                    } catch (java.lang.IllegalAccessException unused) {
                        field.setAccessible(zIsAccessible);
                    } catch (java.lang.Throwable th) {
                        field.setAccessible(zIsAccessible);
                        throw th;
                    }
                }
            }
        }
        return false;
    }

    @i.L
    public static void x(org.chromium.base.ApplicationStatus.f listener) {
        if (i == null) {
            i = new org.chromium.base.j<>();
        }
        i.k(listener);
    }

    @i.L
    @android.annotation.SuppressLint({"NewApi"})
    public static void y(org.chromium.base.ApplicationStatus.e listener, android.app.Activity activity) {
        b.get(activity).a().k(listener);
    }

    @i.L
    public static void z(org.chromium.base.ApplicationStatus.e listener) {
        if (h == null) {
            h = new org.chromium.base.j<>();
        }
        h.k(listener);
    }
}
