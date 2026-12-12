package com.mihoyo.hyperion.video.upload;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nVideoUploadActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoUploadActivity.kt\ncom/mihoyo/hyperion/video/upload/VideoUploadActivity\n+ 2 ActivityUploadVideo.kt\nkotlinx/android/synthetic/main/activity_upload_video/ActivityUploadVideoKt\n+ 3 RetrofitClient.kt\ncom/mihoyo/hyperion/net/RetrofitClient\n*L\n1#1,340:1\n57#2:341\n55#2:342\n21#2:343\n19#2:344\n66#2:345\n64#2:346\n66#2:347\n64#2:348\n66#2:349\n64#2:350\n66#2:351\n64#2,3:352\n66#2:355\n64#2:356\n66#2:357\n64#2:358\n66#2:359\n64#2:360\n75#2:361\n73#2:362\n30#2:363\n28#2:364\n48#2:365\n46#2:366\n30#2:367\n28#2:368\n30#2:369\n28#2:370\n48#2:371\n46#2:372\n48#2:373\n46#2:374\n48#2:375\n46#2:376\n75#2:377\n73#2:378\n39#2:379\n37#2:380\n39#2:381\n37#2:382\n39#2:383\n37#2:384\n39#2:385\n37#2:386\n39#2:387\n37#2:388\n48#2:389\n46#2:390\n39#2:391\n37#2:392\n48#2:393\n46#2:394\n39#2:395\n37#2:396\n57#2:397\n55#2:398\n39#2:399\n37#2:400\n57#2:401\n55#2:402\n66#2:403\n64#2:404\n161#3:405\n*S KotlinDebug\n*F\n+ 1 VideoUploadActivity.kt\ncom/mihoyo/hyperion/video/upload/VideoUploadActivity\n*L\n101#1:341\n101#1:342\n118#1:343\n118#1:344\n120#1:345\n120#1:346\n121#1:347\n121#1:348\n122#1:349\n122#1:350\n125#1:351\n125#1:352,3\n134#1:355\n134#1:356\n139#1:357\n139#1:358\n143#1:359\n143#1:360\n145#1:361\n145#1:362\n149#1:363\n149#1:364\n175#1:365\n175#1:366\n190#1:367\n190#1:368\n191#1:369\n191#1:370\n204#1:371\n204#1:372\n205#1:373\n205#1:374\n206#1:375\n206#1:376\n255#1:377\n255#1:378\n277#1:379\n277#1:380\n284#1:381\n284#1:382\n289#1:383\n289#1:384\n292#1:385\n292#1:386\n298#1:387\n298#1:388\n299#1:389\n299#1:390\n303#1:391\n303#1:392\n304#1:393\n304#1:394\n309#1:395\n309#1:396\n310#1:397\n310#1:398\n312#1:399\n312#1:400\n313#1:401\n313#1:402\n337#1:403\n337#1:404\n156#1:405\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class VideoUploadActivity extends com.mihoyo.commlib.base.BaseActivity implements com.mihoyo.hyperion.video.upload.a.c, com.mihoyo.hyperion.video.upload.a.InterfaceC0088a {

    @D60.l
    public static final com.mihoyo.hyperion.video.upload.VideoUploadActivity.a j = new com.mihoyo.hyperion.video.upload.VideoUploadActivity.a(null);
    public static final int k = 8;

    @D60.l
    public static final java.lang.String l = "data";
    public static final double m = 1.125d;
    public boolean b;
    public int h;
    public float i;

    @D60.l
    public final kotlin.Lazy a = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: Yr.k
        public final java.lang.Object invoke() {
            return com.mihoyo.hyperion.video.upload.VideoUploadActivity.k5(this.a);
        }
    });

    @D60.l
    public final kotlin.Lazy c = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: Yr.l
        public final java.lang.Object invoke() {
            return com.mihoyo.hyperion.video.upload.VideoUploadActivity.T4(this.a);
        }
    });

    @D60.l
    public final kotlin.Lazy d = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: Yr.c
        public final java.lang.Object invoke() {
            return java.lang.Boolean.valueOf(com.mihoyo.hyperion.video.upload.VideoUploadActivity.S4(this.a));
        }
    });

    @D60.l
    public java.lang.String e = "";

    @D60.l
    public java.lang.String f = "";

    @D60.l
    public com.mihoyo.hyperion.video.upload.a.b g = com.mihoyo.hyperion.video.upload.a.b.DEFAULT;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@D60.l android.content.Context context, @D60.l com.luck.picture.lib.entity.LocalMedia localMedia) {
            kotlin.jvm.internal.K.p(context, "context");
            kotlin.jvm.internal.K.p(localMedia, "data");
            context.startActivity(new android.content.Intent(context, (java.lang.Class<?>) com.mihoyo.hyperion.video.upload.VideoUploadActivity.class).putExtra("data", (android.os.Parcelable) localMedia));
        }

        public a() {
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[com.mihoyo.hyperion.video.upload.a.b.values().length];
            try {
                iArr[com.mihoyo.hyperion.video.upload.a.b.DEFAULT.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.mihoyo.hyperion.video.upload.a.b.UPLOADING.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.mihoyo.hyperion.video.upload.a.b.PAUSE.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.mihoyo.hyperion.video.upload.a.b.ERROR.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                iArr[com.mihoyo.hyperion.video.upload.a.b.TRANSCODING.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                iArr[com.mihoyo.hyperion.video.upload.a.b.FINISH.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            a = iArr;
        }
    }

    private final boolean R4() {
        return ((java.lang.Boolean) this.d.getValue()).booleanValue();
    }

    public static final boolean S4(com.mihoyo.hyperion.video.upload.VideoUploadActivity videoUploadActivity) {
        return videoUploadActivity.O4().getWidth() < videoUploadActivity.O4().getHeight();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final com.luck.picture.lib.entity.LocalMedia T4(com.mihoyo.hyperion.video.upload.VideoUploadActivity videoUploadActivity) {
        com.luck.picture.lib.entity.LocalMedia parcelableExtra = videoUploadActivity.getIntent().getParcelableExtra("data");
        return parcelableExtra == null ? new com.luck.picture.lib.entity.LocalMedia() : parcelableExtra;
    }

    public static final Ky.N0 U4(com.mihoyo.hyperion.video.upload.VideoUploadActivity videoUploadActivity) {
        if (videoUploadActivity.g == com.mihoyo.hyperion.video.upload.a.b.UPLOADING) {
            videoUploadActivity.P4().G();
        } else {
            com.mihoyo.hyperion.video.upload.a.X(videoUploadActivity.P4(), null, 1, null);
        }
        return Ky.N0.a;
    }

    public static final Ky.N0 V4(com.mihoyo.hyperion.video.upload.VideoUploadActivity videoUploadActivity) {
        videoUploadActivity.onBackPressed();
        return Ky.N0.a;
    }

    public static final Ky.N0 W4(com.mihoyo.hyperion.video.upload.VideoUploadActivity videoUploadActivity) {
        videoUploadActivity.P4().H();
        return Ky.N0.a;
    }

    public static final Ky.N0 X4(com.mihoyo.hyperion.video.upload.VideoUploadActivity videoUploadActivity) {
        videoUploadActivity.b5();
        return Ky.N0.a;
    }

    public static final Ky.N0 Y4(final com.mihoyo.hyperion.video.upload.VideoUploadActivity videoUploadActivity) {
        if (JA.P.O3(videoUploadActivity.e)) {
            com.mihoyo.hyperion.utils.AppUtils.INSTANCE.showToast("需要上传视频封面后才能添加视频");
            return Ky.N0.a;
        }
        videoUploadActivity.e5(false);
        Fs.k.f(bn.r.j(((com.mihoyo.hyperion.video.api.VideoApiService) bn.A.a.n(com.mihoyo.hyperion.video.api.VideoApiService.class)).updateVideoCover(new com.mihoyo.hyperion.model.bean.vo.UpdateCoverBody(videoUploadActivity.f, videoUploadActivity.e)), new kotlin.jvm.functions.Function1() { // from class: Yr.b
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.video.upload.VideoUploadActivity.Z4(this.a, (com.mihoyo.hyperion.net.model.bean.CommonResponseInfo) obj);
            }
        }, new kotlin.jvm.functions.Function2() { // from class: Yr.d
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                return java.lang.Boolean.valueOf(com.mihoyo.hyperion.video.upload.VideoUploadActivity.a5(this.a, ((java.lang.Integer) obj).intValue(), (java.lang.String) obj2));
            }
        }, (kotlin.jvm.functions.Function0) null, 4, (java.lang.Object) null), videoUploadActivity);
        return Ky.N0.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Ky.N0 Z4(com.mihoyo.hyperion.video.upload.VideoUploadActivity videoUploadActivity, com.mihoyo.hyperion.net.model.bean.CommonResponseInfo commonResponseInfo) {
        kotlin.jvm.internal.K.p(commonResponseInfo, "it");
        Zr.i iVar = Zr.i.a;
        java.lang.String str = videoUploadActivity.f;
        java.lang.String path = videoUploadActivity.O4().getPath();
        kotlin.jvm.internal.K.o(path, "getPath(...)");
        iVar.k(str, path);
        com.mihoyo.commlib.rx.bus.RxBus.INSTANCE.post(new com.mihoyo.hyperion.model.event.PostVodSucEvent(videoUploadActivity.f, videoUploadActivity.e, videoUploadActivity.O4().getDuration()));
        videoUploadActivity.finish();
        return Ky.N0.a;
    }

    public static final boolean a5(com.mihoyo.hyperion.video.upload.VideoUploadActivity videoUploadActivity, int i, java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        videoUploadActivity.e5(true);
        com.mihoyo.hyperion.utils.AppUtils.INSTANCE.showToast("准备视频封面中…");
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Ky.N0 h5(com.mihoyo.hyperion.video.upload.VideoUploadActivity videoUploadActivity) {
        videoUploadActivity.P4().I();
        videoUploadActivity.P4().v();
        videoUploadActivity.finish();
        return Ky.N0.a;
    }

    public static final com.mihoyo.hyperion.video.upload.a k5(com.mihoyo.hyperion.video.upload.VideoUploadActivity videoUploadActivity) {
        return new com.mihoyo.hyperion.video.upload.a(videoUploadActivity, videoUploadActivity.O4(), false, false, "MixPostPublish", videoUploadActivity, videoUploadActivity);
    }

    public final void N4() {
        e5((JA.P.O3(this.f) || this.b) ? false : true);
    }

    public final com.luck.picture.lib.entity.LocalMedia O4() {
        return (com.luck.picture.lib.entity.LocalMedia) this.c.getValue();
    }

    public final com.mihoyo.hyperion.video.upload.a P4() {
        return (com.mihoyo.hyperion.video.upload.a) this.a.getValue();
    }

    public final boolean Q4() {
        return !new java.io.File(O4().getPath()).exists();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b5() {
        com.luck.picture.lib.PictureSelectionModel pictureSelectionModelRotateEnabled = com.luck.picture.lib.PictureSelector.create(this).openGallery(com.luck.picture.lib.config.PictureMimeType.ofImage()).selectionMode(1).showCheckBox(false).showSelectedNum(false).enableCrop(true).cropTitle("编辑封面").showCropFrame(true).showCropGrid(false).rotateEnabled(false);
        if (R4()) {
            pictureSelectionModelRotateEnabled.withAspectRatio(1000, 1125);
        } else {
            pictureSelectionModelRotateEnabled.withAspectRatio(16, 9);
        }
        pictureSelectionModelRotateEnabled.forResult(191);
    }

    public final void c5(int i) {
        this.h = i;
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        ((android.widget.ProgressBar) findViewByIdCached(this, al.f1.j.a90, android.widget.ProgressBar.class)).setProgress(i);
    }

    public final void d5(java.lang.String str) {
        this.f = str;
        N4();
    }

    public final void e5(boolean z) {
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        ((android.widget.TextView) findViewByIdCached(this, al.f1.j.z8, android.widget.TextView.class)).setEnabled(z);
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        ((android.widget.TextView) findViewByIdCached(this, al.f1.j.z8, android.widget.TextView.class)).setAlpha(z ? 1.0f : 0.4f);
    }

    public final void f5(boolean z) {
        this.b = z;
        N4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g5() {
        Ve.q qVar = new Ve.q(this);
        qVar.i0("视频未上传");
        qVar.t0("视频未添加成功，是否放弃上传");
        qVar.W(com.mihoyo.platform.account.sdk.constant.Tips.CONFIRM);
        qVar.e0(new kotlin.jvm.functions.Function0() { // from class: Yr.j
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.upload.VideoUploadActivity.h5(this.a);
            }
        });
        qVar.show();
    }

    public final void i5(java.lang.String str, @i.v int i) {
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        android.widget.TextView textView = (android.widget.TextView) findViewByIdCached(this, al.f1.j.y8, android.widget.TextView.class);
        kotlin.jvm.internal.K.o(textView, "<get-btn_start_pause_upload>(...)");
        Re.P.C0(textView);
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        ((android.widget.TextView) findViewByIdCached(this, al.f1.j.y8, android.widget.TextView.class)).setText(str);
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        android.widget.TextView textView2 = (android.widget.TextView) findViewByIdCached(this, al.f1.j.y8, android.widget.TextView.class);
        kotlin.jvm.internal.K.o(textView2, "<get-btn_start_pause_upload>(...)");
        Re.U0.A(textView2, i, Re.P.Z(2));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: Ky.J */
    /* JADX WARN: Multi-variable type inference failed */
    public final void j5(com.mihoyo.hyperion.video.upload.a.b bVar) throws Ky.J {
        this.g = bVar;
        switch (com.mihoyo.hyperion.video.upload.VideoUploadActivity.b.a[bVar.ordinal()]) {
            case 1:
                break;
            case 2:
                kotlin.jvm.internal.t0 t0Var = kotlin.jvm.internal.t0.a;
                java.lang.String str = java.lang.String.format(java.util.Locale.getDefault(), "%.2f", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Float.valueOf((this.i / 1024.0f) / 1024.0f)}, 1));
                kotlin.jvm.internal.K.o(str, "format(...)");
                kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
                ((android.widget.TextView) findViewByIdCached(this, al.f1.j.Sj0, android.widget.TextView.class)).setText("上传中" + this.h + "% (" + str + "M/S)，请勿退出");
                i5("暂停上传", al.f1.h.eu);
                break;
            case 3:
                i5("继续上传", al.f1.h.du);
                kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
                ((android.widget.TextView) findViewByIdCached(this, al.f1.j.Sj0, android.widget.TextView.class)).setText("上传" + this.h + "%，已暂停");
                break;
            case 4:
                if (!Q4()) {
                    kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
                    ((android.widget.TextView) findViewByIdCached(this, al.f1.j.Sj0, android.widget.TextView.class)).setText("上传失败");
                    i5("重新上传", al.f1.h.fu);
                    break;
                } else {
                    kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
                    ((android.widget.TextView) findViewByIdCached(this, al.f1.j.Sj0, android.widget.TextView.class)).setText("本地文件丢失，上传失败");
                    i5("重新选择视频", al.f1.h.fu);
                    break;
                }
            case 5:
                kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
                ((android.widget.TextView) findViewByIdCached(this, al.f1.j.Sj0, android.widget.TextView.class)).setText("正在解析");
                kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
                android.widget.TextView textView = (android.widget.TextView) findViewByIdCached(this, al.f1.j.y8, android.widget.TextView.class);
                kotlin.jvm.internal.K.o(textView, "<get-btn_start_pause_upload>(...)");
                Re.P.h0(textView);
                break;
            case 6:
                kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
                ((android.widget.TextView) findViewByIdCached(this, al.f1.j.Sj0, android.widget.TextView.class)).setText("已上传");
                kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
                android.widget.TextView textView2 = (android.widget.TextView) findViewByIdCached(this, al.f1.j.y8, android.widget.TextView.class);
                kotlin.jvm.internal.K.o(textView2, "<get-btn_start_pause_upload>(...)");
                Re.P.h0(textView2);
                break;
            default:
                throw new Ky.J();
        }
        if (bVar == com.mihoyo.hyperion.video.upload.a.b.ERROR) {
            kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
            ((android.widget.TextView) findViewByIdCached(this, al.f1.j.Sj0, android.widget.TextView.class)).setTextColor(getColor(al.f1.f.J2));
            kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
            ((android.widget.ProgressBar) findViewByIdCached(this, al.f1.j.a90, android.widget.ProgressBar.class)).setProgressTintList(android.content.res.ColorStateList.valueOf(getColor(al.f1.f.J2)));
            return;
        }
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        ((android.widget.TextView) findViewByIdCached(this, al.f1.j.Sj0, android.widget.TextView.class)).setTextColor(getColor(al.f1.f.Al));
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        ((android.widget.ProgressBar) findViewByIdCached(this, al.f1.j.a90, android.widget.ProgressBar.class)).setProgressTintList(android.content.res.ColorStateList.valueOf(getColor(al.f1.f.Ik)));
    }

    public void onActivityResult(int i, int i2, @D60.m android.content.Intent intent) {
        super/*androidx.fragment.app.FragmentActivity*/.onActivityResult(i, i2, intent);
        P4().F(i, i2, intent);
    }

    public void onBackPressed() {
        if (Q4()) {
            super/*androidx.activity.ComponentActivity*/.onBackPressed();
        } else {
            g5();
        }
    }

    @Override // com.mihoyo.hyperion.video.upload.a.InterfaceC0088a
    public void onCoverSelected(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "path");
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        findViewByIdCached(this, al.f1.j.Mm0, com.mihoyo.commlib.image.MiHoYoImageView.class).setImageURI(android.net.Uri.parse(str));
    }

    @Override // com.mihoyo.hyperion.video.upload.a.InterfaceC0088a
    public void onCoverUploadFail(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "image");
        f5(false);
    }

    @Override // com.mihoyo.hyperion.video.upload.a.InterfaceC0088a
    public void onCoverUploadSuccess(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "image");
        f5(false);
        this.e = str;
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        ((android.widget.TextView) findViewByIdCached(this, al.f1.j.f8, android.widget.TextView.class)).setText("编辑封面");
    }

    @Override // com.mihoyo.hyperion.video.upload.a.InterfaceC0088a
    public void onCoverUploading() {
        f5(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(@D60.m android.os.Bundle bundle) {
        super.onCreate(bundle);
        setContentView(al.f1.m.o1);
        Re.O0 o0 = Re.O0.a;
        android.view.Window window = getWindow();
        kotlin.jvm.internal.K.o(window, "getWindow(...)");
        o0.K(window, yi.j.A(this, yi.o.e.V8));
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        android.widget.ImageView imageView = (android.widget.ImageView) findViewByIdCached(this, al.f1.j.d8, android.widget.ImageView.class);
        kotlin.jvm.internal.K.o(imageView, "<get-btn_back>(...)");
        Re.P.o0(imageView, new kotlin.jvm.functions.Function0() { // from class: Yr.e
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.upload.VideoUploadActivity.V4(this.a);
            }
        });
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        findViewByIdCached(this, al.f1.j.Mm0, com.mihoyo.commlib.image.MiHoYoImageView.class).setBoundWidth(Re.P.Z(1));
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        findViewByIdCached(this, al.f1.j.Mm0, com.mihoyo.commlib.image.MiHoYoImageView.class).setBoundColor(getColor(al.f1.f.U2));
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        findViewByIdCached(this, al.f1.j.Mm0, com.mihoyo.commlib.image.MiHoYoImageView.class).setCornerRadius(Re.P.Z(4));
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        com.mihoyo.commlib.image.MiHoYoImageView miHoYoImageViewFindViewByIdCached = findViewByIdCached(this, al.f1.j.Mm0, com.mihoyo.commlib.image.MiHoYoImageView.class);
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        android.view.ViewGroup.LayoutParams layoutParams = findViewByIdCached(this, al.f1.j.Mm0, com.mihoyo.commlib.image.MiHoYoImageView.class).getLayoutParams();
        layoutParams.width = Re.S0.a.f() - Re.P.Z(30);
        layoutParams.height = R4() ? (int) (layoutParams.width * 1.125d) : (layoutParams.width * 9) / 16;
        miHoYoImageViewFindViewByIdCached.setLayoutParams(layoutParams);
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        com.mihoyo.commlib.image.MiHoYoImageView miHoYoImageViewFindViewByIdCached2 = findViewByIdCached(this, al.f1.j.Mm0, com.mihoyo.commlib.image.MiHoYoImageView.class);
        kotlin.jvm.internal.K.o(miHoYoImageViewFindViewByIdCached2, "<get-video_cover>(...)");
        Re.P.o0(miHoYoImageViewFindViewByIdCached2, new kotlin.jvm.functions.Function0() { // from class: Yr.f
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.upload.VideoUploadActivity.W4(this.a);
            }
        });
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        com.mihoyo.commlib.image.MiHoYoImageView miHoYoImageViewFindViewByIdCached3 = findViewByIdCached(this, al.f1.j.Mm0, com.mihoyo.commlib.image.MiHoYoImageView.class);
        kotlin.jvm.internal.K.o(miHoYoImageViewFindViewByIdCached3, "<get-video_cover>(...)");
        Ge.g gVarZ1 = Ge.e.k(miHoYoImageViewFindViewByIdCached3).j0(O4().getPath()).M1().Z1(new android.graphics.drawable.ColorDrawable(yi.j.A(this, yi.o.e.K2)));
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        gVarZ1.l1(findViewByIdCached(this, al.f1.j.Mm0, com.mihoyo.commlib.image.MiHoYoImageView.class));
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        android.widget.TextView textView = (android.widget.TextView) findViewByIdCached(this, al.f1.j.f8, android.widget.TextView.class);
        kotlin.jvm.internal.K.o(textView, "<get-btn_change_cover>(...)");
        Re.P.o0(textView, new kotlin.jvm.functions.Function0() { // from class: Yr.g
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.upload.VideoUploadActivity.X4(this.a);
            }
        });
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        android.widget.TextView textView2 = (android.widget.TextView) findViewByIdCached(this, al.f1.j.z8, android.widget.TextView.class);
        kotlin.jvm.internal.K.o(textView2, "<get-btn_submit>(...)");
        Re.P.o0(textView2, new kotlin.jvm.functions.Function0() { // from class: Yr.h
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.upload.VideoUploadActivity.Y4(this.a);
            }
        });
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        android.widget.TextView textView3 = (android.widget.TextView) findViewByIdCached(this, al.f1.j.y8, android.widget.TextView.class);
        kotlin.jvm.internal.K.o(textView3, "<get-btn_start_pause_upload>(...)");
        Re.P.o0(textView3, new kotlin.jvm.functions.Function0() { // from class: Yr.i
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.upload.VideoUploadActivity.U4(this.a);
            }
        });
        com.mihoyo.hyperion.video.upload.a.X(P4(), null, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mihoyo.hyperion.video.upload.a.c
    public void onVideoSelected(@D60.l com.luck.picture.lib.entity.LocalMedia localMedia) {
        kotlin.jvm.internal.K.p(localMedia, "video");
        finish();
        j.a(this, localMedia);
    }

    @Override // com.mihoyo.hyperion.video.upload.a.c
    public void onVideoUploadProgress(int i, float f) {
        c5(i);
        this.i = f;
    }

    @Override // com.mihoyo.hyperion.video.upload.a.c
    public void onVideoUploadStateChange(@D60.l com.mihoyo.hyperion.video.upload.a.b bVar) throws Ky.J {
        kotlin.jvm.internal.K.p(bVar, "state");
        j5(bVar);
    }

    @Override // com.mihoyo.hyperion.video.upload.a.c
    public void onVideoUploadSuccess(@D60.l java.lang.String str) throws Ky.J {
        kotlin.jvm.internal.K.p(str, "videoId");
        d5(str);
        c5(100);
        j5(com.mihoyo.hyperion.video.upload.a.b.FINISH);
    }
}
