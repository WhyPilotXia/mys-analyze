package com.mihoyo.hyperion.video.upload;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nVideoUploadHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoUploadHelper.kt\ncom/mihoyo/hyperion/video/upload/VideoUploadHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,418:1\n1#2:419\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class a implements Yr.A, Re.h0 {
    public static final int o = 8;

    @D60.l
    public final androidx.fragment.app.FragmentActivity a;

    @D60.m
    public com.luck.picture.lib.entity.LocalMedia b;
    public final boolean c;
    public final boolean d;

    @D60.l
    public final java.lang.String e;

    @D60.m
    public com.mihoyo.hyperion.video.upload.a.c f;

    @D60.m
    public com.mihoyo.hyperion.video.upload.a.InterfaceC0088a g;
    public boolean h;
    public int i;

    @D60.l
    public final kotlin.Lazy j;
    public boolean k;

    @D60.l
    public final kotlin.Lazy l;

    @D60.l
    public final kotlin.Lazy m;
    public boolean n;

    /* renamed from: com.mihoyo.hyperion.video.upload.a$a, reason: collision with other inner class name */
    public interface InterfaceC0088a {
        void onCoverSelected(@D60.l java.lang.String str);

        void onCoverUploadFail(@D60.l java.lang.String str);

        void onCoverUploadSuccess(@D60.l java.lang.String str);

        void onCoverUploading();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {
        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES;
        private static final /* synthetic */ com.mihoyo.hyperion.video.upload.a.b[] $VALUES;
        public static final com.mihoyo.hyperion.video.upload.a.b DEFAULT = new com.mihoyo.hyperion.video.upload.a.b("DEFAULT", 0);
        public static final com.mihoyo.hyperion.video.upload.a.b UPLOADING = new com.mihoyo.hyperion.video.upload.a.b("UPLOADING", 1);
        public static final com.mihoyo.hyperion.video.upload.a.b TRANSCODING = new com.mihoyo.hyperion.video.upload.a.b("TRANSCODING", 2);
        public static final com.mihoyo.hyperion.video.upload.a.b PAUSE = new com.mihoyo.hyperion.video.upload.a.b("PAUSE", 3);
        public static final com.mihoyo.hyperion.video.upload.a.b ERROR = new com.mihoyo.hyperion.video.upload.a.b("ERROR", 4);
        public static final com.mihoyo.hyperion.video.upload.a.b FINISH = new com.mihoyo.hyperion.video.upload.a.b("FINISH", 5);

        private static final /* synthetic */ com.mihoyo.hyperion.video.upload.a.b[] $values() {
            return new com.mihoyo.hyperion.video.upload.a.b[]{DEFAULT, UPLOADING, TRANSCODING, PAUSE, ERROR, FINISH};
        }

        static {
            com.mihoyo.hyperion.video.upload.a.b[] bVarArr$values = $values();
            $VALUES = bVarArr$values;
            $ENTRIES = az.b.c(bVarArr$values);
        }

        private b(java.lang.String str, int i) {
        }

        @D60.l
        public static kotlin.enums.EnumEntries<com.mihoyo.hyperion.video.upload.a.b> getEntries() {
            return $ENTRIES;
        }

        public static com.mihoyo.hyperion.video.upload.a.b valueOf(java.lang.String str) {
            return (com.mihoyo.hyperion.video.upload.a.b) java.lang.Enum.valueOf(com.mihoyo.hyperion.video.upload.a.b.class, str);
        }

        public static com.mihoyo.hyperion.video.upload.a.b[] values() {
            return (com.mihoyo.hyperion.video.upload.a.b[]) $VALUES.clone();
        }
    }

    public interface c {
        void onVideoSelected(@D60.l com.luck.picture.lib.entity.LocalMedia localMedia);

        void onVideoUploadProgress(int i, float f);

        void onVideoUploadStateChange(@D60.l com.mihoyo.hyperion.video.upload.a.b bVar);

        void onVideoUploadSuccess(@D60.l java.lang.String str);
    }

    public a(@D60.l androidx.fragment.app.FragmentActivity fragmentActivity, @D60.m com.luck.picture.lib.entity.LocalMedia localMedia, boolean z, boolean z2, @D60.l java.lang.String str, @D60.l com.mihoyo.hyperion.video.upload.a.c cVar, @D60.l com.mihoyo.hyperion.video.upload.a.InterfaceC0088a interfaceC0088a) {
        kotlin.jvm.internal.K.p(fragmentActivity, "activity");
        kotlin.jvm.internal.K.p(str, "page");
        kotlin.jvm.internal.K.p(cVar, "videoUploadListener");
        kotlin.jvm.internal.K.p(interfaceC0088a, "coverUploadStateListener");
        this.a = fragmentActivity;
        this.b = localMedia;
        this.c = z;
        this.d = z2;
        this.e = str;
        this.f = cVar;
        this.g = interfaceC0088a;
        Re.P.v(fragmentActivity.getLifecycle(), (kotlin.jvm.functions.Function0) null, (kotlin.jvm.functions.Function0) null, (kotlin.jvm.functions.Function0) null, (kotlin.jvm.functions.Function0) null, (kotlin.jvm.functions.Function0) null, new kotlin.jvm.functions.Function0() { // from class: Yr.s
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.upload.a.u(this.a);
            }
        }, 31, (java.lang.Object) null);
        Re.l0.a.p(this);
        this.j = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: Yr.t
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.upload.a.D(this.a);
            }
        });
        this.l = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: Yr.u
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.upload.a.V(this.a);
            }
        });
        this.m = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: Yr.v
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.upload.a.A(this.a);
            }
        });
    }

    public static final Ve.q A(final com.mihoyo.hyperion.video.upload.a aVar) {
        Ve.q qVar = new Ve.q(aVar.a);
        qVar.i0("是否确定上传");
        qVar.t0("当前不是Wi-Fi网络，上传将使用流量费用，确认继续上传吗");
        qVar.W(com.mihoyo.platform.account.sdk.constant.Tips.CONFIRM);
        qVar.e0(new kotlin.jvm.functions.Function0() { // from class: Yr.m
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.upload.a.B(this.a);
            }
        });
        qVar.setOnDismissListener(new android.content.DialogInterface.OnDismissListener() { // from class: Yr.r
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(android.content.DialogInterface dialogInterface) {
                com.mihoyo.hyperion.video.upload.a.C(this.a, dialogInterface);
            }
        });
        return qVar;
    }

    public static final Ky.N0 B(com.mihoyo.hyperion.video.upload.a aVar) {
        aVar.n = true;
        aVar.K();
        return Ky.N0.a;
    }

    public static final void C(com.mihoyo.hyperion.video.upload.a aVar, android.content.DialogInterface dialogInterface) {
        aVar.h = false;
    }

    public static final Yr.P D(com.mihoyo.hyperion.video.upload.a aVar) {
        return new Yr.P(aVar, aVar.e, aVar.d);
    }

    public static final Ky.N0 N(com.mihoyo.hyperion.video.upload.a aVar, java.lang.String str) {
        if (!aVar.d) {
            aVar.y().dismiss();
        }
        com.mihoyo.hyperion.video.upload.a.InterfaceC0088a interfaceC0088a = aVar.g;
        if (interfaceC0088a != null) {
            kotlin.jvm.internal.K.m(str);
            interfaceC0088a.onCoverUploadSuccess(str);
        }
        return Ky.N0.a;
    }

    public static final void O(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final Ky.N0 P(com.mihoyo.hyperion.video.upload.a aVar, java.lang.Throwable th) {
        if (!aVar.d) {
            aVar.y().dismiss();
        }
        com.mihoyo.hyperion.video.upload.a.InterfaceC0088a interfaceC0088a = aVar.g;
        if (interfaceC0088a != null) {
            interfaceC0088a.onCoverUploadFail("");
        }
        kn.h hVar = new kn.h((kotlin.jvm.functions.Function2) null, 1, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        kotlin.jvm.internal.K.m(th);
        hVar.i(th);
        return Ky.N0.a;
    }

    public static final void Q(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final Ky.N0 R(com.mihoyo.hyperion.video.upload.a aVar, java.io.File file, java.lang.String str) {
        if (!aVar.d) {
            aVar.y().dismiss();
        }
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("LevelSharePostVideoSelectView", "onCoverUploadSuccess localPath = " + file.getAbsolutePath());
        com.mihoyo.hyperion.video.upload.a.InterfaceC0088a interfaceC0088a = aVar.g;
        if (interfaceC0088a != null) {
            kotlin.jvm.internal.K.m(str);
            interfaceC0088a.onCoverUploadSuccess(str);
        }
        return Ky.N0.a;
    }

    public static final void S(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final Ky.N0 T(com.mihoyo.hyperion.video.upload.a aVar, java.io.File file, java.lang.Throwable th) {
        if (!aVar.d) {
            aVar.y().dismiss();
        }
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("LevelSharePostVideoSelectView", "onCoverUploadFail localPath = " + file.getAbsolutePath() + org.eclipse.jgit.transport.M.c + th);
        com.mihoyo.hyperion.video.upload.a.InterfaceC0088a interfaceC0088a = aVar.g;
        if (interfaceC0088a != null) {
            interfaceC0088a.onCoverUploadFail("");
        }
        kn.h hVar = new kn.h((kotlin.jvm.functions.Function2) null, 1, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        kotlin.jvm.internal.K.m(th);
        hVar.i(th);
        return Ky.N0.a;
    }

    public static final void U(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final com.luck.picture.lib.dialog.PictureDialog V(com.mihoyo.hyperion.video.upload.a aVar) {
        return new com.luck.picture.lib.dialog.PictureDialog(aVar.a);
    }

    public static /* synthetic */ void X(com.mihoyo.hyperion.video.upload.a aVar, com.luck.picture.lib.entity.LocalMedia localMedia, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            localMedia = null;
        }
        aVar.W(localMedia);
    }

    public static final Ky.N0 u(com.mihoyo.hyperion.video.upload.a aVar) {
        Re.l0.a.w(aVar);
        return Ky.N0.a;
    }

    public final boolean E() {
        return this.c;
    }

    public final boolean F(int i, int i2, @D60.m android.content.Intent intent) {
        if (i2 != -1) {
            return false;
        }
        if (i == 190) {
            java.util.List listObtainMultipleResult = com.luck.picture.lib.PictureSelector.obtainMultipleResult(intent);
            java.util.List list = listObtainMultipleResult;
            if (list != null && !list.isEmpty() && listObtainMultipleResult.get(0) != null) {
                com.mihoyo.hyperion.video.upload.a.c cVar = this.f;
                if (cVar != null) {
                    java.lang.Object obj = listObtainMultipleResult.get(0);
                    kotlin.jvm.internal.K.o(obj, "get(...)");
                    cVar.onVideoSelected((com.luck.picture.lib.entity.LocalMedia) obj);
                }
                return true;
            }
        } else if (i == 191) {
            java.util.List listObtainMultipleResult2 = com.luck.picture.lib.PictureSelector.obtainMultipleResult(intent);
            java.util.List list2 = listObtainMultipleResult2;
            if (list2 != null && !list2.isEmpty()) {
                java.lang.String cutPath = ((com.luck.picture.lib.entity.LocalMedia) listObtainMultipleResult2.get(0)).getCutPath();
                if (cutPath == null || JA.P.O3(cutPath)) {
                    com.mihoyo.commlib.utils.LogUtils.INSTANCE.w("VideoUploadHelper", "crop result has no cutPath");
                } else {
                    M(cutPath);
                }
            }
            return true;
        }
        return false;
    }

    public final void G() {
        this.k = false;
        x().M();
    }

    public final void H() {
        com.luck.picture.lib.entity.LocalMedia localMedia;
        com.mihoyo.commlib.utils.LogUtils logUtils = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
        com.luck.picture.lib.entity.LocalMedia localMedia2 = this.b;
        logUtils.d("LevelSharePostVideoSelectView", "previewVideo " + (localMedia2 != null ? localMedia2.getPath() : null));
        if (z() || (localMedia = this.b) == null) {
            return;
        }
        com.luck.picture.lib.PictureSelector.previewVideo(this.a, localMedia.getPath(), false);
    }

    public final void I() {
        com.mihoyo.commlib.utils.LogUtils logUtils = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
        com.luck.picture.lib.entity.LocalMedia localMedia = this.b;
        logUtils.d("LevelSharePostVideoSelectView", "releaseListeners " + (localMedia != null ? localMedia.getPath() : null));
        this.f = null;
        this.g = null;
        Re.l0.a.w(this);
    }

    public final void J() {
        if (this.h) {
            return;
        }
        this.h = true;
        w().show();
    }

    public final void K() {
        com.luck.picture.lib.entity.LocalMedia localMedia = this.b;
        if (localMedia != null) {
            this.k = true;
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("LevelSharePostVideoSelectView", "startVideoUpload currentProgress:" + this.i + org.slf4j.helpers.c.f + (localMedia != null ? localMedia.getPath() : null));
            f(this.i, 0.0f);
            if (this.a instanceof androidx.appcompat.app.AppCompatActivity) {
                x().N(localMedia, (androidx.appcompat.app.AppCompatActivity) this.a);
            } else {
                x().N(localMedia, null);
            }
        }
    }

    public final void L(@D60.m final java.io.File file) {
        if (file == null || !file.exists()) {
            return;
        }
        com.mihoyo.hyperion.video.upload.a.InterfaceC0088a interfaceC0088a = this.g;
        if (interfaceC0088a != null) {
            java.lang.String absolutePath = file.getAbsolutePath();
            kotlin.jvm.internal.K.o(absolutePath, "getAbsolutePath(...)");
            interfaceC0088a.onCoverSelected(absolutePath);
        }
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("LevelSharePostVideoSelectView", "uploadCover localPath = " + file.getAbsolutePath());
        com.mihoyo.hyperion.video.upload.a.InterfaceC0088a interfaceC0088a2 = this.g;
        if (interfaceC0088a2 != null) {
            interfaceC0088a2.onCoverUploading();
        }
        if (!this.d) {
            y().show();
        }
        Wx.B bE = Re.P.E(com.mihoyo.hyperion.upload.image.c.S(com.mihoyo.hyperion.upload.image.c.a, file, (java.lang.String) null, false, (Pq.m) null, this.e, true, (kotlin.jvm.functions.Function1) null, 78, (java.lang.Object) null));
        final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: Yr.n
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.video.upload.a.R(this.a, file, (java.lang.String) obj);
            }
        };
        fy.g gVar = new fy.g() { // from class: Yr.o
            public final void accept(java.lang.Object obj) {
                com.mihoyo.hyperion.video.upload.a.S(function1, obj);
            }
        };
        final kotlin.jvm.functions.Function1 function12 = new kotlin.jvm.functions.Function1() { // from class: Yr.p
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.video.upload.a.T(this.a, file, (java.lang.Throwable) obj);
            }
        };
        cy.c cVarF5 = bE.F5(gVar, new fy.g() { // from class: Yr.q
            public final void accept(java.lang.Object obj) {
                com.mihoyo.hyperion.video.upload.a.U(function12, obj);
            }
        });
        kotlin.jvm.internal.K.o(cVarF5, "subscribe(...)");
        Fs.k.f(cVarF5, this.a);
    }

    public final void M(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "path");
        java.io.File file = new java.io.File(str);
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("LevelSharePostVideoSelectView", "uploadCover path = " + str + ", file.exists() = " + file.exists());
        if (file.exists()) {
            com.mihoyo.hyperion.video.upload.a.InterfaceC0088a interfaceC0088a = this.g;
            if (interfaceC0088a != null) {
                interfaceC0088a.onCoverSelected(str);
            }
            com.mihoyo.hyperion.video.upload.a.InterfaceC0088a interfaceC0088a2 = this.g;
            if (interfaceC0088a2 != null) {
                interfaceC0088a2.onCoverUploading();
            }
            if (!this.d) {
                y().show();
            }
            Wx.B bE = Re.P.E(com.mihoyo.hyperion.upload.image.c.S(com.mihoyo.hyperion.upload.image.c.a, file, (java.lang.String) null, false, (Pq.m) null, this.e, true, (kotlin.jvm.functions.Function1) null, 78, (java.lang.Object) null));
            final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: Yr.w
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.mihoyo.hyperion.video.upload.a.N(this.a, (java.lang.String) obj);
                }
            };
            fy.g gVar = new fy.g() { // from class: Yr.x
                public final void accept(java.lang.Object obj) {
                    com.mihoyo.hyperion.video.upload.a.O(function1, obj);
                }
            };
            final kotlin.jvm.functions.Function1 function12 = new kotlin.jvm.functions.Function1() { // from class: Yr.y
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.mihoyo.hyperion.video.upload.a.P(this.a, (java.lang.Throwable) obj);
                }
            };
            cy.c cVarF5 = bE.F5(gVar, new fy.g() { // from class: Yr.z
                public final void accept(java.lang.Object obj) {
                    com.mihoyo.hyperion.video.upload.a.Q(function12, obj);
                }
            });
            kotlin.jvm.internal.K.o(cVarF5, "subscribe(...)");
            Fs.k.f(cVarF5, this.a);
        }
    }

    public final void W(@D60.m com.luck.picture.lib.entity.LocalMedia localMedia) {
        if (localMedia != null) {
            this.b = localMedia;
        }
        if (!this.d && !this.n && Re.l0.a.l()) {
            J();
            return;
        }
        if (z()) {
            com.luck.picture.lib.PictureSelector.create(this.a).openGallery(com.luck.picture.lib.config.PictureMimeType.ofVideo()).maxSelectNum(1).isCamera(false).showFolderWindow(false).showCheckBox(false).showSelectedNum(false).forResult(190);
            return;
        }
        if (this.d) {
            K();
        } else if (Re.l0.a.o()) {
            K();
        } else {
            J();
        }
    }

    @Override // Yr.A
    public void a() {
        if (!this.d) {
            au.o.x("视频解析中", false, false, 6, (java.lang.Object) null);
        }
        com.mihoyo.hyperion.video.upload.a.c cVar = this.f;
        if (cVar != null) {
            cVar.onVideoUploadStateChange(com.mihoyo.hyperion.video.upload.a.b.TRANSCODING);
        }
    }

    @Override // Yr.A
    public void b(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "videoId");
        com.mihoyo.commlib.utils.LogUtils logUtils = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
        com.luck.picture.lib.entity.LocalMedia localMedia = this.b;
        logUtils.d("LevelSharePostVideoSelectView", "onUploadComplete " + (localMedia != null ? localMedia.getPath() : null) + " videoId:" + str);
        com.mihoyo.hyperion.video.upload.a.c cVar = this.f;
        if (cVar != null) {
            cVar.onVideoUploadProgress(100, 0.0f);
        }
        com.mihoyo.hyperion.video.upload.a.c cVar2 = this.f;
        if (cVar2 != null) {
            cVar2.onVideoUploadSuccess(str);
        }
    }

    public void c(boolean z, boolean z2, boolean z3) {
        com.mihoyo.commlib.utils.LogUtils logUtils = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
        com.luck.picture.lib.entity.LocalMedia localMedia = this.b;
        java.lang.String path = localMedia != null ? localMedia.getPath() : null;
        logUtils.d("LevelSharePostVideoSelectView", "onNetworkChanged " + path + " isLevelShareVideo:" + this.d);
        if (!this.d && z) {
            if (z2) {
                w().dismiss();
                if (this.k) {
                    return;
                }
                K();
                return;
            }
            if (E()) {
                nq.r.F(new nq.g0("Back", (java.lang.String) null, "ToolBar", (java.lang.Integer) null, (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (qq.a.a) null, "Pause", (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 3834, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, 3, (java.lang.Object) null);
            }
            if (this.k) {
                G();
            }
            J();
        }
    }

    @Override // Yr.A
    public void d(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "errorMSg");
        com.mihoyo.commlib.utils.LogUtils logUtils = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
        com.luck.picture.lib.entity.LocalMedia localMedia = this.b;
        logUtils.d("LevelSharePostVideoSelectView", "onUploadError " + (localMedia != null ? localMedia.getPath() : null));
        com.mihoyo.hyperion.video.upload.a.c cVar = this.f;
        if (cVar != null) {
            cVar.onVideoUploadStateChange(com.mihoyo.hyperion.video.upload.a.b.ERROR);
        }
    }

    @Override // Yr.A
    public void e() {
        com.mihoyo.hyperion.video.upload.a.c cVar = this.f;
        if (cVar != null) {
            cVar.onVideoUploadStateChange(com.mihoyo.hyperion.video.upload.a.b.PAUSE);
        }
    }

    @Override // Yr.A
    public void f(int i, float f) {
        this.i = i;
        com.mihoyo.hyperion.video.upload.a.c cVar = this.f;
        if (cVar != null) {
            cVar.onVideoUploadStateChange(com.mihoyo.hyperion.video.upload.a.b.UPLOADING);
        }
        com.mihoyo.hyperion.video.upload.a.c cVar2 = this.f;
        if (cVar2 != null) {
            cVar2.onVideoUploadProgress(i, f);
        }
    }

    @Override // Yr.A
    @D60.m
    public androidx.fragment.app.FragmentActivity fetchActivity() {
        if (this.c || this.d) {
            return this.a;
        }
        return null;
    }

    public final void v() {
        com.mihoyo.commlib.utils.LogUtils logUtils = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
        com.luck.picture.lib.entity.LocalMedia localMedia = this.b;
        logUtils.d("LevelSharePostVideoSelectView", "cancelVideoUpload: " + (localMedia != null ? localMedia.getPath() : null));
        this.k = false;
        x().u();
    }

    public final Ve.q w() {
        return (Ve.q) this.m.getValue();
    }

    public final Yr.P x() {
        return (Yr.P) this.j.getValue();
    }

    public final com.luck.picture.lib.dialog.PictureDialog y() {
        return (com.luck.picture.lib.dialog.PictureDialog) this.l.getValue();
    }

    public final boolean z() {
        com.luck.picture.lib.entity.LocalMedia localMedia = this.b;
        if (localMedia != null) {
            return true ^ new java.io.File(localMedia.getPath()).exists();
        }
        return true;
    }

    public /* synthetic */ a(androidx.fragment.app.FragmentActivity fragmentActivity, com.luck.picture.lib.entity.LocalMedia localMedia, boolean z, boolean z2, java.lang.String str, com.mihoyo.hyperion.video.upload.a.c cVar, com.mihoyo.hyperion.video.upload.a.InterfaceC0088a interfaceC0088a, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentActivity, localMedia, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? "" : str, cVar, interfaceC0088a);
    }
}
