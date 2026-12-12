package P30;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class I implements java.io.Serializable, java.lang.Cloneable {
    public static final long d = 8950662842175091068L;
    public final java.lang.String a;
    public final int b;
    public final int c;

    public I(java.lang.String str, int i, int i2) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Protocol name must not be null.");
        }
        if (i < 0) {
            throw new java.lang.IllegalArgumentException("Protocol major version number must not be negative.");
        }
        if (i2 < 0) {
            throw new java.lang.IllegalArgumentException("Protocol minor version number may not be negative");
        }
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public int a(P30.I i) {
        if (i == null) {
            throw new java.lang.IllegalArgumentException("Protocol version must not be null.");
        }
        if (this.a.equals(i.a)) {
            int iC = c() - i.c();
            return iC == 0 ? d() - i.d() : iC;
        }
        throw new java.lang.IllegalArgumentException("Versions for different protocols cannot be compared. " + this + org.eclipse.jgit.transport.M.c + i);
    }

    public P30.I b(int i, int i2) {
        return (i == this.b && i2 == this.c) ? this : new P30.I(this.a, i, i2);
    }

    public final int c() {
        return this.b;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        return super.clone();
    }

    public final int d() {
        return this.c;
    }

    public final java.lang.String e() {
        return this.a;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P30.I)) {
            return false;
        }
        P30.I i = (P30.I) obj;
        return this.a.equals(i.a) && this.b == i.b && this.c == i.c;
    }

    public final boolean f(P30.I i) {
        return g(i) && a(i) >= 0;
    }

    public boolean g(P30.I i) {
        return i != null && this.a.equals(i.a);
    }

    public final boolean h(P30.I i) {
        return g(i) && a(i) <= 0;
    }

    public final int hashCode() {
        return (this.a.hashCode() ^ (this.b * E20.c.A1)) ^ this.c;
    }

    public java.lang.String toString() {
        return this.a + '/' + java.lang.Integer.toString(this.b) + '.' + java.lang.Integer.toString(this.c);
    }
}
