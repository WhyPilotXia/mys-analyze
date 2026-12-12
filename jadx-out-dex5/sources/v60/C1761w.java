package v60;

/* renamed from: v60.w, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1761w {
    public static final java.util.Date a = new java.util.Date(Long.MAX_VALUE);
    public static java.lang.ThreadLocal<java.util.Map<java.util.Locale, java.util.Map<v60.C1761w.b, java.text.SimpleDateFormat>>> b = new v60.C1761w.a();

    /* renamed from: v60.w$a */
    public class a extends java.lang.ThreadLocal<java.util.Map<java.util.Locale, java.util.Map<v60.C1761w.b, java.text.SimpleDateFormat>>> {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public java.util.Map<java.util.Locale, java.util.Map<v60.C1761w.b, java.text.SimpleDateFormat>> initialValue() {
            return new java.util.HashMap();
        }
    }

    /* renamed from: v60.w$b */
    public enum b {
        ISO("yyyy-MM-dd HH:mm:ss Z"),
        RFC("EEE, dd MMM yyyy HH:mm:ss Z"),
        SHORT("yyyy-MM-dd"),
        SHORT_WITH_DOTS_REVERSE("dd.MM.yyyy"),
        SHORT_WITH_DOTS("yyyy.MM.dd"),
        SHORT_WITH_SLASH("MM/dd/yyyy"),
        DEFAULT("EEE MMM dd HH:mm:ss yyyy Z"),
        LOCAL("EEE MMM dd HH:mm:ss yyyy");

        private final java.lang.String formatStr;

        b(java.lang.String str) {
            this.formatStr = str;
        }

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static v60.C1761w.b[] valuesCustom() {
            v60.C1761w.b[] bVarArrValuesCustom = values();
            int length = bVarArrValuesCustom.length;
            v60.C1761w.b[] bVarArr = new v60.C1761w.b[length];
            java.lang.System.arraycopy(bVarArrValuesCustom, 0, bVarArr, 0, length);
            return bVarArr;
        }
    }

    public static java.text.SimpleDateFormat a(v60.C1761w.b bVar, java.util.Locale locale) {
        java.util.Map<java.util.Locale, java.util.Map<v60.C1761w.b, java.text.SimpleDateFormat>> map = b.get();
        java.util.Map<v60.C1761w.b, java.text.SimpleDateFormat> map2 = map.get(locale);
        if (map2 != null) {
            java.text.SimpleDateFormat simpleDateFormat = map2.get(bVar);
            return simpleDateFormat != null ? simpleDateFormat : b(bVar, locale, map2);
        }
        java.util.HashMap map3 = new java.util.HashMap();
        map.put(locale, map3);
        return b(bVar, locale, map3);
    }

    public static java.text.SimpleDateFormat b(v60.C1761w.b bVar, java.util.Locale locale, java.util.Map<v60.C1761w.b, java.text.SimpleDateFormat> map) {
        java.text.SimpleDateFormat simpleDateFormatO = v60.g0.i().o(bVar.formatStr, locale);
        map.put(bVar, simpleDateFormatO);
        return simpleDateFormatO;
    }

    public static java.util.Date c(java.lang.String str, java.util.Calendar calendar) throws java.text.ParseException {
        return d(str, calendar, java.util.Locale.getDefault());
    }

    public static java.util.Date d(java.lang.String str, java.util.Calendar calendar, java.util.Locale locale) throws java.lang.NumberFormatException, java.text.ParseException {
        java.lang.String strTrim = str.trim();
        if (e60.C0802s.j0.equalsIgnoreCase(strTrim)) {
            return a;
        }
        java.util.Date dateE = e(strTrim, calendar);
        if (dateE != null) {
            return dateE;
        }
        for (v60.C1761w.b bVar : v60.C1761w.b.valuesCustom()) {
            try {
                return f(strTrim, bVar, locale);
            } catch (java.text.ParseException unused) {
            }
        }
        v60.C1761w.b[] bVarArrValuesCustom = v60.C1761w.b.valuesCustom();
        java.lang.StringBuilder sb = new java.lang.StringBuilder(q20.g.g);
        sb.append(bVarArrValuesCustom[0].formatStr);
        for (int i = 1; i < bVarArrValuesCustom.length; i++) {
            sb.append("\", \"");
            sb.append(bVarArrValuesCustom[i].formatStr);
        }
        sb.append(q20.g.g);
        throw new java.text.ParseException(java.text.MessageFormat.format(P50.a.d().J0, strTrim, sb.toString()), 0);
    }

    public static java.util.Date e(java.lang.String str, java.util.Calendar calendar) throws java.lang.NumberFormatException {
        java.util.Calendar gregorianCalendar;
        v60.g0 g0VarI = v60.g0.i();
        if ("now".equals(str)) {
            return calendar == null ? new java.util.Date(g0VarI.f()) : calendar.getTime();
        }
        if (calendar == null) {
            gregorianCalendar = new java.util.GregorianCalendar(g0VarI.q(), g0VarI.k());
            gregorianCalendar.setTimeInMillis(g0VarI.f());
        } else {
            gregorianCalendar = (java.util.Calendar) calendar.clone();
        }
        if ("yesterday".equals(str)) {
            gregorianCalendar.add(5, -1);
            gregorianCalendar.set(11, 0);
            gregorianCalendar.set(12, 0);
            gregorianCalendar.set(13, 0);
            gregorianCalendar.set(14, 0);
            gregorianCalendar.set(14, 0);
            return gregorianCalendar.getTime();
        }
        java.lang.String[] strArrSplit = str.split("\\.| ");
        int length = strArrSplit.length;
        if (length >= 3 && (length & 1) != 0 && "ago".equals(strArrSplit[strArrSplit.length - 1])) {
            for (int i = 0; i < strArrSplit.length - 2; i += 2) {
                try {
                    int i2 = java.lang.Integer.parseInt(strArrSplit[i]);
                    java.lang.String str2 = strArrSplit[i + 1];
                    if (str2 == null) {
                        return null;
                    }
                    switch (str2.hashCode()) {
                        case -1074026988:
                            if (!str2.equals("minute")) {
                                return null;
                            }
                            gregorianCalendar.add(12, -i2);
                        case -1068487181:
                            if (!str2.equals("months")) {
                                return null;
                            }
                            gregorianCalendar.add(2, -i2);
                        case -906279820:
                            if (!str2.equals("second")) {
                                return null;
                            }
                            gregorianCalendar.add(13, -i2);
                        case 99228:
                            if (!str2.equals("day")) {
                                return null;
                            }
                            gregorianCalendar.add(5, -i2);
                        case 3076183:
                            if (!str2.equals("days")) {
                                return null;
                            }
                            gregorianCalendar.add(5, -i2);
                        case 3208676:
                            if (!str2.equals("hour")) {
                                return null;
                            }
                            gregorianCalendar.add(11, -i2);
                        case 3645428:
                            if (!str2.equals("week")) {
                                return null;
                            }
                            gregorianCalendar.add(3, -i2);
                        case 3704893:
                            if (!str2.equals("year")) {
                                return null;
                            }
                            gregorianCalendar.add(1, -i2);
                        case 99469071:
                            if (!str2.equals("hours")) {
                                return null;
                            }
                            gregorianCalendar.add(11, -i2);
                        case 104080000:
                            if (!str2.equals("month")) {
                                return null;
                            }
                            gregorianCalendar.add(2, -i2);
                        case 113008383:
                            if (!str2.equals("weeks")) {
                                return null;
                            }
                            gregorianCalendar.add(3, -i2);
                        case 114851798:
                            if (!str2.equals("years")) {
                                return null;
                            }
                            gregorianCalendar.add(1, -i2);
                        case 1064901855:
                            if (!str2.equals("minutes")) {
                                return null;
                            }
                            gregorianCalendar.add(12, -i2);
                        case 1970096767:
                            if (!str2.equals("seconds")) {
                                return null;
                            }
                            gregorianCalendar.add(13, -i2);
                        default:
                            return null;
                    }
                } catch (java.lang.NumberFormatException unused) {
                }
            }
            return gregorianCalendar.getTime();
        }
        return null;
    }

    public static java.util.Date f(java.lang.String str, v60.C1761w.b bVar, java.util.Locale locale) throws java.text.ParseException {
        java.text.SimpleDateFormat simpleDateFormatA = a(bVar, locale);
        simpleDateFormatA.setLenient(false);
        return simpleDateFormatA.parse(str);
    }
}
