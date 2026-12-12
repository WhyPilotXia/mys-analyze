package nt;

/* renamed from: nt.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1214c {
    @D60.m
    public static final W00.T a(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "<this>");
        return c(context);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x000e, code lost:
    
        r2 = null;
     */
    @D60.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final androidx.lifecycle.K b(@D60.l android.content.Context context) {
        android.content.ContextWrapper contextWrapper;
        kotlin.jvm.internal.K.p(context, "<this>");
        if (context instanceof android.content.ContextWrapper) {
            contextWrapper = (android.content.ContextWrapper) context;
            while (contextWrapper != null) {
                if (contextWrapper instanceof androidx.lifecycle.K) {
                    return (androidx.lifecycle.K) contextWrapper;
                }
                android.content.Context baseContext = contextWrapper.getBaseContext();
                if (baseContext instanceof android.content.ContextWrapper) {
                    contextWrapper = (android.content.ContextWrapper) baseContext;
                }
            }
            return null;
        }
        contextWrapper = null;
    }

    @D60.m
    public static final W00.T c(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "<this>");
        androidx.lifecycle.K kB = b(context);
        if (kB != null) {
            return androidx.lifecycle.L.a(kB);
        }
        return null;
    }
}
