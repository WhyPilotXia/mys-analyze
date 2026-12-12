package Ds;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface d extends Ds.a {

    public static final class a {
        public static /* synthetic */ void a(Ds.d dVar, java.util.List list, boolean z, java.lang.Object obj, int i, java.lang.Object obj2) {
            if (obj2 != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshDatas");
            }
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                obj = new java.lang.Object();
            }
            dVar.p(list, z, obj);
        }
    }

    void p(@D60.l java.util.List<? extends java.lang.Object> list, boolean z, @D60.l java.lang.Object obj);
}
