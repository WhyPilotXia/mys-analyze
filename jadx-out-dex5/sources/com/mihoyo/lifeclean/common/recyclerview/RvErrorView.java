package com.mihoyo.lifeclean.common.recyclerview;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class RvErrorView extends android.view.View implements com.mihoyo.lifeclean.common.recyclerview.a<java.lang.Object> {
    public static final int a = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RvErrorView(@D60.l android.content.Context context) {
        super(context);
        kotlin.jvm.internal.K.p(context, "context");
    }

    @Override // com.mihoyo.lifeclean.common.recyclerview.a
    public void d(@D60.l java.lang.Object obj, int i) {
        kotlin.jvm.internal.K.p(obj, "t");
    }

    @Override // com.mihoyo.lifeclean.common.recyclerview.a
    public int getTrackPos() {
        return com.mihoyo.lifeclean.common.recyclerview.a.C0101a.a(this);
    }

    @Override // com.mihoyo.lifeclean.common.recyclerview.a
    public void setNewTrackPosition(int i) {
        com.mihoyo.lifeclean.common.recyclerview.a.C0101a.b(this, i);
    }

    @Override // com.mihoyo.lifeclean.common.recyclerview.a
    public void setupPositionTopOffset(int i) {
        com.mihoyo.lifeclean.common.recyclerview.a.C0101a.c(this, i);
    }
}
