package U20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class z {
    public java.util.Map d;
    public boolean g;
    public java.util.HashSet a = new java.util.HashSet();
    public java.util.HashSet b = new java.util.HashSet();
    public final java.util.HashSet c = new java.util.HashSet();
    public final java.util.List e = new java.util.ArrayList(500);
    public final java.util.List f = new java.util.ArrayList(500);

    public static /* synthetic */ int k(java.lang.Object obj, java.lang.Object obj2) {
        return ((U20.D) obj).f() - ((U20.D) obj2).f();
    }

    public static /* synthetic */ int l(java.lang.Object obj, java.lang.Object obj2) {
        return ((U20.v) obj).k().compareTo(((U20.v) obj2).k());
    }

    public static /* synthetic */ int m(java.lang.Object obj, java.lang.Object obj2) {
        return ((U20.C0363f) obj).j().compareTo(((U20.C0363f) obj2).j());
    }

    public U20.B d(U20.B b) {
        if (b instanceof U20.C0362e) {
            return null;
        }
        if (b instanceof U20.D) {
            if (this.a.add(b)) {
                this.f.add(b);
            }
        } else if (this.b.add(b)) {
            this.e.add(b);
        }
        return b;
    }

    public void e() {
        java.util.ArrayList arrayList = new java.util.ArrayList(512);
        java.util.ArrayList arrayList2 = new java.util.ArrayList(512);
        arrayList.addAll(this.f);
        arrayList.addAll(this.e);
        boolean z = true;
        while (true) {
            if (!z && arrayList.size() <= 0) {
                return;
            }
            arrayList2.clear();
            int size = this.f.size();
            int size2 = this.e.size();
            for (int i = 0; i < arrayList.size(); i++) {
                U20.B b = (U20.B) arrayList.get(i);
                U20.B[] bArrB = b.b();
                arrayList2.addAll(java.util.Arrays.asList(bArrB));
                if ((b instanceof U20.C0362e) && ((U20.C0362e) b).s()) {
                    this.c.addAll(java.util.Arrays.asList(bArrB));
                }
                d(b);
            }
            z = (this.f.size() == size && this.e.size() == size2) ? false : true;
            arrayList.clear();
            arrayList.addAll(arrayList2);
        }
    }

    public U20.B f(U20.B b) {
        d(b);
        for (U20.B b2 : b.b()) {
            f(b2);
        }
        return b;
    }

    public java.util.List g() {
        return java.util.Collections.unmodifiableList(this.f);
    }

    public U20.B h(int i) {
        if (this.g) {
            return (U20.B) this.f.get(i - 1);
        }
        throw new java.lang.IllegalStateException("Constant pool is not yet resolved; this does not make any sense");
    }

    public int i(U20.B b) {
        if (!this.g) {
            throw new java.lang.IllegalStateException("Constant pool is not yet resolved; this does not make any sense");
        }
        java.util.Map map = this.d;
        if (map == null) {
            throw new java.lang.IllegalStateException("Index cache is not initialized!");
        }
        java.lang.Integer num = (java.lang.Integer) map.get(b);
        if (num != null) {
            return num.intValue() + 1;
        }
        return -1;
    }

    public final void j() {
        java.util.TreeSet treeSet = new java.util.TreeSet(new java.util.Comparator() { // from class: U20.w
            @Override // java.util.Comparator
            public final int compare(java.lang.Object obj, java.lang.Object obj2) {
                return U20.z.k(obj, obj2);
            }
        });
        java.util.TreeSet treeSet2 = new java.util.TreeSet(new java.util.Comparator() { // from class: U20.x
            @Override // java.util.Comparator
            public final int compare(java.lang.Object obj, java.lang.Object obj2) {
                return U20.z.l(obj, obj2);
            }
        });
        java.util.TreeSet treeSet3 = new java.util.TreeSet(new java.util.Comparator() { // from class: U20.y
            @Override // java.util.Comparator
            public final int compare(java.lang.Object obj, java.lang.Object obj2) {
                return U20.z.m(obj, obj2);
            }
        });
        for (int i = 0; i < this.f.size(); i++) {
            U20.D d = (U20.D) this.f.get(i);
            if (d.f() != -1) {
                treeSet.add(d);
            } else if (d instanceof U20.v) {
                treeSet2.add(d);
            } else {
                if (!(d instanceof U20.C0363f)) {
                    throw new java.lang.Error("error");
                }
                treeSet3.add(d);
            }
        }
        this.f.clear();
        this.f.addAll(treeSet);
        this.f.addAll(treeSet2);
        this.f.addAll(treeSet3);
    }

    public void n(T20.q qVar) {
        j();
        p();
        this.g = true;
        for (int i = 0; i < this.f.size(); i++) {
            ((U20.B) this.f.get(i)).d(this);
        }
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            ((U20.B) this.e.get(i2)).d(this);
        }
    }

    public int o() {
        return this.f.size();
    }

    public void p() {
        java.util.ArrayList arrayList = new java.util.ArrayList(this.f.size());
        java.util.ArrayList arrayList2 = new java.util.ArrayList(this.f.size());
        for (int i = 0; i < this.f.size(); i++) {
            U20.B b = (U20.B) this.f.get(i);
            if (this.c.contains(b)) {
                arrayList.add(b);
            } else {
                arrayList2.add(b);
            }
        }
        this.d = new java.util.HashMap(this.f.size());
        this.f.clear();
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            U20.B b2 = (U20.B) arrayList.get(i3);
            this.d.put(b2, java.lang.Integer.valueOf(i2));
            if ((b2 instanceof U20.C0372o) || (b2 instanceof U20.C0366i)) {
                this.f.add(b2);
                this.f.add(b2);
                i2 += 2;
            } else {
                this.f.add(b2);
                i2++;
            }
        }
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            U20.B b3 = (U20.B) arrayList2.get(i4);
            this.d.put(b3, java.lang.Integer.valueOf(i2));
            if ((b3 instanceof U20.C0372o) || (b3 instanceof U20.C0366i)) {
                this.f.add(b3);
                this.f.add(b3);
                i2 += 2;
            } else {
                this.f.add(b3);
                i2++;
            }
        }
    }
}
