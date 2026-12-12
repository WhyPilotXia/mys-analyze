package com.mihoyo.platform.account.sdk;

@kotlin.jvm.internal.r0({"SMAP\nPorteAccountManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PorteAccountManager.kt\ncom/mihoyo/platform/account/sdk/PorteAccountManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,420:1\n1#2:421\n1855#3,2:422\n*S KotlinDebug\n*F\n+ 1 PorteAccountManager.kt\ncom/mihoyo/platform/account/sdk/PorteAccountManager\n*L\n166#1:422,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteAccountManager {

    @D60.l
    private static final java.lang.String LOGIN_STATUS_KEY = "login_status";

    @D60.m
    private static com.mihoyo.platform.account.sdk.bean.Account currentAccount;

    @D60.l
    public static final com.mihoyo.platform.account.sdk.PorteAccountManager INSTANCE = new com.mihoyo.platform.account.sdk.PorteAccountManager();

    @D60.l
    private static java.lang.String spName = "porte_sdk_account";
    private static int accountNumberLimit = 10;

    private PorteAccountManager() {
    }

    private final boolean isNumberLimit(java.lang.String str, int i) {
        com.mihoyo.platform.account.sdk.db.AccountDao accountDao = com.mihoyo.platform.account.sdk.db.AccountDao.INSTANCE;
        return !accountDao.accountExist(str, i) && accountDao.currentNumbers() >= accountNumberLimit;
    }

    private final void transferMDKAccount(com.mihoyo.platform.account.sdk.bean.Account account) {
        java.lang.String mid;
        java.lang.String aid = account != null ? account.getAid() : null;
        if (com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext() == null || account == null || aid == null || aid.length() == 0) {
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_ACCOUNT, (16 & 2) != 0 ? null : "transfer_account", -1, "param error: " + account, (16 & 16) != 0 ? null : null);
            return;
        }
        if (account.getLoginType() == com.mihoyo.platform.account.sdk.constant.LoginType.GUEST_LOGIN.getType()) {
            return;
        }
        if (!account.isTapAccount() && isNumberLimit(aid, account.getLoginType())) {
            com.mihoyo.platform.account.sdk.db.AccountDao.INSTANCE.deleteOldestOne();
        }
        try {
            com.mihoyo.platform.account.sdk.bean.Account account$passport_sdk_release = getAccount$passport_sdk_release(aid);
            if (account$passport_sdk_release != null && (mid = account$passport_sdk_release.getMid()) != null && mid.length() != 0) {
                com.mihoyo.platform.account.sdk.db.AccountDao.INSTANCE.delete(mid, account$passport_sdk_release.getLoginType());
            }
            com.mihoyo.platform.account.sdk.db.AccountDao accountDao = com.mihoyo.platform.account.sdk.db.AccountDao.INSTANCE;
            int loginType = account.getLoginType();
            java.lang.String strValueOf = java.lang.String.valueOf(account.getLoginTime());
            java.lang.String json = new com.google.gson.Gson().toJson(account);
            kotlin.jvm.internal.K.o(json, "Gson().toJson(tmpAccount)");
            accountDao.replace(aid, aid, loginType, strValueOf, json);
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(Ky.q.i(e));
        }
    }

    @D60.l
    public final java.util.List<com.mihoyo.platform.account.sdk.bean.Account> accounts(boolean z) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.String str : com.mihoyo.platform.account.sdk.db.AccountDao.INSTANCE.getAll()) {
            if (str.length() != 0) {
                try {
                    com.mihoyo.platform.account.sdk.bean.Account account = (com.mihoyo.platform.account.sdk.bean.Account) new com.google.gson.Gson().fromJson(str, com.mihoyo.platform.account.sdk.bean.Account.class);
                    if (z || !account.isTapAccount()) {
                        kotlin.jvm.internal.K.o(account, com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_ACCOUNT);
                        arrayList.add(account);
                    }
                } catch (java.lang.Exception e) {
                    com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(Ky.q.i(e));
                }
            }
        }
        return Ny.N.b1(arrayList);
    }

    public final void clearAccount$passport_sdk_release(@D60.m java.lang.String str, int i, boolean z) {
        com.mihoyo.platform.account.sdk.PorteTokenManager porteTokenManager = com.mihoyo.platform.account.sdk.PorteTokenManager.INSTANCE;
        porteTokenManager.clearWebTokens$passport_sdk_release(str == null ? "" : str);
        porteTokenManager.clearWebTokensV1();
        if (!z) {
            com.mihoyo.platform.account.sdk.bean.Account loggedAccount$passport_sdk_release = getLoggedAccount$passport_sdk_release();
            java.lang.String aid = loggedAccount$passport_sdk_release != null ? loggedAccount$passport_sdk_release.getAid() : null;
            if (aid != null) {
                INSTANCE.updateToken(aid, "");
            }
        } else if (str != null && str.length() != 0) {
            com.mihoyo.platform.account.sdk.db.AccountDao.INSTANCE.delete(str, i);
        }
        clearCurrentAccount();
    }

    public final void clearCurrentAccount() {
        setLoginStatus(false);
        currentAccount = null;
    }

    public final void clearSharedPreferences$passport_sdk_release(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.clear(context, spName);
    }

    public final void deleteByAid(@D60.l java.lang.String str, boolean z) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_AID);
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_ACCOUNT, "delete_account", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, str)}));
        com.mihoyo.platform.account.sdk.bean.Account account$passport_sdk_release = getAccount$passport_sdk_release(str);
        java.lang.Integer numValueOf = account$passport_sdk_release != null ? java.lang.Integer.valueOf(account$passport_sdk_release.getTokenType()) : null;
        int type = com.mihoyo.platform.account.sdk.constant.TokenType.TOKEN_TYPE_GAME_TOKEN.getType();
        if (numValueOf != null && numValueOf.intValue() == type) {
            clearAccount$passport_sdk_release(account$passport_sdk_release.getAid(), account$passport_sdk_release.getLoginType(), true);
            return;
        }
        int type2 = com.mihoyo.platform.account.sdk.constant.TokenType.TOKEN_TYPE_STOKEN.getType();
        if (numValueOf != null && numValueOf.intValue() == type2) {
            clearAccount$passport_sdk_release(account$passport_sdk_release.getMid(), account$passport_sdk_release.getLoginType(), true);
            if (z) {
                com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.logoutServer$passport_sdk_release(account$passport_sdk_release.getMid(), account$passport_sdk_release.getToken$passport_sdk_release(), account$passport_sdk_release.getLoginType(), false, null);
            }
        }
    }

    public final void deleteByAidMys(@D60.l java.lang.String str) {
        java.lang.String mid;
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_AID);
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_ACCOUNT, "mys_delete_account", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, str)}));
        com.mihoyo.platform.account.sdk.bean.Account account$passport_sdk_release = getAccount$passport_sdk_release(str);
        if (account$passport_sdk_release == null || account$passport_sdk_release.getTokenType() != com.mihoyo.platform.account.sdk.constant.TokenType.TOKEN_TYPE_STOKEN.getType()) {
            return;
        }
        com.mihoyo.platform.account.sdk.PorteTokenManager porteTokenManager = com.mihoyo.platform.account.sdk.PorteTokenManager.INSTANCE;
        java.lang.String mid2 = account$passport_sdk_release.getMid();
        if (mid2 == null) {
            mid2 = "";
        }
        porteTokenManager.clearWebTokens$passport_sdk_release(mid2);
        java.lang.String mid3 = account$passport_sdk_release.getMid();
        if (mid3 != null && mid3.length() != 0 && (mid = account$passport_sdk_release.getMid()) != null) {
            com.mihoyo.platform.account.sdk.db.AccountDao.INSTANCE.delete(mid, account$passport_sdk_release.getLoginType());
        }
        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.logoutServer$passport_sdk_release(account$passport_sdk_release.getMid(), account$passport_sdk_release.getToken$passport_sdk_release(), account$passport_sdk_release.getLoginType(), false, null);
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.bean.Account firstAccount(boolean z) {
        try {
            return (com.mihoyo.platform.account.sdk.bean.Account) new com.google.gson.Gson().fromJson(com.mihoyo.platform.account.sdk.db.AccountDao.INSTANCE.getLatest(z), com.mihoyo.platform.account.sdk.bean.Account.class);
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(Ky.q.i(e));
            return null;
        }
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.bean.Account getAccount$passport_sdk_release(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_AID);
        try {
            java.lang.String strQueryByAid = com.mihoyo.platform.account.sdk.db.AccountDao.INSTANCE.queryByAid(str);
            if (android.text.TextUtils.isEmpty(strQueryByAid)) {
                return null;
            }
            return (com.mihoyo.platform.account.sdk.bean.Account) new com.google.gson.Gson().fromJson(strQueryByAid, com.mihoyo.platform.account.sdk.bean.Account.class);
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(Ky.q.i(e));
            return null;
        }
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.bean.Account getCurrentAccount() {
        com.mihoyo.platform.account.sdk.bean.Account account = currentAccount;
        if (account != null) {
            return account.copy((2097151 & 1) != 0 ? account.aid : null, (2097151 & 2) != 0 ? account.mid : null, (2097151 & 4) != 0 ? account.accountName : null, (2097151 & 8) != 0 ? account.areaCode : null, (2097151 & 16) != 0 ? account.mobile : null, (2097151 & 32) != 0 ? account.safeAreaCode : null, (2097151 & 64) != 0 ? account.safeMobile : null, (2097151 & 128) != 0 ? account.email : null, (2097151 & 256) != 0 ? account.isEmailVerify : false, (2097151 & 512) != 0 ? account.tokenStr : null, (2097151 & 1024) != 0 ? account.tokenType : 0, (2097151 & 2048) != 0 ? account.loginTicket : null, (2097151 & 4096) != 0 ? account.nickName : null, (2097151 & 8192) != 0 ? account.accountType : 0, (2097151 & 16384) != 0 ? account.loginType : 0, (2097151 & 32768) != 0 ? account.loginTime : 0L, (2097151 & 65536) != 0 ? account.realName : null, (131072 & 2097151) != 0 ? account.identity : null, (2097151 & x60.c.s) != 0 ? account.needRealPerson : false, (2097151 & 524288) != 0 ? account.hasMysUserInfo : false, (2097151 & 1048576) != 0 ? account.userProfile : null);
        }
        return null;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.bean.Account getLoggedAccount$passport_sdk_release() {
        if (!getLoginStatus()) {
            return null;
        }
        com.mihoyo.platform.account.sdk.bean.Account currentAccount2 = getCurrentAccount();
        if (currentAccount2 != null) {
            return currentAccount2;
        }
        try {
            java.lang.String latest$default = com.mihoyo.platform.account.sdk.db.AccountDao.getLatest$default(com.mihoyo.platform.account.sdk.db.AccountDao.INSTANCE, false, 1, null);
            if (android.text.TextUtils.isEmpty(latest$default)) {
                return null;
            }
            return (com.mihoyo.platform.account.sdk.bean.Account) new com.google.gson.Gson().fromJson(latest$default, com.mihoyo.platform.account.sdk.bean.Account.class);
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(Ky.q.i(e));
            return null;
        }
    }

    public final boolean getLoginStatus() {
        android.content.Context applicationContext = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext();
        if (applicationContext == null) {
            return false;
        }
        return com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.getBoolean(applicationContext, spName, LOGIN_STATUS_KEY);
    }

    public final void saveAccount$passport_sdk_release(@D60.m com.mihoyo.platform.account.sdk.bean.Account account) {
        java.lang.String mid = account != null ? account.getMid() : null;
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        if (porteInfo.getApplicationContext() == null || account == null || mid == null || mid.length() == 0) {
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_ACCOUNT, (16 & 2) != 0 ? null : "save_account", -1, "param error: " + account, (16 & 16) != 0 ? null : null);
            return;
        }
        account.setLoginTime(java.lang.System.currentTimeMillis());
        if (porteInfo.getMysAccountSwitchEnable()) {
            account.setHasMysUserInfo(true);
        }
        setCurrentAccount$passport_sdk_release(account, true);
        if (!account.isTapAccount() && isNumberLimit(mid, account.getLoginType())) {
            com.mihoyo.platform.account.sdk.db.AccountDao.INSTANCE.deleteOldestOne();
        }
        try {
            com.mihoyo.platform.account.sdk.db.AccountDao accountDao = com.mihoyo.platform.account.sdk.db.AccountDao.INSTANCE;
            java.lang.String aid = account.getAid();
            if (aid == null) {
                aid = "";
            }
            java.lang.String str = aid;
            int loginType = account.getLoginType();
            java.lang.String strValueOf = java.lang.String.valueOf(account.getLoginTime());
            java.lang.String json = new com.google.gson.Gson().toJson(account);
            kotlin.jvm.internal.K.o(json, "Gson().toJson(account)");
            accountDao.replace(mid, str, loginType, strValueOf, json);
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(Ky.q.i(e));
        }
    }

    public final void setAccountNumberLimit(int i) {
        accountNumberLimit = i;
    }

    public final void setCurrentAccount$passport_sdk_release(@D60.m com.mihoyo.platform.account.sdk.bean.Account account, boolean z) {
        currentAccount = account;
        setLoginStatus(z);
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_ACCOUNT, "set_current_account", Ny.o0.M(new Ky.V[]{Ky.r0.a("aid_param", account != null ? account.getAid() : null), Ky.r0.a("mid_param", account != null ? account.getMid() : null)}));
    }

    public final void setEnv$passport_sdk_release(@D60.l com.mihoyo.platform.account.sdk.PorteEnv porteEnv) {
        kotlin.jvm.internal.K.p(porteEnv, "env");
        spName = "porte_sdk_account_" + porteEnv;
    }

    public final void setLoginStatus(boolean z) {
        android.content.Context applicationContext = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        try {
            com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.saveBoolean(applicationContext, spName, LOGIN_STATUS_KEY, z);
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
    }

    public final void updateAccounts(@D60.m java.lang.String str, boolean z) throws org.json.JSONException {
        if (str == null || str.length() == 0) {
            return;
        }
        setLoginStatus(z);
        try {
            org.json.JSONArray jSONArray = new org.json.JSONArray(str);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                org.json.JSONObject jSONObject = jSONArray.getJSONObject(i);
                java.lang.String strOptString = jSONObject.optString(com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_AID);
                java.lang.String strOptString2 = jSONObject.optString("name");
                java.lang.String strOptString3 = jSONObject.optString("mobile");
                java.lang.String strOptString4 = jSONObject.optString(e60.C0802s.f0);
                java.lang.String strOptString5 = jSONObject.optString("nick_name");
                java.lang.String strOptString6 = jSONObject.optString("token");
                long jOptLong = jSONObject.optLong("login_stamp");
                int iOptInt = jSONObject.optInt("login_type");
                java.lang.String strOptString7 = jSONObject.optString("login_account");
                java.lang.String strOptString8 = jSONObject.optString("is_email_verify");
                com.mihoyo.platform.account.sdk.bean.Account account = new com.mihoyo.platform.account.sdk.bean.Account(strOptString, null, strOptString2, null, strOptString3, null, null, strOptString4, kotlin.jvm.internal.K.g(strOptString8, "1"), strOptString6, com.mihoyo.platform.account.sdk.constant.TokenType.TOKEN_TYPE_GAME_TOKEN.getType(), null, strOptString5, 0, 0, jOptLong, jSONObject.optString("real_name"), jSONObject.optString("identity_card"), false, false, null, 1861738, null);
                account.setType$passport_sdk_release(java.lang.Integer.valueOf(iOptInt), strOptString7);
                transferMDKAccount(account);
            }
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_ACCOUNT, (16 & 2) != 0 ? null : "update_account", -1, java.lang.String.valueOf(e.getMessage()), (16 & 16) != 0 ? null : null);
        }
    }

    public final void updateMysUserInfo(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_AID);
        com.mihoyo.platform.account.sdk.bean.Account account$passport_sdk_release = getAccount$passport_sdk_release(str);
        if (account$passport_sdk_release != null) {
            account$passport_sdk_release.setHasMysUserInfo(true);
            INSTANCE.saveAccount$passport_sdk_release(account$passport_sdk_release);
        }
    }

    public final void updateToken(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_AID);
        kotlin.jvm.internal.K.p(str2, "token");
        com.mihoyo.platform.account.sdk.bean.Account account$passport_sdk_release = getAccount$passport_sdk_release(str);
        if (account$passport_sdk_release != null) {
            com.mihoyo.platform.account.sdk.bean.Account.update$default(account$passport_sdk_release, null, null, new com.mihoyo.platform.account.sdk.entity.TokenEntity(str2, account$passport_sdk_release.getTokenType()), null, 11, null);
            INSTANCE.saveAccount$passport_sdk_release(account$passport_sdk_release);
        }
    }
}
