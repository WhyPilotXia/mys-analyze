package Js;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class d implements androidx.lifecycle.l {

    @D60.m
    public Js.d.a a;

    @D60.m
    public java.lang.ref.WeakReference<androidx.fragment.app.Fragment> b;

    @D60.m
    public Js.i c;

    @D60.m
    public java.lang.String d;

    @D60.l
    public java.lang.String e = "";

    @D60.l
    public final android.os.Handler f = new android.os.Handler(android.os.Looper.getMainLooper());

    public final class a implements android.view.Choreographer.FrameCallback {
        public a() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            Js.i iVar = Js.d.this.c;
            if (iVar != null) {
                iVar.l(j);
            }
            android.view.Choreographer.getInstance().postFrameCallback(this);
        }
    }

    public static final void d(androidx.fragment.app.Fragment fragment, Js.d dVar) {
        kotlin.jvm.internal.K.p(fragment, "$fragment");
        kotlin.jvm.internal.K.p(dVar, "this$0");
        try {
            fragment.getViewLifecycleOwner().getLifecycle().c(dVar);
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
        }
    }

    private final void e() {
        if (this.a == null) {
            this.a = new Js.d.a();
            android.view.Choreographer.getInstance().postFrameCallback(this.a);
        }
    }

    private final void f() {
        Js.d.a aVar = this.a;
        if (aVar != null) {
            android.view.Choreographer.getInstance().removeFrameCallback(aVar);
        }
        this.a = null;
    }

    public final void c(@D60.l final androidx.fragment.app.Fragment fragment, @D60.l java.lang.String str, boolean z, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(fragment, "fragment");
        kotlin.jvm.internal.K.p(str, "pageName");
        kotlin.jvm.internal.K.p(str2, "platform");
        if (Js.f.a.e() && z) {
            this.b = new java.lang.ref.WeakReference<>(fragment);
            this.d = str;
            this.e = str2;
            this.f.post(new java.lang.Runnable() { // from class: Js.c
                @Override // java.lang.Runnable
                public final void run() {
                    Js.d.d(fragment, this);
                }
            });
        }
    }

    public void j(@D60.l androidx.lifecycle.K k) {
        kotlin.jvm.internal.K.p(k, "owner");
        java.lang.String str = this.d;
        if (str == null) {
            str = "";
        }
        this.c = new Js.i(str, this.e);
        e();
    }

    public void r(@D60.l androidx.lifecycle.K k) {
        kotlin.jvm.internal.K.p(k, "owner");
        f();
        Js.i iVar = this.c;
        if (iVar != null) {
            iVar.i();
        }
        Js.i iVar2 = this.c;
        if (iVar2 != null) {
            iVar2.g();
        }
    }

    public void x(@D60.l androidx.lifecycle.K k) {
        androidx.fragment.app.Fragment fragment;
        androidx.lifecycle.K viewLifecycleOwner;
        androidx.lifecycle.z lifecycle;
        kotlin.jvm.internal.K.p(k, "owner");
        java.lang.ref.WeakReference<androidx.fragment.app.Fragment> weakReference = this.b;
        if (weakReference != null && (fragment = weakReference.get()) != null && (viewLifecycleOwner = fragment.getViewLifecycleOwner()) != null && (lifecycle = viewLifecycleOwner.getLifecycle()) != null) {
            lifecycle.g(this);
        }
        f();
        this.f.removeCallbacksAndMessages(null);
        Js.i iVar = this.c;
        if (iVar != null) {
            iVar.g();
        }
        this.c = null;
        this.b = null;
    }
}
