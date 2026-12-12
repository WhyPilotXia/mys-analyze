package u30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class i extends Z20.g<u30.j> {
    public static final java.lang.String d;
    public static final java.lang.String[] e;

    static {
        Z20.e eVar = Z20.e.PNM;
        d = eVar.getDefaultExtension();
        e = new java.lang.String[]{Z20.e.PAM.getDefaultExtension(), Z20.e.PBM.getDefaultExtension(), Z20.e.PGM.getDefaultExtension(), eVar.getDefaultExtension(), Z20.e.PPM.getDefaultExtension()};
    }

    public i() {
        super.n(java.nio.ByteOrder.LITTLE_ENDIAN);
    }

    @Override // Z20.g
    public java.lang.String S() {
        return d;
    }

    @Override // Z20.g
    /* renamed from: W0, reason: merged with bridge method [inline-methods] */
    public java.awt.image.BufferedImage C(c30.AbstractC0542a abstractC0542a, u30.j jVar) throws Z20.h, java.io.IOException {
        java.io.InputStream inputStreamF = abstractC0542a.f();
        try {
            u30.AbstractC1612a abstractC1612aD1 = d1(inputStreamF);
            b30.j jVar2 = new b30.j(abstractC1612aD1.a, abstractC1612aD1.b, abstractC1612aD1.i());
            abstractC1612aD1.k(jVar2, inputStreamF);
            java.awt.image.BufferedImage bufferedImageC = jVar2.c();
            if (inputStreamF != null) {
                inputStreamF.close();
            }
            return bufferedImageC;
        } catch (java.lang.Throwable th) {
            if (inputStreamF != null) {
                try {
                    inputStreamF.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // Z20.g
    /* renamed from: X0, reason: merged with bridge method [inline-methods] */
    public u30.j V() {
        return new u30.j();
    }

    @Override // Z20.g
    /* renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public byte[] l0(c30.AbstractC0542a abstractC0542a, u30.j jVar) throws Z20.h, java.io.IOException {
        return null;
    }

    @Override // Z20.g
    /* renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public Z20.f H0(c30.AbstractC0542a abstractC0542a, u30.j jVar) throws Z20.h, java.io.IOException {
        u30.AbstractC1612a abstractC1612aC1 = c1(abstractC0542a);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        return new Z20.f(abstractC1612aC1.d(), abstractC1612aC1.a() * abstractC1612aC1.f(), arrayList, abstractC1612aC1.c(), abstractC1612aC1.d(), abstractC1612aC1.b, abstractC1612aC1.e(), 1, 72, (float) (abstractC1612aC1.b / 72.0d), 72, (float) (abstractC1612aC1.a / 72.0d), abstractC1612aC1.a, false, abstractC1612aC1.i(), false, abstractC1612aC1.b(), Z20.f.b.NONE);
    }

    @Override // Z20.g
    /* renamed from: a1, reason: merged with bridge method [inline-methods] */
    public java.awt.Dimension K0(c30.AbstractC0542a abstractC0542a, u30.j jVar) throws Z20.h, java.io.IOException {
        u30.AbstractC1612a abstractC1612aC1 = c1(abstractC0542a);
        return new java.awt.Dimension(abstractC1612aC1.a, abstractC1612aC1.b);
    }

    @Override // Z20.g
    /* renamed from: b1, reason: merged with bridge method [inline-methods] */
    public b30.k Q0(c30.AbstractC0542a abstractC0542a, u30.j jVar) throws Z20.h, java.io.IOException {
        return null;
    }

    public final u30.AbstractC1612a c1(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        java.io.InputStream inputStreamF = abstractC0542a.f();
        try {
            u30.AbstractC1612a abstractC1612aD1 = d1(inputStreamF);
            if (inputStreamF != null) {
                inputStreamF.close();
            }
            return abstractC1612aD1;
        } catch (java.lang.Throwable th) {
            if (inputStreamF != null) {
                try {
                    inputStreamF.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x012e, code lost:
    
        if (r2 == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0130, code lost:
    
        if (r3 == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0132, code lost:
    
        if (r4 == false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0134, code lost:
    
        if (r5 == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0136, code lost:
    
        if (r6 == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0142, code lost:
    
        return new u30.C1613b(r11, r12, r13, r14, r0.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x014a, code lost:
    
        throw new Z20.h("PAM header has no TUPLTYPE");
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0152, code lost:
    
        throw new Z20.h("PAM header has no MAXVAL");
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x015a, code lost:
    
        throw new Z20.h("PAM header has no DEPTH");
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0162, code lost:
    
        throw new Z20.h("PAM header has no HEIGHT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x016a, code lost:
    
        throw new Z20.h("PAM header has no WIDTH");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final u30.AbstractC1612a d1(java.io.InputStream inputStream) throws Z20.h, java.io.IOException, java.lang.NumberFormatException {
        byte bR = b30.C0522d.r("Identifier1", inputStream, "Not a Valid PNM File");
        byte bR2 = b30.C0522d.r("Identifier2", inputStream, "Not a Valid PNM File");
        if (bR != 80) {
            throw new Z20.h("PNM file has invalid prefix byte 1");
        }
        u30.n nVar = new u30.n(inputStream);
        if (bR2 != 49 && bR2 != 52 && bR2 != 50 && bR2 != 53 && bR2 != 51 && bR2 != 54) {
            if (bR2 == 55) {
                java.lang.StringBuilder sb = new java.lang.StringBuilder();
                nVar.c();
                int i = -1;
                int i2 = -1;
                int i3 = -1;
                int i4 = -1;
                boolean z = false;
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                while (true) {
                    java.lang.String strC = nVar.c();
                    if (strC == null) {
                        break;
                    }
                    java.lang.String strTrim = strC.trim();
                    if (strTrim.charAt(0) != '#') {
                        java.util.StringTokenizer stringTokenizer = new java.util.StringTokenizer(strTrim, org.eclipse.jgit.transport.M.c, false);
                        java.lang.String strNextToken = stringTokenizer.nextToken();
                        if ("WIDTH".equals(strNextToken)) {
                            if (!stringTokenizer.hasMoreTokens()) {
                                throw new Z20.h("PAM header has no WIDTH value");
                            }
                            i = java.lang.Integer.parseInt(stringTokenizer.nextToken());
                            z = true;
                        } else if ("HEIGHT".equals(strNextToken)) {
                            if (!stringTokenizer.hasMoreTokens()) {
                                throw new Z20.h("PAM header has no HEIGHT value");
                            }
                            i2 = java.lang.Integer.parseInt(stringTokenizer.nextToken());
                            z2 = true;
                        } else if ("DEPTH".equals(strNextToken)) {
                            if (!stringTokenizer.hasMoreTokens()) {
                                throw new Z20.h("PAM header has no DEPTH value");
                            }
                            i3 = java.lang.Integer.parseInt(stringTokenizer.nextToken());
                            z3 = true;
                        } else if ("MAXVAL".equals(strNextToken)) {
                            if (!stringTokenizer.hasMoreTokens()) {
                                throw new Z20.h("PAM header has no MAXVAL value");
                            }
                            i4 = java.lang.Integer.parseInt(stringTokenizer.nextToken());
                            z4 = true;
                        } else if ("TUPLTYPE".equals(strNextToken)) {
                            if (!stringTokenizer.hasMoreTokens()) {
                                throw new Z20.h("PAM header has no TUPLTYPE value");
                            }
                            sb.append(stringTokenizer.nextToken());
                            z5 = true;
                        } else if (!"ENDHDR".equals(strNextToken)) {
                            throw new Z20.h("Invalid PAM file header type " + strNextToken);
                        }
                    }
                }
            }
        } else {
            try {
                int i5 = java.lang.Integer.parseInt(nVar.d());
                try {
                    int i6 = java.lang.Integer.parseInt(nVar.d());
                    if (bR2 == 49) {
                        return new u30.C1615d(i5, i6, false);
                    }
                    if (bR2 == 52) {
                        return new u30.C1615d(i5, i6, true);
                    }
                    if (bR2 == 50) {
                        return new u30.f(i5, i6, false, java.lang.Integer.parseInt(nVar.d()));
                    }
                    if (bR2 == 53) {
                        return new u30.f(i5, i6, true, java.lang.Integer.parseInt(nVar.d()));
                    }
                    if (bR2 == 51) {
                        return new u30.l(i5, i6, false, java.lang.Integer.parseInt(nVar.d()));
                    }
                    if (bR2 == 54) {
                        return new u30.l(i5, i6, true, java.lang.Integer.parseInt(nVar.d()));
                    }
                } catch (java.lang.NumberFormatException e2) {
                    throw new Z20.h("Invalid height specified.", e2);
                }
            } catch (java.lang.NumberFormatException e3) {
                throw new Z20.h("Invalid width specified.", e3);
            }
        }
        throw new Z20.h("PNM file has invalid prefix byte 2");
    }

    @Override // Z20.g
    /* renamed from: e1, reason: merged with bridge method [inline-methods] */
    public void V0(java.awt.image.BufferedImage bufferedImage, java.io.OutputStream outputStream, u30.j jVar) throws Z20.i, java.io.IOException {
        boolean zJ;
        u30.k c1614c = null;
        if (jVar != null) {
            zJ = jVar.j();
            Z20.e eVarI = jVar.i();
            if (eVarI != null) {
                if (eVarI.equals(Z20.e.PBM)) {
                    c1614c = new u30.e(zJ);
                } else if (eVarI.equals(Z20.e.PGM)) {
                    c1614c = new u30.g(zJ);
                } else if (eVarI.equals(Z20.e.PPM)) {
                    c1614c = new u30.m(zJ);
                } else if (eVarI.equals(Z20.e.PAM)) {
                    c1614c = new u30.C1614c();
                }
            }
        } else {
            zJ = true;
        }
        if (c1614c == null) {
            c1614c = new M30.o().h(bufferedImage) ? new u30.C1614c() : new u30.m(zJ);
        }
        c1614c.a(bufferedImage, outputStream, jVar);
    }

    @Override // Z20.g
    public java.lang.String getName() {
        return "Pbm-Custom";
    }

    @Override // Z20.g
    public boolean v(java.io.PrintWriter printWriter, c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        printWriter.println("pnm.dumpImageFile");
        Z20.f fVarF0 = F0(abstractC0542a);
        if (fVarF0 == null) {
            return false;
        }
        fVarF0.s(printWriter, "");
        printWriter.println("");
        return true;
    }

    @Override // Z20.g
    public java.lang.String[] w() {
        return e;
    }

    @Override // Z20.g
    public Z20.d[] x() {
        return new Z20.d[]{Z20.e.PBM, Z20.e.PGM, Z20.e.PPM, Z20.e.PNM, Z20.e.PAM};
    }
}
