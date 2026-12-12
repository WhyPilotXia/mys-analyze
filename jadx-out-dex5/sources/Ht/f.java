package ht;

@kotlin.jvm.internal.r0({"SMAP\nMHYReactEventViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MHYReactEventViewModel.kt\ncom/mihoyo/reactlibrary/utils/MHYReactEventViewModel\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,193:1\n216#2,2:194\n1863#3,2:196\n*S KotlinDebug\n*F\n+ 1 MHYReactEventViewModel.kt\ncom/mihoyo/reactlibrary/utils/MHYReactEventViewModel\n*L\n121#1:194,2\n145#1:196,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class f extends androidx.lifecycle.b implements at.InterfaceC0518b {

    @D60.l
    public static final ht.f.a c = new ht.f.a(null);

    @D60.l
    public static final java.lang.String d = "NATIVE_BROADCAST_ACTION";

    @D60.l
    public static final java.lang.String e = "REACT_BROADCAST_ACTION";

    @D60.l
    public final java.util.concurrent.ConcurrentHashMap<java.lang.Integer, kotlin.jvm.functions.Function1<ht.n, Ky.N0>> a;

    @D60.l
    public final java.util.concurrent.ConcurrentHashMap<java.lang.Integer, java.lang.ref.WeakReference<androidx.lifecycle.K>> b;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public static final class b implements androidx.lifecycle.G {
        public final /* synthetic */ int b;

        public b(int i) {
            this.b = i;
        }

        public void onStateChanged(androidx.lifecycle.K k, androidx.lifecycle.z.a aVar) {
            kotlin.jvm.internal.K.p(k, "source");
            kotlin.jvm.internal.K.p(aVar, "event");
            if (aVar == androidx.lifecycle.z.a.ON_DESTROY) {
                ht.f.this.p(this.b);
                k.getLifecycle().g(this);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(@D60.l android.app.Application application) {
        super(application);
        kotlin.jvm.internal.K.p(application, "app");
        this.a = new java.util.concurrent.ConcurrentHashMap<>();
        this.b = new java.util.concurrent.ConcurrentHashMap<>();
    }

    public static final Ky.N0 m(kotlin.jvm.functions.Function1 function1, ht.n nVar, int i) {
        kotlin.jvm.internal.K.p(function1, "$observer");
        kotlin.jvm.internal.K.p(nVar, "$event");
        try {
            function1.invoke(nVar);
        } catch (java.lang.Exception e2) {
            Vs.b.a.a("MHYReactEventViewModel", "Observer callback failed for hashCode: " + i + ", error: " + e2.getMessage());
        }
        return Ky.N0.a;
    }

    public static final Ky.N0 o(androidx.lifecycle.K k, int i, ht.f fVar) {
        kotlin.jvm.internal.K.p(k, "$lifecycleOwner");
        kotlin.jvm.internal.K.p(fVar, "this$0");
        k.getLifecycle().c(fVar.new b(i));
        Vs.b.a.a("MHYReactEventViewModel", "Observer registered for lifecycleOwner: " + i);
        return Ky.N0.a;
    }

    @Override // at.InterfaceC0518b
    public void d(@D60.l java.lang.String str, @D60.l android.os.Bundle bundle, int i) {
        kotlin.jvm.internal.K.p(str, "action");
        kotlin.jvm.internal.K.p(bundle, "bundle");
        android.os.Bundle bundle2 = new android.os.Bundle();
        bundle2.putString("action", str);
        bundle2.putBundle("data", bundle);
        bundle2.putInt("hashCode", i);
        l(new ht.n(e, bundle2));
        Vs.b.a.a("MHYReactEventViewModel", "React broadcast sent: " + str);
    }

    public final void i() {
        this.a.clear();
        this.b.clear();
        Vs.b.a.a("MHYReactEventViewModel", "All observers cleared");
    }

    public final int j() {
        return this.a.size();
    }

    public final boolean k(@D60.l androidx.lifecycle.K k) {
        kotlin.jvm.internal.K.p(k, "lifecycleOwner");
        return this.a.containsKey(java.lang.Integer.valueOf(k.hashCode()));
    }

    public final void l(final ht.n nVar) {
        androidx.lifecycle.K k;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.util.Map.Entry<java.lang.Integer, kotlin.jvm.functions.Function1<ht.n, Ky.N0>> entry : this.a.entrySet()) {
            final int iIntValue = entry.getKey().intValue();
            final kotlin.jvm.functions.Function1<ht.n, Ky.N0> value = entry.getValue();
            try {
                java.lang.ref.WeakReference<androidx.lifecycle.K> weakReference = this.b.get(java.lang.Integer.valueOf(iIntValue));
                k = weakReference != null ? weakReference.get() : null;
            } catch (java.lang.Exception e2) {
                Vs.b.a.a("MHYReactEventViewModel", "Failed to notify observer for hashCode: " + iIntValue + ", error: " + e2.getMessage());
                arrayList.add(java.lang.Integer.valueOf(iIntValue));
            }
            if (k == null || k.getLifecycle().d() == androidx.lifecycle.z.b.DESTROYED) {
                arrayList.add(java.lang.Integer.valueOf(iIntValue));
            } else {
                ht.l.a.m(new kotlin.jvm.functions.Function0() { // from class: ht.e
                    public final java.lang.Object invoke() {
                        return ht.f.m(value, nVar, iIntValue);
                    }
                });
            }
        }
        java.util.Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            p(((java.lang.Number) it.next()).intValue());
        }
        Vs.b.a.a("MHYReactEventViewModel", "Notified " + (this.a.size() - arrayList.size()) + " observers");
    }

    public final void n(@D60.l final androidx.lifecycle.K k, @D60.l kotlin.jvm.functions.Function1<? super ht.n, Ky.N0> function1) {
        kotlin.jvm.internal.K.p(k, "lifecycleOwner");
        kotlin.jvm.internal.K.p(function1, "observer");
        final int iHashCode = k.hashCode();
        if (this.a.containsKey(java.lang.Integer.valueOf(iHashCode))) {
            Vs.b.a.a("MHYReactEventViewModel", "Observer already registered for lifecycleOwner: " + iHashCode);
            return;
        }
        this.a.put(java.lang.Integer.valueOf(iHashCode), function1);
        this.b.put(java.lang.Integer.valueOf(iHashCode), new java.lang.ref.WeakReference<>(k));
        ht.l.a.m(new kotlin.jvm.functions.Function0() { // from class: ht.d
            public final java.lang.Object invoke() {
                return ht.f.o(k, iHashCode, this);
            }
        });
    }

    public void onCleared() {
        super/*androidx.lifecycle.w0*/.onCleared();
        i();
        Vs.b.a.a("MHYReactEventViewModel", "ViewModel cleared");
    }

    public final void p(int i) {
        this.a.remove(java.lang.Integer.valueOf(i));
        this.b.remove(java.lang.Integer.valueOf(i));
        Vs.b.a.a("MHYReactEventViewModel", "Observer removed for hashCode: " + i);
    }

    public final void q(@D60.l androidx.lifecycle.K k) {
        kotlin.jvm.internal.K.p(k, "lifecycleOwner");
        p(k.hashCode());
    }

    public final void r(@D60.l java.lang.String str, @D60.l android.os.Bundle bundle, int i) {
        kotlin.jvm.internal.K.p(str, "action");
        kotlin.jvm.internal.K.p(bundle, "bundle");
        android.os.Bundle bundle2 = new android.os.Bundle();
        bundle2.putString("action", str);
        bundle2.putBundle("data", bundle);
        bundle2.putInt("hashCode", i);
        l(new ht.n(d, bundle2));
        Vs.b.a.a("MHYReactEventViewModel", "Native broadcast sent: " + str);
    }
}
