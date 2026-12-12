package n40;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class x implements T30.s {
    public final int a;
    public final long b;

    public x(int i, int i2) {
        if (i < 1) {
            throw new java.lang.IllegalArgumentException("MaxRetries must be greater than 1");
        }
        if (i2 < 1) {
            throw new java.lang.IllegalArgumentException("Retry interval must be greater than 1");
        }
        this.a = i;
        this.b = i2;
    }

    @Override // T30.s
    public long a() {
        return this.b;
    }

    @Override // T30.s
    public boolean b(P30.w wVar, int i, y40.InterfaceC1890f interfaceC1890f) {
        return i <= this.a && wVar.r().getStatusCode() == 503;
    }

    public x() {
        this(1, 1000);
    }
}
