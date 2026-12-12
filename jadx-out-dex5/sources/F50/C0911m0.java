package f50;

@Lw.m
/* renamed from: f50.m0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0911m0 {
    public static final float a = 0.001f;

    public static boolean a(float f1, float f2) {
        return java.lang.Math.abs(f1 - f2) < 0.001f;
    }

    public static float b(float value, float a2, float b) {
        float f = a2 > b ? b : a2;
        if (a2 <= b) {
            a2 = b;
        }
        return value < f ? f : value > a2 ? a2 : value;
    }

    public static int c(int value, int a2, int b) {
        int i = a2 > b ? b : a2;
        if (a2 <= b) {
            a2 = b;
        }
        return value < i ? i : value > a2 ? a2 : value;
    }

    public static long d(long value, long a2, long b) {
        long j = a2 > b ? b : a2;
        if (a2 <= b) {
            a2 = b;
        }
        return value < j ? j : value > a2 ? a2 : value;
    }

    public static float e(float distanceX, float distanceY) {
        return (float) java.lang.Math.sqrt((distanceX * distanceX) + (distanceY * distanceY));
    }

    public static float f(float x1, float y1, float x2, float y2) {
        float f = x2 - x1;
        float f2 = y2 - y1;
        return (float) java.lang.Math.sqrt((f * f) + (f2 * f2));
    }

    public static float g(float value, boolean flipSign) {
        return flipSign ? -value : value;
    }

    public static int h(int value, boolean flipSign) {
        return flipSign ? -value : value;
    }

    public static float i(float value, float target, float speed) {
        return value + ((target - value) * speed);
    }

    public static float j(float value, float fromStart, float fromStop, float toStart, float toStop) {
        return toStart + ((toStop - toStart) * ((value - fromStart) / (fromStop - fromStart)));
    }

    public static int k(int a2, int b) {
        int i = a2 % b;
        return i >= 0 ? i : i + b;
    }

    public static double l(double value) {
        return java.lang.Math.round(value * 100.0d) / 100.0d;
    }

    public static float m(float t) {
        return t * t * (3.0f - (t * 2.0f));
    }
}
