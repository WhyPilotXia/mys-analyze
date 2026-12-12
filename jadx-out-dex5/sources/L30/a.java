package L30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class a {
    public static final java.util.logging.Logger a = java.util.logging.Logger.getLogger(L30.a.class.getName());
    public static final java.lang.String b = "\r\n";
    public static long c;

    public static java.lang.String a(int i) {
        byte b2 = (byte) ((i >> 24) & 255);
        byte b3 = (byte) ((i >> 16) & 255);
        byte b4 = (byte) ((i >> 8) & 255);
        byte b5 = (byte) (i & 255);
        java.lang.StringBuilder sb = new java.lang.StringBuilder(31);
        sb.append(new java.lang.String(new char[]{(char) b2, (char) b3, (char) b4, (char) b5}));
        sb.append(" byteQuad: ");
        sb.append(i);
        sb.append(" b1: ");
        sb.append((int) b2);
        sb.append(" b2: ");
        sb.append((int) b3);
        sb.append(" b3: ");
        sb.append((int) b4);
        sb.append(" b4: ");
        sb.append((int) b5);
        return sb.toString();
    }

    public static void b() {
        java.util.logging.Logger logger = a;
        if (logger.isLoggable(java.util.logging.Level.FINEST)) {
            logger.finest(b);
        }
    }

    public static void c(java.lang.String str) {
        java.util.logging.Logger logger = a;
        if (logger.isLoggable(java.util.logging.Level.FINEST)) {
            logger.finest(str);
        }
    }

    public static void d(java.lang.String str, java.awt.color.ICC_Profile iCC_Profile) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("ICC_Profile ");
        sb.append(str);
        sb.append(": ");
        sb.append(iCC_Profile == null ? "null" : iCC_Profile.toString());
        c(sb.toString());
        if (iCC_Profile != null) {
            c("\t getProfileClass: " + a(iCC_Profile.getProfileClass()));
            c("\t getPCSType: " + a(iCC_Profile.getPCSType()));
            c("\t getColorSpaceType() : " + a(iCC_Profile.getColorSpaceType()));
        }
    }

    public static void e(java.lang.String str, java.io.File file) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(str);
        sb.append(": ");
        sb.append(file == null ? "null" : file.getPath());
        c(sb.toString());
    }

    public static void f(java.lang.String str, java.lang.Object obj) {
        if (obj == null) {
            g(str, "null");
            return;
        }
        if (obj instanceof char[]) {
            m(str, (char[]) obj);
            return;
        }
        if (obj instanceof byte[]) {
            l(str, (byte[]) obj);
            return;
        }
        if (obj instanceof int[]) {
            n(str, (int[]) obj);
            return;
        }
        if (obj instanceof java.lang.String) {
            g(str, (java.lang.String) obj);
            return;
        }
        if (obj instanceof java.util.List) {
            j(str, (java.util.List) obj);
            return;
        }
        if (obj instanceof java.util.Map) {
            k(str, (java.util.Map) obj);
            return;
        }
        if (obj instanceof java.awt.color.ICC_Profile) {
            d(str, (java.awt.color.ICC_Profile) obj);
            return;
        }
        if (obj instanceof java.io.File) {
            e(str, (java.io.File) obj);
            return;
        }
        if (obj instanceof java.util.Date) {
            i(str, (java.util.Date) obj);
        } else if (obj instanceof java.util.Calendar) {
            h(str, (java.util.Calendar) obj);
        } else {
            g(str, obj.toString());
        }
    }

    public static void g(java.lang.String str, java.lang.String str2) {
        c(str + org.eclipse.jgit.transport.M.c + str2);
    }

    public static void h(java.lang.String str, java.util.Calendar calendar) {
        g(str, calendar == null ? "null" : new java.text.SimpleDateFormat("MM/dd/yyyy HH:mm:ss", java.util.Locale.ENGLISH).format(calendar.getTime()));
    }

    public static void i(java.lang.String str, java.util.Date date) {
        g(str, date == null ? "null" : new java.text.SimpleDateFormat("MM/dd/yyyy HH:mm:ss", java.util.Locale.ENGLISH).format(date));
    }

    public static void j(java.lang.String str, java.util.List<?> list) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(" [");
        long j = c;
        c = 1 + j;
        sb.append(j);
        sb.append("]");
        java.lang.String string = sb.toString();
        c(str + " (" + list.size() + ")" + string);
        java.util.Iterator<?> it = list.iterator();
        while (it.hasNext()) {
            c(b60.C0535b.g + it.next().toString() + string);
        }
        b();
    }

    public static void k(java.lang.String str, java.util.Map<?, ?> map) {
        c(q(str, map));
    }

    public static void l(java.lang.String str, byte[] bArr) {
        c(r(str, bArr));
    }

    public static void m(java.lang.String str, char[] cArr) {
        c(t(str, cArr));
    }

    public static void n(java.lang.String str, int[] iArr) {
        c(u(str, iArr));
    }

    public static void o(java.lang.Throwable th) {
        c(v(th));
    }

    public static void p(java.lang.Throwable th, int i) {
        c(w(th, i));
    }

    public static java.lang.String q(java.lang.String str, java.util.Map<?, ?> map) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        if (map == null) {
            return str + " map: " + ((java.lang.Object) null);
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(map.keySet());
        sb.append(str + " map: " + arrayList.size() + b);
        for (int i = 0; i < arrayList.size(); i++) {
            java.lang.Object obj = arrayList.get(i);
            sb.append(b60.C0535b.g + i + ": '" + obj + "' -> '" + map.get(obj) + "'" + b);
        }
        sb.append(b);
        return sb.toString();
    }

    public static java.lang.String r(java.lang.String str, byte[] bArr) {
        return s(str, bArr, 250);
    }

    public static java.lang.String s(java.lang.String str, byte[] bArr, int i) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        if (bArr == null) {
            sb.append(str + " (" + ((java.lang.Object) null) + ")" + b);
        } else {
            sb.append(str + " (" + bArr.length + ")" + b);
            for (int i2 = 0; i2 < i && i2 < bArr.length; i2++) {
                int i3 = bArr[i2] & v60.C1740a.b;
                sb.append(b60.C0535b.g + i2 + ": " + i3 + " (" + ((i3 == 0 || i3 == 10 || i3 == 11 || i3 == 13) ? ' ' : (char) i3) + ", 0x" + java.lang.Integer.toHexString(i3) + ")" + b);
            }
            if (bArr.length > i) {
                sb.append("\t...\r\n");
            }
            sb.append(b);
        }
        return sb.toString();
    }

    public static java.lang.String t(java.lang.String str, char[] cArr) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        if (cArr == null) {
            sb.append(str + " (" + ((java.lang.Object) null) + ")" + b);
        } else {
            sb.append(str + " (" + cArr.length + ")" + b);
            for (char c2 : cArr) {
                sb.append(b60.C0535b.g + c2 + " (" + (c2 & 255) + ")" + b);
            }
            sb.append(b);
        }
        return sb.toString();
    }

    public static java.lang.String u(java.lang.String str, int[] iArr) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        if (iArr == null) {
            sb.append(str + " (" + ((java.lang.Object) null) + ")" + b);
        } else {
            sb.append(str + " (" + iArr.length + ")" + b);
            for (int i : iArr) {
                sb.append(b60.C0535b.g + i + b);
            }
            sb.append(b);
        }
        return sb.toString();
    }

    public static java.lang.String v(java.lang.Throwable th) {
        return w(th, -1);
    }

    public static java.lang.String w(java.lang.Throwable th, int i) {
        java.lang.String str;
        java.lang.StringBuilder sb = new java.lang.StringBuilder(35);
        java.lang.String lowerCase = new java.text.SimpleDateFormat("yyyy-MM-dd kk:mm:ss:SSS", java.util.Locale.ENGLISH).format(new java.util.Date()).toLowerCase();
        sb.append(b);
        java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
        sb2.append("Throwable: ");
        if (th == null) {
            str = "";
        } else {
            str = "(" + th.getClass().getName() + ")";
        }
        sb2.append(str);
        sb2.append(":");
        sb2.append(lowerCase);
        sb2.append(b);
        sb.append(sb2.toString());
        java.lang.StringBuilder sb3 = new java.lang.StringBuilder();
        sb3.append("Throwable: ");
        sb3.append(th == null ? "null" : th.getLocalizedMessage());
        sb3.append(b);
        sb.append(sb3.toString());
        sb.append(b);
        sb.append(x(th, i));
        sb.append("Caught here:\r\n");
        sb.append(y(new java.lang.Exception(), i, 1));
        sb.append(b);
        return sb.toString();
    }

    public static java.lang.String x(java.lang.Throwable th, int i) {
        return y(th, i, 0);
    }

    public static java.lang.String y(java.lang.Throwable th, int i, int i2) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        if (th != null) {
            java.lang.StackTraceElement[] stackTrace = th.getStackTrace();
            if (stackTrace != null) {
                while (i2 < stackTrace.length && (i < 0 || i2 < i)) {
                    java.lang.StackTraceElement stackTraceElement = stackTrace[i2];
                    sb.append("\tat " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + "(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ")" + b);
                    i2++;
                }
                if (i >= 0 && stackTrace.length > i) {
                    sb.append("\t...\r\n");
                }
            }
            sb.append(b);
        }
        return sb.toString();
    }
}
