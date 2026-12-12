package w50;

/* renamed from: w50.i, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1789i extends com.google.protobuf.GeneratedMessageLite<w50.C1789i, w50.C1789i.b> implements w50.InterfaceC1791k {
    public static final int BROTLI_ENABLED_FIELD_NUMBER = 6;
    public static final int BYPASS_PUBLIC_KEY_PINNING_FOR_LOCAL_TRUST_ANCHORS_FIELD_NUMBER = 13;
    private static final w50.C1789i DEFAULT_INSTANCE;
    public static final int DISABLE_CACHE_FIELD_NUMBER = 7;
    public static final int ENABLE_NETWORK_QUALITY_ESTIMATOR_FIELD_NUMBER = 12;
    public static final int EXPERIMENTAL_OPTIONS_FIELD_NUMBER = 10;
    public static final int HTTP2_ENABLED_FIELD_NUMBER = 5;
    public static final int HTTP_CACHE_MAX_SIZE_FIELD_NUMBER = 9;
    public static final int HTTP_CACHE_MODE_FIELD_NUMBER = 8;
    public static final int MOCK_CERT_VERIFIER_FIELD_NUMBER = 11;
    public static final int NETWORK_THREAD_PRIORITY_FIELD_NUMBER = 14;
    private static volatile com.google.protobuf.Parser<w50.C1789i> PARSER = null;
    public static final int PROXY_OPTIONS_FIELD_NUMBER = 15;
    public static final int QUIC_DEFAULT_USER_AGENT_ID_FIELD_NUMBER = 4;
    public static final int QUIC_ENABLED_FIELD_NUMBER = 3;
    public static final int STORAGE_PATH_FIELD_NUMBER = 2;
    public static final int USER_AGENT_FIELD_NUMBER = 1;
    private int bitField0_;
    private boolean brotliEnabled_;
    private boolean bypassPublicKeyPinningForLocalTrustAnchors_;
    private boolean disableCache_;
    private boolean enableNetworkQualityEstimator_;
    private boolean http2Enabled_;
    private long httpCacheMaxSize_;
    private int httpCacheMode_;
    private long mockCertVerifier_;
    private int networkThreadPriority_;
    private w50.C1783c proxyOptions_;
    private boolean quicEnabled_;
    private java.lang.String userAgent_ = "";
    private java.lang.String storagePath_ = "";
    private java.lang.String quicDefaultUserAgentId_ = "";
    private java.lang.String experimentalOptions_ = "";

    /* renamed from: w50.i$a */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[com.google.protobuf.GeneratedMessageLite.MethodToInvoke.values().length];
            a = iArr;
            try {
                iArr[com.google.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                a[com.google.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                a[com.google.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                a[com.google.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                a[com.google.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                a[com.google.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                a[com.google.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: w50.i$b */
    public static final class b extends com.google.protobuf.GeneratedMessageLite.Builder<w50.C1789i, w50.C1789i.b> implements w50.InterfaceC1791k {
        @Override // w50.InterfaceC1791k
        public boolean A0() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).A0();
        }

        @Override // w50.InterfaceC1791k
        public int A1() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).A1();
        }

        @Override // w50.InterfaceC1791k
        public boolean D() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).D();
        }

        public w50.C1789i.b E1() {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).s2();
            return this;
        }

        @Override // w50.InterfaceC1791k
        public java.lang.String F() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).F();
        }

        public w50.C1789i.b F0() {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).q2();
            return this;
        }

        public w50.C1789i.b F1() {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).t2();
            return this;
        }

        @Override // w50.InterfaceC1791k
        public boolean G0() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).G0();
        }

        public w50.C1789i.b G1() {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).u2();
            return this;
        }

        public w50.C1789i.b H1() {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).v2();
            return this;
        }

        @Override // w50.InterfaceC1791k
        public boolean I0() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).I0();
        }

        public w50.C1789i.b I1() {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).w2();
            return this;
        }

        @Override // w50.InterfaceC1791k
        public boolean J0() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).J0();
        }

        public w50.C1789i.b J1() {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).x2();
            return this;
        }

        @Override // w50.InterfaceC1791k
        public boolean K() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).K();
        }

        @Override // w50.InterfaceC1791k
        public java.lang.String K0() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).K0();
        }

        public w50.C1789i.b K1() {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).y2();
            return this;
        }

        @Override // w50.InterfaceC1791k
        public java.lang.String L() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).L();
        }

        @Override // w50.InterfaceC1791k
        public int L0() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).L0();
        }

        public w50.C1789i.b L1() {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).z2();
            return this;
        }

        @Override // w50.InterfaceC1791k
        public boolean M() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).M();
        }

        public w50.C1789i.b M1() {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).A2();
            return this;
        }

        public w50.C1789i.b N1() {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).B2();
            return this;
        }

        public w50.C1789i.b O1() {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).C2();
            return this;
        }

        public w50.C1789i.b P() {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).o2();
            return this;
        }

        @Override // w50.InterfaceC1791k
        public java.lang.String P0() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).P0();
        }

        public w50.C1789i.b P1(w50.C1783c value) {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).E2(value);
            return this;
        }

        @Override // w50.InterfaceC1791k
        public boolean Q0() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).Q0();
        }

        public w50.C1789i.b Q1(boolean value) {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).T2(value);
            return this;
        }

        public w50.C1789i.b R0() {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).r2();
            return this;
        }

        public w50.C1789i.b R1(boolean value) {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).U2(value);
            return this;
        }

        @Override // w50.InterfaceC1791k
        public long S() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).S();
        }

        public w50.C1789i.b S1(boolean value) {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).V2(value);
            return this;
        }

        public w50.C1789i.b T1(boolean value) {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).W2(value);
            return this;
        }

        public w50.C1789i.b U1(java.lang.String value) {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).X2(value);
            return this;
        }

        @Override // w50.InterfaceC1791k
        public long V0() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).V0();
        }

        public w50.C1789i.b V1(com.google.protobuf.ByteString value) {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).Y2(value);
            return this;
        }

        @Override // w50.InterfaceC1791k
        public boolean W() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).W();
        }

        public w50.C1789i.b W1(boolean value) {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).Z2(value);
            return this;
        }

        public w50.C1789i.b X1(long value) {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).a3(value);
            return this;
        }

        @Override // w50.InterfaceC1791k
        public com.google.protobuf.ByteString Y() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).Y();
        }

        public w50.C1789i.b Y1(int value) {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).b3(value);
            return this;
        }

        @Override // w50.InterfaceC1791k
        public boolean Z0() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).Z0();
        }

        public w50.C1789i.b Z1(long value) {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).c3(value);
            return this;
        }

        public w50.C1789i.b a2(int value) {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).d3(value);
            return this;
        }

        public w50.C1789i.b b2(w50.C1783c.b builderForValue) {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).e3((w50.C1783c) builderForValue.build());
            return this;
        }

        @Override // w50.InterfaceC1791k
        public com.google.protobuf.ByteString c0() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).c0();
        }

        public w50.C1789i.b c2(w50.C1783c value) {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).e3(value);
            return this;
        }

        public w50.C1789i.b d2(java.lang.String value) {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).f3(value);
            return this;
        }

        public w50.C1789i.b e2(com.google.protobuf.ByteString value) {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).g3(value);
            return this;
        }

        @Override // w50.InterfaceC1791k
        public boolean f1() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).f1();
        }

        public w50.C1789i.b f2(boolean value) {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).h3(value);
            return this;
        }

        public w50.C1789i.b g2(java.lang.String value) {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).i3(value);
            return this;
        }

        public w50.C1789i.b h2(com.google.protobuf.ByteString value) {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).j3(value);
            return this;
        }

        public w50.C1789i.b i2(java.lang.String value) {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).k3(value);
            return this;
        }

        @Override // w50.InterfaceC1791k
        public boolean j() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).j();
        }

        public w50.C1789i.b j2(com.google.protobuf.ByteString value) {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).l3(value);
            return this;
        }

        @Override // w50.InterfaceC1791k
        public boolean l() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).l();
        }

        @Override // w50.InterfaceC1791k
        public boolean l0() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).l0();
        }

        @Override // w50.InterfaceC1791k
        public boolean n0() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).n0();
        }

        @Override // w50.InterfaceC1791k
        public com.google.protobuf.ByteString o() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).o();
        }

        @Override // w50.InterfaceC1791k
        public w50.C1783c o1() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).o1();
        }

        public w50.C1789i.b p0() {
            copyOnWrite();
            ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).p2();
            return this;
        }

        @Override // w50.InterfaceC1791k
        public boolean q0() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).q0();
        }

        @Override // w50.InterfaceC1791k
        public boolean r0() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).r0();
        }

        @Override // w50.InterfaceC1791k
        public boolean t0() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).t0();
        }

        @Override // w50.InterfaceC1791k
        public boolean u0() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).u0();
        }

        @Override // w50.InterfaceC1791k
        public boolean w() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).w();
        }

        @Override // w50.InterfaceC1791k
        public com.google.protobuf.ByteString z() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).z();
        }

        @Override // w50.InterfaceC1791k
        public boolean z0() {
            return ((w50.C1789i) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).z0();
        }

        public b() {
            super(w50.C1789i.DEFAULT_INSTANCE);
        }
    }

    static {
        w50.C1789i c1789i = new w50.C1789i();
        DEFAULT_INSTANCE = c1789i;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(w50.C1789i.class, c1789i);
    }

    public static w50.C1789i D2() {
        return DEFAULT_INSTANCE;
    }

    public static w50.C1789i.b F2() {
        return (w50.C1789i.b) DEFAULT_INSTANCE.createBuilder();
    }

    public static w50.C1789i.b G2(w50.C1789i prototype) {
        return (w50.C1789i.b) DEFAULT_INSTANCE.createBuilder(prototype);
    }

    public static w50.C1789i H2(java.io.InputStream input) throws java.io.IOException {
        return (w50.C1789i) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, input);
    }

    public static w50.C1789i I2(java.io.InputStream input, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (w50.C1789i) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static w50.C1789i J2(com.google.protobuf.ByteString data) throws com.google.protobuf.InvalidProtocolBufferException {
        return (w50.C1789i) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static w50.C1789i K2(com.google.protobuf.ByteString data, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.protobuf.InvalidProtocolBufferException {
        return (w50.C1789i) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static w50.C1789i L2(com.google.protobuf.CodedInputStream input) throws java.io.IOException {
        return (w50.C1789i) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static w50.C1789i M2(com.google.protobuf.CodedInputStream input, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (w50.C1789i) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static w50.C1789i N2(java.io.InputStream input) throws java.io.IOException {
        return (w50.C1789i) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static w50.C1789i O2(java.io.InputStream input, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (w50.C1789i) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static w50.C1789i P2(java.nio.ByteBuffer data) throws com.google.protobuf.InvalidProtocolBufferException {
        return (w50.C1789i) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static w50.C1789i Q2(java.nio.ByteBuffer data, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.protobuf.InvalidProtocolBufferException {
        return (w50.C1789i) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static w50.C1789i R2(byte[] data) throws com.google.protobuf.InvalidProtocolBufferException {
        return (w50.C1789i) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static w50.C1789i S2(byte[] data, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.protobuf.InvalidProtocolBufferException {
        return (w50.C1789i) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.protobuf.Parser<w50.C1789i> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // w50.InterfaceC1791k
    public boolean A0() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // w50.InterfaceC1791k
    public int A1() {
        return this.httpCacheMode_;
    }

    public final void A2() {
        this.bitField0_ &= -5;
        this.quicEnabled_ = false;
    }

    public final void B2() {
        this.bitField0_ &= -3;
        this.storagePath_ = D2().P0();
    }

    public final void C2() {
        this.bitField0_ &= -2;
        this.userAgent_ = D2().K0();
    }

    @Override // w50.InterfaceC1791k
    public boolean D() {
        return (this.bitField0_ & 4096) != 0;
    }

    public final void E2(w50.C1783c value) {
        value.getClass();
        w50.C1783c c1783c = this.proxyOptions_;
        if (c1783c == null || c1783c == w50.C1783c.P1()) {
            this.proxyOptions_ = value;
        } else {
            this.proxyOptions_ = (w50.C1783c) ((w50.C1783c.b) w50.C1783c.T1(this.proxyOptions_).mergeFrom(value)).buildPartial();
        }
        this.bitField0_ |= 16384;
    }

    @Override // w50.InterfaceC1791k
    public java.lang.String F() {
        return this.experimentalOptions_;
    }

    @Override // w50.InterfaceC1791k
    public boolean G0() {
        return this.brotliEnabled_;
    }

    @Override // w50.InterfaceC1791k
    public boolean I0() {
        return this.bypassPublicKeyPinningForLocalTrustAnchors_;
    }

    @Override // w50.InterfaceC1791k
    public boolean J0() {
        return (this.bitField0_ & 64) != 0;
    }

    @Override // w50.InterfaceC1791k
    public boolean K() {
        return (this.bitField0_ & 256) != 0;
    }

    @Override // w50.InterfaceC1791k
    public java.lang.String K0() {
        return this.userAgent_;
    }

    @Override // w50.InterfaceC1791k
    public java.lang.String L() {
        return this.quicDefaultUserAgentId_;
    }

    @Override // w50.InterfaceC1791k
    public int L0() {
        return this.networkThreadPriority_;
    }

    @Override // w50.InterfaceC1791k
    public boolean M() {
        return (this.bitField0_ & 8192) != 0;
    }

    @Override // w50.InterfaceC1791k
    public java.lang.String P0() {
        return this.storagePath_;
    }

    @Override // w50.InterfaceC1791k
    public boolean Q0() {
        return (this.bitField0_ & 512) != 0;
    }

    @Override // w50.InterfaceC1791k
    public long S() {
        return this.httpCacheMaxSize_;
    }

    public final void T2(boolean value) {
        this.bitField0_ |= 32;
        this.brotliEnabled_ = value;
    }

    public final void U2(boolean value) {
        this.bitField0_ |= 4096;
        this.bypassPublicKeyPinningForLocalTrustAnchors_ = value;
    }

    @Override // w50.InterfaceC1791k
    public long V0() {
        return this.mockCertVerifier_;
    }

    public final void V2(boolean value) {
        this.bitField0_ |= 64;
        this.disableCache_ = value;
    }

    @Override // w50.InterfaceC1791k
    public boolean W() {
        return (this.bitField0_ & 2) != 0;
    }

    public final void W2(boolean value) {
        this.bitField0_ |= 2048;
        this.enableNetworkQualityEstimator_ = value;
    }

    public final void X2(java.lang.String value) {
        value.getClass();
        this.bitField0_ |= 512;
        this.experimentalOptions_ = value;
    }

    @Override // w50.InterfaceC1791k
    public com.google.protobuf.ByteString Y() {
        return com.google.protobuf.ByteString.copyFromUtf8(this.experimentalOptions_);
    }

    public final void Y2(com.google.protobuf.ByteString value) {
        this.experimentalOptions_ = value.toStringUtf8();
        this.bitField0_ |= 512;
    }

    @Override // w50.InterfaceC1791k
    public boolean Z0() {
        return (this.bitField0_ & 16384) != 0;
    }

    public final void Z2(boolean value) {
        this.bitField0_ |= 16;
        this.http2Enabled_ = value;
    }

    public final void a3(long value) {
        this.bitField0_ |= 256;
        this.httpCacheMaxSize_ = value;
    }

    public final void b3(int value) {
        this.bitField0_ |= 128;
        this.httpCacheMode_ = value;
    }

    @Override // w50.InterfaceC1791k
    public com.google.protobuf.ByteString c0() {
        return com.google.protobuf.ByteString.copyFromUtf8(this.quicDefaultUserAgentId_);
    }

    public final void c3(long value) {
        this.bitField0_ |= 1024;
        this.mockCertVerifier_ = value;
    }

    public final void d3(int value) {
        this.bitField0_ |= 8192;
        this.networkThreadPriority_ = value;
    }

    public final java.lang.Object dynamicMethod(com.google.protobuf.GeneratedMessageLite.MethodToInvoke method, java.lang.Object arg0, java.lang.Object arg1) {
        switch (w50.C1789i.a.a[method.ordinal()]) {
            case 1:
                return new w50.C1789i();
            case 2:
                return new w50.C1789i.b();
            case 3:
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004ဈ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006\bင\u0007\tဂ\b\nဈ\t\u000bဂ\n\fဇ\u000b\rဇ\f\u000eင\r\u000fဉ\u000e", new java.lang.Object[]{"bitField0_", "userAgent_", "storagePath_", "quicEnabled_", "quicDefaultUserAgentId_", "http2Enabled_", "brotliEnabled_", "disableCache_", "httpCacheMode_", "httpCacheMaxSize_", "experimentalOptions_", "mockCertVerifier_", "enableNetworkQualityEstimator_", "bypassPublicKeyPinningForLocalTrustAnchors_", "networkThreadPriority_", "proxyOptions_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite.DefaultInstanceBasedParser defaultInstanceBasedParser = PARSER;
                if (defaultInstanceBasedParser == null) {
                    synchronized (w50.C1789i.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new com.google.protobuf.GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                PARSER = defaultInstanceBasedParser;
                            }
                        } finally {
                        }
                    }
                }
                return defaultInstanceBasedParser;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new java.lang.UnsupportedOperationException();
        }
    }

    public final void e3(w50.C1783c value) {
        value.getClass();
        this.proxyOptions_ = value;
        this.bitField0_ |= 16384;
    }

    @Override // w50.InterfaceC1791k
    public boolean f1() {
        return (this.bitField0_ & 2048) != 0;
    }

    public final void f3(java.lang.String value) {
        value.getClass();
        this.bitField0_ |= 8;
        this.quicDefaultUserAgentId_ = value;
    }

    public final void g3(com.google.protobuf.ByteString value) {
        this.quicDefaultUserAgentId_ = value.toStringUtf8();
        this.bitField0_ |= 8;
    }

    public final void h3(boolean value) {
        this.bitField0_ |= 4;
        this.quicEnabled_ = value;
    }

    public final void i3(java.lang.String value) {
        value.getClass();
        this.bitField0_ |= 2;
        this.storagePath_ = value;
    }

    @Override // w50.InterfaceC1791k
    public boolean j() {
        return this.http2Enabled_;
    }

    public final void j3(com.google.protobuf.ByteString value) {
        this.storagePath_ = value.toStringUtf8();
        this.bitField0_ |= 2;
    }

    public final void k3(java.lang.String value) {
        value.getClass();
        this.bitField0_ |= 1;
        this.userAgent_ = value;
    }

    @Override // w50.InterfaceC1791k
    public boolean l() {
        return (this.bitField0_ & 128) != 0;
    }

    @Override // w50.InterfaceC1791k
    public boolean l0() {
        return (this.bitField0_ & 1024) != 0;
    }

    public final void l3(com.google.protobuf.ByteString value) {
        this.userAgent_ = value.toStringUtf8();
        this.bitField0_ |= 1;
    }

    @Override // w50.InterfaceC1791k
    public boolean n0() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // w50.InterfaceC1791k
    public com.google.protobuf.ByteString o() {
        return com.google.protobuf.ByteString.copyFromUtf8(this.storagePath_);
    }

    @Override // w50.InterfaceC1791k
    public w50.C1783c o1() {
        w50.C1783c c1783c = this.proxyOptions_;
        return c1783c == null ? w50.C1783c.P1() : c1783c;
    }

    public final void o2() {
        this.bitField0_ &= -33;
        this.brotliEnabled_ = false;
    }

    public final void p2() {
        this.bitField0_ &= -4097;
        this.bypassPublicKeyPinningForLocalTrustAnchors_ = false;
    }

    @Override // w50.InterfaceC1791k
    public boolean q0() {
        return this.enableNetworkQualityEstimator_;
    }

    public final void q2() {
        this.bitField0_ &= -65;
        this.disableCache_ = false;
    }

    @Override // w50.InterfaceC1791k
    public boolean r0() {
        return (this.bitField0_ & 4) != 0;
    }

    public final void r2() {
        this.bitField0_ &= -2049;
        this.enableNetworkQualityEstimator_ = false;
    }

    public final void s2() {
        this.bitField0_ &= -513;
        this.experimentalOptions_ = D2().F();
    }

    @Override // w50.InterfaceC1791k
    public boolean t0() {
        return (this.bitField0_ & 1) != 0;
    }

    public final void t2() {
        this.bitField0_ &= -17;
        this.http2Enabled_ = false;
    }

    @Override // w50.InterfaceC1791k
    public boolean u0() {
        return this.quicEnabled_;
    }

    public final void u2() {
        this.bitField0_ &= -257;
        this.httpCacheMaxSize_ = 0L;
    }

    public final void v2() {
        this.bitField0_ &= -129;
        this.httpCacheMode_ = 0;
    }

    @Override // w50.InterfaceC1791k
    public boolean w() {
        return (this.bitField0_ & 16) != 0;
    }

    public final void w2() {
        this.bitField0_ &= -1025;
        this.mockCertVerifier_ = 0L;
    }

    public final void x2() {
        this.bitField0_ &= -8193;
        this.networkThreadPriority_ = 0;
    }

    public final void y2() {
        this.proxyOptions_ = null;
        this.bitField0_ &= -16385;
    }

    @Override // w50.InterfaceC1791k
    public com.google.protobuf.ByteString z() {
        return com.google.protobuf.ByteString.copyFromUtf8(this.userAgent_);
    }

    @Override // w50.InterfaceC1791k
    public boolean z0() {
        return this.disableCache_;
    }

    public final void z2() {
        this.bitField0_ &= -9;
        this.quicDefaultUserAgentId_ = D2().L();
    }
}
