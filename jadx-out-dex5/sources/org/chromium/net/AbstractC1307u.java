package org.chromium.net;

/* renamed from: org.chromium.net.u, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1307u {
    public static final java.lang.String b = "App-Packaged-Cronet-Provider";
    public static final java.lang.String c = "Fallback-Cronet-Provider";
    public static final java.lang.String d = "CronetProviderClassName";
    public static final java.lang.String e = "u";
    public static final java.lang.String f = "org.chromium.net.impl.JavaCronetProvider";
    public static final java.lang.String g = "org.chromium.net.impl.NativeCronetProvider";
    public static final java.lang.String h = "com.google.android.gms.net.PlayServicesCronetProvider";
    public static final java.lang.String i = "com.google.android.gms.net.GmsCoreCronetProvider";
    public final android.content.Context a;

    /* renamed from: org.chromium.net.u$a */
    public static final class a {
        public org.chromium.net.AbstractC1307u a;
        public org.chromium.net.impl.k.d b;

        public boolean equals(@i.Q java.lang.Object other) {
            return (other instanceof org.chromium.net.AbstractC1307u.a) && this.a.equals(((org.chromium.net.AbstractC1307u.a) other).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

    public AbstractC1307u(android.content.Context context) {
        if (context == null) {
            throw new java.lang.IllegalArgumentException("Context must not be null");
        }
        this.a = context;
    }

    public static boolean a(android.content.Context context, org.chromium.net.impl.k.d logSource, java.util.Set<org.chromium.net.AbstractC1307u.a> providers) {
        int identifier = context.getResources().getIdentifier(d, "string", context.getPackageName());
        boolean z = false;
        if (identifier == 0) {
            return false;
        }
        java.lang.String string = context.getString(identifier);
        if (string != null && !string.equals(h) && !string.equals(i) && !string.equals(f) && !string.equals(g)) {
            z = true;
            if (!b(context, string, logSource, providers, true)) {
                android.util.Log.e(e, "Unable to instantiate Cronet implementation class " + string + " that is listed as in the app string resource file under CronetProviderClassName key");
            }
        }
        return z;
    }

    public static boolean b(android.content.Context context, java.lang.String className, org.chromium.net.impl.k.d logSource, java.util.Set<org.chromium.net.AbstractC1307u.a> providers, boolean logError) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        try {
            java.lang.reflect.Constructor constructor = context.getClassLoader().loadClass(className).asSubclass(org.chromium.net.AbstractC1307u.class).getConstructor(android.content.Context.class);
            org.chromium.net.AbstractC1307u.a aVar = new org.chromium.net.AbstractC1307u.a();
            aVar.a = (org.chromium.net.AbstractC1307u) constructor.newInstance(context);
            aVar.b = logSource;
            providers.add(aVar);
            return true;
        } catch (java.lang.ClassNotFoundException e2) {
            i(className, logError, e2);
            return false;
        } catch (java.lang.IllegalAccessException e3) {
            i(className, logError, e3);
            return false;
        } catch (java.lang.InstantiationException e4) {
            i(className, logError, e4);
            return false;
        } catch (java.lang.NoSuchMethodException e5) {
            i(className, logError, e5);
            return false;
        } catch (java.lang.reflect.InvocationTargetException e6) {
            i(className, logError, e6);
            return false;
        }
    }

    public static java.util.List<org.chromium.net.AbstractC1307u.a> d(android.content.Context context) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet();
        a(context, org.chromium.net.impl.k.d.CRONET_SOURCE_UNSPECIFIED, linkedHashSet);
        org.chromium.net.impl.k.d dVar = org.chromium.net.impl.k.d.CRONET_SOURCE_PLAY_SERVICES;
        b(context, h, dVar, linkedHashSet, false);
        b(context, i, dVar, linkedHashSet, false);
        b(context, g, org.chromium.net.impl.k.d.CRONET_SOURCE_STATICALLY_LINKED, linkedHashSet, false);
        b(context, f, org.chromium.net.impl.k.d.CRONET_SOURCE_FALLBACK, linkedHashSet, false);
        return java.util.Collections.unmodifiableList(new java.util.ArrayList(linkedHashSet));
    }

    public static java.util.List<org.chromium.net.AbstractC1307u> e(android.content.Context context) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator<org.chromium.net.AbstractC1307u.a> it = d(context).iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().a);
        }
        return java.util.Collections.unmodifiableList(arrayList);
    }

    public static void i(java.lang.String className, boolean logError, java.lang.Exception e2) {
        if (logError) {
            android.util.Log.e(e, "Unable to load provider class: " + className, e2);
            return;
        }
        java.lang.String str = e;
        if (android.util.Log.isLoggable(str, 3)) {
            android.util.Log.d(str, "Tried to load " + className + " provider class but it wasn't included in the app classpath");
        }
    }

    public abstract org.chromium.net.AbstractC1305s.a c();

    public abstract java.lang.String f();

    public abstract java.lang.String g();

    public abstract boolean h();

    public java.lang.String toString() {
        return "[class=" + getClass().getName() + ", name=" + f() + ", version=" + g() + ", enabled=" + h() + "]";
    }
}
