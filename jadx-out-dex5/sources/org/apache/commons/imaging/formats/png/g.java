package org.apache.commons.imaging.formats.png;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum g {
    GREYSCALE(0, true, false, 1, new int[]{1, 2, 4, 8, 16}),
    TRUE_COLOR(2, false, false, 3, new int[]{8, 16}),
    INDEXED_COLOR(3, false, false, 1, new int[]{1, 2, 4, 8}),
    GREYSCALE_WITH_ALPHA(4, true, true, 2, new int[]{8, 16}),
    TRUE_COLOR_WITH_ALPHA(6, false, true, 4, new int[]{8, 16});

    private final int[] allowedBitDepths;
    private final boolean alpha;
    private final boolean greyscale;
    private final int samplesPerPixel;
    private final int value;

    g(int i, boolean z, boolean z2, int i2, int[] iArr) {
        this.value = i;
        this.greyscale = z;
        this.alpha = z2;
        this.samplesPerPixel = i2;
        this.allowedBitDepths = iArr;
    }

    public static org.apache.commons.imaging.formats.png.g getColorType(int i) {
        for (org.apache.commons.imaging.formats.png.g gVar : values()) {
            if (gVar.value == i) {
                return gVar;
            }
        }
        return null;
    }

    public int getSamplesPerPixel() {
        return this.samplesPerPixel;
    }

    public int getValue() {
        return this.value;
    }

    public boolean hasAlpha() {
        return this.alpha;
    }

    public boolean isBitDepthAllowed(int i) {
        return java.util.Arrays.binarySearch(this.allowedBitDepths, i) >= 0;
    }

    public boolean isGreyscale() {
        return this.greyscale;
    }

    public static org.apache.commons.imaging.formats.png.g getColorType(boolean z, boolean z2) {
        if (z2) {
            if (z) {
                return GREYSCALE_WITH_ALPHA;
            }
            return GREYSCALE;
        }
        if (z) {
            return TRUE_COLOR_WITH_ALPHA;
        }
        return TRUE_COLOR;
    }
}
