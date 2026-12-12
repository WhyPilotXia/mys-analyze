package Ys;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface a {

    /* renamed from: Ys.a$a, reason: collision with other inner class name */
    public static final class C0081a {
        public static /* synthetic */ java.util.Map a(Ys.a aVar, com.facebook.react.bridge.ReadableMap readableMap, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAppInfo");
            }
            if ((i & 1) != 0) {
                readableMap = null;
            }
            return aVar.G0(readableMap);
        }
    }

    @D60.m
    java.util.Map<java.lang.String, java.lang.Object> G0(@D60.m com.facebook.react.bridge.ReadableMap readableMap);

    void Y0(@D60.m com.facebook.react.bridge.ReadableMap readableMap);

    void d1(@D60.m com.facebook.react.bridge.ReadableMap readableMap);

    void f3(@D60.l java.lang.String str, @D60.l android.os.Bundle bundle);

    void r3(@D60.m com.facebook.react.bridge.ReadableMap readableMap);

    void x1(@D60.m com.facebook.react.bridge.ReadableMap readableMap);
}
