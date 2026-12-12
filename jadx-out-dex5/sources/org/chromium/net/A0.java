package org.chromium.net;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class A0 implements java.io.Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
    }

    public abstract long getLength() throws java.io.IOException;

    public abstract void read(org.chromium.net.C0 uploadDataSink, java.nio.ByteBuffer byteBuffer) throws java.io.IOException;

    public abstract void rewind(org.chromium.net.C0 uploadDataSink) throws java.io.IOException;
}
