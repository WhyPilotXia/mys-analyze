package org.apache.commons.compress.archivers.zip;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum g0 {
    STORED(0),
    UNSHRINKING(1),
    EXPANDING_LEVEL_1(2),
    EXPANDING_LEVEL_2(3),
    EXPANDING_LEVEL_3(4),
    EXPANDING_LEVEL_4(5),
    IMPLODING(6),
    TOKENIZATION(7),
    DEFLATED(8),
    ENHANCED_DEFLATED(9),
    PKWARE_IMPLODING(10),
    BZIP2(12),
    LZMA(14),
    XZ(95),
    JPEG(96),
    WAVPACK(97),
    PPMD(98),
    AES_ENCRYPTED(99),
    UNKNOWN;

    static final int UNKNOWN_CODE = -1;
    private static final java.util.Map<java.lang.Integer, org.apache.commons.compress.archivers.zip.g0> codeToEnum;
    private final int code;

    static {
        java.util.HashMap map = new java.util.HashMap();
        for (org.apache.commons.compress.archivers.zip.g0 g0Var : values()) {
            map.put(java.lang.Integer.valueOf(g0Var.getCode()), g0Var);
        }
        codeToEnum = java.util.Collections.unmodifiableMap(map);
    }

    g0() {
        this(-1);
    }

    public static org.apache.commons.compress.archivers.zip.g0 getMethodByCode(int i) {
        return codeToEnum.get(java.lang.Integer.valueOf(i));
    }

    public int getCode() {
        return this.code;
    }

    g0(int i) {
        this.code = i;
    }
}
