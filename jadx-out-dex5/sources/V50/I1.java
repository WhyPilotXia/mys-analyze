package v50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class I1 extends org.chromium.net.A.a {
    public static final java.lang.String I = "Accept-Encoding";
    public static final java.lang.String J = "I1";
    public static final int K = 1;
    public byte[] A;
    public java.nio.ByteBuffer B;
    public java.lang.String F;
    public int G;
    public boolean H;
    public final v50.AbstractC1679a1 i;
    public final java.lang.String j;
    public final org.chromium.net.D0.b k;
    public final java.util.concurrent.Executor l;
    public java.lang.String m;
    public boolean o;
    public boolean p;
    public java.util.Collection<java.lang.Object> r;
    public org.chromium.net.A0 s;
    public java.util.concurrent.Executor t;
    public boolean u;
    public boolean v;
    public int w;
    public boolean x;
    public int y;
    public org.chromium.net.t0.a z;
    public final java.util.ArrayList<java.util.Map.Entry<java.lang.String, java.lang.String>> n = new java.util.ArrayList<>();
    public int q = 3;

    @i.O
    public java.lang.String C = "";
    public long D = -1;
    public int E = 0;

    public I1(java.lang.String url, org.chromium.net.D0.b callback, java.util.concurrent.Executor executor, v50.AbstractC1679a1 cronetEngine) {
        java.util.Objects.requireNonNull(url, "URL is required.");
        this.j = url;
        java.util.Objects.requireNonNull(callback, "Callback is required.");
        this.k = callback;
        java.util.Objects.requireNonNull(executor, "Executor is required.");
        this.l = executor;
        java.util.Objects.requireNonNull(cronetEngine, "CronetEngine is required.");
        this.i = cronetEngine;
    }

    @Override // org.chromium.net.A.a
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public v50.I1 a(java.lang.String header, java.lang.String value) {
        java.util.Objects.requireNonNull(header, "Invalid header name.");
        java.util.Objects.requireNonNull(value, "Invalid header value.");
        if (!"Accept-Encoding".equalsIgnoreCase(header)) {
            this.n.add(new java.util.AbstractMap.SimpleEntry(header, value));
            return this;
        }
        java.lang.String str = J;
        if (android.util.Log.isLoggable(str, 3)) {
            android.util.Log.d(str, "It's not necessary to set Accept-Encoding on requests - cronet will do this automatically for you, and setting it yourself has no effect. See https://crbug.com/581399 for details.", new java.lang.Exception());
        }
        return this;
    }

    @Override // org.chromium.net.A.a
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public v50.I1 b(java.lang.Object annotation) {
        java.util.Objects.requireNonNull(annotation, "Invalid metrics annotation.");
        if (this.r == null) {
            this.r = new java.util.ArrayList();
        }
        this.r.add(annotation);
        return this;
    }

    @Override // org.chromium.net.A.a
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public v50.I1 c() {
        this.u = true;
        return this;
    }

    @Override // org.chromium.net.D0.a
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public v50.I1 d(long networkHandle) {
        this.D = networkHandle;
        return this;
    }

    @Override // org.chromium.net.A.a
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public v50.I1 f() {
        this.o = true;
        return this;
    }

    @Override // org.chromium.net.A.a
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public v50.I1 s() {
        this.p = true;
        return this;
    }

    public v50.I1 G(@i.O java.lang.String pathGroupOrPolicyId, int policyFlags, boolean safeReplayAllowed) {
        java.util.Objects.requireNonNull(pathGroupOrPolicyId, "Policy id is required.");
        this.F = pathGroupOrPolicyId;
        this.G = policyFlags;
        this.H = safeReplayAllowed;
        return this;
    }

    @Override // org.chromium.net.A.a
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public v50.I1 u(int idempotency) {
        this.E = idempotency;
        return this;
    }

    @Override // org.chromium.net.A.a
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public v50.I1 h(int priority) {
        this.q = priority;
        return this;
    }

    @Override // org.chromium.net.D0.a
    @i.T(markerClass = {org.chromium.net.D0.c.class})
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public v50.I1 i(@i.O byte[] dictionarySha256Hash, @i.O java.nio.ByteBuffer dictionary, @i.O java.lang.String dictionaryId) {
        java.util.Objects.requireNonNull(dictionarySha256Hash, "Hash is required");
        this.A = dictionarySha256Hash;
        if (dictionarySha256Hash.length != 32) {
            throw new java.lang.IllegalArgumentException("SHA-256 hashes are supposed to be 32 bytes");
        }
        java.util.Objects.requireNonNull(dictionary, "Dictionary is required");
        this.B = dictionary;
        v50.E1.a(dictionary);
        java.util.Objects.requireNonNull(dictionaryId, "Dictionary ID cannot be null. If missing, pass an empty string");
        this.C = dictionaryId;
        return this;
    }

    @Override // org.chromium.net.A.a
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public v50.I1 j(org.chromium.net.t0.a listener) {
        this.z = listener;
        return this;
    }

    @Override // org.chromium.net.A.a
    /* renamed from: L, reason: merged with bridge method [inline-methods] */
    public v50.I1 k(int tag) {
        this.v = true;
        this.w = tag;
        return this;
    }

    @Override // org.chromium.net.A.a
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public v50.I1 l(int uid) {
        this.x = true;
        this.y = uid;
        return this;
    }

    @Override // org.chromium.net.A.a
    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public v50.I1 m(org.chromium.net.A0 uploadDataProvider, java.util.concurrent.Executor executor) {
        java.util.Objects.requireNonNull(uploadDataProvider, "Invalid UploadDataProvider.");
        this.s = uploadDataProvider;
        java.util.Objects.requireNonNull(executor, "Invalid UploadDataProvider Executor.");
        this.t = executor;
        if (this.m == null) {
            this.m = "POST";
        }
        return this;
    }

    @Override // org.chromium.net.A.a, org.chromium.net.D0.a
    /* renamed from: q */
    public org.chromium.net.A e() {
        v50.AbstractC1679a1 abstractC1679a1 = this.i;
        java.lang.String str = this.j;
        org.chromium.net.D0.b bVar = this.k;
        java.util.concurrent.Executor executor = this.l;
        int i = this.q;
        java.util.Collection<java.lang.Object> collection = this.r;
        boolean z = this.o;
        boolean z2 = this.p;
        boolean z3 = this.u;
        boolean z4 = this.v;
        int i2 = this.w;
        boolean z5 = this.x;
        int i3 = this.y;
        org.chromium.net.t0.a aVar = this.z;
        int i4 = this.E;
        long j = this.D;
        java.lang.String str2 = this.m;
        if (str2 == null) {
            str2 = "GET";
        }
        java.lang.String str3 = str2;
        java.util.ArrayList<java.util.Map.Entry<java.lang.String, java.lang.String>> arrayList = this.n;
        org.chromium.net.A0 a0 = this.s;
        java.util.concurrent.Executor executor2 = this.t;
        byte[] bArr = this.A;
        java.nio.ByteBuffer byteBuffer = this.B;
        java.lang.String str4 = this.C;
        java.lang.String str5 = this.F;
        return abstractC1679a1.C(str, bVar, executor, i, collection, z, z2, z3, z4, i2, z5, i3, aVar, i4, j, str3, arrayList, a0, executor2, bArr, byteBuffer, str4, str5, this.G, this.H, 1, str5 == null, str5 == null ? "missing_policy_context" : "");
    }

    @Override // org.chromium.net.A.a, org.chromium.net.D0.a
    /* renamed from: t */
    public org.chromium.net.A.a g(java.lang.String method) {
        java.util.Objects.requireNonNull(method, "Method is required.");
        this.m = method;
        return this;
    }
}
