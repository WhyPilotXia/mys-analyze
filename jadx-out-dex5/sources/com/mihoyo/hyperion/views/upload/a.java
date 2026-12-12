package com.mihoyo.hyperion.views.upload;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nGridImageAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GridImageAdapter.kt\ncom/mihoyo/hyperion/views/upload/GridImageAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,257:1\n1878#2,3:258\n1878#2,3:261\n256#3,2:264\n256#3,2:266\n256#3,2:268\n*S KotlinDebug\n*F\n+ 1 GridImageAdapter.kt\ncom/mihoyo/hyperion/views/upload/GridImageAdapter\n*L\n67#1:258,3\n74#1:261,3\n149#1:264,2\n175#1:266,2\n178#1:268,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class a extends androidx.recyclerview.widget.RecyclerView.h<com.mihoyo.hyperion.views.upload.a.c> {
    public static final int o = 8;

    @D60.l
    public final android.content.Context e;

    @D60.l
    public final com.mihoyo.hyperion.views.upload.a.InterfaceC0096a f;
    public final int g;
    public final int h;

    @D60.l
    public final android.view.LayoutInflater i;

    @D60.l
    public java.util.List<ls.g> j;
    public int k;
    public int l;
    public int m;

    @D60.m
    public com.mihoyo.hyperion.views.upload.a.b n;

    /* renamed from: com.mihoyo.hyperion.views.upload.a$a, reason: collision with other inner class name */
    public interface InterfaceC0096a {
        void a(int i, int i2);
    }

    public interface b {
        void a(int i, @D60.l android.view.View view);
    }

    public final class c extends androidx.recyclerview.widget.RecyclerView.F {

        @D60.m
        public final android.widget.ImageView a;

        @D60.m
        public final android.widget.ImageView b;

        @D60.m
        public final android.widget.LinearLayout c;

        @D60.m
        public final android.widget.TextView d;

        @D60.m
        public final android.widget.ProgressBar e;

        @D60.m
        public final android.widget.TextView f;

        @D60.m
        public final android.widget.TextView g;
        public final /* synthetic */ com.mihoyo.hyperion.views.upload.a h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@D60.l com.mihoyo.hyperion.views.upload.a aVar, android.view.View view) {
            super(view);
            kotlin.jvm.internal.K.p(view, "view");
            this.h = aVar;
            this.a = (android.widget.ImageView) view.findViewById(wn.m.j.f8);
            this.b = (android.widget.ImageView) view.findViewById(wn.m.j.Wb);
            this.c = (android.widget.LinearLayout) view.findViewById(wn.m.j.Ub);
            this.d = (android.widget.TextView) view.findViewById(wn.m.j.Vb);
            this.e = (android.widget.ProgressBar) view.findViewById(wn.m.j.Fc);
            this.f = (android.widget.TextView) view.findViewById(wn.m.j.ma);
            this.g = (android.widget.TextView) view.findViewById(wn.m.j.Q7);
        }

        @D60.m
        public final android.widget.TextView o() {
            return this.g;
        }

        @D60.m
        public final android.widget.LinearLayout p() {
            return this.c;
        }

        @D60.m
        public final android.widget.TextView t() {
            return this.d;
        }

        @D60.m
        public final android.widget.ImageView u() {
            return this.b;
        }

        @D60.m
        public final android.widget.ImageView w() {
            return this.a;
        }

        @D60.m
        public final android.widget.ProgressBar x() {
            return this.e;
        }

        @D60.m
        public final android.widget.TextView y() {
            return this.f;
        }
    }

    public a(@D60.l android.content.Context context, @D60.l com.mihoyo.hyperion.views.upload.a.InterfaceC0096a interfaceC0096a) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(interfaceC0096a, "mOnAddPicClickListener");
        this.e = context;
        this.f = interfaceC0096a;
        this.g = 1;
        this.h = 2;
        android.view.LayoutInflater layoutInflaterFrom = android.view.LayoutInflater.from(context);
        kotlin.jvm.internal.K.o(layoutInflaterFrom, "from(...)");
        this.i = layoutInflaterFrom;
        this.j = new java.util.ArrayList();
        this.k = 50;
    }

    private final boolean J(int i) {
        return i == (this.j.isEmpty() ? 0 : this.j.size());
    }

    public static final void L(com.mihoyo.hyperion.views.upload.a aVar, com.mihoyo.hyperion.views.upload.a.c cVar, android.view.View view) {
        aVar.f.a(0, cVar.getAdapterPosition());
    }

    public static final void M(com.mihoyo.hyperion.views.upload.a aVar, com.mihoyo.hyperion.views.upload.a.c cVar, android.view.View view) {
        aVar.f.a(1, cVar.getAdapterPosition());
    }

    public static final Ky.N0 N(com.mihoyo.hyperion.views.upload.a aVar, com.mihoyo.hyperion.views.upload.a.c cVar) {
        aVar.f.a(2, cVar.getAdapterPosition());
        return Ky.N0.a;
    }

    public static final void O(final com.mihoyo.hyperion.views.upload.a aVar, final com.mihoyo.hyperion.views.upload.a.c cVar, java.lang.String str, final int i, android.view.View view) {
        if (aVar.m == 2) {
            aVar.f.a(2, cVar.getAdapterPosition());
            return;
        }
        android.content.Context context = aVar.e;
        kotlin.jvm.internal.K.m(str);
        new com.mihoyo.hyperion.views.upload.b(context, str, new com.mihoyo.hyperion.views.upload.b.a() { // from class: ls.f
            @Override // com.mihoyo.hyperion.views.upload.b.a
            public final void a() {
                com.mihoyo.hyperion.views.upload.a.P(i, aVar, cVar);
            }
        }).show();
    }

    public static final void P(int i, com.mihoyo.hyperion.views.upload.a aVar, com.mihoyo.hyperion.views.upload.a.c cVar) {
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("kkkkkkkk onCoverIndex -> " + i);
        aVar.T(cVar.getAdapterPosition());
    }

    public static final void R(com.mihoyo.hyperion.views.upload.a aVar, kotlin.jvm.internal.k0.h hVar, android.view.View view) {
        com.mihoyo.hyperion.views.upload.a.b bVar = aVar.n;
        if (bVar != null) {
            int adapterPosition = ((com.mihoyo.hyperion.views.upload.a.c) hVar.a).getAdapterPosition();
            kotlin.jvm.internal.K.m(view);
            bVar.a(adapterPosition, view);
        }
    }

    public final int F() {
        int i = 0;
        for (java.lang.Object obj : this.j) {
            int i2 = i + 1;
            if (i < 0) {
                Ny.H.Z();
            }
            if (((ls.g) obj).d().isCover()) {
                return i;
            }
            i = i2;
        }
        return 0;
    }

    @D60.l
    public final java.util.List<ls.g> G() {
        return this.j;
    }

    public final int H() {
        return this.k;
    }

    public final int I() {
        return this.m;
    }

    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@D60.l final com.mihoyo.hyperion.views.upload.a.c cVar, final int i) {
        java.lang.String path;
        kotlin.jvm.internal.K.p(cVar, "viewHolder");
        if (getItemViewType(i) == this.g) {
            if (this.m == 2) {
                ((androidx.recyclerview.widget.RecyclerView.F) cVar).itemView.setBackgroundResource(wn.m.h.G2);
                android.widget.TextView textViewY = cVar.y();
                if (textViewY != null) {
                    textViewY.setText("添加封面");
                }
            } else {
                android.widget.TextView textViewY2 = cVar.y();
                if (textViewY2 != null) {
                    textViewY2.setText("添加图片");
                }
            }
            ((androidx.recyclerview.widget.RecyclerView.F) cVar).itemView.setOnClickListener(new android.view.View.OnClickListener() { // from class: ls.a
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view) {
                    com.mihoyo.hyperion.views.upload.a.L(this.a, cVar, view);
                }
            });
            return;
        }
        android.widget.LinearLayout linearLayoutP = cVar.p();
        if (linearLayoutP != null) {
            linearLayoutP.setVisibility(!this.j.isEmpty() && i == F() ? 0 : 8);
        }
        android.widget.ImageView imageViewU = cVar.u();
        if (imageViewU != null) {
            imageViewU.setVisibility(this.m == 2 ? 8 : 0);
        }
        android.widget.ImageView imageViewU2 = cVar.u();
        if (imageViewU2 != null) {
            imageViewU2.setOnClickListener(new android.view.View.OnClickListener() { // from class: ls.b
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view) {
                    com.mihoyo.hyperion.views.upload.a.M(this.a, cVar, view);
                }
            });
        }
        if (this.m == 2) {
            android.widget.TextView textViewT = cVar.t();
            if (textViewT != null) {
                textViewT.setText("修改封面");
            }
            android.widget.LinearLayout linearLayoutP2 = cVar.p();
            if (linearLayoutP2 != null) {
                Re.P.o0(linearLayoutP2, new kotlin.jvm.functions.Function0() { // from class: ls.c
                    public final java.lang.Object invoke() {
                        return com.mihoyo.hyperion.views.upload.a.N(this.a, cVar);
                    }
                });
            }
        } else {
            android.widget.TextView textViewT2 = cVar.t();
            if (textViewT2 != null) {
                textViewT2.setText("封面");
            }
        }
        ls.g gVar = this.j.get(i);
        com.luck.picture.lib.entity.LocalMedia localMediaD = gVar.d();
        android.widget.ProgressBar progressBarX = cVar.x();
        if (progressBarX != null) {
            java.lang.String uploadImgUrl = localMediaD.getUploadImgUrl();
            progressBarX.setVisibility((uploadImgUrl == null || uploadImgUrl.length() == 0) && gVar.f() != ls.q.FAIL ? 0 : 8);
        }
        android.widget.TextView textViewO = cVar.o();
        if (textViewO != null) {
            textViewO.setVisibility(gVar.f() == ls.q.FAIL ? 0 : 8);
        }
        final java.lang.String path2 = "";
        if (!localMediaD.isCompressed() ? !localMediaD.isCut() ? (path = localMediaD.getPath()) != null : (path = localMediaD.getCutPath()) != null : (path = localMediaD.getCompressPath()) != null) {
            path2 = path;
        }
        if (path2.length() == 0) {
            return;
        }
        int mimeType = localMediaD.getMimeType();
        if (mimeType != 1) {
            if (mimeType != 2) {
                return;
            }
            android.content.Context context = ((androidx.recyclerview.widget.RecyclerView.F) cVar).itemView.getContext();
            kotlin.jvm.internal.K.o(context, "getContext(...)");
            Ge.g gVarK2 = Ge.e.j(context).j0(path2).K2(0.5f);
            android.widget.ImageView imageViewW = cVar.w();
            if (imageViewW == null) {
                return;
            }
            gVarK2.l1(imageViewW);
            return;
        }
        Ge.n nVar = Ge.n.a;
        android.widget.ImageView imageViewW2 = cVar.w();
        if (imageViewW2 == null) {
            return;
        }
        Ge.n.i(nVar, imageViewW2, path2, Re.P.Z(4), true, false, (android.widget.ImageView.ScaleType) null, (android.graphics.drawable.Drawable) null, Re.P.Z(java.lang.Integer.valueOf(com.mihoyo.platform.utilities.permissions.XPermissionUtils.CODE_CAMERA)), Re.P.Z(java.lang.Integer.valueOf(com.mihoyo.platform.utilities.permissions.XPermissionUtils.CODE_CAMERA)), Re.P.Z(java.lang.Integer.valueOf(com.mihoyo.platform.utilities.permissions.XPermissionUtils.CODE_CAMERA)), Re.P.Z(java.lang.Integer.valueOf(com.mihoyo.platform.utilities.permissions.XPermissionUtils.CODE_CAMERA)), false, (kotlin.jvm.functions.Function0) null, (kotlin.jvm.functions.Function0) null, (android.graphics.drawable.Drawable) null, false, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 522336, (java.lang.Object) null);
        int i2 = this.m;
        if (i2 != 0 && i2 != 2) {
            android.widget.LinearLayout linearLayoutP3 = cVar.p();
            if (linearLayoutP3 != null) {
                Re.P.h0(linearLayoutP3);
                return;
            }
            return;
        }
        if (JA.K.a2(path2, ".gif", true)) {
            path2 = localMediaD.getPath();
        }
        android.widget.ImageView imageViewW3 = cVar.w();
        if (imageViewW3 != null) {
            imageViewW3.setOnClickListener(new android.view.View.OnClickListener() { // from class: ls.d
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view) {
                    com.mihoyo.hyperion.views.upload.a.O(this.a, cVar, path2, i, view);
                }
            });
        }
    }

    @D60.l
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public com.mihoyo.hyperion.views.upload.a.c onCreateViewHolder(@D60.l android.view.ViewGroup viewGroup, int i) {
        int i2;
        kotlin.jvm.internal.K.p(viewGroup, "viewGroup");
        final kotlin.jvm.internal.k0.h hVar = new kotlin.jvm.internal.k0.h();
        if (i == this.g) {
            i2 = wn.m.m.L;
        } else {
            i2 = this.l;
            if (i2 == 0) {
                i2 = wn.m.m.K;
            }
        }
        android.view.View viewInflate = this.i.inflate(i2, viewGroup, false);
        kotlin.jvm.internal.K.m(viewInflate);
        com.mihoyo.hyperion.views.upload.a.c cVar = new com.mihoyo.hyperion.views.upload.a.c(this, viewInflate);
        hVar.a = cVar;
        ((androidx.recyclerview.widget.RecyclerView.F) cVar).itemView.setOnClickListener(new android.view.View.OnClickListener() { // from class: ls.e
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.mihoyo.hyperion.views.upload.a.R(this.a, hVar, view);
            }
        });
        return (com.mihoyo.hyperion.views.upload.a.c) hVar.a;
    }

    public final void S(@D60.l com.mihoyo.hyperion.views.upload.a.b bVar) {
        kotlin.jvm.internal.K.p(bVar, "listener");
        this.n = bVar;
    }

    public final void T(int i) {
        int i2 = 0;
        for (java.lang.Object obj : this.j) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                Ny.H.Z();
            }
            ((ls.g) obj).d().setCover(i2 == i);
            i2 = i3;
        }
        notifyDataSetChanged();
    }

    public final void U(int i) {
        this.l = i;
    }

    public final void V(@D60.l java.util.List<ls.g> list) {
        kotlin.jvm.internal.K.p(list, "<set-?>");
        this.j = list;
    }

    public final void W(int i) {
        this.k = i;
    }

    public final void X(int i) {
        this.m = i;
    }

    public int getItemCount() {
        return this.j.size() < this.k ? this.j.size() + 1 : this.j.size();
    }

    public int getItemViewType(int i) {
        return J(i) ? this.g : this.h;
    }
}
