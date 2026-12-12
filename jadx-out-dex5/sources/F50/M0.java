package f50;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class M0<T> implements org.chromium.base.Callback<T> {
    public static final /* synthetic */ boolean c = false;
    public final g50.C0971c a = g50.C0971c.c(this);
    public org.chromium.base.Callback<T> b;

    public M0(org.chromium.base.Callback<T> callback) {
        this.b = callback;
    }

    @Override // org.chromium.base.Callback
    /* renamed from: onResult */
    public void d(T result) {
        this.b.d(result);
        g50.C0971c.e(this.a);
        this.b = null;
    }
}
