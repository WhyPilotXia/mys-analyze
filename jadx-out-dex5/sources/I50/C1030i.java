package i50;

@Lw.m
/* renamed from: i50.i, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1030i implements java.lang.AutoCloseable {
    public static final int a = 127;

    public C1030i(java.lang.String name) {
        if (name.length() > 127) {
            name = name.substring(0, 124) + "...";
        }
        android.os.Trace.beginSection(name);
    }

    public static i50.C1030i a(java.lang.String name) {
        return new i50.C1030i(name);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        android.os.Trace.endSection();
    }
}
