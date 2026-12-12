package org.libpag;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class PAGView extends android.view.TextureView implements android.view.TextureView.SurfaceTextureListener, B60.d, org.libpag.PAGAnimator.Listener {
    private android.view.TextureView.SurfaceTextureListener a;
    private org.libpag.PAGPlayer b;
    private org.libpag.PAGSurface c;
    private org.libpag.PAGAnimator d;
    private java.lang.String e;
    private boolean f;
    private android.opengl.EGLContext g;
    private java.util.ArrayList h;
    private java.util.ArrayList i;
    private boolean j;

    @java.lang.Deprecated
    public interface PAGFlushListener {
        void onFlush();
    }

    public interface PAGViewListener {
        void onAnimationCancel(org.libpag.PAGView pAGView);

        void onAnimationEnd(org.libpag.PAGView pAGView);

        void onAnimationRepeat(org.libpag.PAGView pAGView);

        void onAnimationStart(org.libpag.PAGView pAGView);

        void onAnimationUpdate(org.libpag.PAGView pAGView);
    }

    public class a implements java.lang.Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zIsOpaque = org.libpag.PAGView.this.isOpaque();
            org.libpag.PAGView.this.setOpaque(!zIsOpaque);
            org.libpag.PAGView.this.setOpaque(zIsOpaque);
        }
    }

    public class b implements java.lang.Runnable {
        final /* synthetic */ android.graphics.SurfaceTexture a;

        public b(android.graphics.SurfaceTexture surfaceTexture) {
            this.a = surfaceTexture;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.release();
        }
    }

    public class c implements java.lang.Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            java.util.ArrayList arrayList;
            synchronized (org.libpag.PAGView.this) {
                arrayList = new java.util.ArrayList(org.libpag.PAGView.this.i);
            }
            java.util.Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((org.libpag.PAGView.PAGFlushListener) it.next()).onFlush();
            }
        }
    }

    public PAGView(android.content.Context context) {
        super(context);
        this.e = "";
        this.f = false;
        this.g = null;
        this.h = new java.util.ArrayList();
        this.i = new java.util.ArrayList();
        this.j = false;
        b();
    }

    private void b() {
        B60.b.a().b(this);
        setOpaque(false);
        this.b = new org.libpag.PAGPlayer();
        setSurfaceTextureListener(this);
        this.d = org.libpag.PAGAnimator.a(getContext(), this);
    }

    private void c() {
        post(new org.libpag.PAGView.a());
    }

    public void addListener(org.libpag.PAGView.PAGViewListener pAGViewListener) {
        synchronized (this) {
            this.h.add(pAGViewListener);
        }
    }

    @java.lang.Deprecated
    public void addPAGFlushListener(org.libpag.PAGView.PAGFlushListener pAGFlushListener) {
        synchronized (this) {
            this.i.add(pAGFlushListener);
        }
    }

    public boolean cacheEnabled() {
        return this.b.cacheEnabled();
    }

    public float cacheScale() {
        return this.b.cacheScale();
    }

    public long currentFrame() {
        return this.b.currentFrame();
    }

    public long duration() {
        return this.b.duration();
    }

    public boolean flush() {
        return this.b.flush();
    }

    public void freeCache() {
        org.libpag.PAGSurface pAGSurface = this.c;
        if (pAGSurface != null) {
            pAGSurface.freeCache();
        }
    }

    public android.graphics.RectF getBounds(org.libpag.PAGLayer pAGLayer) {
        return pAGLayer != null ? this.b.getBounds(pAGLayer) : new android.graphics.RectF();
    }

    public org.libpag.PAGComposition getComposition() {
        return this.b.getComposition();
    }

    public org.libpag.PAGLayer[] getLayersUnderPoint(float f, float f2) {
        return this.b.getLayersUnderPoint(f, f2);
    }

    public java.lang.String getPath() {
        return this.e;
    }

    public double getProgress() {
        return this.b.getProgress();
    }

    public boolean isPlaying() {
        return this.d.isRunning();
    }

    public boolean isSync() {
        return this.d.isSync();
    }

    public android.graphics.Bitmap makeSnapshot() {
        org.libpag.PAGSurface pAGSurface = this.c;
        if (pAGSurface != null) {
            return pAGSurface.makeSnapshot();
        }
        return null;
    }

    public android.graphics.Matrix matrix() {
        return this.b.matrix();
    }

    public float maxFrameRate() {
        return this.b.maxFrameRate();
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationCancel(org.libpag.PAGAnimator pAGAnimator) {
        java.util.ArrayList arrayList;
        synchronized (this) {
            arrayList = new java.util.ArrayList(this.h);
        }
        java.util.Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((org.libpag.PAGView.PAGViewListener) it.next()).onAnimationCancel(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationEnd(org.libpag.PAGAnimator pAGAnimator) {
        java.util.ArrayList arrayList;
        synchronized (this) {
            arrayList = new java.util.ArrayList(this.h);
        }
        java.util.Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((org.libpag.PAGView.PAGViewListener) it.next()).onAnimationEnd(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationRepeat(org.libpag.PAGAnimator pAGAnimator) {
        java.util.ArrayList arrayList;
        synchronized (this) {
            arrayList = new java.util.ArrayList(this.h);
        }
        java.util.Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((org.libpag.PAGView.PAGViewListener) it.next()).onAnimationRepeat(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationStart(org.libpag.PAGAnimator pAGAnimator) {
        java.util.ArrayList arrayList;
        synchronized (this) {
            arrayList = new java.util.ArrayList(this.h);
        }
        java.util.Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((org.libpag.PAGView.PAGViewListener) it.next()).onAnimationStart(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationUpdate(org.libpag.PAGAnimator pAGAnimator) {
        java.util.ArrayList arrayList;
        this.b.setProgress(pAGAnimator.progress());
        synchronized (this) {
            try {
                if (this.f) {
                    if (this.j) {
                        pAGAnimator.setDuration(this.b.duration());
                    }
                    if (flush()) {
                        c();
                    }
                    synchronized (this) {
                        arrayList = new java.util.ArrayList(this.h);
                    }
                    java.util.Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((org.libpag.PAGView.PAGViewListener) it.next()).onAnimationUpdate(this);
                    }
                    if (this.i.isEmpty()) {
                        return;
                    }
                    post(new org.libpag.PAGView.c());
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        this.f = true;
        super.onAttachedToWindow();
        a();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        this.f = false;
        super.onDetachedFromWindow();
        org.libpag.PAGSurface pAGSurface = this.c;
        if (pAGSurface != null) {
            pAGSurface.release();
            this.c = null;
        }
        a();
    }

    @Override // B60.d
    public void onResume() {
        if (this.j) {
            setVisibility(4);
            setVisibility(0);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(android.graphics.SurfaceTexture surfaceTexture, int i, int i2) {
        org.libpag.PAGSurface pAGSurface = this.c;
        if (pAGSurface != null) {
            pAGSurface.release();
            this.c = null;
        }
        org.libpag.PAGSurface pAGSurfaceFromSurfaceTexture = org.libpag.PAGSurface.FromSurfaceTexture(surfaceTexture, this.g);
        this.c = pAGSurfaceFromSurfaceTexture;
        this.b.setSurface(pAGSurfaceFromSurfaceTexture);
        org.libpag.PAGSurface pAGSurface2 = this.c;
        if (pAGSurface2 == null) {
            return;
        }
        pAGSurface2.clearAll();
        this.d.update();
        android.view.TextureView.SurfaceTextureListener surfaceTextureListener = this.a;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureAvailable(surfaceTexture, i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(android.graphics.SurfaceTexture surfaceTexture) {
        this.b.setSurface(null);
        android.view.TextureView.SurfaceTextureListener surfaceTextureListener = this.a;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureDestroyed(surfaceTexture);
        }
        org.libpag.PAGSurface pAGSurface = this.c;
        if (pAGSurface != null) {
            pAGSurface.freeCache();
        }
        post(new org.libpag.PAGView.b(surfaceTexture));
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(android.graphics.SurfaceTexture surfaceTexture, int i, int i2) {
        org.libpag.PAGSurface pAGSurface = this.c;
        if (pAGSurface != null) {
            pAGSurface.updateSize();
            this.c.clearAll();
            this.d.update();
        }
        android.view.TextureView.SurfaceTextureListener surfaceTextureListener = this.a;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureSizeChanged(surfaceTexture, i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(android.graphics.SurfaceTexture surfaceTexture) {
        android.view.TextureView.SurfaceTextureListener surfaceTextureListener = this.a;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        a();
    }

    public void pause() {
        this.d.cancel();
    }

    public void play() {
        this.b.prepare();
        this.d.a();
    }

    public void removeListener(org.libpag.PAGView.PAGViewListener pAGViewListener) {
        synchronized (this) {
            this.h.remove(pAGViewListener);
        }
    }

    @java.lang.Deprecated
    public void removePAGFlushListener(org.libpag.PAGView.PAGFlushListener pAGFlushListener) {
        synchronized (this) {
            this.i.remove(pAGFlushListener);
        }
    }

    public int repeatCount() {
        return this.d.repeatCount();
    }

    public int scaleMode() {
        return this.b.scaleMode();
    }

    @Override // android.view.TextureView, android.view.View
    public void setBackgroundDrawable(android.graphics.drawable.Drawable drawable) {
    }

    public void setCacheEnabled(boolean z) {
        this.b.setCacheEnabled(z);
    }

    public void setCacheScale(float f) {
        this.b.setCacheScale(f);
    }

    public void setComposition(org.libpag.PAGComposition pAGComposition) {
        this.e = null;
        this.b.setComposition(pAGComposition);
        this.d.setProgress(this.b.getProgress());
        if (this.j) {
            this.d.setDuration(this.b.duration());
        }
    }

    public void setMatrix(android.graphics.Matrix matrix) {
        this.b.setMatrix(matrix);
    }

    public void setMaxFrameRate(float f) {
        this.b.setMaxFrameRate(f);
    }

    public boolean setPath(java.lang.String str) {
        org.libpag.PAGFile pAGFileLoad = (str == null || !str.startsWith("assets://")) ? org.libpag.PAGFile.Load(str) : org.libpag.PAGFile.Load(getContext().getAssets(), str.substring(9));
        setComposition(pAGFileLoad);
        this.e = str;
        return pAGFileLoad != null;
    }

    public void setPathAsync(final java.lang.String str, final org.libpag.PAGFile.LoadListener loadListener) {
        org.libpag.NativeTask.Run(new java.lang.Runnable() { // from class: org.libpag.g
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a(str, loadListener);
            }
        });
    }

    public void setProgress(double d) {
        this.b.setProgress(d);
        this.d.setProgress(this.b.getProgress());
        this.d.update();
    }

    public void setRepeatCount(int i) {
        this.d.setRepeatCount(i);
    }

    public void setScaleMode(int i) {
        this.b.setScaleMode(i);
    }

    @Override // android.view.TextureView
    public void setSurfaceTextureListener(android.view.TextureView.SurfaceTextureListener surfaceTextureListener) {
        if (surfaceTextureListener == this) {
            super.setSurfaceTextureListener(surfaceTextureListener);
        } else {
            this.a = surfaceTextureListener;
        }
    }

    public void setSync(boolean z) {
        this.d.setSync(z);
    }

    public void setUseDiskCache(boolean z) {
        this.b.setUseDiskCache(z);
    }

    public void setVideoEnabled(boolean z) {
        this.b.setVideoEnabled(z);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        a();
    }

    public void stop() {
        this.d.cancel();
    }

    public boolean useDiskCache() {
        return this.b.useDiskCache();
    }

    public boolean videoEnabled() {
        return this.b.videoEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(java.lang.String str, org.libpag.PAGFile.LoadListener loadListener) {
        setPath(str);
        if (loadListener != null) {
            loadListener.onLoad((org.libpag.PAGFile) this.b.getComposition());
        }
    }

    private void a() {
        boolean z = this.f && isShown();
        if (this.j == z) {
            return;
        }
        this.j = z;
        if (z) {
            this.d.setDuration(this.b.duration());
            this.d.update();
        } else {
            this.d.setDuration(0L);
        }
    }

    public PAGView(android.content.Context context, android.opengl.EGLContext eGLContext) {
        super(context);
        this.e = "";
        this.f = false;
        this.g = null;
        this.h = new java.util.ArrayList();
        this.i = new java.util.ArrayList();
        this.j = false;
        this.g = eGLContext;
        b();
    }

    public PAGView(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = "";
        this.f = false;
        this.g = null;
        this.h = new java.util.ArrayList();
        this.i = new java.util.ArrayList();
        this.j = false;
        b();
    }

    public PAGView(android.content.Context context, android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = "";
        this.f = false;
        this.g = null;
        this.h = new java.util.ArrayList();
        this.i = new java.util.ArrayList();
        this.j = false;
        b();
    }
}
