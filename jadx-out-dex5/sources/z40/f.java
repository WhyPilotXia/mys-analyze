package z40;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class f {
    public static final int a = 17;
    public static final int b = 37;

    public static boolean a(java.lang.Object obj, java.lang.Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static boolean b(java.lang.Object[] objArr, java.lang.Object[] objArr2) {
        if (objArr == null) {
            return objArr2 == null;
        }
        if (objArr2 == null || objArr.length != objArr2.length) {
            return false;
        }
        for (int i = 0; i < objArr.length; i++) {
            if (!a(objArr[i], objArr2[i])) {
                return false;
            }
        }
        return true;
    }

    public static int c(int i, int i2) {
        return (i * 37) + i2;
    }

    public static int d(int i, java.lang.Object obj) {
        return c(i, obj != null ? obj.hashCode() : 0);
    }

    public static int e(int i, boolean z) {
        return c(i, z ? 1 : 0);
    }
}
