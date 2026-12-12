package R20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b {
    public static java.util.ResourceBundle a;

    static {
        try {
            a = j(java.util.Locale.getDefault(), "org.apache.commons.compress.harmony.archive.internal.nls.messages");
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static java.lang.String b(java.lang.String str, java.lang.Object[] objArr) {
        int i;
        java.lang.StringBuilder sb = new java.lang.StringBuilder(str.length() + (objArr.length * 20));
        int length = objArr.length;
        java.lang.String[] strArr = new java.lang.String[length];
        int length2 = 0;
        for (int i2 = 0; i2 < objArr.length; i2++) {
            java.lang.Object obj = objArr[i2];
            if (obj == null) {
                strArr[i2] = "<null>";
            } else {
                strArr[i2] = obj.toString();
            }
        }
        while (true) {
            int iIndexOf = str.indexOf(123, length2);
            if (iIndexOf < 0) {
                break;
            }
            if (iIndexOf != 0) {
                int i3 = iIndexOf - 1;
                if (str.charAt(i3) == '\\') {
                    if (iIndexOf != 1) {
                        sb.append(str.substring(length2, i3));
                    }
                    sb.append(org.slf4j.helpers.i.a);
                    i = iIndexOf + 1;
                } else if (iIndexOf > str.length() - 3) {
                    sb.append(str.substring(length2));
                    length2 = str.length();
                } else {
                    int i4 = iIndexOf + 1;
                    byte bDigit = (byte) java.lang.Character.digit(str.charAt(i4), 10);
                    if (bDigit < 0 || str.charAt(iIndexOf + 2) != '}') {
                        sb.append(str.substring(length2, i4));
                        length2 = i4;
                    } else {
                        sb.append(str.substring(length2, iIndexOf));
                        if (bDigit >= length) {
                            sb.append("<missing argument>");
                        } else {
                            sb.append(strArr[bDigit]);
                        }
                        i = iIndexOf + 3;
                    }
                }
                length2 = i;
            }
        }
        if (length2 < str.length()) {
            sb.append(str.substring(length2));
        }
        return sb.toString();
    }

    public static java.lang.String c(java.lang.String str) {
        java.util.ResourceBundle resourceBundle = a;
        if (resourceBundle == null) {
            return str;
        }
        try {
            return resourceBundle.getString(str);
        } catch (java.util.MissingResourceException unused) {
            return "Missing message: " + str;
        }
    }

    public static java.lang.String d(java.lang.String str, char c) {
        return h(str, new java.lang.Object[]{java.lang.String.valueOf(c)});
    }

    public static java.lang.String e(java.lang.String str, int i) {
        return h(str, new java.lang.Object[]{java.lang.Integer.toString(i)});
    }

    public static java.lang.String f(java.lang.String str, java.lang.Object obj) {
        return h(str, new java.lang.Object[]{obj});
    }

    public static java.lang.String g(java.lang.String str, java.lang.Object obj, java.lang.Object obj2) {
        return h(str, new java.lang.Object[]{obj, obj2});
    }

    public static java.lang.String h(java.lang.String str, java.lang.Object[] objArr) {
        java.util.ResourceBundle resourceBundle = a;
        if (resourceBundle != null) {
            try {
                str = resourceBundle.getString(str);
            } catch (java.util.MissingResourceException unused) {
            }
        }
        return b(str, objArr);
    }

    public static /* synthetic */ java.lang.Object i(java.lang.String str, java.util.Locale locale, java.lang.ClassLoader classLoader) {
        if (classLoader == null) {
            classLoader = java.lang.ClassLoader.getSystemClassLoader();
        }
        return java.util.ResourceBundle.getBundle(str, locale, classLoader);
    }

    public static java.util.ResourceBundle j(final java.util.Locale locale, final java.lang.String str) {
        final java.lang.ClassLoader classLoader = null;
        try {
            return (java.util.ResourceBundle) java.security.AccessController.doPrivileged(new java.security.PrivilegedAction() { // from class: R20.a
                @Override // java.security.PrivilegedAction
                public final java.lang.Object run() {
                    return R20.b.i(str, locale, classLoader);
                }
            });
        } catch (java.util.MissingResourceException unused) {
            return null;
        }
    }
}
