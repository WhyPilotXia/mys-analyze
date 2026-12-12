package i30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum d {
    ICNS_16x12_1BIT_IMAGE_AND_MASK("icm#", 16, 12, 1, true),
    ICNS_16x12_4BIT_IMAGE("icm4", 16, 12, 4, false),
    ICNS_16x12_8BIT_IMAGE("icm8", 16, 12, 8, false),
    ICNS_16x16_8BIT_MASK("s8mk", 16, 16, 8, true),
    ICNS_16x16_1BIT_IMAGE_AND_MASK("ics#", 16, 16, 1, true),
    ICNS_16x16_4BIT_IMAGE("ics4", 16, 16, 4, false),
    ICNS_16x16_8BIT_IMAGE("ics8", 16, 16, 8, false),
    ICNS_16x16_32BIT_IMAGE("is32", 16, 16, 32, false),
    ICNS_32x32_8BIT_MASK("l8mk", 32, 32, 8, true),
    ICNS_32x32_1BIT_IMAGE("ICON", 32, 32, 1, false),
    ICNS_32x32_1BIT_IMAGE_AND_MASK("ICN#", 32, 32, 1, true),
    ICNS_32x32_4BIT_IMAGE("icl4", 32, 32, 4, false),
    ICNS_32x32_8BIT_IMAGE("icl8", 32, 32, 8, false),
    ICNS_32x32_32BIT_IMAGE("il32", 32, 32, 32, false),
    ICNS_48x48_8BIT_MASK("h8mk", 48, 48, 8, true),
    ICNS_48x48_1BIT_IMAGE_AND_MASK("ich#", 48, 48, 1, true),
    ICNS_48x48_4BIT_IMAGE("ich4", 48, 48, 4, false),
    ICNS_48x48_8BIT_IMAGE("ich8", 48, 48, 8, false),
    ICNS_48x48_32BIT_IMAGE("ih32", 48, 48, 32, false),
    ICNS_128x128_8BIT_MASK("t8mk", 128, 128, 8, true),
    ICNS_128x128_32BIT_IMAGE("it32", 128, 128, 32, false),
    ICNS_16x16_32BIT_ARGB_IMAGE("icp4", 16, 16, 32, false),
    ICNS_32x32_32BIT_ARGB_IMAGE("icp5", 32, 32, 32, false),
    ICNS_64x64_32BIT_ARGB_IMAGE("icp6", 64, 64, 32, false),
    ICNS_128x128_32BIT_ARGB_IMAGE("ic07", 128, 128, 32, false),
    ICNS_256x256_32BIT_ARGB_IMAGE("ic08", 256, 256, 32, false),
    ICNS_512x512_32BIT_ARGB_IMAGE("ic09", 512, 512, 32, false),
    ICNS_1024x1024_32BIT_ARGB_IMAGE("ic10", 1024, 1024, 32, false),
    ICNS_32x32_2x_32BIT_ARGB_IMAGE("ic11", 32, 32, 32, false),
    ICNS_64x64_2x_32BIT_ARGB_IMAGE("ic12", 64, 64, 32, false),
    ICNS_256x256_2x_32BIT_ARGB_IMAGE("ic13", 256, 256, 32, false),
    ICNS_512x512_2x_32BIT_ARGB_IMAGE("ic14", 512, 512, 32, false);

    private static final i30.d[] ALL_IMAGE_TYPES;
    private static final i30.d[] ALL_MASK_TYPES;
    private final int bitsPerPixel;
    private final boolean hasMask;
    private final int height;
    private final int type;
    private final int width;

    static {
        i30.d dVar = ICNS_16x12_1BIT_IMAGE_AND_MASK;
        i30.d dVar2 = ICNS_16x12_4BIT_IMAGE;
        i30.d dVar3 = ICNS_16x12_8BIT_IMAGE;
        i30.d dVar4 = ICNS_16x16_8BIT_MASK;
        i30.d dVar5 = ICNS_16x16_1BIT_IMAGE_AND_MASK;
        i30.d dVar6 = ICNS_16x16_4BIT_IMAGE;
        i30.d dVar7 = ICNS_16x16_8BIT_IMAGE;
        i30.d dVar8 = ICNS_16x16_32BIT_IMAGE;
        i30.d dVar9 = ICNS_32x32_8BIT_MASK;
        i30.d dVar10 = ICNS_32x32_1BIT_IMAGE;
        i30.d dVar11 = ICNS_32x32_1BIT_IMAGE_AND_MASK;
        i30.d dVar12 = ICNS_32x32_4BIT_IMAGE;
        i30.d dVar13 = ICNS_32x32_8BIT_IMAGE;
        i30.d dVar14 = ICNS_32x32_32BIT_IMAGE;
        i30.d dVar15 = ICNS_48x48_8BIT_MASK;
        i30.d dVar16 = ICNS_48x48_1BIT_IMAGE_AND_MASK;
        i30.d dVar17 = ICNS_48x48_4BIT_IMAGE;
        i30.d dVar18 = ICNS_48x48_8BIT_IMAGE;
        i30.d dVar19 = ICNS_48x48_32BIT_IMAGE;
        i30.d dVar20 = ICNS_128x128_8BIT_MASK;
        ALL_IMAGE_TYPES = new i30.d[]{dVar, dVar2, dVar3, dVar5, dVar6, dVar7, dVar8, dVar10, dVar11, dVar12, dVar13, dVar14, dVar16, dVar17, dVar18, dVar19, ICNS_128x128_32BIT_IMAGE, ICNS_16x16_32BIT_ARGB_IMAGE, ICNS_32x32_32BIT_ARGB_IMAGE, ICNS_64x64_32BIT_ARGB_IMAGE, ICNS_128x128_32BIT_ARGB_IMAGE, ICNS_256x256_32BIT_ARGB_IMAGE, ICNS_512x512_32BIT_ARGB_IMAGE, ICNS_1024x1024_32BIT_ARGB_IMAGE, ICNS_32x32_2x_32BIT_ARGB_IMAGE, ICNS_64x64_2x_32BIT_ARGB_IMAGE, ICNS_256x256_2x_32BIT_ARGB_IMAGE, ICNS_512x512_2x_32BIT_ARGB_IMAGE};
        ALL_MASK_TYPES = new i30.d[]{dVar, dVar5, dVar4, dVar11, dVar9, dVar16, dVar15, dVar20};
    }

    d(java.lang.String str, int i, int i2, int i3, boolean z) {
        this.type = typeAsInt(str);
        this.width = i;
        this.height = i2;
        this.bitsPerPixel = i3;
        this.hasMask = z;
    }

    public static java.lang.String describeType(int i) {
        return new java.lang.String(new byte[]{(byte) ((i >> 24) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 8) & 255), (byte) (i & 255)}, java.nio.charset.StandardCharsets.US_ASCII);
    }

    public static i30.d find1BPPMaskType(i30.d dVar) {
        for (i30.d dVar2 : ALL_MASK_TYPES) {
            if (dVar2.getBitsPerPixel() == 1 && dVar2.getWidth() == dVar.getWidth() && dVar2.getHeight() == dVar.getHeight()) {
                return dVar2;
            }
        }
        return null;
    }

    public static i30.d find8BPPMaskType(i30.d dVar) {
        for (i30.d dVar2 : ALL_MASK_TYPES) {
            if (dVar2.getBitsPerPixel() == 8 && dVar2.getWidth() == dVar.getWidth() && dVar2.getHeight() == dVar.getHeight()) {
                return dVar2;
            }
        }
        return null;
    }

    public static i30.d findAnyType(int i) {
        for (i30.d dVar : ALL_IMAGE_TYPES) {
            if (dVar.getType() == i) {
                return dVar;
            }
        }
        for (i30.d dVar2 : ALL_MASK_TYPES) {
            if (dVar2.getType() == i) {
                return dVar2;
            }
        }
        return null;
    }

    public static i30.d findImageType(int i) {
        for (i30.d dVar : ALL_IMAGE_TYPES) {
            if (dVar.getType() == i) {
                return dVar;
            }
        }
        return null;
    }

    public static int typeAsInt(java.lang.String str) {
        byte[] bytes = str.getBytes(java.nio.charset.StandardCharsets.US_ASCII);
        if (bytes.length != 4) {
            throw new java.lang.IllegalArgumentException("Invalid ICNS type");
        }
        return (bytes[3] & v60.C1740a.b) | ((bytes[0] & v60.C1740a.b) << 24) | ((bytes[1] & v60.C1740a.b) << 16) | ((bytes[2] & v60.C1740a.b) << 8);
    }

    public int getBitsPerPixel() {
        return this.bitsPerPixel;
    }

    public int getHeight() {
        return this.height;
    }

    public int getType() {
        return this.type;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean hasMask() {
        return this.hasMask;
    }

    @Override // java.lang.Enum
    public java.lang.String toString() {
        return i30.d.class.getName() + "[width=" + this.width + ",height=" + this.height + ",bpp=" + this.bitsPerPixel + ",hasMask=" + this.hasMask + "]";
    }
}
