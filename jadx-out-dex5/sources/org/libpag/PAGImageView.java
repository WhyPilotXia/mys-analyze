package org.libpag;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class PAGImageView extends android.view.View implements org.libpag.PAGAnimator.Listener {
    private volatile int A;
    private volatile int B;
    android.graphics.Paint C;
    private volatile boolean D;
    private volatile boolean E;
    private java.util.concurrent.atomic.AtomicBoolean F;
    private boolean G;
    private org.libpag.PAGAnimator a;
    private float b;
    private final java.util.concurrent.atomic.AtomicBoolean c;
    protected volatile org.libpag.c.a d;
    private final java.lang.Object e;
    private volatile android.graphics.Bitmap f;
    private volatile android.graphics.Bitmap g;
    private volatile android.hardware.HardwareBuffer h;
    private volatile android.graphics.Bitmap i;
    private volatile android.hardware.HardwareBuffer j;
    private android.graphics.Matrix k;
    private final java.util.concurrent.ConcurrentHashMap l;
    private java.lang.String m;
    private org.libpag.PAGComposition n;
    private int o;
    private volatile android.graphics.Matrix p;
    private float q;
    private boolean r;
    private volatile boolean s;
    private int t;
    private int u;
    int v;
    long w;
    private final java.util.ArrayList x;
    private volatile int y;
    private volatile int z;

    public interface PAGImageViewListener {
        void onAnimationCancel(org.libpag.PAGImageView pAGImageView);

        void onAnimationEnd(org.libpag.PAGImageView pAGImageView);

        void onAnimationRepeat(org.libpag.PAGImageView pAGImageView);

        void onAnimationStart(org.libpag.PAGImageView pAGImageView);

        void onAnimationUpdate(org.libpag.PAGImageView pAGImageView);
    }

    static {
        B60.a.e("pag");
    }

    public PAGImageView(android.content.Context context) {
        super(context);
        this.b = 30.0f;
        this.c = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.d = new org.libpag.c.a();
        this.e = new java.lang.Object();
        this.l = new java.util.concurrent.ConcurrentHashMap();
        this.o = 2;
        this.q = 1.0f;
        this.r = false;
        this.s = false;
        this.u = 0;
        this.v = -1;
        this.w = 0L;
        this.x = new java.util.ArrayList();
        this.C = null;
        this.D = false;
        this.E = false;
        this.F = new java.util.concurrent.atomic.AtomicBoolean(true);
        this.G = false;
        e();
    }

    private static native int ContentVersion(org.libpag.PAGComposition pAGComposition);

    @java.lang.Deprecated
    public static long MaxDiskCache() {
        return org.libpag.PAGDiskCache.MaxDiskSize();
    }

    @java.lang.Deprecated
    public static void SetMaxDiskCache(long j) {
        org.libpag.PAGDiskCache.SetMaxDiskSize(j);
    }

    private void b() {
        org.libpag.PAGComposition pAGComposition;
        boolean z = false;
        if (this.s) {
            this.s = false;
            z = true;
        }
        if (this.m == null && (pAGComposition = this.n) != null) {
            int iContentVersion = ContentVersion(pAGComposition);
            int i = this.v;
            boolean z2 = (i < 0 || i == iContentVersion) ? z : true;
            this.v = iContentVersion;
            z = z2;
        }
        if (z) {
            this.l.clear();
            if (this.d.a()) {
                return;
            }
            org.libpag.PAGComposition pAGCompositionA = this.n;
            if (pAGCompositionA == null) {
                pAGCompositionA = a(this.m);
            }
            this.d.a(pAGCompositionA, this.y, this.z, this.b);
        }
    }

    private void c() {
        boolean z = this.D && isShown() && d();
        if (this.G == z) {
            return;
        }
        this.G = z;
        if (!z) {
            this.a.setDuration(0L);
            return;
        }
        org.libpag.PAGComposition pAGComposition = this.n;
        this.a.setDuration(pAGComposition != null ? pAGComposition.duration() : this.w);
        this.a.update();
    }

    private boolean d() {
        return this.y > 0 && this.z > 0;
    }

    private void e() {
        this.C = new android.graphics.Paint(6);
        this.a = org.libpag.PAGAnimator.a(getContext(), this);
    }

    private void g() {
        int i = this.o;
        if (i == 0) {
            return;
        }
        this.p = org.libpag.c.a(i, this.d.a, this.d.b, this.y, this.z);
    }

    private void h() {
        if (!this.d.b() && this.u == 0 && this.y > 0) {
            f();
        }
        if (this.d.b() && this.d.a()) {
            this.u = this.d.c();
        }
    }

    private void i() {
        synchronized (this.e) {
            try {
                this.f = null;
                this.g = null;
                this.i = null;
                if (this.h != null) {
                    this.h.close();
                    this.h = null;
                }
                if (this.j != null) {
                    this.j.close();
                    this.j = null;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    private void j() {
        if (a()) {
            this.d.d();
        }
    }

    public void addListener(org.libpag.PAGImageView.PAGImageViewListener pAGImageViewListener) {
        synchronized (this) {
            this.x.add(pAGImageViewListener);
        }
    }

    public boolean cacheAllFramesInMemory() {
        return this.r;
    }

    public int currentFrame() {
        return this.t;
    }

    public android.graphics.Bitmap currentImage() {
        return this.f;
    }

    public void f() {
        synchronized (this.d) {
            try {
                if (!this.d.b()) {
                    if (this.n == null) {
                        this.n = a(this.m);
                    }
                    if (this.d.a(this.n, this.y, this.z, this.b) && this.m != null) {
                        this.n = null;
                    }
                    if (!this.d.b()) {
                        return;
                    }
                }
                g();
                this.c.set(false);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public void finalize() throws java.lang.Throwable {
        super.finalize();
    }

    public boolean flush() {
        if (!this.d.b()) {
            f();
            if (!this.d.b()) {
                postInvalidate();
                return false;
            }
        }
        if (this.d.a()) {
            this.u = this.d.c();
        }
        int iA = org.libpag.c.a(this.a.progress(), this.u);
        this.t = iA;
        if (!a(iA)) {
            this.E = false;
            return false;
        }
        this.E = false;
        postInvalidate();
        return true;
    }

    public org.libpag.PAGComposition getComposition() {
        if (this.m != null) {
            return null;
        }
        return this.n;
    }

    public java.lang.String getPath() {
        return this.m;
    }

    public boolean isPlaying() {
        return this.a.isRunning();
    }

    public android.graphics.Matrix matrix() {
        return this.p;
    }

    public int numFrames() {
        h();
        return this.u;
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationCancel(org.libpag.PAGAnimator pAGAnimator) {
        java.util.ArrayList arrayList;
        synchronized (this) {
            arrayList = new java.util.ArrayList(this.x);
        }
        java.util.Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((org.libpag.PAGImageView.PAGImageViewListener) it.next()).onAnimationCancel(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationEnd(org.libpag.PAGAnimator pAGAnimator) {
        java.util.ArrayList arrayList;
        synchronized (this) {
            arrayList = new java.util.ArrayList(this.x);
        }
        java.util.Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((org.libpag.PAGImageView.PAGImageViewListener) it.next()).onAnimationEnd(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationRepeat(org.libpag.PAGAnimator pAGAnimator) {
        java.util.ArrayList arrayList;
        synchronized (this) {
            arrayList = new java.util.ArrayList(this.x);
        }
        java.util.Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((org.libpag.PAGImageView.PAGImageViewListener) it.next()).onAnimationRepeat(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationStart(org.libpag.PAGAnimator pAGAnimator) {
        java.util.ArrayList arrayList;
        synchronized (this) {
            arrayList = new java.util.ArrayList(this.x);
        }
        java.util.Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((org.libpag.PAGImageView.PAGImageViewListener) it.next()).onAnimationStart(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationUpdate(org.libpag.PAGAnimator pAGAnimator) {
        java.util.ArrayList arrayList;
        org.libpag.PAGComposition pAGComposition;
        if (this.D) {
            if (this.G && (pAGComposition = this.n) != null) {
                pAGAnimator.setDuration(pAGComposition.duration());
            }
            flush();
            synchronized (this) {
                arrayList = new java.util.ArrayList(this.x);
            }
            java.util.Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((org.libpag.PAGImageView.PAGImageViewListener) it.next()).onAnimationUpdate(this);
            }
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        this.D = true;
        super.onAttachedToWindow();
        c();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        this.D = false;
        super.onDetachedFromWindow();
        c();
        this.d.e();
        if (this.a.isRunning()) {
            i();
        }
        this.l.clear();
        this.v = -1;
        this.s = false;
        this.c.set(false);
    }

    @Override // android.view.View
    public void onDraw(android.graphics.Canvas canvas) {
        if (this.c.get() || this.f == null || this.f.isRecycled()) {
            return;
        }
        super.onDraw(canvas);
        int saveCount = canvas.getSaveCount();
        canvas.save();
        android.graphics.Matrix matrix = this.k;
        if (matrix != null) {
            canvas.concat(matrix);
        }
        if (this.p != null) {
            canvas.concat(this.p);
        }
        try {
            canvas.drawBitmap(this.f, 0.0f, 0.0f, this.C);
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
        canvas.restoreToCount(saveCount);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.c.set(true);
        this.d.e();
        this.A = i;
        this.B = i2;
        this.y = (int) (this.q * i);
        this.z = (int) (this.q * i2);
        i();
        this.E = true;
        c();
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        c();
    }

    public void pause() {
        this.a.cancel();
    }

    public void play() {
        this.a.a();
    }

    public void removeListener(org.libpag.PAGImageView.PAGImageViewListener pAGImageViewListener) {
        synchronized (this) {
            this.x.remove(pAGImageViewListener);
        }
    }

    public float renderScale() {
        return this.q;
    }

    public int repeatCount() {
        return this.a.repeatCount();
    }

    public int scaleMode() {
        return this.o;
    }

    public void setCacheAllFramesInMemory(boolean z) {
        this.s = z != this.r;
        this.r = z;
    }

    public void setComposition(org.libpag.PAGComposition pAGComposition) {
        setComposition(pAGComposition, 30.0f);
    }

    public void setCurrentFrame(int i) {
        int i2;
        h();
        if (this.u == 0 || !this.d.b() || i < 0 || i >= (i2 = this.u)) {
            return;
        }
        this.t = i;
        this.a.setProgress(org.libpag.c.a(i, i2));
        this.a.update();
    }

    public void setMatrix(android.graphics.Matrix matrix) {
        this.p = matrix;
        this.o = 0;
        if (d()) {
            postInvalidate();
        }
    }

    public boolean setPath(java.lang.String str) {
        return setPath(str, 30.0f);
    }

    public void setPathAsync(java.lang.String str, org.libpag.PAGFile.LoadListener loadListener) {
        setPathAsync(str, 30.0f, loadListener);
    }

    public void setRenderScale(float f) {
        if (this.q == f) {
            return;
        }
        if (f < 0.0f || f > 1.0f) {
            f = 1.0f;
        }
        this.q = f;
        this.y = (int) (this.A * f);
        this.z = (int) (this.B * f);
        g();
        if (f < 1.0f) {
            android.graphics.Matrix matrix = new android.graphics.Matrix();
            this.k = matrix;
            float f2 = 1.0f / f;
            matrix.setScale(f2, f2);
        }
    }

    public void setRepeatCount(int i) {
        this.a.setRepeatCount(i);
    }

    public void setScaleMode(int i) {
        if (i == this.o) {
            return;
        }
        this.o = i;
        if (!d()) {
            this.p = null;
        } else {
            g();
            postInvalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(java.lang.String str, float f, org.libpag.PAGFile.LoadListener loadListener) {
        setPath(str, f);
        if (loadListener != null) {
            loadListener.onLoad((org.libpag.PAGFile) this.n);
        }
    }

    public void setComposition(org.libpag.PAGComposition pAGComposition, float f) {
        a((java.lang.String) null, pAGComposition, f);
    }

    public boolean setPath(java.lang.String str, float f) {
        org.libpag.PAGComposition pAGCompositionA = a(str);
        a(str, pAGCompositionA, f);
        return pAGCompositionA != null;
    }

    public void setPathAsync(final java.lang.String str, final float f, final org.libpag.PAGFile.LoadListener loadListener) {
        org.libpag.NativeTask.Run(new java.lang.Runnable() { // from class: org.libpag.f
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a(str, f, loadListener);
            }
        });
    }

    private org.libpag.PAGComposition a(java.lang.String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("assets://")) {
            return org.libpag.PAGFile.Load(getContext().getAssets(), str.substring(9));
        }
        return org.libpag.PAGFile.Load(str);
    }

    private void a(java.lang.String str, org.libpag.PAGComposition pAGComposition, float f) {
        this.c.set(true);
        this.d.e();
        this.b = f;
        this.p = null;
        i();
        this.m = str;
        this.n = pAGComposition;
        this.t = 0;
        this.a.setProgress(pAGComposition == null ? 0.0d : pAGComposition.getProgress());
        org.libpag.PAGComposition pAGComposition2 = this.n;
        long jDuration = pAGComposition2 == null ? 0L : pAGComposition2.duration();
        this.w = jDuration;
        if (this.G) {
            this.a.setDuration(jDuration);
        }
        this.a.update();
    }

    private boolean a() {
        if (this.d.b() && this.d.a()) {
            this.u = this.d.c();
        }
        return this.l.size() == this.u;
    }

    public PAGImageView(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 30.0f;
        this.c = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.d = new org.libpag.c.a();
        this.e = new java.lang.Object();
        this.l = new java.util.concurrent.ConcurrentHashMap();
        this.o = 2;
        this.q = 1.0f;
        this.r = false;
        this.s = false;
        this.u = 0;
        this.v = -1;
        this.w = 0L;
        this.x = new java.util.ArrayList();
        this.C = null;
        this.D = false;
        this.E = false;
        this.F = new java.util.concurrent.atomic.AtomicBoolean(true);
        this.G = false;
        e();
    }

    private boolean a(int i) {
        android.hardware.HardwareBuffer hardwareBuffer;
        android.graphics.Bitmap bitmap;
        if (!this.d.b() || this.c.get()) {
            return false;
        }
        b();
        j();
        android.graphics.Bitmap bitmap2 = (android.graphics.Bitmap) this.l.get(java.lang.Integer.valueOf(i));
        if (bitmap2 != null) {
            this.f = bitmap2;
            return true;
        }
        if (this.c.get() || !this.d.a()) {
            return false;
        }
        if (!this.E && !this.d.a(i)) {
            return true;
        }
        synchronized (this.e) {
            try {
                if (this.g == null || this.r) {
                    android.util.Pair pairA = org.libpag.a.a(this.d.a, this.d.b, false);
                    java.lang.Object obj = pairA.first;
                    if (obj == null) {
                        return false;
                    }
                    this.g = (android.graphics.Bitmap) obj;
                    this.h = (android.hardware.HardwareBuffer) pairA.second;
                }
                if (this.g == null) {
                    return false;
                }
                if (!this.r) {
                    if (this.i == null) {
                        android.util.Pair pairA2 = org.libpag.a.a(this.d.a, this.d.b, false);
                        if (pairA2.first == null) {
                            return false;
                        }
                        this.j = (android.hardware.HardwareBuffer) pairA2.second;
                        this.i = (android.graphics.Bitmap) pairA2.first;
                    }
                    if (this.F.get()) {
                        bitmap = this.g;
                        hardwareBuffer = this.h;
                    } else {
                        bitmap = this.i;
                        hardwareBuffer = this.j;
                    }
                    this.F.set(!r5.get());
                } else {
                    hardwareBuffer = this.h;
                    bitmap = this.g;
                }
                if (hardwareBuffer != null) {
                    if (!this.d.a(i, hardwareBuffer)) {
                        return false;
                    }
                } else {
                    if (!this.d.a(bitmap, i)) {
                        return false;
                    }
                    bitmap.prepareToDraw();
                }
                this.f = bitmap;
                if (this.r && this.f != null) {
                    this.l.put(java.lang.Integer.valueOf(i), this.f);
                }
                return true;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public PAGImageView(android.content.Context context, android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = 30.0f;
        this.c = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.d = new org.libpag.c.a();
        this.e = new java.lang.Object();
        this.l = new java.util.concurrent.ConcurrentHashMap();
        this.o = 2;
        this.q = 1.0f;
        this.r = false;
        this.s = false;
        this.u = 0;
        this.v = -1;
        this.w = 0L;
        this.x = new java.util.ArrayList();
        this.C = null;
        this.D = false;
        this.E = false;
        this.F = new java.util.concurrent.atomic.AtomicBoolean(true);
        this.G = false;
        e();
    }
}
