package org.chromium.support_lib_boundary;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface TracingControllerBoundaryInterface {
    boolean isTracing();

    void start(int i, java.util.Collection<java.lang.String> collection, int i2) throws java.lang.IllegalStateException, java.lang.IllegalArgumentException;

    boolean stop(java.io.OutputStream outputStream, java.util.concurrent.Executor executor);
}
