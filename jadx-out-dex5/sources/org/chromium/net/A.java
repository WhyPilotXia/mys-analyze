package org.chromium.net;

@java.lang.Deprecated
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class A extends org.chromium.net.D0 {

    @java.lang.Deprecated
    public static abstract class a extends org.chromium.net.D0.a {
        public static final int f = 0;
        public static final int g = 1;
        public static final int h = 2;

        @Override // org.chromium.net.D0.a
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public abstract org.chromium.net.A.a a(java.lang.String header, java.lang.String value);

        @Override // org.chromium.net.D0.a
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public org.chromium.net.A.a b(java.lang.Object annotation) {
            return this;
        }

        @Override // org.chromium.net.D0.a
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public abstract org.chromium.net.A.a c();

        @Override // org.chromium.net.D0.a
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public abstract org.chromium.net.A e();

        @Override // org.chromium.net.D0.a
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public abstract org.chromium.net.A.a f();

        public org.chromium.net.A.a s() {
            return this;
        }

        @Override // org.chromium.net.D0.a
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public abstract org.chromium.net.A.a g(java.lang.String method);

        public org.chromium.net.A.a u(int idempotency) {
            return this;
        }

        @Override // org.chromium.net.D0.a
        /* renamed from: v, reason: merged with bridge method [inline-methods] */
        public abstract org.chromium.net.A.a h(int priority);

        @Override // org.chromium.net.D0.a
        /* renamed from: w, reason: merged with bridge method [inline-methods] */
        public org.chromium.net.A.a j(org.chromium.net.t0.a listener) {
            return this;
        }

        @Override // org.chromium.net.D0.a
        /* renamed from: x, reason: merged with bridge method [inline-methods] */
        public org.chromium.net.A.a k(int tag) {
            return this;
        }

        @Override // org.chromium.net.D0.a
        /* renamed from: y, reason: merged with bridge method [inline-methods] */
        public org.chromium.net.A.a l(int uid) {
            return this;
        }

        @Override // org.chromium.net.D0.a
        /* renamed from: z, reason: merged with bridge method [inline-methods] */
        public abstract org.chromium.net.A.a m(org.chromium.net.A0 uploadDataProvider, java.util.concurrent.Executor executor);
    }
}
