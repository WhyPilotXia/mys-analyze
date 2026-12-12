package Rt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface d {

    public static final class a {
        public static /* synthetic */ void a(Rt.d dVar, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onFailed");
            }
            if ((i & 8) != 0) {
                str4 = null;
            }
            dVar.a(str, str2, str3, str4);
        }
    }

    void a(@D60.l java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.String str3, @D60.m java.lang.String str4);

    void onCancel(@D60.m java.lang.String str, @D60.m java.lang.String str2);

    void onSuccess(@D60.m java.lang.String str, @D60.m java.lang.String str2);
}
