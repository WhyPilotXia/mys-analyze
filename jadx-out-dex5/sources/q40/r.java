package q40;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class r {
    public static final java.lang.String a = "EEE, dd MMM yyyy HH:mm:ss zzz";
    public static final java.lang.String b = "EEE, dd-MMM-yy HH:mm:ss zzz";
    public static final java.lang.String c = "EEE MMM d HH:mm:ss yyyy";
    public static final java.lang.String[] d = {"EEE, dd MMM yyyy HH:mm:ss zzz", b, c};
    public static final java.util.Date e;
    public static final java.util.TimeZone f;

    public static final class a {
        public static final java.lang.ThreadLocal<java.lang.ref.SoftReference<java.util.Map<java.lang.String, java.text.SimpleDateFormat>>> a = new q40.r.a.C0170a();

        /* renamed from: q40.r$a$a, reason: collision with other inner class name */
        public static class C0170a extends java.lang.ThreadLocal<java.lang.ref.SoftReference<java.util.Map<java.lang.String, java.text.SimpleDateFormat>>> {
            @Override // java.lang.ThreadLocal
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public java.lang.ref.SoftReference<java.util.Map<java.lang.String, java.text.SimpleDateFormat>> initialValue() {
                return new java.lang.ref.SoftReference<>(new java.util.HashMap());
            }
        }

        public static void a() {
            a.remove();
        }

        public static java.text.SimpleDateFormat b(java.lang.String str) {
            java.lang.ThreadLocal<java.lang.ref.SoftReference<java.util.Map<java.lang.String, java.text.SimpleDateFormat>>> threadLocal = a;
            java.util.Map<java.lang.String, java.text.SimpleDateFormat> map = threadLocal.get().get();
            if (map == null) {
                map = new java.util.HashMap<>();
                threadLocal.set(new java.lang.ref.SoftReference<>(map));
            }
            java.text.SimpleDateFormat simpleDateFormat = map.get(str);
            if (simpleDateFormat != null) {
                return simpleDateFormat;
            }
            java.text.SimpleDateFormat simpleDateFormat2 = new java.text.SimpleDateFormat(str, java.util.Locale.US);
            simpleDateFormat2.setTimeZone(java.util.TimeZone.getTimeZone("GMT"));
            map.put(str, simpleDateFormat2);
            return simpleDateFormat2;
        }
    }

    static {
        java.util.TimeZone timeZone = java.util.TimeZone.getTimeZone("GMT");
        f = timeZone;
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.setTimeZone(timeZone);
        calendar.set(2000, 0, 1, 0, 0, 0);
        calendar.set(14, 0);
        e = calendar.getTime();
    }

    public static void a() {
        q40.r.a.a();
    }

    public static java.lang.String b(java.util.Date date) {
        return c(date, "EEE, dd MMM yyyy HH:mm:ss zzz");
    }

    public static java.lang.String c(java.util.Date date, java.lang.String str) {
        if (date == null) {
            throw new java.lang.IllegalArgumentException("date is null");
        }
        if (str != null) {
            return q40.r.a.b(str).format(date);
        }
        throw new java.lang.IllegalArgumentException("pattern is null");
    }

    public static java.util.Date d(java.lang.String str) throws q40.q {
        return f(str, null, null);
    }

    public static java.util.Date e(java.lang.String str, java.lang.String[] strArr) throws q40.q {
        return f(str, strArr, null);
    }

    public static java.util.Date f(java.lang.String str, java.lang.String[] strArr, java.util.Date date) throws q40.q {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("dateValue is null");
        }
        if (strArr == null) {
            strArr = d;
        }
        if (date == null) {
            date = e;
        }
        if (str.length() > 1 && str.startsWith("'") && str.endsWith("'")) {
            str = str.substring(1, str.length() - 1);
        }
        for (java.lang.String str2 : strArr) {
            java.text.SimpleDateFormat simpleDateFormatB = q40.r.a.b(str2);
            simpleDateFormatB.set2DigitYearStart(date);
            java.text.ParsePosition parsePosition = new java.text.ParsePosition(0);
            java.util.Date date2 = simpleDateFormatB.parse(str, parsePosition);
            if (parsePosition.getIndex() != 0) {
                return date2;
            }
        }
        throw new q40.q("Unable to parse the date " + str);
    }
}
