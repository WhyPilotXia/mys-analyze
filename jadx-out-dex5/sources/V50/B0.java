package v50;

@i.Z(extension = 31, version = 7)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class B0 extends org.chromium.net.o0 {
    public final v50.C1735x0 l;

    public B0(android.net.http.QuicException backend) {
        super(backend.getMessage(), backend);
        this.l = new v50.C1735x0(backend, true);
    }

    @Override // org.chromium.net.Z
    public int a() {
        return this.l.a();
    }

    @Override // org.chromium.net.Z
    public int b() {
        return this.l.b();
    }

    @Override // org.chromium.net.Z
    public boolean c() {
        return this.l.c();
    }

    @Override // org.chromium.net.o0
    public int d() {
        return 0;
    }

    @Override // org.chromium.net.o0
    public int e() {
        return 0;
    }
}
