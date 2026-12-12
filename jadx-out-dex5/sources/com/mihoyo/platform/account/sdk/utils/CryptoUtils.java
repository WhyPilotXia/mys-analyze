package com.mihoyo.platform.account.sdk.utils;

@kotlin.jvm.internal.r0({"SMAP\nCryptoUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CryptoUtils.kt\ncom/mihoyo/platform/account/sdk/utils/CryptoUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,221:1\n1855#2,2:222\n*S KotlinDebug\n*F\n+ 1 CryptoUtils.kt\ncom/mihoyo/platform/account/sdk/utils/CryptoUtils\n*L\n148#1:222,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class CryptoUtils {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.utils.CryptoUtils INSTANCE = new com.mihoyo.platform.account.sdk.utils.CryptoUtils();

    @D60.l
    private static final java.lang.String MASTER_KEY_URI = "android-keystore://mhy_plat_porte_master_key";

    @D60.l
    private static final java.lang.String PREF_FILE_NAME = "mhy_plat_porte_crypto";

    @D60.l
    private static final java.lang.String TAG = "CryptoUtils";

    @D60.l
    private static final java.lang.String TINK_KEYSET_NAME = "mhy_plat_porte_keyset";
    private static volatile boolean cryptoDowngrade;

    @D60.m
    private static volatile com.google.crypto.tink.Aead mAead;
    private static boolean retried;

    static {
        try {
            com.google.crypto.tink.aead.AeadConfig.register();
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.e(Ky.q.i(e));
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("crypto", (16 & 2) != 0 ? null : "register", -1, Ky.q.i(e), (16 & 16) != 0 ? null : null);
        }
    }

    private CryptoUtils() {
    }

    private final void cleanInvalidData(android.content.Context context) {
        try {
            com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.clear(context, PREF_FILE_NAME);
            if (getDowngradeStatus(context)) {
                return;
            }
            com.mihoyo.platform.account.sdk.db.AccountDao.INSTANCE.cleanUp();
            com.mihoyo.platform.account.sdk.report.db.ReportEventDao.INSTANCE.cleanUp();
            com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.clearSharedPreferences$passport_sdk_release(context);
            com.mihoyo.platform.account.sdk.PorteTokenManager.INSTANCE.clearSharedPreferences$passport_sdk_release(context);
            com.mihoyo.platform.account.sdk.utils.DeviceUtils.INSTANCE.clearSharedPreferences(context);
            com.mihoyo.platform.sdk.devicefp.cn.DeviceUniqueIdentifierCN.INSTANCE.clearSharePreference(context);
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.e(Ky.q.i(e));
        }
    }

    private final boolean getDowngradeStatus(android.content.Context context) {
        return com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.getBoolean(context, com.mihoyo.platform.account.sdk.constant.PorteConst.DOWNGRADE_SP, "crypto_downgrade");
    }

    private final com.google.crypto.tink.KeysetHandle getOrGenerateNewKeyHandle(android.content.Context context) {
        try {
            return new com.google.crypto.tink.integration.android.AndroidKeysetManager.Builder().withSharedPref(context.getApplicationContext(), TINK_KEYSET_NAME, PREF_FILE_NAME).withKeyTemplate(com.google.crypto.tink.KeyTemplates.get("AES256_GCM")).withMasterKeyUri(MASTER_KEY_URI).build().getKeysetHandle();
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.e(Ky.q.i(e));
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils porteH5logUtils = com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE;
            porteH5logUtils.alarm("crypto", (16 & 2) != 0 ? null : "generate_key_set", -1, Ky.q.i(e), (16 & 16) != 0 ? null : null);
            if (retried) {
                return null;
            }
            retried = true;
            cleanInvalidData(context);
            porteH5logUtils.alarm("crypto", (16 & 2) != 0 ? null : "generate_key_set", -1, "reset shared preferences and retry!", (16 & 16) != 0 ? null : null);
            return getOrGenerateNewKeyHandle(context);
        }
    }

    private final void parseCryptoBoxConfig(android.content.Context context) {
        com.mihoyo.platform.account.sdk.config.PorteBoxConfig porteBoxConfigObtain = com.mihoyo.platform.account.sdk.config.PorteBoxConfigManager.INSTANCE.obtain();
        com.mihoyo.platform.account.sdk.config.CryptoConfig cryptoConfig = porteBoxConfigObtain != null ? porteBoxConfigObtain.getCryptoConfig() : null;
        android.util.Log.i(TAG, "crypto config: " + cryptoConfig);
        if (cryptoConfig != null && cryptoConfig.getDowngrade()) {
            com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
            java.lang.String deviceModel = porteInfo.getDeviceModel();
            try {
                java.lang.Integer numP1 = JA.J.p1((java.lang.String) JA.P.n5(porteInfo.getDeviceOs(), new char[]{'.'}, false, 0, 6, (java.lang.Object) null).get(0));
                if (numP1 != null) {
                    int iIntValue = numP1.intValue();
                    cryptoDowngrade = true;
                    if (cryptoConfig.getDisabledVersionsBelow() <= 0 || iIntValue > cryptoConfig.getDisabledVersionsBelow()) {
                        java.util.List<java.lang.String> disabledDeviceModels = cryptoConfig.getDisabledDeviceModels();
                        if (disabledDeviceModels != null) {
                            java.util.Iterator<T> it = disabledDeviceModels.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                } else if (JA.P.l3(deviceModel, (java.lang.String) it.next(), true)) {
                                    cryptoDowngrade = false;
                                    break;
                                }
                            }
                        }
                    } else {
                        cryptoDowngrade = false;
                    }
                }
            } catch (java.lang.Exception unused) {
            }
        }
        saveDowngradeStatus(context, cryptoDowngrade);
    }

    private final void saveDowngradeStatus(android.content.Context context, boolean z) {
        com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.saveBoolean(context, com.mihoyo.platform.account.sdk.constant.PorteConst.DOWNGRADE_SP, "crypto_downgrade", z);
    }

    @D60.m
    public final java.lang.String decrypt(@D60.l java.lang.String str) throws java.security.GeneralSecurityException {
        kotlin.jvm.internal.K.p(str, "strBase64");
        if (str.length() == 0) {
            return null;
        }
        if (cryptoDowngrade) {
            java.lang.String strAESDecrypt = com.combosdk.support.base.utils.CryptoUtils.AESDecrypt(str);
            if (strAESDecrypt == null || strAESDecrypt.length() == 0) {
                throw new java.security.GeneralSecurityException("native decrypt err");
            }
            return strAESDecrypt;
        }
        try {
            java.nio.charset.Charset charset = JA.g.b;
            byte[] bytes = str.getBytes(charset);
            kotlin.jvm.internal.K.o(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bArrDecode = android.util.Base64.decode(bytes, 2);
            com.google.crypto.tink.Aead aead = mAead;
            byte[] bArrDecrypt = aead != null ? aead.decrypt(bArrDecode, (byte[]) null) : null;
            if (bArrDecrypt == null) {
                return null;
            }
            return new java.lang.String(bArrDecrypt, charset);
        } catch (java.lang.Exception e) {
            throw new java.security.GeneralSecurityException("decrypt err: " + e);
        }
    }

    @D60.m
    public final java.lang.String encrypt(@D60.l java.lang.String str) throws java.security.GeneralSecurityException {
        byte[] bArrEncrypt;
        kotlin.jvm.internal.K.p(str, "plaintext");
        if (str.length() == 0) {
            return null;
        }
        if (cryptoDowngrade) {
            java.lang.String strAESEncrypt = com.combosdk.support.base.utils.CryptoUtils.AESEncrypt(str);
            if (strAESEncrypt == null || strAESEncrypt.length() == 0) {
                throw new java.security.GeneralSecurityException("native encrypt err");
            }
            return strAESEncrypt;
        }
        try {
            com.google.crypto.tink.Aead aead = mAead;
            if (aead != null) {
                byte[] bytes = str.getBytes(JA.g.b);
                kotlin.jvm.internal.K.o(bytes, "this as java.lang.String).getBytes(charset)");
                bArrEncrypt = aead.encrypt(bytes, (byte[]) null);
            } else {
                bArrEncrypt = null;
            }
            if (bArrEncrypt == null) {
                return null;
            }
            return android.util.Base64.encodeToString(bArrEncrypt, 2);
        } catch (java.lang.Exception e) {
            throw new java.security.GeneralSecurityException("encrypt err: " + e);
        }
    }

    public final void initKeyset(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        retried = false;
        cryptoDowngrade = false;
        try {
            com.google.crypto.tink.KeysetHandle orGenerateNewKeyHandle = getOrGenerateNewKeyHandle(context);
            mAead = orGenerateNewKeyHandle != null ? (com.google.crypto.tink.Aead) orGenerateNewKeyHandle.getPrimitive(com.google.crypto.tink.Aead.class) : null;
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.e(Ky.q.i(e));
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("crypto", (16 & 2) != 0 ? null : "init_key_set", -1, java.lang.String.valueOf(e.getMessage()), (16 & 16) != 0 ? null : null);
        }
        if (mAead == null) {
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils porteH5logUtils = com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE;
            porteH5logUtils.alarm("crypto", (16 & 2) != 0 ? null : "init_key_set", -1, "aead is null", (16 & 16) != 0 ? null : null);
            parseCryptoBoxConfig(context);
            if (cryptoDowngrade) {
                porteH5logUtils.alarm("crypto", "init_key_set", -1, "crypto downgrade", Ny.n0.k(Ky.r0.a("mft_name", com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getDeviceManufacturer())));
            }
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("aead: ");
        sb.append(mAead != null);
        sb.append(", downgrade: ");
        sb.append(cryptoDowngrade);
        android.util.Log.i(TAG, sb.toString());
    }
}
