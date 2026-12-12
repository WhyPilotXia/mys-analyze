package is;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class m implements com.mihoyo.hyperion.kit.widget.IconLoopView.c {
    public static final int b = 8;

    @D60.l
    public final java.util.List<java.lang.String> a;

    public m(@D60.l java.util.List<java.lang.String> list) {
        kotlin.jvm.internal.K.p(list, "avatarList");
        this.a = list;
    }

    public void a(@D60.l android.view.View view, int i) {
        kotlin.jvm.internal.K.p(view, "view");
        if (i < 0 || this.a.size() <= i || !(view instanceof com.mihoyo.hyperion.views.postcard.view.VillaAvatarIconView)) {
            return;
        }
        java.lang.String str = this.a.get(i);
        try {
            if (str.length() == 0) {
                ((com.mihoyo.hyperion.views.postcard.view.VillaAvatarIconView) view).getIconView().setBackgroundResource(Lj.b.h.uj);
                return;
            }
            android.content.Context context = ((com.mihoyo.hyperion.views.postcard.view.VillaAvatarIconView) view).getContext();
            kotlin.jvm.internal.K.o(context, "getContext(...)");
            android.app.Activity activityC = Re.p.c(context);
            if (activityC == null || !(activityC.isFinishing() || activityC.isDestroyed())) {
                kotlin.jvm.internal.K.m(com.bumptech.glide.c.F(view).E(str).l1(((com.mihoyo.hyperion.views.postcard.view.VillaAvatarIconView) view).getIconView()));
            }
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
            Ky.N0 n0 = Ky.N0.a;
        }
    }

    public int b() {
        return this.a.size();
    }

    @D60.l
    public android.view.View c(@D60.l android.view.ViewGroup viewGroup) {
        kotlin.jvm.internal.K.p(viewGroup, "parent");
        android.content.Context context = viewGroup.getContext();
        kotlin.jvm.internal.K.o(context, "getContext(...)");
        return new com.mihoyo.hyperion.views.postcard.view.VillaAvatarIconView(context);
    }
}
