package com.mihoyo.platform.sdk.devicefp;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class EventReport {

    @D60.l
    public static final com.mihoyo.platform.sdk.devicefp.EventReport INSTANCE = new com.mihoyo.platform.sdk.devicefp.EventReport();

    @D60.m
    private static com.mihoyo.platform.sdk.devicefp.IDeviceFingerLogger eventLogger;

    private EventReport() {
    }

    @D60.m
    public final com.mihoyo.platform.sdk.devicefp.IDeviceFingerLogger getLogger() {
        return eventLogger;
    }

    public final void setLogger(@D60.m com.mihoyo.platform.sdk.devicefp.IDeviceFingerLogger iDeviceFingerLogger) {
        eventLogger = iDeviceFingerLogger;
    }
}
