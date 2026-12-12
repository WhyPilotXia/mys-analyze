package org.chromium.base;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class LocaleUtils {

    @i.n0
    @i.Y(24)
    public static class a {
        public static android.os.LocaleList a(java.lang.String languageTag, android.os.LocaleList localeList) {
            return android.os.LocaleList.forLanguageTags(java.lang.String.format("%1$s,%2$s", languageTag, localeList.toLanguageTags().replaceFirst(java.lang.String.format("(^|,)%1$s$|%1$s,", languageTag), "")));
        }

        public static void b(android.content.Context base, android.content.res.Configuration config, java.lang.String language) {
            config.setLocales(a(language, base.getResources().getConfiguration().getLocales()));
        }

        public static void c(android.content.res.Configuration config) {
            android.os.LocaleList.setDefault(config.getLocales());
        }
    }

    public static java.util.Locale a(java.lang.String languageTag) {
        return f(java.util.Locale.forLanguageTag(languageTag));
    }

    public static java.lang.String b(android.content.res.Configuration config) {
        java.util.Locale locale = config.locale;
        return locale != null ? locale.toLanguageTag() : "";
    }

    public static java.lang.String c(android.content.Context context) {
        return b(context.getResources().getConfiguration());
    }

    public static java.lang.String d(java.lang.String language) {
        language.hashCode();
        return !language.equals("fil") ? !language.equals("und") ? language : "" : "tl";
    }

    public static java.lang.String e(java.lang.String language) {
        language.hashCode();
        switch (language) {
            case "in":
                return "id";
            case "iw":
                return "he";
            case "ji":
                return "yi";
            case "jw":
                return "jv";
            case "tl":
                return "fil";
            case "gom":
                return "kok";
            default:
                return language;
        }
    }

    @i.n0
    public static java.util.Locale f(java.util.Locale locale) {
        java.lang.String language = locale.getLanguage();
        java.lang.String strD = d(language);
        return strD.equals(language) ? locale : new java.util.Locale.Builder().setLocale(locale).setLanguage(strD).build();
    }

    @i.n0
    public static java.util.Locale g(java.util.Locale locale) {
        java.lang.String language = locale.getLanguage();
        java.lang.String strE = e(language);
        return strE.equals(language) ? locale : new java.util.Locale.Builder().setLocale(locale).setLanguage(strE).build();
    }

    @internal.org.jni_zero.CalledByNative
    public static java.lang.String getDefaultCountryCode() {
        java.lang.String strH = f50.C0864D.f().h(f50.C0914o.D);
        return strH != null ? strH : java.util.Locale.getDefault().getCountry();
    }

    @internal.org.jni_zero.CalledByNative
    public static java.lang.String getDefaultLocaleListString() {
        return l(android.os.LocaleList.getDefault());
    }

    @internal.org.jni_zero.CalledByNative
    public static java.lang.String getDefaultLocaleString() {
        return k(java.util.Locale.getDefault());
    }

    public static boolean h(java.lang.String first, java.lang.String second) {
        return android.text.TextUtils.equals(j(first), j(second));
    }

    public static void i(android.content.res.Configuration config) {
        org.chromium.base.LocaleUtils.a.c(config);
    }

    public static java.lang.String j(java.lang.String languageTag) {
        int iIndexOf = languageTag.indexOf(45);
        return iIndexOf < 0 ? languageTag : languageTag.substring(0, iIndexOf);
    }

    public static java.lang.String k(java.util.Locale locale) {
        java.lang.String strE = e(locale.getLanguage());
        java.lang.String country = locale.getCountry();
        if (strE.equals(org.eclipse.jgit.transport.C1336h1.N) && country.equals("NO") && locale.getVariant().equals("NY")) {
            return "nn-NO";
        }
        if (country.isEmpty()) {
            return strE;
        }
        return strE + "-" + country;
    }

    @i.Y(24)
    public static java.lang.String l(android.os.LocaleList localeList) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (int i = 0; i < localeList.size(); i++) {
            arrayList.add(k(g(localeList.get(i))));
        }
        return android.text.TextUtils.join(",", arrayList);
    }

    public static void m(android.content.Context base, android.content.res.Configuration config, java.lang.String languageTag) {
        org.chromium.base.LocaleUtils.a.b(base, config, languageTag);
    }
}
