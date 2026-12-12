package a30;

/* renamed from: a30.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0487f {
    public static final double a = 95.047d;
    public static final double b = 100.0d;
    public static final double c = 108.883d;
    public static final double d = 7.787037d;
    public static final double e = 0.008856d;

    public static int A(a30.C0490i c0490i) {
        return z(c0490i.a, c0490i.b, c0490i.c);
    }

    public static double B(double d2, double d3, double d4) {
        double d5;
        if (d4 < 0.0d) {
            d4 += 1.0d;
        }
        if (d4 > 1.0d) {
            d4 -= 1.0d;
        }
        if (d4 * 6.0d < 1.0d) {
            d5 = (d3 - d2) * 6.0d * d4;
        } else {
            if (d4 * 2.0d < 1.0d) {
                return d3;
            }
            if (3.0d * d4 >= 2.0d) {
                return d2;
            }
            d5 = (d3 - d2) * (0.6666666666666666d - d4) * 6.0d;
        }
        return d2 + d5;
    }

    public static a30.C0492k C(double d2, double d3, double d4) {
        double dPow = java.lang.Math.pow(d2 / 10.0d, 2.0d);
        return new a30.C0492k(((((d3 / 17.5d) * d2) / 10.0d) + dPow) / 1.02d, dPow, (-((((d4 / 7.0d) * d2) / 10.0d) - dPow)) / 0.847d);
    }

    public static a30.C0492k D(a30.C0491j c0491j) {
        return C(c0491j.a, c0491j.b, c0491j.c);
    }

    public static a30.C0485d E(int i) {
        return new a30.C0485d(1.0d - (((i >> 16) & 255) / 255.0d), 1.0d - (((i >> 8) & 255) / 255.0d), 1.0d - ((i & 255) / 255.0d));
    }

    public static a30.C0489h F(int i) {
        double d2;
        double d3;
        double d4;
        double d5 = ((i >> 16) & 255) / 255.0d;
        double d6 = ((i >> 8) & 255) / 255.0d;
        double d7 = (i & 255) / 255.0d;
        double dMin = java.lang.Math.min(d5, java.lang.Math.min(d6, d7));
        boolean z = true;
        boolean z2 = false;
        if (d5 >= d6 && d5 >= d7) {
            d2 = d5;
        } else if (d6 > d7) {
            d2 = d6;
            z2 = true;
            z = false;
        } else {
            d2 = d7;
            z = false;
        }
        double d8 = d2 - dMin;
        double d9 = d2 + dMin;
        double d10 = d9 / 2.0d;
        if (d8 == 0.0d) {
            d3 = 0.0d;
            d4 = 0.0d;
        } else {
            if (d10 >= 0.5d) {
                d9 = (2.0d - d2) - dMin;
            }
            double d11 = d8 / d9;
            double d12 = d8 / 2.0d;
            double d13 = (((d2 - d5) / 6.0d) + d12) / d8;
            double d14 = (((d2 - d6) / 6.0d) + d12) / d8;
            double d15 = (((d2 - d7) / 6.0d) + d12) / d8;
            double d16 = z ? d15 - d14 : z2 ? (d13 + 0.3333333333333333d) - d15 : (d14 + 0.6666666666666666d) - d13;
            if (d16 < 0.0d) {
                d16 += 1.0d;
            }
            if (d16 > 1.0d) {
                d16 -= 1.0d;
            }
            d3 = d11;
            d4 = d16;
        }
        return new a30.C0489h(d4, d3, d10);
    }

    public static a30.C0490i G(int i) {
        double d2;
        double d3;
        double d4;
        double d5 = ((i >> 16) & 255) / 255.0d;
        double d6 = ((i >> 8) & 255) / 255.0d;
        double d7 = (i & 255) / 255.0d;
        double dMin = java.lang.Math.min(d5, java.lang.Math.min(d6, d7));
        boolean z = true;
        boolean z2 = false;
        if (d5 >= d6 && d5 >= d7) {
            d2 = d5;
        } else if (d6 > d7) {
            d2 = d6;
            z2 = true;
            z = false;
        } else {
            d2 = d7;
            z = false;
        }
        double d8 = d2 - dMin;
        if (d8 == 0.0d) {
            d3 = 0.0d;
            d4 = 0.0d;
        } else {
            double d9 = d8 / d2;
            double d10 = d8 / 2.0d;
            double d11 = (((d2 - d5) / 6.0d) + d10) / d8;
            double d12 = (((d2 - d6) / 6.0d) + d10) / d8;
            double d13 = (((d2 - d7) / 6.0d) + d10) / d8;
            double d14 = z ? d13 - d12 : z2 ? (d11 + 0.3333333333333333d) - d13 : (d12 + 0.6666666666666666d) - d11;
            if (d14 < 0.0d) {
                d14 += 1.0d;
            }
            if (d14 > 1.0d) {
                d14 -= 1.0d;
            }
            d3 = d9;
            d4 = d14;
        }
        return new a30.C0490i(d4, d3, d2);
    }

    public static int H(double d2, double d3, double d4) {
        int iRound = (int) java.lang.Math.round(d2);
        int iRound2 = (int) java.lang.Math.round(d3);
        int iRound3 = (int) java.lang.Math.round(d4);
        return (java.lang.Math.min(255, java.lang.Math.max(0, iRound)) << 16) | (-16777216) | (java.lang.Math.min(255, java.lang.Math.max(0, iRound2)) << 8) | java.lang.Math.min(255, java.lang.Math.max(0, iRound3));
    }

    public static int I(int i, int i2, int i3) {
        return (java.lang.Math.min(255, java.lang.Math.max(0, i)) << 16) | (-16777216) | (java.lang.Math.min(255, java.lang.Math.max(0, i2)) << 8) | java.lang.Math.min(255, java.lang.Math.max(0, i3));
    }

    public static a30.C0492k J(int i) {
        double dY = Y(((i >> 16) & 255) / 255.0d) * 100.0d;
        double dY2 = Y(((i >> 8) & 255) / 255.0d) * 100.0d;
        double dY3 = Y((i & 255) / 255.0d) * 100.0d;
        return new a30.C0492k((0.4124564d * dY) + (0.3575761d * dY2) + (0.1804375d * dY3), (0.2126729d * dY) + (0.7151522d * dY2) + (0.072175d * dY3), (dY * 0.0193339d) + (dY2 * 0.119192d) + (dY3 * 0.9503041d));
    }

    public static a30.C0482a K(double d2, double d3, double d4) {
        double dV = V(d2 / 95.047d);
        double dV2 = V(d3 / 100.0d);
        return new a30.C0482a(java.lang.Math.max(0.0d, (116.0d * dV2) - 16.0d), (dV - dV2) * 500.0d, (dV2 - V(d4 / 108.883d)) * 200.0d);
    }

    public static a30.C0482a L(a30.C0492k c0492k) {
        return K(c0492k.a, c0492k.b, c0492k.c);
    }

    public static a30.C0484c M(double d2, double d3, double d4) {
        double d5 = 4.0d * d2;
        double d6 = d2 + (15.0d * d3) + (d4 * 3.0d);
        double d7 = d5 / d6;
        double d8 = (9.0d * d3) / d6;
        double dV = (V(d3 / 100.0d) * 116.0d) - 16.0d;
        double d9 = 13.0d * dV;
        return new a30.C0484c(dV, d9 * (d7 - 0.19783982482140777d), d9 * (d8 - 0.46833630293240974d));
    }

    public static a30.C0484c N(a30.C0492k c0492k) {
        return M(c0492k.a, c0492k.b, c0492k.c);
    }

    public static a30.C0491j O(double d2, double d3, double d4) {
        return new a30.C0491j(java.lang.Math.sqrt(d3) * 10.0d, d3 == 0.0d ? 0.0d : (((1.02d * d2) - d3) / java.lang.Math.sqrt(d3)) * 17.5d, d3 != 0.0d ? ((d3 - (0.847d * d4)) / java.lang.Math.sqrt(d3)) * 7.0d : 0.0d);
    }

    public static a30.C0491j P(a30.C0492k c0492k) {
        return O(c0492k.a, c0492k.b, c0492k.c);
    }

    public static int Q(double d2, double d3, double d4) {
        double d5 = d2 / 100.0d;
        double d6 = d3 / 100.0d;
        double d7 = d4 / 100.0d;
        double d8 = (3.2404542d * d5) + ((-1.5371385d) * d6) + ((-0.4985314d) * d7);
        double d9 = ((-0.969266d) * d5) + (1.8760108d * d6) + (0.041556d * d7);
        double d10 = (d5 * 0.0556434d) + (d6 * (-0.2040259d)) + (d7 * 1.0572252d);
        return H(U(d8) * 255.0d, U(d9) * 255.0d, U(d10) * 255.0d);
    }

    public static int R(a30.C0492k c0492k) {
        return Q(c0492k.a, c0492k.b, c0492k.c);
    }

    public static double S(double d2) {
        return d2 * d2 * d2;
    }

    public static double T(double d2) {
        return (d2 * 3.141592653589793d) / 180.0d;
    }

    public static double U(double d2) {
        return d2 > 0.0031308d ? (java.lang.Math.pow(d2, 0.4166666666666667d) * 1.055d) - 0.055d : d2 * 12.92d;
    }

    public static double V(double d2) {
        return d2 > 0.008856d ? java.lang.Math.pow(d2, 0.3333333333333333d) : (d2 * 7.787037d) + 0.13793103448275862d;
    }

    public static double W(double d2) {
        return (d2 * 180.0d) / 3.141592653589793d;
    }

    public static double X(double d2) {
        return d2 * d2;
    }

    public static double Y(double d2) {
        return d2 > 0.04045d ? java.lang.Math.pow((d2 + 0.055d) / 1.055d, 2.4d) : d2 / 12.92d;
    }

    public static double Z(double d2) {
        double dPow = java.lang.Math.pow(d2, 3.0d);
        return dPow > 0.008856d ? dPow : (d2 - 0.13793103448275862d) / 7.787037d;
    }

    public static a30.C0482a a(double d2, double d3, double d4) {
        return new a30.C0482a(d2, java.lang.Math.cos(T(d4)) * d3, java.lang.Math.sin(T(d4)) * d3);
    }

    public static a30.C0482a b(a30.C0483b c0483b) {
        return a(c0483b.a, c0483b.b, c0483b.c);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static a30.C0488g c(double d2, double d3, double d4) {
        double d5;
        double d6;
        double dLog = 100.0d / java.lang.Math.log(2.58d);
        double radians = java.lang.Math.toRadians(16.0d);
        double dLog2 = dLog * 1.0d * java.lang.Math.log((0.0158d * d2) + 1.0d);
        if (d3 != 0.0d || d4 != 0.0d) {
            double dCos = (java.lang.Math.cos(radians) * d3) + (java.lang.Math.sin(radians) * d4);
            double dCos2 = ((java.lang.Math.cos(radians) * d4) - (java.lang.Math.sin(radians) * d3)) * 0.7d;
            double dSqrt = java.lang.Math.sqrt((dCos * dCos) + (dCos2 * dCos2));
            if (dSqrt != 0.0d) {
                double d7 = dSqrt * 0.045d;
                double dLog3 = java.lang.Math.log(1.0d + d7) / d7;
                d5 = dLog3 * dCos2;
                d6 = dCos * dLog3;
            } else {
                d6 = 0.0d;
                d5 = 0.0d;
            }
        }
        return new a30.C0488g(dLog2, d6, d5);
    }

    public static a30.C0488g d(a30.C0482a c0482a) {
        return c(c0482a.a, c0482a.b, c0482a.c);
    }

    public static a30.C0488g e(double d2, double d3, double d4) {
        double dCos;
        double dSin;
        double dLog = 100.0d / java.lang.Math.log(1.39d);
        double radians = java.lang.Math.toRadians(26.0d);
        double dLog2 = (dLog / 1.0d) * java.lang.Math.log((0.0039d * d2) + 1.0d);
        if (d3 == 0.0d && d4 == 0.0d) {
            dCos = 0.0d;
            dSin = 0.0d;
        } else {
            double dCos2 = (java.lang.Math.cos(radians) * d3) + (java.lang.Math.sin(radians) * d4);
            double dCos3 = ((java.lang.Math.cos(radians) * d4) - (java.lang.Math.sin(radians) * d3)) * 0.83d;
            double dLog3 = java.lang.Math.log((java.lang.Math.sqrt((dCos2 * dCos2) + (dCos3 * dCos3)) * 0.075d) + 1.0d) / 0.0435d;
            double dAtan2 = java.lang.Math.atan2(dCos3, dCos2) + radians;
            dCos = java.lang.Math.cos(dAtan2) * dLog3;
            dSin = dLog3 * java.lang.Math.sin(dAtan2);
        }
        return new a30.C0488g(dLog2, dCos, dSin);
    }

    public static a30.C0488g f(a30.C0482a c0482a) {
        return e(c0482a.a, c0482a.b, c0482a.c);
    }

    public static int g(int i, int i2, int i3) {
        double d2 = (((i * 100.0d) / 255.0d) + 16.0d) / 116.0d;
        double d3 = d2 - (i3 / 200.0d);
        double dZ = (Z((i2 / 500.0d) + d2) * 95.047d) / 100.0d;
        double dZ2 = (Z(d2) * 100.0d) / 100.0d;
        double dZ3 = (Z(d3) * 108.883d) / 100.0d;
        return H(U((3.2406d * dZ) + ((-1.5372d) * dZ2) + ((-0.4986d) * dZ3)) * 255.0d, U(((-0.9689d) * dZ) + (1.8758d * dZ2) + (0.0415d * dZ3)) * 255.0d, U((dZ * 0.0557d) + (dZ2 * (-0.204d)) + (dZ3 * 1.057d)) * 255.0d);
    }

    public static a30.C0483b h(double d2, double d3, double d4) {
        double dAtan2 = java.lang.Math.atan2(d4, d3);
        return new a30.C0483b(d2, java.lang.Math.sqrt(X(d3) + X(d4)), dAtan2 > 0.0d ? java.lang.Math.toDegrees(dAtan2) : java.lang.Math.toDegrees(dAtan2) + 360.0d);
    }

    public static a30.C0483b i(a30.C0482a c0482a) {
        return h(c0482a.a, c0482a.b, c0482a.c);
    }

    public static a30.C0492k j(double d2, double d3, double d4) {
        double d5 = (d2 + 16.0d) / 116.0d;
        double d6 = (d3 / 500.0d) + d5;
        double d7 = d5 - (d4 / 200.0d);
        double dZ = Z(d5);
        return new a30.C0492k(Z(d6) * 95.047d, dZ * 100.0d, Z(d7) * 108.883d);
    }

    public static a30.C0492k k(a30.C0482a c0482a) {
        return j(c0482a.a, c0482a.b, c0482a.c);
    }

    public static a30.C0492k l(double d2, double d3, double d4) {
        double dZ = Z((16.0d + d2) / 116.0d);
        double d5 = d2 * 13.0d;
        double d6 = (d3 / d5) + 0.19783982482140777d;
        double d7 = (d4 / d5) + 0.46833630293240974d;
        double d8 = dZ * 100.0d;
        double d9 = 9.0d * d8;
        double d10 = (-(d9 * d6)) / (((d6 - 4.0d) * d7) - (d6 * d7));
        return new a30.C0492k(d10, d8, ((d9 - ((15.0d * d7) * d8)) - (d7 * d10)) / (d7 * 3.0d));
    }

    public static a30.C0492k m(a30.C0484c c0484c) {
        return l(c0484c.a, c0484c.b, c0484c.c);
    }

    public static a30.C0485d n(double d2, double d3, double d4, double d5) {
        double d6 = 1.0d - d5;
        return new a30.C0485d((d2 * d6) + d5, (d3 * d6) + d5, (d6 * d4) + d5);
    }

    public static a30.C0485d o(a30.C0486e c0486e) {
        return n(c0486e.a, c0486e.b, c0486e.c, c0486e.d);
    }

    public static int p(int i, int i2, int i3, int i4) {
        return s(n(i / 255.0d, i2 / 255.0d, i3 / 255.0d, i4 / 255.0d));
    }

    public static int q(int i, int i2, int i3, int i4) {
        return I(255 - (i + i4), 255 - (i2 + i4), 255 - (i3 + i4));
    }

    public static a30.C0486e r(a30.C0485d c0485d) {
        double d2;
        double d3;
        double d4;
        double d5 = c0485d.a;
        double d6 = c0485d.b;
        double d7 = c0485d.c;
        double d8 = d5 < 1.0d ? d5 : 1.0d;
        if (d6 < d8) {
            d8 = d6;
        }
        double d9 = d7 < d8 ? d7 : d8;
        if (d9 == 1.0d) {
            d2 = 0.0d;
            d3 = 0.0d;
            d4 = 0.0d;
        } else {
            double d10 = 1.0d - d9;
            d2 = (d5 - d9) / d10;
            d3 = (d6 - d9) / d10;
            d4 = (d7 - d9) / d10;
        }
        return new a30.C0486e(d2, d3, d4, d9);
    }

    public static int s(a30.C0485d c0485d) {
        return H((1.0d - c0485d.a) * 255.0d, (1.0d - c0485d.b) * 255.0d, (1.0d - c0485d.c) * 255.0d);
    }

    public static a30.C0482a t(double d2, double d3, double d4) {
        double dLog = 100.0d / java.lang.Math.log(2.58d);
        double radians = java.lang.Math.toRadians(16.0d);
        double dAtan2 = java.lang.Math.atan2(d4, d3);
        double dExp = (java.lang.Math.exp(((java.lang.Math.sqrt((d3 * d3) + (d4 * d4)) * 0.045d) * 1.0d) * 1.0d) - 1.0d) / 0.045d;
        double dCos = java.lang.Math.cos(dAtan2) * dExp;
        double dSin = (dExp * java.lang.Math.sin(dAtan2)) / 0.7d;
        return new a30.C0482a((java.lang.Math.exp((d2 * 1.0d) / dLog) - 1.0d) / 0.0158d, (java.lang.Math.cos(radians) * dCos) - (java.lang.Math.sin(radians) * dSin), (dCos * java.lang.Math.sin(radians)) + (dSin * java.lang.Math.cos(radians)));
    }

    public static a30.C0482a u(a30.C0488g c0488g) {
        return t(c0488g.a, c0488g.b, c0488g.c);
    }

    public static a30.C0482a v(double d2, double d3, double d4) {
        double dLog = 100.0d / java.lang.Math.log(1.39d);
        double radians = java.lang.Math.toRadians(26.0d);
        double dExp = (java.lang.Math.exp((d2 * 1.0d) / dLog) - 1.0d) / 0.0039d;
        double dAtan2 = java.lang.Math.atan2(d4, d3) - radians;
        double dExp2 = (java.lang.Math.exp(java.lang.Math.sqrt((d3 * d3) + (d4 * d4)) * 0.0435d) - 1.0d) / 0.075d;
        double dCos = java.lang.Math.cos(dAtan2) * dExp2;
        double dSin = (dExp2 * java.lang.Math.sin(dAtan2)) / 0.83d;
        return new a30.C0482a(dExp, (java.lang.Math.cos(radians) * dCos) - (java.lang.Math.sin(radians) * dSin), (dCos * java.lang.Math.sin(radians)) + (dSin * java.lang.Math.cos(radians)));
    }

    public static a30.C0482a w(a30.C0488g c0488g) {
        return v(c0488g.a, c0488g.b, c0488g.c);
    }

    public static int x(double d2, double d3, double d4) {
        double dB;
        double d5;
        double d6;
        if (d3 == 0.0d) {
            d6 = d4 * 255.0d;
            d5 = d6;
            dB = d5;
        } else {
            double d7 = d4 < 0.5d ? (d3 + 1.0d) * d4 : (d4 + d3) - (d3 * d4);
            double d8 = (2.0d * d4) - d7;
            double dB2 = B(d8, d7, d2 + 0.3333333333333333d) * 255.0d;
            double dB3 = B(d8, d7, d2) * 255.0d;
            dB = B(d8, d7, d2 - 0.3333333333333333d) * 255.0d;
            d5 = dB3;
            d6 = dB2;
        }
        return H(d6, d5, dB);
    }

    public static int y(a30.C0489h c0489h) {
        return x(c0489h.a, c0489h.b, c0489h.c);
    }

    public static int z(double d2, double d3, double d4) {
        double d5;
        double d6;
        double d7;
        if (d3 == 0.0d) {
            d5 = d4 * 255.0d;
            d7 = d5;
            d6 = d7;
        } else {
            double d8 = d2 * 6.0d;
            if (d8 == 6.0d) {
                d8 = 0.0d;
            }
            double dFloor = java.lang.Math.floor(d8);
            double d9 = (1.0d - d3) * d4;
            double d10 = d8 - dFloor;
            double d11 = (1.0d - (d3 * d10)) * d4;
            double d12 = (1.0d - ((1.0d - d10) * d3)) * d4;
            if (dFloor == 0.0d) {
                d11 = d12;
                d12 = d9;
            } else {
                if (dFloor == 1.0d) {
                    d12 = d9;
                    d9 = d11;
                } else {
                    if (dFloor != 2.0d) {
                        if (dFloor != 3.0d) {
                            if (dFloor == 4.0d) {
                                d11 = d9;
                                d9 = d12;
                            } else {
                                d12 = d11;
                                d11 = d9;
                            }
                        }
                        d12 = d4;
                    }
                    d5 = d9 * 255.0d;
                    d6 = d11 * 255.0d;
                    d7 = d12 * 255.0d;
                }
                d11 = d4;
                d5 = d9 * 255.0d;
                d6 = d11 * 255.0d;
                d7 = d12 * 255.0d;
            }
            d9 = d4;
            d5 = d9 * 255.0d;
            d6 = d11 * 255.0d;
            d7 = d12 * 255.0d;
        }
        return H(d5, d6, d7);
    }
}
