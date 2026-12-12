package k30;

/* renamed from: k30.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1075c extends Z20.g<k30.C1076d> implements b30.p {
    public static final java.util.logging.Logger d = java.util.logging.Logger.getLogger(k30.C1075c.class.getName());
    public static final java.lang.String e;
    public static final java.lang.String[] f;

    /* renamed from: k30.c$a */
    public class a implements k30.C1078f.b {
        public final /* synthetic */ int[] a;
        public final /* synthetic */ java.util.List b;
        public final /* synthetic */ int[] c;
        public final /* synthetic */ boolean d;

        public a(int[] iArr, java.util.List list, int[] iArr2, boolean z) {
            this.a = iArr;
            this.b = list;
            this.c = iArr2;
            this.d = z;
        }

        @Override // k30.C1078f.b
        public boolean a() {
            return false;
        }

        @Override // k30.C1078f.b
        public boolean c(int i, byte[] bArr, int i2, byte[] bArr2, byte[] bArr3) throws Z20.h, java.io.IOException {
            if (i == 65497) {
                return false;
            }
            if (!k30.C1075c.this.o1(i, this.a)) {
                return true;
            }
            switch (i) {
                case 65504:
                    this.b.add(new o30.C1226i(i, bArr3));
                    break;
                case k30.C1073a.k /* 65506 */:
                    this.b.add(new o30.C1220c(i, bArr3));
                    break;
                case k30.C1073a.l /* 65517 */:
                    this.b.add(new o30.C1218a(i, bArr3));
                    break;
                case k30.C1073a.m /* 65518 */:
                    this.b.add(new o30.C1219b(i, bArr3));
                    break;
                default:
                    if (java.util.Arrays.binarySearch(this.c, i) < 0) {
                        if (i != 65499) {
                            if (i >= 65505 && i <= 65519) {
                                this.b.add(new o30.C1230m(i, bArr3));
                                break;
                            } else if (i == 65534) {
                                this.b.add(new o30.C1222e(i, bArr3));
                                break;
                            }
                        } else {
                            this.b.add(new o30.C1224g(i, bArr3));
                            break;
                        }
                    } else {
                        this.b.add(new o30.C1228k(i, bArr3));
                        break;
                    }
                    break;
            }
            return !this.d;
        }

        @Override // k30.C1078f.b
        public void d(int i, byte[] bArr, byte[] bArr2) {
        }
    }

    /* renamed from: k30.c$b */
    public class b implements k30.C1078f.b {
        public final /* synthetic */ boolean[] a;

        public b(boolean[] zArr) {
            this.a = zArr;
        }

        @Override // k30.C1078f.b
        public boolean a() {
            return false;
        }

        @Override // k30.C1078f.b
        public boolean c(int i, byte[] bArr, int i2, byte[] bArr2, byte[] bArr3) {
            if (i == 65497) {
                return false;
            }
            if (i != 65505 || !b30.C0522d.A(bArr3, k30.C1073a.d)) {
                return true;
            }
            this.a[0] = true;
            return false;
        }

        @Override // k30.C1078f.b
        public void d(int i, byte[] bArr, byte[] bArr2) {
        }
    }

    /* renamed from: k30.c$c, reason: collision with other inner class name */
    public class C0139c implements k30.C1078f.b {
        public final /* synthetic */ boolean[] a;

        public C0139c(boolean[] zArr) {
            this.a = zArr;
        }

        @Override // k30.C1078f.b
        public boolean a() {
            return false;
        }

        @Override // k30.C1078f.b
        public boolean c(int i, byte[] bArr, int i2, byte[] bArr2, byte[] bArr3) {
            if (i == 65497) {
                return false;
            }
            if (i != 65517 || !new n30.C1177d().q(bArr3)) {
                return true;
            }
            this.a[0] = true;
            return false;
        }

        @Override // k30.C1078f.b
        public void d(int i, byte[] bArr, byte[] bArr2) {
        }
    }

    /* renamed from: k30.c$d */
    public class d implements k30.C1078f.b {
        public final /* synthetic */ boolean[] a;

        public d(boolean[] zArr) {
            this.a = zArr;
        }

        @Override // k30.C1078f.b
        public boolean a() {
            return false;
        }

        @Override // k30.C1078f.b
        public boolean c(int i, byte[] bArr, int i2, byte[] bArr2, byte[] bArr3) {
            if (i == 65497) {
                return false;
            }
            if (i != 65505 || !new p30.C1422e().o(bArr3)) {
                return true;
            }
            this.a[0] = true;
            return false;
        }

        @Override // k30.C1078f.b
        public void d(int i, byte[] bArr, byte[] bArr2) {
        }
    }

    /* renamed from: k30.c$e */
    public class e implements k30.C1078f.b {
        public final /* synthetic */ java.util.List a;

        public e(java.util.List list) {
            this.a = list;
        }

        @Override // k30.C1078f.b
        public boolean a() {
            return false;
        }

        @Override // k30.C1078f.b
        public boolean c(int i, byte[] bArr, int i2, byte[] bArr2, byte[] bArr3) throws Z20.h {
            if (i == 65497) {
                return false;
            }
            if (i != 65505 || !new p30.C1422e().o(bArr3)) {
                return true;
            }
            this.a.add(new p30.C1422e().p(bArr3));
            return false;
        }

        @Override // k30.C1078f.b
        public void d(int i, byte[] bArr, byte[] bArr2) {
        }
    }

    static {
        Z20.e eVar = Z20.e.JPEG;
        e = eVar.getDefaultExtension();
        f = eVar.getExtensions();
    }

    public C1075c() {
        n(java.nio.ByteOrder.BIG_ENDIAN);
    }

    public static boolean n1(o30.AbstractC1225h abstractC1225h) {
        return b30.C0522d.A(abstractC1225h.s(), k30.C1073a.d);
    }

    @Override // Z20.g
    public java.lang.String S() {
        return e;
    }

    public final byte[] X0(java.util.List<o30.C1220c> list) throws Z20.h {
        try {
            return Y0(list, false);
        } catch (Z20.h unused) {
            return Y0(list, true);
        }
    }

    public final byte[] Y0(java.util.List<o30.C1220c> list, boolean z) throws Z20.h {
        if (list.isEmpty()) {
            throw new Z20.h("No App2 Segments Found.");
        }
        int i = list.get(0).h;
        if (list.size() != i) {
            throw new Z20.h("App2 Segments Missing.  Found: " + list.size() + ", Expected: " + i + ".");
        }
        list.sort(null);
        int i2 = !z ? 1 : 0;
        int length = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            o30.C1220c c1220c = list.get(i3);
            if (i3 + i2 != c1220c.g) {
                Z0(list);
                throw new Z20.h("Incoherent App2 Segment Ordering.  i: " + i3 + ", segment[" + i3 + "].curMarker: " + c1220c.g + ".");
            }
            if (i != c1220c.h) {
                Z0(list);
                throw new Z20.h("Inconsistent App2 Segment Count info.  markerCount: " + i + ", segment[" + i3 + "].numMarkers: " + c1220c.h + ".");
            }
            length += c1220c.w().length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (o30.C1220c c1220c2 : list) {
            java.lang.System.arraycopy(c1220c2.w(), 0, bArr, length2, c1220c2.w().length);
            length2 += c1220c2.w().length;
        }
        return bArr;
    }

    public final void Z0(java.util.List<? extends o30.AbstractC1227j> list) {
        L30.a.b();
        L30.a.c("dumpSegments: " + list.size());
        for (int i = 0; i < list.size(); i++) {
            o30.C1220c c1220c = (o30.C1220c) list.get(i);
            L30.a.c(i + ": " + c1220c.g + " / " + c1220c.h);
        }
        L30.a.b();
    }

    public final java.util.List<o30.AbstractC1227j> a1(java.util.List<o30.AbstractC1227j> list) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator<o30.AbstractC1227j> it = list.iterator();
        while (it.hasNext()) {
            o30.AbstractC1225h abstractC1225h = (o30.AbstractC1225h) it.next();
            if (n1(abstractC1225h)) {
                arrayList.add(abstractC1225h);
            }
        }
        return arrayList;
    }

    @Override // b30.p
    public java.lang.String b(c30.AbstractC0542a abstractC0542a, b30.q qVar) throws Z20.h, java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        new k30.C1078f().q(abstractC0542a, new k30.C1075c.e(arrayList));
        if (arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() <= 1) {
            return (java.lang.String) arrayList.get(0);
        }
        throw new Z20.h("Jpeg file contains more than one XMP segment.");
    }

    @Override // Z20.g
    /* renamed from: b1, reason: merged with bridge method [inline-methods] */
    public final java.awt.image.BufferedImage C(c30.AbstractC0542a abstractC0542a, k30.C1076d c1076d) throws Z20.h, java.io.IOException {
        return new l30.C1098c().q(abstractC0542a);
    }

    @Override // Z20.g
    /* renamed from: c1, reason: merged with bridge method [inline-methods] */
    public k30.C1076d V() {
        return new k30.C1076d();
    }

    public z30.i d1(c30.AbstractC0542a abstractC0542a, z30.k kVar) throws Z20.h, java.io.IOException {
        byte[] bArrE1 = e1(abstractC0542a);
        if (bArrE1 == null) {
            return null;
        }
        if (kVar == null) {
            kVar = new z30.k();
        }
        kVar.B(true);
        return (z30.i) new z30.j().U0(bArrE1, kVar);
    }

    public byte[] e1(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        java.util.List<o30.AbstractC1227j> listP1 = p1(abstractC0542a, new int[]{k30.C1073a.j}, false);
        if (listP1 == null || listP1.isEmpty()) {
            return null;
        }
        java.util.List<o30.AbstractC1227j> listA1 = a1(listP1);
        java.util.logging.Logger logger = d;
        if (logger.isLoggable(java.util.logging.Level.FINEST)) {
            logger.finest("exif_segments.size: " + listA1.size());
        }
        if (listA1.isEmpty()) {
            return null;
        }
        if (listA1.size() <= 1) {
            return b30.C0522d.v("trimmed exif bytes", ((o30.AbstractC1225h) listA1.get(0)).s(), 6);
        }
        throw new Z20.h("Imaging currently can't parse EXIF metadata split across multiple APP1 segments.  Please send this image to the Imaging project.");
    }

    @Override // Z20.g
    /* renamed from: f1, reason: merged with bridge method [inline-methods] */
    public byte[] l0(c30.AbstractC0542a abstractC0542a, k30.C1076d c1076d) throws Z20.h, java.io.IOException {
        java.util.List<o30.AbstractC1227j> listP1 = p1(abstractC0542a, new int[]{k30.C1073a.k}, false);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        if (listP1 != null) {
            java.util.Iterator<o30.AbstractC1227j> it = listP1.iterator();
            while (it.hasNext()) {
                o30.C1220c c1220c = (o30.C1220c) it.next();
                if (c1220c.w() != null) {
                    arrayList.add(c1220c);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        byte[] bArrX0 = X0(arrayList);
        java.util.logging.Logger logger = d;
        if (logger.isLoggable(java.util.logging.Level.FINEST)) {
            logger.finest("bytes: " + bArrX0.length);
        }
        return bArrX0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Z20.g
    /* renamed from: g1, reason: merged with bridge method [inline-methods] */
    public Z20.f H0(c30.AbstractC0542a abstractC0542a, k30.C1076d c1076d) throws Z20.h, java.io.IOException {
        o30.C1228k c1228k;
        double dDoubleValue;
        double dDoubleValue2;
        double d2;
        double d3;
        java.lang.String str;
        double d4;
        double d5;
        float f2;
        float f3;
        int iRound;
        int iRound2;
        Z20.f.a aVar;
        Z20.f.a aVar2;
        int i;
        int i2;
        int i3 = 1;
        java.util.List<o30.AbstractC1227j> listP1 = p1(abstractC0542a, new int[]{k30.C1073a.p, k30.C1073a.q, k30.C1073a.r, k30.C1073a.s, k30.C1073a.u, k30.C1073a.v, k30.C1073a.w, k30.C1073a.y, k30.C1073a.z, k30.C1073a.A, k30.C1073a.C, k30.C1073a.D, k30.C1073a.E}, false);
        if (listP1 == null) {
            throw new Z20.h("No SOFN Data Found.");
        }
        java.util.List<o30.AbstractC1227j> listP12 = p1(abstractC0542a, new int[]{65504}, true);
        o30.C1228k c1228k2 = (o30.C1228k) listP1.get(0);
        if (c1228k2 == null) {
            throw new Z20.h("No SOFN Data Found.");
        }
        int i4 = c1228k2.e;
        int i5 = c1228k2.f;
        o30.C1219b c1219b = null;
        o30.C1226i c1226i = (listP12 == null || listP12.isEmpty()) ? null : (o30.C1226i) listP12.get(0);
        java.util.List<o30.AbstractC1227j> listP13 = p1(abstractC0542a, new int[]{k30.C1073a.m}, true);
        if (listP13 != null && !listP13.isEmpty()) {
            c1219b = (o30.C1219b) listP13.get(0);
        }
        if (c1226i != null) {
            d5 = c1226i.h;
            c1228k = c1228k2;
            d4 = c1226i.i;
            int i6 = c1226i.g;
            str = "Jpeg/JFIF v." + c1226i.e + "." + c1226i.f;
            d3 = i6 != 1 ? i6 != 2 ? -1.0d : 2.54d : 1.0d;
        } else {
            c1228k = c1228k2;
            k30.C1074b c1074b = (k30.C1074b) Q0(abstractC0542a, c1076d);
            if (c1074b != null) {
                z30.f fVarC = c1074b.c(A30.v.M0);
                dDoubleValue = fVarC != null ? ((java.lang.Number) fVarC.x()).doubleValue() : -1.0d;
                z30.f fVarC2 = c1074b.c(A30.v.N0);
                dDoubleValue2 = fVarC2 != null ? ((java.lang.Number) fVarC2.x()).doubleValue() : -1.0d;
                z30.f fVarC3 = c1074b.c(A30.v.f1);
                if (fVarC3 != null) {
                    int iIntValue = ((java.lang.Number) fVarC3.x()).intValue();
                    if (iIntValue == 2) {
                        d2 = 1.0d;
                    } else if (iIntValue == 3) {
                        d2 = 2.54d;
                    }
                    d3 = d2;
                    str = "Jpeg/DCM";
                    d4 = dDoubleValue2;
                    d5 = dDoubleValue;
                }
            } else {
                dDoubleValue = -1.0d;
                dDoubleValue2 = -1.0d;
            }
            d2 = -1.0d;
            d3 = d2;
            str = "Jpeg/DCM";
            d4 = dDoubleValue2;
            d5 = dDoubleValue;
        }
        if (d3 > 0.0d) {
            double d6 = d5 * d3;
            double d7 = d4 * d3;
            i5 = i5;
            f2 = (float) (i5 / d7);
            iRound2 = (int) java.lang.Math.round(d6);
            iRound = (int) java.lang.Math.round(d7);
            f3 = (float) (i4 / d6);
        } else {
            f2 = -1.0f;
            f3 = -1.0f;
            iRound = -1;
            iRound2 = -1;
        }
        int i7 = 0;
        java.util.List<o30.AbstractC1227j> listP14 = p1(abstractC0542a, new int[]{k30.C1073a.S}, false);
        java.util.ArrayList arrayList = new java.util.ArrayList(listP14.size());
        java.util.Iterator<o30.AbstractC1227j> it = listP14.iterator();
        while (it.hasNext()) {
            arrayList.add(new java.lang.String(((o30.C1222e) it.next()).v(), java.nio.charset.StandardCharsets.UTF_8));
        }
        o30.C1228k c1228k3 = c1228k;
        int i8 = c1228k3.g;
        int i9 = i8 * c1228k3.h;
        Z20.e eVar = Z20.e.JPEG;
        boolean z = c1228k3.c == 65474;
        Z20.f.a aVar3 = Z20.f.a.UNKNOWN;
        if (c1219b == null || !c1219b.w()) {
            if (c1226i != null) {
                if (i8 == 1) {
                    aVar2 = Z20.f.a.GRAYSCALE;
                } else if (i8 == 3) {
                    aVar2 = Z20.f.a.YCbCr;
                }
                aVar = aVar2;
            } else {
                if (i8 == 1) {
                    aVar = Z20.f.a.GRAYSCALE;
                } else if (i8 == 2) {
                    aVar2 = Z20.f.a.GRAYSCALE;
                    i7 = 1;
                    aVar = aVar2;
                } else if (i8 == 3 || i8 == 4) {
                    o30.C1228k.a[] aVarArrR = c1228k3.r();
                    int length = aVarArrR.length;
                    boolean z2 = false;
                    boolean z3 = false;
                    boolean z4 = false;
                    boolean z5 = false;
                    boolean z6 = false;
                    while (i7 < length) {
                        int i10 = aVarArrR[i7].a;
                        if (i10 == 1) {
                            z2 = true;
                        } else if (i10 == 2) {
                            z3 = true;
                        } else {
                            if (i10 == 3) {
                                z4 = true;
                            } else if (i10 == 4) {
                                z5 = true;
                            } else {
                                z6 = true;
                            }
                            i7++;
                        }
                        i7++;
                    }
                    if (i8 == 3 && z2 && z3 && z4 && !z5 && !z6) {
                        aVar = Z20.f.a.YCbCr;
                    } else if (i8 == 4 && z2 && z3 && z4 && z5 && !z6) {
                        aVar = Z20.f.a.YCbCr;
                        i7 = 1;
                    } else {
                        boolean z7 = false;
                        boolean z8 = false;
                        boolean z9 = false;
                        boolean z10 = false;
                        boolean z11 = false;
                        boolean z12 = false;
                        boolean z13 = false;
                        for (o30.C1228k.a aVar4 : c1228k3.r()) {
                            int i11 = aVar4.a;
                            if (i11 == 82) {
                                z7 = true;
                            } else if (i11 == 71) {
                                z8 = true;
                            } else if (i11 == 66) {
                                z9 = true;
                            } else if (i11 == 65) {
                                z10 = true;
                            } else if (i11 == 67) {
                                z11 = true;
                            } else if (i11 == 99) {
                                z12 = true;
                            } else if (i11 == 89) {
                                z13 = true;
                            }
                        }
                        if (!z7 || !z8 || !z9 || z10 || z11 || z12 || z13) {
                            if (z7 && z8 && z9 && z10 && !z11 && !z12 && !z13) {
                                aVar3 = Z20.f.a.RGB;
                            } else if (z13 && z11 && z12 && !z7 && !z8 && !z9 && !z10) {
                                aVar3 = Z20.f.a.YCC;
                            } else if (z13 && z11 && z12 && z10 && !z7 && !z8 && !z9) {
                                aVar3 = Z20.f.a.YCC;
                            } else {
                                o30.C1228k.a[] aVarArrR2 = c1228k3.r();
                                int length2 = aVarArrR2.length;
                                int i12 = Integer.MIN_VALUE;
                                int i13 = Integer.MAX_VALUE;
                                int i14 = Integer.MAX_VALUE;
                                int i15 = 0;
                                int i16 = Integer.MIN_VALUE;
                                while (i15 < length2) {
                                    o30.C1228k.a aVar5 = aVarArrR2[i15];
                                    int i17 = aVar5.b;
                                    if (i13 > i17) {
                                        i13 = i17;
                                    }
                                    if (i12 < i17) {
                                        i12 = i17;
                                    }
                                    int i18 = aVar5.c;
                                    if (i14 > i18) {
                                        i14 = i18;
                                    }
                                    if (i16 < i18) {
                                        i16 = i18;
                                    }
                                    i15++;
                                    i3 = 1;
                                }
                                int i19 = i3;
                                if (i13 == i12 && i14 == i16) {
                                    i2 = 3;
                                    i = 0;
                                } else {
                                    i = i19;
                                    i2 = 3;
                                }
                                if (i8 == i2) {
                                    aVar3 = i != 0 ? Z20.f.a.YCbCr : Z20.f.a.RGB;
                                } else if (i8 == 4) {
                                    aVar3 = i != 0 ? Z20.f.a.YCCK : Z20.f.a.CMYK;
                                }
                            }
                            i7 = i3;
                        } else {
                            aVar3 = Z20.f.a.RGB;
                        }
                        i3 = 0;
                        i7 = i3;
                    }
                }
                i7 = 0;
            }
            return new Z20.f(str, i9, arrayList, eVar, "JPEG (Joint Photographic Experts Group) Format", i5, "image/jpeg", 1, iRound, f2, iRound2, f3, i4, z, i7, false, aVar, Z20.f.b.JPEG);
        }
        int iV = c1219b.v();
        if (iV != 0) {
            if (iV == 1) {
                aVar3 = Z20.f.a.YCbCr;
            } else if (iV == 2) {
                aVar3 = Z20.f.a.YCCK;
            }
        } else if (i8 == 3) {
            aVar3 = Z20.f.a.RGB;
        } else if (i8 == 4) {
            aVar3 = Z20.f.a.CMYK;
        }
        aVar = aVar3;
        return new Z20.f(str, i9, arrayList, eVar, "JPEG (Joint Photographic Experts Group) Format", i5, "image/jpeg", 1, iRound, f2, iRound2, f3, i4, z, i7, false, aVar, Z20.f.b.JPEG);
    }

    @Override // Z20.g
    public java.lang.String getName() {
        return "Jpeg-Custom";
    }

    @Override // Z20.g
    /* renamed from: h1, reason: merged with bridge method [inline-methods] */
    public java.awt.Dimension K0(c30.AbstractC0542a abstractC0542a, k30.C1076d c1076d) throws Z20.h, java.io.IOException {
        java.util.List<o30.AbstractC1227j> listP1 = p1(abstractC0542a, new int[]{k30.C1073a.p, k30.C1073a.q, k30.C1073a.r, k30.C1073a.s, k30.C1073a.u, k30.C1073a.v, k30.C1073a.w, k30.C1073a.y, k30.C1073a.z, k30.C1073a.A, k30.C1073a.C, k30.C1073a.D, k30.C1073a.E}, true);
        if (listP1 == null || listP1.isEmpty()) {
            throw new Z20.h("No JFIF Data Found.");
        }
        if (listP1.size() > 1) {
            throw new Z20.h("Redundant JFIF Data Found.");
        }
        o30.C1228k c1228k = (o30.C1228k) listP1.get(0);
        return new java.awt.Dimension(c1228k.e, c1228k.f);
    }

    @Override // Z20.g
    /* renamed from: i1, reason: merged with bridge method [inline-methods] */
    public b30.k Q0(c30.AbstractC0542a abstractC0542a, k30.C1076d c1076d) throws Z20.h, java.io.IOException {
        if (c1076d == null) {
            c1076d = new k30.C1076d();
        }
        z30.i iVarD1 = d1(abstractC0542a, new z30.k());
        k30.C1077e c1077eJ1 = j1(abstractC0542a, c1076d);
        if (iVarD1 == null && c1077eJ1 == null) {
            return null;
        }
        return new k30.C1074b(c1077eJ1, iVarD1);
    }

    public k30.C1077e j1(c30.AbstractC0542a abstractC0542a, k30.C1076d c1076d) throws Z20.h, java.io.IOException {
        java.util.List<o30.AbstractC1227j> listP1 = p1(abstractC0542a, new int[]{k30.C1073a.l}, false);
        if (listP1 == null || listP1.isEmpty()) {
            return null;
        }
        java.util.Iterator<o30.AbstractC1227j> it = listP1.iterator();
        n30.k kVar = null;
        while (it.hasNext()) {
            n30.k kVarW = ((o30.C1218a) it.next()).w(c1076d);
            if (kVarW != null) {
                if (kVar != null) {
                    throw new Z20.h("Jpeg contains more than one Photoshop App13 segment.");
                }
                kVar = kVarW;
            }
        }
        if (kVar == null) {
            return null;
        }
        return new k30.C1077e(kVar);
    }

    public boolean k1(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        boolean[] zArr = {false};
        new k30.C1078f().q(abstractC0542a, new k30.C1075c.b(zArr));
        return zArr[0];
    }

    public boolean l1(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        boolean[] zArr = {false};
        new k30.C1078f().q(abstractC0542a, new k30.C1075c.C0139c(zArr));
        return zArr[0];
    }

    public boolean m1(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        boolean[] zArr = {false};
        new k30.C1078f().q(abstractC0542a, new k30.C1075c.d(zArr));
        return zArr[0];
    }

    public final boolean o1(int i, int[] iArr) {
        if (iArr == null) {
            return true;
        }
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public java.util.List<o30.AbstractC1227j> p1(c30.AbstractC0542a abstractC0542a, int[] iArr, boolean z) throws Z20.h, java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        new k30.C1078f().q(abstractC0542a, new k30.C1075c.a(iArr, arrayList, new int[]{k30.C1073a.p, k30.C1073a.q, k30.C1073a.r, k30.C1073a.s, k30.C1073a.u, k30.C1073a.v, k30.C1073a.w, k30.C1073a.y, k30.C1073a.z, k30.C1073a.A, k30.C1073a.C, k30.C1073a.D, k30.C1073a.E}, z));
        return arrayList;
    }

    @Override // Z20.g
    public boolean v(java.io.PrintWriter printWriter, c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        printWriter.println("jpeg.dumpImageFile");
        Z20.f fVarF0 = F0(abstractC0542a);
        if (fVarF0 == null) {
            return false;
        }
        fVarF0.s(printWriter, "");
        printWriter.println("");
        java.util.List<o30.AbstractC1227j> listP1 = p1(abstractC0542a, null, false);
        if (listP1 == null) {
            throw new Z20.h("No Segments Found.");
        }
        for (int i = 0; i < listP1.size(); i++) {
            o30.AbstractC1227j abstractC1227j = listP1.get(i);
            printWriter.println(i + ": marker: " + java.lang.Integer.toHexString(abstractC1227j.c) + org.slf4j.helpers.c.f + abstractC1227j.getDescription() + " (length: " + java.text.NumberFormat.getIntegerInstance().format(abstractC1227j.d) + ")");
            abstractC1227j.o(printWriter);
        }
        printWriter.println("");
        return true;
    }

    @Override // Z20.g
    public java.lang.String[] w() {
        return f;
    }

    @Override // Z20.g
    public Z20.d[] x() {
        return new Z20.d[]{Z20.e.JPEG};
    }
}
