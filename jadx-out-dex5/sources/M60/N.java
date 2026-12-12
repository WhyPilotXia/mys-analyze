package m60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class N extends m60.J {
    public N(e60.AbstractC0782b abstractC0782b) {
        super(abstractC0782b);
    }

    @Override // m60.J
    public final int V0() {
        return 2;
    }

    @Override // m60.J
    public void Z0(m60.O o) throws java.io.IOException {
        if ((this.l & 1) == 0) {
            a1(o);
        }
    }

    @Override // m60.J
    public void a1(m60.O o) throws java.io.IOException {
        if (!o.a.B(this)) {
            throw new H50.C0260v(this, V0());
        }
        this.l |= 1;
    }
}
