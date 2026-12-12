package T50;

/* renamed from: T50.i, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0341i {
    public static void a(e60.Y y, java.io.OutputStream outputStream, T50.Y y2) throws java.io.IOException {
        final org.eclipse.jgit.transport.C1352n c1352n = new org.eclipse.jgit.transport.C1352n(y2);
        y2.m0().n().forEach(new java.util.function.Consumer() { // from class: T50.h
            @Override // java.util.function.Consumer
            public final void accept(java.lang.Object obj) {
                c1352n.c((e60.InterfaceC0783b0) obj);
            }
        });
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (T50.G g : y2.l0().s()) {
            arrayList.add(new T50.C0342j(g));
        }
        c1352n.a(arrayList);
        c1352n.h(y, outputStream);
    }
}
