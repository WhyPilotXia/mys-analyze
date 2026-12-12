package ht;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class m {

    @D60.l
    public static final ht.m a = new ht.m();

    public final void a(int i, @D60.l com.facebook.react.uimanager.ThemedReactContext themedReactContext, @D60.l java.lang.String str, @D60.l com.facebook.react.bridge.WritableNativeMap writableNativeMap) {
        kotlin.jvm.internal.K.p(themedReactContext, "context");
        kotlin.jvm.internal.K.p(str, "eventName");
        kotlin.jvm.internal.K.p(writableNativeMap, "event");
        themedReactContext.getJSModule(com.facebook.react.uimanager.events.RCTEventEmitter.class).receiveEvent(i, str, writableNativeMap);
    }
}
