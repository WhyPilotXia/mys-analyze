package f50;

@Lw.m
/* renamed from: f50.T, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC0879T {
    public static final java.lang.String a = "FileProviderUtils";
    public static f50.AbstractC0879T.a b;
    public static final java.lang.Object c = new java.lang.Object();

    /* renamed from: f50.T$a */
    public interface a {
        android.net.Uri a(java.io.File file);
    }

    public static android.net.Uri a(java.io.File file) {
        synchronized (c) {
            try {
                f50.AbstractC0879T.a aVar = b;
                if (aVar == null) {
                    return null;
                }
                return aVar.a(file);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public static void b(f50.AbstractC0879T.a util) {
        synchronized (c) {
            b = util;
        }
    }
}
