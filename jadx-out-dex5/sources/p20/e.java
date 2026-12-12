package p20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e implements m20.i {
    public static final char[][] a = {new char[]{196, 'A'}, new char[]{220, 'U'}, new char[]{214, 'O'}, new char[]{223, 'S'}};

    public class b extends p20.e.a {
        public b(char[] cArr) {
            super(cArr);
        }

        @Override // p20.e.a
        public char[] a(int i, int i2) {
            char[] cArr = new char[i2];
            char[] cArr2 = this.a;
            java.lang.System.arraycopy(cArr2, (cArr2.length - this.b) + i, cArr, 0, i2);
            return cArr;
        }

        public void c(char c) {
            this.b++;
            this.a[e()] = c;
        }

        public char d() {
            return this.a[e()];
        }

        public int e() {
            return this.a.length - this.b;
        }

        public char f() {
            this.b--;
            return d();
        }
    }

    public class c extends p20.e.a {
        public c(int i) {
            super(i);
        }

        @Override // p20.e.a
        public char[] a(int i, int i2) {
            char[] cArr = new char[i2];
            java.lang.System.arraycopy(this.a, i, cArr, 0, i2);
            return cArr;
        }

        public void c(char c) {
            char[] cArr = this.a;
            int i = this.b;
            cArr[i] = c;
            this.b = i + 1;
        }
    }

    public static boolean a(char[] cArr, char c2) {
        for (char c3 : cArr) {
            if (c3 == c2) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e2, code lost:
    
        if (a(new char[]{'A', 'H', 'K', 'L', 'O', 'Q', 'R', 'U', 'X'}, r13) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0104, code lost:
    
        if (a(new char[]{'A', 'H', 'O', 'U', 'K', 'Q', 'X'}, r13) == false) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public java.lang.String b(java.lang.String str) {
        int i;
        char c2;
        char c3;
        char c4;
        char c5;
        int i2 = 7;
        char c6 = 'H';
        char c7 = 'A';
        if (str == null) {
            return null;
        }
        java.lang.String strD = d(str);
        p20.e.c cVar = new p20.e.c(strD.length() * 2);
        p20.e.b bVar = new p20.e.b(strD.toCharArray());
        int iB = bVar.b();
        char c8 = '/';
        char c9 = Y30.f.h;
        while (iB > 0) {
            char cF = bVar.f();
            int iB2 = bVar.b();
            char cD = iB2 > 0 ? bVar.d() : Y30.f.h;
            char[] cArr = new char[i2];
            // fill-array-data instruction
            cArr[0] = 'A';
            cArr[1] = 'E';
            cArr[2] = 'I';
            cArr[3] = 'J';
            cArr[4] = 'O';
            cArr[5] = 'U';
            cArr[6] = 'Y';
            if (a(cArr, cF)) {
                i = i2;
                c2 = Y30.f.h;
                c3 = '0';
            } else if (cF == c6 || cF < c7 || cF > 'Z') {
                i = i2;
                if (c8 == '/') {
                    i2 = i;
                    iB = iB2;
                    c6 = 'H';
                    c7 = 'A';
                } else {
                    c2 = Y30.f.h;
                    c3 = Y30.f.h;
                }
            } else {
                if (cF == 'B' || (cF == 'P' && cD != c6)) {
                    i = i2;
                    c4 = '1';
                } else {
                    if ((cF == 'D' || cF == 'T') && !a(new char[]{'S', 'C', 'Z'}, cD)) {
                        c5 = '2';
                    } else if (a(new char[]{'W', 'F', 'P', 'V'}, cF)) {
                        c5 = '3';
                    } else {
                        c3 = '4';
                        if (a(new char[]{'G', 'K', 'Q'}, cF)) {
                            i = 7;
                            c2 = Y30.f.h;
                        } else {
                            if (cF != 'X' || a(new char[]{'C', 'K', 'Q'}, c9)) {
                                if (cF == 'S' || cF == 'Z') {
                                    i = 7;
                                } else if (cF == 'C') {
                                    if (c8 != '/') {
                                        if (!a(new char[]{'S', 'Z'}, c9)) {
                                            i = 7;
                                        }
                                    }
                                    i = 7;
                                } else {
                                    i = 7;
                                    if (!a(new char[]{'T', 'D', 'X'}, cF)) {
                                        if (cF == 'R') {
                                            c3 = '7';
                                            c2 = Y30.f.h;
                                        } else if (cF == 'L') {
                                            c4 = '5';
                                        } else if (cF == 'M' || cF == 'N') {
                                            c4 = '6';
                                        } else {
                                            c3 = cF;
                                            c2 = Y30.f.h;
                                        }
                                    }
                                }
                                c2 = Y30.f.h;
                                c3 = '8';
                            } else {
                                bVar.c('S');
                                iB2++;
                            }
                            i = 7;
                            c2 = Y30.f.h;
                        }
                        iB = iB2;
                        c6 = 'H';
                        c7 = 'A';
                    }
                    c3 = c5;
                    i = 7;
                    c2 = Y30.f.h;
                }
                c3 = c4;
                c2 = Y30.f.h;
            }
            if (c3 != c2 && ((c8 != c3 && (c3 != '0' || c8 == '/')) || c3 < '0' || c3 > '8')) {
                cVar.c(c3);
            }
            i2 = i;
            c8 = c3;
            c9 = cF;
            iB = iB2;
            c6 = 'H';
            c7 = 'A';
        }
        return cVar.toString();
    }

    public boolean c(java.lang.String str, java.lang.String str2) {
        return b(str).equals(b(str2));
    }

    public final java.lang.String d(java.lang.String str) {
        char[] charArray = str.toUpperCase(java.util.Locale.GERMAN).toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            if (charArray[i] > 'Z') {
                char[][] cArr = a;
                int length = cArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        char[] cArr2 = cArr[i2];
                        if (charArray[i] == cArr2[0]) {
                            charArray[i] = cArr2[1];
                            break;
                        }
                        i2++;
                    }
                }
            }
        }
        return new java.lang.String(charArray);
    }

    @Override // m20.i
    public java.lang.String e(java.lang.String str) {
        return b(str);
    }

    @Override // m20.InterfaceC1122f
    public java.lang.Object encode(java.lang.Object obj) throws m20.C1123g {
        if (obj instanceof java.lang.String) {
            return e((java.lang.String) obj);
        }
        throw new m20.C1123g("This method's parameter was expected to be of the type " + java.lang.String.class.getName() + ". But actually it was of the type " + obj.getClass().getName() + ".");
    }

    public abstract class a {
        public final char[] a;
        public int b;

        public a(char[] cArr) {
            this.b = 0;
            this.a = cArr;
            this.b = cArr.length;
        }

        public abstract char[] a(int i, int i2);

        public int b() {
            return this.b;
        }

        public java.lang.String toString() {
            return new java.lang.String(a(0, this.b));
        }

        public a(int i) {
            this.b = 0;
            this.a = new char[i];
            this.b = 0;
        }
    }
}
