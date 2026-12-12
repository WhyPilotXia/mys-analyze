package Fs;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class k {

    @D60.l
    public static final java.lang.String a = "RxLifeCycle";

    @D60.l
    public static final cy.c e(@D60.l cy.c cVar, @D60.m androidx.lifecycle.z zVar) {
        kotlin.jvm.internal.K.p(cVar, "<this>");
        final java.lang.ref.WeakReference weakReference = new java.lang.ref.WeakReference(cVar);
        if (zVar != null) {
            Re.P.v(zVar, (kotlin.jvm.functions.Function0) null, (kotlin.jvm.functions.Function0) null, (kotlin.jvm.functions.Function0) null, (kotlin.jvm.functions.Function0) null, (kotlin.jvm.functions.Function0) null, new kotlin.jvm.functions.Function0() { // from class: Fs.h
                public final java.lang.Object invoke() {
                    return Fs.k.h(weakReference);
                }
            }, 31, (java.lang.Object) null);
        }
        return cVar;
    }

    @D60.l
    public static final cy.c f(@D60.l cy.c cVar, @D60.m androidx.lifecycle.K k) {
        androidx.lifecycle.z lifecycle;
        kotlin.jvm.internal.K.p(cVar, "<this>");
        final java.lang.ref.WeakReference weakReference = new java.lang.ref.WeakReference(cVar);
        if (k != null && (lifecycle = k.getLifecycle()) != null) {
            Re.P.v(lifecycle, (kotlin.jvm.functions.Function0) null, (kotlin.jvm.functions.Function0) null, (kotlin.jvm.functions.Function0) null, (kotlin.jvm.functions.Function0) null, (kotlin.jvm.functions.Function0) null, new kotlin.jvm.functions.Function0() { // from class: Fs.j
                public final java.lang.Object invoke() {
                    return Fs.k.g(weakReference);
                }
            }, 31, (java.lang.Object) null);
        }
        return cVar;
    }

    public static final Ky.N0 g(java.lang.ref.WeakReference weakReference) {
        cy.c cVar = (cy.c) weakReference.get();
        if (cVar != null) {
            cVar.dispose();
        }
        return Ky.N0.a;
    }

    public static final Ky.N0 h(java.lang.ref.WeakReference weakReference) {
        cy.c cVar = (cy.c) weakReference.get();
        if (cVar != null) {
            cVar.dispose();
        }
        return Ky.N0.a;
    }

    @D60.l
    public static final cy.c i(@D60.l cy.c cVar, @D60.m android.content.Context context) {
        androidx.lifecycle.K kW;
        androidx.lifecycle.z lifecycle;
        kotlin.jvm.internal.K.p(cVar, "<this>");
        final java.lang.ref.WeakReference weakReference = new java.lang.ref.WeakReference(cVar);
        if (context != null && (kW = Re.P.W(context)) != null && (lifecycle = kW.getLifecycle()) != null) {
            Re.P.v(lifecycle, (kotlin.jvm.functions.Function0) null, (kotlin.jvm.functions.Function0) null, (kotlin.jvm.functions.Function0) null, (kotlin.jvm.functions.Function0) null, (kotlin.jvm.functions.Function0) null, new kotlin.jvm.functions.Function0() { // from class: Fs.g
                public final java.lang.Object invoke() {
                    return Fs.k.j(weakReference);
                }
            }, 31, (java.lang.Object) null);
        }
        return cVar;
    }

    public static final Ky.N0 j(java.lang.ref.WeakReference weakReference) {
        cy.c cVar = (cy.c) weakReference.get();
        if (cVar != null) {
            cVar.dispose();
        }
        return Ky.N0.a;
    }

    @D60.l
    public static final cy.c k(@D60.l cy.c cVar, @D60.m androidx.lifecycle.K k) {
        androidx.lifecycle.z lifecycle;
        kotlin.jvm.internal.K.p(cVar, "<this>");
        final java.lang.ref.WeakReference weakReference = new java.lang.ref.WeakReference(cVar);
        if (k != null && (lifecycle = k.getLifecycle()) != null) {
            Re.P.v(lifecycle, (kotlin.jvm.functions.Function0) null, (kotlin.jvm.functions.Function0) null, (kotlin.jvm.functions.Function0) null, (kotlin.jvm.functions.Function0) null, new kotlin.jvm.functions.Function0() { // from class: Fs.i
                public final java.lang.Object invoke() {
                    return Fs.k.l(weakReference);
                }
            }, (kotlin.jvm.functions.Function0) null, 47, (java.lang.Object) null);
        }
        return cVar;
    }

    public static final Ky.N0 l(java.lang.ref.WeakReference weakReference) {
        cy.c cVar = (cy.c) weakReference.get();
        if (cVar != null) {
            cVar.dispose();
        }
        return Ky.N0.a;
    }
}
