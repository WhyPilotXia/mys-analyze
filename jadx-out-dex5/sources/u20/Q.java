package U20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class Q extends U20.AbstractC0359b {
    public final int e;
    public final U20.Q.a[] f;

    public static class a {
        public final U20.AbstractC0359b.a[] a;
        public final int b;

        public a(U20.AbstractC0359b.a[] aVarArr) {
            this.b = aVarArr.length;
            this.a = aVarArr;
        }

        public java.util.List a() {
            java.util.ArrayList arrayList = new java.util.ArrayList();
            int i = 0;
            while (true) {
                U20.AbstractC0359b.a[] aVarArr = this.a;
                if (i >= aVarArr.length) {
                    return arrayList;
                }
                arrayList.addAll(aVarArr[i].a());
                i++;
            }
        }

        public int b() {
            int iB = 2;
            int i = 0;
            while (true) {
                U20.AbstractC0359b.a[] aVarArr = this.a;
                if (i >= aVarArr.length) {
                    return iB;
                }
                iB += aVarArr[i].b();
                i++;
            }
        }

        public void c(U20.z zVar) {
            int i = 0;
            while (true) {
                U20.AbstractC0359b.a[] aVarArr = this.a;
                if (i >= aVarArr.length) {
                    return;
                }
                aVarArr[i].c(zVar);
                i++;
            }
        }

        public void d(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
            dataOutputStream.writeShort(this.b);
            int i = 0;
            while (true) {
                U20.AbstractC0359b.a[] aVarArr = this.a;
                if (i >= aVarArr.length) {
                    return;
                }
                aVarArr[i].d(dataOutputStream);
                i++;
            }
        }
    }

    public Q(U20.v vVar, U20.Q.a[] aVarArr) {
        super(vVar);
        this.e = aVarArr.length;
        this.f = aVarArr;
    }

    @Override // U20.AbstractC0360c, U20.B
    public U20.B[] b() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        arrayList.add(this.c);
        int i = 0;
        while (true) {
            U20.Q.a[] aVarArr = this.f;
            if (i >= aVarArr.length) {
                break;
            }
            arrayList.addAll(aVarArr[i].a());
            i++;
        }
        int size = arrayList.size();
        U20.B[] bArr = new U20.B[size];
        for (int i2 = 0; i2 < size; i2++) {
            bArr[i2] = (U20.B) arrayList.get(i2);
        }
        return bArr;
    }

    @Override // U20.AbstractC0360c, U20.B
    public void d(U20.z zVar) {
        super.d(zVar);
        int i = 0;
        while (true) {
            U20.Q.a[] aVarArr = this.f;
            if (i >= aVarArr.length) {
                return;
            }
            aVarArr[i].c(zVar);
            i++;
        }
    }

    @Override // U20.AbstractC0360c
    public int g() {
        int iB = 1;
        for (int i = 0; i < this.e; i++) {
            iB += this.f[i].b();
        }
        return iB;
    }

    @Override // U20.AbstractC0360c
    public void k(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
        dataOutputStream.writeByte(this.e);
        for (int i = 0; i < this.e; i++) {
            this.f[i].d(dataOutputStream);
        }
    }

    @Override // U20.B
    public java.lang.String toString() {
        return this.c.k() + ": " + this.e + " parameter annotations";
    }
}
