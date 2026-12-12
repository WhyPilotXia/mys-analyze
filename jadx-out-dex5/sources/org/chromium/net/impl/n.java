package org.chromium.net.impl;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class n {
    public static long a(java.util.Collection<java.util.Map.Entry<java.lang.String, java.lang.String>> headers) {
        long length = 0;
        if (headers == null) {
            return 0L;
        }
        for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : headers) {
            if (entry.getKey() != null) {
                length += r3.length();
            }
            if (entry.getValue() != null) {
                length += entry.getValue().length();
            }
        }
        return length;
    }

    public static long b(java.util.Map<java.lang.String, java.util.List<java.lang.String>> headers) {
        long length = 0;
        if (headers == null) {
            return 0L;
        }
        for (java.util.Map.Entry<java.lang.String, java.util.List<java.lang.String>> entry : headers.entrySet()) {
            if (entry.getKey() != null) {
                length += r3.length();
            }
            if (entry.getValue() != null) {
                while (entry.getValue().iterator().hasNext()) {
                    length += r2.next().length();
                }
            }
        }
        return length;
    }

    public static long c(java.lang.String[] headers) {
        long length = 0;
        if (headers == null) {
            return 0L;
        }
        for (java.lang.String str : headers) {
            if (str != null) {
                length += r4.length();
            }
        }
        return length;
    }

    public static org.chromium.net.impl.k.e.b d(int finishedReason) {
        if (finishedReason == 0) {
            return org.chromium.net.impl.k.e.b.SUCCEEDED;
        }
        if (finishedReason == 1) {
            return org.chromium.net.impl.k.e.b.ERROR;
        }
        if (finishedReason == 2) {
            return org.chromium.net.impl.k.e.b.CANCELLED;
        }
        throw new java.lang.IllegalArgumentException("Invalid finished reason while producing request terminal state: " + finishedReason);
    }
}
