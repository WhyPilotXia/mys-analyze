package G60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class f {
    public static final java.lang.String[] a = {"", org.eclipse.jgit.transport.M.c, "  ", "   ", "    ", "     ", "      ", "       ", "        ", "         ", "          ", "           ", "            ", "             ", "              ", "               ", "                ", "                 ", "                  ", "                   ", "                    "};
    public static final java.util.regex.Pattern b = java.util.regex.Pattern.compile("^/((\\.{1,2}/)+)");
    public static final java.util.regex.Pattern c = java.util.regex.Pattern.compile("^[a-zA-Z][a-zA-Z0-9+-.]*:");
    public static final java.util.regex.Pattern d = java.util.regex.Pattern.compile("[\\x00-\\x1f]*");
    public static final java.lang.ThreadLocal<java.util.Stack<java.lang.StringBuilder>> e = new G60.f.a();
    public static final int f = 8192;
    public static final int g = 8;

    public class a extends java.lang.ThreadLocal<java.util.Stack<java.lang.StringBuilder>> {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public java.util.Stack<java.lang.StringBuilder> initialValue() {
            return new java.util.Stack<>();
        }
    }

    public static class b {
        public final java.lang.String b;

        @javax.annotation.Nullable
        public java.lang.StringBuilder a = G60.f.b();
        public boolean c = true;

        public b(java.lang.String str) {
            this.b = str;
        }

        public G60.f.b a(java.lang.Object obj) {
            F60.f.m(this.a);
            if (!this.c) {
                this.a.append(this.b);
            }
            this.a.append(obj);
            this.c = false;
            return this;
        }

        public G60.f.b b(java.lang.Object obj) {
            F60.f.m(this.a);
            this.a.append(obj);
            return this;
        }

        public java.lang.String c() {
            java.lang.String strQ = G60.f.q(this.a);
            this.a = null;
            return strQ;
        }
    }

    public static void a(java.lang.StringBuilder sb, java.lang.String str, boolean z) {
        int length = str.length();
        int iCharCount = 0;
        boolean z2 = false;
        boolean z3 = false;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (e(iCodePointAt)) {
                if ((!z || z2) && !z3) {
                    sb.append(' ');
                    z3 = true;
                }
            } else if (!h(iCodePointAt)) {
                sb.appendCodePoint(iCodePointAt);
                z3 = false;
                z2 = true;
            }
            iCharCount += java.lang.Character.charCount(iCodePointAt);
        }
    }

    public static java.lang.StringBuilder b() {
        java.util.Stack<java.lang.StringBuilder> stack = e.get();
        return stack.empty() ? new java.lang.StringBuilder(8192) : stack.pop();
    }

    public static boolean c(java.lang.String str, java.lang.String... strArr) {
        for (java.lang.String str2 : strArr) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean d(java.lang.String str, java.lang.String[] strArr) {
        return java.util.Arrays.binarySearch(strArr, str) >= 0;
    }

    public static boolean e(int i) {
        return i == 32 || i == 9 || i == 10 || i == 12 || i == 13 || i == 160;
    }

    public static boolean f(java.lang.String str) {
        F60.f.m(str);
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) > 127) {
                return false;
            }
        }
        return true;
    }

    public static boolean g(java.lang.String str) {
        if (str != null && str.length() != 0) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                if (!j(str.codePointAt(i))) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean h(int i) {
        return i == 8203 || i == 173;
    }

    public static boolean i(java.lang.String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!java.lang.Character.isDigit(str.codePointAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static boolean j(int i) {
        return i == 32 || i == 9 || i == 10 || i == 12 || i == 13;
    }

    public static java.lang.String k(java.util.Collection<?> collection, java.lang.String str) {
        return l(collection.iterator(), str);
    }

    public static java.lang.String l(java.util.Iterator<?> it, java.lang.String str) {
        if (!it.hasNext()) {
            return "";
        }
        java.lang.String string = it.next().toString();
        if (!it.hasNext()) {
            return string;
        }
        G60.f.b bVar = new G60.f.b(str);
        bVar.a(string);
        while (it.hasNext()) {
            bVar.a(it.next());
        }
        return bVar.c();
    }

    public static java.lang.String m(java.lang.String[] strArr, java.lang.String str) {
        return k(java.util.Arrays.asList(strArr), str);
    }

    public static java.lang.String n(java.lang.String str) {
        java.lang.StringBuilder sbB = b();
        a(sbB, str, false);
        return q(sbB);
    }

    public static java.lang.String o(int i) {
        return p(i, 30);
    }

    public static java.lang.String p(int i, int i2) {
        F60.f.g(i >= 0, "width must be >= 0");
        F60.f.f(i2 >= -1);
        if (i2 != -1) {
            i = java.lang.Math.min(i, i2);
        }
        java.lang.String[] strArr = a;
        if (i < strArr.length) {
            return strArr[i];
        }
        char[] cArr = new char[i];
        for (int i3 = 0; i3 < i; i3++) {
            cArr[i3] = ' ';
        }
        return java.lang.String.valueOf(cArr);
    }

    public static java.lang.String q(java.lang.StringBuilder sb) {
        F60.f.m(sb);
        java.lang.String string = sb.toString();
        if (sb.length() > 8192) {
            sb = new java.lang.StringBuilder(8192);
        } else {
            sb.delete(0, sb.length());
        }
        java.util.Stack<java.lang.StringBuilder> stack = e.get();
        stack.push(sb);
        while (stack.size() > 8) {
            stack.pop();
        }
        return string;
    }

    public static java.lang.String r(java.lang.String str, java.lang.String str2) {
        java.lang.String strU = u(str);
        java.lang.String strU2 = u(str2);
        try {
            try {
                return s(new java.net.URL(strU), strU2).toExternalForm();
            } catch (java.net.MalformedURLException unused) {
                return new java.net.URL(strU2).toExternalForm();
            }
        } catch (java.net.MalformedURLException unused2) {
            return c.matcher(strU2).find() ? strU2 : "";
        }
    }

    public static java.net.URL s(java.net.URL url, java.lang.String str) throws java.net.MalformedURLException {
        java.lang.String strU = u(str);
        if (strU.startsWith("?")) {
            strU = url.getPath() + strU;
        }
        java.net.URL url2 = new java.net.URL(url, strU);
        java.lang.String strReplaceFirst = b.matcher(url2.getFile()).replaceFirst(K50.c.r);
        if (url2.getRef() != null) {
            strReplaceFirst = strReplaceFirst + "#" + url2.getRef();
        }
        return new java.net.URL(url2.getProtocol(), url2.getHost(), url2.getPort(), strReplaceFirst);
    }

    public static boolean t(java.lang.String str) {
        return (str == null || str.length() == 0 || str.charAt(0) != '\n') ? false : true;
    }

    public static java.lang.String u(java.lang.String str) {
        return d.matcher(str).replaceAll("");
    }
}
