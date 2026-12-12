package org.chromium.base;

@Lw.m
@java.lang.FunctionalInterface
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface Callback<T> {

    public static abstract class Helper {
        @internal.org.jni_zero.CalledByNative("Helper")
        public static void onBooleanResultFromNative(org.chromium.base.Callback callback, boolean result) {
            callback.d(java.lang.Boolean.valueOf(result));
        }

        @internal.org.jni_zero.CalledByNative("Helper")
        public static void onIntResultFromNative(org.chromium.base.Callback callback, int result) {
            callback.d(java.lang.Integer.valueOf(result));
        }

        @internal.org.jni_zero.CalledByNative("Helper")
        public static void onLongResultFromNative(org.chromium.base.Callback callback, long result) {
            callback.d(java.lang.Long.valueOf(result));
        }

        @internal.org.jni_zero.CalledByNative("Helper")
        public static void onObjectResultFromNative(org.chromium.base.Callback callback, java.lang.Object result) {
            callback.d(result);
        }

        @internal.org.jni_zero.CalledByNative("Helper")
        public static void onOptionalStringResultFromNative(org.chromium.base.Callback<java.util.Optional<java.lang.String>> callback, boolean hasValue, java.lang.String result) {
            callback.d(hasValue ? java.util.Optional.of(result) : java.util.Optional.empty());
        }

        @internal.org.jni_zero.CalledByNative("Helper")
        public static void onTimeResultFromNative(org.chromium.base.Callback callback, long result) {
            callback.d(java.lang.Long.valueOf(result));
        }

        @internal.org.jni_zero.CalledByNative("Helper")
        public static void runRunnable(java.lang.Runnable runnable) {
            runnable.run();
        }
    }

    @Lw.n
    static <T> void c(org.chromium.base.Callback<T> callback, T object) {
        if (callback != null) {
            callback.d(object);
        }
    }

    default java.lang.Runnable a(final T result) {
        return new java.lang.Runnable() { // from class: f50.s
            @Override // java.lang.Runnable
            public final void run() {
                this.a.d(result);
            }
        };
    }

    /* renamed from: onResult, reason: merged with bridge method [inline-methods] */
    void d(T result);
}
