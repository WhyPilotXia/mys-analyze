package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.b1, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1318b1 extends java.io.InputStream {
    public static final int l = 1;
    public static final int m = 2;
    public static final int n = 3;
    public static java.util.regex.Pattern o = java.util.regex.Pattern.compile("^([\\w ]+): +(\\d+)(?:, done\\.)? *[\r\n]$");
    public static java.util.regex.Pattern p = java.util.regex.Pattern.compile("^([\\w ]+): +\\d+% +\\( *(\\d+)/ *(\\d+)\\)(?:, done\\.)? *[\r\n]$");
    public final java.io.InputStream a;
    public final org.eclipse.jgit.transport.C1323d0 b;
    public final e60.Y c;
    public final java.io.Writer d;
    public final java.io.OutputStream e;
    public java.lang.String f = "";
    public java.lang.String g = "";
    public int h;
    public boolean i;
    public int j;
    public int k;

    public C1318b1(java.io.InputStream inputStream, e60.Y y, java.io.Writer writer, java.io.OutputStream outputStream) {
        this.a = inputStream;
        this.b = new org.eclipse.jgit.transport.C1323d0(inputStream);
        this.c = y;
        this.d = writer;
        this.e = outputStream;
    }

    public static java.lang.String f(java.lang.String str) {
        java.lang.String str2 = P50.a.d().d9;
        java.lang.StringBuilder sb = new java.lang.StringBuilder(str2.length() + str.length() + 1);
        sb.append(str2);
        if (str2.length() > 0 && str2.charAt(str2.length() - 1) != ' ') {
            sb.append(' ');
        }
        sb.append(str);
        return sb.toString();
    }

    public final void a(int i) {
        this.c.b(f(this.g), i);
    }

    public final void b(java.lang.String str) throws java.lang.NumberFormatException, java.io.IOException {
        java.util.regex.Matcher matcher = p.matcher(str);
        if (matcher.matches()) {
            java.lang.String strGroup = matcher.group(1);
            if (!this.g.equals(strGroup)) {
                this.g = strGroup;
                this.h = 0;
                a(java.lang.Integer.parseInt(matcher.group(3)));
            }
            int i = java.lang.Integer.parseInt(matcher.group(2));
            this.c.update(i - this.h);
            this.h = i;
            return;
        }
        java.util.regex.Matcher matcher2 = o.matcher(str);
        if (!matcher2.matches()) {
            this.d.write(str);
            java.io.OutputStream outputStream = this.e;
            if (outputStream != null) {
                outputStream.write(str.getBytes(java.nio.charset.StandardCharsets.UTF_8));
                return;
            }
            return;
        }
        java.lang.String strGroup2 = matcher2.group(1);
        if (!this.g.equals(strGroup2)) {
            this.g = strGroup2;
            this.h = 0;
            a(0);
        }
        int i2 = java.lang.Integer.parseInt(matcher2.group(2));
        this.c.update(i2 - this.h);
        this.h = i2;
    }

    public final void c() throws java.io.IOException, java.lang.NumberFormatException {
        if (this.i) {
            return;
        }
        if (this.j == 1 && this.k > 0) {
            return;
        }
        while (true) {
            int i = this.b.i();
            this.k = i;
            if (i == 0) {
                this.i = true;
                return;
            }
            int i2 = this.a.read() & 255;
            this.j = i2;
            int i3 = this.k - 5;
            this.k = i3;
            if (i3 != 0) {
                if (i2 == 1) {
                    return;
                }
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new H50.F(java.text.MessageFormat.format(P50.a.d().C5, java.lang.Integer.valueOf(this.j)));
                    }
                    this.i = true;
                    throw new H50.T(f(e(this.k)));
                }
                d(e(i3));
            }
        }
    }

    public final void d(java.lang.String str) throws java.lang.NumberFormatException, java.io.IOException {
        java.lang.String strSubstring = java.lang.String.valueOf(this.f) + str;
        while (true) {
            int iIndexOf = strSubstring.indexOf(10);
            int iIndexOf2 = strSubstring.indexOf(13);
            if (iIndexOf >= 0 && iIndexOf2 >= 0) {
                iIndexOf = java.lang.Math.min(iIndexOf, iIndexOf2);
            } else if (iIndexOf >= 0) {
                continue;
            } else {
                if (iIndexOf2 < 0) {
                    this.f = strSubstring;
                    return;
                }
                iIndexOf = iIndexOf2;
            }
            int i = iIndexOf + 1;
            b(strSubstring.substring(0, i));
            strSubstring = strSubstring.substring(i);
        }
    }

    public final java.lang.String e(int i) throws java.io.IOException {
        byte[] bArr = new byte[i];
        v60.A.c(this.a, bArr, 0, i);
        return v60.O.g(java.nio.charset.StandardCharsets.UTF_8, bArr, 0, i);
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException, java.lang.NumberFormatException {
        c();
        if (this.i) {
            return -1;
        }
        this.k--;
        return this.a.read();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException, java.lang.NumberFormatException {
        int i3;
        int i4 = 0;
        while (i2 > 0) {
            c();
            if (this.i || (i3 = this.a.read(bArr, i, java.lang.Math.min(i2, this.k))) < 0) {
                break;
            }
            i4 += i3;
            i += i3;
            i2 -= i3;
            this.k -= i3;
        }
        if (this.i && i4 == 0) {
            return -1;
        }
        return i4;
    }
}
