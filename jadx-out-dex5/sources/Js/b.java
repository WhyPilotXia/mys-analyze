package Js;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class b implements androidx.lifecycle.l {

    @D60.m
    public Js.b.a a;

    @D60.m
    public java.lang.ref.WeakReference<androidx.appcompat.app.AppCompatActivity> b;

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
            Js.i iVar = Js.b.this.c;
            if (iVar != null) {
                iVar.l(j);
            }
            android.view.Choreographer.getInstance().postFrameCallback(this);
        }
    }

    public static final void d(androidx.appcompat.app.AppCompatActivity appCompatActivity, Js.b bVar) {
        kotlin.jvm.internal.K.p(appCompatActivity, "$activity");
        kotlin.jvm.internal.K.p(bVar, "this$0");
        try {
            appCompatActivity.getLifecycle().c(bVar);
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
        }
    }

    public final void c(@D60.l final androidx.appcompat.app.AppCompatActivity appCompatActivity, @D60.l java.lang.String str, boolean z, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(appCompatActivity, "activity");
        kotlin.jvm.internal.K.p(str, "pageName");
        kotlin.jvm.internal.K.p(str2, "platform");
        if (Js.f.a.e() && z) {
            this.b = new java.lang.ref.WeakReference<>(appCompatActivity);
            this.d = str;
            this.e = str2;
            this.f.post(new java.lang.Runnable() { // from class: Js.a
                @Override // java.lang.Runnable
                public final void run() {
                    Js.b.d(appCompatActivity, this);
                }
            });
        }
    }

    public final void e() {
        if (this.a == null) {
            this.a = new Js.b.a();
            android.view.Choreographer.getInstance().postFrameCallback(this.a);
        }
    }

    public final void f() {
        Js.b.a aVar = this.a;
        if (aVar != null) {
            android.view.Choreographer.getInstance().removeFrameCallback(aVar);
        }
        this.a = null;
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
        androidx.lifecycle.z lifecycle;
        kotlin.jvm.internal.K.p(k, "owner");
        androidx.appcompat.app.AppCompatActivity appCompatActivity = k instanceof androidx.appcompat.app.AppCompatActivity ? (androidx.appcompat.app.AppCompatActivity) k : null;
        if (appCompatActivity != null && (lifecycle = appCompatActivity.getLifecycle()) != null) {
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
