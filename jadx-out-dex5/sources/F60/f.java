package F60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class f {
    public static java.lang.Object a(@javax.annotation.Nullable java.lang.Object obj) {
        if (obj != null) {
            return obj;
        }
        throw new F60.g("Object must not be null");
    }

    public static java.lang.Object b(@javax.annotation.Nullable java.lang.Object obj, java.lang.String str, java.lang.Object... objArr) {
        if (obj != null) {
            return obj;
        }
        throw new F60.g(java.lang.String.format(str, objArr));
    }

    public static void c(java.lang.String str) {
        throw new F60.g(str);
    }

    public static void d(boolean z) {
        if (z) {
            throw new F60.g("Must be false");
        }
    }

    public static void e(boolean z, java.lang.String str) {
        if (z) {
            throw new F60.g(str);
        }
    }

    public static void f(boolean z) {
        if (!z) {
            throw new F60.g("Must be true");
        }
    }

    public static void g(boolean z, java.lang.String str) {
        if (!z) {
            throw new F60.g(str);
        }
    }

    public static void h(java.lang.Object[] objArr) {
        i(objArr, "Array must not contain any null objects");
    }

    public static void i(java.lang.Object[] objArr, java.lang.String str) {
        for (java.lang.Object obj : objArr) {
            if (obj == null) {
                throw new F60.g(str);
            }
        }
    }

    public static void j(@javax.annotation.Nullable java.lang.String str) {
        if (str == null || str.length() == 0) {
            throw new F60.g("String must not be empty");
        }
    }

    public static void k(@javax.annotation.Nullable java.lang.String str, java.lang.String str2) {
        if (str == null || str.length() == 0) {
            throw new F60.g(str2);
        }
    }

    public static void l(@javax.annotation.Nullable java.lang.String str, java.lang.String str2) {
        if (str == null || str.length() == 0) {
            throw new F60.g(java.lang.String.format("The '%s' parameter must not be empty.", str2));
        }
    }

    public static void m(@javax.annotation.Nullable java.lang.Object obj) {
        if (obj == null) {
            throw new F60.g("Object must not be null");
        }
    }

    public static void n(@javax.annotation.Nullable java.lang.Object obj, java.lang.String str) {
        if (obj == null) {
            throw new F60.g(str);
        }
    }

    public static void o(@javax.annotation.Nullable java.lang.Object obj, java.lang.String str) {
        if (obj == null) {
            throw new F60.g(java.lang.String.format("The parameter '%s' must not be null.", str));
        }
    }

    public static void p(java.lang.String str) {
        throw new java.lang.IllegalStateException(str);
    }
}
