package k30;

/* renamed from: k30.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1078f extends b30.C0521c {

    /* renamed from: k30.f$a */
    public class a implements k30.C1078f.b {
        public a() {
        }

        @Override // k30.C1078f.b
        public boolean a() {
            return true;
        }

        @Override // k30.C1078f.b
        public boolean c(int i, byte[] bArr, int i2, byte[] bArr2, byte[] bArr3) {
            L30.a.c("Segment marker: " + java.lang.Integer.toHexString(i) + " (" + k30.C1078f.p(i) + "), " + bArr3.length + " bytes of segment data.");
            return true;
        }

        @Override // k30.C1078f.b
        public void d(int i, byte[] bArr, byte[] bArr2) {
            L30.a.c("SOS marker.  " + bArr2.length + " bytes of image data.");
            L30.a.c("");
        }
    }

    /* renamed from: k30.f$b */
    public interface b {
        boolean a();

        boolean c(int i, byte[] bArr, int i2, byte[] bArr2, byte[] bArr3) throws Z20.h, java.io.IOException;

        void d(int i, byte[] bArr, byte[] bArr2);
    }

    public C1078f() {
        n(java.nio.ByteOrder.BIG_ENDIAN);
    }

    public static java.lang.String p(int i) {
        if (i == 65501) {
            return "DRI_MARKER";
        }
        switch (i) {
            case k30.C1073a.p /* 65472 */:
                return "SOF0_MARKER";
            case k30.C1073a.q /* 65473 */:
                return "SOF1_MARKER";
            case k30.C1073a.r /* 65474 */:
                return "SOF2_MARKER";
            case k30.C1073a.s /* 65475 */:
                return "SOF3_MARKER";
            case k30.C1073a.t /* 65476 */:
                return "SOF4_MARKER";
            case k30.C1073a.u /* 65477 */:
                return "SOF5_MARKER";
            case k30.C1073a.v /* 65478 */:
                return "SOF6_MARKER";
            case k30.C1073a.w /* 65479 */:
                return "SOF7_MARKER";
            case k30.C1073a.x /* 65480 */:
                return "SOF8_MARKER";
            case k30.C1073a.y /* 65481 */:
                return "SOF9_MARKER";
            case k30.C1073a.z /* 65482 */:
                return "SOF10_MARKER";
            case k30.C1073a.A /* 65483 */:
                return "SOF11_MARKER";
            case k30.C1073a.B /* 65484 */:
                return "DAC_MARKER";
            case k30.C1073a.C /* 65485 */:
                return "SOF13_MARKER";
            case k30.C1073a.D /* 65486 */:
                return "SOF14_MARKER";
            case k30.C1073a.E /* 65487 */:
                return "SOF15_MARKER";
            case k30.C1073a.G /* 65488 */:
                return "RST0_MARKER";
            case k30.C1073a.H /* 65489 */:
                return "RST1_MARKER";
            case k30.C1073a.I /* 65490 */:
                return "RST2_MARKER";
            case k30.C1073a.J /* 65491 */:
                return "RST3_MARKER";
            case k30.C1073a.K /* 65492 */:
                return "RST4_MARKER";
            case k30.C1073a.L /* 65493 */:
                return "RST5_MARKER";
            case k30.C1073a.M /* 65494 */:
                return "RST6_MARKER";
            case k30.C1073a.N /* 65495 */:
                return "RST7_MARKER";
            default:
                switch (i) {
                    case k30.C1073a.P /* 65498 */:
                        return "SOS_MARKER";
                    case k30.C1073a.Q /* 65499 */:
                        return "DQT_MARKER";
                    default:
                        switch (i) {
                            case 65504:
                                return "JFIF_MARKER";
                            case k30.C1073a.j /* 65505 */:
                                return "JPEG_APP1_MARKER";
                            case k30.C1073a.k /* 65506 */:
                                return "JPEG_APP2_MARKER";
                            default:
                                switch (i) {
                                    case k30.C1073a.l /* 65517 */:
                                        return "JPEG_APP13_MARKER";
                                    case k30.C1073a.m /* 65518 */:
                                        return "JPEG_APP14_MARKER";
                                    case k30.C1073a.n /* 65519 */:
                                        return "JPEG_APP15_MARKER";
                                    default:
                                        return "Unknown";
                                }
                        }
                }
        }
    }

    public void o(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        q(abstractC0542a, new k30.C1078f.a());
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0075, code lost:
    
        if (r12.a() != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0077, code lost:
    
        if (r11 == null) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0079, code lost:
    
        r11.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007c, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007d, code lost:
    
        r12.d(r5, r6, b30.C0522d.g(r11));
        L30.a.c(r2 + " markers");
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0098, code lost:
    
        if (r11 == null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009a, code lost:
    
        r11.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void q(c30.AbstractC0542a abstractC0542a, k30.C1078f.b bVar) throws Z20.h, java.io.IOException {
        byte bR;
        byte b2;
        java.io.InputStream inputStreamF = abstractC0542a.f();
        try {
            b30.C0522d.p(inputStreamF, k30.C1073a.f, "Not a Valid JPEG File: doesn't begin with 0xffd8");
            int i = 0;
            while (true) {
                byte[] bArr = new byte[2];
                while (true) {
                    bArr[0] = bArr[1];
                    bR = b30.C0522d.r("marker", inputStreamF, "Could not read marker");
                    bArr[1] = bR;
                    b2 = bArr[0];
                    if ((b2 & v60.C1740a.b) == 255 && (bR & v60.C1740a.b) != 255) {
                        break;
                    }
                }
                int i2 = (bR & v60.C1740a.b) | ((b2 & v60.C1740a.b) << 8);
                if (i2 == 65497 || i2 == 65498) {
                    break;
                }
                byte[] bArrU = b30.C0522d.u("segmentLengthBytes", inputStreamF, 2, "segmentLengthBytes");
                int iP = b30.g.P(bArrU, j());
                if (iP < 2) {
                    throw new Z20.h("Invalid segment size");
                }
                if (!bVar.c(i2, bArr, iP, bArrU, b30.C0522d.u("Segment Data", inputStreamF, iP - 2, "Invalid Segment: insufficient data"))) {
                    if (inputStreamF != null) {
                        inputStreamF.close();
                        return;
                    }
                    return;
                }
                i++;
            }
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
}
