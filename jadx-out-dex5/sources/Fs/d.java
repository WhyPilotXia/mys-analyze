package Fs;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class d implements Fs.f {
    public static final int $stable = 8;

    @D60.l
    private java.lang.ref.WeakReference<androidx.lifecycle.K> lifeOwnerReference = new java.lang.ref.WeakReference<>(null);

    @D60.l
    private java.lang.ref.WeakReference<android.content.Context> contextReference = new java.lang.ref.WeakReference<>(null);

    public final void a(android.content.Context context) {
        this.contextReference = new java.lang.ref.WeakReference<>(context);
    }

    public void bindLifeOwner(@D60.l androidx.lifecycle.K k) {
        kotlin.jvm.internal.K.p(k, "lifecycleOwner");
        this.lifeOwnerReference = new java.lang.ref.WeakReference<>(k);
    }

    @D60.m
    public final android.content.Context getContext() {
        return this.contextReference.get();
    }

    @D60.m
    public final androidx.lifecycle.K getLifeOwner() {
        return this.lifeOwnerReference.get();
    }

    @Override // Fs.f
    @D60.m
    public <T extends Fs.l> T getStatus(@D60.l vz.d<T> dVar) {
        kotlin.jvm.internal.K.p(dVar, "statusClass");
        return null;
    }

    public void injectContext(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        a(context);
        if (getLifeOwner() == null && (context instanceof androidx.lifecycle.K)) {
            bindLifeOwner((androidx.lifecycle.K) context);
        }
    }

    public void injectLifeOwner(@D60.l androidx.lifecycle.K k) {
        kotlin.jvm.internal.K.p(k, "lifecycleOwner");
        bindLifeOwner(k);
        if (getContext() == null && (k instanceof android.content.Context)) {
            a((android.content.Context) k);
        }
    }
}
