package v20;

/* renamed from: v20.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1644c {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public long i;
    public long j;
    public long k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public java.lang.String t;
    public java.lang.String u;
    public byte[][] v;

    /* renamed from: v20.c$a */
    public static class a {
        public static final int a = 0;
        public static final int b = 1;
        public static final int c = 2;
        public static final int d = 3;
        public static final int e = 4;
        public static final int f = 5;
    }

    /* renamed from: v20.c$b */
    public static class b {
        public static final int a = 1;
        public static final int b = 4;
        public static final int c = 8;
        public static final int d = 16;
        public static final int e = 32;
    }

    /* renamed from: v20.c$c, reason: collision with other inner class name */
    public static class C0178c {
        public static final int a = 0;
        public static final int b = 1;
        public static final int c = 2;
        public static final int d = 3;
        public static final int e = 4;
        public static final int f = 8;
        public static final int g = 9;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        v20.C1644c c1644c = (v20.C1644c) obj;
        return this.a == c1644c.a && this.b == c1644c.b && this.c == c1644c.c && this.d == c1644c.d && this.e == c1644c.e && this.f == c1644c.f && this.g == c1644c.g && this.h == c1644c.h && this.i == c1644c.i && this.j == c1644c.j && this.k == c1644c.k && this.l == c1644c.l && this.m == c1644c.m && this.n == c1644c.n && this.o == c1644c.o && this.p == c1644c.p && this.q == c1644c.q && this.r == c1644c.r && this.s == c1644c.s && java.util.Objects.equals(this.t, c1644c.t) && java.util.Objects.equals(this.u, c1644c.u) && java.util.Arrays.deepEquals(this.v, c1644c.v);
    }

    public int hashCode() {
        java.lang.String str = this.t;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public java.lang.String toString() {
        return "LocalFileHeader [archiverVersionNumber=" + this.a + ", minVersionToExtract=" + this.b + ", hostOS=" + this.c + ", arjFlags=" + this.d + ", method=" + this.e + ", fileType=" + this.f + ", reserved=" + this.g + ", dateTimeModified=" + this.h + ", compressedSize=" + this.i + ", originalSize=" + this.j + ", originalCrc32=" + this.k + ", fileSpecPosition=" + this.l + ", fileAccessMode=" + this.m + ", firstChapter=" + this.n + ", lastChapter=" + this.o + ", extendedFilePosition=" + this.p + ", dateTimeAccessed=" + this.q + ", dateTimeCreated=" + this.r + ", originalSizeEvenForVolumes=" + this.s + ", name=" + this.t + ", comment=" + this.u + ", extendedHeaders=" + java.util.Arrays.toString(this.v) + "]";
    }
}
