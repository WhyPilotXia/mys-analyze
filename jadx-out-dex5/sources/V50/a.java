package V50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class a implements java.lang.AutoCloseable {

    /* renamed from: V50.a$a, reason: collision with other inner class name */
    public class C0073a extends V50.a {
        public final /* synthetic */ byte[] a;

        public C0073a(byte[] bArr) {
            this.a = bArr;
        }

        @Override // V50.a, java.lang.AutoCloseable
        public void close() {
        }

        @Override // V50.a
        public java.nio.ByteBuffer e(long j, int i) {
            java.nio.ByteBuffer byteBufferAllocate = java.nio.ByteBuffer.allocate(i);
            byte[] bArr = this.a;
            if (j < bArr.length) {
                int i2 = (int) j;
                byteBufferAllocate.put(this.a, i2, java.lang.Math.min(i, bArr.length - i2));
            }
            return byteBufferAllocate;
        }

        @Override // V50.a
        public long size() {
            return this.a.length;
        }
    }

    public class b extends V50.a {
        public final /* synthetic */ java.nio.channels.FileChannel a;

        public b(java.nio.channels.FileChannel fileChannel) {
            this.a = fileChannel;
        }

        @Override // V50.a, java.lang.AutoCloseable
        public void close() throws java.io.IOException {
            try {
                this.a.close();
            } catch (java.io.IOException unused) {
            }
        }

        @Override // V50.a
        public java.nio.ByteBuffer e(long j, int i) throws java.io.IOException {
            java.nio.ByteBuffer byteBufferAllocate = java.nio.ByteBuffer.allocate(i);
            this.a.position(j);
            while (this.a.read(byteBufferAllocate) > 0 && byteBufferAllocate.position() < i) {
            }
            return byteBufferAllocate;
        }

        @Override // V50.a
        public long size() throws java.io.IOException {
            return this.a.size();
        }
    }

    public static V50.a b(java.io.FileInputStream fileInputStream) {
        return c(fileInputStream.getChannel());
    }

    public static V50.a c(java.nio.channels.FileChannel fileChannel) {
        return new V50.a.b(fileChannel);
    }

    public static V50.a d(byte[] bArr) {
        return new V50.a.C0073a(bArr);
    }

    public void a(long j, long j2) {
    }

    @Override // java.lang.AutoCloseable
    public abstract void close();

    public abstract java.nio.ByteBuffer e(long j, int i) throws java.io.IOException;

    public abstract long size() throws java.io.IOException;
}
