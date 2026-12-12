package v40;

@Q30.c
/* renamed from: v40.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1654c implements P30.InterfaceC0307g, java.lang.Cloneable {
    public final java.lang.String a;
    public final java.lang.String b;
    public final P30.E[] c;

    public C1654c(java.lang.String str, java.lang.String str2, P30.E[] eArr) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Name may not be null");
        }
        this.a = str;
        this.b = str2;
        if (eArr != null) {
            this.c = eArr;
        } else {
            this.c = new P30.E[0];
        }
    }

    @Override // P30.InterfaceC0307g
    public P30.E a(int i) {
        return this.c[i];
    }

    @Override // P30.InterfaceC0307g
    public P30.E b(java.lang.String str) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Name may not be null");
        }
        int i = 0;
        while (true) {
            P30.E[] eArr = this.c;
            if (i >= eArr.length) {
                return null;
            }
            P30.E e = eArr[i];
            if (e.getName().equalsIgnoreCase(str)) {
                return e;
            }
            i++;
        }
    }

    @Override // P30.InterfaceC0307g
    public int c() {
        return this.c.length;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        return super.clone();
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P30.InterfaceC0307g)) {
            return false;
        }
        v40.C1654c c1654c = (v40.C1654c) obj;
        return this.a.equals(c1654c.a) && z40.f.a(this.b, c1654c.b) && z40.f.b(this.c, c1654c.c);
    }

    @Override // P30.InterfaceC0307g
    public java.lang.String getName() {
        return this.a;
    }

    @Override // P30.InterfaceC0307g
    public P30.E[] getParameters() {
        return (P30.E[]) this.c.clone();
    }

    @Override // P30.InterfaceC0307g
    public java.lang.String getValue() {
        return this.b;
    }

    public int hashCode() {
        int iD = z40.f.d(z40.f.d(17, this.a), this.b);
        int i = 0;
        while (true) {
            P30.E[] eArr = this.c;
            if (i >= eArr.length) {
                return iD;
            }
            iD = z40.f.d(iD, eArr[i]);
            i++;
        }
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(this.a);
        if (this.b != null) {
            sb.append("=");
            sb.append(this.b);
        }
        for (int i = 0; i < this.c.length; i++) {
            sb.append(F60.c.b);
            sb.append(this.c[i]);
        }
        return sb.toString();
    }

    public C1654c(java.lang.String str, java.lang.String str2) {
        this(str, str2, null);
    }
}
