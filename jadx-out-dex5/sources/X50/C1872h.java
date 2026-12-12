package x50;

/* renamed from: x50.h, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1872h {
    public static int a(long sizeBytes) {
        e(sizeBytes, "Request body size is negative");
        double d = sizeBytes / 1024.0d;
        if (d == 0.0d) {
            return 1;
        }
        if (d > 0.0d && d < 10.0d) {
            return 2;
        }
        if (f(d, 10, 50)) {
            return 3;
        }
        if (f(d, 50, 200)) {
            return 4;
        }
        if (f(d, 200, 500)) {
            return 5;
        }
        if (f(d, 500, 1000)) {
            return 6;
        }
        return f(d, 1000, 5000) ? 7 : 8;
    }

    public static int b(long sizeBytes) {
        e(sizeBytes, "Request header size is negative");
        double d = sizeBytes / 1024.0d;
        if (f(d, 0, 1)) {
            return 1;
        }
        if (f(d, 1, 10)) {
            return 2;
        }
        if (f(d, 10, 25)) {
            return 3;
        }
        if (f(d, 25, 50)) {
            return 4;
        }
        return f(d, 50, 100) ? 5 : 6;
    }

    public static int c(long sizeBytes) {
        e(sizeBytes, "Response body size is negative");
        double d = sizeBytes / 1024.0d;
        if (d == 0.0d) {
            return 1;
        }
        if (d > 0.0d && d < 10.0d) {
            return 2;
        }
        if (f(d, 10, 50)) {
            return 3;
        }
        if (f(d, 50, 200)) {
            return 4;
        }
        if (f(d, 200, 500)) {
            return 5;
        }
        if (f(d, 500, 1000)) {
            return 6;
        }
        return f(d, 1000, 5000) ? 7 : 8;
    }

    public static int d(long sizeBytes) {
        e(sizeBytes, "Response header size is negative");
        double d = sizeBytes / 1024.0d;
        if (f(d, 0, 1)) {
            return 1;
        }
        if (f(d, 1, 10)) {
            return 2;
        }
        if (f(d, 10, 25)) {
            return 3;
        }
        if (f(d, 25, 50)) {
            return 4;
        }
        return f(d, 50, 100) ? 5 : 6;
    }

    public static void e(long sizeBytes, java.lang.String errMessage) {
        if (sizeBytes < 0) {
            throw new java.lang.IllegalArgumentException(errMessage);
        }
    }

    public static boolean f(double value, int lowerBound, int upperBound) {
        return value >= ((double) lowerBound) && value < ((double) upperBound);
    }
}
