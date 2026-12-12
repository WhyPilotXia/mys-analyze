package e60;

/* renamed from: e60.y, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0808y implements e60.B0 {
    public static boolean h(java.lang.String str, java.lang.String... strArr) {
        for (java.lang.String str2 : strArr) {
            if (str2 != null && str2.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public static java.lang.IllegalArgumentException i(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4) {
        return str2 != null ? new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().x6, str, str2, str3, str4)) : new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().w6, str, str3, str4));
    }

    @Override // e60.B0
    public boolean a(e60.r rVar, java.lang.String str, java.lang.String str2, java.lang.String str3, boolean z) {
        java.lang.String strB = rVar.B(str, str2, str3);
        if (strB == null) {
            return z;
        }
        if (e60.r.K(strB)) {
            return true;
        }
        try {
            return v60.e0.i(strB);
        } catch (java.lang.IllegalArgumentException e) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().B5, str, str3, strB), e);
        }
    }

    @Override // e60.B0
    public long b(e60.r rVar, java.lang.String str, java.lang.String str2, java.lang.String str3, long j) {
        java.lang.String strG = rVar.G(str, str2, str3);
        if (strG == null) {
            return j;
        }
        java.lang.String strTrim = strG.trim();
        if (strTrim.length() == 0) {
            return j;
        }
        char cK = v60.e0.k(strTrim.charAt(strTrim.length() - 1));
        long j2 = cK != 'g' ? cK != 'k' ? cK != 'm' ? 1L : e60.r.f : e60.r.e : e60.r.g;
        if (j2 > 1) {
            strTrim = strTrim.substring(0, strTrim.length() - 1).trim();
        }
        if (strTrim.length() == 0) {
            return j;
        }
        try {
            return j2 * java.lang.Long.parseLong(strTrim);
        } catch (java.lang.NumberFormatException e) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().W5, str, str3, strG), e);
        }
    }

    @Override // e60.B0
    public long d(e60.r rVar, java.lang.String str, java.lang.String str2, java.lang.String str3, long j, java.util.concurrent.TimeUnit timeUnit) {
        java.util.concurrent.TimeUnit timeUnit2;
        java.lang.String strG = rVar.G(str, str2, str3);
        if (strG == null) {
            return j;
        }
        java.lang.String strTrim = strG.trim();
        if (strTrim.length() == 0) {
            return j;
        }
        if (strTrim.startsWith("-")) {
            throw i(str, str2, str3, strG);
        }
        java.util.regex.Matcher matcher = java.util.regex.Pattern.compile("^(0|[1-9][0-9]*)\\s*(.*)$").matcher(strG);
        if (!matcher.matches()) {
            return j;
        }
        int i = 1;
        java.lang.String strGroup = matcher.group(1);
        java.lang.String strTrim2 = matcher.group(2).trim();
        if (strTrim2.isEmpty()) {
            timeUnit2 = timeUnit;
        } else if (h(strTrim2, "ns", "nanoseconds")) {
            timeUnit2 = java.util.concurrent.TimeUnit.NANOSECONDS;
        } else if (h(strTrim2, "us", "microseconds")) {
            timeUnit2 = java.util.concurrent.TimeUnit.MICROSECONDS;
        } else if (h(strTrim2, "ms", "milliseconds")) {
            timeUnit2 = java.util.concurrent.TimeUnit.MILLISECONDS;
        } else if (h(strTrim2, org.chromium.net.AbstractC1305s.a, "sec", "second", "seconds")) {
            timeUnit2 = java.util.concurrent.TimeUnit.SECONDS;
        } else if (h(strTrim2, "m", "min", "minute", "minutes")) {
            timeUnit2 = java.util.concurrent.TimeUnit.MINUTES;
        } else if (h(strTrim2, "h", "hr", "hour", "hours")) {
            timeUnit2 = java.util.concurrent.TimeUnit.HOURS;
        } else if (h(strTrim2, "d", "day", "days")) {
            timeUnit2 = java.util.concurrent.TimeUnit.DAYS;
        } else if (h(strTrim2, "w", "week", "weeks")) {
            timeUnit2 = java.util.concurrent.TimeUnit.DAYS;
            i = 7;
        } else if (h(strTrim2, "mon", "month", "months")) {
            timeUnit2 = java.util.concurrent.TimeUnit.DAYS;
            i = 30;
        } else {
            if (!h(strTrim2, "y", "year", "years")) {
                throw i(str, str2, str3, strG);
            }
            timeUnit2 = java.util.concurrent.TimeUnit.DAYS;
            i = 365;
        }
        try {
            return timeUnit.convert(java.lang.Long.parseLong(strGroup) * i, timeUnit2);
        } catch (java.lang.NumberFormatException e) {
            java.lang.IllegalArgumentException illegalArgumentExceptionI = i(str, str2, strTrim2, strG);
            illegalArgumentExceptionI.initCause(e);
            throw illegalArgumentExceptionI;
        }
    }

    @Override // e60.B0
    @A50.a
    public java.util.List<org.eclipse.jgit.transport.V0> e(e60.r rVar, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        java.lang.String[] strArrH = rVar.H(str, str2, str3);
        java.util.ArrayList arrayList = new java.util.ArrayList(strArrH.length);
        for (java.lang.String str4 : strArrH) {
            arrayList.add(new org.eclipse.jgit.transport.V0(str4));
        }
        return arrayList;
    }

    @Override // e60.B0
    public int f(e60.r rVar, java.lang.String str, java.lang.String str2, java.lang.String str3, int i) {
        long jV = rVar.v(str, str2, str3, i);
        if (-2147483648L > jV || jV > 2147483647L) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().u5, str, str3));
        }
        return (int) jV;
    }

    @Override // e60.B0
    public <T extends java.lang.Enum<?>> T g(e60.r rVar, T[] tArr, java.lang.String str, java.lang.String str2, java.lang.String str3, T t) {
        java.lang.String strG = rVar.G(str, str2, str3);
        if (strG == null) {
            return t;
        }
        if (tArr[0] instanceof e60.r.a) {
            for (T t2 : tArr) {
                if (((e60.r.a) t2).matchConfigValue(strG)) {
                    return t2;
                }
            }
        }
        java.lang.String strReplace = strG.replace(' ', '_').replace(Y30.f.h, '_');
        T t3 = null;
        T t4 = null;
        for (T t5 : tArr) {
            if (v60.e0.d(t5.name(), strReplace)) {
                return t5;
            }
            if (v60.e0.d(t5.name(), "TRUE")) {
                t3 = t5;
            } else if (v60.e0.d(t5.name(), "FALSE")) {
                t4 = t5;
            }
        }
        if (t3 != null && t4 != null) {
            try {
                return v60.e0.i(strReplace) ? t3 : t4;
            } catch (java.lang.IllegalArgumentException unused) {
            }
        }
        if (str2 != null) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().M3, str, str2, str3, strG));
        }
        throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().L3, str, str3, strG));
    }
}
