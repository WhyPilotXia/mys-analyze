package R60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class e {
    public static final java.lang.String a = "https://www.slf4j.org/codes.html";
    public static final java.lang.String b = "https://www.slf4j.org/codes.html#noProviders";
    public static final java.lang.String c = "https://www.slf4j.org/codes.html#ignoredBindings";
    public static final java.lang.String d = "https://www.slf4j.org/codes.html#multiple_bindings";
    public static final java.lang.String e = "https://www.slf4j.org/codes.html#version_mismatch";
    public static final java.lang.String f = "https://www.slf4j.org/codes.html#substituteLogger";
    public static final java.lang.String g = "https://www.slf4j.org/codes.html#loggerNameMismatch";
    public static final java.lang.String h = "https://www.slf4j.org/codes.html#replay";
    public static final java.lang.String i = "https://www.slf4j.org/codes.html#unsuccessfulInit";
    public static final java.lang.String j = "org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also https://www.slf4j.org/codes.html#unsuccessfulInit";
    public static final java.lang.String k = "Connected with provider of type [";
    public static final java.lang.String l = "slf4j.provider";
    public static final int m = 0;
    public static final int n = 1;
    public static final int o = 2;
    public static final int p = 3;
    public static final int q = 4;
    public static volatile int r = 0;
    public static final java.lang.String v = "java.vendor.url";
    public static volatile T60.j x = null;
    public static final java.lang.String z = "org/slf4j/impl/StaticLoggerBinder.class";
    public static final org.slf4j.helpers.t s = new org.slf4j.helpers.t();
    public static final org.slf4j.helpers.m t = new org.slf4j.helpers.m();
    public static final java.lang.String u = "slf4j.detectLoggerNameMismatch";
    public static boolean w = org.slf4j.helpers.v.f(u);
    public static final java.lang.String[] y = {"2.0"};

    public static void A() {
        r = 0;
    }

    public static void B(java.util.List<T60.j> list, java.util.Iterator<T60.j> it) {
        try {
            list.add(it.next());
        } catch (java.util.ServiceConfigurationError e2) {
            org.slf4j.helpers.p.b("A service provider failed to instantiate:\n" + e2.getMessage());
        }
    }

    public static final void C() {
        try {
            java.lang.String strD = x.d();
            boolean z2 = false;
            for (java.lang.String str : y) {
                if (strD.startsWith(str)) {
                    z2 = true;
                }
            }
            if (z2) {
                return;
            }
            org.slf4j.helpers.p.i("The requested version " + strD + " by your slf4j provider is not compatible with " + java.util.Arrays.asList(y).toString());
            org.slf4j.helpers.p.i("See https://www.slf4j.org/codes.html#version_mismatch for further details.");
        } catch (java.lang.Throwable th) {
            org.slf4j.helpers.p.c("Unexpected problem occurred during version sanity check", th);
        }
    }

    public static final void b() {
        try {
            java.util.List<T60.j> listI = i();
            z(listI);
            if (listI == null || listI.isEmpty()) {
                r = 4;
                org.slf4j.helpers.p.i("No SLF4J providers were found.");
                org.slf4j.helpers.p.i("Defaulting to no-operation (NOP) logger implementation");
                org.slf4j.helpers.p.i("See https://www.slf4j.org/codes.html#noProviders for further details.");
                y(h());
            } else {
                x = listI.get(0);
                c();
                x.initialize();
                r = 3;
                x(listI);
            }
            u();
        } catch (java.lang.Exception e2) {
            g(e2);
            throw new java.lang.IllegalStateException("Unexpected initialization failure", e2);
        }
    }

    public static void c() {
        T60.g gVarC = x.c();
        if (gVarC != null) {
            R60.g.n(gVarC);
        }
    }

    public static void d(S60.g gVar, int i2) {
        if (gVar.b().p0()) {
            e(i2);
        } else {
            if (gVar.b().q0()) {
                return;
            }
            f();
        }
    }

    public static void e(int i2) {
        org.slf4j.helpers.p.i("A number (" + i2 + ") of logging calls during the initialization phase have been intercepted and are");
        org.slf4j.helpers.p.i("now being replayed. These are subject to the filtering rules of the underlying logging system.");
        org.slf4j.helpers.p.i("See also https://www.slf4j.org/codes.html#replay");
    }

    public static void f() {
        org.slf4j.helpers.p.i("The following set of substitute loggers may have been accessed");
        org.slf4j.helpers.p.i("during the initialization phase. Logging calls during this");
        org.slf4j.helpers.p.i("phase were not honored. However, subsequent logging calls to these");
        org.slf4j.helpers.p.i("loggers will work as normally expected.");
        org.slf4j.helpers.p.i("See also https://www.slf4j.org/codes.html#substituteLogger");
    }

    public static void g(java.lang.Throwable th) {
        r = 2;
        org.slf4j.helpers.p.c("Failed to instantiate SLF4J LoggerFactory", th);
    }

    public static java.util.Set<java.net.URL> h() {
        java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet();
        try {
            java.lang.ClassLoader classLoader = R60.e.class.getClassLoader();
            java.util.Enumeration<java.net.URL> systemResources = classLoader == null ? java.lang.ClassLoader.getSystemResources(z) : classLoader.getResources(z);
            while (systemResources.hasMoreElements()) {
                linkedHashSet.add(systemResources.nextElement());
            }
        } catch (java.io.IOException e2) {
            org.slf4j.helpers.p.c("Error getting resources from path", e2);
        }
        return linkedHashSet;
    }

    public static java.util.List<T60.j> i() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.lang.ClassLoader classLoader = R60.e.class.getClassLoader();
        T60.j jVarR = r(classLoader);
        if (jVarR != null) {
            arrayList.add(jVarR);
            return arrayList;
        }
        java.util.Iterator<T60.j> it = o(classLoader).iterator();
        while (it.hasNext()) {
            B(arrayList, it);
        }
        return arrayList;
    }

    public static void j() {
        org.slf4j.helpers.t tVar = s;
        synchronized (tVar) {
            try {
                tVar.e().f();
                for (org.slf4j.helpers.r rVar : tVar.e().e()) {
                    rVar.t0(m(rVar.getName()));
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public static R60.a k() {
        return n().a();
    }

    public static R60.c l(java.lang.Class<?> cls) {
        java.lang.Class<?> clsA;
        R60.c cVarM = m(cls.getName());
        if (w && (clsA = org.slf4j.helpers.v.a()) != null && s(cls, clsA)) {
            org.slf4j.helpers.p.i(java.lang.String.format("Detected logger name mismatch. Given name: \"%s\"; computed name: \"%s\".", cVarM.getName(), clsA.getName()));
            org.slf4j.helpers.p.i("See https://www.slf4j.org/codes.html#loggerNameMismatch for an explanation");
        }
        return cVarM;
    }

    public static R60.c m(java.lang.String str) {
        return k().a(str);
    }

    public static T60.j n() {
        if (r == 0) {
            synchronized (R60.e.class) {
                try {
                    if (r == 0) {
                        r = 1;
                        t();
                    }
                } finally {
                }
            }
        }
        int i2 = r;
        if (i2 == 1) {
            return s;
        }
        if (i2 == 2) {
            throw new java.lang.IllegalStateException(j);
        }
        if (i2 == 3) {
            return x;
        }
        if (i2 == 4) {
            return t;
        }
        throw new java.lang.IllegalStateException("Unreachable code");
    }

    public static java.util.ServiceLoader<T60.j> o(final java.lang.ClassLoader classLoader) {
        return java.lang.System.getSecurityManager() == null ? java.util.ServiceLoader.load(T60.j.class, classLoader) : (java.util.ServiceLoader) java.security.AccessController.doPrivileged(new java.security.PrivilegedAction() { // from class: R60.d
            @Override // java.security.PrivilegedAction
            public final java.lang.Object run() {
                return R60.e.q(classLoader);
            }
        });
    }

    public static boolean p(java.util.List<T60.j> list) {
        return list.size() > 1;
    }

    public static /* synthetic */ java.util.ServiceLoader q(java.lang.ClassLoader classLoader) {
        return java.util.ServiceLoader.load(T60.j.class, classLoader);
    }

    public static T60.j r(java.lang.ClassLoader classLoader) {
        java.lang.String property = java.lang.System.getProperty(l);
        if (property != null && !property.isEmpty()) {
            try {
                org.slf4j.helpers.p.f(java.lang.String.format("Attempting to load provider \"%s\" specified via \"%s\" system property", property, l));
                return (T60.j) classLoader.loadClass(property).getConstructor(null).newInstance(null);
            } catch (java.lang.ClassCastException e2) {
                org.slf4j.helpers.p.c(java.lang.String.format("Specified SLF4JServiceProvider (%s) does not implement SLF4JServiceProvider interface", property), e2);
                return null;
            } catch (java.lang.ClassNotFoundException e3) {
                e = e3;
                org.slf4j.helpers.p.c(java.lang.String.format("Failed to instantiate the specified SLF4JServiceProvider (%s)", property), e);
                return null;
            } catch (java.lang.IllegalAccessException e4) {
                e = e4;
                org.slf4j.helpers.p.c(java.lang.String.format("Failed to instantiate the specified SLF4JServiceProvider (%s)", property), e);
                return null;
            } catch (java.lang.InstantiationException e5) {
                e = e5;
                org.slf4j.helpers.p.c(java.lang.String.format("Failed to instantiate the specified SLF4JServiceProvider (%s)", property), e);
                return null;
            } catch (java.lang.NoSuchMethodException e6) {
                e = e6;
                org.slf4j.helpers.p.c(java.lang.String.format("Failed to instantiate the specified SLF4JServiceProvider (%s)", property), e);
                return null;
            } catch (java.lang.reflect.InvocationTargetException e7) {
                e = e7;
                org.slf4j.helpers.p.c(java.lang.String.format("Failed to instantiate the specified SLF4JServiceProvider (%s)", property), e);
                return null;
            }
        }
        return null;
    }

    public static boolean s(java.lang.Class<?> cls, java.lang.Class<?> cls2) {
        return !cls2.isAssignableFrom(cls);
    }

    public static final void t() {
        b();
        if (r == 3) {
            C();
        }
    }

    public static void u() {
        j();
        v();
        s.e().b();
    }

    public static void v() {
        java.util.concurrent.LinkedBlockingQueue<S60.g> linkedBlockingQueueC = s.e().c();
        int size = linkedBlockingQueueC.size();
        java.util.ArrayList<S60.g> arrayList = new java.util.ArrayList(128);
        int i2 = 0;
        while (linkedBlockingQueueC.drainTo(arrayList, 128) != 0) {
            for (S60.g gVar : arrayList) {
                w(gVar);
                int i3 = i2 + 1;
                if (i2 == 0) {
                    d(gVar, size);
                }
                i2 = i3;
            }
            arrayList.clear();
        }
    }

    public static void w(S60.g gVar) {
        if (gVar == null) {
            return;
        }
        org.slf4j.helpers.r rVarB = gVar.b();
        java.lang.String name = rVarB.getName();
        if (rVarB.r0()) {
            throw new java.lang.IllegalStateException("Delegate logger cannot be null at this state.");
        }
        if (rVarB.q0()) {
            return;
        }
        if (!rVarB.p0()) {
            org.slf4j.helpers.p.i(name);
        } else if (rVarB.Z(gVar.getLevel())) {
            rVarB.s0(gVar);
        }
    }

    public static void x(java.util.List<T60.j> list) {
        if (list.isEmpty()) {
            throw new java.lang.IllegalStateException("No providers were found which is impossible after successful initialization.");
        }
        if (p(list)) {
            org.slf4j.helpers.p.f("Actual provider is of type [" + list.get(0) + "]");
            return;
        }
        org.slf4j.helpers.p.a(k + list.get(0).getClass().getName() + "]");
    }

    public static void y(java.util.Set<java.net.URL> set) {
        if (set.isEmpty()) {
            return;
        }
        org.slf4j.helpers.p.i("Class path contains SLF4J bindings targeting slf4j-api versions 1.7.x or earlier.");
        java.util.Iterator<java.net.URL> it = set.iterator();
        while (it.hasNext()) {
            org.slf4j.helpers.p.i("Ignoring binding found at [" + it.next() + "]");
        }
        org.slf4j.helpers.p.i("See https://www.slf4j.org/codes.html#ignoredBindings for an explanation.");
    }

    public static void z(java.util.List<T60.j> list) {
        if (p(list)) {
            org.slf4j.helpers.p.i("Class path contains multiple SLF4J providers.");
            java.util.Iterator<T60.j> it = list.iterator();
            while (it.hasNext()) {
                org.slf4j.helpers.p.i("Found provider [" + it.next() + "]");
            }
            org.slf4j.helpers.p.i("See https://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }
}
