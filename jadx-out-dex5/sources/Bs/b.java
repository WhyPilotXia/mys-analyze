package Bs;

@x0.v(parameters = 1)
@kotlin.jvm.internal.r0({"SMAP\nLifeClean.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifeClean.kt\ncom/mihoyo/lifeclean/LifeClean\n+ 2 LifeClean.kt\ncom/mihoyo/lifeclean/LifeClean$PresenterFactory\n*L\n1#1,219:1\n172#2,3:220\n180#2,3:223\n189#2,4:226\n200#2,4:230\n*S KotlinDebug\n*F\n+ 1 LifeClean.kt\ncom/mihoyo/lifeclean/LifeClean\n*L\n47#1:220,3\n58#1:223,3\n70#1:226,4\n83#1:230,4\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class b {

    @D60.l
    public static final Bs.b a = new Bs.b();
    public static final int b = 0;

    @x0.v(parameters = 0)
    public static final class a {
        public static final int b = 8;

        @D60.l
        public final androidx.appcompat.app.AppCompatActivity a;

        /* renamed from: Bs.b$a$a, reason: collision with other inner class name */
        public static final class ViewOnAttachStateChangeListenerC0008a implements android.view.View.OnAttachStateChangeListener {

            /* JADX INFO: Incorrect field signature: TT; */
            public final /* synthetic */ Fs.c b;

            /* JADX WARN: Incorrect types in method signature: (LBs/b$a;TT;)V */
            public ViewOnAttachStateChangeListenerC0008a(Fs.c cVar) {
                this.b = cVar;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(android.view.View view) {
                kotlin.jvm.internal.K.p(view, f50.C0914o.u);
                androidx.lifecycle.z lifecycle = Bs.b.a.this.b().getLifecycle();
                Fs.c cVar = this.b;
                kotlin.jvm.internal.K.n(cVar, "null cannot be cast to non-null type com.mihoyo.lifeclean.core.LifePage");
                lifecycle.c(cVar);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(android.view.View view) {
                kotlin.jvm.internal.K.p(view, f50.C0914o.u);
                androidx.lifecycle.z lifecycle = Bs.b.a.this.b().getLifecycle();
                Fs.c cVar = this.b;
                kotlin.jvm.internal.K.n(cVar, "null cannot be cast to non-null type com.mihoyo.lifeclean.core.LifePage");
                lifecycle.g(cVar);
            }
        }

        public a(@D60.l androidx.appcompat.app.AppCompatActivity appCompatActivity) {
            kotlin.jvm.internal.K.p(appCompatActivity, "activity");
            this.a = appCompatActivity;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final <T extends Fs.c> T a(@D60.l java.lang.Class<T> cls) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
            kotlin.jvm.internal.K.p(cls, "pageClass");
            if (!Fs.c.class.isAssignableFrom(cls)) {
                throw new java.lang.IllegalArgumentException("Page Must Is Child of LifePage");
            }
            T tNewInstance = cls.getConstructor(androidx.appcompat.app.AppCompatActivity.class).newInstance(this.a);
            androidx.lifecycle.z lifecycle = this.a.getLifecycle();
            kotlin.jvm.internal.K.n(tNewInstance, "null cannot be cast to non-null type com.mihoyo.lifeclean.core.LifePage");
            lifecycle.c(tNewInstance);
            if (tNewInstance instanceof android.view.View) {
                ((android.view.View) tNewInstance).addOnAttachStateChangeListener(new Bs.b.a.ViewOnAttachStateChangeListenerC0008a(tNewInstance));
            }
            return tNewInstance;
        }

        @D60.l
        public final androidx.appcompat.app.AppCompatActivity b() {
            return this.a;
        }
    }

    @x0.v(parameters = 0)
    /* renamed from: Bs.b$b, reason: collision with other inner class name */
    public static final class C0009b {

        @D60.l
        public static final Bs.b.C0009b.a c = new Bs.b.C0009b.a(null);
        public static final int d = 8;

        @D60.m
        public final android.content.Context a;

        @D60.m
        public final androidx.lifecycle.K b;

        /* renamed from: Bs.b$b$a */
        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @D60.l
            public final Bs.b.C0009b a(@D60.l androidx.appcompat.app.AppCompatActivity appCompatActivity) {
                kotlin.jvm.internal.K.p(appCompatActivity, "activity");
                return new Bs.b.C0009b(appCompatActivity, appCompatActivity, null);
            }

            @D60.l
            public final Bs.b.C0009b b(@D60.l androidx.fragment.app.Fragment fragment) {
                kotlin.jvm.internal.K.p(fragment, "fragment");
                return new Bs.b.C0009b(fragment.getContext(), fragment, null);
            }

            public a() {
            }
        }

        public /* synthetic */ C0009b(android.content.Context context, androidx.lifecycle.K k, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(context, k);
        }

        public final /* synthetic */ <T extends Fs.d> T a() throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
            kotlin.jvm.internal.K.y(4, "T");
            java.lang.Object objNewInstance = Fs.d.class.getConstructor(null).newInstance(null);
            T t = (T) objNewInstance;
            kotlin.jvm.internal.K.m(t);
            e(t);
            kotlin.jvm.internal.K.o(objNewInstance, "apply(...)");
            return t;
        }

        public final /* synthetic */ <T extends Fs.d, P> T b(P p) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
            kotlin.jvm.internal.K.p(p, "param");
            kotlin.jvm.internal.K.y(4, "T");
            kotlin.jvm.internal.K.y(4, "P");
            java.lang.Object objNewInstance = Fs.d.class.getConstructor(java.lang.Object.class).newInstance(p);
            T t = (T) objNewInstance;
            kotlin.jvm.internal.K.m(t);
            e(t);
            kotlin.jvm.internal.K.o(objNewInstance, "apply(...)");
            return t;
        }

        public final /* synthetic */ <T extends Fs.d, P1, P2> T c(P1 p1, P2 p2) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
            kotlin.jvm.internal.K.p(p1, "param1");
            kotlin.jvm.internal.K.p(p2, "param2");
            kotlin.jvm.internal.K.y(4, "T");
            kotlin.jvm.internal.K.y(4, "P1");
            kotlin.jvm.internal.K.y(4, "P2");
            java.lang.Object objNewInstance = Fs.d.class.getConstructor(java.lang.Object.class, java.lang.Object.class).newInstance(p1, p2);
            T t = (T) objNewInstance;
            kotlin.jvm.internal.K.m(t);
            e(t);
            kotlin.jvm.internal.K.o(objNewInstance, "apply(...)");
            return t;
        }

        public final /* synthetic */ <T extends Fs.d, P1, P2, P3> T d(P1 p1, P2 p2, P3 p3) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
            kotlin.jvm.internal.K.p(p1, "param1");
            kotlin.jvm.internal.K.p(p2, "param2");
            kotlin.jvm.internal.K.p(p3, "param3");
            kotlin.jvm.internal.K.y(4, "T");
            kotlin.jvm.internal.K.y(4, "P1");
            kotlin.jvm.internal.K.y(4, "P2");
            kotlin.jvm.internal.K.y(4, "P3");
            java.lang.Object objNewInstance = Fs.d.class.getConstructor(java.lang.Object.class, java.lang.Object.class, java.lang.Object.class).newInstance(p1, p2, p3);
            T t = (T) objNewInstance;
            kotlin.jvm.internal.K.m(t);
            e(t);
            kotlin.jvm.internal.K.o(objNewInstance, "apply(...)");
            return t;
        }

        public final void e(@D60.l java.lang.Object obj) {
            kotlin.jvm.internal.K.p(obj, q20.C1439c.b);
            if (obj instanceof Fs.d) {
                android.content.Context context = this.a;
                if (context != null) {
                    ((Fs.d) obj).injectContext(context);
                }
                androidx.lifecycle.K k = this.b;
                if (k != null) {
                    ((Fs.d) obj).injectLifeOwner(k);
                }
            }
        }

        public C0009b(android.content.Context context, androidx.lifecycle.K k) {
            this.a = context;
            this.b = k;
        }
    }

    @x0.v(parameters = 0)
    public static final class c implements androidx.lifecycle.z0.c {
        public static final int c = 8;

        @D60.l
        public final androidx.appcompat.app.AppCompatActivity b;

        public c(@D60.l androidx.appcompat.app.AppCompatActivity appCompatActivity) {
            kotlin.jvm.internal.K.p(appCompatActivity, "activity");
            this.b = appCompatActivity;
        }

        @D60.l
        public <T extends androidx.lifecycle.w0> T d(@D60.l java.lang.Class<T> cls) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
            kotlin.jvm.internal.K.p(cls, "modelClass");
            if (Fs.b.class.isAssignableFrom(cls)) {
                Fs.b bVar = (androidx.lifecycle.w0) cls.getConstructor(android.app.Application.class).newInstance(this.b.getApplication());
                kotlin.jvm.internal.K.n(bVar, "null cannot be cast to non-null type com.mihoyo.lifeclean.core.LifeAndroidViewModel");
                bVar.injectLifeOwner(this.b);
                return bVar;
            }
            if (!Fs.e.class.isAssignableFrom(cls)) {
                throw new java.lang.IllegalArgumentException("View Model Must Is Child of LifeAndroidViewModel");
            }
            T tNewInstance = cls.getConstructor(null).newInstance(null);
            kotlin.jvm.internal.K.n(tNewInstance, "null cannot be cast to non-null type com.mihoyo.lifeclean.core.LifeViewModel");
            ((Fs.e) tNewInstance).h(this.b);
            return tNewInstance;
        }

        @D60.l
        public final androidx.appcompat.app.AppCompatActivity e() {
            return this.b;
        }
    }

    @D60.l
    public final Bs.b.C0009b a(@D60.l androidx.appcompat.app.AppCompatActivity appCompatActivity) {
        kotlin.jvm.internal.K.p(appCompatActivity, "activity");
        return Bs.b.C0009b.c.a(appCompatActivity);
    }

    @D60.l
    public final Bs.b.C0009b b(@D60.l androidx.fragment.app.Fragment fragment) {
        kotlin.jvm.internal.K.p(fragment, "fragment");
        return Bs.b.C0009b.c.b(fragment);
    }

    public final /* synthetic */ <T extends androidx.lifecycle.w0> T c(androidx.appcompat.app.AppCompatActivity appCompatActivity) {
        kotlin.jvm.internal.K.p(appCompatActivity, "activity");
        androidx.lifecycle.z0 z0Var = new androidx.lifecycle.z0(appCompatActivity, new Bs.b.c(appCompatActivity));
        kotlin.jvm.internal.K.y(4, "T");
        return (T) z0Var.c(androidx.lifecycle.w0.class);
    }

    public final /* synthetic */ <T extends Fs.c> T d(androidx.appcompat.app.AppCompatActivity appCompatActivity) {
        kotlin.jvm.internal.K.p(appCompatActivity, "activity");
        Bs.b.a aVar = new Bs.b.a(appCompatActivity);
        kotlin.jvm.internal.K.y(4, "T");
        return (T) aVar.a(Fs.c.class);
    }

    public final /* synthetic */ <T extends Fs.d> T e(androidx.appcompat.app.AppCompatActivity appCompatActivity) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        kotlin.jvm.internal.K.p(appCompatActivity, "activity");
        Bs.b.C0009b c0009bA = a(appCompatActivity);
        kotlin.jvm.internal.K.y(4, "T");
        java.lang.Object objNewInstance = Fs.d.class.getConstructor(null).newInstance(null);
        T t = (T) objNewInstance;
        kotlin.jvm.internal.K.m(t);
        c0009bA.e(t);
        kotlin.jvm.internal.K.o(objNewInstance, "apply(...)");
        return t;
    }

    public final /* synthetic */ <T extends Fs.d, P> T f(androidx.appcompat.app.AppCompatActivity appCompatActivity, P p) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        kotlin.jvm.internal.K.p(appCompatActivity, "activity");
        kotlin.jvm.internal.K.p(p, "params1");
        Bs.b.C0009b c0009bA = a(appCompatActivity);
        kotlin.jvm.internal.K.y(4, "T");
        kotlin.jvm.internal.K.y(4, "P");
        java.lang.Object objNewInstance = Fs.d.class.getConstructor(java.lang.Object.class).newInstance(p);
        T t = (T) objNewInstance;
        kotlin.jvm.internal.K.m(t);
        c0009bA.e(t);
        kotlin.jvm.internal.K.o(objNewInstance, "apply(...)");
        return t;
    }

    public final /* synthetic */ <T extends Fs.d, P1, P2> T g(androidx.appcompat.app.AppCompatActivity appCompatActivity, P1 p1, P2 p2) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        kotlin.jvm.internal.K.p(appCompatActivity, "activity");
        kotlin.jvm.internal.K.p(p1, "params1");
        kotlin.jvm.internal.K.p(p2, "params2");
        Bs.b.C0009b c0009bA = a(appCompatActivity);
        kotlin.jvm.internal.K.y(4, "T");
        kotlin.jvm.internal.K.y(4, "P1");
        kotlin.jvm.internal.K.y(4, "P2");
        java.lang.Object objNewInstance = Fs.d.class.getConstructor(java.lang.Object.class, java.lang.Object.class).newInstance(p1, p2);
        T t = (T) objNewInstance;
        kotlin.jvm.internal.K.m(t);
        c0009bA.e(t);
        kotlin.jvm.internal.K.o(objNewInstance, "apply(...)");
        return t;
    }

    public final /* synthetic */ <T extends Fs.d, P1, P2, P3> T h(androidx.appcompat.app.AppCompatActivity appCompatActivity, P1 p1, P2 p2, P3 p3) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        kotlin.jvm.internal.K.p(appCompatActivity, "activity");
        kotlin.jvm.internal.K.p(p1, "params1");
        kotlin.jvm.internal.K.p(p2, "params2");
        kotlin.jvm.internal.K.p(p3, "params3");
        Bs.b.C0009b c0009bA = a(appCompatActivity);
        kotlin.jvm.internal.K.y(4, "T");
        kotlin.jvm.internal.K.y(4, "P1");
        kotlin.jvm.internal.K.y(4, "P2");
        kotlin.jvm.internal.K.y(4, "P3");
        java.lang.Object objNewInstance = Fs.d.class.getConstructor(java.lang.Object.class, java.lang.Object.class, java.lang.Object.class).newInstance(p1, p2, p3);
        T t = (T) objNewInstance;
        kotlin.jvm.internal.K.m(t);
        c0009bA.e(t);
        kotlin.jvm.internal.K.o(objNewInstance, "apply(...)");
        return t;
    }

    public final /* synthetic */ <T extends androidx.lifecycle.w0> T i(androidx.appcompat.app.AppCompatActivity appCompatActivity) {
        kotlin.jvm.internal.K.p(appCompatActivity, "activity");
        androidx.lifecycle.z0 z0Var = new androidx.lifecycle.z0(appCompatActivity, new Bs.b.c(appCompatActivity));
        kotlin.jvm.internal.K.y(4, "T");
        return (T) z0Var.c(androidx.lifecycle.w0.class);
    }
}
