package p20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class i implements m20.i {
    public static final java.lang.String c = "01230120022455012623010202";
    public static final char[] d = c.toCharArray();
    public static final p20.i e = new p20.i();
    public int a;
    public final char[] b;

    public i() {
        this.a = 4;
        this.b = d;
    }

    public int a(java.lang.String str, java.lang.String str2) throws m20.C1123g {
        return p20.j.b(this, str, str2);
    }

    public final char b(java.lang.String str, int i) {
        char cCharAt;
        char cF = f(str.charAt(i));
        if (i > 1 && cF != '0' && ('H' == (cCharAt = str.charAt(i - 1)) || 'W' == cCharAt)) {
            char cCharAt2 = str.charAt(i - 2);
            if (f(cCharAt2) == cF || 'H' == cCharAt2 || 'W' == cCharAt2) {
                return (char) 0;
            }
        }
        return cF;
    }

    public int c() {
        return this.a;
    }

    public final char[] d() {
        return this.b;
    }

    @Override // m20.i
    public java.lang.String e(java.lang.String str) {
        return h(str);
    }

    @Override // m20.InterfaceC1122f
    public java.lang.Object encode(java.lang.Object obj) throws m20.C1123g {
        if (obj instanceof java.lang.String) {
            return h((java.lang.String) obj);
        }
        throw new m20.C1123g("Parameter supplied to Soundex encode is not of type java.lang.String");
    }

    public final char f(char c2) {
        int i = c2 - 'A';
        if (i >= 0 && i < d().length) {
            return d()[i];
        }
        throw new java.lang.IllegalArgumentException("The character is not mapped: " + c2);
    }

    public void g(int i) {
        this.a = i;
    }

    public java.lang.String h(java.lang.String str) {
        if (str == null) {
            return null;
        }
        java.lang.String strA = p20.j.a(str);
        if (strA.length() == 0) {
            return strA;
        }
        int i = 1;
        char[] cArr = {'0', '0', '0', '0'};
        cArr[0] = strA.charAt(0);
        char cB = b(strA, 0);
        int i2 = 1;
        while (i < strA.length() && i2 < 4) {
            int i3 = i + 1;
            char cB2 = b(strA, i);
            if (cB2 != 0) {
                if (cB2 != '0' && cB2 != cB) {
                    cArr[i2] = cB2;
                    i2++;
                }
                cB = cB2;
            }
            i = i3;
        }
        return new java.lang.String(cArr);
    }

    public i(char[] cArr) {
        this.a = 4;
        char[] cArr2 = new char[cArr.length];
        this.b = cArr2;
        java.lang.System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
    }

    public i(java.lang.String str) {
        this.a = 4;
        this.b = str.toCharArray();
    }
}
