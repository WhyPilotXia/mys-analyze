package u50;

/* renamed from: u50.l, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1630l extends com.google.protobuf.GeneratedMessageLite<u50.C1630l, u50.C1630l.b> implements u50.InterfaceC1632n {
    private static final u50.C1630l DEFAULT_INSTANCE;
    public static final int FLAGS_FIELD_NUMBER = 1;
    private static volatile com.google.protobuf.Parser<u50.C1630l> PARSER;
    private com.google.protobuf.MapFieldLite<java.lang.String, u50.C1626h> flags_ = com.google.protobuf.MapFieldLite.emptyMapField();

    /* renamed from: u50.l$a */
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

    /* renamed from: u50.l$b */
    public static final class b extends com.google.protobuf.GeneratedMessageLite.Builder<u50.C1630l, u50.C1630l.b> implements u50.InterfaceC1632n {
        @Override // u50.InterfaceC1632n
        public u50.C1626h A(java.lang.String key) {
            key.getClass();
            java.util.Map<java.lang.String, u50.C1626h> mapW1 = ((u50.C1630l) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).w1();
            if (mapW1.containsKey(key)) {
                return mapW1.get(key);
            }
            throw new java.lang.IllegalArgumentException();
        }

        public u50.C1630l.b F0(java.lang.String key, u50.C1626h value) {
            key.getClass();
            value.getClass();
            copyOnWrite();
            ((u50.C1630l) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).F1().put(key, value);
            return this;
        }

        @Override // u50.InterfaceC1632n
        public u50.C1626h M0(java.lang.String key, u50.C1626h defaultValue) {
            key.getClass();
            java.util.Map<java.lang.String, u50.C1626h> mapW1 = ((u50.C1630l) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).w1();
            return mapW1.containsKey(key) ? mapW1.get(key) : defaultValue;
        }

        public u50.C1630l.b P() {
            copyOnWrite();
            ((u50.C1630l) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).F1().clear();
            return this;
        }

        public u50.C1630l.b R0(java.lang.String key) {
            key.getClass();
            copyOnWrite();
            ((u50.C1630l) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).F1().remove(key);
            return this;
        }

        @Override // u50.InterfaceC1632n
        @java.lang.Deprecated
        public java.util.Map<java.lang.String, u50.C1626h> getFlags() {
            return w1();
        }

        public u50.C1630l.b p0(java.util.Map<java.lang.String, u50.C1626h> values) {
            copyOnWrite();
            ((u50.C1630l) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).F1().putAll(values);
            return this;
        }

        @Override // u50.InterfaceC1632n
        public boolean v1(java.lang.String key) {
            key.getClass();
            return ((u50.C1630l) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).w1().containsKey(key);
        }

        @Override // u50.InterfaceC1632n
        public java.util.Map<java.lang.String, u50.C1626h> w1() {
            return java.util.Collections.unmodifiableMap(((u50.C1630l) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).w1());
        }

        @Override // u50.InterfaceC1632n
        public int x1() {
            return ((u50.C1630l) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).w1().size();
        }

        public b() {
            super(u50.C1630l.DEFAULT_INSTANCE);
        }
    }

    /* renamed from: u50.l$c */
    public static final class c {
        public static final com.google.protobuf.MapEntryLite<java.lang.String, u50.C1626h> a = com.google.protobuf.MapEntryLite.newDefaultInstance(com.google.protobuf.WireFormat.FieldType.STRING, "", com.google.protobuf.WireFormat.FieldType.MESSAGE, u50.C1626h.R1());
    }

    static {
        u50.C1630l c1630l = new u50.C1630l();
        DEFAULT_INSTANCE = c1630l;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(u50.C1630l.class, c1630l);
    }

    public static u50.C1630l E1() {
        return DEFAULT_INSTANCE;
    }

    public static u50.C1630l.b I1() {
        return (u50.C1630l.b) DEFAULT_INSTANCE.createBuilder();
    }

    public static u50.C1630l.b J1(u50.C1630l prototype) {
        return (u50.C1630l.b) DEFAULT_INSTANCE.createBuilder(prototype);
    }

    public static u50.C1630l K1(java.io.InputStream input) throws java.io.IOException {
        return (u50.C1630l) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, input);
    }

    public static u50.C1630l L1(java.io.InputStream input, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (u50.C1630l) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static u50.C1630l M1(com.google.protobuf.ByteString data) throws com.google.protobuf.InvalidProtocolBufferException {
        return (u50.C1630l) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static u50.C1630l N1(com.google.protobuf.ByteString data, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.protobuf.InvalidProtocolBufferException {
        return (u50.C1630l) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static u50.C1630l P1(com.google.protobuf.CodedInputStream input) throws java.io.IOException {
        return (u50.C1630l) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static u50.C1630l Q1(com.google.protobuf.CodedInputStream input, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (u50.C1630l) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static u50.C1630l R1(java.io.InputStream input) throws java.io.IOException {
        return (u50.C1630l) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static u50.C1630l S1(java.io.InputStream input, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (u50.C1630l) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static u50.C1630l T1(java.nio.ByteBuffer data) throws com.google.protobuf.InvalidProtocolBufferException {
        return (u50.C1630l) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static u50.C1630l U1(java.nio.ByteBuffer data, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.protobuf.InvalidProtocolBufferException {
        return (u50.C1630l) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static u50.C1630l V1(byte[] data) throws com.google.protobuf.InvalidProtocolBufferException {
        return (u50.C1630l) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static u50.C1630l W1(byte[] data, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.protobuf.InvalidProtocolBufferException {
        return (u50.C1630l) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.protobuf.Parser<u50.C1630l> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // u50.InterfaceC1632n
    public u50.C1626h A(java.lang.String key) {
        key.getClass();
        com.google.protobuf.MapFieldLite<java.lang.String, u50.C1626h> mapFieldLiteG1 = G1();
        if (mapFieldLiteG1.containsKey(key)) {
            return (u50.C1626h) mapFieldLiteG1.get(key);
        }
        throw new java.lang.IllegalArgumentException();
    }

    public final java.util.Map<java.lang.String, u50.C1626h> F1() {
        return H1();
    }

    public final com.google.protobuf.MapFieldLite<java.lang.String, u50.C1626h> G1() {
        return this.flags_;
    }

    public final com.google.protobuf.MapFieldLite<java.lang.String, u50.C1626h> H1() {
        if (!this.flags_.isMutable()) {
            this.flags_ = this.flags_.mutableCopy();
        }
        return this.flags_;
    }

    @Override // u50.InterfaceC1632n
    public u50.C1626h M0(java.lang.String key, u50.C1626h defaultValue) {
        key.getClass();
        com.google.protobuf.MapFieldLite<java.lang.String, u50.C1626h> mapFieldLiteG1 = G1();
        return mapFieldLiteG1.containsKey(key) ? (u50.C1626h) mapFieldLiteG1.get(key) : defaultValue;
    }

    public final java.lang.Object dynamicMethod(com.google.protobuf.GeneratedMessageLite.MethodToInvoke method, java.lang.Object arg0, java.lang.Object arg1) {
        switch (u50.C1630l.a.a[method.ordinal()]) {
            case 1:
                return new u50.C1630l();
            case 2:
                return new u50.C1630l.b();
            case 3:
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new java.lang.Object[]{"flags_", u50.C1630l.c.a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite.DefaultInstanceBasedParser defaultInstanceBasedParser = PARSER;
                if (defaultInstanceBasedParser == null) {
                    synchronized (u50.C1630l.class) {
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

    @Override // u50.InterfaceC1632n
    @java.lang.Deprecated
    public java.util.Map<java.lang.String, u50.C1626h> getFlags() {
        return w1();
    }

    @Override // u50.InterfaceC1632n
    public boolean v1(java.lang.String key) {
        key.getClass();
        return G1().containsKey(key);
    }

    @Override // u50.InterfaceC1632n
    public java.util.Map<java.lang.String, u50.C1626h> w1() {
        return java.util.Collections.unmodifiableMap(G1());
    }

    @Override // u50.InterfaceC1632n
    public int x1() {
        return G1().size();
    }
}
