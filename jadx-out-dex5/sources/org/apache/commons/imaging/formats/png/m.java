package org.apache.commons.imaging.formats.png;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class m {
    public final java.lang.String a;
    public final java.lang.String b;

    public static class a extends org.apache.commons.imaging.formats.png.m {
        public final java.lang.String c;
        public final java.lang.String d;

        public a(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4) {
            super(str, str2);
            this.c = str3;
            this.d = str4;
        }
    }

    public static class b extends org.apache.commons.imaging.formats.png.m {
        public b(java.lang.String str, java.lang.String str2) {
            super(str, str2);
        }
    }

    public static class c extends org.apache.commons.imaging.formats.png.m {
        public c(java.lang.String str, java.lang.String str2) {
            super(str, str2);
        }
    }

    public m(java.lang.String str, java.lang.String str2) {
        this.a = str;
        this.b = str2;
    }
}
