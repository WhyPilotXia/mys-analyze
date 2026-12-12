package k60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f {
    public final k60.d a;
    public final int b;
    public int c;
    public final k60.f.b d;
    public int e;
    public int f;
    public int g;
    public F50.h h;

    public class a extends k60.f.b {
        public final /* synthetic */ k60.d e;

        public a(k60.d dVar) {
            this.e = dVar;
        }

        @Override // k60.f.b
        public e60.C0780a a() {
            return this.e.l();
        }
    }

    public static abstract class b {
        public int a;
        public int b;
        public int c;
        public int d;

        public abstract e60.C0780a a();

        public int b() {
            return this.b;
        }

        public int c() {
            return this.d;
        }

        public int d() {
            return this.c;
        }

        public int e() {
            return this.a;
        }
    }

    public f(k60.d dVar, int i) {
        this(dVar, i, new k60.f.a(dVar));
    }

    public void a(java.lang.StringBuilder sb, java.lang.String[] strArr, int[] iArr, int i) {
        java.lang.String str = strArr[i];
        int i2 = iArr[i];
        int iIndexOf = str.indexOf(10, i2);
        int length = iIndexOf < 0 ? str.length() : iIndexOf + 1;
        sb.append((java.lang.CharSequence) str, i2, length);
        iArr[i] = length;
    }

    public void b(java.lang.StringBuilder sb, java.lang.String[] strArr, int[] iArr) {
        byte[] bArr = this.a.n;
        int iX = v60.O.x(bArr, this.b);
        if (this.c <= iX) {
            return;
        }
        a(sb, strArr, iArr, 0);
        while (iX < this.c) {
            int iX2 = v60.O.x(bArr, iX);
            byte b2 = bArr[iX];
            if (b2 == 10 || b2 == 32) {
                a(sb, strArr, iArr, 0);
                n(strArr, iArr, 1);
            } else if (b2 == 43) {
                a(sb, strArr, iArr, 1);
            } else if (b2 != 45) {
                if (b2 != 92) {
                    return;
                }
                a(sb, strArr, iArr, 0);
                n(strArr, iArr, 1);
            } else {
                a(sb, strArr, iArr, 0);
            }
            iX = iX2;
        }
    }

    public void c(java.io.OutputStream[] outputStreamArr) throws java.io.IOException {
        byte[] bArr = this.a.n;
        int i = this.b;
        int iX = v60.O.x(bArr, i);
        if (this.c <= iX) {
            return;
        }
        outputStreamArr[0].write(bArr, i, iX - i);
        while (iX < this.c) {
            int iX2 = v60.O.x(bArr, iX);
            byte b2 = bArr[iX];
            if (b2 == 10 || b2 == 32) {
                int i2 = iX2 - iX;
                outputStreamArr[0].write(bArr, iX, i2);
                outputStreamArr[1].write(bArr, iX, i2);
            } else if (b2 == 43) {
                outputStreamArr[1].write(bArr, iX, iX2 - iX);
            } else if (b2 != 45) {
                if (b2 != 92) {
                    return;
                }
                int i22 = iX2 - iX;
                outputStreamArr[0].write(bArr, iX, i22);
                outputStreamArr[1].write(bArr, iX, i22);
            } else {
                outputStreamArr[0].write(bArr, iX, iX2 - iX);
            }
            iX = iX2;
        }
    }

    public byte[] d() {
        return this.a.n;
    }

    public int e() {
        return this.c;
    }

    public k60.d f() {
        return this.a;
    }

    public int g() {
        return this.g;
    }

    public int h() {
        return this.f;
    }

    public int i() {
        return this.e;
    }

    public k60.f.b j() {
        return this.d;
    }

    public int k() {
        return this.b;
    }

    public int l(k60.g gVar, int i) {
        byte[] bArr = this.a.n;
        int iX = v60.O.x(bArr, this.b);
        k60.f.b bVar = this.d;
        bVar.c = 0;
        bVar.d = 0;
        int i2 = iX;
        while (iX < i) {
            byte b2 = bArr[iX];
            if (b2 == 10 || b2 == 32) {
                this.g++;
            } else if (b2 == 43) {
                this.d.d++;
            } else if (b2 == 45) {
                this.d.c++;
            } else if (b2 != 92) {
                break;
            }
            i2 = iX;
            iX = v60.O.x(bArr, iX);
        }
        if (i2 < i) {
            int i3 = this.g;
            k60.f.b bVar2 = this.d;
            if ((bVar2.c + i3) - 1 == bVar2.b && i3 + bVar2.d == this.f && v60.O.v(bArr, i2, k60.g.i) >= 0) {
                k60.f.b bVar3 = this.d;
                bVar3.c--;
                return i2;
            }
        }
        int i4 = this.g;
        k60.f.b bVar4 = this.d;
        int i5 = bVar4.c;
        int i6 = i4 + i5;
        int i7 = bVar4.b;
        if (i6 < i7) {
            gVar.c(bArr, this.b, java.text.MessageFormat.format(P50.a.d().uc, java.lang.Integer.valueOf(i7 - (i4 + i5))));
        } else {
            int i8 = bVar4.d;
            int i9 = i4 + i8;
            int i10 = this.f;
            if (i9 < i10) {
                gVar.c(bArr, this.b, java.text.MessageFormat.format(P50.a.d().tc, java.lang.Integer.valueOf(i10 - (i4 + i8))));
            } else if (i5 + i4 > i7 || i4 + i8 > i10) {
                gVar.q(bArr, this.b, java.text.MessageFormat.format(P50.a.d().c5, java.lang.String.valueOf(i7) + ":" + this.f, java.lang.String.valueOf(this.g + this.d.c) + ":" + (this.g + this.d.d)));
            }
        }
        return iX;
    }

    public void m() {
        byte[] bArr = this.a.n;
        v60.H h = new v60.H();
        int iY = v60.O.y(bArr, this.b, ' ');
        h.a = iY;
        this.d.a = -v60.O.z(bArr, iY, h);
        int i = h.a;
        if (bArr[i] == 44) {
            this.d.b = v60.O.z(bArr, i + 1, h);
        } else {
            this.d.b = 1;
        }
        this.e = v60.O.z(bArr, h.a + 1, h);
        int i2 = h.a;
        if (bArr[i2] == 44) {
            this.f = v60.O.z(bArr, i2 + 1, h);
        } else {
            this.f = 1;
        }
    }

    public void n(java.lang.String[] strArr, int[] iArr, int i) {
        java.lang.String str = strArr[i];
        int iIndexOf = str.indexOf(10, iArr[i]);
        iArr[i] = iIndexOf < 0 ? str.length() : iIndexOf + 1;
    }

    public F50.h o() {
        if (this.h == null) {
            this.h = new F50.h();
            byte[] bArr = this.a.n;
            int i = this.d.a;
            int i2 = this.e;
            F50.g gVar = null;
            for (int iX = v60.O.x(bArr, this.b); iX < this.c; iX = v60.O.x(bArr, iX)) {
                byte b2 = bArr[iX];
                if (b2 != 10 && b2 != 32) {
                    if (b2 != 43) {
                        if (b2 != 45) {
                            if (b2 != 92) {
                                break;
                            }
                        } else {
                            if (gVar == null) {
                                gVar = new F50.g(i - 1, i2 - 1);
                                this.h.add(gVar);
                            }
                            i++;
                            gVar.c();
                        }
                    } else {
                        if (gVar == null) {
                            gVar = new F50.g(i - 1, i2 - 1);
                            this.h.add(gVar);
                        }
                        i2++;
                        gVar.d();
                    }
                } else {
                    i++;
                    i2++;
                    gVar = null;
                }
            }
        }
        return this.h;
    }

    public java.lang.String toString() {
        return "HunkHeader[" + j().e() + v40.C1658g.c + j().b() + "->" + i() + v40.C1658g.c + h() + ']';
    }

    public f(k60.d dVar, int i, k60.f.b bVar) {
        this.a = dVar;
        this.b = i;
        this.d = bVar;
    }

    public f(k60.d dVar, F50.h hVar) {
        this(dVar, dVar.n.length);
        this.h = hVar;
        this.c = this.b;
        this.g = 0;
        if (hVar.isEmpty()) {
            this.e = 0;
            this.f = 0;
        } else {
            this.e = hVar.get(0).f();
            this.f = hVar.get(hVar.size() - 1).h() - this.e;
        }
    }
}
