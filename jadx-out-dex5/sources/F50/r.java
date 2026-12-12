package F50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class r extends F50.u<F50.q> {
    public static final F50.r a = new F50.r.a();
    public static final F50.r b = new F50.r.b();
    public static final F50.r c = new F50.r.c();
    public static final F50.r d = new F50.r.d();
    public static final F50.r e = new F50.r.e();

    public class a extends F50.r {
        @Override // F50.r
        public int g(byte[] bArr, int i, int i2) {
            int i3 = 5381;
            while (i < i2) {
                i3 = (bArr[i] & v60.C1740a.b) + (i3 << 5) + i3;
                i++;
            }
            return i3;
        }

        @Override // F50.u
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public boolean a(F50.q qVar, int i, F50.q qVar2, int i2) {
            int iE = qVar.b.e(i + 1);
            int iE2 = qVar2.b.e(i2 + 1);
            int iE3 = qVar.b.e(i + 2);
            if (iE3 - iE != qVar2.b.e(i2 + 2) - iE2) {
                return false;
            }
            while (iE < iE3) {
                int i3 = iE + 1;
                int i4 = iE2 + 1;
                if (qVar.a[iE] != qVar2.a[iE2]) {
                    return false;
                }
                iE = i3;
                iE2 = i4;
            }
            return true;
        }
    }

    public class b extends F50.r {
        @Override // F50.r
        public int g(byte[] bArr, int i, int i2) {
            int i3 = 5381;
            while (i < i2) {
                byte b = bArr[i];
                if (!v60.N.a(b)) {
                    i3 = (i3 << 5) + i3 + (b & v60.C1740a.b);
                }
                i++;
            }
            return i3;
        }

        @Override // F50.u
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public boolean a(F50.q qVar, int i, F50.q qVar2, int i2) {
            int iE = qVar.b.e(i + 1);
            int iE2 = qVar2.b.e(i2 + 1);
            int iE3 = qVar.b.e(i + 2);
            int iE4 = qVar2.b.e(i2 + 2);
            int iC = v60.N.c(qVar.a, iE, iE3);
            int iC2 = v60.N.c(qVar2.a, iE2, iE4);
            while (iE < iC && iE2 < iC2) {
                byte b = qVar.a[iE];
                byte b2 = qVar2.a[iE2];
                while (iE < iC - 1 && v60.N.a(b)) {
                    iE++;
                    b = qVar.a[iE];
                }
                while (iE2 < iC2 - 1 && v60.N.a(b2)) {
                    iE2++;
                    b2 = qVar2.a[iE2];
                }
                if (b != b2) {
                    return false;
                }
                iE++;
                iE2++;
            }
            return iE == iC && iE2 == iC2;
        }
    }

    public class c extends F50.r {
        @Override // F50.r
        public int g(byte[] bArr, int i, int i2) {
            int i3 = 5381;
            for (int iB = v60.N.b(bArr, i, i2); iB < i2; iB++) {
                i3 = (bArr[iB] & v60.C1740a.b) + (i3 << 5) + i3;
            }
            return i3;
        }

        @Override // F50.u
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public boolean a(F50.q qVar, int i, F50.q qVar2, int i2) {
            int iE = qVar.b.e(i + 1);
            int iE2 = qVar2.b.e(i2 + 1);
            int iE3 = qVar.b.e(i + 2);
            int iE4 = qVar2.b.e(i2 + 2);
            int iB = v60.N.b(qVar.a, iE, iE3);
            int iB2 = v60.N.b(qVar2.a, iE2, iE4);
            if (iE3 - iB != iE4 - iB2) {
                return false;
            }
            while (iB < iE3) {
                int i3 = iB + 1;
                int i4 = iB2 + 1;
                if (qVar.a[iB] != qVar2.a[iB2]) {
                    return false;
                }
                iB = i3;
                iB2 = i4;
            }
            return true;
        }
    }

    public class d extends F50.r {
        @Override // F50.r
        public int g(byte[] bArr, int i, int i2) {
            int iC = v60.N.c(bArr, i, i2);
            int i3 = 5381;
            while (i < iC) {
                i3 = (bArr[i] & v60.C1740a.b) + (i3 << 5) + i3;
                i++;
            }
            return i3;
        }

        @Override // F50.u
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public boolean a(F50.q qVar, int i, F50.q qVar2, int i2) {
            int iE = qVar.b.e(i + 1);
            int iE2 = qVar2.b.e(i2 + 1);
            int iE3 = qVar.b.e(i + 2);
            int iE4 = qVar2.b.e(i2 + 2);
            int iC = v60.N.c(qVar.a, iE, iE3);
            if (iC - iE != v60.N.c(qVar2.a, iE2, iE4) - iE2) {
                return false;
            }
            while (iE < iC) {
                int i3 = iE + 1;
                int i4 = iE2 + 1;
                if (qVar.a[iE] != qVar2.a[iE2]) {
                    return false;
                }
                iE = i3;
                iE2 = i4;
            }
            return true;
        }
    }

    public class e extends F50.r {
        @Override // F50.r
        public int g(byte[] bArr, int i, int i2) {
            int iC = v60.N.c(bArr, i, i2);
            int i3 = 5381;
            while (i < iC) {
                int iB = i + 1;
                byte b = bArr[i];
                if (v60.N.a(b)) {
                    iB = v60.N.b(bArr, iB, iC);
                    b = 32;
                }
                i3 = (i3 << 5) + i3 + (b & v60.C1740a.b);
                i = iB;
            }
            return i3;
        }

        @Override // F50.u
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public boolean a(F50.q qVar, int i, F50.q qVar2, int i2) {
            int iE = qVar.b.e(i + 1);
            int iE2 = qVar2.b.e(i2 + 1);
            int iE3 = qVar.b.e(i + 2);
            int iE4 = qVar2.b.e(i2 + 2);
            int iC = v60.N.c(qVar.a, iE, iE3);
            int iC2 = v60.N.c(qVar2.a, iE2, iE4);
            while (iE < iC && iE2 < iC2) {
                int i3 = iE + 1;
                byte b = qVar.a[iE];
                int i4 = iE2 + 1;
                byte b2 = qVar2.a[iE2];
                if (v60.N.a(b) && v60.N.a(b2)) {
                    iE = v60.N.b(qVar.a, i3, iC);
                    iE2 = v60.N.b(qVar2.a, i4, iC2);
                } else {
                    if (b != b2) {
                        return false;
                    }
                    iE = i3;
                    iE2 = i4;
                }
            }
            return iE == iC && iE2 == iC2;
        }
    }

    public static int d(v60.B b2, int i, int i2) {
        int iH = b2.h() - 2;
        while (i < iH && b2.e(i + 2) < i2) {
            i++;
        }
        return i;
    }

    public static int e(v60.B b2, int i, int i2) {
        while (i > 0 && i2 <= b2.e(i)) {
            i--;
        }
        return i;
    }

    @Override // F50.u
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public int b(F50.q qVar, int i) {
        return g(qVar.a, qVar.b.e(i + 1), qVar.b.e(i + 2));
    }

    public abstract int g(byte[] bArr, int i, int i2);

    @Override // F50.u
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public F50.g c(F50.q qVar, F50.q qVar2, F50.g gVar) {
        int i = gVar.a;
        if (i == gVar.b || gVar.c == gVar.d) {
            return gVar;
        }
        byte[] bArr = qVar.a;
        byte[] bArr2 = qVar2.a;
        int iE = qVar.b.e(i + 1);
        int iE2 = qVar.b.e(gVar.c + 1);
        int iE3 = qVar.b.e(gVar.b + 1);
        int iE4 = qVar2.b.e(gVar.d + 1);
        if (iE < 0 || iE2 < 0 || iE3 > bArr.length || iE4 > bArr2.length) {
            throw new java.lang.ArrayIndexOutOfBoundsException();
        }
        while (iE < iE3 && iE2 < iE4 && bArr[iE] == bArr2[iE2]) {
            iE++;
            iE2++;
        }
        while (iE < iE3 && iE2 < iE4 && bArr[iE3 - 1] == bArr2[iE4 - 1]) {
            iE3--;
            iE4--;
        }
        gVar.a = d(qVar.b, gVar.a, iE);
        gVar.c = d(qVar2.b, gVar.c, iE2);
        int iE5 = e(qVar.b, gVar.b, iE3);
        gVar.b = iE5;
        boolean z = iE3 < qVar.b.e(iE5 + 1);
        if (z) {
            iE4 += qVar.b.e(gVar.b + 1) - iE3;
        }
        int iE6 = e(qVar2.b, gVar.d, iE4);
        gVar.d = iE6;
        if (!z && iE4 < qVar2.b.e(iE6 + 1)) {
            gVar.b++;
        }
        return super.c(qVar, qVar2, gVar);
    }
}
