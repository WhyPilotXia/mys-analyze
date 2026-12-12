package org.libpag;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
class HardwareDecoder {
    private static final java.util.concurrent.atomic.AtomicInteger f = new java.util.concurrent.atomic.AtomicInteger();
    private android.media.MediaCodec b;
    private org.libpag.VideoSurface a = null;
    private boolean c = true;
    private android.media.MediaCodec.BufferInfo d = new android.media.MediaCodec.BufferInfo();
    private int e = -1;

    public class a implements org.libpag.d.b {
        private android.media.MediaCodec a;
        private long b;
        final /* synthetic */ android.media.MediaFormat c;
        final /* synthetic */ org.libpag.VideoSurface d;
        final /* synthetic */ android.media.MediaCodec[] e;

        public a(android.media.MediaFormat mediaFormat, org.libpag.VideoSurface videoSurface, android.media.MediaCodec[] mediaCodecArr) {
            this.c = mediaFormat;
            this.d = videoSurface;
            this.e = mediaCodecArr;
        }

        @Override // org.libpag.d.b
        public void a(boolean z) {
            if (z && this.a != null) {
                long jUptimeMillis = android.os.SystemClock.uptimeMillis() - this.b;
                try {
                    this.a.stop();
                } catch (java.lang.Exception unused) {
                }
                try {
                    this.a.release();
                } catch (java.lang.Exception unused2) {
                }
                this.a = null;
                this.d.a();
                new java.lang.RuntimeException("init decoder timeout. cost: " + jUptimeMillis + "ms").printStackTrace();
            }
            if (!z) {
                this.e[0] = this.a;
            }
            org.libpag.HardwareDecoder.f.getAndDecrement();
        }

        @Override // java.lang.Runnable
        public void run() throws java.io.IOException {
            this.b = android.os.SystemClock.uptimeMillis();
            try {
                android.media.MediaCodec mediaCodecCreateDecoderByType = android.media.MediaCodec.createDecoderByType(this.c.getString("mime"));
                this.a = mediaCodecCreateDecoderByType;
                mediaCodecCreateDecoderByType.configure(this.c, this.d.getInputSurface(), (android.media.MediaCrypto) null, 0);
                this.a.start();
            } catch (java.lang.Exception unused) {
                android.util.Log.e("HardwareDecoder", "create and config hardware decoder have exception");
                android.media.MediaCodec mediaCodec = this.a;
                if (mediaCodec != null) {
                    mediaCodec.release();
                    this.a = null;
                    this.d.a();
                }
            }
        }
    }

    private static org.libpag.HardwareDecoder Create(android.media.MediaFormat mediaFormat) {
        org.libpag.VideoSurface videoSurfaceA;
        java.util.concurrent.atomic.AtomicInteger atomicInteger = f;
        if (atomicInteger.get() >= 10 || (videoSurfaceA = org.libpag.VideoSurface.a(mediaFormat.getInteger("width"), mediaFormat.getInteger("height"))) == null) {
            return null;
        }
        atomicInteger.getAndIncrement();
        android.os.HandlerThread handlerThread = new android.os.HandlerThread("libpag_GPUDecoder_init_decoder");
        try {
            handlerThread.start();
            android.media.MediaCodec[] mediaCodecArr = {null};
            boolean zA = new org.libpag.d(handlerThread.getLooper()).a(new org.libpag.HardwareDecoder.a(mediaFormat, videoSurfaceA, mediaCodecArr), 2000L);
            handlerThread.quitSafely();
            if (!zA) {
                return null;
            }
            org.libpag.HardwareDecoder hardwareDecoder = new org.libpag.HardwareDecoder();
            hardwareDecoder.a = videoSurfaceA;
            hardwareDecoder.b = mediaCodecArr[0];
            return hardwareDecoder;
        } catch (java.lang.Error | java.lang.Exception e) {
            e.printStackTrace();
            f.getAndDecrement();
            return null;
        }
    }

    private int dequeueInputBuffer() {
        try {
            return this.b.dequeueInputBuffer(1000L);
        } catch (java.lang.Error | java.lang.Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    private int dequeueOutputBuffer() {
        try {
            return this.b.dequeueOutputBuffer(this.d, 1000L);
        } catch (java.lang.Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    private java.nio.ByteBuffer getInputBuffer(int i) {
        try {
            return this.b.getInputBuffer(i);
        } catch (java.lang.Error | java.lang.Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private org.libpag.VideoSurface getVideoSurface() {
        return this.a;
    }

    private int onDecodeFrame() {
        releaseOutputBuffer();
        try {
            int iDequeueOutputBuffer = dequeueOutputBuffer();
            if ((this.d.flags & 4) == 0) {
                if (iDequeueOutputBuffer >= 0) {
                    this.e = iDequeueOutputBuffer;
                }
                return this.e != -1 ? 0 : -1;
            }
            if (iDequeueOutputBuffer < 0) {
                return -3;
            }
            this.e = iDequeueOutputBuffer;
            return -3;
        } catch (java.lang.Exception e) {
            e.printStackTrace();
            return -2;
        }
    }

    private int onEndOfStream() {
        int iDequeueInputBuffer = dequeueInputBuffer();
        if (iDequeueInputBuffer >= 0) {
            return queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
        }
        return -1;
    }

    private void onFlush() {
        if (this.c) {
            return;
        }
        try {
            this.b.flush();
            this.d = new android.media.MediaCodec.BufferInfo();
            this.e = -1;
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
    }

    private void onRelease() {
        if (this.b == null) {
            return;
        }
        releaseOutputBuffer();
        try {
            this.b.stop();
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
        try {
            this.b.release();
        } catch (java.lang.Exception e2) {
            e2.printStackTrace();
        }
        this.b = null;
        this.a.a();
    }

    private boolean onRenderFrame() {
        int i = this.e;
        if (i == -1) {
            return false;
        }
        int iReleaseOutputBuffer = releaseOutputBuffer(i, true);
        this.e = -1;
        return iReleaseOutputBuffer == 0;
    }

    private int onSendBytes(java.nio.ByteBuffer byteBuffer, long j) {
        int iDequeueInputBuffer = dequeueInputBuffer();
        if (iDequeueInputBuffer < 0) {
            return -1;
        }
        java.nio.ByteBuffer inputBuffer = getInputBuffer(iDequeueInputBuffer);
        if (inputBuffer == null) {
            return -2;
        }
        inputBuffer.clear();
        byteBuffer.position(0);
        inputBuffer.put(byteBuffer);
        return queueInputBuffer(iDequeueInputBuffer, 0, byteBuffer.limit(), j, 0);
    }

    private long presentationTime() {
        return this.d.presentationTimeUs;
    }

    private int queueInputBuffer(int i, int i2, int i3, long j, int i4) throws android.media.MediaCodec.CryptoException {
        try {
            this.b.queueInputBuffer(i, i2, i3, j, i4);
            this.c = false;
            return 0;
        } catch (java.lang.Error | java.lang.Exception e) {
            e.printStackTrace();
            return -2;
        }
    }

    private void releaseOutputBuffer() {
        int i = this.e;
        if (i != -1) {
            releaseOutputBuffer(i, false);
            this.e = -1;
        }
    }

    private int releaseOutputBuffer(int i, boolean z) {
        try {
            this.b.releaseOutputBuffer(i, z);
            return 0;
        } catch (java.lang.Error | java.lang.Exception e) {
            e.printStackTrace();
            return -2;
        }
    }
}
