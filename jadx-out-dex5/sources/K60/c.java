package k60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c extends k60.f {
    public k60.c.b[] i;

    public class a extends k60.c.b {
        public final /* synthetic */ k60.C1089b g;
        public final /* synthetic */ int h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(k60.C1089b c1089b, int i) {
            super(null);
            this.g = c1089b;
            this.h = i;
        }

        @Override // k60.f.b
        public e60.C0780a a() {
            return this.g.a0(this.h);
        }
    }

    public static abstract class b extends k60.f.b {
        public int e;

        public b() {
        }

        public /* synthetic */ b(k60.c.b bVar) {
            this();
        }
    }

    public c(k60.C1089b c1089b, int i) {
        super(c1089b, i, null);
        this.i = new k60.c.b[c1089b.E()];
        int i2 = 0;
        while (true) {
            k60.c.b[] bVarArr = this.i;
            if (i2 >= bVarArr.length) {
                return;
            }
            bVarArr[i2] = new k60.c.a(c1089b, i2);
            i2++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003c, code lost:
    
        if (r9 != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003e, code lost:
    
        a(r13, r14, r15, r10.length);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0042, code lost:
    
        r1 = r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    @Override // k60.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(java.lang.StringBuilder sb, java.lang.String[] strArr, int[] iArr) {
        byte[] bArr = this.a.n;
        int iX = v60.O.x(bArr, this.b);
        if (this.c <= iX) {
            return;
        }
        a(sb, strArr, iArr, 0);
        while (iX < this.c) {
            int iX2 = v60.O.x(bArr, iX);
            if (iX2 - iX < this.i.length + 1) {
                return;
            }
            byte b2 = bArr[iX];
            if (b2 != 32 && b2 != 43 && b2 != 45) {
                return;
            }
            int i = 0;
            boolean z = false;
            while (true) {
                k60.c.b[] bVarArr = this.i;
                if (i >= bVarArr.length) {
                    break;
                }
                byte b3 = bArr[iX + i];
                if (b3 == 32) {
                    if (z) {
                        a(sb, strArr, iArr, i);
                        z = true;
                    } else {
                        n(strArr, iArr, i);
                    }
                } else if (b3 == 43) {
                    continue;
                } else {
                    if (b3 != 45) {
                        return;
                    }
                    if (z) {
                    }
                }
                i++;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0041, code lost:
    
        if (r9 >= r10.length) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0043, code lost:
    
        r13[r10.length].write(r0, r2, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0049, code lost:
    
        r2 = r1;
     */
    @Override // k60.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(java.io.OutputStream[] outputStreamArr) throws java.io.IOException {
        int iX;
        byte[] bArr = this.a.n;
        int i = this.b;
        int iX2 = v60.O.x(bArr, i);
        if (this.c <= iX2) {
            return;
        }
        outputStreamArr[0].write(bArr, i, iX2 - i);
        while (iX2 < this.c && (iX = (r1 = v60.O.x(bArr, iX2)) - iX2) >= this.i.length + 1) {
            byte b2 = bArr[iX2];
            if (b2 != 32 && b2 != 43 && b2 != 45) {
                return;
            }
            int i2 = 0;
            int i3 = 0;
            while (true) {
                k60.c.b[] bVarArr = this.i;
                if (i2 >= bVarArr.length) {
                    break;
                }
                byte b3 = bArr[iX2 + i2];
                if (b3 == 32) {
                    outputStreamArr[i2].write(bArr, iX2, iX);
                } else if (b3 == 43) {
                    continue;
                } else {
                    if (b3 != 45) {
                        return;
                    }
                    i3++;
                    outputStreamArr[i2].write(bArr, iX2, iX);
                }
                i2++;
            }
        }
    }

    @Override // k60.f
    public k60.f.b j() {
        return q(0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
    
        if (r3 != r5.length) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0040, code lost:
    
        r12.g++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
    
        r6 = r7;
     */
    @Override // k60.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int l(k60.g gVar, int i) {
        byte b2;
        byte[] bArr = this.a.n;
        int iX = v60.O.x(bArr, this.b);
        int i2 = 0;
        for (k60.c.b bVar : this.i) {
            bVar.c = 0;
            bVar.d = 0;
            bVar.e = 0;
        }
        this.g = 0;
        int i3 = iX;
        int i4 = 0;
        loop1: while (i3 < i) {
            int iX2 = v60.O.x(bArr, i3);
            if (iX2 - i3 < this.i.length + 1 || ((b2 = bArr[i3]) != 32 && b2 != 43 && b2 != 45)) {
                break;
            }
            int i5 = 0;
            int i6 = 0;
            while (true) {
                k60.c.b[] bVarArr = this.i;
                if (i5 >= bVarArr.length) {
                    break;
                }
                byte b3 = bArr[i3 + i5];
                if (b3 == 32) {
                    i6++;
                    bVarArr[i5].e++;
                } else if (b3 == 43) {
                    bVarArr[i5].d++;
                    i4++;
                } else {
                    if (b3 != 45) {
                        break loop1;
                    }
                    bVarArr[i5].c++;
                }
                i5++;
            }
        }
        int i7 = i4;
        while (true) {
            k60.c.b[] bVarArr2 = this.i;
            if (i2 >= bVarArr2.length) {
                break;
            }
            k60.c.b bVar2 = bVarArr2[i2];
            int i8 = bVar2.e + bVar2.c;
            int i9 = bVar2.b;
            if (i8 < i9) {
                gVar.c(bArr, this.b, java.text.MessageFormat.format(P50.a.d().sc, java.lang.Integer.valueOf(i9 - i8), java.lang.Integer.valueOf(i2 + 1)));
            }
            i2++;
        }
        int i10 = this.g;
        int i11 = i10 + i7;
        int i12 = this.f;
        if (i11 < i12) {
            gVar.c(bArr, this.b, java.text.MessageFormat.format(P50.a.d().tc, java.lang.Integer.valueOf(i12 - (i10 + i7))));
        }
        return i3;
    }

    @Override // k60.f
    public void m() {
        byte[] bArr = this.a.n;
        v60.H h = new v60.H();
        h.a = v60.O.y(bArr, this.b, ' ');
        for (k60.c.b bVar : this.i) {
            bVar.a = -v60.O.z(bArr, h.a, h);
            int i = h.a;
            if (bArr[i] == 44) {
                bVar.b = v60.O.z(bArr, i + 1, h);
            } else {
                bVar.b = 1;
            }
        }
        this.e = v60.O.z(bArr, h.a + 1, h);
        int i2 = h.a;
        if (bArr[i2] == 44) {
            this.f = v60.O.z(bArr, i2 + 1, h);
        } else {
            this.f = 1;
        }
    }

    @Override // k60.f
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public k60.C1089b f() {
        return (k60.C1089b) super.f();
    }

    public k60.f.b q(int i) {
        return this.i[i];
    }
}
