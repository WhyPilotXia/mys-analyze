package org.chromium.net;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class t0 {
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;

    public static abstract class a {
        private final java.util.concurrent.Executor mExecutor;

        public a(java.util.concurrent.Executor executor) {
            if (executor == null) {
                throw new java.lang.IllegalStateException("Executor must not be null");
            }
            this.mExecutor = executor;
        }

        public java.util.concurrent.Executor getExecutor() {
            return this.mExecutor;
        }

        public abstract void onRequestFinished(org.chromium.net.t0 requestInfo);
    }

    public static abstract class b {
        @i.Q
        public abstract java.util.Date a();

        @i.Q
        public abstract java.util.Date b();

        @i.Q
        public abstract java.util.Date c();

        @i.Q
        public abstract java.util.Date d();

        @i.Q
        public abstract java.util.Date e();

        @i.Q
        public abstract java.util.Date f();

        @i.Q
        public abstract java.lang.Long g();

        @i.Q
        public abstract java.util.Date h();

        @i.Q
        public abstract java.util.Date i();

        @i.Q
        public abstract java.util.Date j();

        @i.Q
        public abstract java.util.Date k();

        @i.Q
        public abstract java.util.Date l();

        @i.Q
        public abstract java.lang.Long m();

        public abstract boolean n();

        @i.Q
        public abstract java.util.Date o();

        @i.Q
        public abstract java.util.Date p();

        @i.Q
        public abstract java.lang.Long q();

        @i.Q
        public abstract java.lang.Long r();
    }

    public abstract java.util.Collection<java.lang.Object> a();

    @i.Q
    public abstract org.chromium.net.AbstractC1306t b();

    public abstract int c();

    public abstract org.chromium.net.t0.b d();

    @i.Q
    public abstract org.chromium.net.E0 e();

    public abstract java.lang.String f();
}
