package org.slf4j.helpers;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class i {
    public static final char a = '{';
    public static final char b = '}';
    public static final java.lang.String c = "{}";
    public static final char d = '\\';

    public static final org.slf4j.helpers.f a(java.lang.String str, java.lang.Object[] objArr) {
        java.lang.Throwable thM = m(objArr);
        if (thM != null) {
            objArr = u(objArr);
        }
        return b(str, objArr, thM);
    }

    public static final org.slf4j.helpers.f b(java.lang.String str, java.lang.Object[] objArr, java.lang.Throwable th) {
        int i;
        if (str == null) {
            return new org.slf4j.helpers.f(null, objArr, th);
        }
        if (objArr == null) {
            return new org.slf4j.helpers.f(str);
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(str.length() + 50);
        int i2 = 0;
        int i3 = 0;
        while (i2 < objArr.length) {
            int iIndexOf = str.indexOf(c, i3);
            if (iIndexOf == -1) {
                if (i3 == 0) {
                    return new org.slf4j.helpers.f(str, objArr, th);
                }
                sb.append((java.lang.CharSequence) str, i3, str.length());
                return new org.slf4j.helpers.f(sb.toString(), objArr, th);
            }
            if (!p(str, iIndexOf)) {
                sb.append((java.lang.CharSequence) str, i3, iIndexOf);
                h(sb, objArr[i2], new java.util.HashMap());
            } else if (o(str, iIndexOf)) {
                sb.append((java.lang.CharSequence) str, i3, iIndexOf - 1);
                h(sb, objArr[i2], new java.util.HashMap());
            } else {
                i2--;
                sb.append((java.lang.CharSequence) str, i3, iIndexOf - 1);
                sb.append(a);
                i = iIndexOf + 1;
                i3 = i;
                i2++;
            }
            i = iIndexOf + 2;
            i3 = i;
            i2++;
        }
        sb.append((java.lang.CharSequence) str, i3, str.length());
        return new org.slf4j.helpers.f(sb.toString(), objArr, th);
    }

    public static final java.lang.String c(java.lang.String str, java.lang.Object[] objArr) {
        return b(str, objArr, null).b();
    }

    public static java.lang.String d(org.slf4j.helpers.o oVar) {
        return c(oVar.b(), oVar.a());
    }

    public static void e(java.lang.StringBuilder sb, boolean[] zArr) {
        sb.append('[');
        int length = zArr.length;
        for (int i = 0; i < length; i++) {
            sb.append(zArr[i]);
            if (i != length - 1) {
                sb.append(org.slf4j.helpers.c.f);
            }
        }
        sb.append(']');
    }

    public static void f(java.lang.StringBuilder sb, byte[] bArr) {
        sb.append('[');
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            sb.append((int) bArr[i]);
            if (i != length - 1) {
                sb.append(org.slf4j.helpers.c.f);
            }
        }
        sb.append(']');
    }

    public static void g(java.lang.StringBuilder sb, char[] cArr) {
        sb.append('[');
        int length = cArr.length;
        for (int i = 0; i < length; i++) {
            sb.append(cArr[i]);
            if (i != length - 1) {
                sb.append(org.slf4j.helpers.c.f);
            }
        }
        sb.append(']');
    }

    public static void h(java.lang.StringBuilder sb, java.lang.Object obj, java.util.Map<java.lang.Object[], java.lang.Object> map) {
        if (obj == null) {
            sb.append("null");
            return;
        }
        if (!obj.getClass().isArray()) {
            s(sb, obj);
            return;
        }
        if (obj instanceof boolean[]) {
            e(sb, (boolean[]) obj);
            return;
        }
        if (obj instanceof byte[]) {
            f(sb, (byte[]) obj);
            return;
        }
        if (obj instanceof char[]) {
            g(sb, (char[]) obj);
            return;
        }
        if (obj instanceof short[]) {
            t(sb, (short[]) obj);
            return;
        }
        if (obj instanceof int[]) {
            n(sb, (int[]) obj);
            return;
        }
        if (obj instanceof long[]) {
            q(sb, (long[]) obj);
            return;
        }
        if (obj instanceof float[]) {
            j(sb, (float[]) obj);
        } else if (obj instanceof double[]) {
            i(sb, (double[]) obj);
        } else {
            r(sb, (java.lang.Object[]) obj, map);
        }
    }

    public static void i(java.lang.StringBuilder sb, double[] dArr) {
        sb.append('[');
        int length = dArr.length;
        for (int i = 0; i < length; i++) {
            sb.append(dArr[i]);
            if (i != length - 1) {
                sb.append(org.slf4j.helpers.c.f);
            }
        }
        sb.append(']');
    }

    public static void j(java.lang.StringBuilder sb, float[] fArr) {
        sb.append('[');
        int length = fArr.length;
        for (int i = 0; i < length; i++) {
            sb.append(fArr[i]);
            if (i != length - 1) {
                sb.append(org.slf4j.helpers.c.f);
            }
        }
        sb.append(']');
    }

    public static final org.slf4j.helpers.f k(java.lang.String str, java.lang.Object obj) {
        return a(str, new java.lang.Object[]{obj});
    }

    public static final org.slf4j.helpers.f l(java.lang.String str, java.lang.Object obj, java.lang.Object obj2) {
        return a(str, new java.lang.Object[]{obj, obj2});
    }

    public static java.lang.Throwable m(java.lang.Object[] objArr) {
        return org.slf4j.helpers.o.d(objArr);
    }

    public static void n(java.lang.StringBuilder sb, int[] iArr) {
        sb.append('[');
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            sb.append(iArr[i]);
            if (i != length - 1) {
                sb.append(org.slf4j.helpers.c.f);
            }
        }
        sb.append(']');
    }

    public static final boolean o(java.lang.String str, int i) {
        return i >= 2 && str.charAt(i - 2) == '\\';
    }

    public static final boolean p(java.lang.String str, int i) {
        return i != 0 && str.charAt(i - 1) == '\\';
    }

    public static void q(java.lang.StringBuilder sb, long[] jArr) {
        sb.append('[');
        int length = jArr.length;
        for (int i = 0; i < length; i++) {
            sb.append(jArr[i]);
            if (i != length - 1) {
                sb.append(org.slf4j.helpers.c.f);
            }
        }
        sb.append(']');
    }

    public static void r(java.lang.StringBuilder sb, java.lang.Object[] objArr, java.util.Map<java.lang.Object[], java.lang.Object> map) {
        sb.append('[');
        if (map.containsKey(objArr)) {
            sb.append("...");
        } else {
            map.put(objArr, null);
            int length = objArr.length;
            for (int i = 0; i < length; i++) {
                h(sb, objArr[i], map);
                if (i != length - 1) {
                    sb.append(org.slf4j.helpers.c.f);
                }
            }
            map.remove(objArr);
        }
        sb.append(']');
    }

    public static void s(java.lang.StringBuilder sb, java.lang.Object obj) {
        try {
            sb.append(obj.toString());
        } catch (java.lang.Throwable th) {
            org.slf4j.helpers.p.c("Failed toString() invocation on an object of type [" + obj.getClass().getName() + "]", th);
            sb.append("[FAILED toString()]");
        }
    }

    public static void t(java.lang.StringBuilder sb, short[] sArr) {
        sb.append('[');
        int length = sArr.length;
        for (int i = 0; i < length; i++) {
            sb.append((int) sArr[i]);
            if (i != length - 1) {
                sb.append(org.slf4j.helpers.c.f);
            }
        }
        sb.append(']');
    }

    public static java.lang.Object[] u(java.lang.Object[] objArr) {
        return org.slf4j.helpers.o.g(objArr);
    }
}
