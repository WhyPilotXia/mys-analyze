package org.chromium.base;

@Lw.m
@Mw.d("base::android")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class JNIUtils {
    public static final java.lang.String a = "JNIUtils";
    public static final org.chromium.base.JNIUtils.a b = new org.chromium.base.JNIUtils.a();

    public static class a extends java.lang.ClassLoader {
        public java.lang.ClassLoader a;

        public a() {
            super(org.chromium.base.JNIUtils.class.getClassLoader());
        }

        @Override // java.lang.ClassLoader
        public java.lang.Class<?> findClass(java.lang.String cn) throws java.lang.ClassNotFoundException {
            java.lang.ClassLoader classLoader = this.a;
            return classLoader != null ? classLoader.loadClass(cn) : super.findClass(cn);
        }
    }

    public static void a(java.lang.ClassLoader classLoader) {
        b.a = classLoader;
    }

    @internal.org.jni_zero.CalledByNative
    public static java.lang.ClassLoader getSplitClassLoader(java.lang.String splitName) {
        if (!splitName.isEmpty()) {
            boolean zO = org.chromium.base.BundleUtils.o(splitName);
            f50.C0909l0.v(a, "Init JNI Classloader for %s. isInstalled=%b", splitName, java.lang.Boolean.valueOf(zO));
            if (zO) {
                return org.chromium.base.BundleUtils.k(splitName);
            }
        }
        return b;
    }
}
