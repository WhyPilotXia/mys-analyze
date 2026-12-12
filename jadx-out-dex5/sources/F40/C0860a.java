package f40;

@Q30.b
/* renamed from: f40.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0860a {
    public static final java.util.regex.Pattern a = java.util.regex.Pattern.compile("^(([0-9]|[1-9][0-9]|1[0-9]{2}|2[0-4][0-9]|25[0-5])\\.){3}([0-9]|[1-9][0-9]|1[0-9]{2}|2[0-4][0-9]|25[0-5])$");
    public static final java.util.regex.Pattern b = java.util.regex.Pattern.compile("^(?:[0-9a-fA-F]{1,4}:){7}[0-9a-fA-F]{1,4}$");
    public static final java.util.regex.Pattern c = java.util.regex.Pattern.compile("^((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)::((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)$");
    public static final char d = ':';
    public static final int e = 7;

    public static boolean a(java.lang.String str) {
        return a.matcher(str).matches();
    }

    public static boolean b(java.lang.String str) {
        return d(str) || c(str);
    }

    public static boolean c(java.lang.String str) {
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (str.charAt(i2) == ':') {
                i++;
            }
        }
        return i <= 7 && c.matcher(str).matches();
    }

    public static boolean d(java.lang.String str) {
        return b.matcher(str).matches();
    }
}
