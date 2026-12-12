package U20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class M extends U20.AbstractC0361d {
    public static U20.v o;
    public final int f;
    public final int[] g;
    public final int[] h;
    public int[] i;
    public int[] j;
    public final int[] k;
    public final U20.v[] l;
    public final U20.v[] m;
    public int n;

    public M(int i, int[] iArr, int[] iArr2, U20.v[] vVarArr, U20.v[] vVarArr2, int[] iArr3) {
        super(o);
        this.f = i;
        this.g = iArr;
        this.h = iArr2;
        this.l = vVarArr;
        this.m = vVarArr2;
        this.k = iArr3;
    }

    public static void n(U20.v vVar) {
        o = vVar;
    }

    @Override // U20.AbstractC0360c, U20.B
    public U20.B[] b() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        arrayList.add(f());
        for (int i = 0; i < this.f; i++) {
            arrayList.add(this.l[i]);
            arrayList.add(this.m[i]);
        }
        U20.B[] bArr = new U20.B[arrayList.size()];
        arrayList.toArray(bArr);
        return bArr;
    }

    @Override // U20.AbstractC0360c, U20.B
    public void d(U20.z zVar) {
        super.d(zVar);
        int i = this.f;
        this.i = new int[i];
        this.j = new int[i];
        for (int i2 = 0; i2 < this.f; i2++) {
            this.l[i2].d(zVar);
            this.m[i2].d(zVar);
            this.i[i2] = zVar.i(this.l[i2]);
            this.j[i2] = zVar.i(this.m[i2]);
        }
    }

    @Override // U20.AbstractC0361d, U20.AbstractC0360c
    public int g() {
        return (this.f * 10) + 2;
    }

    @Override // U20.AbstractC0361d, U20.AbstractC0360c
    public void k(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
        dataOutputStream.writeShort(this.f);
        for (int i = 0; i < this.f; i++) {
            dataOutputStream.writeShort(this.g[i]);
            dataOutputStream.writeShort(this.h[i]);
            dataOutputStream.writeShort(this.i[i]);
            dataOutputStream.writeShort(this.j[i]);
            dataOutputStream.writeShort(this.k[i]);
        }
    }

    @Override // U20.AbstractC0361d
    public int[] l() {
        return this.g;
    }

    @Override // U20.AbstractC0361d
    public void m(java.util.List list) throws S20.G {
        int[] iArr = this.g;
        int[] iArr2 = new int[iArr.length];
        int i = 0;
        java.lang.System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        super.m(list);
        int i2 = this.n;
        while (true) {
            int[] iArr3 = this.h;
            if (i >= iArr3.length) {
                return;
            }
            int i3 = this.g[i];
            int i4 = iArr2[i] + iArr3[i];
            if (i4 < 0) {
                throw new S20.G("Error renumbering bytecode indexes");
            }
            this.h[i] = i4 == list.size() ? i2 - i3 : ((java.lang.Integer) list.get(i4)).intValue() - i3;
            i++;
        }
    }

    public void o(int i) {
        this.n = i;
    }

    @Override // U20.AbstractC0361d, U20.B
    public java.lang.String toString() {
        return "LocalVariableTypeTable: " + this.f + " varaibles";
    }
}
