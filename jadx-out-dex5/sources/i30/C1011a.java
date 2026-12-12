package i30;

/* renamed from: i30.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1011a {
    public static final int[] a = {-1, -199931, -39934, -2291706, -915324, -12189531, -16777004, -16602134, -14698732, -16751599, -11129851, -7311046, -4144960, -8355712, -12566464, -16777216};
    public static final int[] b = {-1, -52, org.chromium.net.M.j4, org.chromium.net.M.a5, org.chromium.net.M.N5, -256, -13057, -13108, -13159, -13210, -13261, -13312, -26113, -26164, -26215, -26266, -26317, -26368, -39169, -39220, -39271, -39322, -39373, -39424, -52225, -52276, -52327, -52378, -52429, -52480, -65281, -65332, -65383, -65434, -65485, -65536, -3342337, -3342388, -3342439, -3342490, -3342541, -3342592, -3355393, -3355444, -3355495, -3355546, -3355597, -3355648, -3368449, -3368500, -3368551, -3368602, -3368653, -3368704, -3381505, -3381556, -3381607, -3381658, -3381709, -3381760, -3394561, -3394612, -3394663, -3394714, -3394765, -3394816, -3407617, -3407668, -3407719, -3407770, -3407821, -3407872, -6684673, -6684724, -6684775, -6684826, -6684877, -6684928, -6697729, -6697780, -6697831, -6697882, -6697933, -6697984, -6710785, -6710836, -6710887, -6710938, -6710989, -6711040, -6723841, -6723892, -6723943, -6723994, -6724045, -6724096, -6736897, -6736948, -6736999, -6737050, -6737101, -6737152, -6749953, -6750004, -6750055, -6750106, -6750157, -6750208, -10027009, -10027060, -10027111, -10027162, -10027213, -10027264, -10040065, -10040116, -10040167, -10040218, -10040269, -10040320, -10053121, -10053172, -10053223, -10053274, -10053325, -10053376, -10066177, -10066228, -10066279, -10066330, -10066381, -10066432, -10079233, -10079284, -10079335, -10079386, -10079437, -10079488, -10092289, -10092340, -10092391, -10092442, -10092493, -10092544, -13369345, -13369396, -13369447, -13369498, -13369549, -13369600, -13382401, -13382452, -13382503, -13382554, -13382605, -13382656, -13395457, -13395508, -13395559, -13395610, -13395661, -13395712, -13408513, -13408564, -13408615, -13408666, -13408717, -13408768, -13421569, -13421620, -13421671, -13421722, -13421773, -13421824, -13434625, -13434676, -13434727, -13434778, -13434829, -13434880, -16711681, -16711732, -16711783, -16711834, -16711885, -16711936, -16724737, -16724788, -16724839, -16724890, -16724941, -16724992, -16737793, -16737844, -16737895, -16737946, -16737997, -16738048, -16750849, -16750900, -16750951, -16751002, -16751053, -16751104, -16763905, -16763956, -16764007, -16764058, -16764109, -16764160, -16776961, -16777012, -16777063, -16777114, -16777165, -1179648, -2293760, -4521984, -5636096, -7864320, -8978432, -11206656, -12320768, -14548992, -15663104, -16716288, -16720640, -16729344, -16733696, -16742400, -16746752, -16755456, -16759808, -16768512, -16772864, -16776978, -16776995, -16777029, -16777046, -16777080, -16777097, -16777131, -16777148, -16777182, -16777199, -1118482, -2236963, -4473925, -5592406, -7829368, -8947849, -11184811, -12303292, -14540254, -15658735, -16777216};

    public static void a(byte[] bArr, b30.j jVar) throws Z20.h {
        int iH = ((jVar.h() * jVar.d()) + 7) / 8;
        if (bArr.length < iH * 2) {
            throw new Z20.h("1 BPP mask underrun parsing ICNS file");
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < jVar.d(); i3++) {
            for (int i4 = 0; i4 < jVar.h(); i4++) {
                int i5 = 255;
                if (i == 0) {
                    i2 = bArr[iH] & v60.C1740a.b;
                    iH++;
                    i = 8;
                }
                if ((i2 & 128) == 0) {
                    i5 = 0;
                }
                i2 <<= 1;
                i--;
                jVar.j(i4, i3, (i5 << 24) | (16777215 & jVar.e(i4, i3)));
            }
        }
    }

    public static void b(byte[] bArr, b30.j jVar) {
        for (int i = 0; i < jVar.d(); i++) {
            for (int i2 = 0; i2 < jVar.h(); i2++) {
                jVar.j(i2, i, ((bArr[(jVar.h() * i) + i2] & 255) << 24) | (16777215 & jVar.e(i2, i)));
            }
        }
    }

    public static void c(i30.d dVar, byte[] bArr, b30.j jVar) {
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < dVar.getHeight(); i4++) {
            for (int i5 = 0; i5 < dVar.getWidth(); i5++) {
                if (i2 == 0) {
                    i3 = bArr[i] & v60.C1740a.b;
                    i2 = 8;
                    i++;
                }
                int i6 = (i3 & 128) != 0 ? -16777216 : -1;
                i3 <<= 1;
                i2--;
                jVar.j(i5, i4, i6);
            }
        }
    }

    public static void d(i30.d dVar, byte[] bArr, b30.j jVar) {
        for (int i = 0; i < dVar.getHeight(); i++) {
            for (int i2 = 0; i2 < dVar.getWidth(); i2++) {
                jVar.j(i2, i, ((bArr[(((dVar.getWidth() * i) + i2) * 4) + 1] & 255) << 16) | (-16777216) | ((bArr[(((dVar.getWidth() * i) + i2) * 4) + 2] & 255) << 8) | (bArr[(((dVar.getWidth() * i) + i2) * 4) + 3] & 255));
            }
        }
    }

    public static void e(i30.d dVar, byte[] bArr, b30.j jVar) {
        int i;
        int i2 = 0;
        boolean z = false;
        for (int i3 = 0; i3 < dVar.getHeight(); i3++) {
            for (int i4 = 0; i4 < dVar.getWidth(); i4++) {
                if (z) {
                    i = bArr[i2] & 15;
                    i2++;
                } else {
                    i = (bArr[i2] >> 4) & 15;
                }
                z = !z;
                jVar.j(i4, i3, a[i]);
            }
        }
    }

    public static void f(i30.d dVar, byte[] bArr, b30.j jVar) {
        for (int i = 0; i < dVar.getHeight(); i++) {
            for (int i2 = 0; i2 < dVar.getWidth(); i2++) {
                jVar.j(i2, i, b[bArr[(dVar.getWidth() * i) + i2] & v60.C1740a.b]);
            }
        }
    }

    public static java.util.List<java.awt.image.BufferedImage> g(i30.C1012b.C0134b[] c0134bArr) throws Z20.h {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (int i = 0; i < c0134bArr.length; i++) {
            java.awt.image.BufferedImage bufferedImageH = h(c0134bArr, i);
            if (bufferedImageH != null) {
                arrayList.add(bufferedImageH);
            }
        }
        return arrayList;
    }

    public static java.awt.image.BufferedImage h(i30.C1012b.C0134b[] c0134bArr, int i) throws Z20.h {
        i30.C1012b.C0134b c0134b = c0134bArr[i];
        i30.d dVarFindImageType = i30.d.findImageType(c0134b.a);
        java.awt.image.BufferedImage bufferedImageI = null;
        if (dVarFindImageType == null) {
            return null;
        }
        if (dVarFindImageType != i30.d.ICNS_16x16_32BIT_ARGB_IMAGE && dVarFindImageType != i30.d.ICNS_32x32_32BIT_ARGB_IMAGE && dVarFindImageType != i30.d.ICNS_64x64_32BIT_ARGB_IMAGE && dVarFindImageType != i30.d.ICNS_128x128_32BIT_ARGB_IMAGE && dVarFindImageType != i30.d.ICNS_256x256_32BIT_ARGB_IMAGE && dVarFindImageType != i30.d.ICNS_512x512_32BIT_ARGB_IMAGE && dVarFindImageType != i30.d.ICNS_1024x1024_32BIT_ARGB_IMAGE && dVarFindImageType != i30.d.ICNS_32x32_2x_32BIT_ARGB_IMAGE && dVarFindImageType != i30.d.ICNS_64x64_2x_32BIT_ARGB_IMAGE && dVarFindImageType != i30.d.ICNS_256x256_2x_32BIT_ARGB_IMAGE && dVarFindImageType != i30.d.ICNS_512x512_2x_32BIT_ARGB_IMAGE) {
            return i(dVarFindImageType, c0134b, c0134bArr);
        }
        try {
            return Z20.l.o(c0134b.c);
        } catch (java.lang.Exception unused) {
            if (dVarFindImageType.getWidth() <= 32) {
                try {
                    bufferedImageI = i(dVarFindImageType, c0134b, c0134bArr);
                } catch (java.lang.Exception unused2) {
                }
            }
            return bufferedImageI == null ? new java.awt.image.BufferedImage(dVarFindImageType.getWidth(), dVarFindImageType.getHeight(), 2) : bufferedImageI;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static java.awt.image.BufferedImage i(i30.d dVar, i30.C1012b.C0134b c0134b, i30.C1012b.C0134b[] c0134bArr) throws Z20.h {
        i30.C1012b.C0134b c0134b2;
        int width = (((dVar.getWidth() * dVar.getHeight()) * dVar.getBitsPerPixel()) + 7) / 8;
        byte[] bArrA = c0134b.c;
        if (bArrA.length < width) {
            if (dVar.getBitsPerPixel() != 32) {
                throw new Z20.h("Short image data but not a 32 bit compressed type");
            }
            bArrA = i30.e.a(dVar.getWidth(), dVar.getHeight(), c0134b.c);
        }
        b30.j jVar = new b30.j(dVar.getWidth(), dVar.getHeight(), true);
        int bitsPerPixel = dVar.getBitsPerPixel();
        if (bitsPerPixel == 1) {
            c(dVar, bArrA, jVar);
        } else if (bitsPerPixel == 4) {
            e(dVar, bArrA, jVar);
        } else if (bitsPerPixel == 8) {
            f(dVar, bArrA, jVar);
        } else {
            if (bitsPerPixel != 32) {
                throw new Z20.h("Unsupported bit depth " + dVar.getBitsPerPixel());
            }
            d(dVar, bArrA, jVar);
        }
        if (!dVar.hasMask()) {
            i30.d dVarFind8BPPMaskType = i30.d.find8BPPMaskType(dVar);
            if (dVarFind8BPPMaskType != null) {
                for (i30.C1012b.C0134b c0134b3 : c0134bArr) {
                    if (c0134b3.a == dVarFind8BPPMaskType.getType()) {
                        c0134b2 = c0134b3;
                        break;
                    }
                }
                c0134b2 = null;
                if (c0134b2 != null) {
                    dVar = i30.d.find1BPPMaskType(dVar);
                    if (dVar != null) {
                        for (i30.C1012b.C0134b c0134b4 : c0134bArr) {
                            if (c0134b4.a == dVar.getType()) {
                                c0134b = c0134b4;
                                break;
                            }
                        }
                    }
                } else {
                    dVar = dVarFind8BPPMaskType;
                }
                c0134b = c0134b2;
            } else {
                c0134b2 = null;
                if (c0134b2 != null) {
                }
                c0134b = c0134b2;
            }
        }
        if (c0134b != null) {
            if (dVar.getBitsPerPixel() == 1) {
                a(c0134b.c, jVar);
            } else {
                if (dVar.getBitsPerPixel() != 8) {
                    throw new Z20.h("Unsupported mask bit depth " + dVar.getBitsPerPixel());
                }
                b(c0134b.c, jVar);
            }
        }
        return jVar.c();
    }
}
