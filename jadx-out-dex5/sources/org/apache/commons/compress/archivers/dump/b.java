package org.apache.commons.compress.archivers.dump;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class b {
    public static final int a = 1024;
    public static final int b = 10;
    public static final int c = 32;
    public static final int d = 60011;
    public static final int e = 60012;
    public static final int f = 424935705;
    public static final int g = 84446;
    public static final int h = 16;
    public static final int i = 64;

    public enum a {
        ZLIB(0),
        BZLIB(1),
        LZO(2);

        final int code;

        a(int i) {
            this.code = i;
        }

        public static org.apache.commons.compress.archivers.dump.b.a find(int i) {
            for (org.apache.commons.compress.archivers.dump.b.a aVar : values()) {
                if (aVar.code == i) {
                    return aVar;
                }
            }
            return null;
        }
    }

    /* renamed from: org.apache.commons.compress.archivers.dump.b$b, reason: collision with other inner class name */
    public enum EnumC0153b {
        TAPE(1),
        INODE(2),
        BITS(3),
        ADDR(4),
        END(5),
        CLRI(6);

        final int code;

        EnumC0153b(int i) {
            this.code = i;
        }

        public static org.apache.commons.compress.archivers.dump.b.EnumC0153b find(int i) {
            for (org.apache.commons.compress.archivers.dump.b.EnumC0153b enumC0153b : values()) {
                if (enumC0153b.code == i) {
                    return enumC0153b;
                }
            }
            return null;
        }
    }
}
