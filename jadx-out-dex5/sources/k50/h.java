package k50;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class h<E> {
    public final org.chromium.base.Callback<E> a;
    public final java.lang.ref.WeakReference<k50.InterfaceC1087d<E>> b;
    public final org.chromium.base.Callback<E> c;

    public class a implements org.chromium.base.Callback<E> {
        public static final /* synthetic */ boolean b = false;

        @Override // org.chromium.base.Callback
        /* renamed from: onResult */
        public void d(E result) {
            k50.h.this.c.d(result);
            ((k50.InterfaceC1087d) k50.h.this.b.get()).b(k50.h.this.a);
        }

        public a() {
        }
    }

    public h(k50.InterfaceC1087d<E> supplier, org.chromium.base.Callback<E> callback) {
        k50.h.a aVar = new k50.h.a();
        this.a = aVar;
        this.b = new java.lang.ref.WeakReference<>(supplier);
        this.c = callback;
        supplier.j(aVar);
    }
}
