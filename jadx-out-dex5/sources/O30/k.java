package O30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class k implements javax.servlet.ServletContextListener {
    public static /* synthetic */ java.lang.Class b;
    public java.lang.Class[] a;

    public k() {
        java.lang.Class clsA = b;
        if (clsA == null) {
            clsA = a("java.lang.ClassLoader");
            b = clsA;
        }
        this.a = new java.lang.Class[]{clsA};
    }

    public static /* synthetic */ java.lang.Class a(java.lang.String str) {
        try {
            return java.lang.Class.forName(str);
        } catch (java.lang.ClassNotFoundException e) {
            throw new java.lang.NoClassDefFoundError(e.getMessage());
        }
    }

    public void b(javax.servlet.ServletContextEvent servletContextEvent) throws java.lang.IllegalAccessException, java.lang.ClassNotFoundException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        java.lang.ClassLoader contextClassLoader = java.lang.Thread.currentThread().getContextClassLoader();
        java.lang.Object[] objArr = {contextClassLoader};
        java.lang.ClassLoader parent = contextClassLoader;
        while (parent != null) {
            try {
                java.lang.Class<?> clsLoadClass = parent.loadClass(N30.i.c);
                clsLoadClass.getMethod("release", this.a).invoke(null, objArr);
                parent = clsLoadClass.getClassLoader().getParent();
            } catch (java.lang.ClassNotFoundException unused) {
                parent = null;
            } catch (java.lang.IllegalAccessException unused2) {
                java.lang.System.err.println("LogFactory instance found which is not accessable!");
                parent = null;
            } catch (java.lang.NoSuchMethodException unused3) {
                java.lang.System.err.println("LogFactory instance found which does not support release method!");
                parent = null;
            } catch (java.lang.reflect.InvocationTargetException unused4) {
                java.lang.System.err.println("LogFactory instance release method failed!");
                parent = null;
            }
        }
        N30.i.H(contextClassLoader);
    }

    public void c(javax.servlet.ServletContextEvent servletContextEvent) {
    }
}
