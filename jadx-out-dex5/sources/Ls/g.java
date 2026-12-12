package ls;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class g {
    public static final int d = 8;

    @D60.l
    public final com.luck.picture.lib.entity.LocalMedia a;

    @D60.l
    public ls.q b;

    @D60.l
    public java.lang.String c;

    public g(@D60.l com.luck.picture.lib.entity.LocalMedia localMedia) {
        kotlin.jvm.internal.K.p(localMedia, "localMedia");
        this.a = localMedia;
        this.b = ls.q.LOCAL;
        this.c = "";
        java.lang.String uploadImgUrl = localMedia.getUploadImgUrl();
        if (uploadImgUrl == null || uploadImgUrl.length() == 0) {
            return;
        }
        this.b = ls.q.SUCCESS;
    }

    public static /* synthetic */ ls.g c(ls.g gVar, com.luck.picture.lib.entity.LocalMedia localMedia, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            localMedia = gVar.a;
        }
        return gVar.b(localMedia);
    }

    @D60.l
    public final com.luck.picture.lib.entity.LocalMedia a() {
        return this.a;
    }

    @D60.l
    public final ls.g b(@D60.l com.luck.picture.lib.entity.LocalMedia localMedia) {
        kotlin.jvm.internal.K.p(localMedia, "localMedia");
        return new ls.g(localMedia);
    }

    @D60.l
    public final com.luck.picture.lib.entity.LocalMedia d() {
        return this.a;
    }

    @D60.l
    public final java.lang.String e() {
        return this.c;
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ls.g) && kotlin.jvm.internal.K.g(this.a, ((ls.g) obj).a);
    }

    @D60.l
    public final ls.q f() {
        return this.b;
    }

    public final void g(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.c = str;
    }

    public final void h(@D60.l ls.q qVar) {
        kotlin.jvm.internal.K.p(qVar, "<set-?>");
        this.b = qVar;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @D60.l
    public java.lang.String toString() {
        return "ImageSelectBean(localMedia=" + this.a + ")";
    }
}
