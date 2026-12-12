package com.mihoyo.platform.account.miyosummer.config;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class OneKeyConfig {

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.config.OneKeyConfig INSTANCE = new com.mihoyo.platform.account.miyosummer.config.OneKeyConfig();
    private static boolean isSpecialDevice;
    private static int specialDeviceTimeout;

    static {
        specialDeviceTimeout = 4;
        com.mihoyo.platform.account.sdk.config.ManufacturerCheckResult manufacturerCheckResultCheckManufacturer = com.mihoyo.platform.account.sdk.config.PorteBoxConfigManager.INSTANCE.checkManufacturer();
        if (manufacturerCheckResultCheckManufacturer != null && manufacturerCheckResultCheckManufacturer.getInBlackList()) {
            isSpecialDevice = true;
            specialDeviceTimeout = manufacturerCheckResultCheckManufacturer.getTimeout();
        }
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("onekey", "check_black_list", Ny.o0.M(new Ky.V[]{Ky.r0.a("stage", com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, java.lang.Boolean.valueOf(isSpecialDevice))}));
    }

    private OneKeyConfig() {
    }

    public final int getPhoneTimeout() {
        if (isSpecialDevice) {
            return specialDeviceTimeout;
        }
        return 4;
    }

    public final boolean isSpecialDevice() {
        return isSpecialDevice;
    }
}
