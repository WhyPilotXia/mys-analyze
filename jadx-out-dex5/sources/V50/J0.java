package v50;

@i.Z(extension = 31, version = 7)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class J0 implements android.net.http.UrlRequest.StatusListener {
    public final org.chromium.net.D0.e a;

    public J0(org.chromium.net.D0.e backend) {
        this.a = backend;
    }

    @Override // android.net.http.UrlRequest.StatusListener
    public void onStatus(int i) {
        this.a.a(i);
    }
}
