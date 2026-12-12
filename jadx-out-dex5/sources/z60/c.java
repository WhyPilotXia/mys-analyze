package z60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class c {

    public interface a {
        void a(android.content.Context context, java.lang.String[] strArr, java.lang.String str, java.io.File file, z60.d dVar);
    }

    public interface b {
        void a(java.lang.String str);

        java.lang.String[] a();

        java.lang.String b(java.lang.String str);

        void c(java.lang.String str);

        java.lang.String d(java.lang.String str);
    }

    /* renamed from: z60.c$c, reason: collision with other inner class name */
    public interface InterfaceC0194c {
        void a(java.lang.Throwable th);
    }

    public static void a(android.content.Context context, java.lang.String str) {
        b(context, str, null, null);
    }

    public static void b(android.content.Context context, java.lang.String str, java.lang.String str2, z60.c.InterfaceC0194c interfaceC0194c) {
        new z60.d().d(context, str, str2, interfaceC0194c);
    }
}
