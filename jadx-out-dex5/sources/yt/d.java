package yt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class d {

    @D60.l
    public android.net.Uri a;

    @D60.l
    public android.os.Bundle b;

    @D60.m
    public java.lang.Integer c;

    @D60.m
    public android.net.Uri d;

    @D60.m
    public java.lang.String e;

    @D60.m
    public java.lang.Integer f;

    @D60.m
    public android.os.Bundle g;

    @D60.m
    public final Ky.V<java.lang.Integer, java.lang.Integer> h;

    public static final class a {

        @D60.m
        public android.net.Uri a;

        @D60.m
        public android.os.Bundle b;

        @D60.m
        public java.lang.Integer c;

        @D60.m
        public android.net.Uri d;

        @D60.m
        public java.lang.String e;

        @D60.m
        public java.lang.Integer f;

        @D60.m
        public android.os.Bundle g;

        @D60.m
        public Ky.V<java.lang.Integer, java.lang.Integer> h;

        @D60.l
        public final yt.d.a a(int i) {
            this.c = java.lang.Integer.valueOf(i);
            return this;
        }

        @D60.l
        public final yt.d b() {
            android.net.Uri uri = this.a;
            android.os.Bundle bundle = this.b;
            if (bundle == null) {
                bundle = new android.os.Bundle();
            }
            android.os.Bundle bundle2 = bundle;
            if (uri == null) {
                throw new java.lang.IllegalArgumentException("error, uri is null");
            }
            java.util.Set<java.lang.String> queryParameterNames = uri.getQueryParameterNames();
            kotlin.jvm.internal.K.o(queryParameterNames, "uri.queryParameterNames");
            if (!queryParameterNames.isEmpty()) {
                java.util.Set<java.lang.String> queryParameterNames2 = uri.getQueryParameterNames();
                kotlin.jvm.internal.K.o(queryParameterNames2, "uri.queryParameterNames");
                for (java.lang.String str : queryParameterNames2) {
                    bundle2.putString(str, uri.getQueryParameter(str));
                }
            }
            return new yt.d(uri, bundle2, this.c, this.d, this.e, this.f, this.g, this.h, null);
        }

        @D60.l
        public final yt.d.a c(@D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(str, "action");
            this.e = str;
            return this;
        }

        @D60.l
        public final yt.d.a d(@D60.l Ky.V<java.lang.Integer, java.lang.Integer> v) {
            kotlin.jvm.internal.K.p(v, "animation");
            this.h = v;
            return this;
        }

        @D60.l
        public final yt.d.a e(@D60.l android.net.Uri uri) {
            kotlin.jvm.internal.K.p(uri, "data");
            this.d = uri;
            return this;
        }

        @D60.l
        public final yt.d.a f(@D60.m android.os.Bundle bundle) {
            this.b = bundle;
            return this;
        }

        @D60.l
        public final yt.d.a g(int i) {
            this.f = java.lang.Integer.valueOf(i);
            return this;
        }

        @D60.l
        public final yt.d.a h(@D60.l android.net.Uri uri) {
            kotlin.jvm.internal.K.p(uri, "uri");
            this.a = uri;
            return this;
        }
    }

    public /* synthetic */ d(android.net.Uri uri, android.os.Bundle bundle, java.lang.Integer num, android.net.Uri uri2, java.lang.String str, java.lang.Integer num2, android.os.Bundle bundle2, Ky.V v, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(uri, bundle, num, uri2, str, num2, bundle2, v);
    }

    @D60.m
    public final java.lang.String a() {
        return this.e;
    }

    @D60.m
    public final Ky.V<java.lang.Integer, java.lang.Integer> b() {
        return this.h;
    }

    @D60.m
    public final android.net.Uri c() {
        return this.d;
    }

    @D60.l
    public final android.os.Bundle d() {
        return this.b;
    }

    @D60.m
    public final java.lang.Integer e() {
        return this.c;
    }

    @D60.m
    public final android.os.Bundle f() {
        return this.g;
    }

    @D60.m
    public final java.lang.Integer g() {
        return this.f;
    }

    @D60.l
    public final android.net.Uri h() {
        return this.a;
    }

    public final void i(@D60.m java.lang.String str) {
        this.e = str;
    }

    public final void j(@D60.m android.net.Uri uri) {
        this.d = uri;
    }

    public final void k(@D60.l android.os.Bundle bundle) {
        kotlin.jvm.internal.K.p(bundle, "<set-?>");
        this.b = bundle;
    }

    public final void l(@D60.m java.lang.Integer num) {
        this.c = num;
    }

    public final void m(@D60.m android.os.Bundle bundle) {
        this.g = bundle;
    }

    public final void n(@D60.m java.lang.Integer num) {
        this.f = num;
    }

    public final void o(@D60.l android.net.Uri uri) {
        kotlin.jvm.internal.K.p(uri, "<set-?>");
        this.a = uri;
    }

    public d(android.net.Uri uri, android.os.Bundle bundle, java.lang.Integer num, android.net.Uri uri2, java.lang.String str, java.lang.Integer num2, android.os.Bundle bundle2, Ky.V<java.lang.Integer, java.lang.Integer> v) {
        this.a = uri;
        this.b = bundle;
        this.c = num;
        this.d = uri2;
        this.e = str;
        this.f = num2;
        this.g = bundle2;
        this.h = v;
    }
}
