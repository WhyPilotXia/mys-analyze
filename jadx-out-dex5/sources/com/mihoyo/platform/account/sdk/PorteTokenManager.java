package com.mihoyo.platform.account.sdk;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteTokenManager {

    @D60.l
    private static final java.lang.String PORTE_COOKIE_TOKEN_KEY = "porte_cookie_token_key";

    @D60.l
    private static final java.lang.String PORTE_COOKIE_TOKEN_KEY_V1 = "porte_cookie_token_key";

    @D60.l
    private static final java.lang.String PORTE_LTOKEN_KEY = "porte_ltoken_key";

    @D60.l
    private static final java.lang.String PORTE_LTOKEN_KEY_V1 = "porte_ltoken_key";

    @D60.l
    public static final com.mihoyo.platform.account.sdk.PorteTokenManager INSTANCE = new com.mihoyo.platform.account.sdk.PorteTokenManager();

    @D60.l
    private static java.lang.String spName = "porte_sdk_token";

    public static final class CookieToken {
        private final long maxAge;
        private final long timeStamp;

        @D60.l
        private final java.lang.String token;

        public CookieToken(@D60.l java.lang.String str, long j, long j2) {
            kotlin.jvm.internal.K.p(str, "token");
            this.token = str;
            this.maxAge = j;
            this.timeStamp = j2;
        }

        public static /* synthetic */ com.mihoyo.platform.account.sdk.PorteTokenManager.CookieToken copy$default(com.mihoyo.platform.account.sdk.PorteTokenManager.CookieToken cookieToken, java.lang.String str, long j, long j2, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = cookieToken.token;
            }
            if ((i & 2) != 0) {
                j = cookieToken.maxAge;
            }
            long j3 = j;
            if ((i & 4) != 0) {
                j2 = cookieToken.timeStamp;
            }
            return cookieToken.copy(str, j3, j2);
        }

        @D60.l
        public final java.lang.String component1() {
            return this.token;
        }

        public final long component2() {
            return this.maxAge;
        }

        public final long component3() {
            return this.timeStamp;
        }

        @D60.l
        public final com.mihoyo.platform.account.sdk.PorteTokenManager.CookieToken copy(@D60.l java.lang.String str, long j, long j2) {
            kotlin.jvm.internal.K.p(str, "token");
            return new com.mihoyo.platform.account.sdk.PorteTokenManager.CookieToken(str, j, j2);
        }

        public boolean equals(@D60.m java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof com.mihoyo.platform.account.sdk.PorteTokenManager.CookieToken)) {
                return false;
            }
            com.mihoyo.platform.account.sdk.PorteTokenManager.CookieToken cookieToken = (com.mihoyo.platform.account.sdk.PorteTokenManager.CookieToken) obj;
            return kotlin.jvm.internal.K.g(this.token, cookieToken.token) && this.maxAge == cookieToken.maxAge && this.timeStamp == cookieToken.timeStamp;
        }

        public final long getMaxAge() {
            return this.maxAge;
        }

        public final long getTimeStamp() {
            return this.timeStamp;
        }

        @D60.l
        public final java.lang.String getToken() {
            return this.token;
        }

        public int hashCode() {
            return (((this.token.hashCode() * 31) + java.lang.Long.hashCode(this.maxAge)) * 31) + java.lang.Long.hashCode(this.timeStamp);
        }

        @D60.l
        public java.lang.String toString() {
            return "CookieToken(token=" + this.token + ", maxAge=" + this.maxAge + ", timeStamp=" + this.timeStamp + ')';
        }
    }

    public static final class LToken {
        private final long maxAge;
        private final long timeStamp;

        @D60.l
        private final java.lang.String token;

        public LToken(@D60.l java.lang.String str, long j, long j2) {
            kotlin.jvm.internal.K.p(str, "token");
            this.token = str;
            this.maxAge = j;
            this.timeStamp = j2;
        }

        public static /* synthetic */ com.mihoyo.platform.account.sdk.PorteTokenManager.LToken copy$default(com.mihoyo.platform.account.sdk.PorteTokenManager.LToken lToken, java.lang.String str, long j, long j2, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = lToken.token;
            }
            if ((i & 2) != 0) {
                j = lToken.maxAge;
            }
            long j3 = j;
            if ((i & 4) != 0) {
                j2 = lToken.timeStamp;
            }
            return lToken.copy(str, j3, j2);
        }

        @D60.l
        public final java.lang.String component1() {
            return this.token;
        }

        public final long component2() {
            return this.maxAge;
        }

        public final long component3() {
            return this.timeStamp;
        }

        @D60.l
        public final com.mihoyo.platform.account.sdk.PorteTokenManager.LToken copy(@D60.l java.lang.String str, long j, long j2) {
            kotlin.jvm.internal.K.p(str, "token");
            return new com.mihoyo.platform.account.sdk.PorteTokenManager.LToken(str, j, j2);
        }

        public boolean equals(@D60.m java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof com.mihoyo.platform.account.sdk.PorteTokenManager.LToken)) {
                return false;
            }
            com.mihoyo.platform.account.sdk.PorteTokenManager.LToken lToken = (com.mihoyo.platform.account.sdk.PorteTokenManager.LToken) obj;
            return kotlin.jvm.internal.K.g(this.token, lToken.token) && this.maxAge == lToken.maxAge && this.timeStamp == lToken.timeStamp;
        }

        public final long getMaxAge() {
            return this.maxAge;
        }

        public final long getTimeStamp() {
            return this.timeStamp;
        }

        @D60.l
        public final java.lang.String getToken() {
            return this.token;
        }

        public int hashCode() {
            return (((this.token.hashCode() * 31) + java.lang.Long.hashCode(this.maxAge)) * 31) + java.lang.Long.hashCode(this.timeStamp);
        }

        @D60.l
        public java.lang.String toString() {
            return "LToken(token=" + this.token + ", maxAge=" + this.maxAge + ", timeStamp=" + this.timeStamp + ')';
        }
    }

    private PorteTokenManager() {
    }

    private final com.mihoyo.platform.account.sdk.PorteTokenManager.CookieToken getCookieToken() {
        com.mihoyo.platform.account.sdk.bean.Account loggedAccount$passport_sdk_release;
        android.content.Context applicationContext = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext();
        if (applicationContext == null || (loggedAccount$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release()) == null) {
            return null;
        }
        java.lang.String mid = loggedAccount$passport_sdk_release.getMid();
        java.lang.String string = com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.getString(applicationContext, spName, mid + "_porte_cookie_token_key");
        if (string == null) {
            return null;
        }
        try {
            return (com.mihoyo.platform.account.sdk.PorteTokenManager.CookieToken) com.mihoyo.platform.utilities.JsonHelper.INSTANCE.fromJSON(com.mihoyo.platform.account.sdk.utils.CryptoUtils.INSTANCE.decrypt(string), com.mihoyo.platform.account.sdk.PorteTokenManager.CookieToken.class);
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.remove(applicationContext, spName, mid + "_porte_cookie_token_key");
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(Ky.q.i(e));
            return null;
        }
    }

    private final com.mihoyo.platform.account.sdk.PorteTokenManager.CookieToken getCookieTokenV1() {
        java.lang.String string;
        android.content.Context applicationContext = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext();
        if (applicationContext == null || (string = com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.getString(applicationContext, spName, "porte_cookie_token_key")) == null) {
            return null;
        }
        try {
            return (com.mihoyo.platform.account.sdk.PorteTokenManager.CookieToken) com.mihoyo.platform.utilities.JsonHelper.INSTANCE.fromJSON(com.mihoyo.platform.account.sdk.utils.CryptoUtils.INSTANCE.decrypt(string), com.mihoyo.platform.account.sdk.PorteTokenManager.CookieToken.class);
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.remove(applicationContext, spName, "porte_cookie_token_key");
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(Ky.q.i(e));
            return null;
        }
    }

    private final com.mihoyo.platform.account.sdk.PorteTokenManager.LToken getLToken() {
        com.mihoyo.platform.account.sdk.bean.Account loggedAccount$passport_sdk_release;
        android.content.Context applicationContext = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext();
        if (applicationContext == null || (loggedAccount$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release()) == null) {
            return null;
        }
        java.lang.String mid = loggedAccount$passport_sdk_release.getMid();
        java.lang.String string = com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.getString(applicationContext, spName, mid + "_porte_ltoken_key");
        if (string == null) {
            return null;
        }
        try {
            return (com.mihoyo.platform.account.sdk.PorteTokenManager.LToken) com.mihoyo.platform.utilities.JsonHelper.INSTANCE.fromJSON(com.mihoyo.platform.account.sdk.utils.CryptoUtils.INSTANCE.decrypt(string), com.mihoyo.platform.account.sdk.PorteTokenManager.LToken.class);
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.remove(applicationContext, spName, mid + "_porte_ltoken_key");
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(Ky.q.i(e));
            return null;
        }
    }

    private final com.mihoyo.platform.account.sdk.PorteTokenManager.LToken getLTokenV1() {
        java.lang.String string;
        android.content.Context applicationContext = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext();
        if (applicationContext == null || (string = com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.getString(applicationContext, spName, "porte_ltoken_key")) == null) {
            return null;
        }
        try {
            return (com.mihoyo.platform.account.sdk.PorteTokenManager.LToken) com.mihoyo.platform.utilities.JsonHelper.INSTANCE.fromJSON(com.mihoyo.platform.account.sdk.utils.CryptoUtils.INSTANCE.decrypt(string), com.mihoyo.platform.account.sdk.PorteTokenManager.LToken.class);
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.remove(applicationContext, spName, "porte_ltoken_key");
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(Ky.q.i(e));
            return null;
        }
    }

    public static /* synthetic */ java.lang.String obtainCookieToken$passport_sdk_release$default(com.mihoyo.platform.account.sdk.PorteTokenManager porteTokenManager, boolean z, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return porteTokenManager.obtainCookieToken$passport_sdk_release(z);
    }

    public static /* synthetic */ java.lang.String obtainLToken$passport_sdk_release$default(com.mihoyo.platform.account.sdk.PorteTokenManager porteTokenManager, boolean z, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return porteTokenManager.obtainLToken$passport_sdk_release(z);
    }

    private final long parseCookieToken(java.lang.String str) throws java.lang.NumberFormatException {
        if (str != null && str.length() != 0) {
            try {
                java.lang.String strSubstring = str.substring(JA.P.Y3(str, "Max-Age=", 0, false, 6, (java.lang.Object) null) + 8);
                kotlin.jvm.internal.K.o(strSubstring, "this as java.lang.String).substring(startIndex)");
                return java.lang.Long.parseLong(strSubstring);
            } catch (java.lang.Exception e) {
                com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(e.getMessage());
            }
        }
        return com.mihoyo.platform.account.sdk.constant.DefaultExpireTime.cookieTokenExpireTime;
    }

    private final long parseLToken(java.lang.String str) throws java.lang.NumberFormatException {
        if (str != null && str.length() != 0) {
            try {
                java.lang.String strSubstring = str.substring(JA.P.Y3(str, "Max-Age=", 0, false, 6, (java.lang.Object) null) + 8);
                kotlin.jvm.internal.K.o(strSubstring, "this as java.lang.String).substring(startIndex)");
                return java.lang.Long.parseLong(strSubstring);
            } catch (java.lang.Exception e) {
                com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(e.getMessage());
            }
        }
        return 31536000L;
    }

    public final void cleanCookieToken$passport_sdk_release(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID);
        android.content.Context applicationContext = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        try {
            com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.remove(applicationContext, spName, str + "_porte_cookie_token_key");
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
    }

    public final void cleanCookieTokenV1$passport_sdk_release() {
        android.content.Context applicationContext = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        try {
            com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.remove(applicationContext, spName, "porte_cookie_token_key");
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
    }

    public final void cleanLToken$passport_sdk_release(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID);
        android.content.Context applicationContext = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        try {
            com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.remove(applicationContext, spName, str + "_porte_ltoken_key");
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
    }

    public final void cleanLTokenV1$passport_sdk_release() {
        android.content.Context applicationContext = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        try {
            com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.remove(applicationContext, spName, "porte_ltoken_key");
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
    }

    public final void clearSharedPreferences$passport_sdk_release(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.clear(context, spName);
    }

    public final void clearWebTokens$passport_sdk_release(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID);
        android.content.Context applicationContext = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        try {
            com.mihoyo.platform.utilities.PreferenceUtils preferenceUtils = com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE;
            preferenceUtils.remove(applicationContext, spName, str + "_porte_ltoken_key");
            preferenceUtils.remove(applicationContext, spName, str + "_porte_cookie_token_key");
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
    }

    public final void clearWebTokensV1() {
        android.content.Context applicationContext = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        try {
            com.mihoyo.platform.utilities.PreferenceUtils preferenceUtils = com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE;
            preferenceUtils.remove(applicationContext, spName, "porte_ltoken_key");
            preferenceUtils.remove(applicationContext, spName, "porte_cookie_token_key");
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
    }

    public final void maintainToken() {
        if (com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release() == null) {
            return;
        }
        com.mihoyo.platform.account.sdk.PorteTokenManager.CookieToken cookieToken = getCookieToken();
        com.mihoyo.platform.account.sdk.PorteTokenManager.LToken lToken = getLToken();
        com.mihoyo.platform.account.sdk.PorteTokenManager.CookieToken cookieTokenV1 = getCookieTokenV1();
        com.mihoyo.platform.account.sdk.PorteTokenManager.LToken lTokenV1 = getLTokenV1();
        if (cookieToken != null) {
            try {
                long time = (new java.util.Date().getTime() / 1000) - cookieToken.getTimeStamp();
                if (time > cookieToken.getMaxAge() * 0.8d) {
                    com.mihoyo.platform.account.sdk.login.LoginManager.getCookieTokenBySToken$default(com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE, null, false, 2, null);
                    com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.i("need get cookie token, " + time + ' ' + cookieToken.getMaxAge());
                }
            } catch (java.lang.Exception e) {
                e.printStackTrace();
            }
        }
        if (lToken != null) {
            try {
                long time2 = (new java.util.Date().getTime() / 1000) - lToken.getTimeStamp();
                if (time2 > lToken.getMaxAge() * 0.8d) {
                    com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.getLTokenBySToken(null);
                    com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.i("need get ltoken, " + time2 + ' ' + lToken.getMaxAge());
                }
            } catch (java.lang.Exception e2) {
                e2.printStackTrace();
            }
        }
        if (cookieTokenV1 != null) {
            try {
                long time3 = (new java.util.Date().getTime() / 1000) - cookieTokenV1.getTimeStamp();
                if (time3 > cookieTokenV1.getMaxAge() * 0.8d) {
                    com.mihoyo.platform.account.sdk.login.LoginManager.getCookieTokenBySTokenV1$default(com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE, null, false, 2, null);
                    com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.i("need get cookie token V1, " + time3 + ' ' + cookieTokenV1.getMaxAge());
                }
            } catch (java.lang.Exception e3) {
                e3.printStackTrace();
            }
        }
        if (lTokenV1 != null) {
            try {
                long time4 = (new java.util.Date().getTime() / 1000) - lTokenV1.getTimeStamp();
                if (time4 > lTokenV1.getMaxAge() * 0.8d) {
                    com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.getLTokenBySTokenV1(null);
                    com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.i("need get ltoken V1, " + time4 + ' ' + lTokenV1.getMaxAge());
                }
            } catch (java.lang.Exception e4) {
                e4.printStackTrace();
            }
        }
    }

    @D60.m
    public final java.lang.String obtainCookieToken$passport_sdk_release(boolean z) {
        com.mihoyo.platform.account.sdk.PorteTokenManager.CookieToken cookieTokenV1 = z ? getCookieTokenV1() : getCookieToken();
        java.lang.String token = cookieTokenV1 != null ? cookieTokenV1.getToken() : null;
        if (token != null && token.length() != 0 && cookieTokenV1 != null) {
            try {
                if ((new java.util.Date().getTime() / 1000) - cookieTokenV1.getTimeStamp() > cookieTokenV1.getMaxAge() * 0.8d) {
                    return null;
                }
                return cookieTokenV1.getToken();
            } catch (java.lang.Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    @D60.m
    public final java.lang.String obtainLToken$passport_sdk_release(boolean z) {
        com.mihoyo.platform.account.sdk.PorteTokenManager.LToken lTokenV1 = z ? getLTokenV1() : getLToken();
        java.lang.String token = lTokenV1 != null ? lTokenV1.getToken() : null;
        if (token != null && token.length() != 0 && lTokenV1 != null) {
            try {
                if ((new java.util.Date().getTime() / 1000) - lTokenV1.getTimeStamp() > lTokenV1.getMaxAge() * 0.8d) {
                    return null;
                }
                return lTokenV1.getToken();
            } catch (java.lang.Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public final void saveCookieToken$passport_sdk_release(@D60.l java.lang.String str, long j) {
        kotlin.jvm.internal.K.p(str, "token");
        android.content.Context applicationContext = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        com.mihoyo.platform.account.sdk.bean.Account loggedAccount$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release();
        java.lang.String mid = loggedAccount$passport_sdk_release != null ? loggedAccount$passport_sdk_release.getMid() : null;
        try {
            java.lang.String strEncrypt = com.mihoyo.platform.account.sdk.utils.CryptoUtils.INSTANCE.encrypt(com.mihoyo.platform.utilities.JsonHelper.INSTANCE.toJSONString(new com.mihoyo.platform.account.sdk.PorteTokenManager.CookieToken(str, j, new java.util.Date().getTime() / 1000)));
            if (strEncrypt == null) {
                return;
            }
            com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.saveString(applicationContext, spName, mid + "_porte_cookie_token_key", strEncrypt);
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(Ky.q.i(e));
        }
    }

    public final void saveCookieTokenV1$passport_sdk_release(@D60.l java.lang.String str, @D60.m java.lang.String str2) throws java.lang.NumberFormatException {
        kotlin.jvm.internal.K.p(str, "token");
        android.content.Context applicationContext = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        try {
            java.lang.String strEncrypt = com.mihoyo.platform.account.sdk.utils.CryptoUtils.INSTANCE.encrypt(com.mihoyo.platform.utilities.JsonHelper.INSTANCE.toJSONString(new com.mihoyo.platform.account.sdk.PorteTokenManager.CookieToken(str, parseCookieToken(str2), new java.util.Date().getTime() / 1000)));
            if (strEncrypt == null) {
                return;
            }
            com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.saveString(applicationContext, spName, "porte_cookie_token_key", strEncrypt);
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(Ky.q.i(e));
        }
    }

    public final void saveLToken$passport_sdk_release(@D60.l java.lang.String str, long j) {
        kotlin.jvm.internal.K.p(str, "token");
        android.content.Context applicationContext = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        com.mihoyo.platform.account.sdk.bean.Account loggedAccount$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release();
        java.lang.String mid = loggedAccount$passport_sdk_release != null ? loggedAccount$passport_sdk_release.getMid() : null;
        try {
            java.lang.String strEncrypt = com.mihoyo.platform.account.sdk.utils.CryptoUtils.INSTANCE.encrypt(com.mihoyo.platform.utilities.JsonHelper.INSTANCE.toJSONString(new com.mihoyo.platform.account.sdk.PorteTokenManager.LToken(str, j, new java.util.Date().getTime() / 1000)));
            if (strEncrypt == null) {
                return;
            }
            com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.saveString(applicationContext, spName, mid + "_porte_ltoken_key", strEncrypt);
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(Ky.q.i(e));
        }
    }

    public final void saveLTokenV1$passport_sdk_release(@D60.l java.lang.String str, @D60.m java.lang.String str2) throws java.lang.NumberFormatException {
        kotlin.jvm.internal.K.p(str, "token");
        android.content.Context applicationContext = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        try {
            java.lang.String strEncrypt = com.mihoyo.platform.account.sdk.utils.CryptoUtils.INSTANCE.encrypt(com.mihoyo.platform.utilities.JsonHelper.INSTANCE.toJSONString(new com.mihoyo.platform.account.sdk.PorteTokenManager.LToken(str, parseLToken(str2), new java.util.Date().getTime() / 1000)));
            if (strEncrypt == null) {
                return;
            }
            com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.saveString(applicationContext, spName, "porte_ltoken_key", strEncrypt);
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(Ky.q.i(e));
        }
    }

    public final void setEnv$passport_sdk_release(@D60.l com.mihoyo.platform.account.sdk.PorteEnv porteEnv) {
        kotlin.jvm.internal.K.p(porteEnv, "env");
        spName = "porte_sdk_token_" + porteEnv;
    }
}
