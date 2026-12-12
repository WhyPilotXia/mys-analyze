package i60;

/* renamed from: i60.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1036b {
    public static final java.util.Locale c = new java.util.Locale("", "", "");
    public static final java.lang.InheritableThreadLocal<i60.C1036b> d = new java.lang.InheritableThreadLocal<>();
    public final java.util.Locale a;
    public final java.util.concurrent.ConcurrentHashMap<java.lang.Class, i60.AbstractC1037c> b = new java.util.concurrent.ConcurrentHashMap<>();

    public C1036b(java.util.Locale locale) {
        this.a = locale;
    }

    public static void a() {
        d.remove();
        i60.C1035a.a();
    }

    public static <T extends i60.AbstractC1037c> T c(java.lang.Class<T> cls) {
        i60.C1036b c1036bE = d.get();
        if (c1036bE == null) {
            c1036bE = e();
        }
        return (T) c1036bE.b(cls);
    }

    public static void d(java.util.Locale locale) {
        d.set(new i60.C1036b(locale));
    }

    public static i60.C1036b e() {
        i60.C1036b c1036b = new i60.C1036b(java.util.Locale.getDefault());
        d.set(c1036b);
        return c1036b;
    }

    public static void f() {
        e();
    }

    public final <T extends i60.AbstractC1037c> T b(java.lang.Class<T> cls) {
        T t = (T) this.b.get(cls);
        if (t != null) {
            return t;
        }
        T t2 = (T) i60.C1035a.b(this.a, cls);
        T t3 = (T) this.b.putIfAbsent(cls, t2);
        return t3 != null ? t3 : t2;
    }
}
