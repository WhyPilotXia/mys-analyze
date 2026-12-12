package wt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface g {

    public static final class a {
        public static /* synthetic */ yt.o a(wt.g gVar, java.lang.String str, java.lang.String str2, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findRoute");
            }
            if ((i & 1) != 0) {
                str = "";
            }
            return gVar.m(str, str2);
        }
    }

    void e(@D60.l java.lang.String str, @D60.l yt.o oVar);

    @D60.m
    yt.o m(@D60.l java.lang.String str, @D60.l java.lang.String str2);
}
