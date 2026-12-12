package e60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class H {
    public static final int a = 4;
    public static final java.util.zip.Inflater[] b = new java.util.zip.Inflater[4];
    public static int c;

    public H() {
        throw new java.lang.UnsupportedOperationException();
    }

    public static java.util.zip.Inflater a() {
        java.util.zip.Inflater inflaterB = b();
        return inflaterB != null ? inflaterB : new java.util.zip.Inflater(false);
    }

    public static synchronized java.util.zip.Inflater b() {
        int i = c;
        if (i <= 0) {
            return null;
        }
        java.util.zip.Inflater[] inflaterArr = b;
        int i2 = i - 1;
        c = i2;
        java.util.zip.Inflater inflater = inflaterArr[i2];
        inflaterArr[i2] = null;
        return inflater;
    }

    public static void c(java.util.zip.Inflater inflater) {
        if (inflater != null) {
            inflater.reset();
            if (d(inflater)) {
                inflater.end();
            }
        }
    }

    public static synchronized boolean d(java.util.zip.Inflater inflater) {
        int i = c;
        if (i >= 4) {
            return true;
        }
        java.util.zip.Inflater[] inflaterArr = b;
        c = i + 1;
        inflaterArr[i] = inflater;
        return false;
    }
}
