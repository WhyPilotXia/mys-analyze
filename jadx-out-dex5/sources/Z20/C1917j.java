package z20;

/* renamed from: z20.j, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1917j {
    public static final z20.C1917j[] j = new z20.C1917j[0];
    public z20.C1913f[] a;
    public long b;
    public long c;
    public z20.C1910c[] d;
    public long[] e;
    public long[] f;
    public boolean g;
    public long h;
    public int i;

    public int a(int i) {
        if (this.d == null) {
            return -1;
        }
        int i2 = 0;
        while (true) {
            z20.C1910c[] c1910cArr = this.d;
            if (i2 >= c1910cArr.length) {
                return -1;
            }
            if (c1910cArr[i2].a == i) {
                return i2;
            }
            i2++;
        }
    }

    public int b(int i) {
        if (this.d == null) {
            return -1;
        }
        int i2 = 0;
        while (true) {
            z20.C1910c[] c1910cArr = this.d;
            if (i2 >= c1910cArr.length) {
                return -1;
            }
            if (c1910cArr[i2].b == i) {
                return i2;
            }
            i2++;
        }
    }

    public java.lang.Iterable<z20.C1913f> c() throws java.io.IOException {
        z20.C1913f[] c1913fArr;
        int iB;
        long[] jArr = this.e;
        if (jArr == null || (c1913fArr = this.a) == null || jArr.length == 0 || c1913fArr.length == 0) {
            return java.util.Collections.emptyList();
        }
        java.util.LinkedList linkedList = new java.util.LinkedList();
        long j2 = this.e[0];
        loop0: while (true) {
            for (int i = (int) j2; i >= 0; i = -1) {
                z20.C1913f[] c1913fArr2 = this.a;
                if (i >= c1913fArr2.length) {
                    break loop0;
                }
                if (linkedList.contains(c1913fArr2[i])) {
                    throw new java.io.IOException("folder uses the same coder more than once in coder chain");
                }
                linkedList.addLast(this.a[i]);
                iB = b(i);
                if (iB != -1) {
                    break;
                }
            }
            j2 = this.d[iB].a;
        }
        return linkedList;
    }

    public long d() {
        long j2 = this.c;
        if (j2 == 0) {
            return 0L;
        }
        for (int i = ((int) j2) - 1; i >= 0; i--) {
            if (b(i) < 0) {
                return this.f[i];
            }
        }
        return 0L;
    }

    public long e(z20.C1913f c1913f) {
        if (this.a == null) {
            return 0L;
        }
        int i = 0;
        while (true) {
            z20.C1913f[] c1913fArr = this.a;
            if (i >= c1913fArr.length) {
                return 0L;
            }
            if (c1913fArr[i] == c1913f) {
                return this.f[i];
            }
            i++;
        }
    }

    public java.lang.String toString() {
        java.lang.String str;
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("Folder with ");
        sb.append(this.a.length);
        sb.append(" coders, ");
        sb.append(this.b);
        sb.append(" input streams, ");
        sb.append(this.c);
        sb.append(" output streams, ");
        sb.append(this.d.length);
        sb.append(" bind pairs, ");
        sb.append(this.e.length);
        sb.append(" packed streams, ");
        sb.append(this.f.length);
        sb.append(" unpack sizes, ");
        if (this.g) {
            str = "with CRC " + this.h;
        } else {
            str = "without CRC";
        }
        sb.append(str);
        sb.append(" and ");
        sb.append(this.i);
        sb.append(" unpack streams");
        return sb.toString();
    }
}
