package jt;

/* renamed from: jt.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1072a {

    @D60.l
    public static final jt.C1072a a = new jt.C1072a();

    @D60.m
    public final android.view.View a(@D60.l com.facebook.react.bridge.ReactContext reactContext, int i) {
        kotlin.jvm.internal.K.p(reactContext, "reactContext");
        try {
            com.facebook.react.bridge.UIManager uIManagerForReactTag = com.facebook.react.uimanager.UIManagerHelper.getUIManagerForReactTag(reactContext, i);
            if (uIManagerForReactTag != null) {
                return uIManagerForReactTag.resolveView(i);
            }
            return null;
        } catch (java.lang.Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
