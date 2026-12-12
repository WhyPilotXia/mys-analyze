package w50;

/* renamed from: w50.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1781a extends com.google.protobuf.GeneratedMessageLite<w50.C1781a, w50.C1781a.b> implements w50.InterfaceC1786f {
    private static final w50.C1781a DEFAULT_INSTANCE;
    public static final int HOST_FIELD_NUMBER = 2;
    private static volatile com.google.protobuf.Parser<w50.C1781a> PARSER = null;
    public static final int PORT_FIELD_NUMBER = 3;
    public static final int SCHEME_FIELD_NUMBER = 1;
    private int bitField0_;
    private java.lang.String host_ = "";
    private int port_;
    private int scheme_;

    /* renamed from: w50.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C0181a {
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

    /* renamed from: w50.a$b */
    public static final class b extends com.google.protobuf.GeneratedMessageLite.Builder<w50.C1781a, w50.C1781a.b> implements w50.InterfaceC1786f {
        @Override // w50.InterfaceC1786f
        public boolean C0() {
            return ((w50.C1781a) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).C0();
        }

        @Override // w50.InterfaceC1786f
        public boolean E() {
            return ((w50.C1781a) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).E();
        }

        public w50.C1781a.b E1(com.google.protobuf.ByteString value) {
            copyOnWrite();
            ((w50.C1781a) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).f2(value);
            return this;
        }

        public w50.C1781a.b F0() {
            copyOnWrite();
            ((w50.C1781a) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).M1();
            return this;
        }

        public w50.C1781a.b F1(int value) {
            copyOnWrite();
            ((w50.C1781a) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).g2(value);
            return this;
        }

        public w50.C1781a.b G1(w50.EnumC1787g value) {
            copyOnWrite();
            ((w50.C1781a) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).h2(value);
            return this;
        }

        public w50.C1781a.b P() {
            copyOnWrite();
            ((w50.C1781a) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).K1();
            return this;
        }

        public w50.C1781a.b R0(java.lang.String value) {
            copyOnWrite();
            ((w50.C1781a) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).e2(value);
            return this;
        }

        @Override // w50.InterfaceC1786f
        public int g() {
            return ((w50.C1781a) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).g();
        }

        @Override // w50.InterfaceC1786f
        public java.lang.String getHost() {
            return ((w50.C1781a) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).getHost();
        }

        @Override // w50.InterfaceC1786f
        public w50.EnumC1787g getScheme() {
            return ((w50.C1781a) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).getScheme();
        }

        public w50.C1781a.b p0() {
            copyOnWrite();
            ((w50.C1781a) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).L1();
            return this;
        }

        @Override // w50.InterfaceC1786f
        public boolean x0() {
            return ((w50.C1781a) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).x0();
        }

        @Override // w50.InterfaceC1786f
        public com.google.protobuf.ByteString y0() {
            return ((w50.C1781a) ((com.google.protobuf.GeneratedMessageLite.Builder) this).instance).y0();
        }

        public b() {
            super(w50.C1781a.DEFAULT_INSTANCE);
        }
    }

    static {
        w50.C1781a c1781a = new w50.C1781a();
        DEFAULT_INSTANCE = c1781a;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(w50.C1781a.class, c1781a);
    }

    public static w50.C1781a N1() {
        return DEFAULT_INSTANCE;
    }

    public static w50.C1781a.b P1() {
        return (w50.C1781a.b) DEFAULT_INSTANCE.createBuilder();
    }

    public static w50.C1781a.b Q1(w50.C1781a prototype) {
        return (w50.C1781a.b) DEFAULT_INSTANCE.createBuilder(prototype);
    }

    public static w50.C1781a R1(java.io.InputStream input) throws java.io.IOException {
        return (w50.C1781a) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, input);
    }

    public static w50.C1781a S1(java.io.InputStream input, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (w50.C1781a) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static w50.C1781a T1(com.google.protobuf.ByteString data) throws com.google.protobuf.InvalidProtocolBufferException {
        return (w50.C1781a) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static w50.C1781a U1(com.google.protobuf.ByteString data, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.protobuf.InvalidProtocolBufferException {
        return (w50.C1781a) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static w50.C1781a V1(com.google.protobuf.CodedInputStream input) throws java.io.IOException {
        return (w50.C1781a) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static w50.C1781a W1(com.google.protobuf.CodedInputStream input, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (w50.C1781a) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static w50.C1781a X1(java.io.InputStream input) throws java.io.IOException {
        return (w50.C1781a) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static w50.C1781a Y1(java.io.InputStream input, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (w50.C1781a) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static w50.C1781a Z1(java.nio.ByteBuffer data) throws com.google.protobuf.InvalidProtocolBufferException {
        return (w50.C1781a) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static w50.C1781a a2(java.nio.ByteBuffer data, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.protobuf.InvalidProtocolBufferException {
        return (w50.C1781a) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static w50.C1781a c2(byte[] data) throws com.google.protobuf.InvalidProtocolBufferException {
        return (w50.C1781a) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static w50.C1781a d2(byte[] data, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.protobuf.InvalidProtocolBufferException {
        return (w50.C1781a) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.protobuf.Parser<w50.C1781a> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // w50.InterfaceC1786f
    public boolean C0() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // w50.InterfaceC1786f
    public boolean E() {
        return (this.bitField0_ & 2) != 0;
    }

    public final void K1() {
        this.bitField0_ &= -3;
        this.host_ = N1().getHost();
    }

    public final void L1() {
        this.bitField0_ &= -5;
        this.port_ = 0;
    }

    public final void M1() {
        this.bitField0_ &= -2;
        this.scheme_ = 0;
    }

    public final java.lang.Object dynamicMethod(com.google.protobuf.GeneratedMessageLite.MethodToInvoke method, java.lang.Object arg0, java.lang.Object arg1) {
        switch (w50.C1781a.C0181a.a[method.ordinal()]) {
            case 1:
                return new w50.C1781a();
            case 2:
                return new w50.C1781a.b();
            case 3:
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003င\u0002", new java.lang.Object[]{"bitField0_", "scheme_", w50.EnumC1787g.internalGetVerifier(), "host_", "port_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite.DefaultInstanceBasedParser defaultInstanceBasedParser = PARSER;
                if (defaultInstanceBasedParser == null) {
                    synchronized (w50.C1781a.class) {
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

    public final void e2(java.lang.String value) {
        value.getClass();
        this.bitField0_ |= 2;
        this.host_ = value;
    }

    public final void f2(com.google.protobuf.ByteString value) {
        this.host_ = value.toStringUtf8();
        this.bitField0_ |= 2;
    }

    @Override // w50.InterfaceC1786f
    public int g() {
        return this.port_;
    }

    public final void g2(int value) {
        this.bitField0_ |= 4;
        this.port_ = value;
    }

    @Override // w50.InterfaceC1786f
    public java.lang.String getHost() {
        return this.host_;
    }

    @Override // w50.InterfaceC1786f
    public w50.EnumC1787g getScheme() {
        w50.EnumC1787g enumC1787gForNumber = w50.EnumC1787g.forNumber(this.scheme_);
        return enumC1787gForNumber == null ? w50.EnumC1787g.DIRECT : enumC1787gForNumber;
    }

    public final void h2(w50.EnumC1787g value) {
        this.scheme_ = value.getNumber();
        this.bitField0_ |= 1;
    }

    @Override // w50.InterfaceC1786f
    public boolean x0() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // w50.InterfaceC1786f
    public com.google.protobuf.ByteString y0() {
        return com.google.protobuf.ByteString.copyFromUtf8(this.host_);
    }
}
