package U20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class I extends U20.AbstractC0360c {
    public static U20.v g;
    public transient int[] e;
    public final U20.C0363f[] f;

    public I(U20.C0363f[] c0363fArr) {
        super(g);
        this.f = c0363fArr;
    }

    public static int l(java.lang.Object[] objArr) {
        if (objArr == null) {
            return 0;
        }
        int iHashCode = 1;
        for (int i = 0; i < objArr.length; i++) {
            int i2 = iHashCode * 31;
            java.lang.Object obj = objArr[i];
            iHashCode = i2 + (obj == null ? 0 : obj.hashCode());
        }
        return iHashCode;
    }

    public static void m(U20.v vVar) {
        g = vVar;
    }

    @Override // U20.AbstractC0360c, U20.B
    public U20.B[] b() {
        U20.B[] bArr = new U20.B[this.f.length + 1];
        int i = 0;
        while (true) {
            U20.C0363f[] c0363fArr = this.f;
            if (i >= c0363fArr.length) {
                bArr[c0363fArr.length] = f();
                return bArr;
            }
            bArr[i] = c0363fArr[i];
            i++;
        }
    }

    @Override // U20.AbstractC0360c, U20.B
    public void d(U20.z zVar) {
        super.d(zVar);
        this.e = new int[this.f.length];
        int i = 0;
        while (true) {
            U20.C0363f[] c0363fArr = this.f;
            if (i >= c0363fArr.length) {
                return;
            }
            c0363fArr[i].d(zVar);
            this.e[i] = zVar.i(this.f[i]);
            i++;
        }
    }

    @Override // U20.AbstractC0360c, U20.B
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return super.equals(obj) && getClass() == obj.getClass() && java.util.Arrays.equals(this.f, ((U20.I) obj).f);
    }

    @Override // U20.AbstractC0360c
    public int g() {
        return (this.f.length * 2) + 2;
    }

    @Override // U20.AbstractC0360c, U20.B
    public int hashCode() {
        return (super.hashCode() * 31) + l(this.f);
    }

    @Override // U20.AbstractC0360c
    public void k(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
        dataOutputStream.writeShort(this.e.length);
        int i = 0;
        while (true) {
            int[] iArr = this.e;
            if (i >= iArr.length) {
                return;
            }
            dataOutputStream.writeShort(iArr[i]);
            i++;
        }
    }

    @Override // U20.B
    public java.lang.String toString() {
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
        stringBuffer.append("Exceptions: ");
        int i = 0;
        while (true) {
            U20.C0363f[] c0363fArr = this.f;
            if (i >= c0363fArr.length) {
                return stringBuffer.toString();
            }
            stringBuffer.append(c0363fArr[i]);
            stringBuffer.append(' ');
            i++;
        }
    }
}
