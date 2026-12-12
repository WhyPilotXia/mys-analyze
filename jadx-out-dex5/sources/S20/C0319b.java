package S20;

/* renamed from: S20.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0319b extends S20.AbstractC0322e {
    public static final int m = 0;
    public static final int n = 3;
    public static final int o = 1;
    public static final int p = 2;
    public final java.util.List f;
    public final java.util.List g;
    public final java.util.List h;
    public final java.util.List i;
    public final java.util.List j;
    public final S20.x k;
    public final S20.N l;

    /* renamed from: S20.b$a */
    public static class a {
        public int a;
        public int b;
        public S20.q c;
        public S20.q d;

        public a(int i, int i2, S20.q qVar, S20.q qVar2) {
            this.a = i;
            this.b = i2;
            this.c = qVar;
            this.d = qVar2;
        }
    }

    public C0319b(S20.N n2, int i, org.objectweb.asm.Attribute[] attributeArr) {
        super(i, n2.m());
        this.f = new java.util.ArrayList();
        this.g = new java.util.ArrayList();
        this.h = new java.util.ArrayList();
        this.i = new java.util.ArrayList();
        this.j = new java.util.ArrayList();
        this.k = n2.j();
        this.l = n2;
        java.util.HashMap map = new java.util.HashMap();
        java.util.HashMap map2 = new java.util.HashMap();
        java.util.HashMap map3 = new java.util.HashMap();
        java.util.HashMap map4 = new java.util.HashMap();
        for (org.objectweb.asm.Attribute attribute : attributeArr) {
            S20.C c = (S20.C) attribute;
            if (!(c instanceof S20.C.a) && !(c instanceof S20.C.b) && !(c instanceof S20.C.c)) {
                if (c.f()) {
                    map.put(c.type, c.d());
                }
                if (c.i()) {
                    map2.put(c.type, c.d());
                }
                if (c.h()) {
                    map3.put(c.type, c.d());
                }
                if (c.g()) {
                    map4.put(c.type, c.d());
                }
            }
        }
        if (map.size() > 7) {
            this.a.V(true);
        }
        if (map2.size() > 6) {
            this.a.Y(true);
        }
        if (map3.size() > 10) {
            this.a.X(true);
        }
        if (map4.size() > 15) {
            this.a.W(true);
        }
        int[] iArr = {25, 26, 27, 28, 29, 30, 31};
        r(map, map.size() > 7 ? s(iArr) : iArr, 0);
        int[] iArr2 = {26, 27, 28, 29, 30, 31};
        r(map2, this.g.size() > 6 ? s(iArr2) : iArr2, 2);
        int[] iArr3 = {18, 23, 24, 25, 26, 27, 28, 29, 30, 31};
        r(map3, this.h.size() > 10 ? s(iArr3) : iArr3, 1);
        int[] iArr4 = {17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31};
        r(map4, this.i.size() > 15 ? s(iArr4) : iArr4, 3);
    }

    @Override // S20.AbstractC0322e
    public void o(java.io.OutputStream outputStream) throws S20.G, java.io.IOException {
        S20.K.h("Writing attribute definition bands...");
        int size = this.j.size();
        int[] iArr = new int[size];
        int size2 = this.j.size();
        int[] iArr2 = new int[size2];
        int size3 = this.j.size();
        int[] iArr3 = new int[size3];
        for (int i = 0; i < size3; i++) {
            S20.C0319b.a aVar = (S20.C0319b.a) this.j.get(i);
            iArr[i] = aVar.b | ((aVar.a + 1) << 2);
            iArr2[i] = aVar.c.a();
            iArr3[i] = aVar.d.a();
        }
        byte[] bArrE = e("attributeDefinitionHeader", iArr, S20.u.d);
        outputStream.write(bArrE);
        S20.K.h("Wrote " + bArrE.length + " bytes from attributeDefinitionHeader[" + size + "]");
        S20.C0320c c0320c = S20.u.j;
        byte[] bArrE2 = e("attributeDefinitionName", iArr2, c0320c);
        outputStream.write(bArrE2);
        S20.K.h("Wrote " + bArrE2.length + " bytes from attributeDefinitionName[" + size2 + "]");
        byte[] bArrE3 = e("attributeDefinitionLayout", iArr3, c0320c);
        outputStream.write(bArrE3);
        S20.K.h("Wrote " + bArrE3.length + " bytes from attributeDefinitionLayout[" + size3 + "]");
    }

    public final void r(java.util.Map map, int[] iArr, int i) {
        for (java.lang.String str : map.keySet()) {
            S20.C0319b.a aVar = new S20.C0319b.a(iArr[0], i, this.k.G(str), this.k.G((java.lang.String) map.get(str)));
            this.j.add(aVar);
            if (i == 0) {
                this.f.add(aVar);
            } else if (i == 1) {
                this.h.add(aVar);
            } else if (i == 2) {
                this.g.add(aVar);
            } else if (i == 3) {
                this.i.add(aVar);
            }
        }
    }

    public final int[] s(int[] iArr) {
        int i = 32;
        int length = iArr.length + 32;
        int[] iArr2 = new int[length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            iArr2[i2] = iArr[i2];
        }
        for (int length2 = iArr.length; length2 < length; length2++) {
            iArr2[length2] = i;
            i++;
        }
        return iArr2;
    }

    public final void t() {
        boolean zR = this.l.i().R();
        boolean zT = this.l.i().T();
        boolean zS = this.l.i().S();
        if (zR || zT || zS) {
            S20.q qVarG = this.k.G("Synthetic");
            S20.q qVarG2 = this.k.G("");
            if (zR) {
                this.j.add(new S20.C0319b.a(12, 0, qVarG, qVarG2));
            }
            if (zT) {
                this.j.add(new S20.C0319b.a(12, 2, qVarG, qVarG2));
            }
            if (zS) {
                this.j.add(new S20.C0319b.a(12, 1, qVarG, qVarG2));
            }
        }
    }

    public void u() {
        t();
        this.a.E(this.j.size());
    }

    public java.util.List v() {
        return this.f;
    }

    public java.util.List w() {
        return this.i;
    }

    public java.util.List x() {
        return this.h;
    }

    public java.util.List y() {
        return this.g;
    }
}
