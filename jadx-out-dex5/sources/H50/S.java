package H50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class S extends H50.P {
    public static final long e = 1;
    public final java.lang.String d;

    public S(java.lang.Class cls, java.util.Locale locale, java.lang.String str, java.lang.Exception exc) {
        super("Translation missing for [" + cls.getName() + org.slf4j.helpers.c.f + locale.toString() + org.slf4j.helpers.c.f + str + "]", cls, locale, exc);
        this.d = str;
    }

    public java.lang.String c() {
        return this.d;
    }
}
