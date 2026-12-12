package org.chromium.base.memory;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class JavaHeapDumpGenerator {
    public static final java.lang.String a = "JavaHprofGenerator";

    @internal.org.jni_zero.CalledByNative
    public static boolean generateHprof(java.lang.String filePath) throws java.io.IOException {
        try {
            android.os.Debug.dumpHprofData(filePath);
            return true;
        } catch (java.io.IOException e) {
            f50.C0909l0.t(a, "Error writing to file " + filePath + ". Error: " + e.getMessage());
            return false;
        }
    }
}
