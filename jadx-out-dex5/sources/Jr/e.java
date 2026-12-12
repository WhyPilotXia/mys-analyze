package Jr;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class e {

    @D60.m
    public static com.ss.bduploader.BDVideoUploader b;
    public static long c;

    @D60.l
    public static final Jr.e a = new Jr.e();
    public static final int d = 8;

    public static final class a implements com.ss.bduploader.BDVideoUploaderListener {
        public final /* synthetic */ Jr.InterfaceC0292d a;
        public final /* synthetic */ com.ss.bduploader.BDVideoUploader b;
        public final /* synthetic */ int c;

        public a(Jr.InterfaceC0292d interfaceC0292d, com.ss.bduploader.BDVideoUploader bDVideoUploader, int i) {
            this.a = interfaceC0292d;
            this.b = bDVideoUploader;
            this.c = i;
        }

        public java.lang.String getStringFromExtern(int i) {
            return "";
        }

        public void onLog(int i, int i2, java.lang.String str) {
        }

        public void onNotify(int i, long j, com.ss.bduploader.BDVideoInfo bDVideoInfo) {
            if (i == 0) {
                if (bDVideoInfo == null) {
                    this.a.a("MsgIsComplete bDVideoInfo null");
                    this.b.close();
                    return;
                }
                Jr.InterfaceC0292d interfaceC0292d = this.a;
                java.lang.String str = bDVideoInfo.mVideoId;
                kotlin.jvm.internal.K.o(str, "mVideoId");
                interfaceC0292d.e(str);
                this.b.close();
                return;
            }
            if (i == 1) {
                long jUptimeMillis = android.os.SystemClock.uptimeMillis();
                this.a.c(j, this.c / ((jUptimeMillis - Jr.e.c) / 1000));
                Jr.e eVar = Jr.e.a;
                Jr.e.c = jUptimeMillis;
                return;
            }
            if (i == 2) {
                Jr.InterfaceC0292d interfaceC0292d2 = this.a;
                java.lang.String str2 = (bDVideoInfo != null ? bDVideoInfo.mErrorMsg : null) + org.slf4j.helpers.c.f + (bDVideoInfo != null ? java.lang.Long.valueOf(bDVideoInfo.mErrorCode) : null) + org.eclipse.jgit.transport.M.c;
                if (str2 == null) {
                    str2 = "";
                }
                interfaceC0292d2.a(str2);
                this.b.close();
                return;
            }
            if (i != 50) {
                if (i != 120) {
                    return;
                }
                this.a.d();
            } else {
                if (bDVideoInfo == null) {
                    this.a.a("MsgIsFlushComplete bDVideoInfo null");
                    this.b.close();
                    return;
                }
                Jr.InterfaceC0292d interfaceC0292d3 = this.a;
                java.lang.String str3 = bDVideoInfo.mVideoId;
                kotlin.jvm.internal.K.o(str3, "mVideoId");
                interfaceC0292d3.b(str3);
                this.b.close();
            }
        }

        public void onUploadVideoStage(int i, long j) {
        }

        public int videoUploadCheckNetState(int i, int i2) {
            return 1;
        }
    }

    public final int c(long j) {
        return j > e60.r.g ? 5242880 : 524288;
    }

    public final void d() {
        com.ss.bduploader.BDVideoUploader bDVideoUploader = b;
        if (bDVideoUploader != null) {
            bDVideoUploader.close();
        }
    }

    public final void e() {
        com.ss.bduploader.BDVideoUploader bDVideoUploader = b;
        if (bDVideoUploader != null) {
            bDVideoUploader.start();
        }
    }

    public final void f() {
        com.ss.bduploader.BDVideoUploader bDVideoUploader = b;
        if (bDVideoUploader != null) {
            bDVideoUploader.stop();
        }
    }

    public final void g(@D60.l java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.String str3, @D60.l Jr.InterfaceC0292d interfaceC0292d) {
        kotlin.jvm.internal.K.p(str, "token");
        kotlin.jvm.internal.K.p(interfaceC0292d, "byteVideoUploadCallBack");
        if (str2 != null) {
            try {
                if (str2.length() != 0) {
                    java.io.File file = new java.io.File(str2);
                    if (!file.exists()) {
                        interfaceC0292d.a("videoPath file null");
                        return;
                    }
                    d();
                    int iC = c(file.length());
                    com.mihoyo.hyperion.model.bean.vo.Token token = (com.mihoyo.hyperion.model.bean.vo.Token) Me.e.b().fromJson(str, com.mihoyo.hyperion.model.bean.vo.Token.class);
                    java.lang.String accessKeyID = token.getAccessKeyID();
                    java.lang.String sessionToken = token.getSessionToken();
                    java.lang.String secretAccessKey = token.getSecretAccessKey();
                    com.ss.bduploader.BDVideoUploader bDVideoUploader = new com.ss.bduploader.BDVideoUploader();
                    b = bDVideoUploader;
                    bDVideoUploader.setSliceSize(iC);
                    bDVideoUploader.setDiskResumeOption(1);
                    bDVideoUploader.setPathName(str2);
                    bDVideoUploader.setServerParameter(str3);
                    bDVideoUploader.setTopAccessKey(accessKeyID);
                    bDVideoUploader.setTopSecretKey(secretAccessKey);
                    bDVideoUploader.setTopSessionToken(sessionToken);
                    bDVideoUploader.setSpaceName(Tg.b.a.J());
                    bDVideoUploader.setListener(new Jr.e.a(interfaceC0292d, bDVideoUploader, iC));
                    c = android.os.SystemClock.uptimeMillis();
                    bDVideoUploader.start();
                    return;
                }
            } catch (java.lang.Exception e) {
                interfaceC0292d.a("e : " + e);
                com.mihoyo.commlib.utils.LogUtils.INSTANCE.e("视频上传失败:" + e.getMessage());
                return;
            }
        }
        interfaceC0292d.a("videoPath null");
    }
}
