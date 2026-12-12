package org.chromium.base.memory;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class MemoryInfoBridge {
    @internal.org.jni_zero.CalledByNative
    public static android.os.Debug.MemoryInfo getActivityManagerMemoryInfoForSelf() {
        try {
            android.os.Debug.MemoryInfo[] processMemoryInfo = ((android.app.ActivityManager) f50.C0869I.f().getSystemService("activity")).getProcessMemoryInfo(new int[]{android.os.Process.myPid()});
            if (processMemoryInfo == null) {
                return null;
            }
            return processMemoryInfo[0];
        } catch (java.lang.SecurityException unused) {
            return null;
        }
    }
}
