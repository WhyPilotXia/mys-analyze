package ws;

/* renamed from: ws.w, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1843w extends xs.AbstractC1873a {

    @D60.l
    public final java.lang.String[] e = {rs.C1539a.N};

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ky.N0 t(com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
        java.lang.String nickname;
        java.lang.String introduce;
        java.lang.String avatar;
        kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
        jsCallbackBean.setRetcode(0);
        java.util.Map data = jsCallbackBean.getData();
        Qq.e eVar = Qq.e.a;
        data.put("id", eVar.B());
        java.util.Map data2 = jsCallbackBean.getData();
        com.mihoyo.hyperion.user.entities.CommonUserInfo commonUserInfoD = eVar.D();
        if (commonUserInfoD == null || (nickname = commonUserInfoD.getNickname()) == null) {
            nickname = "";
        }
        data2.put("nickname", nickname);
        java.util.Map data3 = jsCallbackBean.getData();
        com.mihoyo.hyperion.user.entities.CommonUserInfo commonUserInfoD2 = eVar.D();
        if (commonUserInfoD2 == null || (introduce = commonUserInfoD2.getIntroduce()) == null) {
            introduce = "";
        }
        data3.put("introduce", introduce);
        java.util.Map data4 = jsCallbackBean.getData();
        com.mihoyo.hyperion.user.entities.CommonUserInfo commonUserInfoD3 = eVar.D();
        if (commonUserInfoD3 == null || (avatar = commonUserInfoD3.getAvatar()) == null) {
            avatar = "";
        }
        data4.put("avatar_url", avatar);
        java.util.Map data5 = jsCallbackBean.getData();
        com.mihoyo.hyperion.user.entities.CommonUserInfo commonUserInfoD4 = eVar.D();
        data5.put("gender", commonUserInfoD4 != null ? java.lang.Integer.valueOf(commonUserInfoD4.getGender()) : "");
        return Ky.N0.a;
    }

    @D60.l
    public java.lang.String[] b() {
        return this.e;
    }

    @Override // xs.AbstractC1873a
    public boolean o() {
        return true;
    }

    @Override // xs.AbstractC1873a
    public boolean q() {
        return true;
    }

    @Override // xs.AbstractC1873a
    public void r(@D60.l yu.f fVar, @D60.l yu.h hVar, @D60.l com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(jSParams, ht.c.e);
        xs.AbstractC1873a.i(this, fVar, jSParams, null, new kotlin.jvm.functions.Function1() { // from class: ws.v
            public final java.lang.Object invoke(java.lang.Object obj) {
                return ws.C1843w.t((com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
            }
        }, 4, null);
    }
}
