package o30;

/* renamed from: o30.j, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1227j extends b30.C0521c {
    public final int c;
    public final int d;

    public AbstractC1227j(int i, int i2) {
        this.c = i;
        this.d = i2;
    }

    public abstract java.lang.String getDescription();

    public void o(java.io.PrintWriter printWriter) {
    }

    public java.lang.String p() {
        int i = this.c;
        if (i == 65281) {
            return "For temporary private use in arithmetic coding";
        }
        if (i == 65534) {
            return "Comment";
        }
        switch (i) {
            case k30.C1073a.p /* 65472 */:
                return "Start Of Frame, Baseline Dct, Huffman coding";
            case k30.C1073a.q /* 65473 */:
                return "Start Of Frame, Extended sequential Dct, Huffman coding";
            case k30.C1073a.r /* 65474 */:
                return "Start Of Frame, Progressive Dct, Huffman coding";
            case k30.C1073a.s /* 65475 */:
                return "Start Of Frame, Lossless (sequential), Huffman coding";
            case k30.C1073a.t /* 65476 */:
                return "Define Huffman table(s)";
            case k30.C1073a.u /* 65477 */:
                return "Start Of Frame, Differential sequential Dct, Huffman coding";
            case k30.C1073a.v /* 65478 */:
                return "Start Of Frame, Differential progressive Dct, Huffman coding";
            case k30.C1073a.w /* 65479 */:
                return "Start Of Frame, Differential lossless (sequential), Huffman coding";
            case k30.C1073a.x /* 65480 */:
                return "Start Of Frame, Reserved for JPEG extensions, arithmetic coding";
            case k30.C1073a.y /* 65481 */:
                return "Start Of Frame, Extended sequential Dct, arithmetic coding";
            case k30.C1073a.z /* 65482 */:
                return "Start Of Frame, Progressive Dct, arithmetic coding";
            case k30.C1073a.A /* 65483 */:
                return "Start Of Frame, Lossless (sequential), arithmetic coding";
            case k30.C1073a.B /* 65484 */:
                return "Define arithmetic coding conditioning(s)";
            case k30.C1073a.C /* 65485 */:
                return "Start Of Frame, Differential sequential Dct, arithmetic coding";
            case k30.C1073a.D /* 65486 */:
                return "Start Of Frame, Differential progressive Dct, arithmetic coding";
            case k30.C1073a.E /* 65487 */:
                return "Start Of Frame, Differential lossless (sequential), arithmetic coding";
            case k30.C1073a.G /* 65488 */:
                return "Restart with modulo 8 count 0";
            case k30.C1073a.H /* 65489 */:
                return "Restart with modulo 8 count 1";
            case k30.C1073a.I /* 65490 */:
                return "Restart with modulo 8 count 2";
            case k30.C1073a.J /* 65491 */:
                return "Restart with modulo 8 count 3";
            case k30.C1073a.K /* 65492 */:
                return "Restart with modulo 8 count 4";
            case k30.C1073a.L /* 65493 */:
                return "Restart with modulo 8 count 5";
            case k30.C1073a.M /* 65494 */:
                return "Restart with modulo 8 count 6";
            case k30.C1073a.N /* 65495 */:
                return "Restart with modulo 8 count 7";
            case 65496:
                return "Start of image";
            case k30.C1073a.O /* 65497 */:
                return "End of image";
            case k30.C1073a.P /* 65498 */:
                return "Start of scan";
            case k30.C1073a.Q /* 65499 */:
                return "Define quantization table(s)";
            case k30.C1073a.R /* 65500 */:
                return "Define number of lines";
            case k30.C1073a.F /* 65501 */:
                return "Define restart interval";
            case 65502:
                return "Define hierarchical progression";
            case 65503:
                return "Expand reference component(s)";
            default:
                if (i >= 65282 && i <= 65471) {
                    return "Reserved";
                }
                if (i >= 65504 && i <= 65519) {
                    return "APP" + (this.c - 65504);
                }
                if (i < 65520 || i > 65533) {
                    return "Unknown";
                }
                return "JPG" + (this.c - 65504);
        }
    }

    public java.lang.String toString() {
        return "[Segment: " + getDescription() + "]";
    }
}
