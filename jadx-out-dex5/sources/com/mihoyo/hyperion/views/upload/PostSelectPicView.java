package com.mihoyo.hyperion.views.upload;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nPostSelectPicView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostSelectPicView.kt\ncom/mihoyo/hyperion/views/upload/PostSelectPicView\n+ 2 ViewPostSelectPic.kt\nkotlinx/android/synthetic/main/view_post_select_pic/view/ViewPostSelectPicKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,535:1\n8#2:536\n8#2:537\n8#2:538\n8#2:539\n1878#3,2:540\n1880#3:543\n1878#3,3:544\n1869#3,2:547\n1563#3:549\n1634#3,3:550\n1869#3,2:553\n1878#3,3:555\n1563#3:558\n1634#3,3:559\n1563#3:562\n1634#3,3:563\n1563#3:566\n1634#3,3:567\n1#4:542\n*S KotlinDebug\n*F\n+ 1 PostSelectPicView.kt\ncom/mihoyo/hyperion/views/upload/PostSelectPicView\n*L\n166#1:536\n172#1:537\n179#1:538\n218#1:539\n241#1:540,2\n241#1:543\n260#1:544,3\n270#1:547,2\n301#1:549\n301#1:550,3\n312#1:553,2\n352#1:555,3\n403#1:558\n403#1:559,3\n426#1:562\n426#1:563,3\n446#1:566\n446#1:567,3\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PostSelectPicView extends android.widget.FrameLayout {

    @D60.l
    public static final com.mihoyo.hyperion.views.upload.PostSelectPicView.a q = new com.mihoyo.hyperion.views.upload.PostSelectPicView.a(null);
    public static final int r = 8;
    public static final int s = 0;
    public static final int t = 1;
    public static final int u = 2;
    public int a;
    public boolean b;
    public boolean c;
    public boolean d;

    @D60.l
    public final com.mihoyo.hyperion.views.upload.a.InterfaceC0096a e;

    @D60.l
    public final kotlin.Lazy f;
    public int g;
    public int h;

    @D60.m
    public com.mihoyo.hyperion.views.upload.PostSelectPicView.b i;
    public int j;
    public int k;

    @D60.l
    public java.lang.String l;

    @D60.l
    public final java.util.ArrayList<cy.c> m;

    @D60.l
    public java.lang.String n;

    @D60.l
    public final java.util.HashMap<java.lang.String, cy.c> o;
    public long p;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public interface b {

        public static final class a {
            public static void a(@D60.l com.mihoyo.hyperion.views.upload.PostSelectPicView.b bVar, @D60.l com.luck.picture.lib.entity.LocalMedia localMedia) {
                kotlin.jvm.internal.K.p(localMedia, "image");
            }
        }

        void a(@D60.l com.luck.picture.lib.entity.LocalMedia localMedia);

        void b(@D60.l com.luck.picture.lib.entity.LocalMedia localMedia);

        void c(@D60.l com.luck.picture.lib.entity.LocalMedia localMedia);
    }

    @x0.v(parameters = 1)
    public static final class c extends androidx.recyclerview.widget.RecyclerView.o {
        public static final int b = 0;
        public final int a;

        public c(int i) {
            this.a = i;
        }

        public void getItemOffsets(@D60.l android.graphics.Rect rect, @D60.l android.view.View view, @D60.l androidx.recyclerview.widget.RecyclerView recyclerView, @D60.l androidx.recyclerview.widget.RecyclerView.B b2) {
            kotlin.jvm.internal.K.p(rect, "outRect");
            kotlin.jvm.internal.K.p(view, "view");
            kotlin.jvm.internal.K.p(recyclerView, "parent");
            kotlin.jvm.internal.K.p(b2, "state");
            int i = this.a;
            rect.left = i;
            rect.bottom = i;
        }
    }

    public static final class d extends androidx.recyclerview.widget.o.f {
        public d() {
        }

        public boolean A(androidx.recyclerview.widget.RecyclerView recyclerView, androidx.recyclerview.widget.RecyclerView.F f, androidx.recyclerview.widget.RecyclerView.F f2) {
            kotlin.jvm.internal.K.p(recyclerView, "recyclerView");
            kotlin.jvm.internal.K.p(f, "viewHolder");
            kotlin.jvm.internal.K.p(f2, "target");
            int adapterPosition = f.getAdapterPosition();
            int adapterPosition2 = f2.getAdapterPosition();
            int size = com.mihoyo.hyperion.views.upload.PostSelectPicView.this.getAdapter().G().size();
            if (adapterPosition2 < size && adapterPosition < size) {
                com.mihoyo.hyperion.views.upload.PostSelectPicView.this.getAdapter().G().add(adapterPosition2, com.mihoyo.hyperion.views.upload.PostSelectPicView.this.getAdapter().G().remove(adapterPosition));
                com.mihoyo.hyperion.views.upload.PostSelectPicView.this.getAdapter().notifyItemMoved(adapterPosition, adapterPosition2);
            }
            return true;
        }

        public void D(androidx.recyclerview.widget.RecyclerView.F f, int i) {
            kotlin.jvm.internal.K.p(f, "viewHolder");
        }

        public int l(androidx.recyclerview.widget.RecyclerView recyclerView, androidx.recyclerview.widget.RecyclerView.F f) {
            kotlin.jvm.internal.K.p(recyclerView, "recyclerView");
            kotlin.jvm.internal.K.p(f, "viewHolder");
            return f.getAdapterPosition() >= com.mihoyo.hyperion.views.upload.PostSelectPicView.this.getAdapter().G().size() ? androidx.recyclerview.widget.o.f.v(0, 0) : androidx.recyclerview.widget.o.f.v(15, 0);
        }

        public boolean t() {
            return true;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public PostSelectPicView(@D60.l android.content.Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    public static /* synthetic */ void B(com.mihoyo.hyperion.views.upload.PostSelectPicView postSelectPicView, java.util.List list, int i, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        postSelectPicView.A(list, i);
    }

    public static final Ky.N0 E(com.mihoyo.hyperion.views.upload.PostSelectPicView postSelectPicView, ls.g gVar, java.lang.Throwable th) {
        if (th instanceof Be.a) {
            android.content.Context context = postSelectPicView.getContext();
            kotlin.jvm.internal.K.o(context, "getContext(...)");
            Re.P.I0(context, ((Be.a) th).b(), false, false, 6, (java.lang.Object) null);
        }
        postSelectPicView.w(gVar.e());
        return Ky.N0.a;
    }

    public static final void F(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final Ky.N0 G(com.mihoyo.hyperion.views.upload.PostSelectPicView postSelectPicView, ls.g gVar, java.lang.String str) {
        kotlin.jvm.internal.K.m(str);
        postSelectPicView.x(str, gVar.e());
        return Ky.N0.a;
    }

    public static final void H(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.mihoyo.hyperion.views.upload.a getAdapter() {
        return (com.mihoyo.hyperion.views.upload.a) this.f.getValue();
    }

    private final com.luck.picture.lib.PictureSelectionModel getCommonSelector() {
        java.lang.String string;
        int i = this.g;
        int i2 = this.k;
        if (i > i2) {
            string = getContext().getString(wn.m.r.Fa, java.lang.Integer.valueOf(i2));
            i = i2;
        } else if (this.b || this.c) {
            i = this.j;
            string = "";
        } else {
            string = getContext().getString(wn.m.r.Ea, java.lang.Integer.valueOf(i));
        }
        android.content.Context context = getContext();
        kotlin.jvm.internal.K.o(context, "getContext(...)");
        com.luck.picture.lib.PictureSelectionModel pictureSelectionModelOverMaxMessage = com.luck.picture.lib.PictureSelector.create(Re.p.c(context)).openGallery(com.luck.picture.lib.config.PictureMimeType.ofImage()).isGif(true).maxSelectNum(i).overMaxMessage(string);
        if (!JA.P.O3(this.l)) {
            pictureSelectionModelOverMaxMessage.confirmText(this.l);
        }
        kotlin.jvm.internal.K.o(pictureSelectionModelOverMaxMessage, "apply(...)");
        return pictureSelectionModelOverMaxMessage;
    }

    public static final com.mihoyo.hyperion.views.upload.a h(android.content.Context context, com.mihoyo.hyperion.views.upload.PostSelectPicView postSelectPicView) {
        return new com.mihoyo.hyperion.views.upload.a(context, postSelectPicView.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void o(com.mihoyo.hyperion.views.upload.PostSelectPicView postSelectPicView, android.os.Bundle bundle, java.util.List list, boolean z, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            bundle = new android.os.Bundle();
        }
        if ((i & 2) != 0) {
            list = Ny.H.H();
        }
        if ((i & 4) != 0) {
            z = true;
        }
        postSelectPicView.n(bundle, list, z);
    }

    public static /* synthetic */ void q(com.mihoyo.hyperion.views.upload.PostSelectPicView postSelectPicView, int i, int i2, int i3, int i4, java.lang.String str, java.lang.String str2, int i5, java.lang.Object obj) {
        if ((i5 & 1) != 0) {
            i = 5;
        }
        postSelectPicView.p(i, (i5 & 2) != 0 ? i : i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) == 0 ? i4 : 0, (i5 & 16) != 0 ? "" : str, (i5 & 32) != 0 ? "" : str2);
    }

    public static final void u(com.mihoyo.hyperion.views.upload.PostSelectPicView postSelectPicView, int i, int i2) {
        if (i == 0) {
            if (postSelectPicView.b) {
                nq.r.z(new nq.g0("Picture", (java.lang.String) null, "Content", (java.lang.Integer) null, (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (qq.a.a) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 4090, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, false, 14, (java.lang.Object) null);
            }
            if (postSelectPicView.d) {
                o(postSelectPicView, null, null, false, 7, null);
                return;
            } else {
                postSelectPicView.m();
                return;
            }
        }
        if (i != 1) {
            if (i != 2) {
                return;
            }
            postSelectPicView.z();
        } else {
            if (i2 < 0) {
                return;
            }
            if (postSelectPicView.getCoverIndex() == i2 && postSelectPicView.getAdapter().G().size() >= 2) {
                postSelectPicView.setCoverIndex(0);
            }
            if (postSelectPicView.getAdapter().G().isEmpty()) {
                return;
            }
            ls.g gVarRemove = postSelectPicView.getAdapter().G().remove(i2);
            postSelectPicView.j(gVarRemove.e());
            com.mihoyo.hyperion.views.upload.PostSelectPicView.b bVar = postSelectPicView.i;
            if (bVar != null) {
                bVar.a(gVarRemove.d());
            }
            postSelectPicView.getAdapter().notifyItemRemoved(i2);
            postSelectPicView.g++;
        }
    }

    public final void A(@D60.l java.util.List<java.lang.String> list, int i) {
        kotlin.jvm.internal.K.p(list, "imgs");
        int i2 = 0;
        for (java.lang.Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                Ny.H.Z();
            }
            java.lang.String str = (java.lang.String) obj;
            com.luck.picture.lib.entity.LocalMedia localMedia = new com.luck.picture.lib.entity.LocalMedia();
            boolean z = true;
            localMedia.setMimeType(1);
            localMedia.setPath(str);
            if (i != i2) {
                z = false;
            }
            localMedia.setCover(z);
            localMedia.setUploadImgUrl(str);
            getAdapter().G().add(new ls.g(localMedia));
            i2 = i3;
        }
        getAdapter().notifyDataSetChanged();
        this.g = uz.u.u(this.j - getAdapter().G().size(), 0);
    }

    public final void C(@D60.l com.luck.picture.lib.entity.LocalMedia localMedia) {
        kotlin.jvm.internal.K.p(localMedia, "cover");
        int coverIndex = getCoverIndex();
        if (coverIndex < 0 || coverIndex >= getAdapter().G().size()) {
            return;
        }
        ls.g gVar = new ls.g(localMedia);
        getAdapter().G().set(coverIndex, gVar);
        getAdapter().notifyItemChanged(coverIndex);
        D(gVar);
    }

    public final void D(final ls.g gVar) {
        this.a++;
        java.lang.String pathToUpload = com.mihoyo.hyperion.utils.LocalMediaExtKt.getPathToUpload(gVar.d());
        java.io.File file = new java.io.File(pathToUpload);
        gVar.h(ls.q.UPLOADING);
        java.lang.String strG = Re.f0.g(pathToUpload);
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        long j = this.p;
        this.p = 1 + j;
        gVar.g(strG + jCurrentTimeMillis + "_" + j);
        Wx.B bE = Re.P.E(com.mihoyo.hyperion.upload.image.c.S(com.mihoyo.hyperion.upload.image.c.a, file, (java.lang.String) null, false, (Pq.m) null, getAdapter().I() == 0 ? this.n : "", true, (kotlin.jvm.functions.Function1) null, 78, (java.lang.Object) null));
        final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: ls.k
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.views.upload.PostSelectPicView.G(this.a, gVar, (java.lang.String) obj);
            }
        };
        fy.g gVar2 = new fy.g() { // from class: ls.l
            public final void accept(java.lang.Object obj) {
                com.mihoyo.hyperion.views.upload.PostSelectPicView.H(function1, obj);
            }
        };
        final kotlin.jvm.functions.Function1 function12 = new kotlin.jvm.functions.Function1() { // from class: ls.m
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.views.upload.PostSelectPicView.E(this.a, gVar, (java.lang.Throwable) obj);
            }
        };
        cy.c cVarF5 = bE.F5(gVar2, new fy.g() { // from class: ls.n
            public final void accept(java.lang.Object obj) {
                com.mihoyo.hyperion.views.upload.PostSelectPicView.F(function12, obj);
            }
        });
        kotlin.jvm.internal.K.o(cVarF5, "subscribe(...)");
        cy.c cVarI = Fs.k.i(cVarF5, getContext());
        this.m.add(cVarI);
        this.o.put(gVar.e(), cVarI);
    }

    public final int getCoverIndex() {
        return getAdapter().F();
    }

    @D60.l
    public final java.util.List<java.lang.String> getImgList() {
        java.util.List<ls.g> listG = getAdapter().G();
        java.util.ArrayList arrayList = new java.util.ArrayList(Ny.I.b0(listG, 10));
        java.util.Iterator<T> it = listG.iterator();
        while (it.hasNext()) {
            java.lang.String uploadImgUrl = ((ls.g) it.next()).d().getUploadImgUrl();
            if (uploadImgUrl == null) {
                uploadImgUrl = "";
            }
            arrayList.add(uploadImgUrl);
        }
        return Ny.S.b6(arrayList);
    }

    public final int getRemainSelectCount() {
        return this.g;
    }

    @D60.l
    public final java.util.List<ls.g> getSelectedImageList() {
        return new java.util.ArrayList(getAdapter().G());
    }

    public final int getUploadImgCount() {
        return this.a;
    }

    public final void i(@D60.l java.util.List<? extends com.luck.picture.lib.entity.LocalMedia> list) {
        kotlin.jvm.internal.K.p(list, "selectList");
        java.util.List<? extends com.luck.picture.lib.entity.LocalMedia> list2 = list;
        java.util.ArrayList arrayList = new java.util.ArrayList(Ny.I.b0(list2, 10));
        java.util.Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new ls.g((com.luck.picture.lib.entity.LocalMedia) it.next()));
        }
        this.g = uz.u.u(this.g - arrayList.size(), 0);
        int size = getAdapter().G().size();
        getAdapter().G().addAll(arrayList);
        if (getAdapter().G().size() == this.j) {
            getAdapter().notifyItemRemoved(size);
        }
        getAdapter().notifyItemRangeInserted(size, arrayList.size());
        java.util.Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            D((ls.g) it2.next());
        }
    }

    public final void j(java.lang.String str) {
        if (!JA.P.O3(str) && com.mihoyo.hyperion.manager.AppConfig.get().isOptEnable()) {
            cy.c cVar = this.o.get(str);
            if (cVar != null && !cVar.isDisposed()) {
                com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("PostSelectPicView", "取消上传: tag=" + str);
                cVar.dispose();
                this.a = uz.u.u(this.a + (-1), 0);
            }
            this.o.remove(str);
            kotlin.jvm.internal.u0.a(this.m).remove(cVar);
        }
    }

    public final void k(@D60.l java.util.List<? extends com.luck.picture.lib.entity.LocalMedia> list) {
        java.lang.Object next;
        kotlin.jvm.internal.K.p(list, "list");
        l();
        this.a = 0;
        java.util.ArrayList arrayList = new java.util.ArrayList(getAdapter().G());
        getAdapter().G().clear();
        int i = 0;
        for (java.lang.Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                Ny.H.Z();
            }
            com.luck.picture.lib.entity.LocalMedia localMedia = (com.luck.picture.lib.entity.LocalMedia) obj;
            java.util.Iterator it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (kotlin.jvm.internal.K.g(localMedia.getPath(), ((ls.g) next).d().getPath())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ls.g gVar = (ls.g) next;
            if (gVar == null) {
                gVar = new ls.g(localMedia);
            }
            if (i >= getAdapter().G().size()) {
                getAdapter().G().add(gVar);
            } else {
                getAdapter().G().set(i, gVar);
            }
            if (gVar.d().getUploadImgUrl() == null) {
                D(gVar);
            }
            i = i2;
        }
        while (getAdapter().G().size() > list.size()) {
            Ny.M.O0(getAdapter().G());
        }
        getAdapter().notifyDataSetChanged();
        int i3 = 0;
        for (java.lang.Object obj2 : getAdapter().G()) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                Ny.H.Z();
            }
            java.lang.String uploadImgUrl = ((ls.g) obj2).d().getUploadImgUrl();
            if (uploadImgUrl != null && uploadImgUrl.length() != 0) {
                getAdapter().notifyItemChanged(i3);
            }
            i3 = i4;
        }
        this.g = uz.u.u(this.j - getAdapter().G().size(), 0);
    }

    public final void l() {
        for (cy.c cVar : this.m) {
            if (!cVar.isDisposed()) {
                cVar.dispose();
            }
        }
        this.m.clear();
        this.o.clear();
    }

    public final void m() {
        java.util.ArrayList arrayList;
        com.luck.picture.lib.PictureSelectionModel commonSelector = getCommonSelector();
        if (this.c || this.b) {
            java.util.List<ls.g> listG = getAdapter().G();
            java.util.ArrayList arrayList2 = new java.util.ArrayList(Ny.I.b0(listG, 10));
            java.util.Iterator<T> it = listG.iterator();
            while (it.hasNext()) {
                arrayList2.add(((ls.g) it.next()).d());
            }
            arrayList = arrayList2;
        } else {
            arrayList = new java.util.ArrayList();
        }
        commonSelector.selectionMedia(arrayList).forResult(188);
    }

    public final void n(@D60.l android.os.Bundle bundle, @D60.l java.util.List<? extends com.luck.picture.lib.entity.LocalMedia> list, boolean z) {
        kotlin.jvm.internal.K.p(bundle, "extra");
        kotlin.jvm.internal.K.p(list, "selectedImages");
        com.luck.picture.lib.PictureSelectionModel commonSelector = getCommonSelector();
        if (list.isEmpty()) {
            if (this.c || this.b) {
                java.util.List<ls.g> listG = getAdapter().G();
                java.util.ArrayList arrayList = new java.util.ArrayList(Ny.I.b0(listG, 10));
                java.util.Iterator<T> it = listG.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ls.g) it.next()).d());
                }
                list = arrayList;
            } else {
                list = Ny.H.H();
            }
        }
        com.luck.picture.lib.PictureSelectionModel pictureSelectionModelTargetActivity = commonSelector.selectionMedia(list).targetActivity(com.luck.picture.lib.PictureSelectActivity2.class, bundle);
        if (!z) {
            pictureSelectionModelTargetActivity.overridePendingTransition(0, 0);
        }
        pictureSelectionModelTargetActivity.forResult(188);
    }

    public final void p(int i, int i2, int i3, int i4, @D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "confirmText");
        kotlin.jvm.internal.K.p(str2, "pageName");
        this.n = str2;
        this.l = str;
        this.g = i;
        this.h = i3;
        cu.l.a(this, wn.m.j.Tf, androidx.recyclerview.widget.RecyclerView.class).setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(getContext(), 3, 1, false));
        cu.l.a(this, wn.m.j.Tf, androidx.recyclerview.widget.RecyclerView.class).addItemDecoration(new com.mihoyo.hyperion.views.upload.PostSelectPicView.c(20));
        getAdapter().X(i3);
        getAdapter().U(i4);
        getAdapter().W(i);
        this.j = i;
        this.k = i2;
        cu.l.a(this, wn.m.j.Tf, androidx.recyclerview.widget.RecyclerView.class).setAdapter(getAdapter());
        new androidx.recyclerview.widget.o(new com.mihoyo.hyperion.views.upload.PostSelectPicView.d()).g(cu.l.a(this, wn.m.j.Tf, androidx.recyclerview.widget.RecyclerView.class));
    }

    public final boolean r() {
        return this.d;
    }

    public final boolean s() {
        return this.b;
    }

    public final void setCoverIndex(int i) {
        getAdapter().T(i);
    }

    public final void setEnterAlbum2(boolean z) {
        this.d = z;
    }

    public final void setInstant(boolean z) {
        this.b = z;
    }

    public final void setKeepSelectedImageOnReopen(boolean z) {
        this.c = z;
    }

    public final void setSelectPicListener(@D60.l com.mihoyo.hyperion.views.upload.PostSelectPicView.b bVar) {
        kotlin.jvm.internal.K.p(bVar, "listener");
        this.i = bVar;
    }

    public final boolean t() {
        return this.c;
    }

    public final void v() {
        com.luck.picture.lib.tools.PictureFileUtils.deleteCacheDirFile(getContext());
    }

    public final void w(java.lang.String str) {
        java.lang.Object next;
        this.a--;
        this.o.remove(str);
        java.util.Iterator<T> it = getAdapter().G().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (kotlin.jvm.internal.K.g(((ls.g) next).e(), str)) {
                    break;
                }
            }
        }
        ls.g gVar = (ls.g) next;
        if (gVar != null) {
            gVar.h(ls.q.FAIL);
            getAdapter().notifyItemChanged(getAdapter().G().indexOf(gVar));
            com.mihoyo.hyperion.views.upload.PostSelectPicView.b bVar = this.i;
            if (bVar != null) {
                bVar.c(gVar.d());
            }
        }
    }

    public final void x(java.lang.String str, java.lang.String str2) {
        java.lang.Object next;
        this.a--;
        this.o.remove(str2);
        java.util.Iterator<T> it = getAdapter().G().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (kotlin.jvm.internal.K.g(((ls.g) next).e(), str2)) {
                    break;
                }
            }
        }
        ls.g gVar = (ls.g) next;
        if (gVar != null) {
            gVar.h(ls.q.SUCCESS);
            gVar.d().setUploadImgUrl(str);
            getAdapter().notifyItemChanged(getAdapter().G().indexOf(gVar));
            com.mihoyo.hyperion.views.upload.PostSelectPicView.b bVar = this.i;
            if (bVar != null) {
                bVar.b(gVar.d());
            }
        }
    }

    public final void y(@D60.l com.mihoyo.hyperion.views.upload.a.b bVar) {
        kotlin.jvm.internal.K.p(bVar, "listener");
        getAdapter().S(bVar);
    }

    public final void z() {
        android.content.Context context = getContext();
        kotlin.jvm.internal.K.o(context, "getContext(...)");
        com.luck.picture.lib.PictureSelector.create(Re.p.c(context)).openGallery(com.luck.picture.lib.config.PictureMimeType.ofImage()).isGif(true).maxSelectNum(1).targetActivity(com.luck.picture.lib.PictureSelectActivity2.class, (android.os.Bundle) null).forResult(189);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public PostSelectPicView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    public /* synthetic */ PostSelectPicView(android.content.Context context, android.util.AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @kz.j
    public PostSelectPicView(@D60.l final android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.K.p(context, "context");
        this.e = new com.mihoyo.hyperion.views.upload.a.InterfaceC0096a() { // from class: ls.o
            @Override // com.mihoyo.hyperion.views.upload.a.InterfaceC0096a
            public final void a(int i2, int i3) {
                com.mihoyo.hyperion.views.upload.PostSelectPicView.u(this.a, i2, i3);
            }
        };
        this.f = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: ls.p
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.upload.PostSelectPicView.h(context, this);
            }
        });
        this.j = 5;
        this.k = 5;
        this.l = "";
        this.m = new java.util.ArrayList<>();
        this.n = "";
        this.o = new java.util.HashMap<>();
        android.view.LayoutInflater.from(context).inflate(wn.m.m.G5, this);
    }
}
