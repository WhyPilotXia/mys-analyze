package Yr;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface A {

    public static final class a {
        public static /* synthetic */ void a(Yr.A a, java.lang.String str, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onUploadError");
            }
            if ((i & 1) != 0) {
                str = "";
            }
            a.d(str);
        }
    }

    void a();

    void b(@D60.l java.lang.String str);

    void d(@D60.l java.lang.String str);

    void e();

    void f(int i, float f);

    @D60.m
    androidx.fragment.app.FragmentActivity fetchActivity();
}
