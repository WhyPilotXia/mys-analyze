package U20;

/* renamed from: U20.p, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0373p extends U20.B {
    public java.util.List c;
    public short d;
    public U20.v e;
    public transient int f;
    public final U20.v g;
    public transient int h;

    public C0373p(U20.v vVar, U20.v vVar2, long j, java.util.List list) {
        this.e = vVar;
        this.g = vVar2;
        this.d = (short) j;
        this.c = list == null ? java.util.Collections.EMPTY_LIST : list;
        if (vVar == null || vVar2 == null) {
            throw new java.lang.NullPointerException("Null arguments are not allowed");
        }
    }

    @Override // U20.B
    public void a(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
        dataOutputStream.writeShort(this.d);
        dataOutputStream.writeShort(this.f);
        dataOutputStream.writeShort(this.h);
        int size = this.c.size();
        dataOutputStream.writeShort(size);
        for (int i = 0; i < size; i++) {
            ((U20.AbstractC0360c) this.c.get(i)).a(dataOutputStream);
        }
    }

    @Override // U20.B
    public U20.B[] b() {
        int size = this.c.size();
        U20.B[] bArr = new U20.B[size + 2];
        bArr[0] = this.e;
        bArr[1] = this.g;
        for (int i = 0; i < size; i++) {
            bArr[i + 2] = (U20.AbstractC0360c) this.c.get(i);
        }
        return bArr;
    }

    @Override // U20.B
    public void d(U20.z zVar) {
        super.d(zVar);
        this.f = zVar.i(this.e);
        this.h = zVar.i(this.g);
        for (int i = 0; i < this.c.size(); i++) {
            ((U20.AbstractC0360c) this.c.get(i)).d(zVar);
        }
    }

    @Override // U20.B
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        U20.C0373p c0373p = (U20.C0373p) obj;
        return this.c.equals(c0373p.c) && this.g.equals(c0373p.g) && this.d == c0373p.d && this.e.equals(c0373p.e);
    }

    @Override // U20.B
    public int hashCode() {
        return ((((((this.c.hashCode() + 31) * 31) + this.g.hashCode()) * 31) + this.d) * 31) + this.e.hashCode();
    }

    @Override // U20.B
    public java.lang.String toString() {
        return "CPMember: " + this.e + "(" + this.g + ")";
    }
}
