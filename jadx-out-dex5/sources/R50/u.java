package R50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class u {
    public R50.g.c a = R50.g.c.FULL;
    public R50.g.a b = R50.g.a.ALL_REFS;
    public R50.g.b c = R50.g.b.BATCHED;
    public long d = java.util.concurrent.TimeUnit.SECONDS.toMillis(5);
    public long e = java.util.concurrent.TimeUnit.MINUTES.toMillis(1);

    public static class a {
        public static final java.util.regex.Pattern a = java.util.regex.Pattern.compile("^([1-9][0-9]*(?:\\.[0-9]*)?)\\s*(.*)$");
        public static final java.util.Map<java.lang.String, java.util.concurrent.TimeUnit> b;

        static {
            java.util.HashMap map = new java.util.HashMap();
            java.util.concurrent.TimeUnit timeUnit = java.util.concurrent.TimeUnit.MILLISECONDS;
            map.put("", timeUnit);
            map.put("ms", timeUnit);
            map.put("millis", timeUnit);
            map.put("millisecond", timeUnit);
            map.put("milliseconds", timeUnit);
            java.util.concurrent.TimeUnit timeUnit2 = java.util.concurrent.TimeUnit.SECONDS;
            map.put(org.chromium.net.AbstractC1305s.a, timeUnit2);
            map.put("sec", timeUnit2);
            map.put("secs", timeUnit2);
            map.put("second", timeUnit2);
            map.put("seconds", timeUnit2);
            java.util.concurrent.TimeUnit timeUnit3 = java.util.concurrent.TimeUnit.MINUTES;
            map.put("m", timeUnit3);
            map.put("min", timeUnit3);
            map.put("mins", timeUnit3);
            map.put("minute", timeUnit3);
            map.put("minutes", timeUnit3);
            java.util.concurrent.TimeUnit timeUnit4 = java.util.concurrent.TimeUnit.HOURS;
            map.put("h", timeUnit4);
            map.put("hr", timeUnit4);
            map.put("hrs", timeUnit4);
            map.put("hour", timeUnit4);
            map.put("hours", timeUnit4);
            java.util.concurrent.TimeUnit timeUnit5 = java.util.concurrent.TimeUnit.DAYS;
            map.put("d", timeUnit5);
            map.put("day", timeUnit5);
            map.put("days", timeUnit5);
            b = java.util.Collections.unmodifiableMap(map);
        }
    }

    public static long e(e60.r rVar, java.lang.String str, java.lang.String str2, long j) throws java.lang.NumberFormatException {
        java.lang.String strG = rVar.G("remote", str, str2);
        if (strG == null) {
            return j;
        }
        java.lang.String strTrim = strG.trim();
        if (strTrim.isEmpty()) {
            return j;
        }
        java.util.regex.Matcher matcher = R50.u.a.a.matcher(strTrim);
        if (!matcher.matches()) {
            return j;
        }
        java.lang.String strGroup = matcher.group(1);
        java.util.concurrent.TimeUnit timeUnit = R50.u.a.b.get(matcher.group(2).trim());
        if (timeUnit == null) {
            return j;
        }
        try {
            if (strGroup.indexOf(46) == -1) {
                return timeUnit.toMillis(java.lang.Long.parseLong(strGroup));
            }
            return (long) (java.lang.Double.parseDouble(strGroup) * timeUnit.toMillis(1L));
        } catch (java.lang.NumberFormatException unused) {
            return j;
        }
    }

    public static R50.u h(e60.r rVar, java.lang.String str) {
        return new R50.u().a(rVar, str);
    }

    public R50.u a(e60.r rVar, java.lang.String str) {
        this.a = (R50.g.c) rVar.q("remote", str, R50.C0317b.g, this.a);
        this.b = (R50.g.a) rVar.q("remote", str, R50.C0317b.h, this.b);
        this.c = (R50.g.b) rVar.q("remote", str, R50.C0317b.i, this.c);
        this.d = e(rVar, str, "ketch-minRetry", this.d);
        this.e = e(rVar, str, "ketch-maxRetry", this.e);
        return this;
    }

    public R50.g.a b() {
        return this.b;
    }

    public R50.g.b c() {
        return this.c;
    }

    public long d(java.util.concurrent.TimeUnit timeUnit) {
        return timeUnit.convert(this.e, java.util.concurrent.TimeUnit.MILLISECONDS);
    }

    public long f(java.util.concurrent.TimeUnit timeUnit) {
        return timeUnit.convert(this.d, java.util.concurrent.TimeUnit.MILLISECONDS);
    }

    public R50.g.c g() {
        return this.a;
    }
}
