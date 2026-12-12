package org.chromium.base.version_info;

@Lw.m
@Mw.d("version_info::android")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class VersionConstantsBridge {

    public interface Natives {
        void a(int channel);
    }

    public static void a(int channel) {
        org.chromium.base.version_info.VersionConstantsBridgeJni.get().a(channel);
    }

    @internal.org.jni_zero.CalledByNative
    public static int getChannel() {
        return 0;
    }
}
