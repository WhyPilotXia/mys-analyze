package org.chromium.net.impl;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class t {

    public interface a {
        void run() throws java.lang.Exception;
    }

    public static final class b implements java.util.concurrent.Executor {
        public final java.util.concurrent.Executor a;

        public static final class a implements java.lang.Runnable {
            public final java.lang.Runnable a;
            public java.lang.Thread b;
            public org.chromium.net.K c;

            @Override // java.lang.Runnable
            public void run() {
                if (java.lang.Thread.currentThread() == this.b) {
                    this.c = new org.chromium.net.K();
                } else {
                    this.a.run();
                }
            }

            public a(java.lang.Runnable command, java.lang.Thread callingThread) {
                this.a = command;
                this.b = callingThread;
            }
        }

        public b(java.util.concurrent.Executor delegate) {
            this.a = delegate;
        }

        @Override // java.util.concurrent.Executor
        public void execute(java.lang.Runnable command) {
            org.chromium.net.impl.t.b.a aVar = new org.chromium.net.impl.t.b.a(command, java.lang.Thread.currentThread());
            this.a.execute(aVar);
            if (aVar.c != null) {
                throw aVar.c;
            }
            aVar.b = null;
        }
    }

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface c {
        public static final int r9 = 0;
        public static final int s9 = 1;
        public static final int t9 = 2;
        public static final int u9 = 3;
        public static final int v9 = 4;
        public static final int w9 = 5;
        public static final int x9 = 6;
        public static final int y9 = 7;
        public static final int z9 = 8;
    }

    public static java.lang.String a(int state) {
        switch (state) {
            case 0:
                return "NOT_STARTED";
            case 1:
                return "STARTED";
            case 2:
                return "REDIRECT_RECEIVED";
            case 3:
                return "AWAITING_FOLLOW_REDIRECT";
            case 4:
                return "AWAITING_READ";
            case 5:
                return "READING";
            case 6:
                return "ERROR";
            case 7:
                return "COMPLETE";
            case 8:
                return "CANCELLED";
            default:
                throw new java.lang.IllegalArgumentException("Unknown state " + state);
        }
    }
}
