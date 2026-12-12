package org.chromium.net;

@Lw.m
@Mw.d("net::android::traffic_stats")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class AndroidTrafficStats {
    @internal.org.jni_zero.CalledByNative
    public static long getCurrentUidRxBytes() {
        long uidRxBytes = android.net.TrafficStats.getUidRxBytes(android.os.Process.myUid());
        if (uidRxBytes != -1) {
            return uidRxBytes;
        }
        return 0L;
    }

    @internal.org.jni_zero.CalledByNative
    public static long getCurrentUidTxBytes() {
        long uidTxBytes = android.net.TrafficStats.getUidTxBytes(android.os.Process.myUid());
        if (uidTxBytes != -1) {
            return uidTxBytes;
        }
        return 0L;
    }

    @internal.org.jni_zero.CalledByNative
    public static long getTotalRxBytes() {
        long totalRxBytes = android.net.TrafficStats.getTotalRxBytes();
        if (totalRxBytes != -1) {
            return totalRxBytes;
        }
        return 0L;
    }

    @internal.org.jni_zero.CalledByNative
    public static long getTotalTxBytes() {
        long totalTxBytes = android.net.TrafficStats.getTotalTxBytes();
        if (totalTxBytes != -1) {
            return totalTxBytes;
        }
        return 0L;
    }
}
