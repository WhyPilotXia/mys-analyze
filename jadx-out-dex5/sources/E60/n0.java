package e60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class n0 implements java.lang.AutoCloseable {
    public static final R60.c h = R60.e.l(e60.n0.class);
    public static final I50.f i = new I50.f();
    public static final java.util.regex.Pattern j = java.util.regex.Pattern.compile("(^|/)(aux|com[1-9]|con|lpt[1-9]|nul|prn)(\\.[^/]*)?", 2);
    public static final /* synthetic */ boolean k = false;
    public final java.io.File c;
    public final v60.AbstractC1745f d;
    public final java.io.File f;
    public final java.io.File g;
    public final java.util.concurrent.atomic.AtomicInteger a = new java.util.concurrent.atomic.AtomicInteger(1);
    public final java.util.concurrent.atomic.AtomicLong b = new java.util.concurrent.atomic.AtomicLong();
    public final I50.f e = new I50.f();

    public n0(e60.C0790f c0790f) {
        this.c = c0790f.m();
        this.d = c0790f.l();
        this.f = c0790f.q();
        this.g = c0790f.n();
    }

    @A50.a
    public static java.lang.String I2(java.lang.String str) {
        return str.startsWith(e60.C0805v.B) ? str.substring(11) : str.startsWith(e60.C0805v.D) ? str.substring(10) : str.startsWith(e60.C0805v.C) ? str.substring(13) : str;
    }

    @A50.a
    public static java.lang.String L2(java.io.File file, java.io.File file2) {
        java.lang.String path = file2.getPath();
        java.lang.String path2 = file.getPath();
        if (path.length() > path2.length()) {
            char cCharAt = path.charAt(path2.length());
            char c = java.io.File.separatorChar;
            if (cCharAt == c && path.startsWith(path2)) {
                java.lang.String strSubstring = path.substring(path2.length() + 1);
                return c != '/' ? strSubstring.replace(c, '/') : strSubstring;
            }
        }
        java.io.File absoluteFile = file.isAbsolute() ? file : file.getAbsoluteFile();
        java.io.File absoluteFile2 = file2.isAbsolute() ? file2 : file2.getAbsoluteFile();
        return (absoluteFile.equals(file) && absoluteFile2.equals(file2)) ? "" : L2(absoluteFile, absoluteFile2);
    }

    public static boolean U0(java.lang.String str, int i2) {
        while (i2 < str.length()) {
            int i3 = i2 + 1;
            if (!a1(str.charAt(i2))) {
                return false;
            }
            i2 = i3;
        }
        return true;
    }

    public static I50.f V() {
        return i;
    }

    public static boolean a1(char c) {
        if ('0' <= c && c <= '9') {
            return true;
        }
        if ('a' > c || c > 'f') {
            return 'A' <= c && c <= 'F';
        }
        return true;
    }

    public static boolean c1(java.lang.String str) {
        int i2;
        char c;
        int i3;
        int length = str.length();
        if (length == 0 || str.endsWith(e60.C0805v.L0)) {
            return false;
        }
        try {
            v60.g0.i().c(str);
            i2 = 0;
            c = 0;
            i3 = 1;
        } catch (H50.C0247h unused) {
        }
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (cCharAt > ' ' && cCharAt != '*' && cCharAt != ':' && cCharAt != '?' && cCharAt != '^') {
                if (cCharAt != '{') {
                    if (cCharAt != '.') {
                        if (cCharAt != '/') {
                            if (cCharAt == '[' || cCharAt == '\\' || cCharAt == '~' || cCharAt == 127) {
                            }
                        } else {
                            if (i2 == 0 || i2 == length - 1 || c == '/') {
                                return false;
                            }
                            i3++;
                        }
                    } else if (c == 0 || c == '.' || c == '/' || i2 == length - 1) {
                        return false;
                    }
                } else if (c == '@') {
                    return false;
                }
                i2++;
                c = cCharAt;
            }
            return false;
        }
        return i3 > 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static java.lang.String u1(java.lang.String str) {
        if (str == null || str.isEmpty()) {
            return "";
        }
        java.lang.String strTrim = str.trim();
        if (c1(strTrim.startsWith(e60.C0805v.B) ? strTrim : e60.C0805v.B + strTrim)) {
            return strTrim;
        }
        java.lang.String strReplaceAll = strTrim.replaceAll("(?:\\h|\\v)+", "_");
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        int length = strReplaceAll.length();
        char c = '/';
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = strReplaceAll.charAt(i2);
            if (cCharAt >= ' ' && cCharAt != 127) {
                if (cCharAt == '\"' || cCharAt == '*' || cCharAt == ':' || cCharAt == '<' || cCharAt == '^' || cCharAt == '|' || cCharAt == '~' || cCharAt == '[' || cCharAt == '\\') {
                    cCharAt = '-';
                    if (cCharAt == '_') {
                        switch (cCharAt) {
                            case org.apache.commons.compress.archivers.zip.W.h /* 45 */:
                            case '.':
                                if (c != '/' && c != '-') {
                                    c = '-';
                                    sb.append(cCharAt);
                                    break;
                                } else {
                                    break;
                                }
                                break;
                            case '/':
                                if (c == '/') {
                                    break;
                                } else {
                                    c = '/';
                                    sb.append(cCharAt);
                                    break;
                                }
                            default:
                                c = cCharAt;
                                sb.append(cCharAt);
                                break;
                        }
                    }
                } else {
                    switch (cCharAt) {
                    }
                    if (cCharAt == '_') {
                    }
                }
            }
        }
        return j.matcher(sb.toString().replaceFirst("[/_.-]+$", "").replaceAll("\\.lock($|/)", "_lock$1")).replaceAll("$1+$2$3");
    }

    @A50.b
    public e60.M A2(java.lang.String str) throws H50.J, java.io.IOException {
        try {
            m60.O o = new m60.O(this);
            try {
                o.Q2(false);
                java.lang.Object objB2 = B2(o, str);
                if (objB2 instanceof java.lang.String) {
                    e60.InterfaceC0783b0 interfaceC0783b0J = j((java.lang.String) objB2);
                    return interfaceC0783b0J != null ? interfaceC0783b0J.g().a() : null;
                }
                e60.M m = (e60.M) objB2;
                o.close();
                return m;
            } finally {
                o.close();
            }
        } finally {
        }
    }

    public java.io.File B() {
        return this.c;
    }

    @A50.a
    public e60.U B1(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        return l0().h(abstractC0782b);
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0121  */
    @A50.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object B2(m60.O o, java.lang.String str) throws java.io.IOException, java.lang.NumberFormatException {
        java.lang.String str2;
        java.lang.String str3;
        int i2;
        java.lang.String str4;
        m60.J jI2;
        int i3;
        char[] charArray = str.toCharArray();
        int i4 = 0;
        m60.J jH1 = null;
        java.lang.String str5 = null;
        int i5 = 0;
        int i6 = 0;
        while (i5 < charArray.length) {
            char c = charArray[i5];
            if (c == ':') {
                if (jH1 == null) {
                    if (str5 == null) {
                        str5 = new java.lang.String(charArray, i6, i5);
                    }
                    jH1 = H1(o, str5.isEmpty() ? "HEAD" : str5);
                }
                if (jH1 == null) {
                    return null;
                }
                m60.N nH2 = o.H2(jH1);
                if (i5 == charArray.length - 1) {
                    return nH2.e();
                }
                t60.C1601g c1601gE = t60.C1601g.e(o.c1(), new java.lang.String(charArray, i5 + 1, (charArray.length - i5) - 1), nH2);
                if (c1601gE != null) {
                    return c1601gE.V(0);
                }
                return null;
            }
            if (c != '@') {
                if (c != '^') {
                    if (c == '~') {
                        if (jH1 == null) {
                            if (str5 == null) {
                                if (i6 == 0) {
                                    str5 = new java.lang.String(charArray, i6, i5);
                                }
                            }
                            jH1 = H1(o, str5);
                            if (jH1 == null) {
                                return null;
                            }
                            str5 = null;
                        }
                        jH1 = o.I2(jH1);
                        if (!(jH1 instanceof m60.F)) {
                            throw new H50.C0253n(jH1, "commit");
                        }
                        int i7 = i5 + 1;
                        int i8 = i7;
                        while (i8 < charArray.length && java.lang.Character.isDigit(charArray[i8])) {
                            i8++;
                        }
                        int i9 = i8 - i5;
                        if (i9 > 1) {
                            try {
                                i3 = java.lang.Integer.parseInt(new java.lang.String(charArray, i7, i9 - 1));
                            } catch (java.lang.NumberFormatException e) {
                                H50.J j2 = new H50.J(P50.a.d().A5, str);
                                j2.initCause(e);
                                throw j2;
                            }
                        } else {
                            i3 = 1;
                        }
                        while (true) {
                            if (i3 > 0) {
                                m60.F f = (m60.F) jH1;
                                if (f.u1() == 0) {
                                    jH1 = null;
                                } else {
                                    jH1 = f.t1(i4);
                                    o.E2(jH1);
                                    i3--;
                                }
                            }
                        }
                        i5 = i8 - 1;
                        i6 = i8;
                    } else if (jH1 != null) {
                        throw new H50.J(str);
                    }
                } else if (jH1 != null) {
                    i2 = i5 + 1;
                    if (i2 >= charArray.length) {
                        char c2 = charArray[i2];
                        if (c2 != '{') {
                            switch (c2) {
                                case '0':
                                case '1':
                                case '2':
                                case '3':
                                case '4':
                                case '5':
                                case '6':
                                case '7':
                                case '8':
                                case '9':
                                    m60.F fD2 = o.D2(jH1);
                                    int i10 = i2;
                                    while (i10 < charArray.length && java.lang.Character.isDigit(charArray[i10])) {
                                        i10++;
                                    }
                                    try {
                                        int i11 = java.lang.Integer.parseInt(new java.lang.String(charArray, i2, (i10 - i5) - 1));
                                        if (i11 != 0) {
                                            fD2 = i11 > fD2.u1() ? null : fD2.t1(i11 - 1);
                                        }
                                        i5 = i10 - 1;
                                        jH1 = fD2;
                                        break;
                                    } catch (java.lang.NumberFormatException e2) {
                                        H50.J j3 = new H50.J(P50.a.d().D5, str);
                                        j3.initCause(e2);
                                        throw j3;
                                    }
                                default:
                                    m60.J jI22 = o.I2(jH1);
                                    if (!(jI22 instanceof m60.F)) {
                                        throw new H50.C0253n(jI22, "commit");
                                    }
                                    m60.F f2 = (m60.F) jI22;
                                    if (f2.u1() != 0) {
                                        jH1 = f2.t1(i4);
                                        break;
                                    } else {
                                        jH1 = null;
                                        break;
                                    }
                            }
                        } else {
                            int i12 = i5 + 2;
                            int i13 = i12;
                            while (true) {
                                if (i13 >= charArray.length) {
                                    str4 = null;
                                } else if (charArray[i13] == '}') {
                                    str4 = new java.lang.String(charArray, i12, (i13 - i5) - 2);
                                } else {
                                    i13++;
                                }
                            }
                            if (str4 == null) {
                                throw new H50.J(str);
                            }
                            if (str4.equals(e60.C0805v.h)) {
                                jI2 = o.H2(jH1);
                            } else if (str4.equals("commit")) {
                                jI2 = o.D2(jH1);
                            } else if (str4.equals(e60.C0805v.g)) {
                                m60.J jI23 = o.I2(jH1);
                                if (!(jI23 instanceof m60.E)) {
                                    throw new H50.C0253n(jI23, e60.C0805v.g);
                                }
                                jI2 = jI23;
                            } else {
                                if (!str4.isEmpty()) {
                                    throw new H50.J(str);
                                }
                                jI2 = o.I2(jH1);
                            }
                            jH1 = jI2;
                            i5 = i13;
                        }
                    } else {
                        m60.J jI24 = o.I2(jH1);
                        if (!(jI24 instanceof m60.F)) {
                            throw new H50.C0253n(jI24, "commit");
                        }
                        m60.F f3 = (m60.F) jI24;
                        if (f3.u1() != 0) {
                            jH1 = f3.t1(i4);
                        }
                    }
                } else {
                    if (str5 == null) {
                        if (i6 == 0) {
                            str5 = new java.lang.String(charArray, i6, i5);
                        }
                    }
                    jH1 = H1(o, str5);
                    if (jH1 == null) {
                        return null;
                    }
                    str5 = null;
                    i2 = i5 + 1;
                    if (i2 >= charArray.length) {
                    }
                }
                i6 = i5 + 1;
            } else {
                if (jH1 != null) {
                    throw new H50.J(str);
                }
                int i14 = i5 + 1;
                if (i14 != charArray.length && (i14 >= charArray.length || charArray[i14] == '{')) {
                    int i15 = i5 + 2;
                    int i16 = i15;
                    while (true) {
                        if (i16 >= charArray.length) {
                            str2 = null;
                        } else if (charArray[i16] == '}') {
                            str2 = new java.lang.String(charArray, i15, (i16 - i5) - 2);
                        } else {
                            i16++;
                        }
                    }
                    if (str2 == null) {
                        throw new H50.J(str);
                    }
                    if (str2.equals("upstream")) {
                        if (str5 == null) {
                            str5 = new java.lang.String(charArray, i6, i5);
                        }
                        str3 = str5.isEmpty() ? "HEAD" : str5;
                        if (!c1("x/" + str3)) {
                            throw new H50.J(java.text.MessageFormat.format(P50.a.d().l6, str3), str);
                        }
                        e60.InterfaceC0783b0 interfaceC0783b0J = j(str3);
                        if (interfaceC0783b0J == null) {
                            return null;
                        }
                        if (interfaceC0783b0J.i()) {
                            interfaceC0783b0J = interfaceC0783b0J.g();
                        }
                        java.lang.String name = interfaceC0783b0J.getName();
                        try {
                            org.eclipse.jgit.transport.W0 w0 = new org.eclipse.jgit.transport.W0(z(), e60.C0805v.j0);
                            java.lang.String strG = z().G(e60.C0802s.b, I2(interfaceC0783b0J.getName()), "merge");
                            java.util.Iterator<org.eclipse.jgit.transport.V0> it = w0.f().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    org.eclipse.jgit.transport.V0 next = it.next();
                                    if (next.t(strG)) {
                                        str5 = next.g(strG).j();
                                    }
                                } else {
                                    str5 = name;
                                }
                            }
                            if (str5 == null) {
                                throw new H50.J(str);
                            }
                        } catch (java.net.URISyntaxException e3) {
                            H50.J j4 = new H50.J(str);
                            j4.initCause(e3);
                            throw j4;
                        }
                    } else if (!str2.matches("^-\\d+$")) {
                        if (str5 == null) {
                            str5 = new java.lang.String(charArray, i6, i5);
                        }
                        str3 = str5.isEmpty() ? "HEAD" : str5;
                        if (!c1("x/" + str3)) {
                            throw new H50.J(java.text.MessageFormat.format(P50.a.d().l6, str3), str);
                        }
                        e60.InterfaceC0783b0 interfaceC0783b0J2 = j(str3);
                        if (interfaceC0783b0J2 == null) {
                            return null;
                        }
                        if (interfaceC0783b0J2.i()) {
                            interfaceC0783b0J2 = interfaceC0783b0J2.g();
                        }
                        jH1 = D2(o, interfaceC0783b0J2, str2);
                        str5 = null;
                    } else {
                        if (str5 != null) {
                            throw new H50.J(str);
                        }
                        java.lang.String strE2 = E2(-java.lang.Integer.parseInt(str2));
                        if (e60.M.L0(strE2)) {
                            jH1 = H1(o, strE2);
                        } else {
                            str5 = strE2;
                        }
                    }
                    i5 = i16;
                }
            }
            i5++;
            i4 = 0;
        }
        if (jH1 != null) {
            return jH1.e();
        }
        if (str5 != null) {
            return str5;
        }
        if (i6 == str.length()) {
            return null;
        }
        java.lang.String strSubstring = str.substring(i6);
        if (c1("x/" + strSubstring)) {
            return j(strSubstring) != null ? strSubstring : F2(strSubstring);
        }
        throw new H50.J(java.text.MessageFormat.format(P50.a.d().l6, strSubstring), str);
    }

    @A50.b
    public final e60.M C2(java.lang.String str) throws java.io.IOException {
        e60.C0780a c0780aC = e60.C0780a.c(str);
        try {
            e60.V vM1 = m1();
            try {
                java.util.Collection<e60.M> collectionA0 = vM1.a0(c0780aC);
                if (collectionA0.isEmpty()) {
                    vM1.close();
                    return null;
                }
                if (collectionA0.size() != 1) {
                    throw new H50.C0240a(c0780aC, collectionA0);
                }
                e60.M next = collectionA0.iterator().next();
                vM1.close();
                return next;
            } finally {
            }
        } finally {
        }
    }

    public final m60.F D2(m60.O o, e60.InterfaceC0783b0 interfaceC0783b0, java.lang.String str) throws java.lang.NumberFormatException, java.io.IOException {
        try {
            int i2 = java.lang.Integer.parseInt(str);
            e60.l0 l0VarO0 = o0(interfaceC0783b0.getName());
            if (l0VarO0 == null) {
                throw new H50.J(java.text.MessageFormat.format(P50.a.d().N9, java.lang.Integer.valueOf(i2), interfaceC0783b0.getName()));
            }
            e60.k0 k0VarA = l0VarO0.a(i2);
            if (k0VarA != null) {
                return o.D2(k0VarA.d());
            }
            throw new H50.J(java.text.MessageFormat.format(P50.a.d().N9, java.lang.Integer.valueOf(i2), interfaceC0783b0.getName()));
        } catch (java.lang.NumberFormatException e) {
            H50.J j2 = new H50.J(java.text.MessageFormat.format(P50.a.d().k6, str));
            j2.initCause(e);
            throw j2;
        }
    }

    @A50.a
    public e60.U E1(e60.AbstractC0782b abstractC0782b, int i2) throws java.io.IOException {
        return l0().i(abstractC0782b, i2);
    }

    @A50.b
    public final java.lang.String E2(int i2) throws java.io.IOException {
        e60.l0 l0VarO0 = o0("HEAD");
        if (l0VarO0 == null) {
            return null;
        }
        java.util.Iterator<e60.k0> it = l0VarO0.d().iterator();
        while (it.hasNext()) {
            e60.InterfaceC0800p interfaceC0800pG = it.next().g();
            if (interfaceC0800pG != null) {
                int i3 = i2 - 1;
                if (i2 == 1) {
                    return interfaceC0800pG.a();
                }
                i2 = i3;
            }
        }
        return null;
    }

    @A50.a
    @java.lang.Deprecated
    public java.util.Map<java.lang.String, e60.InterfaceC0783b0> F0() {
        try {
            return m0().o(e60.C0805v.D);
        } catch (java.io.IOException e) {
            throw new java.io.UncheckedIOException(e);
        }
    }

    public m60.F F1(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        if (abstractC0782b instanceof m60.F) {
            m60.F f = (m60.F) abstractC0782b;
            if (f.w1() != null) {
                return f;
            }
        }
        try {
            m60.O o = new m60.O(this);
            try {
                return o.D2(abstractC0782b);
            } finally {
                o.close();
            }
        } finally {
        }
    }

    @A50.b
    public final e60.M F2(java.lang.String str) throws java.io.IOException {
        e60.InterfaceC0783b0 interfaceC0783b0H;
        if (e60.M.L0(str)) {
            return e60.M.J0(str);
        }
        if (c1("x/" + str) && (interfaceC0783b0H = m0().h(str)) != null) {
            return interfaceC0783b0H.a();
        }
        if (e60.C0780a.h(str)) {
            return C2(str);
        }
        int iIndexOf = str.indexOf("-g");
        if (iIndexOf + 5 >= str.length() || iIndexOf < 0) {
            return null;
        }
        int i2 = iIndexOf + 2;
        if (!a1(str.charAt(i2)) || !a1(str.charAt(iIndexOf + 3)) || !U0(str, iIndexOf + 4)) {
            return null;
        }
        java.lang.String strSubstring = str.substring(i2);
        if (e60.C0780a.h(strSubstring)) {
            return C2(strSubstring);
        }
        return null;
    }

    public abstract void G2() throws java.io.IOException;

    @A50.b
    public final m60.J H1(m60.O o, java.lang.String str) throws java.io.IOException {
        e60.M mF2 = F2(str);
        if (mF2 != null) {
            return o.B2(mF2);
        }
        return null;
    }

    public void H2(@A50.b java.lang.String str) throws java.io.IOException {
        throw new java.io.IOException(P50.a.d().td);
    }

    @A50.a
    public java.io.File I0() throws H50.A {
        if (W0()) {
            throw new H50.A();
        }
        return this.f;
    }

    @A50.b
    public java.lang.String J2(java.lang.String str) {
        java.util.Iterator<java.lang.String> it = v0().iterator();
        while (it.hasNext()) {
            java.lang.String str2 = e60.C0805v.C + it.next() + K50.c.r;
            if (str.startsWith(str2)) {
                return str.substring(str2.length());
            }
        }
        return null;
    }

    @A50.b
    public java.lang.String K2(java.lang.String str) throws java.io.IOException {
        try {
            m60.O o = new m60.O(this);
            try {
                o.Q2(true);
                java.lang.Object objB2 = B2(o, str);
                if (objB2 == null) {
                    o.close();
                    return null;
                }
                if (objB2 instanceof java.lang.String) {
                    java.lang.String str2 = (java.lang.String) objB2;
                    o.close();
                    return str2;
                }
                java.lang.String name = ((e60.AbstractC0782b) objB2).getName();
                o.close();
                return name;
            } catch (java.lang.Throwable th) {
                o.close();
                throw th;
            }
        } finally {
        }
    }

    @java.lang.Deprecated
    public boolean M0(e60.AbstractC0782b abstractC0782b) {
        try {
            return l0().d(abstractC0782b);
        } catch (java.io.IOException e) {
            throw new java.io.UncheckedIOException(e);
        }
    }

    @A50.a
    public e60.i0 M2(java.lang.String str) throws java.io.IOException {
        return N2(str, false);
    }

    @A50.a
    public e60.i0 N2(java.lang.String str, boolean z) throws java.io.IOException {
        return m0().B(str, z);
    }

    @A50.a
    @java.lang.Deprecated
    public e60.InterfaceC0783b0 O1(e60.InterfaceC0783b0 interfaceC0783b0) {
        try {
            return m0().C(interfaceC0783b0);
        } catch (java.io.IOException unused) {
            return interfaceC0783b0;
        }
    }

    public void O2(e60.M m) throws java.io.IOException {
        R2(m != null ? java.util.Collections.singletonList(m) : null, e60.C0805v.E0);
    }

    public v60.AbstractC1745f P() {
        return this.d;
    }

    public void P2(java.lang.String str) throws java.io.IOException {
        Q2(new java.io.File(this.c, e60.C0805v.I0), str);
    }

    @A50.b
    public java.lang.String Q() throws java.io.IOException {
        e60.InterfaceC0783b0 interfaceC0783b0G = g("HEAD");
        if (interfaceC0783b0G == null) {
            return null;
        }
        if (interfaceC0783b0G.i()) {
            return interfaceC0783b0G.getTarget().getName();
        }
        e60.M mA = interfaceC0783b0G.a();
        if (mA != null) {
            return mA.Q();
        }
        return null;
    }

    @A50.b
    public e60.M Q1() throws H50.A, java.io.IOException {
        if (W0() || B() == null) {
            throw new H50.A();
        }
        byte[] bArrI2 = i2(e60.C0805v.E0);
        if (bArrI2 == null) {
            return null;
        }
        return e60.M.K0(bArrI2, 0);
    }

    public final void Q2(java.io.File file, java.lang.String str) throws java.io.IOException {
        if (str == null) {
            v60.C1758t.h(file, 4);
            return;
        }
        try {
            java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(file);
            try {
                fileOutputStream.write(str.getBytes(java.nio.charset.StandardCharsets.UTF_8));
                fileOutputStream.close();
            } catch (java.lang.Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } finally {
        }
    }

    @A50.b
    public java.lang.String R() throws java.io.IOException {
        return null;
    }

    public void R0() {
        this.a.incrementAndGet();
    }

    public final void R2(java.util.List<? extends e60.M> list, java.lang.String str) throws java.io.IOException {
        java.io.File file = new java.io.File(B(), str);
        if (list == null) {
            v60.C1758t.h(file, 4);
            return;
        }
        try {
            java.io.BufferedOutputStream bufferedOutputStream = new java.io.BufferedOutputStream(new java.io.FileOutputStream(file));
            try {
                java.util.Iterator<? extends e60.M> it = list.iterator();
                while (it.hasNext()) {
                    it.next().p(bufferedOutputStream);
                    bufferedOutputStream.write(10);
                }
            } finally {
                bufferedOutputStream.close();
            }
        } finally {
        }
    }

    public void S2(java.lang.String str) throws java.io.IOException {
        Q2(new java.io.File(this.c, e60.C0805v.C0), str);
    }

    public void T2(java.util.List<? extends e60.M> list) throws java.io.IOException {
        R2(list, e60.C0805v.D0);
    }

    public void U2(e60.M m) throws java.io.IOException {
        R2(m != null ? java.util.Collections.singletonList(m) : null, e60.C0805v.H0);
    }

    public void V2(java.lang.String str, java.util.List<e60.C0781a0> list, boolean z) throws java.io.IOException {
        new e60.Z(this).e(str, list, z);
    }

    public boolean W0() {
        return this.f == null;
    }

    public void W2(e60.M m) throws java.io.IOException {
        R2(m != null ? java.util.Collections.singletonList(m) : null, e60.C0805v.G0);
    }

    public abstract java.lang.String X();

    public void X2(java.lang.String str) throws java.io.IOException {
        Q2(new java.io.File(this.c, e60.C0805v.F0), str);
    }

    @A50.b
    public java.lang.String Y1() throws H50.A, java.io.IOException {
        return b2(e60.C0805v.I0);
    }

    @A50.a
    public java.io.File a0() throws H50.A {
        if (W0()) {
            throw new H50.A();
        }
        return this.g;
    }

    public void b(e60.Y y) {
    }

    @A50.b
    public final java.lang.String b2(java.lang.String str) throws java.io.IOException {
        if (W0() || B() == null) {
            throw new H50.A();
        }
        java.io.File file = new java.io.File(B(), str);
        try {
            return v60.O.h(v60.A.d(file));
        } catch (java.io.FileNotFoundException e) {
            if (file.exists()) {
                throw e;
            }
            return null;
        }
    }

    public void c() throws java.io.IOException {
        d(false);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        int iDecrementAndGet = this.a.decrementAndGet();
        if (iDecrementAndGet == 0) {
            if (e60.r0.j(this)) {
                this.b.set(java.lang.System.currentTimeMillis());
                return;
            } else {
                f();
                return;
            }
        }
        if (iDecrementAndGet == -1) {
            java.lang.String str = java.text.MessageFormat.format(P50.a.d().G2, toString());
            R60.c cVar = h;
            if (cVar.f()) {
                cVar.d(str, new java.lang.IllegalStateException());
            } else {
                cVar.i(str);
            }
            if (e60.r0.j(this)) {
                this.b.set(java.lang.System.currentTimeMillis());
            }
        }
    }

    public abstract void d(boolean z) throws java.io.IOException;

    @A50.a
    public abstract D50.e e();

    public final /* synthetic */ void e1(I50.c cVar) {
        w1(true);
    }

    public void f() {
        l0().a();
        m0().d();
    }

    @A50.a
    public G50.d f2() throws H50.A, java.io.IOException {
        return G50.d.F(this);
    }

    @A50.b
    public final e60.InterfaceC0783b0 g(java.lang.String str) throws java.io.IOException {
        return m0().f(str);
    }

    @A50.a
    public G50.d g1() throws H50.A, java.io.IOException {
        return G50.d.x(this, new I50.d() { // from class: e60.m0
            @Override // I50.d
            public final void a(I50.c cVar) {
                this.a.e1(cVar);
            }
        });
    }

    public final byte[] i2(java.lang.String str) throws java.io.IOException {
        java.io.File file = new java.io.File(B(), str);
        try {
            byte[] bArrD = v60.A.d(file);
            if (bArrD.length > 0) {
                return bArrD;
            }
            return null;
        } catch (java.io.FileNotFoundException e) {
            if (file.exists()) {
                throw e;
            }
            return null;
        }
    }

    @A50.b
    public final e60.InterfaceC0783b0 j(java.lang.String str) throws java.io.IOException {
        return m0().h(str);
    }

    @A50.a
    public I50.f k0() {
        return this.e;
    }

    @A50.a
    public e60.T k1() {
        return l0().f();
    }

    @A50.b
    public java.lang.String k2() throws H50.A, java.io.IOException {
        return b2(e60.C0805v.C0);
    }

    @A50.a
    public abstract e60.L l0();

    @A50.a
    public abstract e60.g0 m0();

    @A50.a
    public e60.V m1() {
        return l0().g();
    }

    public void o(I50.i<?> iVar) {
        iVar.d(this);
        this.e.g(iVar);
        i.g(iVar);
    }

    @A50.b
    public abstract e60.l0 o0(java.lang.String str) throws java.io.IOException;

    @A50.b
    public java.lang.String p0(java.lang.String str) {
        for (java.lang.String str2 : v0()) {
            if (str.startsWith(e60.C0805v.C + str2 + K50.c.r)) {
                return str2;
            }
        }
        return null;
    }

    @A50.a
    public java.util.Set<e60.M> r() {
        return java.util.Collections.emptySet();
    }

    @A50.a
    @java.lang.Deprecated
    public java.util.Map<java.lang.String, e60.InterfaceC0783b0> s() {
        try {
            return m0().o("");
        } catch (java.io.IOException e) {
            throw new java.io.UncheckedIOException(e);
        }
    }

    @A50.a
    public java.lang.String toString() {
        java.lang.String path;
        java.io.File fileB = B();
        if (fileB != null) {
            path = fileB.getPath();
        } else {
            path = getClass().getSimpleName() + "-" + java.lang.System.identityHashCode(this);
        }
        return "Repository[" + path + "]";
    }

    @A50.b
    public java.util.List<e60.M> u2() throws H50.A, java.io.IOException {
        if (W0() || B() == null) {
            throw new H50.A();
        }
        byte[] bArrI2 = i2(e60.C0805v.D0);
        if (bArrI2 == null) {
            return null;
        }
        java.util.LinkedList linkedList = new java.util.LinkedList();
        for (int iX = 0; iX < bArrI2.length; iX = v60.O.x(bArrI2, iX + 40)) {
            linkedList.add(e60.M.K0(bArrI2, iX));
        }
        return linkedList;
    }

    @A50.a
    public java.util.Set<java.lang.String> v0() {
        return z().I("remote");
    }

    @A50.b
    public e60.M v2() throws H50.A, java.io.IOException {
        if (W0() || B() == null) {
            throw new H50.A();
        }
        byte[] bArrI2 = i2(e60.C0805v.H0);
        if (bArrI2 != null) {
            return e60.M.K0(bArrI2, 0);
        }
        return null;
    }

    @A50.a
    public java.util.Map<e60.AbstractC0782b, java.util.Set<e60.InterfaceC0783b0>> w() {
        java.util.Map<java.lang.String, e60.InterfaceC0783b0> mapS = s();
        java.util.HashMap map = new java.util.HashMap(mapS.size());
        java.util.Iterator<e60.InterfaceC0783b0> it = mapS.values().iterator();
        while (it.hasNext()) {
            e60.InterfaceC0783b0 interfaceC0783b0O1 = O1(it.next());
            e60.M mD = interfaceC0783b0O1.d();
            if (mD == null) {
                mD = interfaceC0783b0O1.a();
            }
            java.util.Set hashSet = (java.util.Set) map.put(mD, java.util.Collections.singleton(interfaceC0783b0O1));
            if (hashSet != null) {
                if (hashSet.size() == 1) {
                    hashSet = new java.util.HashSet(hashSet);
                }
                map.put(mD, hashSet);
                hashSet.add(interfaceC0783b0O1);
            }
        }
        return map;
    }

    @A50.a
    public e60.t0 w0() {
        if (W0() || B() == null) {
            return e60.t0.BARE;
        }
        if (new java.io.File(I0(), ".dotest").exists()) {
            return e60.t0.REBASING;
        }
        if (new java.io.File(B(), ".dotest-merge").exists()) {
            return e60.t0.REBASING_INTERACTIVE;
        }
        if (new java.io.File(B(), "rebase-apply/rebasing").exists()) {
            return e60.t0.REBASING_REBASING;
        }
        if (new java.io.File(B(), "rebase-apply/applying").exists()) {
            return e60.t0.APPLY;
        }
        if (new java.io.File(B(), B50.S.p).exists()) {
            return e60.t0.REBASING;
        }
        if (new java.io.File(B(), "rebase-merge/interactive").exists()) {
            return e60.t0.REBASING_INTERACTIVE;
        }
        if (new java.io.File(B(), B50.S.o).exists()) {
            return e60.t0.REBASING_MERGE;
        }
        if (new java.io.File(B(), e60.C0805v.D0).exists()) {
            try {
                return !f2().t() ? e60.t0.MERGING_RESOLVED : e60.t0.MERGING;
            } catch (java.io.IOException e) {
                throw new java.io.UncheckedIOException(e);
            }
        }
        if (new java.io.File(B(), "BISECT_LOG").exists()) {
            return e60.t0.BISECTING;
        }
        if (new java.io.File(B(), e60.C0805v.E0).exists()) {
            try {
                return !f2().t() ? e60.t0.CHERRY_PICKING_RESOLVED : e60.t0.CHERRY_PICKING;
            } catch (java.io.IOException e2) {
                throw new java.io.UncheckedIOException(e2);
            }
        }
        if (!new java.io.File(B(), e60.C0805v.G0).exists()) {
            return e60.t0.SAFE;
        }
        try {
            return !f2().t() ? e60.t0.REVERTING_RESOLVED : e60.t0.REVERTING;
        } catch (java.io.IOException e3) {
            throw new java.io.UncheckedIOException(e3);
        }
    }

    public abstract void w1(boolean z);

    @A50.a
    public java.util.List<e60.C0781a0> w2(java.lang.String str, boolean z) throws java.io.IOException {
        return new e60.Z(this).d(str, z);
    }

    @A50.b
    public java.lang.String x() throws java.io.IOException {
        java.lang.String strQ = Q();
        if (strQ != null) {
            return I2(strQ);
        }
        return null;
    }

    @A50.b
    public e60.M x2() throws H50.A, java.io.IOException {
        if (W0() || B() == null) {
            throw new H50.A();
        }
        byte[] bArrI2 = i2(e60.C0805v.G0);
        if (bArrI2 == null) {
            return null;
        }
        return e60.M.K0(bArrI2, 0);
    }

    @A50.b
    public java.lang.String y2() throws java.io.IOException {
        return b2(e60.C0805v.F0);
    }

    @A50.a
    public abstract e60.u0 z();

    @A50.a
    public e60.h0 z2(java.lang.String str, java.lang.String str2) throws java.io.IOException {
        return m0().A(str, str2);
    }
}
