package com.mihoyo.platform.account.sdk.network;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class NetworkProgress {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.network.NetworkProgress INSTANCE = new com.mihoyo.platform.account.sdk.network.NetworkProgress();

    @D60.m
    private static com.mihoyo.platform.account.sdk.network.INetworkProgressListener mListener;

    private NetworkProgress() {
    }

    public final void cleanListener() {
        mListener = null;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.network.INetworkProgressListener getListener$passport_sdk_release() {
        return mListener;
    }

    public final void setListener(@D60.m com.mihoyo.platform.account.sdk.network.INetworkProgressListener iNetworkProgressListener) {
        mListener = iNetworkProgressListener;
    }
}
