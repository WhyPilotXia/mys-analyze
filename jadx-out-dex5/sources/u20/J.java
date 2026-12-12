package U20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class J extends U20.AbstractC0360c {
    public static U20.v g;
    public final java.util.List e;
    public final java.util.List f;

    public static class a {
        public U20.C0363f a;
        public U20.C0363f b;
        public U20.v c;
        public int d = -1;
        public int e = -1;
        public int f = -1;
        public int g;

        public a(U20.C0363f c0363f, U20.C0363f c0363f2, U20.v vVar, int i) {
            this.a = c0363f;
            this.b = c0363f2;
            this.c = vVar;
            this.g = i;
        }

        public void a(U20.z zVar) {
            U20.C0363f c0363f = this.a;
            if (c0363f != null) {
                c0363f.d(zVar);
                this.d = zVar.i(this.a);
            } else {
                this.d = 0;
            }
            U20.v vVar = this.c;
            if (vVar != null) {
                vVar.d(zVar);
                this.f = zVar.i(this.c);
            } else {
                this.f = 0;
            }
            U20.C0363f c0363f2 = this.b;
            if (c0363f2 == null) {
                this.e = 0;
            } else {
                c0363f2.d(zVar);
                this.e = zVar.i(this.b);
            }
        }

        public void b(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
            dataOutputStream.writeShort(this.d);
            dataOutputStream.writeShort(this.e);
            dataOutputStream.writeShort(this.f);
            dataOutputStream.writeShort(this.g);
        }
    }

    public J(java.lang.String str) {
        super(g);
        this.e = new java.util.ArrayList();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.f = arrayList;
        arrayList.add(f());
    }

    public static void n(U20.v vVar) {
        g = vVar;
    }

    @Override // U20.AbstractC0360c, U20.B
    public void a(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
        super.a(dataOutputStream);
    }

    @Override // U20.AbstractC0360c, U20.B
    public U20.B[] b() {
        int size = this.f.size();
        U20.B[] bArr = new U20.B[size];
        for (int i = 0; i < size; i++) {
            bArr[i] = (U20.B) this.f.get(i);
        }
        return bArr;
    }

    @Override // U20.AbstractC0360c, U20.B
    public void d(U20.z zVar) {
        super.d(zVar);
        for (int i = 0; i < this.e.size(); i++) {
            ((U20.J.a) this.e.get(i)).a(zVar);
        }
    }

    @Override // U20.AbstractC0360c, U20.B
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj) || getClass() != obj.getClass()) {
            return false;
        }
        U20.J j = (U20.J) obj;
        if (f() == null) {
            if (j.f() != null) {
                return false;
            }
        } else if (!f().equals(j.f())) {
            return false;
        }
        return true;
    }

    @Override // U20.AbstractC0360c
    public int g() {
        return (this.e.size() * 8) + 2;
    }

    @Override // U20.AbstractC0360c, U20.B
    public int hashCode() {
        return (super.hashCode() * 31) + (f() == null ? 0 : f().hashCode());
    }

    @Override // U20.AbstractC0360c
    public void k(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
        dataOutputStream.writeShort(this.e.size());
        for (int i = 0; i < this.e.size(); i++) {
            ((U20.J.a) this.e.get(i)).b(dataOutputStream);
        }
    }

    public void l(U20.C0363f c0363f, U20.C0363f c0363f2, U20.v vVar, int i) {
        if (c0363f != null) {
            this.f.add(c0363f);
        }
        if (c0363f2 != null) {
            this.f.add(c0363f2);
        }
        if (vVar != null) {
            this.f.add(vVar);
        }
        m(new U20.J.a(c0363f, c0363f2, vVar, i));
    }

    public final void m(U20.J.a aVar) {
        this.e.add(aVar);
    }

    @Override // U20.B
    public java.lang.String toString() {
        return "InnerClasses: " + f();
    }
}
