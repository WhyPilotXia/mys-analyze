package org.libpag;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class PAGFile extends org.libpag.PAGComposition {

    public interface LoadListener {
        void onLoad(org.libpag.PAGFile pAGFile);
    }

    static {
        B60.a.e("pag");
        nativeInit();
    }

    private PAGFile(long j) {
        super(j);
    }

    public static org.libpag.PAGFile Load(java.lang.String str) throws java.lang.Throwable {
        if (android.text.TextUtils.isEmpty(str) || !(str.startsWith("http://") || str.startsWith("https://"))) {
            return LoadFromPath(str);
        }
        byte[] bArrA = org.libpag.b.a(str);
        if (bArrA == null) {
            return null;
        }
        return LoadFromBytes(bArrA, bArrA.length, str);
    }

    public static void LoadAsync(final java.lang.String str, final org.libpag.PAGFile.LoadListener loadListener) {
        org.libpag.NativeTask.Run(new java.lang.Runnable() { // from class: org.libpag.e
            @Override // java.lang.Runnable
            public final void run() throws java.lang.Throwable {
                org.libpag.PAGFile.a(str, loadListener);
            }
        });
    }

    private static native org.libpag.PAGFile LoadFromAssets(android.content.res.AssetManager assetManager, java.lang.String str);

    private static native org.libpag.PAGFile LoadFromBytes(byte[] bArr, int i, java.lang.String str);

    private static native org.libpag.PAGFile LoadFromPath(java.lang.String str);

    public static native int MaxSupportedTagLevel();

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(java.lang.String str, org.libpag.PAGFile.LoadListener loadListener) throws java.lang.Throwable {
        org.libpag.PAGFile pAGFileLoad = Load(str);
        if (loadListener != null) {
            loadListener.onLoad(pAGFileLoad);
        }
    }

    private static final native void nativeInit();

    public native org.libpag.PAGFile copyOriginal();

    public native int[] getEditableIndices(int i);

    public native org.libpag.PAGLayer[] getLayersByEditableIndex(int i, int i2);

    public native org.libpag.PAGText getTextData(int i);

    public native void nativeReplaceImage(int i, long j);

    public native void nativeReplaceImageByName(java.lang.String str, long j);

    public native int numImages();

    public native int numTexts();

    public native int numVideos();

    public native java.lang.String path();

    public void replaceImage(int i, org.libpag.PAGImage pAGImage) {
        if (pAGImage == null) {
            nativeReplaceImage(i, 0L);
        } else {
            nativeReplaceImage(i, pAGImage.nativeContext);
        }
    }

    public void replaceImageByName(java.lang.String str, org.libpag.PAGImage pAGImage) {
        if (pAGImage == null) {
            nativeReplaceImageByName(str, 0L);
        } else {
            nativeReplaceImageByName(str, pAGImage.nativeContext);
        }
    }

    public native void replaceText(int i, org.libpag.PAGText pAGText);

    public native void setDuration(long j);

    public native void setTimeStretchMode(int i);

    public native int tagLevel();

    public native int timeStretchMode();

    public static org.libpag.PAGFile Load(byte[] bArr) {
        return LoadFromBytes(bArr, bArr.length, "");
    }

    public static org.libpag.PAGFile Load(android.content.res.AssetManager assetManager, java.lang.String str) {
        return LoadFromAssets(assetManager, str);
    }
}
