package v40;

@Q30.c
/* renamed from: v40.r, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1669r implements P30.InterfaceC0305e, java.lang.Cloneable, java.io.Serializable {
    public static final long d = -2768352615787625448L;
    public final java.lang.String a;
    public final z40.C1928b b;
    public final int c;

    public C1669r(z40.C1928b c1928b) throws P30.G {
        if (c1928b == null) {
            throw new java.lang.IllegalArgumentException("Char array buffer may not be null");
        }
        int iO = c1928b.o(58);
        if (iO == -1) {
            throw new P30.G("Invalid header: " + c1928b.toString());
        }
        java.lang.String strV = c1928b.v(0, iO);
        if (strV.length() != 0) {
            this.b = c1928b;
            this.a = strV;
            this.c = iO + 1;
        } else {
            throw new P30.G("Invalid header: " + c1928b.toString());
        }
    }

    @Override // P30.InterfaceC0306f
    public P30.InterfaceC0307g[] a() throws P30.G {
        v40.C1675x c1675x = new v40.C1675x(0, this.b.s());
        c1675x.e(this.c);
        return v40.C1658g.a.a(this.b, c1675x);
    }

    @Override // P30.InterfaceC0305e
    public int b() {
        return this.c;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        return super.clone();
    }

    @Override // P30.InterfaceC0305e
    public z40.C1928b getBuffer() {
        return this.b;
    }

    @Override // P30.InterfaceC0306f
    public java.lang.String getName() {
        return this.a;
    }

    @Override // P30.InterfaceC0306f
    public java.lang.String getValue() {
        z40.C1928b c1928b = this.b;
        return c1928b.v(this.c, c1928b.s());
    }

    public java.lang.String toString() {
        return this.b.toString();
    }
}
