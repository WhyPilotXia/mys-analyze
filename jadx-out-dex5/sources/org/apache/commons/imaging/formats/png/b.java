package org.apache.commons.imaging.formats.png;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum b {
    IHDR,
    PLTE,
    IDAT,
    IEND,
    tRNS,
    cHRM,
    gAMA,
    iCCP,
    sBIT,
    sRGB,
    tEXt,
    zTXt,
    iTXt,
    bKGD,
    hIST,
    pHYs,
    sCAL,
    sPLT,
    tIME;

    final byte[] array;
    final int value;

    b() {
        char[] charArray = name().toCharArray();
        this.array = name().getBytes(java.nio.charset.StandardCharsets.UTF_8);
        this.value = b30.C0522d.a(charArray[0], charArray[1], charArray[2], charArray[3]);
    }
}
