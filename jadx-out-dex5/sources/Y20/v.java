package Y20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class v implements java.nio.channels.SeekableByteChannel {
    public final java.util.List<java.nio.channels.SeekableByteChannel> a;
    public long b;
    public int c;

    public v(java.util.List<java.nio.channels.SeekableByteChannel> list) {
        java.util.Objects.requireNonNull(list, "channels must not be null");
        this.a = java.util.Collections.unmodifiableList(new java.util.ArrayList(list));
    }

    public static java.nio.channels.SeekableByteChannel a(java.io.File... fileArr) throws java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Objects.requireNonNull(fileArr, "files must not be null");
        for (java.io.File file : fileArr) {
            arrayList.add(java.nio.file.Files.newByteChannel(file.toPath(), java.nio.file.StandardOpenOption.READ));
        }
        return arrayList.size() == 1 ? (java.nio.channels.SeekableByteChannel) arrayList.get(0) : new Y20.v(arrayList);
    }

    public static java.nio.channels.SeekableByteChannel b(java.nio.channels.SeekableByteChannel... seekableByteChannelArr) {
        java.util.Objects.requireNonNull(seekableByteChannelArr, "channels must not be null");
        return seekableByteChannelArr.length == 1 ? seekableByteChannelArr[0] : new Y20.v(java.util.Arrays.asList(seekableByteChannelArr));
    }

    public synchronized java.nio.channels.SeekableByteChannel c(long j, long j2) throws java.io.IOException {
        try {
            if (!isOpen()) {
                throw new java.nio.channels.ClosedChannelException();
            }
            for (int i = 0; i < j; i++) {
                j2 += this.a.get(i).size();
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return position(j2);
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        java.util.Iterator<java.nio.channels.SeekableByteChannel> it = this.a.iterator();
        java.io.IOException iOException = null;
        while (it.hasNext()) {
            try {
                it.next().close();
            } catch (java.io.IOException e) {
                if (iOException == null) {
                    iOException = e;
                }
            }
        }
        if (iOException != null) {
            throw new java.io.IOException("failed to close wrapped channel", iOException);
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        java.util.Iterator<java.nio.channels.SeekableByteChannel> it = this.a.iterator();
        while (it.hasNext()) {
            if (!it.next().isOpen()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.nio.channels.SeekableByteChannel
    public long position() {
        return this.b;
    }

    @Override // java.nio.channels.SeekableByteChannel, java.nio.channels.ReadableByteChannel
    public synchronized int read(java.nio.ByteBuffer byteBuffer) throws java.io.IOException {
        try {
            if (!isOpen()) {
                throw new java.nio.channels.ClosedChannelException();
            }
            int i = 0;
            if (!byteBuffer.hasRemaining()) {
                return 0;
            }
            while (byteBuffer.hasRemaining() && this.c < this.a.size()) {
                java.nio.channels.SeekableByteChannel seekableByteChannel = this.a.get(this.c);
                int i2 = seekableByteChannel.read(byteBuffer);
                if (i2 == -1) {
                    this.c++;
                } else {
                    if (seekableByteChannel.position() >= seekableByteChannel.size()) {
                        this.c++;
                    }
                    i += i2;
                }
            }
            if (i <= 0) {
                return -1;
            }
            this.b += i;
            return i;
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }

    @Override // java.nio.channels.SeekableByteChannel
    public long size() throws java.io.IOException {
        if (!isOpen()) {
            throw new java.nio.channels.ClosedChannelException();
        }
        java.util.Iterator<java.nio.channels.SeekableByteChannel> it = this.a.iterator();
        long size = 0;
        while (it.hasNext()) {
            size += it.next().size();
        }
        return size;
    }

    @Override // java.nio.channels.SeekableByteChannel
    public java.nio.channels.SeekableByteChannel truncate(long j) {
        throw new java.nio.channels.NonWritableChannelException();
    }

    @Override // java.nio.channels.SeekableByteChannel, java.nio.channels.WritableByteChannel
    public int write(java.nio.ByteBuffer byteBuffer) {
        throw new java.nio.channels.NonWritableChannelException();
    }

    @Override // java.nio.channels.SeekableByteChannel
    public synchronized java.nio.channels.SeekableByteChannel position(long j) throws java.io.IOException {
        try {
            if (j < 0) {
                throw new java.io.IOException("Negative position: " + j);
            }
            if (!isOpen()) {
                throw new java.nio.channels.ClosedChannelException();
            }
            this.b = j;
            int i = 0;
            while (i < this.a.size()) {
                java.nio.channels.SeekableByteChannel seekableByteChannel = this.a.get(i);
                long size = seekableByteChannel.size();
                long j2 = -1;
                if (j == -1) {
                    j2 = j;
                    j = 0;
                } else if (j <= size) {
                    this.c = i;
                } else {
                    j2 = j - size;
                    j = size;
                }
                seekableByteChannel.position(j);
                i++;
                j = j2;
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this;
    }
}
