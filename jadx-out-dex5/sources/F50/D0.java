package f50;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class D0 {
    public static final /* synthetic */ boolean C = false;
    public static final java.lang.String a = "XXX@EMAIL.ELIDED";
    public static final java.lang.String b = "HTTP://WEBADDRESS.ELIDED";
    public static final java.lang.String c = "a-zA-Z0-9 -\ud7ff豈-\ufdcfﷰ-\uffef";
    public static final java.lang.String d = "((25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9])\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9]|0)\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9]|0)\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[0-9]))";
    public static final java.lang.String e = "[a-zA-Z0-9 -\ud7ff豈-\ufdcfﷰ-\uffef]([a-zA-Z0-9 -\ud7ff豈-\ufdcfﷰ-\uffef-]{0,61}[a-zA-Z0-9 -\ud7ff豈-\ufdcfﷰ-\uffef]){0,1}";
    public static final java.lang.String f = "a-zA-Z -\ud7ff豈-\ufdcfﷰ-\uffef";
    public static final java.lang.String g = "[a-zA-Z -\ud7ff豈-\ufdcfﷰ-\uffef]{2,63}";
    public static final java.lang.String h = "([a-zA-Z0-9 -\ud7ff豈-\ufdcfﷰ-\uffef]([a-zA-Z0-9 -\ud7ff豈-\ufdcfﷰ-\uffef-]{0,61}[a-zA-Z0-9 -\ud7ff豈-\ufdcfﷰ-\uffef]){0,1}\\.)+[a-zA-Z -\ud7ff豈-\ufdcfﷰ-\uffef]{2,63}";
    public static final java.lang.String i = "(%[a-fA-F0-9]{2})";
    public static final java.lang.String j = "([a-zA-Z0-9$_.+!*'(),;?&=-]|(%[a-fA-F0-9]{2}))";
    public static final java.lang.String k = "(([a-zA-Z0-9 -\ud7ff豈-\ufdcfﷰ-\uffef;/?:@&=#~.+!*'(),_-])|(%[a-fA-F0-9]{2}))";
    public static final java.lang.String l = "((http|https|Http|Https|rtsp|Rtsp)://(([a-zA-Z0-9$_.+!*'(),;?&=-]|(%[a-fA-F0-9]{2})){1,64}(:([a-zA-Z0-9$_.+!*'(),;?&=-]|(%[a-fA-F0-9]{2})){1,25})?@)?)";
    public static final java.lang.String m = "(([a-zA-Z0-9 -\ud7ff豈-\ufdcfﷰ-\uffef]([a-zA-Z0-9 -\ud7ff豈-\ufdcfﷰ-\uffef-]{0,61}[a-zA-Z0-9 -\ud7ff豈-\ufdcfﷰ-\uffef]){0,1}\\.)+[a-zA-Z -\ud7ff豈-\ufdcfﷰ-\uffef]{2,63}|((25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9])\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9]|0)\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9]|0)\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[0-9])))";
    public static final java.lang.String n = "(:\\d{1,5})";
    public static final java.lang.String o = "(((http|https|Http|Https|rtsp|Rtsp)://(([a-zA-Z0-9$_.+!*'(),;?&=-]|(%[a-fA-F0-9]{2})){1,64}(:([a-zA-Z0-9$_.+!*'(),;?&=-]|(%[a-fA-F0-9]{2})){1,25})?@)?)?(([a-zA-Z0-9 -\ud7ff豈-\ufdcfﷰ-\uffef]([a-zA-Z0-9 -\ud7ff豈-\ufdcfﷰ-\uffef-]{0,61}[a-zA-Z0-9 -\ud7ff豈-\ufdcfﷰ-\uffef]){0,1}\\.)+[a-zA-Z -\ud7ff豈-\ufdcfﷰ-\uffef]{2,63}|((25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9])\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9]|0)\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9]|0)\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[0-9])))(:\\d{1,5})?)";
    public static final java.lang.String p = "((([a-zA-Z0-9 -\ud7ff豈-\ufdcfﷰ-\uffef;/?:@&=#~.+!*'(),_-])|(%[a-fA-F0-9]{2}))+)";
    public static final java.lang.String q = "[a-zA-Z][a-zA-Z0-9+.-]+://";
    public static final java.lang.String r = "([a-zA-Z][a-zA-Z0-9+.-]+://((([a-zA-Z0-9 -\ud7ff豈-\ufdcfﷰ-\uffef;/?:@&=#~.+!*'(),_-])|(%[a-fA-F0-9]{2}))+))";
    public static final java.lang.String s = "((((http|https|Http|Https|rtsp|Rtsp)://(([a-zA-Z0-9$_.+!*'(),;?&=-]|(%[a-fA-F0-9]{2})){1,64}(:([a-zA-Z0-9$_.+!*'(),;?&=-]|(%[a-fA-F0-9]{2})){1,25})?@)?)?(([a-zA-Z0-9 -\ud7ff豈-\ufdcfﷰ-\uffef]([a-zA-Z0-9 -\ud7ff豈-\ufdcfﷰ-\uffef-]{0,61}[a-zA-Z0-9 -\ud7ff豈-\ufdcfﷰ-\uffef]){0,1}\\.)+[a-zA-Z -\ud7ff豈-\ufdcfﷰ-\uffef]{2,63}|((25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9])\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9]|0)\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9]|0)\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[0-9])))(:\\d{1,5})?)|([a-zA-Z][a-zA-Z0-9+.-]+://((([a-zA-Z0-9 -\ud7ff豈-\ufdcfﷰ-\uffef;/?:@&=#~.+!*'(),_-])|(%[a-fA-F0-9]{2}))+)))";
    public static final java.lang.String v = "1.2.3.4";
    public static final java.lang.String w = "01:23:45:67:89:AB";
    public static final java.lang.String x = "[ELIDED:CONSOLE(0)] ELIDED CONSOLE MESSAGE";
    public static final java.util.regex.Pattern t = java.util.regex.Pattern.compile("(\\b|^)(((((http|https|Http|Https|rtsp|Rtsp)://(([a-zA-Z0-9$_.+!*'(),;?&=-]|(%[a-fA-F0-9]{2})){1,64}(:([a-zA-Z0-9$_.+!*'(),;?&=-]|(%[a-fA-F0-9]{2})){1,25})?@)?)?(([a-zA-Z0-9 -\ud7ff豈-\ufdcfﷰ-\uffef]([a-zA-Z0-9 -\ud7ff豈-\ufdcfﷰ-\uffef-]{0,61}[a-zA-Z0-9 -\ud7ff豈-\ufdcfﷰ-\uffef]){0,1}\\.)+[a-zA-Z -\ud7ff豈-\ufdcfﷰ-\uffef]{2,63}|((25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9])\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9]|0)\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9]|0)\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[0-9])))(:\\d{1,5})?)|([a-zA-Z][a-zA-Z0-9+.-]+://((([a-zA-Z0-9 -\ud7ff豈-\ufdcfﷰ-\uffef;/?:@&=#~.+!*'(),_-])|(%[a-fA-F0-9]{2}))+))))(/(([a-zA-Z0-9 -\ud7ff豈-\ufdcfﷰ-\uffef;/?:@&=#~.+!*'(),_-])|(%[a-fA-F0-9]{2}))*)?(\\b|$)");
    public static final java.util.regex.Pattern u = java.util.regex.Pattern.compile("^(?:Caused by: )?java\\.lang\\.(?:ClassNotFoundException|NoClassDefFoundError):|(?:[\"' ]/(?:apex|data|mnt|proc|sdcard|storage|system))/");
    public static final java.util.regex.Pattern y = java.util.regex.Pattern.compile("([0-9a-fA-F]{2}[-:]+){5}[0-9a-fA-F]{2}");
    public static final java.util.regex.Pattern z = java.util.regex.Pattern.compile("\\[\\w*:CONSOLE.*\\].*");
    public static final java.lang.String[] A = {"org.chromium.", "com.google.", "com.chrome."};
    public static final java.lang.String[] B = {"android.", "c2.", "com.android.", "dalvik.", "java.", "javax.", "omx.", "OMX.", "org.apache.", "org.json.", "org.w3c.dom.", "org.xml.", "org.xmlpull.", "System."};

    public static java.lang.String a(java.lang.String original) {
        return z.matcher(original).replaceAll(x);
    }

    public static java.lang.String b(java.lang.String original) {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(original).replaceAll(a);
    }

    public static java.lang.String c(java.lang.String original) {
        return android.util.Patterns.IP_ADDRESS.matcher(original).replaceAll(v);
    }

    public static java.lang.String d(java.lang.String original) {
        return y.matcher(original).replaceAll(w);
    }

    public static java.lang.String e(java.lang.String original) {
        if (u.matcher(original).find()) {
            return original;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(original);
        java.util.regex.Matcher matcher = t.matcher(sb);
        int i2 = 0;
        while (matcher.find(i2)) {
            int iStart = matcher.start();
            int iEnd = matcher.end();
            java.lang.String strSubstring = sb.substring(iStart, iEnd);
            if (g(strSubstring) || h(strSubstring) || j(strSubstring) || i(strSubstring)) {
                i2 = iEnd;
            } else {
                sb.replace(iStart, iEnd, b);
                i2 = iStart + 24;
                matcher = t.matcher(sb);
            }
        }
        return sb.toString();
    }

    public static boolean f(java.lang.String url) {
        try {
            java.lang.Class.forName(url, false, f50.C0869I.f().getClassLoader());
            return true;
        } catch (java.lang.Throwable unused) {
            return false;
        }
    }

    public static boolean g(java.lang.String url) {
        for (java.lang.String str : A) {
            if (url.startsWith(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean h(java.lang.String url) {
        if (url.startsWith("chromium-")) {
            return url.endsWith(".apk") || url.endsWith(".aab");
        }
        return false;
    }

    public static boolean i(java.lang.String url) {
        if (f(url)) {
            return true;
        }
        int iLastIndexOf = url.lastIndexOf(".");
        if (iLastIndexOf == -1) {
            return false;
        }
        return f(url.substring(0, iLastIndexOf));
    }

    public static boolean j(java.lang.String url) {
        for (java.lang.String str : B) {
            if (url.startsWith(str)) {
                return true;
            }
        }
        return false;
    }

    public static java.lang.String k(java.lang.String stacktrace) {
        if (android.text.TextUtils.isEmpty(stacktrace)) {
            return "";
        }
        java.lang.String[] strArrSplit = stacktrace.split("\\n");
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            if (!strArrSplit[i2].startsWith("\tat ")) {
                strArrSplit[i2] = e(strArrSplit[i2]);
            }
        }
        return android.text.TextUtils.join(b60.C0535b.h, strArrSplit);
    }
}
