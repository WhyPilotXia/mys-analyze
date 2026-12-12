package S20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class z extends S20.AbstractC0322e {
    public final java.util.Set f;
    public final S20.x g;
    public int h;
    public final java.util.Map i;

    public class a implements java.lang.Comparable {
        public S20.C0324g a;
        public int b;
        public S20.C0324g c;
        public S20.q d;

        public a(S20.C0324g c0324g, int i, S20.C0324g c0324g2, S20.q qVar) {
            this.a = c0324g;
            this.b = i;
            this.c = c0324g2;
            this.d = qVar;
        }

        public boolean a() {
            java.lang.String string = this.a.toString();
            return java.lang.Character.isDigit(string.substring(string.lastIndexOf(36) + 1).charAt(0));
        }

        @Override // java.lang.Comparable
        public int compareTo(java.lang.Object obj) {
            return this.a.compareTo(((S20.z.a) obj).a);
        }

        public boolean equals(java.lang.Object obj) {
            if (!(obj instanceof S20.z.a)) {
                return false;
            }
            S20.z.a aVar = (S20.z.a) obj;
            if (!this.a.equals(aVar.a) || this.b != aVar.b) {
                return false;
            }
            S20.C0324g c0324g = this.c;
            if (c0324g != null) {
                if (!c0324g.equals(aVar.c)) {
                    return false;
                }
            } else if (aVar.c != null) {
                return false;
            }
            S20.q qVar = this.d;
            if (qVar != null) {
                if (!qVar.equals(aVar.d)) {
                    return false;
                }
            } else if (aVar.d != null) {
                return false;
            }
            return true;
        }

        public java.lang.String toString() {
            return this.a.toString();
        }
    }

    public z(S20.O o, S20.x xVar, int i) {
        super(i, o);
        this.f = new java.util.TreeSet();
        this.h = 0;
        this.i = new java.util.HashMap();
        this.g = xVar;
    }

    @Override // S20.AbstractC0322e
    public void o(java.io.OutputStream outputStream) throws S20.G, java.io.IOException {
        S20.K.h("Writing internal class bands...");
        int size = this.f.size();
        int[] iArr = new int[size];
        int size2 = this.f.size();
        int[] iArr2 = new int[size2];
        int i = this.h;
        int[] iArr3 = new int[i];
        int[] iArr4 = new int[i];
        java.util.ArrayList arrayList = new java.util.ArrayList(this.f);
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            S20.z.a aVar = (S20.z.a) arrayList.get(i3);
            iArr[i3] = aVar.a.a();
            int i4 = aVar.b;
            iArr2[i3] = i4;
            if ((i4 & 65536) != 0) {
                S20.C0324g c0324g = aVar.c;
                iArr3[i2] = c0324g == null ? 0 : c0324g.a() + 1;
                S20.q qVar = aVar.d;
                iArr4[i2] = qVar == null ? 0 : qVar.a() + 1;
                i2++;
            }
        }
        byte[] bArrE = e("ic_this_class", iArr, S20.u.i);
        outputStream.write(bArrE);
        S20.K.h("Wrote " + bArrE.length + " bytes from ic_this_class[" + size + "]");
        byte[] bArrE2 = e("ic_flags", iArr2, S20.u.j);
        outputStream.write(bArrE2);
        S20.K.h("Wrote " + bArrE2.length + " bytes from ic_flags[" + size2 + "]");
        S20.C0320c c0320c = S20.u.f;
        byte[] bArrE3 = e("ic_outer_class", iArr3, c0320c);
        outputStream.write(bArrE3);
        S20.K.h("Wrote " + bArrE3.length + " bytes from ic_outer_class[" + i + "]");
        byte[] bArrE4 = e("ic_name", iArr4, c0320c);
        outputStream.write(bArrE4);
        S20.K.h("Wrote " + bArrE4.length + " bytes from ic_name[" + i + "]");
    }

    public void r(java.lang.String str, java.lang.String str2, java.lang.String str3, int i) {
        if (str2 == null && str3 == null) {
            S20.z.a aVar = new S20.z.a(this.g.x(str), i, null, null);
            s(w(str), aVar);
            this.f.add(aVar);
        } else if (x(str, str2, str3)) {
            S20.z.a aVar2 = new S20.z.a(this.g.x(str), i, null, null);
            s(str2, aVar2);
            this.f.add(aVar2);
        } else {
            S20.z.a aVar3 = new S20.z.a(this.g.x(str), i | 65536, this.g.x(str2), this.g.G(str3));
            if (this.f.add(aVar3)) {
                this.h++;
                s(str2, aVar3);
            }
        }
    }

    public final void s(java.lang.String str, S20.z.a aVar) {
        java.util.List list = (java.util.List) this.i.get(str);
        if (list == null) {
            java.util.ArrayList arrayList = new java.util.ArrayList();
            this.i.put(str, arrayList);
            arrayList.add(aVar);
        } else {
            java.util.Iterator it = list.iterator();
            while (it.hasNext()) {
                if (aVar.equals((S20.z.a) it.next())) {
                    return;
                }
            }
            list.add(aVar);
        }
    }

    public void t() {
        this.a.Z(this.f.size());
    }

    public S20.z.a u(S20.C0324g c0324g) {
        for (S20.z.a aVar : this.f) {
            if (aVar.a.equals(c0324g)) {
                return aVar;
            }
        }
        return null;
    }

    public java.util.List v(java.lang.String str) {
        return (java.util.List) this.i.get(str);
    }

    public final java.lang.String w(java.lang.String str) {
        return str.substring(0, str.lastIndexOf(36));
    }

    public final boolean x(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(str2);
        sb.append('$');
        sb.append(str3);
        return str.equals(sb.toString()) && str3.indexOf(36) == -1;
    }
}
