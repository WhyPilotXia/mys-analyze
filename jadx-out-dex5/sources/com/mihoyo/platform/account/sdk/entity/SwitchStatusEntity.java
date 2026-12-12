package com.mihoyo.platform.account.sdk.entity;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class SwitchStatusEntity {

    @com.google.gson.annotations.SerializedName("switch_status_map")
    @D60.m
    private final com.mihoyo.platform.account.sdk.entity.SwitchStatusMap statusMap;

    public SwitchStatusEntity(@D60.m com.mihoyo.platform.account.sdk.entity.SwitchStatusMap switchStatusMap) {
        this.statusMap = switchStatusMap;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.entity.SwitchStatusEntity copy$default(com.mihoyo.platform.account.sdk.entity.SwitchStatusEntity switchStatusEntity, com.mihoyo.platform.account.sdk.entity.SwitchStatusMap switchStatusMap, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            switchStatusMap = switchStatusEntity.statusMap;
        }
        return switchStatusEntity.copy(switchStatusMap);
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.entity.SwitchStatusMap component1() {
        return this.statusMap;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.entity.SwitchStatusEntity copy(@D60.m com.mihoyo.platform.account.sdk.entity.SwitchStatusMap switchStatusMap) {
        return new com.mihoyo.platform.account.sdk.entity.SwitchStatusEntity(switchStatusMap);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof com.mihoyo.platform.account.sdk.entity.SwitchStatusEntity) && kotlin.jvm.internal.K.g(this.statusMap, ((com.mihoyo.platform.account.sdk.entity.SwitchStatusEntity) obj).statusMap);
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.entity.SwitchStatusMap getStatusMap() {
        return this.statusMap;
    }

    public int hashCode() {
        com.mihoyo.platform.account.sdk.entity.SwitchStatusMap switchStatusMap = this.statusMap;
        if (switchStatusMap == null) {
            return 0;
        }
        return switchStatusMap.hashCode();
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.entity.SwitchConfig matchSwitchConfig(@D60.l java.lang.String str) {
        com.mihoyo.platform.account.sdk.entity.EnableConfig passwordResetConfig;
        com.mihoyo.platform.account.sdk.entity.EnableConfig pwdLoginConfig;
        com.mihoyo.platform.account.sdk.entity.EnableConfig smsLoginConfig;
        com.mihoyo.platform.account.sdk.entity.EnableConfig oneKeyLoginConfig;
        com.mihoyo.platform.account.sdk.entity.EnableConfig accountAppealConfig;
        kotlin.jvm.internal.K.p(str, "appVerison");
        com.mihoyo.platform.account.sdk.entity.SwitchStatusMap switchStatusMap = this.statusMap;
        boolean z = (switchStatusMap == null || (accountAppealConfig = switchStatusMap.getAccountAppealConfig()) == null || !accountAppealConfig.isEnable(str)) ? false : true;
        com.mihoyo.platform.account.sdk.entity.SwitchStatusMap switchStatusMap2 = this.statusMap;
        boolean z2 = (switchStatusMap2 == null || (oneKeyLoginConfig = switchStatusMap2.getOneKeyLoginConfig()) == null || !oneKeyLoginConfig.isEnable(str)) ? false : true;
        com.mihoyo.platform.account.sdk.entity.SwitchStatusMap switchStatusMap3 = this.statusMap;
        boolean z3 = (switchStatusMap3 == null || (smsLoginConfig = switchStatusMap3.getSmsLoginConfig()) == null || !smsLoginConfig.isEnable(str)) ? false : true;
        com.mihoyo.platform.account.sdk.entity.SwitchStatusMap switchStatusMap4 = this.statusMap;
        boolean z4 = (switchStatusMap4 == null || (pwdLoginConfig = switchStatusMap4.getPwdLoginConfig()) == null || !pwdLoginConfig.isEnable(str)) ? false : true;
        com.mihoyo.platform.account.sdk.entity.SwitchStatusMap switchStatusMap5 = this.statusMap;
        return new com.mihoyo.platform.account.sdk.entity.SwitchConfig(z, z2, z3, z4, (switchStatusMap5 == null || (passwordResetConfig = switchStatusMap5.getPasswordResetConfig()) == null || !passwordResetConfig.isEnable(str)) ? false : true);
    }

    @D60.l
    public java.lang.String toString() {
        return "SwitchStatusEntity(statusMap=" + this.statusMap + ')';
    }
}
