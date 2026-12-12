package o50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class p {

    public class a extends o50.AbstractC1245a {
        public final /* synthetic */ o50.InterfaceC1252h g;

        public a(final o50.InterfaceC1252h val$redirectHandler) {
            this.g = val$redirectHandler;
        }

        @Override // o50.AbstractC1249e
        public boolean f(org.chromium.net.E0 info, java.lang.String newLocationUrl) throws java.lang.Exception {
            return this.g.a(info, newLocationUrl);
        }
    }

    public class b extends o50.l {
        public final /* synthetic */ o50.InterfaceC1252h h;

        public b(final o50.InterfaceC1252h val$redirectHandler) {
            this.h = val$redirectHandler;
        }

        @Override // o50.AbstractC1249e
        public boolean f(org.chromium.net.E0 info, java.lang.String newLocationUrl) throws java.lang.Exception {
            return this.h.a(info, newLocationUrl);
        }
    }

    public class c extends o50.AbstractC1251g {
        public final /* synthetic */ o50.InterfaceC1252h h;

        public c(final o50.InterfaceC1252h val$redirectHandler) {
            this.h = val$redirectHandler;
        }

        @Override // o50.AbstractC1249e
        public boolean f(org.chromium.net.E0 info, java.lang.String newLocationUrl) throws java.lang.Exception {
            return this.h.a(info, newLocationUrl);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class d<T> implements o50.InterfaceC1247c<T> {
        public final /* synthetic */ java.util.concurrent.CompletableFuture a;

        public class a extends org.chromium.net.AbstractC1306t {
            public a(java.lang.String message, java.lang.Throwable cause) {
                super(message, cause);
            }
        }

        public d(final java.util.concurrent.CompletableFuture val$completableFuture) {
            this.a = val$completableFuture;
        }

        @Override // o50.InterfaceC1247c
        public void a(org.chromium.net.E0 info, T body) {
            this.a.complete(new o50.C1248d(info, body));
        }

        @Override // o50.InterfaceC1247c
        public void b(@i.Q org.chromium.net.E0 info) {
            this.a.completeExceptionally(new o50.p.d.a("The request was canceled!", null));
        }

        @Override // o50.InterfaceC1247c
        public void c(@i.Q org.chromium.net.E0 info, org.chromium.net.AbstractC1306t exception) {
            this.a.completeExceptionally(exception);
        }
    }

    public static class e<ResponseBodyT, CallbackT extends o50.AbstractC1250f<ResponseBodyT>> {
        public final java.util.concurrent.Future<o50.C1248d<ResponseBodyT>> a;
        public final CallbackT b;

        public e(java.util.concurrent.Future<o50.C1248d<ResponseBodyT>> future, CallbackT callback) {
            this.a = future;
            this.b = callback;
        }

        public CallbackT a() {
            return this.b;
        }

        public java.util.concurrent.Future<o50.C1248d<ResponseBodyT>> b() {
            return this.a;
        }
    }

    public static <T> java.util.concurrent.Future<o50.C1248d<T>> a(o50.AbstractC1250f<T> callback) {
        java.util.concurrent.CompletableFuture completableFuture = new java.util.concurrent.CompletableFuture();
        callback.g(new o50.p.d(completableFuture));
        return completableFuture;
    }

    public static o50.AbstractC1245a b(o50.InterfaceC1252h redirectHandler, o50.InterfaceC1247c<byte[]> listener) {
        return h(redirectHandler).g(listener);
    }

    public static o50.p.e<byte[], o50.AbstractC1245a> c(o50.InterfaceC1252h redirectHandler) {
        o50.AbstractC1245a abstractC1245aH = h(redirectHandler);
        return new o50.p.e<>(a(abstractC1245aH), abstractC1245aH);
    }

    public static o50.AbstractC1251g d(o50.InterfaceC1252h redirectHandler, o50.InterfaceC1247c<org.json.JSONObject> listener) {
        return i(redirectHandler).g(listener);
    }

    public static o50.p.e<org.json.JSONObject, o50.AbstractC1251g> e(o50.InterfaceC1252h redirectHandler) {
        o50.AbstractC1251g abstractC1251gI = i(redirectHandler);
        return new o50.p.e<>(a(abstractC1251gI), abstractC1251gI);
    }

    public static o50.l f(o50.InterfaceC1252h redirectHandler, o50.InterfaceC1247c<java.lang.String> listener) {
        return j(redirectHandler).g(listener);
    }

    public static o50.p.e<java.lang.String, o50.l> g(o50.InterfaceC1252h redirectHandler) {
        o50.l lVarJ = j(redirectHandler);
        return new o50.p.e<>(a(lVarJ), lVarJ);
    }

    public static o50.AbstractC1245a h(o50.InterfaceC1252h redirectHandler) {
        return new o50.p.a(redirectHandler);
    }

    public static o50.AbstractC1251g i(o50.InterfaceC1252h redirectHandler) {
        return new o50.p.c(redirectHandler);
    }

    public static o50.l j(o50.InterfaceC1252h redirectHandler) {
        return new o50.p.b(redirectHandler);
    }
}
