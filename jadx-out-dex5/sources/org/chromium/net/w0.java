package org.chromium.net;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class w0 {
    public static final java.lang.reflect.Method a;
    public static final java.lang.reflect.Method b;

    static {
        try {
            a = android.net.TrafficStats.class.getMethod("setThreadStatsUid", java.lang.Integer.TYPE);
            b = android.net.TrafficStats.class.getMethod("clearThreadStatsUid", null);
        } catch (java.lang.NoSuchMethodException | java.lang.SecurityException e) {
            throw new java.lang.RuntimeException("Unable to get TrafficStats methods", e);
        }
    }

    public static void a() throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        try {
            b.invoke(null, null);
        } catch (java.lang.IllegalAccessException e) {
            throw new java.lang.RuntimeException("TrafficStats.clearThreadStatsUid failed", e);
        } catch (java.lang.reflect.InvocationTargetException e2) {
            throw new java.lang.RuntimeException("TrafficStats.clearThreadStatsUid failed", e2);
        }
    }

    public static void b(int uid) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        try {
            a.invoke(null, java.lang.Integer.valueOf(uid));
        } catch (java.lang.IllegalAccessException e) {
            throw new java.lang.RuntimeException("TrafficStats.setThreadStatsUid failed", e);
        } catch (java.lang.reflect.InvocationTargetException e2) {
            throw new java.lang.RuntimeException("TrafficStats.setThreadStatsUid failed", e2);
        }
    }
}
