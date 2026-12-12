package Y30;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class i {
    public static final java.lang.String a = "application/x-www-form-urlencoded";
    public static final java.lang.String b = "&";
    public static final java.lang.String c = "=";
    public static final char[] d = {'&'};
    public static final java.util.BitSet e = new java.util.BitSet(256);
    public static final java.util.BitSet f = new java.util.BitSet(256);
    public static final java.util.BitSet g = new java.util.BitSet(256);
    public static final java.util.BitSet h = new java.util.BitSet(256);
    public static final java.util.BitSet i = new java.util.BitSet(256);
    public static final java.util.BitSet j = new java.util.BitSet(256);
    public static final java.util.BitSet k = new java.util.BitSet(256);
    public static final int l = 16;

    static {
        for (int i2 = 97; i2 <= 122; i2++) {
            e.set(i2);
        }
        for (int i3 = 65; i3 <= 90; i3++) {
            e.set(i3);
        }
        for (int i4 = 48; i4 <= 57; i4++) {
            e.set(i4);
        }
        java.util.BitSet bitSet = e;
        bitSet.set(95);
        bitSet.set(45);
        bitSet.set(46);
        bitSet.set(42);
        k.or(bitSet);
        bitSet.set(33);
        bitSet.set(U50.C0402m0.m);
        bitSet.set(39);
        bitSet.set(40);
        bitSet.set(41);
        java.util.BitSet bitSet2 = f;
        bitSet2.set(44);
        bitSet2.set(59);
        bitSet2.set(58);
        bitSet2.set(36);
        bitSet2.set(38);
        bitSet2.set(43);
        bitSet2.set(61);
        java.util.BitSet bitSet3 = g;
        bitSet3.or(bitSet);
        bitSet3.or(bitSet2);
        java.util.BitSet bitSet4 = h;
        bitSet4.or(bitSet);
        bitSet4.set(47);
        bitSet4.set(59);
        bitSet4.set(58);
        bitSet4.set(64);
        bitSet4.set(38);
        bitSet4.set(61);
        bitSet4.set(43);
        bitSet4.set(36);
        bitSet4.set(44);
        java.util.BitSet bitSet5 = j;
        bitSet5.set(59);
        bitSet5.set(47);
        bitSet5.set(63);
        bitSet5.set(58);
        bitSet5.set(64);
        bitSet5.set(38);
        bitSet5.set(61);
        bitSet5.set(43);
        bitSet5.set(36);
        bitSet5.set(44);
        bitSet5.set(91);
        bitSet5.set(93);
        java.util.BitSet bitSet6 = i;
        bitSet6.or(bitSet5);
        bitSet6.or(bitSet);
    }

    public static java.lang.String a(java.lang.String str, java.lang.String str2) {
        if (str == null) {
            return null;
        }
        return o(str, str2 != null ? java.nio.charset.Charset.forName(str2) : P30.C0303c.e, true);
    }

    public static java.lang.String b(java.lang.String str, java.nio.charset.Charset charset) {
        if (str == null) {
            return null;
        }
        if (charset == null) {
            charset = P30.C0303c.e;
        }
        return o(str, charset, true);
    }

    public static java.lang.String c(java.lang.String str, java.nio.charset.Charset charset) {
        return p(str, charset, i, false);
    }

    public static java.lang.String d(java.lang.String str, java.nio.charset.Charset charset) {
        return p(str, charset, h, false);
    }

    public static java.lang.String e(java.lang.String str, java.nio.charset.Charset charset) {
        return p(str, charset, g, false);
    }

    public static java.lang.String f(java.lang.String str, java.lang.String str2) {
        if (str == null) {
            return null;
        }
        return p(str, str2 != null ? java.nio.charset.Charset.forName(str2) : P30.C0303c.e, k, true);
    }

    public static java.lang.String g(java.lang.String str, java.nio.charset.Charset charset) {
        if (str == null) {
            return null;
        }
        if (charset == null) {
            charset = P30.C0303c.e;
        }
        return p(str, charset, k, true);
    }

    public static java.lang.String h(java.lang.Iterable<? extends P30.E> iterable, java.nio.charset.Charset charset) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (P30.E e2 : iterable) {
            java.lang.String strG = g(e2.getName(), charset);
            java.lang.String strG2 = g(e2.getValue(), charset);
            if (sb.length() > 0) {
                sb.append(b);
            }
            sb.append(strG);
            if (strG2 != null) {
                sb.append("=");
                sb.append(strG2);
            }
        }
        return sb.toString();
    }

    public static java.lang.String i(java.util.List<? extends P30.E> list, java.lang.String str) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (P30.E e2 : list) {
            java.lang.String strF = f(e2.getName(), str);
            java.lang.String strF2 = f(e2.getValue(), str);
            if (sb.length() > 0) {
                sb.append(b);
            }
            sb.append(strF);
            if (strF2 != null) {
                sb.append("=");
                sb.append(strF2);
            }
        }
        return sb.toString();
    }

    public static boolean j(P30.InterfaceC0313m interfaceC0313m) throws P30.G {
        P30.InterfaceC0306f interfaceC0306fA = interfaceC0313m.a();
        if (interfaceC0306fA != null) {
            P30.InterfaceC0307g[] interfaceC0307gArrA = interfaceC0306fA.a();
            if (interfaceC0307gArrA.length > 0) {
                return interfaceC0307gArrA[0].getName().equalsIgnoreCase("application/x-www-form-urlencoded");
            }
        }
        return false;
    }

    public static java.util.List<P30.E> k(P30.InterfaceC0313m interfaceC0313m) throws P30.G, java.io.IOException, java.nio.charset.UnsupportedCharsetException {
        java.lang.String strH;
        i40.C1019g c1019gE = i40.C1019g.e(interfaceC0313m);
        if (c1019gE == null || !c1019gE.g().equalsIgnoreCase("application/x-www-form-urlencoded") || (strH = z40.d.h(interfaceC0313m, P30.C0303c.f)) == null || strH.length() <= 0) {
            return java.util.Collections.emptyList();
        }
        java.nio.charset.Charset charsetF = c1019gE.f();
        if (charsetF == null) {
            charsetF = y40.C1889e.t;
        }
        return l(strH, charsetF);
    }

    public static java.util.List<P30.E> l(java.lang.String str, java.nio.charset.Charset charset) {
        if (str == null) {
            return java.util.Collections.emptyList();
        }
        v40.C1658g c1658g = v40.C1658g.a;
        z40.C1928b c1928b = new z40.C1928b(str.length());
        c1928b.c(str);
        v40.C1675x c1675x = new v40.C1675x(0, c1928b.s());
        java.util.ArrayList arrayList = new java.util.ArrayList();
        while (!c1675x.a()) {
            P30.E eK = c1658g.k(c1928b, c1675x, d);
            if (eK.getName().length() > 0) {
                arrayList.add(new v40.C1665n(b(eK.getName(), charset), b(eK.getValue(), charset)));
            }
        }
        return arrayList;
    }

    public static java.util.List<P30.E> m(java.net.URI uri, java.lang.String str) {
        java.lang.String rawQuery = uri.getRawQuery();
        if (rawQuery == null || rawQuery.length() <= 0) {
            return java.util.Collections.emptyList();
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        n(arrayList, new java.util.Scanner(rawQuery), str);
        return arrayList;
    }

    public static void n(java.util.List<P30.E> list, java.util.Scanner scanner, java.lang.String str) {
        java.lang.String strA;
        java.lang.String strA2;
        scanner.useDelimiter(b);
        while (scanner.hasNext()) {
            java.lang.String next = scanner.next();
            int iIndexOf = next.indexOf("=");
            if (iIndexOf != -1) {
                strA = a(next.substring(0, iIndexOf).trim(), str);
                strA2 = a(next.substring(iIndexOf + 1).trim(), str);
            } else {
                strA = a(next.trim(), str);
                strA2 = null;
            }
            list.add(new v40.C1665n(strA, strA2));
        }
    }

    public static java.lang.String o(java.lang.String str, java.nio.charset.Charset charset, boolean z) {
        if (str == null) {
            return null;
        }
        java.nio.ByteBuffer byteBufferAllocate = java.nio.ByteBuffer.allocate(str.length());
        java.nio.CharBuffer charBufferWrap = java.nio.CharBuffer.wrap(str);
        while (charBufferWrap.hasRemaining()) {
            char c2 = charBufferWrap.get();
            if (c2 == '%' && charBufferWrap.remaining() >= 2) {
                char c3 = charBufferWrap.get();
                char c4 = charBufferWrap.get();
                int iDigit = java.lang.Character.digit(c3, 16);
                int iDigit2 = java.lang.Character.digit(c4, 16);
                if (iDigit == -1 || iDigit2 == -1) {
                    byteBufferAllocate.put(r20.e.c);
                    byteBufferAllocate.put((byte) c3);
                    byteBufferAllocate.put((byte) c4);
                } else {
                    byteBufferAllocate.put((byte) ((iDigit << 4) + iDigit2));
                }
            } else if (z && c2 == '+') {
                byteBufferAllocate.put((byte) 32);
            } else {
                byteBufferAllocate.put((byte) c2);
            }
        }
        byteBufferAllocate.flip();
        return charset.decode(byteBufferAllocate).toString();
    }

    public static java.lang.String p(java.lang.String str, java.nio.charset.Charset charset, java.util.BitSet bitSet, boolean z) {
        if (str == null) {
            return null;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        java.nio.ByteBuffer byteBufferEncode = charset.encode(str);
        while (byteBufferEncode.hasRemaining()) {
            byte b2 = byteBufferEncode.get();
            int i2 = b2 & v60.C1740a.b;
            if (bitSet.get(i2)) {
                sb.append((char) i2);
            } else if (z && i2 == 32) {
                sb.append('+');
            } else {
                sb.append("%");
                char upperCase = java.lang.Character.toUpperCase(java.lang.Character.forDigit((i2 >> 4) & 15, 16));
                char upperCase2 = java.lang.Character.toUpperCase(java.lang.Character.forDigit(b2 & 15, 16));
                sb.append(upperCase);
                sb.append(upperCase2);
            }
        }
        return sb.toString();
    }
}
