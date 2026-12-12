package G50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class i extends G50.a {
    public static final java.util.Comparator<G50.i.c> f = new java.util.Comparator() { // from class: G50.h
        @Override // java.util.Comparator
        public final int compare(java.lang.Object obj, java.lang.Object obj2) {
            return G50.i.r((G50.i.c) obj, (G50.i.c) obj2);
        }
    };
    public final java.util.List<G50.i.c> d;
    public int e;

    public static final class a extends G50.i.c {
        public a(java.lang.String str) {
            super(str);
        }

        @Override // G50.i.c
        public void a(G50.j jVar) {
            throw new java.lang.UnsupportedOperationException(P50.a.d().I7);
        }

        public a(G50.j jVar) {
            super(jVar);
        }
    }

    public i(G50.d dVar, int i) {
        super(dVar, i);
        this.d = new java.util.ArrayList();
    }

    public static boolean p(G50.j jVar, byte[] bArr, int i) {
        byte[] bArr2 = jVar.c;
        return bArr2.length > i && bArr2[i] == 47 && G50.m.p(bArr, bArr2, i);
    }

    public static /* synthetic */ int r(G50.i.c cVar, G50.i.c cVar2) {
        byte[] bArr = cVar.a;
        byte[] bArr2 = cVar2.a;
        return G50.d.g(bArr, bArr.length, bArr2, bArr2.length);
    }

    public static int s(byte[] bArr, int i) {
        do {
            i--;
            if (i <= 0) {
                return 0;
            }
        } while (bArr[i] != 47);
        return i;
    }

    @Override // G50.a
    public boolean b() throws java.io.IOException {
        if (!this.d.isEmpty()) {
            return super.b();
        }
        this.a.O();
        return true;
    }

    @Override // G50.a
    public void e() {
        if (this.d.isEmpty()) {
            return;
        }
        m();
        i();
    }

    @Override // G50.a
    public /* bridge */ /* synthetic */ G50.d f() {
        return super.f();
    }

    public void l(G50.i.c cVar) {
        this.d.add(cVar);
    }

    public final void m() {
        int i;
        java.util.Collections.sort(this.d, f);
        this.e = 0;
        int iR = this.a.r();
        int iC = 0;
        while (this.e < this.d.size()) {
            java.util.List<G50.i.c> list = this.d;
            int i2 = this.e;
            this.e = i2 + 1;
            G50.i.c cVar = list.get(i2);
            G50.d dVar = this.a;
            byte[] bArr = cVar.a;
            int iJ = dVar.j(iC, bArr, bArr.length);
            boolean z = iJ < 0;
            if (iJ < 0) {
                iJ = -(iJ + 1);
            }
            int iMin = java.lang.Math.min(iJ, iR) - iC;
            if (iMin > 0) {
                d(iC, iMin);
            }
            if (cVar instanceof G50.i.a) {
                iC = z ? iJ : this.a.C(iJ);
            } else if (cVar instanceof G50.i.b) {
                G50.d dVar2 = this.a;
                byte[] bArr2 = cVar.a;
                iC = dVar2.D(bArr2, bArr2.length, iJ);
            } else if (z) {
                G50.j jVar = new G50.j(cVar.a);
                cVar.a(jVar);
                if (jVar.q() == 0) {
                    throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().K4, jVar.p()));
                }
                int iN = cVar.b ? n(jVar, iJ) : iJ;
                c(jVar);
                iC = iN;
            } else {
                iC = this.a.C(iJ);
                if (iC > iJ + 1) {
                    G50.j[] jVarArr = new G50.j[iC - iJ];
                    int i3 = 0;
                    while (true) {
                        if (iJ >= iC) {
                            i = i3;
                            break;
                        }
                        G50.j jVarP = this.a.p(iJ);
                        cVar.a(jVarP);
                        if (jVarP.s() == 0) {
                            c(jVarP);
                            i = 0;
                            break;
                        } else {
                            jVarArr[i3] = jVarP;
                            iJ++;
                            i3++;
                        }
                    }
                    for (int i4 = 0; i4 < i; i4++) {
                        c(jVarArr[i4]);
                    }
                } else {
                    G50.j jVarP2 = this.a.p(iJ);
                    cVar.a(jVarP2);
                    c(jVarP2);
                }
            }
        }
        int i5 = iR - iC;
        if (i5 > 0) {
            d(iC, i5);
        }
    }

    public final int n(G50.j jVar, int i) {
        byte[] bArr = jVar.c;
        int length = bArr.length;
        int iS = s(bArr, length);
        while (true) {
            if (iS <= 0) {
                break;
            }
            int iO = o(bArr, iS);
            if (iO < 0) {
                int i2 = -(iO + 1);
                if (i2 < this.c && p(this.b[i2], bArr, iS)) {
                    break;
                }
                iS = s(bArr, iS);
            } else {
                int i3 = this.c - 1;
                this.c = i3;
                G50.j[] jVarArr = this.b;
                java.lang.System.arraycopy(jVarArr, iO + 1, jVarArr, iO, i3 - iO);
                break;
            }
        }
        int iR = this.a.r();
        if (i >= iR) {
            return iR;
        }
        byte[] bArr2 = this.a.p(i).c;
        if (v60.J.a(bArr2, 0, bArr2.length, 0, bArr, 0, length, 16384) < 0) {
            q(new G50.i.b(bArr));
            return i;
        }
        while (i < iR && p(this.a.p(i), bArr, length)) {
            i++;
        }
        return i;
    }

    public final int o(byte[] bArr, int i) {
        int i2 = this.c;
        int i3 = 0;
        while (i3 < i2) {
            int i4 = (i3 + i2) >>> 1;
            int iF = G50.d.f(bArr, i, this.b[i4]);
            if (iF < 0) {
                i2 = i4;
            } else {
                if (iF == 0) {
                    while (i4 > 0 && G50.d.f(bArr, i, this.b[i4 - 1]) == 0) {
                        i4--;
                    }
                    return i4;
                }
                i3 = i4 + 1;
            }
        }
        return -(i3 + 1);
    }

    public final void q(G50.i.b bVar) {
        for (int i = this.e; i < this.d.size(); i++) {
            int iCompare = f.compare(bVar, this.d.get(i));
            if (iCompare < 0) {
                this.d.add(i, bVar);
                return;
            } else {
                if (iCompare == 0) {
                    return;
                }
            }
        }
        this.d.add(bVar);
    }

    public static final class b extends G50.i.c {
        /* JADX WARN: Illegal instructions before constructor call */
        public b(java.lang.String str) {
            if (!str.isEmpty() && str.charAt(str.length() - 1) != '/') {
                str = str + '/';
            }
            super(str);
        }

        public static byte[] c(byte[] bArr) {
            int length = bArr.length;
            if (length <= 0 || bArr[length - 1] == 47) {
                return bArr;
            }
            byte[] bArr2 = new byte[length + 1];
            java.lang.System.arraycopy(bArr, 0, bArr2, 0, length);
            bArr2[length] = 47;
            return bArr2;
        }

        @Override // G50.i.c
        public void a(G50.j jVar) {
            throw new java.lang.UnsupportedOperationException(P50.a.d().I7);
        }

        public b(byte[] bArr) {
            super(c(bArr));
        }
    }

    public static abstract class c {
        public final byte[] a;
        public boolean b = true;

        public c(java.lang.String str) {
            this.a = e60.C0805v.b(str);
        }

        public abstract void a(G50.j jVar);

        public G50.i.c b(boolean z) {
            this.b = z;
            return this;
        }

        public java.lang.String toString() {
            return getClass().getSimpleName() + '[' + G50.j.S(this.a) + ']';
        }

        public c(byte[] bArr) {
            this.a = bArr;
        }

        public c(G50.j jVar) {
            this.a = jVar.c;
        }
    }
}
