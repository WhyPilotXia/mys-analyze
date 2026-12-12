package u50;

/* renamed from: u50.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1621c extends com.google.protobuf.GeneratedMessageLite<u50.C1621c, u50.C1621c.b> implements u50.InterfaceC1624f {
    private static final u50.C1621c DEFAULT_INSTANCE;
    public static final int FEATURE_STATES_FIELD_NUMBER = 1;
    private static volatile com.google.protobuf.Parser<u50.C1621c> PARSER;
    private com.google.protobuf.MapFieldLite<java.lang.String, u50.C1621c.C0175c> featureStates_ = com.google.protobuf.MapFieldLite.emptyMapField();

    /* renamed from: u50.c$a */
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

    /* renamed from: u50.c$b */
    public static final class b extends com.google.protobuf.GeneratedMessageLite.Builder<u50.C1621c, u50.C1621c.b> implements u50.InterfaceC1624f {
        public u50.C1621c.b F0(java.lang.String key, u50.C1621c.C0175c value) {
            key.getClass();
            value.getClass();
            copyOnWrite();
            ((u50.C1621c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).F1().put(key, value);
            return this;
        }

        @Override // u50.InterfaceC1624f
        public boolean O0(java.lang.String key) {
            key.getClass();
            return ((u50.C1621c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).e0().containsKey(key);
        }

        public u50.C1621c.b P() {
            copyOnWrite();
            ((u50.C1621c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).F1().clear();
            return this;
        }

        public u50.C1621c.b R0(java.lang.String key) {
            key.getClass();
            copyOnWrite();
            ((u50.C1621c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).F1().remove(key);
            return this;
        }

        @Override // u50.InterfaceC1624f
        public java.util.Map<java.lang.String, u50.C1621c.C0175c> e0() {
            return java.util.Collections.unmodifiableMap(((u50.C1621c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).e0());
        }

        @Override // u50.InterfaceC1624f
        public int j0() {
            return ((u50.C1621c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).e0().size();
        }

        @Override // u50.InterfaceC1624f
        @java.lang.Deprecated
        public java.util.Map<java.lang.String, u50.C1621c.C0175c> k() {
            return e0();
        }

        @Override // u50.InterfaceC1624f
        public u50.C1621c.C0175c l1(java.lang.String key) {
            key.getClass();
            java.util.Map<java.lang.String, u50.C1621c.C0175c> mapE0 = ((u50.C1621c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).e0();
            if (mapE0.containsKey(key)) {
                return mapE0.get(key);
            }
            throw new java.lang.IllegalArgumentException();
        }

        public u50.C1621c.b p0(java.util.Map<java.lang.String, u50.C1621c.C0175c> values) {
            copyOnWrite();
            ((u50.C1621c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).F1().putAll(values);
            return this;
        }

        @Override // u50.InterfaceC1624f
        public u50.C1621c.C0175c v0(java.lang.String key, u50.C1621c.C0175c defaultValue) {
            key.getClass();
            java.util.Map<java.lang.String, u50.C1621c.C0175c> mapE0 = ((u50.C1621c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).e0();
            return mapE0.containsKey(key) ? mapE0.get(key) : defaultValue;
        }

        public b() {
            super(u50.C1621c.DEFAULT_INSTANCE);
        }
    }

    /* renamed from: u50.c$c, reason: collision with other inner class name */
    public static final class C0175c extends com.google.protobuf.GeneratedMessageLite<u50.C1621c.C0175c, u50.C1621c.C0175c.a> implements u50.C1621c.d {
        private static final u50.C1621c.C0175c DEFAULT_INSTANCE;
        public static final int ENABLED_FIELD_NUMBER = 1;
        public static final int PARAMS_FIELD_NUMBER = 2;
        private static volatile com.google.protobuf.Parser<u50.C1621c.C0175c> PARSER;
        private int bitField0_;
        private boolean enabled_;
        private com.google.protobuf.MapFieldLite<java.lang.String, com.google.protobuf.ByteString> params_ = com.google.protobuf.MapFieldLite.emptyMapField();

        /* renamed from: u50.c$c$a */
        public static final class a extends com.google.protobuf.GeneratedMessageLite.Builder<u50.C1621c.C0175c, u50.C1621c.C0175c.a> implements u50.C1621c.d {
            @Override // u50.C1621c.d
            public int B1() {
                return ((u50.C1621c.C0175c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).u().size();
            }

            public u50.C1621c.C0175c.a E1(java.lang.String key) {
                key.getClass();
                copyOnWrite();
                ((u50.C1621c.C0175c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).I1().remove(key);
                return this;
            }

            public u50.C1621c.C0175c.a F0(java.util.Map<java.lang.String, com.google.protobuf.ByteString> values) {
                copyOnWrite();
                ((u50.C1621c.C0175c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).I1().putAll(values);
                return this;
            }

            public u50.C1621c.C0175c.a F1(boolean value) {
                copyOnWrite();
                ((u50.C1621c.C0175c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).a2(value);
                return this;
            }

            public u50.C1621c.C0175c.a P() {
                copyOnWrite();
                ((u50.C1621c.C0175c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).G1();
                return this;
            }

            @Override // u50.C1621c.d
            public boolean R() {
                return ((u50.C1621c.C0175c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).R();
            }

            public u50.C1621c.C0175c.a R0(java.lang.String key, com.google.protobuf.ByteString value) {
                key.getClass();
                value.getClass();
                copyOnWrite();
                ((u50.C1621c.C0175c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).I1().put(key, value);
                return this;
            }

            @Override // u50.C1621c.d
            public boolean X0(java.lang.String key) {
                key.getClass();
                return ((u50.C1621c.C0175c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).u().containsKey(key);
            }

            @Override // u50.C1621c.d
            @java.lang.Deprecated
            public java.util.Map<java.lang.String, com.google.protobuf.ByteString> getParams() {
                return u();
            }

            public u50.C1621c.C0175c.a p0() {
                copyOnWrite();
                ((u50.C1621c.C0175c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).I1().clear();
                return this;
            }

            @Override // u50.C1621c.d
            public com.google.protobuf.ByteString q(java.lang.String key) {
                key.getClass();
                java.util.Map<java.lang.String, com.google.protobuf.ByteString> mapU = ((u50.C1621c.C0175c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).u();
                if (mapU.containsKey(key)) {
                    return mapU.get(key);
                }
                throw new java.lang.IllegalArgumentException();
            }

            @Override // u50.C1621c.d
            public com.google.protobuf.ByteString q1(java.lang.String key, com.google.protobuf.ByteString defaultValue) {
                key.getClass();
                java.util.Map<java.lang.String, com.google.protobuf.ByteString> mapU = ((u50.C1621c.C0175c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).u();
                return mapU.containsKey(key) ? mapU.get(key) : defaultValue;
            }

            @Override // u50.C1621c.d
            public boolean t1() {
                return ((u50.C1621c.C0175c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).t1();
            }

            @Override // u50.C1621c.d
            public java.util.Map<java.lang.String, com.google.protobuf.ByteString> u() {
                return java.util.Collections.unmodifiableMap(((u50.C1621c.C0175c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).u());
            }

            public a() {
                super(u50.C1621c.C0175c.DEFAULT_INSTANCE);
            }
        }

        /* renamed from: u50.c$c$b */
        public static final class b {
            public static final com.google.protobuf.MapEntryLite<java.lang.String, com.google.protobuf.ByteString> a = com.google.protobuf.MapEntryLite.newDefaultInstance(com.google.protobuf.WireFormat.FieldType.STRING, "", com.google.protobuf.WireFormat.FieldType.BYTES, com.google.protobuf.ByteString.EMPTY);
        }

        static {
            u50.C1621c.C0175c c0175c = new u50.C1621c.C0175c();
            DEFAULT_INSTANCE = c0175c;
            com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(u50.C1621c.C0175c.class, c0175c);
        }

        public static u50.C1621c.C0175c H1() {
            return DEFAULT_INSTANCE;
        }

        public static u50.C1621c.C0175c.a L1() {
            return (u50.C1621c.C0175c.a) DEFAULT_INSTANCE.createBuilder();
        }

        public static u50.C1621c.C0175c.a M1(u50.C1621c.C0175c prototype) {
            return (u50.C1621c.C0175c.a) DEFAULT_INSTANCE.createBuilder(prototype);
        }

        public static u50.C1621c.C0175c N1(java.io.InputStream input) throws java.io.IOException {
            return (u50.C1621c.C0175c) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, input);
        }

        public static u50.C1621c.C0175c P1(java.io.InputStream input, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return (u50.C1621c.C0175c) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static u50.C1621c.C0175c Q1(com.google.protobuf.ByteString data) throws com.google.protobuf.InvalidProtocolBufferException {
            return (u50.C1621c.C0175c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
        }

        public static u50.C1621c.C0175c R1(com.google.protobuf.ByteString data, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.protobuf.InvalidProtocolBufferException {
            return (u50.C1621c.C0175c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static u50.C1621c.C0175c S1(com.google.protobuf.CodedInputStream input) throws java.io.IOException {
            return (u50.C1621c.C0175c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
        }

        public static u50.C1621c.C0175c T1(com.google.protobuf.CodedInputStream input, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return (u50.C1621c.C0175c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static u50.C1621c.C0175c U1(java.io.InputStream input) throws java.io.IOException {
            return (u50.C1621c.C0175c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
        }

        public static u50.C1621c.C0175c V1(java.io.InputStream input, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return (u50.C1621c.C0175c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static u50.C1621c.C0175c W1(java.nio.ByteBuffer data) throws com.google.protobuf.InvalidProtocolBufferException {
            return (u50.C1621c.C0175c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
        }

        public static u50.C1621c.C0175c X1(java.nio.ByteBuffer data, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.protobuf.InvalidProtocolBufferException {
            return (u50.C1621c.C0175c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static u50.C1621c.C0175c Y1(byte[] data) throws com.google.protobuf.InvalidProtocolBufferException {
            return (u50.C1621c.C0175c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
        }

        public static u50.C1621c.C0175c Z1(byte[] data, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.protobuf.InvalidProtocolBufferException {
            return (u50.C1621c.C0175c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static com.google.protobuf.Parser<u50.C1621c.C0175c> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        @Override // u50.C1621c.d
        public int B1() {
            return K1().size();
        }

        public final void G1() {
            this.bitField0_ &= -2;
            this.enabled_ = false;
        }

        public final java.util.Map<java.lang.String, com.google.protobuf.ByteString> I1() {
            return J1();
        }

        public final com.google.protobuf.MapFieldLite<java.lang.String, com.google.protobuf.ByteString> J1() {
            if (!this.params_.isMutable()) {
                this.params_ = this.params_.mutableCopy();
            }
            return this.params_;
        }

        public final com.google.protobuf.MapFieldLite<java.lang.String, com.google.protobuf.ByteString> K1() {
            return this.params_;
        }

        @Override // u50.C1621c.d
        public boolean R() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // u50.C1621c.d
        public boolean X0(java.lang.String key) {
            key.getClass();
            return K1().containsKey(key);
        }

        public final void a2(boolean value) {
            this.bitField0_ |= 1;
            this.enabled_ = value;
        }

        public final java.lang.Object dynamicMethod(com.google.protobuf.GeneratedMessageLite.MethodToInvoke method, java.lang.Object arg0, java.lang.Object arg1) {
            switch (u50.C1621c.a.a[method.ordinal()]) {
                case 1:
                    return new u50.C1621c.C0175c();
                case 2:
                    return new u50.C1621c.C0175c.a();
                case 3:
                    return com.google.protobuf.GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0001\u0000\u0000\u0001ဇ\u0000\u00022", new java.lang.Object[]{"bitField0_", "enabled_", "params_", u50.C1621c.C0175c.b.a});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    com.google.protobuf.GeneratedMessageLite.DefaultInstanceBasedParser defaultInstanceBasedParser = PARSER;
                    if (defaultInstanceBasedParser == null) {
                        synchronized (u50.C1621c.C0175c.class) {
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

        @Override // u50.C1621c.d
        @java.lang.Deprecated
        public java.util.Map<java.lang.String, com.google.protobuf.ByteString> getParams() {
            return u();
        }

        @Override // u50.C1621c.d
        public com.google.protobuf.ByteString q(java.lang.String key) {
            key.getClass();
            com.google.protobuf.MapFieldLite<java.lang.String, com.google.protobuf.ByteString> mapFieldLiteK1 = K1();
            if (mapFieldLiteK1.containsKey(key)) {
                return (com.google.protobuf.ByteString) mapFieldLiteK1.get(key);
            }
            throw new java.lang.IllegalArgumentException();
        }

        @Override // u50.C1621c.d
        public com.google.protobuf.ByteString q1(java.lang.String key, com.google.protobuf.ByteString defaultValue) {
            key.getClass();
            com.google.protobuf.MapFieldLite<java.lang.String, com.google.protobuf.ByteString> mapFieldLiteK1 = K1();
            return mapFieldLiteK1.containsKey(key) ? (com.google.protobuf.ByteString) mapFieldLiteK1.get(key) : defaultValue;
        }

        @Override // u50.C1621c.d
        public boolean t1() {
            return this.enabled_;
        }

        @Override // u50.C1621c.d
        public java.util.Map<java.lang.String, com.google.protobuf.ByteString> u() {
            return java.util.Collections.unmodifiableMap(K1());
        }
    }

    /* renamed from: u50.c$d */
    public interface d extends com.google.protobuf.MessageLiteOrBuilder {
        int B1();

        boolean R();

        boolean X0(java.lang.String key);

        @java.lang.Deprecated
        java.util.Map<java.lang.String, com.google.protobuf.ByteString> getParams();

        com.google.protobuf.ByteString q(java.lang.String key);

        com.google.protobuf.ByteString q1(java.lang.String key, com.google.protobuf.ByteString defaultValue);

        boolean t1();

        java.util.Map<java.lang.String, com.google.protobuf.ByteString> u();
    }

    /* renamed from: u50.c$e */
    public static final class e {
        public static final com.google.protobuf.MapEntryLite<java.lang.String, u50.C1621c.C0175c> a = com.google.protobuf.MapEntryLite.newDefaultInstance(com.google.protobuf.WireFormat.FieldType.STRING, "", com.google.protobuf.WireFormat.FieldType.MESSAGE, u50.C1621c.C0175c.H1());
    }

    static {
        u50.C1621c c1621c = new u50.C1621c();
        DEFAULT_INSTANCE = c1621c;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(u50.C1621c.class, c1621c);
    }

    public static u50.C1621c E1() {
        return DEFAULT_INSTANCE;
    }

    public static u50.C1621c.b I1() {
        return (u50.C1621c.b) DEFAULT_INSTANCE.createBuilder();
    }

    public static u50.C1621c.b J1(u50.C1621c prototype) {
        return (u50.C1621c.b) DEFAULT_INSTANCE.createBuilder(prototype);
    }

    public static u50.C1621c K1(java.io.InputStream input) throws java.io.IOException {
        return (u50.C1621c) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, input);
    }

    public static u50.C1621c L1(java.io.InputStream input, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (u50.C1621c) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static u50.C1621c M1(com.google.protobuf.ByteString data) throws com.google.protobuf.InvalidProtocolBufferException {
        return (u50.C1621c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static u50.C1621c N1(com.google.protobuf.ByteString data, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.protobuf.InvalidProtocolBufferException {
        return (u50.C1621c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static u50.C1621c P1(com.google.protobuf.CodedInputStream input) throws java.io.IOException {
        return (u50.C1621c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static u50.C1621c Q1(com.google.protobuf.CodedInputStream input, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (u50.C1621c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static u50.C1621c R1(java.io.InputStream input) throws java.io.IOException {
        return (u50.C1621c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static u50.C1621c S1(java.io.InputStream input, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (u50.C1621c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static u50.C1621c T1(java.nio.ByteBuffer data) throws com.google.protobuf.InvalidProtocolBufferException {
        return (u50.C1621c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static u50.C1621c U1(java.nio.ByteBuffer data, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.protobuf.InvalidProtocolBufferException {
        return (u50.C1621c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static u50.C1621c V1(byte[] data) throws com.google.protobuf.InvalidProtocolBufferException {
        return (u50.C1621c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static u50.C1621c W1(byte[] data, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.protobuf.InvalidProtocolBufferException {
        return (u50.C1621c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.protobuf.Parser<u50.C1621c> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    public final java.util.Map<java.lang.String, u50.C1621c.C0175c> F1() {
        return H1();
    }

    public final com.google.protobuf.MapFieldLite<java.lang.String, u50.C1621c.C0175c> G1() {
        return this.featureStates_;
    }

    public final com.google.protobuf.MapFieldLite<java.lang.String, u50.C1621c.C0175c> H1() {
        if (!this.featureStates_.isMutable()) {
            this.featureStates_ = this.featureStates_.mutableCopy();
        }
        return this.featureStates_;
    }

    @Override // u50.InterfaceC1624f
    public boolean O0(java.lang.String key) {
        key.getClass();
        return G1().containsKey(key);
    }

    public final java.lang.Object dynamicMethod(com.google.protobuf.GeneratedMessageLite.MethodToInvoke method, java.lang.Object arg0, java.lang.Object arg1) {
        switch (u50.C1621c.a.a[method.ordinal()]) {
            case 1:
                return new u50.C1621c();
            case 2:
                return new u50.C1621c.b();
            case 3:
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new java.lang.Object[]{"featureStates_", u50.C1621c.e.a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite.DefaultInstanceBasedParser defaultInstanceBasedParser = PARSER;
                if (defaultInstanceBasedParser == null) {
                    synchronized (u50.C1621c.class) {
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

    @Override // u50.InterfaceC1624f
    public java.util.Map<java.lang.String, u50.C1621c.C0175c> e0() {
        return java.util.Collections.unmodifiableMap(G1());
    }

    @Override // u50.InterfaceC1624f
    public int j0() {
        return G1().size();
    }

    @Override // u50.InterfaceC1624f
    @java.lang.Deprecated
    public java.util.Map<java.lang.String, u50.C1621c.C0175c> k() {
        return e0();
    }

    @Override // u50.InterfaceC1624f
    public u50.C1621c.C0175c l1(java.lang.String key) {
        key.getClass();
        com.google.protobuf.MapFieldLite<java.lang.String, u50.C1621c.C0175c> mapFieldLiteG1 = G1();
        if (mapFieldLiteG1.containsKey(key)) {
            return (u50.C1621c.C0175c) mapFieldLiteG1.get(key);
        }
        throw new java.lang.IllegalArgumentException();
    }

    @Override // u50.InterfaceC1624f
    public u50.C1621c.C0175c v0(java.lang.String key, u50.C1621c.C0175c defaultValue) {
        key.getClass();
        com.google.protobuf.MapFieldLite<java.lang.String, u50.C1621c.C0175c> mapFieldLiteG1 = G1();
        return mapFieldLiteG1.containsKey(key) ? (u50.C1621c.C0175c) mapFieldLiteG1.get(key) : defaultValue;
    }
}
