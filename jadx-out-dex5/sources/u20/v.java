package U20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class v extends U20.D {
    public final java.lang.String p;
    public boolean q;
    public int r;

    public v(java.lang.String str, int i) {
        super((byte) 1, i);
        this.p = str;
        if (str == null) {
            throw new java.lang.NullPointerException("Null arguments are not allowed");
        }
    }

    private void i() {
        this.q = true;
        this.r = this.p.hashCode() + 31;
    }

    @Override // U20.D, U20.B
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return this.p.equals(((U20.v) obj).p);
        }
        return false;
    }

    @Override // U20.D
    public void h(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
        dataOutputStream.writeUTF(this.p);
    }

    @Override // U20.D, U20.B
    public int hashCode() {
        if (!this.q) {
            i();
        }
        return this.r;
    }

    public void j(int i) {
        this.d = i;
    }

    public java.lang.String k() {
        return this.p;
    }

    @Override // U20.B
    public java.lang.String toString() {
        return "UTF8: " + this.p;
    }

    public v(java.lang.String str) {
        this(str, -1);
    }
}
