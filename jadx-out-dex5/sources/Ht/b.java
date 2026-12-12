package ht;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class b {

    @D60.l
    public static final ht.b a = new ht.b();

    @D60.l
    public static final java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.HashMap<java.lang.String, java.lang.Object>> b = new java.util.concurrent.ConcurrentHashMap<>();

    public static final class a {
        public final float a;
        public final float b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;

        public a() {
            this(0.0f, 0.0f, 0, 0, 0, 0, 0, 127, null);
        }

        public static /* synthetic */ ht.b.a i(ht.b.a aVar, float f, float f2, int i, int i2, int i3, int i4, int i5, int i6, java.lang.Object obj) {
            if ((i6 & 1) != 0) {
                f = aVar.a;
            }
            if ((i6 & 2) != 0) {
                f2 = aVar.b;
            }
            float f3 = f2;
            if ((i6 & 4) != 0) {
                i = aVar.c;
            }
            int i7 = i;
            if ((i6 & 8) != 0) {
                i2 = aVar.d;
            }
            int i8 = i2;
            if ((i6 & 16) != 0) {
                i3 = aVar.e;
            }
            int i9 = i3;
            if ((i6 & 32) != 0) {
                i4 = aVar.f;
            }
            int i10 = i4;
            if ((i6 & 64) != 0) {
                i5 = aVar.g;
            }
            return aVar.h(f, f3, i7, i8, i9, i10, i5);
        }

        public final float a() {
            return this.a;
        }

        public final float b() {
            return this.b;
        }

        public final int c() {
            return this.c;
        }

        public final int d() {
            return this.d;
        }

        public final int e() {
            return this.e;
        }

        public boolean equals(@D60.m java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ht.b.a)) {
                return false;
            }
            ht.b.a aVar = (ht.b.a) obj;
            return java.lang.Float.compare(this.a, aVar.a) == 0 && java.lang.Float.compare(this.b, aVar.b) == 0 && this.c == aVar.c && this.d == aVar.d && this.e == aVar.e && this.f == aVar.f && this.g == aVar.g;
        }

        public final int f() {
            return this.f;
        }

        public final int g() {
            return this.g;
        }

        @D60.l
        public final ht.b.a h(float f, float f2, int i, int i2, int i3, int i4, int i5) {
            return new ht.b.a(f, f2, i, i2, i3, i4, i5);
        }

        public int hashCode() {
            return (((((((((((java.lang.Float.hashCode(this.a) * 31) + java.lang.Float.hashCode(this.b)) * 31) + java.lang.Integer.hashCode(this.c)) * 31) + java.lang.Integer.hashCode(this.d)) * 31) + java.lang.Integer.hashCode(this.e)) * 31) + java.lang.Integer.hashCode(this.f)) * 31) + java.lang.Integer.hashCode(this.g);
        }

        public final int j() {
            return this.c;
        }

        public final int k() {
            return this.f;
        }

        public final float l() {
            return this.b;
        }

        public final int m() {
            return this.g;
        }

        public final int n() {
            return this.e;
        }

        public final int o() {
            return this.d;
        }

        public final float p() {
            return this.a;
        }

        @D60.l
        public final java.util.HashMap<java.lang.String, java.lang.Object> q() {
            return Ny.o0.M(new Ky.V[]{Ky.r0.a("saturation", java.lang.Float.valueOf(this.a)), Ky.r0.a("brightness", java.lang.Float.valueOf(this.b)), Ky.r0.a("a", java.lang.Integer.valueOf(this.c)), Ky.r0.a("r", java.lang.Integer.valueOf(this.d)), Ky.r0.a("g", java.lang.Integer.valueOf(this.e)), Ky.r0.a("b", java.lang.Integer.valueOf(this.f)), Ky.r0.a("dominantColor", java.lang.Integer.valueOf(this.g))});
        }

        @D60.l
        public java.lang.String toString() {
            return "MHYDomainColorData(saturation=" + this.a + ", brightness=" + this.b + ", a=" + this.c + ", r=" + this.d + ", g=" + this.e + ", b=" + this.f + ", dominantColor=" + this.g + ")";
        }

        public a(float f, float f2, int i, int i2, int i3, int i4, int i5) {
            this.a = f;
            this.b = f2;
            this.c = i;
            this.d = i2;
            this.e = i3;
            this.f = i4;
            this.g = i5;
        }

        public /* synthetic */ a(float f, float f2, int i, int i2, int i3, int i4, int i5, int i6, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this((i6 & 1) != 0 ? 0.0f : f, (i6 & 2) == 0 ? f2 : 0.0f, (i6 & 4) != 0 ? 0 : i, (i6 & 8) != 0 ? 0 : i2, (i6 & 16) != 0 ? 0 : i3, (i6 & 32) != 0 ? 0 : i4, (i6 & 64) != 0 ? 0 : i5);
        }
    }

    public static final void d(kotlin.jvm.functions.Function1 function1, java.util.HashMap map, W4.b bVar) {
        kotlin.jvm.internal.K.p(function1, "$resultCallback");
        kotlin.jvm.internal.K.p(map, "$result");
        if (bVar == null) {
            function1.invoke(map);
            return;
        }
        try {
            W4.b.e eVarQ = bVar.q();
            java.lang.Integer numValueOf = eVarQ != null ? java.lang.Integer.valueOf(eVarQ.e()) : null;
            if (numValueOf != null) {
                float[] fArr = new float[3];
                android.graphics.Color.colorToHSV(numValueOf.intValue(), fArr);
                float f = fArr[1];
                float f2 = fArr[2];
                int iAlpha = android.graphics.Color.alpha(numValueOf.intValue());
                int iRed = android.graphics.Color.red(numValueOf.intValue());
                int iGreen = android.graphics.Color.green(numValueOf.intValue());
                int iBlue = android.graphics.Color.blue(numValueOf.intValue());
                map.put("saturation", java.lang.Float.valueOf(f));
                map.put("brightness", java.lang.Float.valueOf(f2));
                map.put("a", java.lang.Integer.valueOf(iAlpha));
                map.put("r", java.lang.Integer.valueOf(iRed));
                map.put("g", java.lang.Integer.valueOf(iGreen));
                map.put("b", java.lang.Integer.valueOf(iBlue));
                kotlin.jvm.internal.t0 t0Var = kotlin.jvm.internal.t0.a;
                java.lang.String str = java.lang.String.format("#%06X", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Integer.valueOf(numValueOf.intValue() & X50.r.q)}, 1));
                kotlin.jvm.internal.K.o(str, "format(...)");
                map.put("dominantColor", str);
            }
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
        function1.invoke(map);
    }

    @D60.m
    public final java.util.HashMap<java.lang.String, java.lang.Object> b(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "uri");
        return b.get(str);
    }

    @D60.m
    public final java.lang.Object c(@D60.l android.graphics.Bitmap bitmap, int i, int i2, int i3, int i4, @D60.l final kotlin.jvm.functions.Function1<? super java.util.HashMap<java.lang.String, java.lang.Object>, Ky.N0> function1, @D60.l Wy.f<? super Ky.N0> fVar) {
        final java.util.HashMap map = new java.util.HashMap();
        W4.b.b(bitmap).m(i, i2, i3, i4).c().g(new W4.b.d() { // from class: ht.a
            public final void a(W4.b bVar) {
                ht.b.d(function1, map, bVar);
            }
        });
        return Ky.N0.a;
    }

    @D60.m
    public final android.graphics.Bitmap e(@D60.l android.content.Context context, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "uriString");
        try {
            android.net.Uri uri = android.net.Uri.parse(str);
            Mc.i iVarG0 = new Mc.i().u0(Integer.MIN_VALUE).r(vc.j.e).G0(false);
            kotlin.jvm.internal.K.o(iVarG0, "skipMemoryCache(...)");
            Mc.i iVar = iVarG0;
            com.bumptech.glide.m mVarM = com.bumptech.glide.c.E(context).m();
            java.lang.Object file = str;
            if (!kotlin.jvm.internal.K.g(uri.getScheme(), "http")) {
                file = kotlin.jvm.internal.K.g(uri.getScheme(), "https") ? str : kotlin.jvm.internal.K.g(uri.getScheme(), "file") ? new java.io.File(uri.getPath()) : uri;
            }
            return (android.graphics.Bitmap) mVarM.u1(file).T0(iVar).C1().get();
        } catch (java.lang.Exception e) {
            if (!(e instanceof java.util.concurrent.ExecutionException) && !(e instanceof java.lang.InterruptedException)) {
                boolean z = e instanceof java.util.concurrent.TimeoutException;
            }
            return null;
        }
    }

    public final void f(@D60.l java.lang.String str, @D60.l java.util.HashMap<java.lang.String, java.lang.Object> map) {
        kotlin.jvm.internal.K.p(str, "uri");
        kotlin.jvm.internal.K.p(map, "colorMaps");
        b.put(str, map);
    }
}
