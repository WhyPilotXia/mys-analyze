package e60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class r {
    public static final java.lang.String[] d = new java.lang.String[0];
    public static final long e = 1024;
    public static final long f = 1048576;
    public static final long g = 1073741824;
    public static final int h = 10;
    public static final e60.B0 i;
    public static e60.B0 j;
    public static final java.lang.String k;
    public final I50.f a;
    public final java.util.concurrent.atomic.AtomicReference<e60.C0804u> b;
    public final e60.r c;

    public interface a {
        boolean matchConfigValue(java.lang.String str);

        java.lang.String toConfigValue();
    }

    public interface b<T> {
        T a(e60.r rVar);
    }

    public static class c {
        public final char[] a;
        public int b;

        public c(java.lang.String str) {
            this.a = str.toCharArray();
        }

        public int a() {
            int i = this.b;
            char[] cArr = this.a;
            if (i >= cArr.length) {
                return -1;
            }
            this.b = i + 1;
            return cArr[i];
        }

        public void b() {
            this.b--;
        }
    }

    static {
        e60.C0808y c0808y = new e60.C0808y();
        i = c0808y;
        j = c0808y;
        k = new java.lang.String();
    }

    public r() {
        this(null);
    }

    public static boolean K(java.lang.String str) {
        return str == k;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        r1 = r7.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004c, code lost:
    
        if (r1 < 0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004e, code lost:
    
        if (61 != r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0053, code lost:
    
        if (59 == r1) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0057, code lost:
    
        if (35 == r1) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0059, code lost:
    
        if (10 != r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005c, code lost:
    
        if (32 == r1) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005e, code lost:
    
        if (9 != r1) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006c, code lost:
    
        throw new H50.C0246g(P50.a.d().B);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006d, code lost:
    
        r7.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0074, code lost:
    
        return r0.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0080, code lost:
    
        throw new H50.C0246g(P50.a.d().Fc);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static java.lang.String Q(e60.r.c cVar) throws H50.C0246g {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        while (true) {
            int iA = cVar.a();
            if (iA < 0) {
                throw new H50.C0246g(P50.a.d().Fc);
            }
            if (61 == iA) {
                break;
            }
            if (32 == iA || 9 == iA) {
                break;
            }
            char c2 = (char) iA;
            if (java.lang.Character.isLetterOrDigit(c2) || iA == 45) {
                sb.append(c2);
            } else {
                if (10 != iA) {
                    throw new H50.C0246g(java.text.MessageFormat.format(P50.a.d().C, sb));
                }
                cVar.b();
                sb.append(c2);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0044, code lost:
    
        r1 = r5.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:
    
        if (r1 < 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004c, code lost:
    
        if (34 != r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004e, code lost:
    
        r5.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0055, code lost:
    
        return r0.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0056, code lost:
    
        if (32 == r1) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0058, code lost:
    
        if (9 != r1) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006e, code lost:
    
        throw new H50.C0246g(java.text.MessageFormat.format(P50.a.d().H, r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007a, code lost:
    
        throw new H50.C0246g(P50.a.d().Fc);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static java.lang.String R(e60.r.c cVar) throws H50.C0246g {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        while (true) {
            int iA = cVar.a();
            if (iA < 0) {
                throw new H50.C0246g(P50.a.d().Fc);
            }
            if (93 == iA) {
                cVar.b();
                break;
            }
            if (32 == iA || 9 == iA) {
                break;
            }
            char c2 = (char) iA;
            if (!java.lang.Character.isLetterOrDigit(c2) && 46 != iA && 45 != iA) {
                throw new H50.C0246g(java.text.MessageFormat.format(P50.a.d().H, sb));
            }
            sb.append(c2);
        }
    }

    public static java.lang.String S(e60.r.c cVar) throws H50.C0246g {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        while (true) {
            int iA = cVar.a();
            if (iA < 0) {
                break;
            }
            if (10 == iA) {
                throw new H50.C0246g(P50.a.d().H7);
            }
            if (92 == iA) {
                int iA2 = cVar.a();
                if (iA2 == -1) {
                    throw new H50.C0246g(P50.a.d().I3);
                }
                if (iA2 == 34 || iA2 == 92) {
                    sb.append((char) iA2);
                } else {
                    sb.append((char) iA2);
                }
            } else {
                if (34 == iA) {
                    break;
                }
                sb.append((char) iA);
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0031, code lost:
    
        if (r5 == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0033, code lost:
    
        r5.setLength(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0036, code lost:
    
        r10.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003d, code lost:
    
        if (r0.length() <= 0) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0043, code lost:
    
        return r0.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:?, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static java.lang.String T(e60.r.c cVar) throws H50.C0246g {
        int iA;
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        boolean z = true;
        java.lang.StringBuilder sb2 = null;
        boolean z2 = false;
        while (true) {
            int iA2 = cVar.a();
            if (iA2 < 0) {
                break;
            }
            if (10 != iA2) {
                if (!z2 && (59 == iA2 || 35 == iA2)) {
                    break;
                }
                char c2 = (char) iA2;
                if (!java.lang.Character.isWhitespace(c2)) {
                    if (sb2 != null) {
                        sb.append((java.lang.CharSequence) sb2);
                        sb2.setLength(0);
                    }
                    if (92 == iA2) {
                        iA = cVar.a();
                        if (iA == -1) {
                            throw new H50.C0246g(P50.a.d().I3);
                        }
                        if (iA != 10) {
                            if (iA == 13) {
                                int iA3 = cVar.a();
                                if (iA3 != 10) {
                                    if (iA3 >= 0) {
                                        cVar.b();
                                    }
                                }
                            } else if (iA == 34) {
                                sb.append('\"');
                            } else if (iA == 92) {
                                sb.append('\\');
                            } else if (iA == 98) {
                                sb.append('\b');
                            } else if (iA == 110) {
                                sb.append('\n');
                            } else {
                                if (iA != 116) {
                                    break;
                                }
                                sb.append('\t');
                            }
                        }
                    } else if (34 == iA2) {
                        z2 = !z2;
                    } else {
                        sb.append(c2);
                    }
                    z = false;
                } else if (!z) {
                    if (sb2 == null) {
                        sb2 = new java.lang.StringBuilder();
                    }
                    sb2.append(c2);
                }
            } else {
                if (z2) {
                    throw new H50.C0246g(P50.a.d().H7);
                }
                cVar.b();
            }
        }
        throw new H50.C0246g(java.text.MessageFormat.format(P50.a.d().D, java.lang.Character.isAlphabetic(iA) ? java.lang.Character.valueOf((char) iA) : d0(iA)));
    }

    public static void b0(e60.B0 b0) {
        if (b0 == null) {
            b0 = i;
        }
        j = b0;
    }

    public static <T> T[] c(T t) {
        try {
            return (T[]) ((java.lang.Object[]) t.getClass().getMethod("values", null).invoke(null, null));
        } catch (java.lang.Exception e2) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().N3, t.getClass().getName()), e2);
        }
    }

    public static java.lang.String d0(int i2) {
        return java.lang.String.format("\\u%04x", java.lang.Integer.valueOf(i2));
    }

    public static java.util.List<e60.C0803t> e(e60.C0804u c0804u, java.util.List<java.lang.String> list) {
        java.util.ArrayList arrayList = new java.util.ArrayList(c0804u.a.size() + list.size() + 1);
        arrayList.addAll(c0804u.a);
        return arrayList;
    }

    public static java.lang.String f(java.lang.String str) {
        if (str.isEmpty()) {
            return "\"\"";
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(str.length() + 2);
        sb.append('\"');
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == 0) {
                throw new java.lang.IllegalArgumentException(P50.a.d().B1);
            }
            if (cCharAt == '\n') {
                throw new java.lang.IllegalArgumentException(P50.a.d().A1);
            }
            if (cCharAt == '\"' || cCharAt == '\\') {
                sb.append('\\');
                sb.append(cCharAt);
            } else {
                sb.append(cCharAt);
            }
        }
        sb.append('\"');
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static java.lang.String g(java.lang.String str) {
        if (str.isEmpty()) {
            return "";
        }
        boolean z = str.charAt(0) == ' ' || str.charAt(str.length() - 1) == ' ';
        java.lang.StringBuilder sb = new java.lang.StringBuilder(str.length());
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == 0) {
                throw new java.lang.IllegalArgumentException(P50.a.d().C1);
            }
            if (cCharAt == ';') {
                sb.append(cCharAt);
                z = true;
            } else if (cCharAt == '\\') {
                sb.append('\\');
                sb.append('\\');
            } else if (cCharAt == '\"') {
                sb.append('\\');
                sb.append('\"');
            } else if (cCharAt != '#') {
                switch (cCharAt) {
                    case '\b':
                        sb.append('\\');
                        sb.append('b');
                        break;
                    case '\t':
                        sb.append('\\');
                        sb.append('t');
                        break;
                    case '\n':
                        sb.append('\\');
                        sb.append('n');
                        break;
                    default:
                        sb.append(cCharAt);
                        break;
                }
            }
        }
        if (!z) {
            return sb.toString();
        }
        return java.lang.String.valueOf('\"') + sb.toString() + '\"';
    }

    public static int h(java.util.List<e60.C0803t> list, java.lang.String str, java.lang.String str2, boolean z) {
        e60.C0803t c0803t;
        int i2 = 0;
        while (i2 < list.size()) {
            e60.C0803t c0803t2 = list.get(i2);
            if ((c0803t2.g == null || !z) && c0803t2.e(str, str2, null)) {
                do {
                    i2++;
                    if (i2 >= list.size()) {
                        break;
                    }
                    c0803t = list.get(i2);
                } while (c0803t.e(str, str2, c0803t.d));
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public java.nio.file.Path A(java.lang.String str, java.lang.String str2, java.lang.String str3, @A50.a v60.AbstractC1745f abstractC1745f, java.io.File file, java.nio.file.Path path) {
        return j.c(this, str, str2, str3, abstractC1745f, file, path);
    }

    public java.lang.String B(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        java.lang.String[] strArrC = C(str, str2, str3);
        if (strArrC != null) {
            return strArrC[strArrC.length - 1];
        }
        e60.r rVar = this.c;
        if (rVar != null) {
            return rVar.B(str, str2, str3);
        }
        return null;
    }

    public final java.lang.String[] C(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        return this.b.get().f(str, str2, str3);
    }

    public java.util.List<org.eclipse.jgit.transport.V0> D(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        return j.e(this, str, str2, str3);
    }

    public java.util.Set<java.lang.String> E() {
        return F().j();
    }

    public final e60.C0804u F() {
        e60.C0804u c0804u;
        e60.C0804u c0804u2;
        do {
            c0804u = this.b.get();
            e60.C0804u c0804uN = n();
            if (c0804u.c == c0804uN) {
                return c0804u;
            }
            c0804u2 = new e60.C0804u(c0804u.a, c0804uN);
        } while (!B.s0.a(this.b, c0804u, c0804u2));
        return c0804u2;
    }

    public java.lang.String G(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        return B(str, str2, str3);
    }

    public java.lang.String[] H(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        e60.r rVar = this.c;
        java.lang.String[] strArrH = rVar != null ? rVar.H(str, str2, str3) : d;
        java.lang.String[] strArrC = C(str, str2, str3);
        if (strArrC == null) {
            return strArrH;
        }
        if (strArrH.length == 0) {
            return strArrC;
        }
        java.lang.String[] strArr = new java.lang.String[strArrH.length + strArrC.length];
        int length = strArrH.length;
        java.lang.System.arraycopy(strArrH, 0, strArr, 0, length);
        java.lang.System.arraycopy(strArrC, 0, strArr, length, strArrC.length);
        return strArr;
    }

    public java.util.Set<java.lang.String> I(java.lang.String str) {
        return F().k(str);
    }

    public long J(java.lang.String str, java.lang.String str2, java.lang.String str3, long j2, java.util.concurrent.TimeUnit timeUnit) {
        return j.d(this, str, str2, str3, j2, timeUnit);
    }

    public boolean L(byte[] bArr) {
        return bArr.length >= 3 && bArr[0] == -17 && bArr[1] == -69 && bArr[2] == -65;
    }

    public final e60.C0804u M() {
        return new e60.C0804u(java.util.Collections.emptyList(), n());
    }

    public final e60.C0804u N(java.util.List<e60.C0803t> list) {
        return new e60.C0804u(java.util.Collections.unmodifiableList(list), n());
    }

    public boolean O() {
        return true;
    }

    public byte[] P(java.lang.String str) throws H50.C0246g {
        return null;
    }

    public final e60.C0804u U(e60.C0804u c0804u, java.lang.String str, java.lang.String str2, java.lang.String str3, java.util.List<java.lang.String> list) {
        java.util.List<e60.C0803t> listE = e(c0804u, list);
        int i2 = 0;
        int size = -1;
        int i3 = 0;
        while (i2 < listE.size() && i3 < list.size()) {
            e60.C0803t c0803t = listE.get(i2);
            if (c0803t.g == null && c0803t.e(str, str2, str3)) {
                listE.set(i2, c0803t.c(list.get(i3)));
                size = i2 + 1;
                i3++;
            }
            i2++;
        }
        if (i3 == list.size() && i2 < listE.size()) {
            while (i2 < listE.size()) {
                int i4 = i2 + 1;
                e60.C0803t c0803t2 = listE.get(i2);
                if (c0803t2.g == null && c0803t2.e(str, str2, str3)) {
                    listE.remove(i2);
                } else {
                    i2 = i4;
                }
            }
        }
        if (i3 < list.size() && i2 == listE.size()) {
            if (size < 0) {
                size = h(listE, str, str2, true);
            }
            if (size < 0) {
                e60.C0803t c0803t3 = new e60.C0803t();
                c0803t3.b = str;
                c0803t3.c = str2;
                listE.add(c0803t3);
                size = listE.size();
            }
            while (i3 < list.size()) {
                e60.C0803t c0803t4 = new e60.C0803t();
                c0803t4.b = str;
                c0803t4.c = str2;
                c0803t4.d = str3;
                c0803t4.e = list.get(i3);
                listE.add(size, c0803t4);
                size++;
                i3++;
            }
        }
        return N(listE);
    }

    public void V(java.lang.String str, java.lang.String str2, java.lang.String str3, boolean z) {
        Z(str, str2, str3, z ? "true" : "false");
    }

    public <T extends java.lang.Enum<?>> void W(java.lang.String str, java.lang.String str2, java.lang.String str3, T t) {
        Z(str, str2, str3, t instanceof e60.r.a ? ((e60.r.a) t).toConfigValue() : t.name().toLowerCase(java.util.Locale.ROOT).replace('_', ' '));
    }

    public void X(java.lang.String str, java.lang.String str2, java.lang.String str3, int i2) {
        Y(str, str2, str3, i2);
    }

    public void Y(java.lang.String str, java.lang.String str2, java.lang.String str3, long j2) {
        java.lang.String strValueOf;
        if (j2 >= g && j2 % g == 0) {
            strValueOf = java.lang.String.valueOf(java.lang.String.valueOf(j2 / g)) + "g";
        } else if (j2 >= f && j2 % f == 0) {
            strValueOf = java.lang.String.valueOf(java.lang.String.valueOf(j2 / f)) + "m";
        } else if (j2 < e || j2 % e != 0) {
            strValueOf = java.lang.String.valueOf(j2);
        } else {
            strValueOf = java.lang.String.valueOf(java.lang.String.valueOf(j2 / e)) + "k";
        }
        Z(str, str2, str3, strValueOf);
    }

    public void Z(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4) {
        a0(str, str2, str3, java.util.Collections.singletonList(str4));
    }

    public I50.e a(I50.b bVar) {
        return this.a.b(bVar);
    }

    public void a0(java.lang.String str, java.lang.String str2, java.lang.String str3, java.util.List<java.lang.String> list) {
        e60.C0804u c0804u;
        do {
            c0804u = this.b.get();
        } while (!B.s0.a(this.b, c0804u, U(c0804u, str, str2, str3, list)));
        if (O()) {
            i();
        }
    }

    public final void b(java.util.List<e60.C0803t> list, e60.C0803t c0803t, int i2) throws H50.C0246g {
        java.lang.String str;
        if (!c0803t.d.equalsIgnoreCase("path") || (str = c0803t.e) == null || str.equals(k)) {
            throw new H50.C0246g(java.text.MessageFormat.format(P50.a.d().Z5, c0803t));
        }
        byte[] bArrP = P(c0803t.e);
        if (bArrP == null) {
            return;
        }
        try {
            list.addAll(k(L(bArrP) ? v60.O.g(java.nio.charset.StandardCharsets.UTF_8, bArrP, 3, bArrP.length) : v60.O.h(bArrP), i2 + 1, c0803t.e));
        } catch (H50.C0246g e2) {
            throw new H50.C0246g(java.text.MessageFormat.format(P50.a.d().Q0, c0803t.e), e2);
        }
    }

    public java.lang.String c0() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (e60.C0803t c0803t : this.b.get().a) {
            if (c0803t.g == null) {
                java.lang.String str = c0803t.a;
                if (str != null) {
                    sb.append(str);
                }
                java.lang.String str2 = c0803t.b;
                if (str2 != null && c0803t.d == null) {
                    sb.append('[');
                    sb.append(c0803t.b);
                    if (c0803t.c != null) {
                        sb.append(' ');
                        java.lang.String strG = g(c0803t.c);
                        boolean z = strG.startsWith(q20.g.g) && strG.endsWith(q20.g.g);
                        if (!z) {
                            sb.append('\"');
                        }
                        sb.append(strG);
                        if (!z) {
                            sb.append('\"');
                        }
                    }
                    sb.append(']');
                } else if (str2 != null && c0803t.d != null) {
                    java.lang.String str3 = c0803t.a;
                    if (str3 == null || "".equals(str3)) {
                        sb.append('\t');
                    }
                    sb.append(c0803t.d);
                    if (!K(c0803t.e)) {
                        sb.append(" =");
                        if (c0803t.e != null) {
                            sb.append(' ');
                            sb.append(g(c0803t.e));
                        }
                    }
                    if (c0803t.f != null) {
                        sb.append(' ');
                    }
                }
                java.lang.String str4 = c0803t.f;
                if (str4 != null) {
                    sb.append(str4);
                }
                sb.append('\n');
            }
        }
        return sb.toString();
    }

    public void d() {
        this.b.set(M());
    }

    public void e0(e60.r.b<?> bVar) {
        this.b.get().b.remove(bVar);
    }

    public void f0(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        a0(str, str2, str3, java.util.Collections.emptyList());
    }

    public final e60.C0804u g0(e60.C0804u c0804u, java.lang.String str, java.lang.String str2) {
        java.util.ArrayList arrayList = new java.util.ArrayList(c0804u.a.size());
        boolean z = false;
        for (e60.C0803t c0803t : c0804u.a) {
            if (c0803t.g == null && c0803t.d(str, str2)) {
                z = true;
            } else if (!z || c0803t.b != null || c0803t.c != null) {
                arrayList.add(c0803t);
            }
        }
        return N(arrayList);
    }

    public void h0(java.lang.String str, java.lang.String str2) {
        e60.C0804u c0804u;
        do {
            c0804u = this.b.get();
        } while (!B.s0.a(this.b, c0804u, g0(c0804u, str, str2)));
    }

    public void i() {
        this.a.g(new I50.a());
    }

    public void j(java.lang.String str) throws H50.C0246g {
        this.b.set(N(k(str, 1, null)));
    }

    public final java.util.List<e60.C0803t> k(java.lang.String str, int i2, java.lang.String str2) throws H50.C0246g {
        if (i2 > 10) {
            throw new H50.C0246g(P50.a.d().Yb);
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        e60.r.c cVar = new e60.r.c(str);
        e60.C0803t c0803t = new e60.C0803t();
        c0803t.g = str2;
        e60.C0803t c0803t2 = null;
        while (true) {
            int iA = cVar.a();
            if (-1 == iA) {
                if (c0803t.b != null) {
                    arrayList.add(c0803t);
                }
                return arrayList;
            }
            char c2 = (char) iA;
            if ('\n' == c2) {
                arrayList.add(c0803t);
                if (c0803t.b != null) {
                    c0803t2 = c0803t;
                }
                c0803t = new e60.C0803t();
                c0803t.g = str2;
            } else {
                java.lang.String str3 = c0803t.f;
                if (str3 != null) {
                    c0803t.f = java.lang.String.valueOf(str3) + c2;
                } else if (';' == c2 || '#' == c2) {
                    c0803t.f = java.lang.String.valueOf(c2);
                } else if (c0803t.b == null && java.lang.Character.isWhitespace(c2)) {
                    if (c0803t.a == null) {
                        c0803t.a = "";
                    }
                    c0803t.a = java.lang.String.valueOf(c0803t.a) + c2;
                } else if ('[' == c2) {
                    c0803t.b = R(cVar);
                    int iA2 = cVar.a();
                    if (34 == iA2) {
                        c0803t.c = S(cVar);
                        iA2 = cVar.a();
                    }
                    if (93 != iA2) {
                        throw new H50.C0246g(P50.a.d().E);
                    }
                    c0803t.f = "";
                } else {
                    if (c0803t2 == null) {
                        throw new H50.C0246g(P50.a.d().Y5);
                    }
                    c0803t.b = c0803t2.b;
                    c0803t.c = c0803t2.c;
                    cVar.b();
                    java.lang.String strQ = Q(cVar);
                    c0803t.d = strQ;
                    if (strQ.endsWith(b60.C0535b.h)) {
                        c0803t.d = c0803t.d.substring(0, r4.length() - 1);
                        c0803t.e = k;
                    } else {
                        c0803t.e = T(cVar);
                    }
                    if (c0803t.b.equalsIgnoreCase("include")) {
                        b(arrayList, c0803t, i2);
                    }
                }
            }
        }
    }

    public <T> T l(e60.r.b<T> bVar) {
        e60.C0804u c0804uF = F();
        T t = (T) c0804uF.b.get(bVar);
        if (t != null) {
            return t;
        }
        T tA = bVar.a(this);
        c0804uF.b.put(bVar, tA);
        return tA;
    }

    public e60.r m() {
        return this.c;
    }

    public final e60.C0804u n() {
        e60.r rVar = this.c;
        if (rVar != null) {
            return rVar.F();
        }
        return null;
    }

    public boolean o(java.lang.String str, java.lang.String str2, java.lang.String str3, boolean z) {
        return j.a(this, str, str2, str3, z);
    }

    public boolean p(java.lang.String str, java.lang.String str2, boolean z) {
        return j.a(this, str, null, str2, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T extends java.lang.Enum<?>> T q(java.lang.String str, java.lang.String str2, java.lang.String str3, T t) {
        return (T) j.g(this, (java.lang.Enum[]) c(t), str, str2, str3, t);
    }

    public <T extends java.lang.Enum<?>> T r(T[] tArr, java.lang.String str, java.lang.String str2, java.lang.String str3, T t) {
        return (T) j.g(this, tArr, str, str2, str3, t);
    }

    public int s(java.lang.String str, java.lang.String str2, int i2) {
        return j.f(this, str, null, str2, i2);
    }

    public int t(java.lang.String str, java.lang.String str2, java.lang.String str3, int i2) {
        return j.f(this, str, str2, str3, i2);
    }

    public long u(java.lang.String str, java.lang.String str2, long j2) {
        return j.b(this, str, null, str2, j2);
    }

    public long v(java.lang.String str, java.lang.String str2, java.lang.String str3, long j2) {
        return j.b(this, str, str2, str3, j2);
    }

    public java.util.Set<java.lang.String> w(java.lang.String str) {
        return x(str, null);
    }

    public java.util.Set<java.lang.String> x(java.lang.String str, java.lang.String str2) {
        return F().g(str, str2);
    }

    public java.util.Set<java.lang.String> y(java.lang.String str, java.lang.String str2, boolean z) {
        return F().h(str, str2, z);
    }

    public java.util.Set<java.lang.String> z(java.lang.String str, boolean z) {
        return F().h(str, null, z);
    }

    public r(e60.r rVar) {
        this.a = new I50.f();
        this.c = rVar;
        this.b = new java.util.concurrent.atomic.AtomicReference<>(M());
    }
}
