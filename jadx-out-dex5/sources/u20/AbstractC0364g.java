package U20;

/* renamed from: U20.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC0364g extends U20.D {
    public final java.lang.Object p;

    public AbstractC0364g(byte b, java.lang.Object obj, int i) {
        super(b, i);
        this.p = obj;
        if (obj == null) {
            throw new java.lang.NullPointerException("Null arguments are not allowed");
        }
    }

    @Override // U20.D, U20.B
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        U20.AbstractC0364g abstractC0364g = (U20.AbstractC0364g) obj;
        java.lang.Object obj2 = this.p;
        if (obj2 == null) {
            if (abstractC0364g.p != null) {
                return false;
            }
        } else if (!obj2.equals(abstractC0364g.p)) {
            return false;
        }
        return true;
    }

    @Override // U20.D, U20.B
    public int hashCode() {
        java.lang.Object obj = this.p;
        return 31 + (obj == null ? 0 : obj.hashCode());
    }

    public java.lang.Object i() {
        return this.p;
    }
}
