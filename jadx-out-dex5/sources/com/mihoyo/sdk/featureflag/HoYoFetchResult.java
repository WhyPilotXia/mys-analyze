package com.mihoyo.sdk.featureflag;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class HoYoFetchResult {

    public static final class Error extends com.mihoyo.sdk.featureflag.HoYoFetchResult {

        @D60.l
        private final java.lang.Throwable exception;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(@D60.l java.lang.Throwable th) {
            super(null);
            kotlin.jvm.internal.K.p(th, "exception");
            this.exception = th;
        }

        public static /* synthetic */ com.mihoyo.sdk.featureflag.HoYoFetchResult.Error copy$default(com.mihoyo.sdk.featureflag.HoYoFetchResult.Error error, java.lang.Throwable th, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                th = error.exception;
            }
            return error.copy(th);
        }

        @D60.l
        public final java.lang.Throwable component1() {
            return this.exception;
        }

        @D60.l
        public final com.mihoyo.sdk.featureflag.HoYoFetchResult.Error copy(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "exception");
            return new com.mihoyo.sdk.featureflag.HoYoFetchResult.Error(th);
        }

        public boolean equals(@D60.m java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof com.mihoyo.sdk.featureflag.HoYoFetchResult.Error) && kotlin.jvm.internal.K.g(this.exception, ((com.mihoyo.sdk.featureflag.HoYoFetchResult.Error) obj).exception);
        }

        @D60.l
        public final java.lang.Throwable getException() {
            return this.exception;
        }

        public int hashCode() {
            return this.exception.hashCode();
        }

        @D60.l
        public java.lang.String toString() {
            return "Error(exception=" + this.exception + ')';
        }
    }

    public static final class Success extends com.mihoyo.sdk.featureflag.HoYoFetchResult {

        @D60.l
        public static final com.mihoyo.sdk.featureflag.HoYoFetchResult.Success INSTANCE = new com.mihoyo.sdk.featureflag.HoYoFetchResult.Success();

        private Success() {
            super(null);
        }

        public boolean equals(@D60.m java.lang.Object obj) {
            return this == obj || (obj instanceof com.mihoyo.sdk.featureflag.HoYoFetchResult.Success);
        }

        public int hashCode() {
            return 1423614311;
        }

        @D60.l
        public java.lang.String toString() {
            return "Success";
        }
    }

    public /* synthetic */ HoYoFetchResult(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private HoYoFetchResult() {
    }
}
