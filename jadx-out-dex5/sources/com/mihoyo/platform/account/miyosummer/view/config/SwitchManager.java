package com.mihoyo.platform.account.miyosummer.view.config;

@kotlin.jvm.internal.r0({"SMAP\nSwitchManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SwitchManager.kt\ncom/mihoyo/platform/account/miyosummer/view/config/SwitchManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,106:1\n1855#2,2:107\n*S KotlinDebug\n*F\n+ 1 SwitchManager.kt\ncom/mihoyo/platform/account/miyosummer/view/config/SwitchManager\n*L\n67#1:107,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class SwitchManager {

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.view.config.SwitchManager INSTANCE = new com.mihoyo.platform.account.miyosummer.view.config.SwitchManager();

    @D60.m
    private static com.mihoyo.platform.account.sdk.entity.SwitchConfig config = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.obtainLoginConfig();
    private static final boolean defaultAccountAppeal = false;
    private static final boolean defaultFindPassword = true;
    private static final boolean defaultPwdLogin = true;
    private static final boolean defaultSmsLogin = true;

    @D60.m
    private static java.lang.Integer topBgResId;

    private SwitchManager() {
    }

    @D60.l
    public final java.util.List<com.mihoyo.platform.account.sdk.bean.Account> getAccountList$mys_release() {
        java.util.List<com.mihoyo.platform.account.sdk.bean.Account> listAccounts = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.accounts(false);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        com.mihoyo.platform.account.sdk.bean.Account accountLoginCurrentAccount = com.mihoyo.platform.account.sdk.Porte.INSTANCE.loginCurrentAccount();
        java.lang.String aid = accountLoginCurrentAccount != null ? accountLoginCurrentAccount.getAid() : null;
        for (com.mihoyo.platform.account.sdk.bean.Account account : listAccounts) {
            if (account.getHasMysUserInfo() || kotlin.jvm.internal.K.g(account.getAid(), aid)) {
                if (!account.getHasMysUserInfo()) {
                    account.setHasMysUserInfo(true);
                    com.mihoyo.platform.account.sdk.PorteAccountManager porteAccountManager = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE;
                    java.lang.String aid2 = account.getAid();
                    if (aid2 == null) {
                        aid2 = "";
                    }
                    porteAccountManager.updateMysUserInfo(aid2);
                }
                arrayList.add(account);
                if (arrayList.size() == 3) {
                    break;
                }
            }
        }
        return arrayList;
    }

    @D60.m
    public final java.lang.Integer getTopBgResId() {
        return topBgResId;
    }

    public final boolean hasAccountAppeal() {
        com.mihoyo.platform.account.sdk.entity.SwitchConfig switchConfig = config;
        if (switchConfig != null) {
            return switchConfig.getHasAccountAppeal();
        }
        return false;
    }

    public final boolean hasAccountListLogin() {
        if (com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getMysAccountSwitchEnable()) {
            return !getAccountList$mys_release().isEmpty();
        }
        return false;
    }

    public final boolean hasFindPassword() {
        com.mihoyo.platform.account.sdk.entity.SwitchConfig switchConfig = config;
        if (switchConfig != null) {
            return switchConfig.getHasFindPassword();
        }
        return true;
    }

    public final boolean hasOneKeyLogin() {
        com.mihoyo.platform.account.sdk.entity.SwitchConfig switchConfig;
        if (com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getShanyanId().length() == 0 || (switchConfig = config) == null) {
            return false;
        }
        return switchConfig.getHasOneKeyLogin();
    }

    public final boolean hasPwdLogin() {
        com.mihoyo.platform.account.sdk.entity.SwitchConfig switchConfig = config;
        if (switchConfig != null) {
            return switchConfig.getHasPwdLogin();
        }
        return true;
    }

    public final boolean hasSmsLogin() {
        com.mihoyo.platform.account.sdk.entity.SwitchConfig switchConfig = config;
        if (switchConfig != null) {
            return switchConfig.getHasSmsLogin();
        }
        return true;
    }

    public final boolean isPhoneInAccountList(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "phoneNumber");
        if (str.length() < 5) {
            return false;
        }
        java.util.List<com.mihoyo.platform.account.sdk.bean.Account> accountList$mys_release = getAccountList$mys_release();
        if (accountList$mys_release.isEmpty()) {
            return false;
        }
        java.lang.String strA9 = JA.X.A9(str, 3);
        java.lang.String strC9 = JA.X.C9(str, 2);
        java.util.Iterator<com.mihoyo.platform.account.sdk.bean.Account> it = accountList$mys_release.iterator();
        while (it.hasNext()) {
            java.lang.String mobile = it.next().getMobile();
            if (mobile != null && mobile.length() >= 5) {
                java.lang.String strA92 = JA.X.A9(mobile, 3);
                java.lang.String strC92 = JA.X.C9(mobile, 2);
                if (kotlin.jvm.internal.K.g(strA92, strA9) && kotlin.jvm.internal.K.g(strC92, strC9)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void setTopBgResId(int i) {
        topBgResId = java.lang.Integer.valueOf(i);
    }
}
