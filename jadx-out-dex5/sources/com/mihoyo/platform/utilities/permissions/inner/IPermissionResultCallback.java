package com.mihoyo.platform.utilities.permissions.inner;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface IPermissionResultCallback {
    void onPermissionDenied();

    void onPermissionGranted();

    void onPermissionRejectRequest();
}
