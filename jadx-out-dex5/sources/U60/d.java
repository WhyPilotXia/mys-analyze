package U60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d {
    public static U60.d c = new U60.d();
    public android.os.Handler a;
    public android.os.HandlerThread b;

    public d() {
        android.os.HandlerThread handlerThread = new android.os.HandlerThread(U60.d.class.getSimpleName());
        handlerThread.start();
        this.a = new android.os.Handler(handlerThread.getLooper());
    }

    public void a() {
        try {
            this.b.quitSafely();
            c = null;
        } catch (java.lang.Throwable unused) {
        }
    }
}
