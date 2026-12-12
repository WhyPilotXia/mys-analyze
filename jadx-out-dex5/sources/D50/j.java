package D50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class j {
    public static java.util.concurrent.ConcurrentHashMap<java.lang.String, D50.i> a = new java.util.concurrent.ConcurrentHashMap<>();

    public static D50.h a(java.lang.String str, e60.n0 n0Var, java.io.InputStream inputStream, java.io.OutputStream outputStream) throws java.io.IOException {
        D50.i iVar = a.get(str);
        if (iVar == null) {
            return null;
        }
        return iVar.a(n0Var, inputStream, outputStream);
    }

    public static java.util.Set<java.lang.String> b() {
        return a.keySet();
    }

    public static boolean c(java.lang.String str) {
        return a.containsKey(str);
    }

    public static D50.i d(java.lang.String str, D50.i iVar) {
        return a.put(str, iVar);
    }

    public static D50.i e(java.lang.String str) {
        return a.remove(str);
    }
}
