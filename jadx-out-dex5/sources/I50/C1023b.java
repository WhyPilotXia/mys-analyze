package i50;

@Lw.m
/* renamed from: i50.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1023b {
    public final int a;
    public final long b;
    public final int c;

    public C1023b(int min, long max, int count) {
        this.a = min;
        this.b = max;
        this.c = count;
    }

    public boolean a(int value) {
        return value >= this.a && ((long) value) < this.b;
    }
}
