package ct;

@kotlin.jvm.internal.r0({"SMAP\nMHYJsonFileManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MHYJsonFileManager.kt\ncom/mihoyo/reactlibrary/file/MHYJsonFileManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,367:1\n1#2:368\n1863#3,2:369\n*S KotlinDebug\n*F\n+ 1 MHYJsonFileManager.kt\ncom/mihoyo/reactlibrary/file/MHYJsonFileManager\n*L\n260#1:369,2\n*E\n"})
/* renamed from: ct.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0678c {

    @D60.l
    public static final java.lang.String b = "MHYJsonFileManager";

    @D60.m
    public static W00.T d;

    @D60.l
    public static final ct.C0678c a = new ct.C0678c();

    @D60.l
    public static final java.util.concurrent.locks.ReentrantReadWriteLock c = new java.util.concurrent.locks.ReentrantReadWriteLock();

    @Zy.f(c = "com.mihoyo.reactlibrary.file.MHYJsonFileManager$readJsonFileAsync$1", f = "MHYJsonFileManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: ct.c$a */
    public static final class a extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super Ky.N0>, java.lang.Object> {
        public int a;
        public final /* synthetic */ java.lang.String b;
        public final /* synthetic */ kotlin.jvm.functions.Function2<org.json.JSONArray, java.lang.String, Ky.N0> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(java.lang.String str, kotlin.jvm.functions.Function2<? super org.json.JSONArray, ? super java.lang.String, Ky.N0> function2, Wy.f<? super ct.C0678c.a> fVar) {
            super(2, fVar);
            this.b = str;
            this.c = function2;
        }

        public final Wy.f<Ky.N0> create(java.lang.Object obj, Wy.f<?> fVar) {
            return new ct.C0678c.a(this.b, this.c, fVar);
        }

        public final java.lang.Object invoke(W00.T t, Wy.f<? super Ky.N0> fVar) {
            return create(t, fVar).invokeSuspend(Ky.N0.a);
        }

        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            Yy.d.l();
            if (this.a != 0) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ky.f0.n(obj);
            try {
                this.c.invoke(ct.C0678c.a.g(this.b), (java.lang.Object) null);
            } catch (java.lang.Exception e) {
                Vs.b.a.b(ct.C0678c.b, "Read JSON file async failed: " + e.getMessage());
                this.c.invoke((java.lang.Object) null, e.getMessage());
            }
            return Ky.N0.a;
        }
    }

    @Zy.f(c = "com.mihoyo.reactlibrary.file.MHYJsonFileManager$readJsonFileSuspend$2$1", f = "MHYJsonFileManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: ct.c$b */
    public static final class b extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super Ky.N0>, java.lang.Object> {
        public int a;
        public final /* synthetic */ java.lang.String b;
        public final /* synthetic */ Wy.f<org.json.JSONArray> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(java.lang.String str, Wy.f<? super org.json.JSONArray> fVar, Wy.f<? super ct.C0678c.b> fVar2) {
            super(2, fVar2);
            this.b = str;
            this.c = fVar;
        }

        public final Wy.f<Ky.N0> create(java.lang.Object obj, Wy.f<?> fVar) {
            return new ct.C0678c.b(this.b, this.c, fVar);
        }

        public final java.lang.Object invoke(W00.T t, Wy.f<? super Ky.N0> fVar) {
            return create(t, fVar).invokeSuspend(Ky.N0.a);
        }

        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            Yy.d.l();
            if (this.a != 0) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ky.f0.n(obj);
            try {
                org.json.JSONArray jSONArrayG = ct.C0678c.a.g(this.b);
                Wy.f<org.json.JSONArray> fVar = this.c;
                Ky.e0.a aVar = Ky.e0.b;
                fVar.resumeWith(Ky.e0.b(jSONArrayG));
            } catch (java.lang.Exception e) {
                Vs.b.a.b(ct.C0678c.b, "Read JSON file suspend failed: " + e.getMessage());
                Wy.f<org.json.JSONArray> fVar2 = this.c;
                Ky.e0.a aVar2 = Ky.e0.b;
                fVar2.resumeWith(Ky.e0.b(Ky.f0.a(e)));
            }
            return Ky.N0.a;
        }
    }

    @Zy.f(c = "com.mihoyo.reactlibrary.file.MHYJsonFileManager$writeJsonFileAsync$1", f = "MHYJsonFileManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: ct.c$c, reason: collision with other inner class name */
    public static final class C0120c extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super Ky.N0>, java.lang.Object> {
        public int a;
        public final /* synthetic */ java.lang.String b;
        public final /* synthetic */ org.json.JSONArray c;
        public final /* synthetic */ kotlin.jvm.functions.Function2<java.lang.Boolean, java.lang.String, Ky.N0> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0120c(java.lang.String str, org.json.JSONArray jSONArray, kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super java.lang.String, Ky.N0> function2, Wy.f<? super ct.C0678c.C0120c> fVar) {
            super(2, fVar);
            this.b = str;
            this.c = jSONArray;
            this.d = function2;
        }

        public final Wy.f<Ky.N0> create(java.lang.Object obj, Wy.f<?> fVar) {
            return new ct.C0678c.C0120c(this.b, this.c, this.d, fVar);
        }

        public final java.lang.Object invoke(W00.T t, Wy.f<? super Ky.N0> fVar) {
            return create(t, fVar).invokeSuspend(Ky.N0.a);
        }

        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            Yy.d.l();
            if (this.a != 0) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ky.f0.n(obj);
            try {
                if (ct.C0678c.a.o(this.b, this.c)) {
                    this.d.invoke(Zy.b.a(true), (java.lang.Object) null);
                } else {
                    this.d.invoke(Zy.b.a(false), "Write JSON file failed");
                }
            } catch (java.lang.Exception e) {
                Vs.b.a.b(ct.C0678c.b, "Write JSON file async failed: " + e.getMessage());
                this.d.invoke(Zy.b.a(false), e.getMessage());
            }
            return Ky.N0.a;
        }
    }

    @Zy.f(c = "com.mihoyo.reactlibrary.file.MHYJsonFileManager$writeJsonFileSuspend$2$1", f = "MHYJsonFileManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: ct.c$d */
    public static final class d extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super Ky.N0>, java.lang.Object> {
        public int a;
        public final /* synthetic */ java.lang.String b;
        public final /* synthetic */ org.json.JSONArray c;
        public final /* synthetic */ Wy.f<java.lang.Boolean> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(java.lang.String str, org.json.JSONArray jSONArray, Wy.f<? super java.lang.Boolean> fVar, Wy.f<? super ct.C0678c.d> fVar2) {
            super(2, fVar2);
            this.b = str;
            this.c = jSONArray;
            this.d = fVar;
        }

        public final Wy.f<Ky.N0> create(java.lang.Object obj, Wy.f<?> fVar) {
            return new ct.C0678c.d(this.b, this.c, this.d, fVar);
        }

        public final java.lang.Object invoke(W00.T t, Wy.f<? super Ky.N0> fVar) {
            return create(t, fVar).invokeSuspend(Ky.N0.a);
        }

        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            Yy.d.l();
            if (this.a != 0) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ky.f0.n(obj);
            try {
                java.lang.Boolean boolA = Zy.b.a(ct.C0678c.a.o(this.b, this.c));
                Wy.f<java.lang.Boolean> fVar = this.d;
                Ky.e0.a aVar = Ky.e0.b;
                fVar.resumeWith(Ky.e0.b(boolA));
            } catch (java.lang.Exception e) {
                Vs.b.a.b(ct.C0678c.b, "Write JSON file suspend failed: " + e.getMessage());
                Wy.f<java.lang.Boolean> fVar2 = this.d;
                Ky.e0.a aVar2 = Ky.e0.b;
                fVar2.resumeWith(Ky.e0.b(Ky.f0.a(e)));
            }
            return Ky.N0.a;
        }
    }

    public final void a(@D60.l org.json.JSONArray jSONArray, @D60.l java.lang.String str, @D60.l org.json.JSONObject jSONObject) throws org.json.JSONException {
        kotlin.jvm.internal.K.p(jSONArray, "jsonArray");
        kotlin.jvm.internal.K.p(str, "key");
        kotlin.jvm.internal.K.p(jSONObject, "value");
        org.json.JSONObject jSONObject2 = new org.json.JSONObject();
        jSONObject2.put(str, jSONObject);
        jSONArray.put(jSONObject2);
    }

    public final boolean b(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "dirPath");
        try {
            return new java.io.File(str).mkdirs();
        } catch (java.lang.Exception e) {
            Vs.b.a.b(b, "Create directory failed: " + e.getMessage());
            return false;
        }
    }

    public final boolean c(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "filePath");
        return new java.io.File(str).exists();
    }

    @D60.m
    public final org.json.JSONObject d(@D60.l org.json.JSONArray jSONArray, @D60.l java.lang.String str) throws org.json.JSONException {
        kotlin.jvm.internal.K.p(jSONArray, "jsonArray");
        kotlin.jvm.internal.K.p(str, "key");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            org.json.JSONObject jSONObject = jSONArray.getJSONObject(i);
            if (jSONObject.has(str)) {
                return jSONObject.getJSONObject(str);
            }
        }
        return null;
    }

    public final W00.T e() {
        W00.T t = d;
        if (t != null) {
            return t;
        }
        W00.T tA = W00.U.a(W00.m0.c().E1(W00.r1.c((W00.Q0) null, 1, (java.lang.Object) null)));
        d = tA;
        return tA;
    }

    @D60.l
    public final org.json.JSONObject f(@D60.l java.lang.String str) {
        org.json.JSONObject jSONObject;
        java.io.File file;
        kotlin.jvm.internal.K.p(str, "filePath");
        java.util.concurrent.locks.ReentrantReadWriteLock reentrantReadWriteLock = c;
        reentrantReadWriteLock.readLock().lock();
        try {
            try {
                file = new java.io.File(str);
            } catch (java.lang.Exception e) {
                Vs.b.a.b(b, "Failed to read config as JSONObject: " + e.getMessage());
                jSONObject = new org.json.JSONObject();
            }
            if (!file.exists()) {
                jSONObject = new org.json.JSONObject();
                reentrantReadWriteLock.readLock().unlock();
                return jSONObject;
            }
            java.lang.String strD = fz.p.D(file, (java.nio.charset.Charset) null, 1, (java.lang.Object) null);
            if (!JA.K.J2(JA.P.b6(strD).toString(), "[", false, 2, (java.lang.Object) null)) {
                org.json.JSONObject jSONObject2 = new org.json.JSONObject(strD);
                reentrantReadWriteLock.readLock().unlock();
                return jSONObject2;
            }
            org.json.JSONArray jSONArray = new org.json.JSONArray(strD);
            jSONObject = new org.json.JSONObject();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                org.json.JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                java.lang.String next = jSONObject3.keys().next();
                jSONObject.put(next, jSONObject3.getJSONObject(next));
            }
            reentrantReadWriteLock = c;
            reentrantReadWriteLock.readLock().unlock();
            return jSONObject;
        } catch (java.lang.Throwable th) {
            c.readLock().unlock();
            throw th;
        }
    }

    @D60.m
    public final org.json.JSONArray g(@D60.l java.lang.String str) {
        java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock lock;
        java.io.File file;
        kotlin.jvm.internal.K.p(str, "filePath");
        java.util.concurrent.locks.ReentrantReadWriteLock reentrantReadWriteLock = c;
        reentrantReadWriteLock.readLock().lock();
        try {
            try {
                file = new java.io.File(str);
            } catch (java.lang.Exception e) {
                Vs.b.a.b(b, "Read JSON file failed: " + e.getMessage());
                lock = c.readLock();
            }
            if (!file.exists()) {
                lock = reentrantReadWriteLock.readLock();
                lock.unlock();
                return null;
            }
            java.io.FileReader fileReader = new java.io.FileReader(file);
            try {
                org.json.JSONArray jSONArray = new org.json.JSONArray(fz.B.m(fileReader));
                fz.c.a(fileReader, (java.lang.Throwable) null);
                reentrantReadWriteLock.readLock().unlock();
                return jSONArray;
            } finally {
            }
        } catch (java.lang.Throwable th) {
            c.readLock().unlock();
            throw th;
        }
    }

    public final void h(@D60.l java.lang.String str, @D60.l kotlin.jvm.functions.Function2<? super org.json.JSONArray, ? super java.lang.String, Ky.N0> function2) {
        kotlin.jvm.internal.K.p(str, "filePath");
        kotlin.jvm.internal.K.p(function2, Mt.a.b);
        W00.i.e(e(), (Wy.j) null, (W00.V) null, new ct.C0678c.a(str, function2, null), 3, (java.lang.Object) null);
    }

    @D60.m
    public final java.lang.Object i(@D60.l java.lang.String str, @D60.l Wy.f<? super org.json.JSONArray> fVar) {
        Wy.n nVar = new Wy.n(Yy.c.e(fVar));
        W00.i.e(a.e(), (Wy.j) null, (W00.V) null, new ct.C0678c.b(str, nVar, null), 3, (java.lang.Object) null);
        java.lang.Object objB = nVar.b();
        if (objB == Yy.d.l()) {
            Zy.h.c(fVar);
        }
        return objB;
    }

    public final boolean j(@D60.l org.json.JSONArray jSONArray, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(jSONArray, "jsonArray");
        kotlin.jvm.internal.K.p(str, "key");
        for (int length = jSONArray.length() - 1; -1 < length; length--) {
            if (jSONArray.getJSONObject(length).has(str)) {
                jSONArray.remove(length);
                return true;
            }
        }
        return false;
    }

    public final int k(@D60.l org.json.JSONArray jSONArray, @D60.l java.util.List<java.lang.String> list) {
        kotlin.jvm.internal.K.p(jSONArray, "jsonArray");
        kotlin.jvm.internal.K.p(list, "keys");
        java.util.Set setD6 = Ny.S.d6(list);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        int length = jSONArray.length();
        while (true) {
            length--;
            if (-1 >= length) {
                break;
            }
            if (setD6.contains(jSONArray.getJSONObject(length).keys().next())) {
                arrayList.add(java.lang.Integer.valueOf(length));
            }
        }
        java.util.Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            jSONArray.remove(((java.lang.Number) it.next()).intValue());
        }
        return arrayList.size();
    }

    public final void l(@D60.l W00.T t) {
        kotlin.jvm.internal.K.p(t, "coroutineScope");
        d = t;
    }

    public final void m() {
        W00.T t = d;
        if (t != null) {
            W00.U.e(t, "MHYJsonFileManager shutdown", (java.lang.Throwable) null, 2, (java.lang.Object) null);
        }
        Vs.b.a.a(b, "MHYJsonFileManager shutdown");
    }

    public final boolean n(@D60.l org.json.JSONArray jSONArray, @D60.l java.lang.String str, @D60.l kotlin.jvm.functions.Function1<? super org.json.JSONObject, ? extends org.json.JSONObject> function1) throws org.json.JSONException {
        kotlin.jvm.internal.K.p(jSONArray, "jsonArray");
        kotlin.jvm.internal.K.p(str, "key");
        kotlin.jvm.internal.K.p(function1, "updateFunction");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            org.json.JSONObject jSONObject = jSONArray.getJSONObject(i);
            if (jSONObject.has(str)) {
                org.json.JSONObject jSONObject2 = jSONObject.getJSONObject(str);
                kotlin.jvm.internal.K.o(jSONObject2, "getJSONObject(...)");
                jSONObject.put(str, (org.json.JSONObject) function1.invoke(jSONObject2));
                return true;
            }
        }
        return false;
    }

    public final boolean o(@D60.l java.lang.String str, @D60.l org.json.JSONArray jSONArray) {
        java.lang.String strOptString;
        kotlin.jvm.internal.K.p(str, "filePath");
        kotlin.jvm.internal.K.p(jSONArray, "jsonArray");
        c.writeLock().lock();
        try {
            try {
                java.io.File file = new java.io.File(str);
                java.io.File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                java.io.BufferedWriter bufferedWriter = new java.io.BufferedWriter(new java.io.OutputStreamWriter(new java.io.FileOutputStream(file), java.nio.charset.StandardCharsets.UTF_8));
                try {
                    bufferedWriter.write("[\n");
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        org.json.JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.toString(2)) == null) {
                            strOptString = jSONArray.optString(i);
                        }
                        bufferedWriter.write("  " + strOptString);
                        if (i < jSONArray.length() - 1) {
                            bufferedWriter.write(",");
                        }
                        bufferedWriter.write(b60.C0535b.h);
                    }
                    bufferedWriter.write("]");
                    Ky.N0 n0 = Ky.N0.a;
                    fz.c.a(bufferedWriter, (java.lang.Throwable) null);
                    Vs.b.a.a(b, "Successfully wrote JSON file: " + str);
                    c.writeLock().unlock();
                    return true;
                } finally {
                }
            } finally {
                c.writeLock().unlock();
            }
        } catch (java.lang.Exception e) {
            Vs.b.a.b(b, "Write JSON file failed: " + e.getMessage());
            c.writeLock().unlock();
            return false;
        }
    }

    public final boolean p(@D60.l java.lang.String str, @D60.l org.json.JSONObject jSONObject) {
        kotlin.jvm.internal.K.p(str, "filePath");
        kotlin.jvm.internal.K.p(jSONObject, "jsonObject");
        java.util.concurrent.locks.ReentrantReadWriteLock reentrantReadWriteLock = c;
        reentrantReadWriteLock.writeLock().lock();
        try {
            try {
                java.io.File file = new java.io.File(str);
                java.io.File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                java.lang.String string = jSONObject.toString(2);
                kotlin.jvm.internal.K.o(string, "toString(...)");
                fz.p.K(file, string, (java.nio.charset.Charset) null, 2, (java.lang.Object) null);
                Vs.b.a.a(b, "Successfully wrote config as JSONObject: " + str);
                reentrantReadWriteLock.writeLock().unlock();
                return true;
            } catch (java.lang.Exception e) {
                Vs.b.a.b(b, "Failed to write config as JSONObject: " + e.getMessage());
                c.writeLock().unlock();
                return false;
            }
        } catch (java.lang.Throwable th) {
            c.writeLock().unlock();
            throw th;
        }
    }

    public final void q(@D60.l java.lang.String str, @D60.l org.json.JSONArray jSONArray, @D60.l kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super java.lang.String, Ky.N0> function2) {
        kotlin.jvm.internal.K.p(str, "filePath");
        kotlin.jvm.internal.K.p(jSONArray, "jsonArray");
        kotlin.jvm.internal.K.p(function2, Mt.a.b);
        W00.i.e(e(), (Wy.j) null, (W00.V) null, new ct.C0678c.C0120c(str, jSONArray, function2, null), 3, (java.lang.Object) null);
    }

    @D60.m
    public final java.lang.Object r(@D60.l java.lang.String str, @D60.l org.json.JSONArray jSONArray, @D60.l Wy.f<? super java.lang.Boolean> fVar) {
        Wy.n nVar = new Wy.n(Yy.c.e(fVar));
        W00.i.e(a.e(), (Wy.j) null, (W00.V) null, new ct.C0678c.d(str, jSONArray, nVar, null), 3, (java.lang.Object) null);
        java.lang.Object objB = nVar.b();
        if (objB == Yy.d.l()) {
            Zy.h.c(fVar);
        }
        return objB;
    }
}
