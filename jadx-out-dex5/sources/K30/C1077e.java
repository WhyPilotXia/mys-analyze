package k30;

/* renamed from: k30.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1077e extends b30.i {
    public final n30.k c;

    public C1077e(n30.k kVar) {
        this.c = kVar;
        java.util.List<n30.C1179f> listC = kVar.c();
        listC.sort(n30.C1179f.c);
        for (n30.C1179f c1179f : listC) {
            if (c1179f.a != n30.EnumC1182i.RECORD_VERSION) {
                c(c1179f.b(), c1179f.c());
            }
        }
    }

    public void d() {
        L30.a.c(toString());
    }
}
