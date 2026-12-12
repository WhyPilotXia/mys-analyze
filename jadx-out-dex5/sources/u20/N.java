package U20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class N extends U20.AbstractC0361d {
    public final java.util.List f;
    public final java.util.List g;
    public U20.z h;
    public final int i;

    public static class b extends U20.N.e {
        public final int b;

        public b(int i) {
            super();
            this.b = i;
        }
    }

    public static class c extends U20.N.e {
        public final int b;

        public c(int i) {
            super();
            this.b = i;
        }
    }

    public static class d extends U20.N.e {
        public final int b;
        public int c;

        public d(int i) {
            super();
            this.b = i;
        }

        public void d(int i) {
            this.c = i;
        }
    }

    public static abstract class e {
        public int a;

        public e() {
        }

        public void a(int i) {
            this.a = i;
        }
    }

    public N(U20.v vVar, int i) {
        super(vVar);
        this.f = new java.util.ArrayList();
        this.g = new java.util.ArrayList();
        this.i = i;
    }

    @Override // U20.AbstractC0360c, U20.B
    public U20.B[] b() {
        int i = 1;
        int i2 = 1;
        for (int i3 = 0; i3 < this.g.size(); i3++) {
            if (this.g.get(i3) instanceof U20.B) {
                i2++;
            }
        }
        U20.B[] bArr = new U20.B[i2];
        bArr[0] = f();
        for (int i4 = 0; i4 < this.g.size(); i4++) {
            java.lang.Object obj = this.g.get(i4);
            if (obj instanceof U20.B) {
                bArr[i] = (U20.B) obj;
                i++;
            }
        }
        return bArr;
    }

    @Override // U20.AbstractC0360c, U20.B
    public void d(U20.z zVar) {
        super.d(zVar);
        for (int i = 0; i < this.g.size(); i++) {
            java.lang.Object obj = this.g.get(i);
            if (obj instanceof U20.B) {
                ((U20.B) obj).d(zVar);
            }
        }
        this.h = zVar;
    }

    @Override // U20.AbstractC0361d, U20.AbstractC0360c
    public int g() {
        int iIntValue = 0;
        for (int i = 0; i < this.f.size(); i++) {
            iIntValue += ((java.lang.Integer) this.f.get(i)).intValue();
        }
        return iIntValue;
    }

    @Override // U20.AbstractC0361d, U20.AbstractC0360c
    public void k(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
        long jLongValue;
        int i;
        for (int i2 = 0; i2 < this.f.size(); i2++) {
            int iIntValue = ((java.lang.Integer) this.f.get(i2)).intValue();
            java.lang.Object obj = this.g.get(i2);
            if (obj instanceof java.lang.Long) {
                jLongValue = ((java.lang.Long) obj).longValue();
            } else {
                if (obj instanceof U20.B) {
                    i = this.h.i((U20.B) obj);
                } else if (obj instanceof U20.N.e) {
                    i = ((U20.N.e) obj).a;
                } else {
                    jLongValue = 0;
                }
                jLongValue = i;
            }
            if (iIntValue == 1) {
                dataOutputStream.writeByte((int) jLongValue);
            } else if (iIntValue == 2) {
                dataOutputStream.writeShort((int) jLongValue);
            } else if (iIntValue == 4) {
                dataOutputStream.writeInt((int) jLongValue);
            } else if (iIntValue == 8) {
                dataOutputStream.writeLong(jLongValue);
            }
        }
    }

    @Override // U20.AbstractC0361d
    public int[] l() {
        return null;
    }

    @Override // U20.AbstractC0361d
    public void m(java.util.List list) {
        if (this.e) {
            return;
        }
        java.lang.Object obj = null;
        for (java.lang.Object obj2 : this.g) {
            if (obj2 instanceof U20.N.b) {
                U20.N.b bVar = (U20.N.b) obj2;
                bVar.a(((java.lang.Integer) list.get(bVar.b)).intValue());
            } else if (obj2 instanceof U20.N.d) {
                U20.N.d dVar = (U20.N.d) obj2;
                if (obj instanceof U20.N.b) {
                    int i = ((U20.N.b) obj).b + dVar.b;
                    dVar.d(i);
                    dVar.a(((java.lang.Integer) list.get(i)).intValue());
                } else if (obj instanceof U20.N.d) {
                    int i2 = ((U20.N.d) obj).c + dVar.b;
                    dVar.d(i2);
                    dVar.a(((java.lang.Integer) list.get(i2)).intValue());
                } else {
                    dVar.a(((java.lang.Integer) list.get(dVar.b)).intValue());
                }
            } else if (obj2 instanceof U20.N.c) {
                U20.N.c cVar = (U20.N.c) obj2;
                U20.N.b bVar2 = (U20.N.b) obj;
                cVar.a(((java.lang.Integer) list.get(bVar2.b + cVar.b)).intValue() - bVar2.a);
            }
            obj = obj2;
        }
        this.e = true;
    }

    public void n(int i, int i2) {
        this.f.add(java.lang.Integer.valueOf(i));
        this.g.add(new U20.N.b(i2));
    }

    public void o(int i, int i2) {
        this.f.add(java.lang.Integer.valueOf(i));
        this.g.add(new U20.N.c(i2));
    }

    public void p(int i, int i2) {
        this.f.add(java.lang.Integer.valueOf(i));
        this.g.add(new U20.N.d(i2));
    }

    public void q(int i, long j) {
        this.f.add(java.lang.Integer.valueOf(i));
        this.g.add(java.lang.Long.valueOf(j));
    }

    public void r(int i, java.lang.Object obj) {
        this.f.add(java.lang.Integer.valueOf(i));
        this.g.add(obj);
    }

    public int s() {
        return this.i;
    }

    @Override // U20.AbstractC0361d, U20.B
    public java.lang.String toString() {
        return this.c.k();
    }
}
