package e60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class K {
    public static final byte[] i = e60.C0805v.d("tree ");
    public static final byte[] j = e60.C0805v.d("parent ");
    public static final byte[] k = e60.C0805v.d("author ");
    public static final byte[] l = e60.C0805v.d("committer ");
    public static final byte[] m = e60.C0805v.d("encoding ");
    public static final byte[] n = e60.C0805v.d("object ");
    public static final byte[] o = e60.C0805v.d("type ");
    public static final byte[] p = e60.C0805v.d("tag ");
    public static final byte[] q = e60.C0805v.d("tagger ");
    public static final byte[] r = e60.C0805v.d(e60.C0805v.u0);
    public e60.Q d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final e60.I a = new e60.I();
    public final v60.H b = new v60.H();
    public java.util.EnumSet<e60.K.a> c = java.util.EnumSet.allOf(e60.K.a.class);
    public final java.util.List<e60.C0774B> h = new java.util.ArrayList();

    public enum a {
        NULL_SHA1,
        DUPLICATE_ENTRIES,
        TREE_NOT_SORTED,
        ZERO_PADDED_FILEMODE,
        EMPTY_NAME,
        FULL_PATHNAME,
        HAS_DOT,
        HAS_DOTDOT,
        HAS_DOTGIT,
        BAD_OBJECT_SHA1,
        BAD_PARENT_SHA1,
        BAD_TREE_SHA1,
        MISSING_AUTHOR,
        MISSING_COMMITTER,
        MISSING_OBJECT,
        MISSING_TREE,
        MISSING_TYPE_ENTRY,
        MISSING_TAG_ENTRY,
        BAD_DATE,
        BAD_EMAIL,
        BAD_TIMEZONE,
        MISSING_EMAIL,
        MISSING_SPACE_BEFORE_DATE,
        GITMODULES_BLOB,
        GITMODULES_LARGE,
        GITMODULES_NAME,
        GITMODULES_PARSE,
        GITMODULES_PATH,
        GITMODULES_SYMLINK,
        GITMODULES_URL,
        UNKNOWN_TYPE,
        WIN32_BAD_NAME,
        BAD_UTF8;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static e60.K.a[] valuesCustom() {
            e60.K.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            e60.K.a[] aVarArr = new e60.K.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }

        public java.lang.String getMessageId() {
            java.lang.String strName = name();
            java.lang.StringBuilder sb = new java.lang.StringBuilder(strName.length());
            int i = 0;
            while (i < strName.length()) {
                char cCharAt = strName.charAt(i);
                if (cCharAt != '_') {
                    sb.append(v60.e0.k(cCharAt));
                } else {
                    i++;
                    sb.append(strName.charAt(i));
                }
                i++;
            }
            return sb.toString();
        }
    }

    public static boolean C(byte[] bArr, int i2, int i3) {
        int i4;
        if (u(bArr, i2)) {
            int i5 = i3 - 1;
            int i6 = 0;
            boolean z = false;
            while (true) {
                i4 = i2 + 2;
                if (i4 >= i5) {
                    break;
                }
                byte b = bArr[i5];
                if (b != 46) {
                    if (b != 32) {
                        break;
                    }
                    z = true;
                } else {
                    i6++;
                }
                i5--;
            }
            if (i5 == i4 && (i6 == 1 || z)) {
                return true;
            }
        }
        return false;
    }

    public static boolean D(byte b) {
        return 49 <= b && b <= 57;
    }

    public static java.lang.String S(byte[] bArr, int i2, int i3) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder("0x");
        while (i2 < i3) {
            sb.append(java.lang.String.format("%02x", java.lang.Byte.valueOf(bArr[i2])));
            i2++;
        }
        return sb.toString();
    }

    public static char T(byte b) {
        return (65 > b || b > 90) ? (char) b : (char) (b + 32);
    }

    public static boolean r(byte[] bArr, int i2, int i3) {
        int iB;
        int length = bArr.length;
        int i4 = i3 + 21;
        while (true) {
            int i5 = 0;
            while (i4 < length) {
                int i6 = i4 + 1;
                byte b = bArr[i4];
                if (32 == b) {
                    int i7 = i6;
                    while (i7 != length) {
                        int i8 = i7 + 1;
                        if (bArr[i7] != 0) {
                            i7 = i8;
                        } else {
                            if (i4 + 2 == i8 || (iB = v60.J.b(bArr, i2, i3, bArr, i6, i7, i5)) < 0) {
                                return false;
                            }
                            if (iB == 0) {
                                return true;
                            }
                            i4 = i7 + 21;
                        }
                    }
                    return false;
                }
                i5 = (i5 << 3) + (b - 48);
                i4 = i6;
            }
            return false;
        }
    }

    public static boolean u(byte[] bArr, int i2) {
        return T(bArr[i2]) == 'g' && T(bArr[i2 + 1]) == 'i' && T(bArr[i2 + 2]) == 't';
    }

    public static boolean v(byte[] bArr, int i2, int i3) {
        return i3 - i2 == 5 && T(bArr[i2]) == 'g' && T(bArr[i2 + 1]) == 'i' && T(bArr[i2 + 2]) == 't' && bArr[i2 + 3] == 126 && bArr[i2 + 4] == 49;
    }

    public static boolean x(byte b) {
        if (b == 34 || b == 42 || b == 58 || b == 60 || b == 92 || b == 124 || b == 62 || b == 63) {
            return true;
        }
        return 1 <= b && b <= 31;
    }

    public final boolean A(byte[] bArr, int i2, int i3, byte[] bArr2, @A50.b e60.AbstractC0782b abstractC0782b) throws H50.C0247h {
        int i4 = 0;
        boolean z = false;
        while (i2 < i3) {
            byte b = bArr[i2];
            if (b != -30) {
                if (b != -17) {
                    if (i4 == bArr2.length) {
                        return false;
                    }
                    i2++;
                    byte bT = T(b);
                    int i5 = i4 + 1;
                    if (bT != bArr2[i4]) {
                        return false;
                    }
                    i4 = i5;
                } else if (!q(bArr, i2, i3, abstractC0782b) || bArr[i2 + 1] != -69 || bArr[i2 + 2] != -65) {
                    return false;
                }
            } else {
                if (!q(bArr, i2, i3, abstractC0782b)) {
                    return false;
                }
                byte b2 = bArr[i2 + 1];
                if (b2 == -128) {
                    byte b3 = bArr[i2 + 2];
                    switch (b3) {
                        default:
                            switch (b3) {
                                case -86:
                                case -85:
                                case -84:
                                case -83:
                                case -82:
                                    break;
                                default:
                                    return false;
                            }
                        case -116:
                        case org.chromium.net.M.v4 /* -115 */:
                        case org.chromium.net.M.u4 /* -114 */:
                        case org.chromium.net.M.t4 /* -113 */:
                            i2 += 3;
                            z = true;
                    }
                } else {
                    if (b2 != -127) {
                        return false;
                    }
                    switch (bArr[i2 + 2]) {
                        case -86:
                        case -85:
                        case -84:
                        case -83:
                        case -82:
                        case -81:
                            break;
                        default:
                            return false;
                    }
                }
            }
            i2 += 3;
            z = true;
        }
        return i4 == bArr2.length && z;
    }

    public final boolean B(byte[] bArr, int i2, int i3) {
        byte b;
        int i4 = i3 - i2;
        if (i4 == 11) {
            return F(bArr, i2, r);
        }
        if (i4 != 8) {
            return false;
        }
        if (F(bArr, i2, new byte[]{103, X50.r.i, 116, 109, X50.r.g, 100, 126})) {
            i2 += 6;
        } else {
            byte[] bArr2 = {103, X50.r.i, 55, 101, 98, 97};
            int i5 = 0;
            while (i5 < 6) {
                byte bT = (byte) T(bArr[i2]);
                if (bT == 126) {
                    break;
                }
                if (bT != bArr2[i5]) {
                    return false;
                }
                i5++;
                i2++;
            }
        }
        if (i3 - i2 >= 2 && bArr[i2] == 126 && (b = bArr[i2 + 1]) >= 49 && b <= 57) {
            for (int i6 = i2 + 2; i6 != i3; i6++) {
                byte b2 = bArr[i6];
                if (b2 >= 48 && b2 <= 57) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean E(byte[] bArr, byte[] bArr2) {
        int iV = v60.O.v(bArr, this.b.a, bArr2);
        if (iV < 0) {
            return false;
        }
        this.b.a = iV;
        return true;
    }

    public final boolean F(byte[] bArr, int i2, byte[] bArr2) {
        if (bArr2.length + i2 > bArr.length) {
            return false;
        }
        int i3 = 0;
        while (i3 < bArr2.length) {
            if (T(bArr[i2]) != bArr2[i3]) {
                return false;
            }
            i3++;
            i2++;
        }
        return true;
    }

    @A50.b
    public e60.InterfaceC0797m G() {
        return null;
    }

    public final java.lang.String H(byte[] bArr, int i2, int i3) {
        java.lang.String lowerCase = v60.O.i(bArr, i2, i3).toLowerCase(java.util.Locale.US);
        return this.g ? java.text.Normalizer.normalize(lowerCase, java.text.Normalizer.Form.NFC) : lowerCase;
    }

    public final void I(@A50.a e60.K.a aVar, @A50.b e60.AbstractC0782b abstractC0782b, java.lang.String str) throws H50.C0247h {
        e60.Q q2;
        if (this.c.contains(aVar)) {
            if (abstractC0782b == null || (q2 = this.d) == null || !q2.o(abstractC0782b)) {
                if (abstractC0782b == null) {
                    throw new H50.C0247h(str);
                }
                throw new H50.C0247h(aVar, abstractC0782b, str);
            }
        }
    }

    public void J() {
        this.h.clear();
    }

    public final int K(byte[] bArr, int i2, int i3, @A50.b e60.AbstractC0782b abstractC0782b) throws H50.C0247h {
        while (i2 < i3) {
            byte b = bArr[i2];
            if (b == 0) {
                return i2;
            }
            if (b == 47) {
                I(e60.K.a.FULL_PATHNAME, abstractC0782b, P50.a.d().o2);
            }
            if (this.f && x(b)) {
                if (b > 31) {
                    throw new H50.C0247h(java.lang.String.format(P50.a.d().m2, java.lang.Byte.valueOf(b)));
                }
                throw new H50.C0247h(java.lang.String.format(P50.a.d().l2, java.lang.Integer.valueOf(b & v60.C1740a.b)));
            }
            i2++;
        }
        return i2;
    }

    public e60.K L(boolean z) {
        this.e = z;
        return this;
    }

    public e60.K M(boolean z) {
        return N(e60.K.a.ZERO_PADDED_FILEMODE, z);
    }

    public e60.K N(e60.K.a aVar, boolean z) {
        if (z) {
            this.c.remove(aVar);
        } else {
            this.c.add(aVar);
        }
        return this;
    }

    public e60.K O(@A50.b java.util.Set<e60.K.a> set) {
        java.util.EnumSet<e60.K.a> enumSetAllOf = java.util.EnumSet.allOf(e60.K.a.class);
        this.c = enumSetAllOf;
        if (set != null) {
            enumSetAllOf.removeAll(set);
        }
        return this;
    }

    public e60.K P(boolean z) {
        this.g = z;
        return this;
    }

    public e60.K Q(boolean z) {
        this.f = z;
        return this;
    }

    public e60.K R(@A50.b e60.Q q2) {
        this.d = q2;
        return this;
    }

    public void a(int i2, byte[] bArr) throws H50.C0247h {
        b(t(i2, bArr), i2, bArr);
    }

    public void b(@A50.b e60.AbstractC0782b abstractC0782b, int i2, byte[] bArr) throws H50.C0247h {
        if (i2 == 1) {
            d(abstractC0782b, bArr);
            return;
        }
        if (i2 == 2) {
            o(abstractC0782b, bArr);
            return;
        }
        if (i2 != 3) {
            if (i2 != 4) {
                I(e60.K.a.UNKNOWN_TYPE, abstractC0782b, java.text.MessageFormat.format(P50.a.d().j2, java.lang.Integer.valueOf(i2)));
                return;
            } else {
                m(abstractC0782b, bArr);
                return;
            }
        }
        e60.InterfaceC0797m interfaceC0797mG = G();
        if (interfaceC0797mG == null) {
            c(bArr);
        } else {
            interfaceC0797mG.update(bArr, 0, bArr.length);
            interfaceC0797mG.a(abstractC0782b);
        }
    }

    public void c(byte[] bArr) throws H50.C0247h {
    }

    public void d(@A50.b e60.AbstractC0782b abstractC0782b, byte[] bArr) throws H50.C0247h {
        this.b.a = 0;
        if (!E(bArr, i)) {
            I(e60.K.a.MISSING_TREE, abstractC0782b, P50.a.d().y2);
        } else if (!f(bArr)) {
            I(e60.K.a.BAD_TREE_SHA1, abstractC0782b, P50.a.d().h2);
        }
        while (E(bArr, j)) {
            if (!f(bArr)) {
                I(e60.K.a.BAD_PARENT_SHA1, abstractC0782b, P50.a.d().g2);
            }
        }
        if (E(bArr, k)) {
            l(bArr, abstractC0782b);
        } else {
            I(e60.K.a.MISSING_AUTHOR, abstractC0782b, P50.a.d().t2);
        }
        if (E(bArr, l)) {
            l(bArr, abstractC0782b);
        } else {
            I(e60.K.a.MISSING_COMMITTER, abstractC0782b, P50.a.d().u2);
        }
    }

    public void e(byte[] bArr) throws H50.C0247h {
        d(t(1, bArr), bArr);
    }

    public final boolean f(byte[] bArr) {
        int i2 = this.b.a;
        try {
            this.a.L0(bArr, i2);
            int i3 = i2 + 40;
            if (bArr[i3] == 10) {
                this.b.a = i2 + 41;
                return true;
            }
            this.b.a = v60.O.x(bArr, i3);
            return false;
        } catch (java.lang.IllegalArgumentException unused) {
            this.b.a = v60.O.x(bArr, i2);
            return false;
        }
    }

    public final void g(byte[] bArr, int i2, int i3, @A50.b e60.AbstractC0782b abstractC0782b) throws H50.C0247h {
        int i4;
        char cT = T(bArr[i2]);
        if (cT == 'a') {
            int i5 = i3 - i2;
            if (i5 >= 3 && T(bArr[i2 + 1]) == 'u' && T(bArr[i2 + 2]) == 'x') {
                if (i5 == 3 || bArr[i2 + 3] == 46) {
                    I(e60.K.a.WIN32_BAD_NAME, abstractC0782b, P50.a.d().W1);
                    return;
                }
                return;
            }
            return;
        }
        if (cT == 'c') {
            int i6 = i3 - i2;
            if (i6 >= 3 && T(bArr[i2 + 2]) == 'n' && T(bArr[i2 + 1]) == 'o' && (i6 == 3 || bArr[i2 + 3] == 46)) {
                I(e60.K.a.WIN32_BAD_NAME, abstractC0782b, P50.a.d().X1);
            }
            if (i6 >= 4 && T(bArr[i2 + 2]) == 'm' && T(bArr[i2 + 1]) == 'o') {
                int i7 = i2 + 3;
                if (D(bArr[i7])) {
                    if (i6 == 4 || bArr[i2 + 4] == 46) {
                        I(e60.K.a.WIN32_BAD_NAME, abstractC0782b, java.lang.String.format(P50.a.d().Y1, java.lang.Character.valueOf((char) bArr[i7])));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (cT == 'l') {
            int i8 = i3 - i2;
            if (i8 >= 4 && T(bArr[i2 + 1]) == 'p' && T(bArr[i2 + 2]) == 't') {
                int i9 = i2 + 3;
                if (D(bArr[i9])) {
                    if (i8 == 4 || bArr[i2 + 4] == 46) {
                        I(e60.K.a.WIN32_BAD_NAME, abstractC0782b, java.lang.String.format(P50.a.d().c2, java.lang.Character.valueOf((char) bArr[i9])));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (cT != 'n') {
            if (cT == 'p' && (i4 = i3 - i2) >= 3 && T(bArr[i2 + 1]) == 'r' && T(bArr[i2 + 2]) == 'n') {
                if (i4 == 3 || bArr[i2 + 3] == 46) {
                    I(e60.K.a.WIN32_BAD_NAME, abstractC0782b, P50.a.d().e2);
                    return;
                }
                return;
            }
            return;
        }
        int i10 = i3 - i2;
        if (i10 >= 3 && T(bArr[i2 + 1]) == 'u' && T(bArr[i2 + 2]) == 'l') {
            if (i10 == 3 || bArr[i2 + 3] == 46) {
                I(e60.K.a.WIN32_BAD_NAME, abstractC0782b, P50.a.d().d2);
            }
        }
    }

    public void h(java.lang.String str) throws H50.C0247h {
        byte[] bArrB = e60.C0805v.b(str);
        i(bArrB, 0, bArrB.length);
    }

    public void i(byte[] bArr, int i2, int i3) throws H50.C0247h {
        int i4 = i2;
        while (i2 < i3) {
            if (bArr[i2] == 47) {
                j(bArr, i4, i2);
                i4 = i2 + 1;
            }
            i2++;
        }
        j(bArr, i4, i3);
    }

    public void j(byte[] bArr, int i2, int i3) throws H50.C0247h {
        int iK = K(bArr, i2, i3, null);
        if (iK < i3 && bArr[iK] == 0) {
            throw new H50.C0247h(P50.a.d().n2);
        }
        k(bArr, i2, i3, null);
    }

    public final void k(byte[] bArr, int i2, int i3, @A50.b e60.AbstractC0782b abstractC0782b) throws H50.C0247h {
        if (i2 == i3) {
            I(e60.K.a.EMPTY_NAME, abstractC0782b, P50.a.d().r2);
            return;
        }
        if (bArr[i2] == 46) {
            int i4 = i3 - i2;
            if (i4 == 1) {
                I(e60.K.a.HAS_DOT, abstractC0782b, P50.a.d().p2);
            } else if (i4 != 2) {
                if (i4 != 4) {
                    if (i4 > 4 && C(bArr, i2 + 1, i3)) {
                        I(e60.K.a.HAS_DOTGIT, abstractC0782b, java.lang.String.format(P50.a.d().V1, v60.O.i(bArr, i2, i3)));
                    }
                } else if (u(bArr, i2 + 1)) {
                    I(e60.K.a.HAS_DOTGIT, abstractC0782b, java.lang.String.format(P50.a.d().V1, v60.O.i(bArr, i2, i3)));
                }
            } else if (bArr[i2 + 1] == 46) {
                I(e60.K.a.HAS_DOTDOT, abstractC0782b, P50.a.d().q2);
            }
        } else if (v(bArr, i2, i3)) {
            I(e60.K.a.HAS_DOTGIT, abstractC0782b, java.lang.String.format(P50.a.d().V1, v60.O.i(bArr, i2, i3)));
        }
        if (this.g && y(bArr, i2, i3, abstractC0782b)) {
            I(e60.K.a.HAS_DOTGIT, abstractC0782b, java.lang.String.format(P50.a.d().a2, v60.O.i(bArr, i2, i3)));
        }
        if (this.f) {
            int i5 = i3 - 1;
            byte b = bArr[i5];
            if (b == 32 || b == 46) {
                I(e60.K.a.WIN32_BAD_NAME, abstractC0782b, java.lang.String.format(P50.a.d().Z1, java.lang.Character.valueOf((char) bArr[i5])));
            }
            if (i3 - i2 >= 3) {
                g(bArr, i2, i3, abstractC0782b);
            }
        }
    }

    public final void l(byte[] bArr, @A50.b e60.AbstractC0782b abstractC0782b) throws H50.C0247h {
        if (this.e) {
            v60.H h = this.b;
            h.a = v60.O.x(bArr, h.a);
            return;
        }
        int iY = v60.O.y(bArr, this.b.a, '<');
        if (iY == this.b.a || bArr[iY - 1] != 60) {
            I(e60.K.a.MISSING_EMAIL, abstractC0782b, P50.a.d().k2);
            v60.H h2 = this.b;
            h2.a = v60.O.x(bArr, h2.a);
            return;
        }
        int iY2 = v60.O.y(bArr, iY, '>');
        if (iY2 == iY || bArr[iY2 - 1] != 62) {
            I(e60.K.a.BAD_EMAIL, abstractC0782b, P50.a.d().K1);
            v60.H h3 = this.b;
            h3.a = v60.O.x(bArr, h3.a);
            return;
        }
        if (iY2 == bArr.length || bArr[iY2] != 32) {
            I(e60.K.a.MISSING_SPACE_BEFORE_DATE, abstractC0782b, P50.a.d().J1);
            v60.H h4 = this.b;
            h4.a = v60.O.x(bArr, h4.a);
            return;
        }
        int i2 = iY2 + 1;
        v60.O.z(bArr, i2, this.b);
        v60.H h5 = this.b;
        int i3 = h5.a;
        if (i2 == i3 || i3 == bArr.length || bArr[i3] != 32) {
            I(e60.K.a.BAD_DATE, abstractC0782b, P50.a.d().J1);
            v60.H h6 = this.b;
            h6.a = v60.O.x(bArr, h6.a);
            return;
        }
        int i4 = i3 + 1;
        v60.O.z(bArr, i4, h5);
        v60.H h7 = this.b;
        int i5 = h7.a;
        if (i4 == i5) {
            I(e60.K.a.BAD_TIMEZONE, abstractC0782b, P50.a.d().M1);
            v60.H h8 = this.b;
            h8.a = v60.O.x(bArr, h8.a);
        } else {
            if (bArr[i5] == 10) {
                h7.a = i5 + 1;
                return;
            }
            I(e60.K.a.BAD_TIMEZONE, abstractC0782b, P50.a.d().M1);
            this.b.a = v60.O.x(bArr, i5);
        }
    }

    public void m(@A50.b e60.AbstractC0782b abstractC0782b, byte[] bArr) throws H50.C0247h {
        this.b.a = 0;
        if (!E(bArr, n)) {
            I(e60.K.a.MISSING_OBJECT, abstractC0782b, P50.a.d().w2);
        } else if (!f(bArr)) {
            I(e60.K.a.BAD_OBJECT_SHA1, abstractC0782b, P50.a.d().f2);
        }
        if (!E(bArr, o)) {
            I(e60.K.a.MISSING_TYPE_ENTRY, abstractC0782b, P50.a.d().z2);
        }
        v60.H h = this.b;
        h.a = v60.O.x(bArr, h.a);
        if (!E(bArr, p)) {
            I(e60.K.a.MISSING_TAG_ENTRY, abstractC0782b, P50.a.d().x2);
        }
        v60.H h2 = this.b;
        h2.a = v60.O.x(bArr, h2.a);
        if (E(bArr, q)) {
            l(bArr, abstractC0782b);
        }
    }

    public void n(byte[] bArr) throws H50.C0247h {
        m(t(4, bArr), bArr);
    }

    public void o(@A50.b e60.AbstractC0782b abstractC0782b, byte[] bArr) throws H50.C0247h {
        int i2;
        int length = bArr.length;
        java.util.HashSet hashSet = (this.f || this.g) ? new java.util.HashSet() : null;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i3 < length) {
            int i7 = 0;
            while (i3 != length) {
                int i8 = i3 + 1;
                byte b = bArr[i3];
                if (32 == b) {
                    if (e60.AbstractC0773A.e(i7).g() == -1) {
                        throw new H50.C0247h(java.text.MessageFormat.format(P50.a.d().T1, java.lang.Integer.valueOf(i7)));
                    }
                    int iK = K(bArr, i8, length, abstractC0782b);
                    if (iK == length || bArr[iK] != 0) {
                        throw new H50.C0247h(P50.a.d().C2);
                    }
                    k(bArr, i8, iK, abstractC0782b);
                    if (hashSet != null) {
                        if (!hashSet.add(H(bArr, i8, iK))) {
                            I(e60.K.a.DUPLICATE_ENTRIES, abstractC0782b, P50.a.d().N1);
                        }
                    } else if (r(bArr, i8, iK)) {
                        I(e60.K.a.DUPLICATE_ENTRIES, abstractC0782b, P50.a.d().N1);
                    }
                    if (i4 != 0) {
                        i2 = iK;
                        if (v60.J.a(bArr, i4, i5, i6, bArr, i8, iK, i7) > 0) {
                            I(e60.K.a.TREE_NOT_SORTED, abstractC0782b, P50.a.d().Q1);
                        }
                    } else {
                        i2 = iK;
                    }
                    i3 = i2 + 21;
                    if (i3 > length) {
                        throw new H50.C0247h(P50.a.d().D2);
                    }
                    int i9 = i2 + 1;
                    if (e60.M.P0().c(bArr, i9) == 0) {
                        I(e60.K.a.NULL_SHA1, abstractC0782b, P50.a.d().E2);
                    }
                    if (abstractC0782b != null && w(bArr, i8, i2, abstractC0782b)) {
                        this.h.add(new e60.C0774B(abstractC0782b, e60.M.w0(bArr, i9)));
                    }
                    i5 = i2;
                    i6 = i7;
                    i4 = i8;
                } else {
                    if (b < 48 || b > 55) {
                        throw new H50.C0247h(P50.a.d().R1);
                    }
                    if (i7 == 0 && b == 48) {
                        I(e60.K.a.ZERO_PADDED_FILEMODE, abstractC0782b, P50.a.d().S1);
                    }
                    i7 = (i7 << 3) + (b - 48);
                    i3 = i8;
                }
            }
            throw new H50.C0247h(P50.a.d().B2);
        }
    }

    public void p(byte[] bArr) throws H50.C0247h {
        o(t(2, bArr), bArr);
    }

    public final boolean q(byte[] bArr, int i2, int i3, @A50.b e60.AbstractC0782b abstractC0782b) throws H50.C0247h {
        if (i2 + 2 < i3) {
            return true;
        }
        I(e60.K.a.BAD_UTF8, abstractC0782b, java.text.MessageFormat.format(P50.a.d().b2, S(bArr, i2, i3)));
        return false;
    }

    public java.util.List<e60.C0774B> s() {
        return this.h;
    }

    @A50.b
    public final e60.M t(int i2, byte[] bArr) {
        if (this.d == null) {
            return null;
        }
        try {
            e60.T.b bVar = new e60.T.b();
            try {
                return bVar.d(i2, bArr);
            } finally {
                bVar.close();
            }
        } finally {
        }
    }

    public final boolean w(byte[] bArr, int i2, int i3, @A50.b e60.AbstractC0782b abstractC0782b) throws H50.C0247h {
        int i4 = i3 - i2;
        if (i4 < 8) {
            return false;
        }
        byte[] bArr2 = r;
        if (i4 == bArr2.length && v60.O.v(bArr, i2, bArr2) != -1) {
            return true;
        }
        if (this.g && z(bArr, i2, i3, abstractC0782b)) {
            return true;
        }
        return this.f && B(bArr, i2, i3);
    }

    public final boolean y(byte[] bArr, int i2, int i3, @A50.b e60.AbstractC0782b abstractC0782b) throws H50.C0247h {
        return A(bArr, i2, i3, new byte[]{46, 103, X50.r.i, 116}, abstractC0782b);
    }

    public final boolean z(byte[] bArr, int i2, int i3, @A50.b e60.AbstractC0782b abstractC0782b) throws H50.C0247h {
        return A(bArr, i2, i3, r, abstractC0782b);
    }
}
