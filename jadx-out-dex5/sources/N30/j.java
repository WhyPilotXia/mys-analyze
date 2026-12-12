package N30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class j {
    public static boolean b;
    public static boolean c;
    public static java.util.Hashtable a = new java.util.Hashtable();
    public static java.lang.reflect.Constructor d = null;

    static {
        b = false;
        c = false;
        java.lang.String property = null;
        try {
            java.lang.Class.forName("org.apache.log4j.Logger");
            b = true;
        } catch (java.lang.Throwable unused) {
            b = false;
        }
        try {
            java.lang.Class.forName("java.util.logging.Logger");
            java.lang.Class.forName("O30.c");
            c = true;
        } catch (java.lang.Throwable unused2) {
            c = false;
        }
        try {
            property = java.lang.System.getProperty(O30.h.J);
            if (property == null) {
                property = java.lang.System.getProperty(O30.h.I);
            }
        } catch (java.lang.Throwable unused3) {
        }
        try {
            if (property != null) {
                try {
                    f(property);
                } catch (java.lang.Throwable unused4) {
                    f("org.apache.commons.logging.impl.NoOpLog");
                }
            } else {
                try {
                    if (b) {
                        f(O30.h.C);
                    } else if (c) {
                        f(O30.h.D);
                    } else {
                        f("org.apache.commons.logging.impl.NoOpLog");
                    }
                } catch (java.lang.Throwable unused5) {
                    f("org.apache.commons.logging.impl.NoOpLog");
                }
            }
        } catch (java.lang.Throwable unused6) {
        }
    }

    public static N30.a a(java.lang.Class cls) {
        return b(cls.getName());
    }

    public static N30.a b(java.lang.String str) {
        N30.a aVar = (N30.a) a.get(str);
        if (aVar != null) {
            return aVar;
        }
        N30.a aVarD = d(str);
        a.put(str, aVarD);
        return aVarD;
    }

    public static java.lang.String[] c() {
        return (java.lang.String[]) a.keySet().toArray(new java.lang.String[a.size()]);
    }

    public static N30.a d(java.lang.String str) {
        N30.a aVar;
        try {
            aVar = (N30.a) d.newInstance(str);
        } catch (java.lang.Throwable unused) {
            aVar = null;
        }
        return aVar == null ? new O30.j(str) : aVar;
    }

    public static void e(java.lang.Class cls) throws java.lang.LinkageError, java.lang.NoSuchMethodException, java.lang.SecurityException {
        d = cls.getConstructor("".getClass());
    }

    public static void f(java.lang.String str) throws java.lang.LinkageError, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.ClassNotFoundException {
        try {
            d = java.lang.Class.forName(str).getConstructor("".getClass());
        } catch (java.lang.Throwable unused) {
            d = null;
        }
    }
}
