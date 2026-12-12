package Y30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b {
    public static void a(P30.w wVar) {
        P30.InterfaceC0313m interfaceC0313mC;
        if (wVar == null || (interfaceC0313mC = wVar.c()) == null) {
            return;
        }
        try {
            z40.d.a(interfaceC0313mC);
        } catch (java.io.IOException unused) {
        }
    }

    public static void b(T30.j jVar) {
        if (jVar != null) {
            jVar.getConnectionManager().shutdown();
        }
    }
}
