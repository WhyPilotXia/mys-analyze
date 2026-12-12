package P30;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class B extends P30.I implements java.io.Serializable {
    public static final long e = -5856653513894415344L;
    public static final java.lang.String f = "HTTP";
    public static final P30.B g = new P30.B(0, 9);
    public static final P30.B h = new P30.B(1, 0);
    public static final P30.B i = new P30.B(1, 1);

    public B(int i2, int i3) {
        super(f, i2, i3);
    }

    @Override // P30.I
    public P30.I b(int i2, int i3) {
        if (i2 == this.b && i3 == this.c) {
            return this;
        }
        if (i2 == 1) {
            if (i3 == 0) {
                return h;
            }
            if (i3 == 1) {
                return i;
            }
        }
        return (i2 == 0 && i3 == 9) ? g : new P30.B(i2, i3);
    }
}
