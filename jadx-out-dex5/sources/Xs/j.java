package Xs;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class j implements Ac.o<Xs.h, java.io.InputStream> {

    @D60.l
    public final okhttp3.OkHttpClient a;

    public j(@D60.l okhttp3.OkHttpClient okHttpClient) {
        kotlin.jvm.internal.K.p(okHttpClient, "client");
        this.a = okHttpClient;
    }

    @D60.l
    public final okhttp3.OkHttpClient a() {
        return this.a;
    }

    @D60.l
    public Ac.n<Xs.h, java.io.InputStream> b(@D60.l Ac.r rVar) {
        kotlin.jvm.internal.K.p(rVar, "multiFactory");
        return new Xs.k(new Xs.l(this.a));
    }

    public void c() {
    }
}
