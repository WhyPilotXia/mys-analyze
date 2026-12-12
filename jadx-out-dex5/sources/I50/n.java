package i50;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class n {
    public static i50.C1022a a = new i50.C1022a();
    public static boolean b = true;
    public static boolean c;
    public static final /* synthetic */ boolean d = false;

    public static i50.InterfaceC1034m a() {
        return a;
    }

    public static void b() {
        if (b) {
            c = true;
            a.p(new i50.C1025d());
        }
    }

    public static void c() {
        if (c) {
            return;
        }
        a = new i50.C1022a();
    }

    public static void d(i50.InterfaceC1034m recorder) {
        a.p(recorder);
    }

    public static void e(boolean setUpNativeUmaRecorder) {
        b = setUpNativeUmaRecorder;
    }
}
