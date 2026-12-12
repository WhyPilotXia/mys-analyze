package l60;

/* renamed from: l60.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1114c<L extends l60.d> extends m60.G<l60.C1113b<L>> {
    public static final int j = 25;
    public int f;
    public final java.util.TreeSet<java.lang.Integer> g = new java.util.TreeSet<>();
    public final java.util.HashSet<l60.d> h = new java.util.HashSet<>(32);
    public final java.util.HashMap<l60.d, java.lang.Integer> i = new java.util.HashMap<>(32);

    public static void v(java.util.BitSet bitSet, l60.C1113b c1113b) {
        if (c1113b != null) {
            l60.d dVarP1 = c1113b.P1();
            if (dVarP1 != null) {
                bitSet.set(dVarP1.a());
            }
            for (l60.d dVar : c1113b.u) {
                bitSet.set(dVar.a());
            }
            for (l60.d dVar2 : c1113b.w) {
                bitSet.set(dVar2.a());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A(int i, l60.C1113b c1113b, l60.d dVar) {
        for (int i2 = i - 1; i2 >= 0; i2--) {
            l60.C1113b c1113b2 = (l60.C1113b) get(i2);
            if (c1113b2 == c1113b) {
                return;
            }
            if (c1113b2 != null) {
                c1113b2.L1(dVar);
            }
        }
    }

    @Override // m60.G
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public void m(int i, l60.C1113b<L> c1113b) {
        l60.d dVar;
        J(c1113b);
        int iN1 = c1113b.N1();
        if (iN1 == 0) {
            c1113b.x = G();
        } else if (iN1 != 1 || c1113b.y[0].u1() >= 2) {
            int iIntValue = -1;
            l60.d dVar2 = null;
            l60.C1113b c1113b2 = null;
            for (int i2 = 0; i2 < iN1; i2++) {
                l60.C1113b c1113b3 = c1113b.y[i2];
                if (c1113b3.t1(0) == c1113b) {
                    java.lang.Integer num = this.i.get(c1113b3.x);
                    if (num.intValue() > iIntValue) {
                        dVar2 = c1113b3.x;
                        iIntValue = num.intValue();
                        c1113b2 = c1113b3;
                    }
                }
            }
            if (dVar2 != null) {
                c1113b.x = dVar2;
                this.i.put(dVar2, java.lang.Integer.valueOf(iIntValue + 1));
                E(i, c1113b, c1113b2);
            } else {
                c1113b.x = G();
                E(i, c1113b, null);
            }
            for (int i3 = 0; i3 < iN1; i3++) {
                l60.C1113b c1113b4 = c1113b.y[i3];
                l60.d dVar3 = ((l60.C1113b) c1113b4.t1(0)).x;
                if (dVar3 != null && dVar3 != (dVar = c1113b4.x)) {
                    w(dVar);
                }
            }
        } else {
            l60.d dVar4 = c1113b.y[0].x;
            c1113b.x = dVar4;
            java.lang.Integer num2 = this.i.get(dVar4);
            this.i.put(c1113b.x, num2 != null ? java.lang.Integer.valueOf(num2.intValue() + 1) : 0);
        }
        y(c1113b);
        if (c1113b.u1() == 0) {
            w(c1113b.x);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void C(l60.C1113b<L> c1113b, java.util.Collection<L> collection) {
        for (l60.d dVar : c1113b.v) {
            collection.add(dVar);
        }
    }

    public final int D(java.util.BitSet bitSet) {
        if (this.g.isEmpty()) {
            int i = this.f;
            this.f = i + 1;
            return i;
        }
        if (bitSet == null) {
            java.lang.Integer numFirst = this.g.first();
            this.g.remove(numFirst);
            return numFirst.intValue();
        }
        java.util.Iterator<java.lang.Integer> it = this.g.iterator();
        while (it.hasNext()) {
            java.lang.Integer next = it.next();
            if (!bitSet.get(next.intValue())) {
                this.g.remove(next);
                return next.intValue();
            }
        }
        int i2 = this.f;
        this.f = i2 + 1;
        return i2;
    }

    public final void E(int i, l60.C1113b c1113b, l60.C1113b c1113b2) {
        for (l60.C1113b c1113b3 : c1113b.y) {
            if (c1113b3 != c1113b2) {
                if (c1113b3.t1(0) != c1113b) {
                    c1113b3.K1(F(i, c1113b, c1113b2, c1113b3, c1113b.x));
                } else {
                    c1113b.I1(c1113b3.x);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final l60.d F(int i, l60.C1113b c1113b, l60.C1113b c1113b2, l60.C1113b c1113b3, l60.d dVar) {
        java.util.BitSet bitSet = new java.util.BitSet();
        int i2 = i - 1;
        int i3 = i2;
        while (true) {
            if (i3 < 0) {
                i3 = i;
                break;
            }
            l60.C1113b c1113b4 = (l60.C1113b) get(i3);
            if (c1113b4 == c1113b3) {
                break;
            }
            v(bitSet, c1113b4);
            i3--;
        }
        if (bitSet.get(dVar.a())) {
            if (c1113b2 != null) {
                while (i2 > i3) {
                    if (((l60.C1113b) get(i2)) == c1113b2) {
                        dVar = H(bitSet);
                        c1113b.I1(dVar);
                        w(dVar);
                        break;
                    }
                    i2--;
                }
                int iD = D(bitSet);
                this.g.add(java.lang.Integer.valueOf(dVar.a()));
                dVar.a = iD;
            } else {
                int iD2 = D(bitSet);
                this.g.add(java.lang.Integer.valueOf(dVar.a()));
                dVar.a = iD2;
            }
        }
        A(i, c1113b3, dVar);
        return dVar;
    }

    public final l60.d G() {
        return H(null);
    }

    public final l60.d H(java.util.BitSet bitSet) {
        l60.d dVarZ = z();
        dVarZ.a = D(bitSet);
        this.h.add(dVarZ);
        this.i.put(dVarZ, 1);
        return dVarZ;
    }

    public void I(L l) {
    }

    public final void J(l60.C1113b<L> c1113b) {
        int iU1 = c1113b.u1();
        for (int i = 0; i < iU1; i++) {
            ((l60.C1113b) c1113b.t1(i)).H1(c1113b);
        }
    }

    @Override // m60.G, m60.K, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        super.clear();
        this.f = 0;
        this.g.clear();
        this.h.clear();
        this.i.clear();
    }

    @Override // m60.G
    public void u(m60.O o) {
        if (!(o instanceof l60.e)) {
            throw new java.lang.ClassCastException(java.text.MessageFormat.format(P50.a.d().n1, l60.e.class.getName()));
        }
        super.u(o);
    }

    public final void w(l60.d dVar) {
        if (this.h.remove(dVar)) {
            I(dVar);
            this.i.remove(dVar);
            this.g.add(java.lang.Integer.valueOf(dVar.a()));
        }
    }

    public final void y(l60.C1113b c1113b) {
        java.util.Iterator<l60.d> it = this.h.iterator();
        while (it.hasNext()) {
            l60.d next = it.next();
            if (next != c1113b.x) {
                c1113b.L1(next);
            }
        }
    }

    public L z() {
        return (L) new l60.d();
    }
}
