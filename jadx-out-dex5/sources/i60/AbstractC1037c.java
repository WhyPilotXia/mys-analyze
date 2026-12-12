package i60;

/* renamed from: i60.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1037c {
    public java.util.Locale a;
    public java.util.ResourceBundle b;

    public java.util.Locale a() {
        return this.a;
    }

    public void b(java.util.Locale locale) throws java.lang.IllegalAccessException, H50.Q, java.lang.SecurityException, java.lang.IllegalArgumentException {
        java.lang.Class<?> cls = getClass();
        try {
            java.util.ResourceBundle bundle = java.util.ResourceBundle.getBundle(cls.getName(), locale, cls.getClassLoader());
            this.b = bundle;
            this.a = bundle.getLocale();
            for (java.lang.reflect.Field field : cls.getFields()) {
                if (field.getType().equals(java.lang.String.class)) {
                    try {
                        field.set(this, this.b.getString(field.getName()));
                    } catch (java.lang.IllegalAccessException e) {
                        e = e;
                        throw new java.lang.Error(e);
                    } catch (java.lang.IllegalArgumentException e2) {
                        e = e2;
                        throw new java.lang.Error(e);
                    } catch (java.util.MissingResourceException e3) {
                        throw new H50.S(cls, locale, field.getName(), e3);
                    }
                }
            }
        } catch (java.util.MissingResourceException e4) {
            throw new H50.Q(cls, locale, e4);
        }
    }

    public java.util.ResourceBundle c() {
        return this.b;
    }
}
