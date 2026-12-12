package com.mihoyo.platform.sdk.devicefp;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface IDeviceUniqueIdentifier {
    void generateWithConfig(@D60.l com.mihoyo.platform.sdk.devicefp.Config config);

    void init(@D60.l android.content.Context context);

    @D60.l
    java.lang.String obtain();

    void registerFingerprintChangeListener(@D60.l com.mihoyo.platform.sdk.devicefp.IFingerprintChangedListener iFingerprintChangedListener);

    void setLogger(@D60.m com.mihoyo.platform.sdk.devicefp.IDeviceFingerLogger iDeviceFingerLogger);

    void unregisterFingerprintChangeListener(@D60.m com.mihoyo.platform.sdk.devicefp.IFingerprintChangedListener iFingerprintChangedListener);
}
