package M30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class l {
    public final boolean a;

    public l(boolean z) {
        this.a = z;
    }

    public java.util.Map<java.lang.Integer, M30.b> a(java.awt.image.BufferedImage bufferedImage, int i) {
        for (int i2 = 0; i2 < 8; i2++) {
            int i3 = 255 & (255 << i2);
            int i4 = (i3 << 24) | (i3 << 8) | i3 | (i3 << 16);
            L30.a.c("mask(" + i2 + "): " + i4 + " (" + java.lang.Integer.toHexString(i4) + ")");
            java.util.Map<java.lang.Integer, M30.b> mapB = b(bufferedImage, Integer.MAX_VALUE, i4);
            if (mapB != null) {
                return mapB;
            }
        }
        throw new java.lang.Error("");
    }

    public final java.util.Map<java.lang.Integer, M30.b> b(java.awt.image.BufferedImage bufferedImage, int i, int i2) {
        java.util.HashMap map = new java.util.HashMap();
        int width = bufferedImage.getWidth();
        int height = bufferedImage.getHeight();
        int[] iArr = new int[width];
        for (int i3 = 0; i3 < height; i3++) {
            bufferedImage.getRGB(0, i3, width, 1, iArr, 0, width);
            for (int i4 = 0; i4 < width; i4++) {
                int i5 = iArr[i4];
                if (this.a) {
                    i5 &= X50.r.q;
                }
                int i6 = i5 & i2;
                M30.b bVar = (M30.b) map.get(java.lang.Integer.valueOf(i6));
                if (bVar == null) {
                    bVar = new M30.b(i6);
                    map.put(java.lang.Integer.valueOf(i6), bVar);
                    if (map.size() > i) {
                        return null;
                    }
                }
                bVar.b++;
            }
        }
        return map;
    }

    public M30.n c(java.awt.image.BufferedImage bufferedImage, int i, M30.j jVar) throws Z20.i {
        java.util.Map<java.lang.Integer, M30.b> mapA = a(bufferedImage, i);
        int size = mapA.size();
        int i2 = 0;
        if (size <= i) {
            L30.a.c("lossless palette: " + size);
            int[] iArr = new int[size];
            java.util.ArrayList arrayList = new java.util.ArrayList(mapA.values());
            while (i2 < arrayList.size()) {
                int i3 = ((M30.b) arrayList.get(i2)).a;
                iArr[i2] = i3;
                if (this.a) {
                    iArr[i2] = i3 | (-16777216);
                }
                i2++;
            }
            return new M30.q(iArr);
        }
        L30.a.c("discrete colors: " + size);
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        M30.d dVar = new M30.d(new java.util.ArrayList(mapA.values()), this.a);
        arrayList2.add(dVar);
        while (arrayList2.size() < i && jVar.a(arrayList2, this.a)) {
        }
        int size2 = arrayList2.size();
        L30.a.c("palette size: " + size2);
        int[] iArr2 = new int[size2];
        while (i2 < arrayList2.size()) {
            M30.d dVar2 = arrayList2.get(i2);
            iArr2[i2] = dVar2.c();
            dVar2.b = i2;
            if (dVar2.b().isEmpty()) {
                throw new Z20.i("empty color_group: " + dVar2);
            }
            i2++;
        }
        if (size2 <= size) {
            return new M30.k(dVar, iArr2);
        }
        throw new Z20.i("palette_size > discrete_colors");
    }
}
