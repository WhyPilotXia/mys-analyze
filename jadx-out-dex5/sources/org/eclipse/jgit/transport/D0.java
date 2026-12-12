package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class D0 {
    public final java.lang.String a;
    public final java.lang.String b;
    public final long c;
    public final int d;

    public D0(java.lang.String str, long j, int i) {
        this.b = str;
        this.c = j;
        this.d = i;
        java.lang.StringBuilder sb = new java.lang.StringBuilder(str);
        sb.append(' ');
        sb.append(j / 1000);
        sb.append(' ');
        e60.X.b(sb, i);
        this.a = sb.toString();
    }

    public static org.eclipse.jgit.transport.D0 h(java.lang.String str) {
        int i;
        v60.H h = new v60.H();
        java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.UTF_8;
        byte[] bytes = str.getBytes(charset);
        int iR = v60.O.r(bytes, ' ', bytes.length - 1);
        if (iR < 0 || bytes[iR] != 32) {
            return new org.eclipse.jgit.transport.D0(str, str, 0L, 0);
        }
        int i2 = iR + 1;
        int iL = v60.O.L(bytes, i2, h);
        boolean z = h.a != i2;
        int iR2 = v60.O.r(bytes, ' ', iR);
        if (iR2 < 0 || bytes[iR2] != 32) {
            return new org.eclipse.jgit.transport.D0(str, str, 0L, 0);
        }
        int i3 = iR2 + 1;
        long jG = v60.O.G(bytes, i3, h);
        boolean z2 = h.a != i3;
        if (z && z2) {
            i = iL;
            iR = iR2;
        } else {
            jG = 0;
            if (!z || z2) {
                iR = bytes.length;
            }
            i = 0;
        }
        return new org.eclipse.jgit.transport.D0(str, new java.lang.String(bytes, 0, iR, charset), jG * 1000, i);
    }

    public java.lang.String a() {
        int iIndexOf;
        int iIndexOf2 = this.b.indexOf(60);
        if (iIndexOf2 >= 0 && (iIndexOf = this.b.indexOf(62, iIndexOf2)) >= 0) {
            return this.b.substring(iIndexOf2 + 1, iIndexOf);
        }
        return null;
    }

    public java.lang.String b() {
        int iIndexOf = this.b.indexOf(60);
        if (iIndexOf < 0 || this.b.indexOf(62, iIndexOf) < 0) {
            iIndexOf = this.b.length();
        }
        do {
            iIndexOf--;
            if (iIndexOf < 0) {
                break;
            }
        } while (this.b.charAt(iIndexOf) == ' ');
        int i = 0;
        while (i < iIndexOf && this.b.charAt(i) == ' ') {
            i++;
        }
        return this.b.substring(i, iIndexOf + 1);
    }

    public java.lang.String c() {
        return this.a;
    }

    public java.util.TimeZone d() {
        return e60.X.e(this.d);
    }

    public int e() {
        return this.d;
    }

    public boolean equals(java.lang.Object obj) {
        return (obj instanceof org.eclipse.jgit.transport.D0) && this.a.equals(((org.eclipse.jgit.transport.D0) obj).a);
    }

    public java.lang.String f() {
        return this.b;
    }

    public java.util.Date g() {
        return new java.util.Date(this.c);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public java.lang.String toString() {
        java.text.SimpleDateFormat simpleDateFormat = new java.text.SimpleDateFormat("EEE MMM d HH:mm:ss yyyy Z", java.util.Locale.US);
        simpleDateFormat.setTimeZone(d());
        return getClass().getSimpleName() + "[raw=\"" + this.a + "\", userId=\"" + this.b + "\"," + org.eclipse.jgit.transport.M.c + simpleDateFormat.format(java.lang.Long.valueOf(this.c)) + "]";
    }

    public D0(java.lang.String str, java.lang.String str2, long j, int i) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = i;
    }
}
