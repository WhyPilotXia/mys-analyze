package dt;

/* renamed from: dt.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC0744e implements com.facebook.react.modules.network.OkHttpClientFactory {
    @D60.l
    public abstract okhttp3.OkHttpClient a();

    @D60.l
    public okhttp3.OkHttpClient createNewNetworkModuleClient() {
        return a();
    }
}
