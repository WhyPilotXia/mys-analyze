package F50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class p extends F50.f {
    public final java.security.MessageDigest w;

    public p() {
        super(new java.security.DigestOutputStream(w60.p.a, e60.C0805v.f()));
        this.w = ((java.security.DigestOutputStream) p0()).getMessageDigest();
    }

    public e60.M D2() {
        return e60.M.v0(this.w.digest());
    }

    @Override // F50.f
    public void a0(java.io.OutputStream outputStream, F50.e eVar) throws java.io.IOException {
    }

    @Override // F50.f
    public void z2(int i, int i2, int i3, int i4) throws java.io.IOException {
    }
}
