package U20;

/* renamed from: U20.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0358a extends U20.AbstractC0359b {
    public static U20.v f;
    public final U20.AbstractC0359b.C0065b e;

    public C0358a(U20.AbstractC0359b.C0065b c0065b) {
        super(f);
        this.e = c0065b;
    }

    public static void l(U20.v vVar) {
        f = vVar;
    }

    @Override // U20.AbstractC0360c, U20.B
    public U20.B[] b() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        arrayList.add(f);
        arrayList.addAll(this.e.a());
        int size = arrayList.size();
        U20.B[] bArr = new U20.B[size];
        for (int i = 0; i < size; i++) {
            bArr[i] = (U20.B) arrayList.get(i);
        }
        return bArr;
    }

    @Override // U20.AbstractC0360c, U20.B
    public void d(U20.z zVar) {
        super.d(zVar);
        this.e.c(zVar);
    }

    @Override // U20.AbstractC0360c, U20.B
    public boolean equals(java.lang.Object obj) {
        return this == obj;
    }

    @Override // U20.AbstractC0360c
    public int g() {
        return this.e.b();
    }

    @Override // U20.AbstractC0360c
    public void k(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
        this.e.d(dataOutputStream);
    }

    @Override // U20.B
    public java.lang.String toString() {
        return "AnnotationDefault: " + this.e;
    }
}
