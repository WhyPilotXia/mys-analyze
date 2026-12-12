package Y20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class w {
    public static final boolean a = a(Y20.w.class.getClassLoader().getClass());

    public static boolean a(java.lang.Class<?> cls) {
        while (true) {
            if (cls == null) {
                return false;
            }
            if (cls.getName().equals("org.osgi.framework.BundleReference")) {
                return true;
            }
            for (java.lang.Class<?> cls2 : cls.getInterfaces()) {
                if (a(cls2)) {
                    return true;
                }
            }
            cls = cls.getSuperclass();
        }
    }

    public static boolean b() {
        return a;
    }
}
