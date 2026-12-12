package p20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class h implements m20.i {
    public static final java.lang.String b = "01360240043788015936020505";
    public static final char[] c = b.toCharArray();
    public static final p20.h d = new p20.h();
    public final char[] a;

    public h() {
        this.a = c;
    }

    public int a(java.lang.String str, java.lang.String str2) throws m20.C1123g {
        return p20.j.b(this, str, str2);
    }

    public char b(char c2) {
        if (java.lang.Character.isLetter(c2)) {
            return this.a[java.lang.Character.toUpperCase(c2) - 'A'];
        }
        return (char) 0;
    }

    public java.lang.String c(java.lang.String str) {
        if (str == null) {
            return null;
        }
        java.lang.String strA = p20.j.a(str);
        if (strA.length() == 0) {
            return strA;
        }
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
        stringBuffer.append(strA.charAt(0));
        char c2 = '*';
        for (int i = 0; i < strA.length(); i++) {
            char cB = b(strA.charAt(i));
            if (cB != c2) {
                if (cB != 0) {
                    stringBuffer.append(cB);
                }
                c2 = cB;
            }
        }
        return stringBuffer.toString();
    }

    @Override // m20.i
    public java.lang.String e(java.lang.String str) {
        return c(str);
    }

    @Override // m20.InterfaceC1122f
    public java.lang.Object encode(java.lang.Object obj) throws m20.C1123g {
        if (obj instanceof java.lang.String) {
            return c((java.lang.String) obj);
        }
        throw new m20.C1123g("Parameter supplied to RefinedSoundex encode is not of type java.lang.String");
    }

    public h(char[] cArr) {
        char[] cArr2 = new char[cArr.length];
        this.a = cArr2;
        java.lang.System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
    }

    public h(java.lang.String str) {
        this.a = str.toCharArray();
    }
}
