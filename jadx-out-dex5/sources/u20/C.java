package U20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C extends U20.AbstractC0361d {
    public static U20.v m;
    public java.util.List f;
    public java.util.List g;
    public java.util.List h;
    public int i;
    public java.util.List j;
    public int k;
    public int l;

    public C(int i, int i2, byte[] bArr, T20.q qVar, U20.O o, java.util.List list) {
        super(m);
        this.f = new java.util.ArrayList();
        this.g = new java.util.ArrayList();
        this.h = new java.util.ArrayList();
        this.k = i2;
        this.l = i;
        this.i = 0;
        this.j = list;
        this.g.add(0);
        int i3 = 0;
        int i4 = 0;
        while (i3 < bArr.length) {
            U20.C0362e c0362eH = U20.C0362e.h(bArr[i3] & v60.C1740a.b);
            c0362eH.t(i4);
            int i5 = i4 + 1;
            c0362eH.g(o, qVar, this.i);
            this.h.add(c0362eH);
            this.i += c0362eH.l();
            int iIntValue = ((java.lang.Integer) this.g.get(r2.size() - 1)).intValue();
            if (c0362eH.r()) {
                this.g.add(java.lang.Integer.valueOf(iIntValue + 1));
                i4 += 2;
            } else {
                i4 = i5;
            }
            if (i3 < bArr.length - 1) {
                this.g.add(java.lang.Integer.valueOf(iIntValue + c0362eH.l()));
            }
            if (c0362eH.p() == 196) {
                i3++;
            }
            i3++;
        }
        for (int i6 = 0; i6 < this.h.size(); i6++) {
            ((U20.C0362e) this.h.get(i6)).f(this);
        }
    }

    public static void o(U20.v vVar) {
        m = vVar;
    }

    @Override // U20.AbstractC0360c, U20.B
    public U20.B[] b() {
        java.util.ArrayList arrayList = new java.util.ArrayList(this.f.size() + this.h.size() + 10);
        arrayList.add(f());
        arrayList.addAll(this.h);
        arrayList.addAll(this.f);
        for (int i = 0; i < this.j.size(); i++) {
            U20.C0363f c0363fA = ((U20.H) this.j.get(i)).a();
            if (c0363fA != null) {
                arrayList.add(c0363fA);
            }
        }
        U20.B[] bArr = new U20.B[arrayList.size()];
        arrayList.toArray(bArr);
        return bArr;
    }

    @Override // U20.AbstractC0360c, U20.B
    public void d(U20.z zVar) {
        super.d(zVar);
        for (int i = 0; i < this.f.size(); i++) {
            ((U20.AbstractC0360c) this.f.get(i)).d(zVar);
        }
        for (int i2 = 0; i2 < this.h.size(); i2++) {
            ((U20.C0362e) this.h.get(i2)).d(zVar);
        }
        for (int i3 = 0; i3 < this.j.size(); i3++) {
            ((U20.H) this.j.get(i3)).c(zVar);
        }
    }

    @Override // U20.AbstractC0361d, U20.AbstractC0360c
    public int g() {
        int iH = 0;
        for (int i = 0; i < this.f.size(); i++) {
            iH += ((U20.AbstractC0360c) this.f.get(i)).h();
        }
        return this.i + 10 + (this.j.size() * 8) + 2 + iH;
    }

    @Override // U20.AbstractC0361d, U20.AbstractC0360c
    public void k(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
        dataOutputStream.writeShort(this.l);
        dataOutputStream.writeShort(this.k);
        dataOutputStream.writeInt(this.i);
        for (int i = 0; i < this.h.size(); i++) {
            ((U20.C0362e) this.h.get(i)).e(dataOutputStream);
        }
        dataOutputStream.writeShort(this.j.size());
        for (int i2 = 0; i2 < this.j.size(); i2++) {
            ((U20.H) this.j.get(i2)).d(dataOutputStream);
        }
        dataOutputStream.writeShort(this.f.size());
        for (int i3 = 0; i3 < this.f.size(); i3++) {
            ((U20.AbstractC0360c) this.f.get(i3)).e(dataOutputStream);
        }
    }

    @Override // U20.AbstractC0361d
    public int[] l() {
        return null;
    }

    @Override // U20.AbstractC0361d
    public void m(java.util.List list) {
        for (int i = 0; i < this.j.size(); i++) {
            ((U20.H) this.j.get(i)).b(list);
        }
    }

    public void n(U20.AbstractC0360c abstractC0360c) {
        this.f.add(abstractC0360c);
        if (abstractC0360c instanceof U20.L) {
            ((U20.L) abstractC0360c).o(this.i);
        }
        if (abstractC0360c instanceof U20.M) {
            ((U20.M) abstractC0360c).o(this.i);
        }
    }

    @Override // U20.AbstractC0361d, U20.B
    public java.lang.String toString() {
        return "Code: " + g() + " bytes";
    }
}
