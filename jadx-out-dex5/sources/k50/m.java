package k50;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class m {
    public static final /* synthetic */ boolean a = false;

    public static class a {
        public static final /* synthetic */ boolean d = false;
        public final org.chromium.base.ThreadUtils.a a;
        public int b;
        public java.lang.Runnable c;

        public final /* synthetic */ void b(java.lang.Object obj) {
            d();
        }

        public final void c() {
            java.lang.Runnable runnable;
            if (this.b == 0 && (runnable = this.c) != null) {
                runnable.run();
                this.c = null;
            }
        }

        public final void d() {
            this.a.b();
            this.b--;
            c();
        }

        public void e(java.lang.Runnable callback, java.util.function.Supplier<?>... suppliers) {
            this.a.b();
            this.c = callback;
            org.chromium.base.Callback callback2 = new org.chromium.base.Callback() { // from class: k50.k
                @Override // org.chromium.base.Callback
                /* renamed from: onResult */
                public final void d(java.lang.Object obj) {
                    this.a.b(obj);
                }
            };
            int i = 0;
            for (java.util.function.Supplier<?> supplier : suppliers) {
                if (supplier.get() == null) {
                    i++;
                    if (supplier instanceof k50.InterfaceC1087d) {
                        new k50.h((k50.InterfaceC1087d) supplier, callback2);
                    } else if (supplier instanceof k50.i) {
                        ((k50.i) supplier).a(callback2);
                    } else if (supplier instanceof k50.n) {
                        ((k50.n) supplier).a(callback2);
                    }
                }
            }
            this.b = i;
            c();
        }

        public a() {
            this.a = new org.chromium.base.ThreadUtils.a();
        }
    }

    public static void a(java.lang.Runnable callback, java.util.function.Supplier<?>... suppliers) {
        new k50.m.a().e(callback, suppliers);
    }
}
