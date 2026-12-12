package j60;

/* renamed from: j60.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1055f extends e60.M {
    public e60.M k;

    public C1055f(e60.AbstractC0782b abstractC0782b, e60.M m) {
        super(abstractC0782b);
        this.k = m;
    }

    public e60.M Q0() {
        return this.k;
    }

    public void S0(e60.M m) {
        this.k = m;
    }

    @Override // e60.AbstractC0782b
    public java.lang.String toString() {
        return "Note[" + Q() + " -> " + this.k.Q() + "]";
    }
}
