package bt;

/* renamed from: bt.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0540a implements com.facebook.react.bridge.JSExceptionHandler {

    @D60.m
    public com.facebook.react.bridge.ReactContext a;

    public final void a(@D60.m com.facebook.react.bridge.ReactContext reactContext) {
        this.a = reactContext;
    }

    public void handleException(@D60.l java.lang.Exception exc) {
        kotlin.jvm.internal.K.p(exc, "p0");
        ht.g.a.a(this.a, ht.g.a.REACT_NATIVE_JS, exc);
    }
}
