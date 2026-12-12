package w50;

/* renamed from: w50.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1783c extends com.google.protobuf.GeneratedMessageLite<w50.C1783c, w50.C1783c.b> implements w50.InterfaceC1785e {
    private static final w50.C1783c DEFAULT_INSTANCE;
    private static volatile com.google.protobuf.Parser<w50.C1783c> PARSER = null;
    public static final int PROXIES_FIELD_NUMBER = 1;
    private com.google.protobuf.Internal.ProtobufList<w50.C1781a> proxies_ = com.google.protobuf.GeneratedMessageLite.emptyProtobufList();

    /* renamed from: w50.c$a */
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

    /* renamed from: w50.c$b */
    public static final class b extends com.google.protobuf.GeneratedMessageLite.Builder<w50.C1783c, w50.C1783c.b> implements w50.InterfaceC1785e {
        public w50.C1783c.b E1(w50.C1781a value) {
            copyOnWrite();
            ((w50.C1783c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).L1(value);
            return this;
        }

        public w50.C1783c.b F0(int index, w50.C1781a value) {
            copyOnWrite();
            ((w50.C1783c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).K1(index, value);
            return this;
        }

        public w50.C1783c.b F1() {
            copyOnWrite();
            ((w50.C1783c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).M1();
            return this;
        }

        public w50.C1783c.b G1(int index) {
            copyOnWrite();
            ((w50.C1783c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).h2(index);
            return this;
        }

        public w50.C1783c.b H1(int index, w50.C1781a.b builderForValue) {
            copyOnWrite();
            ((w50.C1783c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).i2(index, (w50.C1781a) builderForValue.build());
            return this;
        }

        public w50.C1783c.b I1(int index, w50.C1781a value) {
            copyOnWrite();
            ((w50.C1783c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).i2(index, value);
            return this;
        }

        public w50.C1783c.b P(java.lang.Iterable<? extends w50.C1781a> values) {
            copyOnWrite();
            ((w50.C1783c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).J1(values);
            return this;
        }

        public w50.C1783c.b R0(w50.C1781a.b builderForValue) {
            copyOnWrite();
            ((w50.C1783c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).L1((w50.C1781a) builderForValue.build());
            return this;
        }

        @Override // w50.InterfaceC1785e
        public int T0() {
            return ((w50.C1783c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).T0();
        }

        public w50.C1783c.b p0(int index, w50.C1781a.b builderForValue) {
            copyOnWrite();
            ((w50.C1783c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).K1(index, (w50.C1781a) builderForValue.build());
            return this;
        }

        @Override // w50.InterfaceC1785e
        public w50.C1781a w0(int index) {
            return ((w50.C1783c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).w0(index);
        }

        @Override // w50.InterfaceC1785e
        public java.util.List<w50.C1781a> x() {
            return java.util.Collections.unmodifiableList(((w50.C1783c) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).x());
        }

        public b() {
            super(w50.C1783c.DEFAULT_INSTANCE);
        }
    }

    static {
        w50.C1783c c1783c = new w50.C1783c();
        DEFAULT_INSTANCE = c1783c;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(w50.C1783c.class, c1783c);
    }

    public static w50.C1783c P1() {
        return DEFAULT_INSTANCE;
    }

    public static w50.C1783c.b S1() {
        return (w50.C1783c.b) DEFAULT_INSTANCE.createBuilder();
    }

    public static w50.C1783c.b T1(w50.C1783c prototype) {
        return (w50.C1783c.b) DEFAULT_INSTANCE.createBuilder(prototype);
    }

    public static w50.C1783c U1(java.io.InputStream input) throws java.io.IOException {
        return (w50.C1783c) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, input);
    }

    public static w50.C1783c V1(java.io.InputStream input, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (w50.C1783c) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static w50.C1783c W1(com.google.protobuf.ByteString data) throws com.google.protobuf.InvalidProtocolBufferException {
        return (w50.C1783c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static w50.C1783c X1(com.google.protobuf.ByteString data, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.protobuf.InvalidProtocolBufferException {
        return (w50.C1783c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static w50.C1783c Y1(com.google.protobuf.CodedInputStream input) throws java.io.IOException {
        return (w50.C1783c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static w50.C1783c Z1(com.google.protobuf.CodedInputStream input, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (w50.C1783c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static w50.C1783c a2(java.io.InputStream input) throws java.io.IOException {
        return (w50.C1783c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static w50.C1783c c2(java.io.InputStream input, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (w50.C1783c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static w50.C1783c d2(java.nio.ByteBuffer data) throws com.google.protobuf.InvalidProtocolBufferException {
        return (w50.C1783c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static w50.C1783c e2(java.nio.ByteBuffer data, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.protobuf.InvalidProtocolBufferException {
        return (w50.C1783c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static w50.C1783c f2(byte[] data) throws com.google.protobuf.InvalidProtocolBufferException {
        return (w50.C1783c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static w50.C1783c g2(byte[] data, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.protobuf.InvalidProtocolBufferException {
        return (w50.C1783c) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.protobuf.Parser<w50.C1783c> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    public final void J1(java.lang.Iterable<? extends w50.C1781a> values) {
        N1();
        com.google.protobuf.AbstractMessageLite.addAll(values, this.proxies_);
    }

    public final void K1(int index, w50.C1781a value) {
        value.getClass();
        N1();
        this.proxies_.add(index, value);
    }

    public final void L1(w50.C1781a value) {
        value.getClass();
        N1();
        this.proxies_.add(value);
    }

    public final void M1() {
        this.proxies_ = com.google.protobuf.GeneratedMessageLite.emptyProtobufList();
    }

    public final void N1() {
        com.google.protobuf.Internal.ProtobufList<w50.C1781a> protobufList = this.proxies_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.proxies_ = com.google.protobuf.GeneratedMessageLite.mutableCopy(protobufList);
    }

    public w50.InterfaceC1786f Q1(int index) {
        return (w50.InterfaceC1786f) this.proxies_.get(index);
    }

    public java.util.List<? extends w50.InterfaceC1786f> R1() {
        return this.proxies_;
    }

    @Override // w50.InterfaceC1785e
    public int T0() {
        return this.proxies_.size();
    }

    public final java.lang.Object dynamicMethod(com.google.protobuf.GeneratedMessageLite.MethodToInvoke method, java.lang.Object arg0, java.lang.Object arg1) {
        switch (w50.C1783c.a.a[method.ordinal()]) {
            case 1:
                return new w50.C1783c();
            case 2:
                return new w50.C1783c.b();
            case 3:
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new java.lang.Object[]{"proxies_", w50.C1781a.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite.DefaultInstanceBasedParser defaultInstanceBasedParser = PARSER;
                if (defaultInstanceBasedParser == null) {
                    synchronized (w50.C1783c.class) {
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

    public final void h2(int index) {
        N1();
        this.proxies_.remove(index);
    }

    public final void i2(int index, w50.C1781a value) {
        value.getClass();
        N1();
        this.proxies_.set(index, value);
    }

    @Override // w50.InterfaceC1785e
    public w50.C1781a w0(int index) {
        return (w50.C1781a) this.proxies_.get(index);
    }

    @Override // w50.InterfaceC1785e
    public java.util.List<w50.C1781a> x() {
        return this.proxies_;
    }
}
