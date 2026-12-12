package Y20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e extends Y20.c {
    public final java.nio.channels.SeekableByteChannel d;

    public e(long j, long j2, java.nio.channels.SeekableByteChannel seekableByteChannel) {
        super(j, j2);
        this.d = seekableByteChannel;
    }

    @Override // Y20.c
    public int a(long j, java.nio.ByteBuffer byteBuffer) throws java.io.IOException {
        int i;
        synchronized (this.d) {
            this.d.position(j);
            i = this.d.read(byteBuffer);
        }
        byteBuffer.flip();
        return i;
    }
}
