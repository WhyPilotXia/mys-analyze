package org.apache.commons.compress.archivers.zip;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class O extends java.util.zip.ZipException {
    public static final long a = 20110809;
    public static final java.lang.String b = "Number of the disk of End Of Central Directory exceeds the limit of 65535.";
    public static final java.lang.String c = "Number of the disk with the start of Central Directory exceeds the limit of 65535.";
    public static final java.lang.String d = "Number of entries on this disk exceeds the limit of 65535.";
    public static final java.lang.String e = "The size of the entire central directory exceeds the limit of 4GByte.";
    public static final java.lang.String f = "Archive's size exceeds the limit of 4GByte.";
    public static final java.lang.String g = "Archive contains more than 65535 entries.";

    public O(java.lang.String str) {
        super(str);
    }

    public static java.lang.String a(org.apache.commons.compress.archivers.zip.P p) {
        return p.getName() + "'s size exceeds the limit of 4GByte.";
    }
}
