package v40;

@Q30.b
/* renamed from: v40.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1653b implements P30.InterfaceC0306f, java.lang.Cloneable, java.io.Serializable {
    public static final long c = -5427236326487562174L;
    public final java.lang.String a;
    public final java.lang.String b;

    public C1653b(java.lang.String str, java.lang.String str2) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Name may not be null");
        }
        this.a = str;
        this.b = str2;
    }

    @Override // P30.InterfaceC0306f
    public P30.InterfaceC0307g[] a() throws P30.G {
        java.lang.String str = this.b;
        return str != null ? v40.C1658g.h(str, null) : new P30.InterfaceC0307g[0];
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        return super.clone();
    }

    @Override // P30.InterfaceC0306f
    public java.lang.String getName() {
        return this.a;
    }

    @Override // P30.InterfaceC0306f
    public java.lang.String getValue() {
        return this.b;
    }

    public java.lang.String toString() {
        return v40.C1662k.a.a(null, this).toString();
    }
}
