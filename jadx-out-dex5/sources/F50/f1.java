package f50;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f1 extends java.lang.ClassLoader {
    public final java.lang.ClassLoader a;
    public final java.lang.ClassLoader b;

    public f1(java.lang.ClassLoader primary, java.lang.ClassLoader secondary) {
        this.a = primary;
        this.b = secondary;
    }

    @Override // java.lang.ClassLoader
    public java.lang.Class<?> findClass(java.lang.String name) throws java.lang.ClassNotFoundException {
        try {
            return this.a.loadClass(name);
        } catch (java.lang.ClassNotFoundException e) {
            try {
                return this.b.loadClass(name);
            } catch (java.lang.ClassNotFoundException e2) {
                e.addSuppressed(e2);
                throw e;
            }
        }
    }

    @Override // java.lang.ClassLoader
    public java.lang.String findLibrary(java.lang.String name) {
        java.lang.String strFindLibrary;
        java.lang.ClassLoader classLoader = this.a;
        if (classLoader instanceof dalvik.system.BaseDexClassLoader) {
            strFindLibrary = ((dalvik.system.BaseDexClassLoader) classLoader).findLibrary(name);
            if (strFindLibrary != null) {
                return strFindLibrary;
            }
        } else {
            strFindLibrary = null;
        }
        java.lang.ClassLoader classLoader2 = this.b;
        return classLoader2 instanceof dalvik.system.BaseDexClassLoader ? ((dalvik.system.BaseDexClassLoader) classLoader2).findLibrary(name) : strFindLibrary;
    }
}
