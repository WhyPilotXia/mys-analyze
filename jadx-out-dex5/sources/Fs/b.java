package Fs;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b extends androidx.lifecycle.b {
    public static final int $stable = 8;

    @D60.l
    private java.lang.ref.WeakReference<androidx.lifecycle.K> lifeOwnerReference;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@D60.l android.app.Application application) {
        super(application);
        kotlin.jvm.internal.K.p(application, "application");
        this.lifeOwnerReference = new java.lang.ref.WeakReference<>(null);
    }

    @D60.m
    public final androidx.lifecycle.K getLifeOwner() {
        return this.lifeOwnerReference.get();
    }

    public final void injectLifeOwner(@D60.l androidx.lifecycle.K k) {
        kotlin.jvm.internal.K.p(k, "lifecycleOwner");
        this.lifeOwnerReference = new java.lang.ref.WeakReference<>(k);
    }
}
