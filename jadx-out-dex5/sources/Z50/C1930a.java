package z50;

/* renamed from: z50.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1930a {
    public static final /* synthetic */ boolean a = false;

    @i.Y(19)
    /* renamed from: z50.a$a, reason: collision with other inner class name */
    public static class C0192a implements java.lang.reflect.InvocationHandler {
        public final java.lang.Object a;

        public C0192a(@i.O java.lang.Object obj) {
            this.a = obj;
        }

        @i.O
        public java.lang.Object a() {
            return this.a;
        }

        @Override // java.lang.reflect.InvocationHandler
        public java.lang.Object invoke(java.lang.Object obj, java.lang.reflect.Method method, java.lang.Object[] objArr) throws java.lang.Throwable {
            try {
                return z50.C1930a.f(method, this.a.getClass().getClassLoader()).invoke(this.a, objArr);
            } catch (java.lang.reflect.InvocationTargetException e) {
                throw e.getTargetException();
            } catch (java.lang.ReflectiveOperationException e2) {
                throw new java.lang.RuntimeException("Reflection failed for method " + method, e2);
            }
        }
    }

    @i.Q
    public static <T> T a(@i.O java.lang.Class<T> cls, @i.Q java.lang.reflect.InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(java.lang.reflect.Proxy.newProxyInstance(z50.C1930a.class.getClassLoader(), new java.lang.Class[]{cls}, invocationHandler));
    }

    public static boolean b(java.util.Collection<java.lang.String> collection, java.lang.String str) {
        if (!collection.contains(str)) {
            if (i()) {
                if (collection.contains(str + z50.b.a)) {
                }
            }
            return false;
        }
        return true;
    }

    public static boolean c(java.lang.String[] strArr, java.lang.String str) {
        return b(java.util.Arrays.asList(strArr), str);
    }

    @i.Q
    @i.Y(19)
    public static java.lang.reflect.InvocationHandler d(@i.Q java.lang.Object obj) {
        if (obj == null) {
            return null;
        }
        return new z50.C1930a.C0192a(obj);
    }

    @i.Q
    @i.Y(19)
    public static java.lang.reflect.InvocationHandler[] e(@i.Q java.lang.Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        int length = objArr.length;
        java.lang.reflect.InvocationHandler[] invocationHandlerArr = new java.lang.reflect.InvocationHandler[length];
        for (int i = 0; i < length; i++) {
            invocationHandlerArr[i] = d(objArr[i]);
        }
        return invocationHandlerArr;
    }

    public static java.lang.reflect.Method f(java.lang.reflect.Method method, java.lang.ClassLoader classLoader) throws java.lang.NoSuchMethodException, java.lang.ClassNotFoundException {
        return java.lang.Class.forName(method.getDeclaringClass().getName(), true, classLoader).getDeclaredMethod(method.getName(), method.getParameterTypes());
    }

    @i.Q
    public static java.lang.Object g(@i.Q java.lang.reflect.InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return ((z50.C1930a.C0192a) invocationHandler).a();
    }

    public static boolean h(java.lang.Object obj, java.lang.String str) {
        try {
            return java.lang.Class.forName(str, false, obj.getClass().getClassLoader()).isInstance(obj);
        } catch (java.lang.ClassNotFoundException unused) {
            return false;
        }
    }

    public static boolean i() {
        java.lang.String str = android.os.Build.TYPE;
        return "eng".equals(str) || "userdebug".equals(str);
    }
}
