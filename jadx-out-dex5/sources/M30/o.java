package M30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class o {
    public static final java.util.logging.Logger a = java.util.logging.Logger.getLogger(M30.o.class.getName());
    public static final int b = 3;

    public static class a {
        public final M30.f a;
        public final M30.f b;

        public a(M30.f fVar, M30.f fVar2) {
            this.a = fVar;
            this.b = fVar2;
        }
    }

    public int a(java.awt.image.BufferedImage bufferedImage) {
        if (!bufferedImage.getColorModel().hasAlpha()) {
            return 0;
        }
        int width = bufferedImage.getWidth();
        int height = bufferedImage.getHeight();
        int i = -1;
        for (int i2 = 0; i2 < height; i2++) {
            for (int i3 = 0; i3 < width; i3++) {
                int rgb = bufferedImage.getRGB(i3, i2);
                if (((rgb >> 24) & 255) < 255) {
                    if (i < 0) {
                        i = rgb;
                    } else if (rgb != i) {
                        return 2;
                    }
                }
            }
        }
        return i < 0 ? 0 : 1;
    }

    public int b(int[] iArr) {
        int i = -1;
        for (int i2 : iArr) {
            if (((i2 >> 24) & 255) < 255) {
                if (i < 0) {
                    i = i2;
                } else if (i2 != i) {
                    return 2;
                }
            }
        }
        return i < 0 ? 0 : 1;
    }

    public final void c(java.util.List<M30.f> list, int i, int[] iArr, int i2) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        do {
            int i3 = -1;
            M30.f fVar = null;
            for (M30.f fVar2 : list) {
                if (!arrayList.contains(fVar2)) {
                    int i4 = fVar2.e;
                    if (fVar == null || i4 > i3) {
                        fVar = fVar2;
                        i3 = i4;
                    }
                }
            }
            if (fVar == null) {
                return;
            }
            java.util.logging.Logger logger = a;
            if (logger.isLoggable(java.util.logging.Level.FINEST)) {
                logger.finest("\tarea: " + i3);
            }
            M30.o.a aVarD = d(iArr, fVar, i2);
            if (aVarD != null) {
                list.remove(fVar);
                list.add(aVarD.a);
                list.add(aVarD.b);
            } else {
                arrayList.add(fVar);
            }
        } while (list.size() != i);
    }

    public final M30.o.a d(int[] iArr, M30.f fVar, int i) {
        java.util.ArrayList<M30.o.a> arrayList = new java.util.ArrayList();
        arrayList.addAll(e(iArr, fVar, 0, i));
        arrayList.addAll(e(iArr, fVar, 1, i));
        arrayList.addAll(e(iArr, fVar, 2, i));
        M30.o.a aVar = null;
        double d = Double.MAX_VALUE;
        for (M30.o.a aVar2 : arrayList) {
            M30.f fVar2 = aVar2.a;
            M30.f fVar3 = aVar2.b;
            int i2 = fVar2.e;
            int i3 = fVar3.e;
            double dAbs = java.lang.Math.abs(i2 - i3) / java.lang.Math.max(i2, i3);
            if (aVar == null || dAbs < d) {
                aVar = aVar2;
                d = dAbs;
            }
        }
        return aVar;
    }

    public final java.util.List<M30.o.a> e(int[] iArr, M30.f fVar, int i, int i2) {
        if (a.isLoggable(java.util.logging.Level.FINEST)) {
            fVar.b("trying (" + i + "): ");
        }
        int i3 = fVar.e;
        int[] iArr2 = fVar.a;
        int[] iArr3 = new int[iArr2.length];
        int i4 = 0;
        java.lang.System.arraycopy(iArr2, 0, iArr3, 0, iArr2.length);
        int[] iArr4 = fVar.b;
        int[] iArr5 = new int[iArr4.length];
        java.lang.System.arraycopy(iArr4, 0, iArr5, 0, iArr4.length);
        int i5 = fVar.a[i];
        int iG = 0;
        while (i5 != fVar.b[i] + 1) {
            iArr3[i] = i5;
            iArr5[i] = i5;
            iG = g(iArr, iArr3, iArr5, i2);
            i4 += iG;
            if (i4 >= i3 / 2) {
                break;
            }
            i5++;
        }
        int i6 = i4;
        M30.o.a aVarF = f(fVar, i, i2, i6, i5);
        M30.o.a aVarF2 = f(fVar, i, i2, i6 - iG, i5 - 1);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        if (aVarF != null) {
            arrayList.add(aVarF);
        }
        if (aVarF2 != null) {
            arrayList.add(aVarF2);
        }
        return arrayList;
    }

    public final M30.o.a f(M30.f fVar, int i, int i2, int i3, int i4) {
        java.util.logging.Logger logger = a;
        java.util.logging.Level level = java.util.logging.Level.FINEST;
        if (logger.isLoggable(level)) {
            fVar.b("trying (" + i + "): ");
        }
        int i5 = fVar.e;
        int[] iArr = fVar.a;
        if (i4 < iArr[i] || i4 >= fVar.b[i] || i3 < 1 || i3 >= i5) {
            return null;
        }
        int[] iArr2 = new int[iArr.length];
        java.lang.System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        int[] iArr3 = fVar.b;
        int[] iArr4 = new int[iArr3.length];
        java.lang.System.arraycopy(iArr3, 0, iArr4, 0, iArr3.length);
        iArr4[i] = i4;
        iArr2[i] = i4 + 1;
        if (logger.isLoggable(level)) {
            logger.finest("total: " + i5);
            logger.finest("first total: " + i3);
            logger.finest("second total: " + (i5 - i3));
            logger.finest("slice: " + i4);
        }
        return new M30.o.a(new M30.f(i3, i2, fVar.a, iArr4), new M30.f(i5 - i3, i2, iArr2, fVar.b));
    }

    public final int g(int[] iArr, int[] iArr2, int[] iArr3, int i) {
        int i2 = 0;
        for (int i3 = iArr2[2]; i3 <= iArr3[2]; i3++) {
            int i4 = i3 << (i * 2);
            for (int i5 = iArr2[1]; i5 <= iArr3[1]; i5++) {
                int i6 = i5 << i;
                for (int i7 = iArr2[0]; i7 <= iArr3[0]; i7++) {
                    i2 += iArr[i4 | i6 | i7];
                }
            }
        }
        return i2;
    }

    public boolean h(java.awt.image.BufferedImage bufferedImage) {
        return i(bufferedImage, 255);
    }

    public boolean i(java.awt.image.BufferedImage bufferedImage, int i) {
        int width = bufferedImage.getWidth();
        int height = bufferedImage.getHeight();
        if (!bufferedImage.getColorModel().hasAlpha()) {
            return false;
        }
        for (int i2 = 0; i2 < height; i2++) {
            for (int i3 = 0; i3 < width; i3++) {
                if (((bufferedImage.getRGB(i3, i2) >> 24) & 255) < i) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean j(java.awt.image.BufferedImage bufferedImage) {
        int width = bufferedImage.getWidth();
        int height = bufferedImage.getHeight();
        if (6 == bufferedImage.getColorModel().getColorSpace().getType()) {
            return true;
        }
        for (int i = 0; i < height; i++) {
            for (int i2 = 0; i2 < width; i2++) {
                int rgb = bufferedImage.getRGB(i2, i);
                int i3 = (rgb >> 16) & 255;
                int i4 = (rgb >> 8) & 255;
                int i5 = rgb & 255;
                if (i3 != i4 || i3 != i5) {
                    return false;
                }
            }
        }
        return true;
    }

    public M30.n k(java.awt.image.BufferedImage bufferedImage) {
        byte[] bArr = new byte[2097152];
        int width = bufferedImage.getWidth();
        int height = bufferedImage.getHeight();
        for (int i = 0; i < height; i++) {
            for (int i2 = 0; i2 < width; i2++) {
                int rgb = bufferedImage.getRGB(i2, i);
                int i3 = 2097151 & rgb;
                bArr[i3] = (byte) ((1 << ((rgb >> 21) & 7)) | bArr[i3]);
            }
        }
        int iBitCount = 0;
        for (int i4 = 0; i4 < 2097152; i4++) {
            iBitCount += java.lang.Integer.bitCount(bArr[i4] & v60.C1740a.b);
        }
        java.util.logging.Logger logger = a;
        if (logger.isLoggable(java.util.logging.Level.FINEST)) {
            logger.finest("Used colors: " + iBitCount);
        }
        int[] iArr = new int[iBitCount];
        int i5 = 0;
        for (int i6 = 0; i6 < 2097152; i6++) {
            int i7 = bArr[i6] & v60.C1740a.b;
            int i8 = 128;
            for (int i9 = 0; i9 < 8; i9++) {
                int i10 = i7 & i8;
                i8 >>>= 1;
                if (i10 > 0) {
                    iArr[i5] = ((7 - i9) << 21) | i6;
                    i5++;
                }
            }
        }
        java.util.Arrays.sort(iArr);
        return new M30.q(iArr);
    }

    public M30.q l(java.awt.image.BufferedImage bufferedImage, int i) {
        java.util.HashSet hashSet = new java.util.HashSet();
        int width = bufferedImage.getWidth();
        int height = bufferedImage.getHeight();
        int i2 = 0;
        for (int i3 = 0; i3 < height; i3++) {
            for (int i4 = 0; i4 < width; i4++) {
                if (hashSet.add(java.lang.Integer.valueOf(bufferedImage.getRGB(i4, i3) & X50.r.q)) && hashSet.size() > i) {
                    return null;
                }
            }
        }
        int[] iArr = new int[hashSet.size()];
        java.util.Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            iArr[i2] = ((java.lang.Integer) it.next()).intValue();
            i2++;
        }
        java.util.Arrays.sort(iArr);
        return new M30.q(iArr);
    }

    public M30.n m(java.awt.image.BufferedImage bufferedImage, int i) {
        int[] iArr = new int[x60.c.s];
        int width = bufferedImage.getWidth();
        int height = bufferedImage.getHeight();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        int i2 = width * height;
        M30.f fVar = new M30.f(i2, 6);
        arrayList.add(fVar);
        java.util.logging.Logger logger = a;
        if (logger.isLoggable(java.util.logging.Level.FINEST)) {
            logger.finest("pre total: " + g(iArr, fVar.a, fVar.b, 6));
        }
        for (int i3 = 0; i3 < height; i3++) {
            for (int i4 = 0; i4 < width; i4++) {
                int iO = o(bufferedImage.getRGB(i4, i3), 6);
                iArr[iO] = iArr[iO] + 1;
            }
        }
        java.util.logging.Logger logger2 = a;
        java.util.logging.Level level = java.util.logging.Level.FINEST;
        if (logger2.isLoggable(level)) {
            logger2.finest("all total: " + g(iArr, fVar.a, fVar.b, 6));
            logger2.finest("width * height: " + i2);
        }
        c(arrayList, i, iArr, 6);
        if (logger2.isLoggable(level)) {
            logger2.finest("subsets: " + arrayList.size());
            logger2.finest("width*height: " + i2);
        }
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            M30.f fVar2 = arrayList.get(i5);
            fVar2.f(iArr);
            if (a.isLoggable(java.util.logging.Level.FINEST)) {
                fVar2.b(i5 + ": ");
            }
        }
        arrayList.sort(M30.f.i);
        return new M30.p(arrayList, 6);
    }

    public M30.n n(java.awt.image.BufferedImage bufferedImage, boolean z, int i) throws Z20.i {
        return new M30.l(!z).c(bufferedImage, i, new M30.i());
    }

    public final int o(int i, int i2) {
        int i3 = (1 << i2) - 1;
        int i4 = 0;
        for (int i5 = 0; i5 < 3; i5++) {
            int i6 = i & 255;
            i >>= 8;
            i4 = (i4 << i2) | ((i6 >> (8 - i2)) & i3);
        }
        return i4;
    }
}
