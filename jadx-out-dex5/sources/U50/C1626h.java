package u50;

/* renamed from: u50.h, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1626h extends com.google.protobuf.GeneratedMessageLite<u50.C1626h, u50.C1626h.b> implements u50.InterfaceC1629k {
    public static final int CONSTRAINED_VALUES_FIELD_NUMBER = 8;
    private static final u50.C1626h DEFAULT_INSTANCE;
    private static volatile com.google.protobuf.Parser<u50.C1626h> PARSER;
    private com.google.protobuf.Internal.ProtobufList<u50.C1626h.c> constrainedValues_ = com.google.protobuf.GeneratedMessageLite.emptyProtobufList();

    /* renamed from: u50.h$a */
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

    /* renamed from: u50.h$b */
    public static final class b extends com.google.protobuf.GeneratedMessageLite.Builder<u50.C1626h, u50.C1626h.b> implements u50.InterfaceC1629k {
        @Override // u50.InterfaceC1629k
        public java.util.List<u50.C1626h.c> B() {
            return java.util.Collections.unmodifiableList(((u50.C1626h) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).B());
        }

        public u50.C1626h.b E1(u50.C1626h.c value) {
            copyOnWrite();
            ((u50.C1626h) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).L1(value);
            return this;
        }

        public u50.C1626h.b F0(int index, u50.C1626h.c value) {
            copyOnWrite();
            ((u50.C1626h) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).K1(index, value);
            return this;
        }

        public u50.C1626h.b F1() {
            copyOnWrite();
            ((u50.C1626h) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).M1();
            return this;
        }

        public u50.C1626h.b G1(int index) {
            copyOnWrite();
            ((u50.C1626h) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).h2(index);
            return this;
        }

        public u50.C1626h.b H1(int index, u50.C1626h.c.a builderForValue) {
            copyOnWrite();
            ((u50.C1626h) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).i2(index, (u50.C1626h.c) builderForValue.build());
            return this;
        }

        public u50.C1626h.b I1(int index, u50.C1626h.c value) {
            copyOnWrite();
            ((u50.C1626h) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).i2(index, value);
            return this;
        }

        public u50.C1626h.b P(java.lang.Iterable<? extends u50.C1626h.c> values) {
            copyOnWrite();
            ((u50.C1626h) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).J1(values);
            return this;
        }

        public u50.C1626h.b R0(u50.C1626h.c.a builderForValue) {
            copyOnWrite();
            ((u50.C1626h) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).L1((u50.C1626h.c) builderForValue.build());
            return this;
        }

        @Override // u50.InterfaceC1629k
        public u50.C1626h.c h1(int index) {
            return ((u50.C1626h) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).h1(index);
        }

        @Override // u50.InterfaceC1629k
        public int o0() {
            return ((u50.C1626h) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).o0();
        }

        public u50.C1626h.b p0(int index, u50.C1626h.c.a builderForValue) {
            copyOnWrite();
            ((u50.C1626h) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).K1(index, (u50.C1626h.c) builderForValue.build());
            return this;
        }

        public b() {
            super(u50.C1626h.DEFAULT_INSTANCE);
        }
    }

    /* renamed from: u50.h$c */
    public static final class c extends com.google.protobuf.GeneratedMessageLite<u50.C1626h.c, u50.C1626h.c.a> implements u50.C1626h.d {
        public static final int APPLY_EVEN_IF_CRONET_TELEMETRY_DISABLED_FIELD_NUMBER = 8;
        public static final int APP_ID_FIELD_NUMBER = 1;
        public static final int BOOL_VALUE_FIELD_NUMBER = 3;
        public static final int BYTES_VALUE_FIELD_NUMBER = 7;
        private static final u50.C1626h.c DEFAULT_INSTANCE;
        public static final int FLOAT_VALUE_FIELD_NUMBER = 5;
        public static final int INT_VALUE_FIELD_NUMBER = 4;
        public static final int MIN_VERSION_FIELD_NUMBER = 2;
        private static volatile com.google.protobuf.Parser<u50.C1626h.c> PARSER = null;
        public static final int STRING_VALUE_FIELD_NUMBER = 6;
        private boolean applyEvenIfCronetTelemetryDisabled_;
        private int bitField0_;
        private java.lang.Object value_;
        private int valueCase_ = 0;
        private java.lang.String appId_ = "";
        private java.lang.String minVersion_ = "";

        /* renamed from: u50.h$c$a */
        public static final class a extends com.google.protobuf.GeneratedMessageLite.Builder<u50.C1626h.c, u50.C1626h.c.a> implements u50.C1626h.d {
            public u50.C1626h.c.a E1() {
                copyOnWrite();
                ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).d2();
                return this;
            }

            public u50.C1626h.c.a F0() {
                copyOnWrite();
                ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).a2();
                return this;
            }

            public u50.C1626h.c.a F1() {
                copyOnWrite();
                ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).e2();
                return this;
            }

            public u50.C1626h.c.a G1() {
                copyOnWrite();
                ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).f2();
                return this;
            }

            @Override // u50.C1626h.d
            public u50.C1626h.c.b H0() {
                return ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).H0();
            }

            public u50.C1626h.c.a H1() {
                copyOnWrite();
                ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).g2();
                return this;
            }

            public u50.C1626h.c.a I1() {
                copyOnWrite();
                ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).h2();
                return this;
            }

            public u50.C1626h.c.a J1(java.lang.String value) {
                copyOnWrite();
                ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).x2(value);
                return this;
            }

            public u50.C1626h.c.a K1(com.google.protobuf.ByteString value) {
                copyOnWrite();
                ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).y2(value);
                return this;
            }

            public u50.C1626h.c.a L1(boolean value) {
                copyOnWrite();
                ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).z2(value);
                return this;
            }

            public u50.C1626h.c.a M1(boolean value) {
                copyOnWrite();
                ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).A2(value);
                return this;
            }

            public u50.C1626h.c.a N1(com.google.protobuf.ByteString value) {
                copyOnWrite();
                ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).B2(value);
                return this;
            }

            public u50.C1626h.c.a O1(float value) {
                copyOnWrite();
                ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).C2(value);
                return this;
            }

            public u50.C1626h.c.a P() {
                copyOnWrite();
                ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).Y1();
                return this;
            }

            public u50.C1626h.c.a P1(long value) {
                copyOnWrite();
                ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).D2(value);
                return this;
            }

            public u50.C1626h.c.a Q1(java.lang.String value) {
                copyOnWrite();
                ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).E2(value);
                return this;
            }

            public u50.C1626h.c.a R0() {
                copyOnWrite();
                ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).c2();
                return this;
            }

            public u50.C1626h.c.a R1(com.google.protobuf.ByteString value) {
                copyOnWrite();
                ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).F2(value);
                return this;
            }

            public u50.C1626h.c.a S1(java.lang.String value) {
                copyOnWrite();
                ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).G2(value);
                return this;
            }

            public u50.C1626h.c.a T1(com.google.protobuf.ByteString value) {
                copyOnWrite();
                ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).H2(value);
                return this;
            }

            @Override // u50.C1626h.d
            public boolean X() {
                return ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).X();
            }

            @Override // u50.C1626h.d
            public float a() {
                return ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).a();
            }

            @Override // u50.C1626h.d
            public com.google.protobuf.ByteString c1() {
                return ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).c1();
            }

            @Override // u50.C1626h.d
            public boolean d1() {
                return ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).d1();
            }

            @Override // u50.C1626h.d
            public com.google.protobuf.ByteString g1() {
                return ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).g1();
            }

            @Override // u50.C1626h.d
            public java.lang.String getAppId() {
                return ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).getAppId();
            }

            @Override // u50.C1626h.d
            public boolean getBoolValue() {
                return ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).getBoolValue();
            }

            @Override // u50.C1626h.d
            public long getIntValue() {
                return ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).getIntValue();
            }

            @Override // u50.C1626h.d
            public java.lang.String getStringValue() {
                return ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).getStringValue();
            }

            @Override // u50.C1626h.d
            public com.google.protobuf.ByteString getStringValueBytes() {
                return ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).getStringValueBytes();
            }

            @Override // u50.C1626h.d
            public boolean h0() {
                return ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).h0();
            }

            @Override // u50.C1626h.d
            public boolean hasBoolValue() {
                return ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).hasBoolValue();
            }

            @Override // u50.C1626h.d
            public boolean hasStringValue() {
                return ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).hasStringValue();
            }

            @Override // u50.C1626h.d
            public boolean i() {
                return ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).i();
            }

            @Override // u50.C1626h.d
            public boolean m() {
                return ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).m();
            }

            public u50.C1626h.c.a p0() {
                copyOnWrite();
                ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).Z1();
                return this;
            }

            @Override // u50.C1626h.d
            public boolean r() {
                return ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).r();
            }

            @Override // u50.C1626h.d
            public com.google.protobuf.ByteString t() {
                return ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).t();
            }

            @Override // u50.C1626h.d
            public java.lang.String y() {
                return ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).y();
            }

            @Override // u50.C1626h.d
            public boolean y1() {
                return ((u50.C1626h.c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).y1();
            }

            public a() {
                super(u50.C1626h.c.DEFAULT_INSTANCE);
            }
        }

        /* renamed from: u50.h$c$b */
        public enum b {
            BOOL_VALUE(3),
            INT_VALUE(4),
            FLOAT_VALUE(5),
            STRING_VALUE(6),
            BYTES_VALUE(7),
            VALUE_NOT_SET(0);

            private final int value;

            b(int value) {
                this.value = value;
            }

            public static u50.C1626h.c.b forNumber(int value) {
                if (value == 0) {
                    return VALUE_NOT_SET;
                }
                if (value == 3) {
                    return BOOL_VALUE;
                }
                if (value == 4) {
                    return INT_VALUE;
                }
                if (value == 5) {
                    return FLOAT_VALUE;
                }
                if (value == 6) {
                    return STRING_VALUE;
                }
                if (value != 7) {
                    return null;
                }
                return BYTES_VALUE;
            }

            public int getNumber() {
                return this.value;
            }

            @java.lang.Deprecated
            public static u50.C1626h.c.b valueOf(int value) {
                return forNumber(value);
            }
        }

        static {
            u50.C1626h.c cVar = new u50.C1626h.c();
            DEFAULT_INSTANCE = cVar;
            com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(u50.C1626h.c.class, cVar);
        }

        public static u50.C1626h.c i2() {
            return DEFAULT_INSTANCE;
        }

        public static u50.C1626h.c.a j2() {
            return (u50.C1626h.c.a) DEFAULT_INSTANCE.createBuilder();
        }

        public static u50.C1626h.c.a k2(u50.C1626h.c prototype) {
            return (u50.C1626h.c.a) DEFAULT_INSTANCE.createBuilder(prototype);
        }

        public static u50.C1626h.c l2(java.io.InputStream input) throws java.io.IOException {
            return (u50.C1626h.c) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, input);
        }

        public static u50.C1626h.c m2(java.io.InputStream input, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return (u50.C1626h.c) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static u50.C1626h.c n2(com.google.protobuf.ByteString data) throws com.google.protobuf.InvalidProtocolBufferException {
            return (u50.C1626h.c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
        }

        public static u50.C1626h.c o2(com.google.protobuf.ByteString data, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.protobuf.InvalidProtocolBufferException {
            return (u50.C1626h.c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static u50.C1626h.c p2(com.google.protobuf.CodedInputStream input) throws java.io.IOException {
            return (u50.C1626h.c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
        }

        public static com.google.protobuf.Parser<u50.C1626h.c> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public static u50.C1626h.c q2(com.google.protobuf.CodedInputStream input, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return (u50.C1626h.c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static u50.C1626h.c r2(java.io.InputStream input) throws java.io.IOException {
            return (u50.C1626h.c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
        }

        public static u50.C1626h.c s2(java.io.InputStream input, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return (u50.C1626h.c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static u50.C1626h.c t2(java.nio.ByteBuffer data) throws com.google.protobuf.InvalidProtocolBufferException {
            return (u50.C1626h.c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
        }

        public static u50.C1626h.c u2(java.nio.ByteBuffer data, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.protobuf.InvalidProtocolBufferException {
            return (u50.C1626h.c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static u50.C1626h.c v2(byte[] data) throws com.google.protobuf.InvalidProtocolBufferException {
            return (u50.C1626h.c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
        }

        public static u50.C1626h.c w2(byte[] data, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.protobuf.InvalidProtocolBufferException {
            return (u50.C1626h.c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public final void A2(boolean value) {
            this.valueCase_ = 3;
            this.value_ = java.lang.Boolean.valueOf(value);
        }

        public final void B2(com.google.protobuf.ByteString value) {
            value.getClass();
            this.valueCase_ = 7;
            this.value_ = value;
        }

        public final void C2(float value) {
            this.valueCase_ = 5;
            this.value_ = java.lang.Float.valueOf(value);
        }

        public final void D2(long value) {
            this.valueCase_ = 4;
            this.value_ = java.lang.Long.valueOf(value);
        }

        public final void E2(java.lang.String value) {
            value.getClass();
            this.bitField0_ |= 2;
            this.minVersion_ = value;
        }

        public final void F2(com.google.protobuf.ByteString value) {
            this.minVersion_ = value.toStringUtf8();
            this.bitField0_ |= 2;
        }

        public final void G2(java.lang.String value) {
            value.getClass();
            this.valueCase_ = 6;
            this.value_ = value;
        }

        @Override // u50.C1626h.d
        public u50.C1626h.c.b H0() {
            return u50.C1626h.c.b.forNumber(this.valueCase_);
        }

        public final void H2(com.google.protobuf.ByteString value) {
            this.value_ = value.toStringUtf8();
            this.valueCase_ = 6;
        }

        @Override // u50.C1626h.d
        public boolean X() {
            return this.valueCase_ == 5;
        }

        public final void Y1() {
            this.bitField0_ &= -2;
            this.appId_ = i2().getAppId();
        }

        public final void Z1() {
            this.bitField0_ &= -5;
            this.applyEvenIfCronetTelemetryDisabled_ = false;
        }

        @Override // u50.C1626h.d
        public float a() {
            if (this.valueCase_ == 5) {
                return ((java.lang.Float) this.value_).floatValue();
            }
            return 0.0f;
        }

        public final void a2() {
            if (this.valueCase_ == 3) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        @Override // u50.C1626h.d
        public com.google.protobuf.ByteString c1() {
            return com.google.protobuf.ByteString.copyFromUtf8(this.appId_);
        }

        public final void c2() {
            if (this.valueCase_ == 7) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        @Override // u50.C1626h.d
        public boolean d1() {
            return (this.bitField0_ & 2) != 0;
        }

        public final void d2() {
            if (this.valueCase_ == 5) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        public final java.lang.Object dynamicMethod(com.google.protobuf.GeneratedMessageLite.MethodToInvoke method, java.lang.Object arg0, java.lang.Object arg1) {
            switch (u50.C1626h.a.a[method.ordinal()]) {
                case 1:
                    return new u50.C1626h.c();
                case 2:
                    return new u50.C1626h.c.a();
                case 3:
                    return com.google.protobuf.GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003:\u0000\u00045\u0000\u00054\u0000\u0006;\u0000\u0007=\u0000\bဇ\u0002", new java.lang.Object[]{"value_", "valueCase_", "bitField0_", "appId_", "minVersion_", "applyEvenIfCronetTelemetryDisabled_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    com.google.protobuf.GeneratedMessageLite.DefaultInstanceBasedParser defaultInstanceBasedParser = PARSER;
                    if (defaultInstanceBasedParser == null) {
                        synchronized (u50.C1626h.c.class) {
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

        public final void e2() {
            if (this.valueCase_ == 4) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        public final void f2() {
            this.bitField0_ &= -3;
            this.minVersion_ = i2().y();
        }

        @Override // u50.C1626h.d
        public com.google.protobuf.ByteString g1() {
            return this.valueCase_ == 7 ? (com.google.protobuf.ByteString) this.value_ : com.google.protobuf.ByteString.EMPTY;
        }

        public final void g2() {
            if (this.valueCase_ == 6) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        @Override // u50.C1626h.d
        public java.lang.String getAppId() {
            return this.appId_;
        }

        @Override // u50.C1626h.d
        public boolean getBoolValue() {
            if (this.valueCase_ == 3) {
                return ((java.lang.Boolean) this.value_).booleanValue();
            }
            return false;
        }

        @Override // u50.C1626h.d
        public long getIntValue() {
            if (this.valueCase_ == 4) {
                return ((java.lang.Long) this.value_).longValue();
            }
            return 0L;
        }

        @Override // u50.C1626h.d
        public java.lang.String getStringValue() {
            return this.valueCase_ == 6 ? (java.lang.String) this.value_ : "";
        }

        @Override // u50.C1626h.d
        public com.google.protobuf.ByteString getStringValueBytes() {
            return com.google.protobuf.ByteString.copyFromUtf8(this.valueCase_ == 6 ? (java.lang.String) this.value_ : "");
        }

        @Override // u50.C1626h.d
        public boolean h0() {
            return this.valueCase_ == 4;
        }

        public final void h2() {
            this.valueCase_ = 0;
            this.value_ = null;
        }

        @Override // u50.C1626h.d
        public boolean hasBoolValue() {
            return this.valueCase_ == 3;
        }

        @Override // u50.C1626h.d
        public boolean hasStringValue() {
            return this.valueCase_ == 6;
        }

        @Override // u50.C1626h.d
        public boolean i() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // u50.C1626h.d
        public boolean m() {
            return this.applyEvenIfCronetTelemetryDisabled_;
        }

        @Override // u50.C1626h.d
        public boolean r() {
            return this.valueCase_ == 7;
        }

        @Override // u50.C1626h.d
        public com.google.protobuf.ByteString t() {
            return com.google.protobuf.ByteString.copyFromUtf8(this.minVersion_);
        }

        public final void x2(java.lang.String value) {
            value.getClass();
            this.bitField0_ |= 1;
            this.appId_ = value;
        }

        @Override // u50.C1626h.d
        public java.lang.String y() {
            return this.minVersion_;
        }

        @Override // u50.C1626h.d
        public boolean y1() {
            return (this.bitField0_ & 1) != 0;
        }

        public final void y2(com.google.protobuf.ByteString value) {
            this.appId_ = value.toStringUtf8();
            this.bitField0_ |= 1;
        }

        public final void z2(boolean value) {
            this.bitField0_ |= 4;
            this.applyEvenIfCronetTelemetryDisabled_ = value;
        }
    }

    /* renamed from: u50.h$d */
    public interface d extends com.google.protobuf.MessageLiteOrBuilder {
        u50.C1626h.c.b H0();

        boolean X();

        float a();

        com.google.protobuf.ByteString c1();

        boolean d1();

        com.google.protobuf.ByteString g1();

        java.lang.String getAppId();

        boolean getBoolValue();

        long getIntValue();

        java.lang.String getStringValue();

        com.google.protobuf.ByteString getStringValueBytes();

        boolean h0();

        boolean hasBoolValue();

        boolean hasStringValue();

        boolean i();

        boolean m();

        boolean r();

        com.google.protobuf.ByteString t();

        java.lang.String y();

        boolean y1();
    }

    static {
        u50.C1626h c1626h = new u50.C1626h();
        DEFAULT_INSTANCE = c1626h;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(u50.C1626h.class, c1626h);
    }

    public static u50.C1626h R1() {
        return DEFAULT_INSTANCE;
    }

    public static u50.C1626h.b S1() {
        return (u50.C1626h.b) DEFAULT_INSTANCE.createBuilder();
    }

    public static u50.C1626h.b T1(u50.C1626h prototype) {
        return (u50.C1626h.b) DEFAULT_INSTANCE.createBuilder(prototype);
    }

    public static u50.C1626h U1(java.io.InputStream input) throws java.io.IOException {
        return (u50.C1626h) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, input);
    }

    public static u50.C1626h V1(java.io.InputStream input, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (u50.C1626h) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static u50.C1626h W1(com.google.protobuf.ByteString data) throws com.google.protobuf.InvalidProtocolBufferException {
        return (u50.C1626h) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static u50.C1626h X1(com.google.protobuf.ByteString data, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.protobuf.InvalidProtocolBufferException {
        return (u50.C1626h) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static u50.C1626h Y1(com.google.protobuf.CodedInputStream input) throws java.io.IOException {
        return (u50.C1626h) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static u50.C1626h Z1(com.google.protobuf.CodedInputStream input, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (u50.C1626h) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static u50.C1626h a2(java.io.InputStream input) throws java.io.IOException {
        return (u50.C1626h) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static u50.C1626h c2(java.io.InputStream input, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (u50.C1626h) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static u50.C1626h d2(java.nio.ByteBuffer data) throws com.google.protobuf.InvalidProtocolBufferException {
        return (u50.C1626h) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static u50.C1626h e2(java.nio.ByteBuffer data, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.protobuf.InvalidProtocolBufferException {
        return (u50.C1626h) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static u50.C1626h f2(byte[] data) throws com.google.protobuf.InvalidProtocolBufferException {
        return (u50.C1626h) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static u50.C1626h g2(byte[] data, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.protobuf.InvalidProtocolBufferException {
        return (u50.C1626h) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.protobuf.Parser<u50.C1626h> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // u50.InterfaceC1629k
    public java.util.List<u50.C1626h.c> B() {
        return this.constrainedValues_;
    }

    public final void J1(java.lang.Iterable<? extends u50.C1626h.c> values) {
        N1();
        com.google.protobuf.AbstractMessageLite.addAll(values, this.constrainedValues_);
    }

    public final void K1(int index, u50.C1626h.c value) {
        value.getClass();
        N1();
        this.constrainedValues_.add(index, value);
    }

    public final void L1(u50.C1626h.c value) {
        value.getClass();
        N1();
        this.constrainedValues_.add(value);
    }

    public final void M1() {
        this.constrainedValues_ = com.google.protobuf.GeneratedMessageLite.emptyProtobufList();
    }

    public final void N1() {
        com.google.protobuf.Internal.ProtobufList<u50.C1626h.c> protobufList = this.constrainedValues_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.constrainedValues_ = com.google.protobuf.GeneratedMessageLite.mutableCopy(protobufList);
    }

    public u50.C1626h.d P1(int index) {
        return (u50.C1626h.d) this.constrainedValues_.get(index);
    }

    public java.util.List<? extends u50.C1626h.d> Q1() {
        return this.constrainedValues_;
    }

    public final java.lang.Object dynamicMethod(com.google.protobuf.GeneratedMessageLite.MethodToInvoke method, java.lang.Object arg0, java.lang.Object arg1) {
        switch (u50.C1626h.a.a[method.ordinal()]) {
            case 1:
                return new u50.C1626h();
            case 2:
                return new u50.C1626h.b();
            case 3:
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\b\b\u0001\u0000\u0001\u0000\b\u001b", new java.lang.Object[]{"constrainedValues_", u50.C1626h.c.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite.DefaultInstanceBasedParser defaultInstanceBasedParser = PARSER;
                if (defaultInstanceBasedParser == null) {
                    synchronized (u50.C1626h.class) {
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

    @Override // u50.InterfaceC1629k
    public u50.C1626h.c h1(int index) {
        return (u50.C1626h.c) this.constrainedValues_.get(index);
    }

    public final void h2(int index) {
        N1();
        this.constrainedValues_.remove(index);
    }

    public final void i2(int index, u50.C1626h.c value) {
        value.getClass();
        N1();
        this.constrainedValues_.set(index, value);
    }

    @Override // u50.InterfaceC1629k
    public int o0() {
        return this.constrainedValues_.size();
    }
}
