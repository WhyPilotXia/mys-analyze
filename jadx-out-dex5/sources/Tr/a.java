package Tr;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class a implements Sr.a {
    public static final int a = 0;

    @Override // Sr.a
    public void a(@D60.l android.content.Context context, @D60.l Sr.d dVar) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(dVar, ht.c.e);
        if (dVar.p()) {
            com.bytedance.playerkit.utils.L.ENABLE_LOG = true;
            com.ss.mediakit.medialoader.AVMDLLog.turnOn(1, 1);
            com.ss.bduploader.BDUploadUtil.setEnableNativeLog(java.lang.Boolean.TRUE);
        }
        com.ss.bduploader.BDUploadUtil.setSDKConfigDir(context.getCacheDir() + "/MiHoYoByteUpload/");
        com.bytedance.playerkit.player.volcengine.VolcPlayerInit.AppInfo appInfoBuild = new com.bytedance.playerkit.player.volcengine.VolcPlayerInit.AppInfo.Builder().setAppId(dVar.k()).setAppName(dVar.l()).setAppVersion(dVar.m()).setAppChannel(dVar.j()).setAppRegion("china").setLicenseUri(dVar.n()).build();
        kotlin.jvm.internal.K.o(appInfoBuild, "build(...)");
        com.bytedance.playerkit.player.volcengine.VolcPlayerInit.init(context, appInfoBuild, com.bytedance.playerkit.player.cache.CacheKeyFactory.DEFAULT, new Zr.a());
        com.bytedance.applog.IAppLogInstance appLogInstance = com.pandora.common.applog.AppLogWrapper.getAppLogInstance();
        kotlin.jvm.internal.K.o(appLogInstance, "getAppLogInstance(...)");
        if (!android.text.TextUtils.isEmpty(dVar.o())) {
            appLogInstance.setUserUniqueID(dVar.o());
        }
        int iCheckSDKAuth = com.pandora.ttlicense2.LicenseManager.getInstance().checkSDKAuth("vod_play");
        int iCheckFeatureAuth = com.pandora.ttlicense2.LicenseManager.getInstance().checkFeatureAuth("vod_play", "bvc1");
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(Zr.h.b, "vodLicenseResult: " + iCheckSDKAuth + ",featureH265Result:" + iCheckFeatureAuth + " ,params.licenseUri:" + dVar.n());
    }
}
