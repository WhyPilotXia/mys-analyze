package v60;

/* renamed from: v60.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1743d {
    public static final java.lang.String a = "Change-Id:";
    public static final java.util.regex.Pattern b = java.util.regex.Pattern.compile("^(Bug|Issue)[a-zA-Z0-9-]*:.*$");
    public static final java.util.regex.Pattern c = java.util.regex.Pattern.compile("(^[a-zA-Z0-9-]+:(?!//).*$)");
    public static final java.util.regex.Pattern d = java.util.regex.Pattern.compile("(^Change-Id: *I[a-f0-9]{40}$)");
    public static final java.util.regex.Pattern e = java.util.regex.Pattern.compile("^[ \\[].*$");
    public static final java.util.regex.Pattern f = java.util.regex.Pattern.compile("\\s+$");

    public static java.lang.String a(java.lang.String str) {
        return str.replaceAll("(?i)(?m)^Signed-off-by:.*$\n?", "").replaceAll("(?m)^#.*$\n?", "").replaceAll("(?m)\n\n\n+", "\\\n").replaceAll("\\n*$", "").replaceAll("(?s)\ndiff --git.*", "").trim();
    }

    public static e60.M b(e60.M m, e60.M m2, e60.X x, e60.X x2, java.lang.String str) {
        java.lang.String strA = a(str);
        if (strA.length() == 0) {
            return null;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("tree ");
        sb.append(e60.M.N0(m));
        sb.append(b60.C0535b.h);
        if (m2 != null) {
            sb.append("parent ");
            sb.append(e60.M.N0(m2));
            sb.append(b60.C0535b.h);
        }
        sb.append("author ");
        sb.append(x.h());
        sb.append(b60.C0535b.h);
        sb.append("committer ");
        sb.append(x2.h());
        sb.append("\n\n");
        sb.append(strA);
        try {
            e60.T.b bVar = new e60.T.b();
            try {
                return bVar.d(1, e60.C0805v.b(sb.toString()));
            } finally {
                bVar.close();
            }
        } finally {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0031, code lost:
    
        if (r3 < r4) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
    
        return r0 + r6[r4].indexOf(v60.C1743d.a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003d, code lost:
    
        r0 = r0 + (r6[r3].length() + r7.length());
        r3 = r3 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int c(java.lang.String str, java.lang.String str2) {
        int i;
        java.lang.String[] strArrSplit = str.split(str2);
        if (strArrSplit.length == 0) {
            return -1;
        }
        int length = strArrSplit.length - 1;
        int i2 = 0;
        boolean z = false;
        while (true) {
            if (length < 0) {
                i = 0;
                break;
            }
            if (z || !g(strArrSplit[length])) {
                if (d.matcher(h(strArrSplit[length])).matches()) {
                    i = length;
                    break;
                }
                if (g(strArrSplit[length]) || length == 0) {
                    break;
                }
                z = true;
            }
            length--;
        }
        return -1;
    }

    public static int d(java.lang.String[] strArr) {
        int length = strArr.length;
        for (int length2 = strArr.length - 1; length2 > 1; length2--) {
            if (c.matcher(strArr[length2]).matches()) {
                length = length2;
            } else {
                if (length != strArr.length && strArr[length2].length() == 0) {
                    return length;
                }
                if (length == strArr.length || !e.matcher(strArr[length2]).matches()) {
                    return strArr.length;
                }
                length = length2 + 1;
            }
        }
        return length;
    }

    public static java.lang.String e(java.lang.String str, e60.M m) {
        return f(str, m, false);
    }

    public static java.lang.String f(java.lang.String str, e60.M m, boolean z) {
        int iC = c(str, b60.C0535b.h);
        int i = 0;
        if (iC > 0) {
            if (!z) {
                return str;
            }
            java.lang.StringBuilder sb = new java.lang.StringBuilder(str.substring(0, iC));
            sb.append(a);
            sb.append(" I");
            sb.append(e60.M.N0(m));
            int iIndexOf = str.indexOf(10, iC);
            if (iIndexOf > 0) {
                sb.append(str.substring(iIndexOf));
            }
            return sb.toString();
        }
        java.lang.String[] strArrSplit = str.split(b60.C0535b.h);
        int iD = d(strArrSplit);
        int i2 = iD;
        int i3 = i2;
        while (i2 < strArrSplit.length && b.matcher(strArrSplit[i2]).matches()) {
            i3 = i2 + 1;
            i2 = i3;
        }
        java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
        while (i < i3) {
            sb2.append(strArrSplit[i]);
            sb2.append(b60.C0535b.h);
            i++;
        }
        if (i3 == strArrSplit.length && i3 == iD) {
            sb2.append(b60.C0535b.h);
        }
        sb2.append(a);
        sb2.append(" I");
        sb2.append(e60.M.N0(m));
        sb2.append(b60.C0535b.h);
        while (i < strArrSplit.length) {
            sb2.append(strArrSplit[i]);
            sb2.append(b60.C0535b.h);
            i++;
        }
        return sb2.toString();
    }

    public static boolean g(java.lang.String str) {
        return str.trim().length() == 0;
    }

    public static java.lang.String h(java.lang.String str) {
        return f.matcher(str).replaceAll("");
    }
}
