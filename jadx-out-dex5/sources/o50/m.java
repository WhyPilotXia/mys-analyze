package o50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class m {

    public class a implements o50.m.d {
        public final /* synthetic */ java.io.File a;

        public a(final java.io.File val$file) {
            this.a = val$file;
        }

        @Override // o50.m.d
        public java.nio.channels.FileChannel getChannel() throws java.io.IOException {
            return new java.io.FileInputStream(this.a).getChannel();
        }
    }

    public class b implements o50.m.d {
        public final /* synthetic */ android.os.ParcelFileDescriptor a;

        public b(final android.os.ParcelFileDescriptor val$fd) {
            this.a = val$fd;
        }

        @Override // o50.m.d
        public java.nio.channels.FileChannel getChannel() throws java.io.IOException {
            if (this.a.getStatSize() != -1) {
                return new android.os.ParcelFileDescriptor.AutoCloseInputStream(this.a).getChannel();
            }
            this.a.close();
            throw new java.lang.IllegalArgumentException("Not a file: " + java.lang.String.valueOf(this.a));
        }
    }

    public static final class c extends org.chromium.net.A0 {
        public final java.nio.ByteBuffer a;

        @Override // org.chromium.net.A0
        public long getLength() {
            return this.a.limit();
        }

        @Override // org.chromium.net.A0
        public void read(org.chromium.net.C0 uploadDataSink, java.nio.ByteBuffer byteBuffer) {
            if (!byteBuffer.hasRemaining()) {
                throw new java.lang.IllegalStateException("Cronet passed a buffer with no bytes remaining");
            }
            if (byteBuffer.remaining() >= this.a.remaining()) {
                byteBuffer.put(this.a);
            } else {
                int iLimit = this.a.limit();
                java.nio.ByteBuffer byteBuffer2 = this.a;
                byteBuffer.put(this.a);
            }
            uploadDataSink.b(false);
        }

        @Override // org.chromium.net.A0
        public void rewind(org.chromium.net.C0 uploadDataSink) {
            uploadDataSink.d();
        }

        public c(java.nio.ByteBuffer uploadBuffer) {
            this.a = uploadBuffer;
        }
    }

    public interface d {
        java.nio.channels.FileChannel getChannel() throws java.io.IOException;
    }

    public static final class e extends org.chromium.net.A0 {
        public volatile java.nio.channels.FileChannel a;
        public final o50.m.d b;
        public final java.lang.Object c;

        public final java.nio.channels.FileChannel a() throws java.io.IOException {
            if (this.a == null) {
                synchronized (this.c) {
                    try {
                        if (this.a == null) {
                            this.a = this.b.getChannel();
                        }
                    } finally {
                    }
                }
            }
            return this.a;
        }

        @Override // org.chromium.net.A0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws java.io.IOException {
            java.nio.channels.FileChannel fileChannel = this.a;
            if (fileChannel != null) {
                fileChannel.close();
            }
        }

        @Override // org.chromium.net.A0
        public long getLength() throws java.io.IOException {
            return a().size();
        }

        @Override // org.chromium.net.A0
        public void read(org.chromium.net.C0 uploadDataSink, java.nio.ByteBuffer byteBuffer) throws java.io.IOException {
            if (!byteBuffer.hasRemaining()) {
                throw new java.lang.IllegalStateException("Cronet passed a buffer with no bytes remaining");
            }
            java.nio.channels.FileChannel fileChannelA = a();
            int i = 0;
            while (i == 0) {
                int i2 = fileChannelA.read(byteBuffer);
                if (i2 == -1) {
                    break;
                } else {
                    i += i2;
                }
            }
            uploadDataSink.b(false);
        }

        @Override // org.chromium.net.A0
        public void rewind(org.chromium.net.C0 uploadDataSink) throws java.io.IOException {
            a().position(0L);
            uploadDataSink.d();
        }

        public e(o50.m.d provider) {
            this.c = new java.lang.Object();
            this.b = provider;
        }
    }

    public static org.chromium.net.A0 a(final android.os.ParcelFileDescriptor fd) {
        return new o50.m.e(new o50.m.b(fd));
    }

    public static org.chromium.net.A0 b(final java.io.File file) {
        return new o50.m.e(new o50.m.a(file));
    }

    public static org.chromium.net.A0 c(java.nio.ByteBuffer buffer) {
        return new o50.m.c(buffer.slice());
    }

    public static org.chromium.net.A0 d(byte[] data) {
        return e(data, 0, data.length);
    }

    public static org.chromium.net.A0 e(byte[] data, int offset, int length) {
        return new o50.m.c(java.nio.ByteBuffer.wrap(data, offset, length).slice());
    }
}
