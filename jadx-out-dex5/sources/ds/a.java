package Ds;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface a {

    /* renamed from: Ds.a$a, reason: collision with other inner class name */
    public static final class C0015a {
        public static /* synthetic */ void a(Ds.a aVar, java.lang.String str, java.lang.Object obj, int i, java.lang.Object obj2) {
            if (obj2 != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshPageStatus");
            }
            if ((i & 2) != 0) {
                obj = new java.lang.Object();
            }
            aVar.refreshPageStatus(str, obj);
        }
    }

    void refreshPageStatus(@D60.l java.lang.String str, @D60.l java.lang.Object obj);
}
