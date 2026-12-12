package R50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class n extends e60.M {
    public final long k;

    public n(e60.AbstractC0782b abstractC0782b, long j) {
        super(abstractC0782b);
        this.k = j;
    }

    public static R50.n V0(e60.AbstractC0782b abstractC0782b) {
        return new R50.n(abstractC0782b, 0L);
    }

    public java.lang.String Q0() {
        return java.lang.String.format("%5d/%s", java.lang.Long.valueOf(this.k), a(6).l());
    }

    public long S0() {
        return this.k;
    }

    public boolean T0(R50.n nVar) {
        return this.k <= nVar.k;
    }

    public R50.n U0(e60.AbstractC0782b abstractC0782b) {
        return new R50.n(abstractC0782b, this.k + 1);
    }

    @Override // e60.AbstractC0782b
    public java.lang.String toString() {
        return java.lang.String.format("LogId[%5d/%s]", java.lang.Long.valueOf(this.k), Q());
    }
}
