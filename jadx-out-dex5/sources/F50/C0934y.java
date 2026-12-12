package f50;

@Lw.m
/* renamed from: f50.y, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0934y {
    public static final org.chromium.base.Callback a = new org.chromium.base.Callback() { // from class: f50.w
        @Override // org.chromium.base.Callback
        /* renamed from: onResult */
        public final void d(java.lang.Object obj) {
            f50.C0934y.e(obj);
        }
    };
    public static final java.lang.Runnable b = new java.lang.Runnable() { // from class: f50.x
        @Override // java.lang.Runnable
        public final void run() {
            f50.C0934y.f();
        }
    };

    public static <T> org.chromium.base.Callback<T> c() {
        return a;
    }

    public static java.lang.Runnable d() {
        return b;
    }

    public static /* synthetic */ void e(java.lang.Object obj) {
    }

    public static /* synthetic */ void f() {
    }
}
