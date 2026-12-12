package i60;

/* renamed from: i60.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1035a {
    public static final java.util.Map<java.util.Locale, java.util.Map<java.lang.Class, i60.AbstractC1037c>> a = new java.util.HashMap();

    public static void a() {
        a.clear();
    }

    public static synchronized <T extends i60.AbstractC1037c> T b(java.util.Locale locale, java.lang.Class<T> cls) {
        T tNewInstance;
        try {
            try {
                java.util.Map<java.util.Locale, java.util.Map<java.lang.Class, i60.AbstractC1037c>> map = a;
                java.util.Map<java.lang.Class, i60.AbstractC1037c> map2 = map.get(locale);
                if (map2 == null) {
                    map2 = new java.util.HashMap<>();
                    map.put(locale, map2);
                }
                tNewInstance = (T) map2.get(cls);
                if (tNewInstance == null) {
                    tNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
                    tNewInstance.b(locale);
                    map2.put(cls, tNewInstance);
                }
            } finally {
            }
        } catch (java.lang.IllegalAccessException e) {
            e = e;
            throw new java.lang.Error(e);
        } catch (java.lang.InstantiationException e2) {
            e = e2;
            throw new java.lang.Error(e);
        } catch (java.lang.NoSuchMethodException e3) {
            e = e3;
            throw new java.lang.Error(e);
        } catch (java.lang.reflect.InvocationTargetException e4) {
            e = e4;
            throw new java.lang.Error(e);
        }
        return tNewInstance;
    }
}
