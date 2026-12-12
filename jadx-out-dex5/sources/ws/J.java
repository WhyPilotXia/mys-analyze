package ws;

@kotlin.jvm.internal.r0({"SMAP\nOnClickImgMethodImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnClickImgMethodImpl.kt\ncom/mihoyo/hyperion/web2/jsBridge/OnClickImgMethodImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,46:1\n1869#2,2:47\n*S KotlinDebug\n*F\n+ 1 OnClickImgMethodImpl.kt\ncom/mihoyo/hyperion/web2/jsBridge/OnClickImgMethodImpl\n*L\n20#1:47,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class J extends xs.AbstractC1873a {

    @D60.l
    public final java.lang.String[] e = {rs.C1539a.A};

    @D60.l
    public java.lang.String[] b() {
        return this.e;
    }

    @Override // xs.AbstractC1873a
    public void r(@D60.l yu.f fVar, @D60.l yu.h hVar, @D60.l com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(jSParams, ht.c.e);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (com.mihoyo.hyperion.web2.bean.ImageListItemBean imageListItemBean : jSParams.getOptPayload().getImage_list()) {
            java.lang.String url = imageListItemBean.getUrl();
            java.lang.String url2 = imageListItemBean.getUrl();
            long jZ0 = 0;
            if (!JA.P.O3(imageListItemBean.getSize())) {
                jZ0 = Re.P.Z0(imageListItemBean.getSize(), 0L, 1, (java.lang.Object) null);
            }
            arrayList.add(new com.draggable.library.extension.entities.DraggableImageInfo(url, url2, (hd.n) null, jZ0, true, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 0, 0, 0, false, (java.lang.String) null, Ie.p.a.b(imageListItemBean.getUrl(), new Ie.p.a.a.d()), 8164, (kotlin.jvm.internal.DefaultConstructorMarker) null));
        }
        android.app.Activity activityHostActivity = hVar.hostActivity();
        if (activityHostActivity != null) {
            com.draggable.library.extension.ImagesViewerActivity.a.b(com.draggable.library.extension.ImagesViewerActivity.e, activityHostActivity, arrayList, jSParams.getOptPayload().getIndex(), (java.lang.String) null, (java.lang.String) null, false, false, (java.lang.String) null, (android.os.Bundle) null, false, (android.os.Bundle) null, 2040, (java.lang.Object) null);
        }
    }
}
