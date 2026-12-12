package Z20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class i extends Z20.n {
    public static final long b = -1;

    public i(java.lang.String str) {
        super(str);
    }

    public static java.lang.String a(java.lang.Object obj) {
        if (obj == null) {
            return "null";
        }
        if (obj instanceof java.lang.Object[]) {
            return "[Object[]: " + ((java.lang.Object[]) obj).length + "]";
        }
        if (obj instanceof char[]) {
            return "[char[]: " + ((char[]) obj).length + "]";
        }
        if (obj instanceof byte[]) {
            return "[byte[]: " + ((byte[]) obj).length + "]";
        }
        if (obj instanceof short[]) {
            return "[short[]: " + ((short[]) obj).length + "]";
        }
        if (obj instanceof int[]) {
            return "[int[]: " + ((int[]) obj).length + "]";
        }
        if (obj instanceof long[]) {
            return "[long[]: " + ((long[]) obj).length + "]";
        }
        if (obj instanceof float[]) {
            return "[float[]: " + ((float[]) obj).length + "]";
        }
        if (obj instanceof double[]) {
            return "[double[]: " + ((double[]) obj).length + "]";
        }
        if (!(obj instanceof boolean[])) {
            return obj.getClass().getName();
        }
        return "[boolean[]: " + ((boolean[]) obj).length + "]";
    }

    public i(java.lang.String str, java.lang.Throwable th) {
        super(str, th);
    }

    public i(java.lang.String str, java.lang.Object obj) {
        super(str + ": " + obj + " (" + a(obj) + ")");
    }
}
