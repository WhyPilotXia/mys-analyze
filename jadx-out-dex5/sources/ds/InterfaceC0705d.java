package ds;

/* renamed from: ds.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface InterfaceC0705d {

    /* renamed from: ds.d$a */
    public static final class a {
        public static /* synthetic */ void a(ds.InterfaceC0705d interfaceC0705d, java.lang.String str, ds.EnumC0703c enumC0703c, com.mihoyo.hyperion.model.bean.Certification.VerifyType verifyType, int i, int i2, boolean z, java.lang.String str2, boolean z2, int i3, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshUserAvatar");
            }
            interfaceC0705d.a(str, enumC0703c, (i3 & 4) != 0 ? null : verifyType, (i3 & 8) != 0 ? 0 : i, (i3 & 16) != 0 ? -1 : i2, (i3 & 32) != 0 ? false : z, (i3 & 64) != 0 ? null : str2, (i3 & 128) != 0 ? false : z2);
        }
    }

    void a(@D60.l java.lang.String str, @D60.l ds.EnumC0703c enumC0703c, @D60.m com.mihoyo.hyperion.model.bean.Certification.VerifyType verifyType, int i, @i.n int i2, boolean z, @D60.m java.lang.String str2, boolean z2);
}
