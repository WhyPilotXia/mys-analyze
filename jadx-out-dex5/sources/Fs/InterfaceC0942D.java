package fs;

/* renamed from: fs.D, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface InterfaceC0942D {

    /* renamed from: fs.D$a */
    public static final class a {
        public static /* synthetic */ void a(fs.InterfaceC0942D interfaceC0942D, com.mihoyo.hyperion.views.common.pagestatus.h hVar, android.view.ViewGroup viewGroup, android.view.ViewGroup.LayoutParams layoutParams, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: build");
            }
            if ((i & 4) != 0) {
                layoutParams = null;
            }
            interfaceC0942D.u(hVar, viewGroup, layoutParams);
        }
    }

    void h(@D60.m android.view.View view, @D60.m com.mihoyo.hyperion.views.common.pagestatus.h<?> hVar, @D60.m com.mihoyo.hyperion.views.common.pagestatus.h<?> hVar2);

    void setEnabled(boolean z);

    void u(@D60.l com.mihoyo.hyperion.views.common.pagestatus.h<?> hVar, @D60.l android.view.ViewGroup viewGroup, @D60.m android.view.ViewGroup.LayoutParams layoutParams);
}
