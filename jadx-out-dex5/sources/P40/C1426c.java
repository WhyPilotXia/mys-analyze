package p40;

@java.lang.Deprecated
/* renamed from: p40.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1426c extends java.lang.ref.WeakReference<p40.C1425b> {
    public final c40.C0547b a;

    public C1426c(p40.C1425b c1425b, java.lang.ref.ReferenceQueue<java.lang.Object> referenceQueue) {
        super(c1425b, referenceQueue);
        if (c1425b == null) {
            throw new java.lang.IllegalArgumentException("Pool entry must not be null.");
        }
        this.a = c1425b.k();
    }

    public final c40.C0547b a() {
        return this.a;
    }
}
