package V20;

/* renamed from: V20.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC0428a {
    public static final boolean f = true;
    public static final V20.AbstractC0428a[] g;
    public static final java.util.Map h = new java.util.HashMap(256);
    public final int a;
    public final java.lang.String b;
    public final int[] c;
    public int d;
    public int e;

    static {
        V20.AbstractC0428a[] abstractC0428aArr = new V20.AbstractC0428a[256];
        g = abstractC0428aArr;
        abstractC0428aArr[0] = new V20.u(0, "nop");
        abstractC0428aArr[1] = new V20.u(1, "aconst_null");
        abstractC0428aArr[2] = new V20.u(2, "iconst_m1");
        abstractC0428aArr[3] = new V20.u(3, "iconst_0");
        abstractC0428aArr[4] = new V20.u(4, "iconst_1");
        abstractC0428aArr[5] = new V20.u(5, "iconst_2");
        abstractC0428aArr[6] = new V20.u(6, "iconst_3");
        abstractC0428aArr[7] = new V20.u(7, "iconst_4");
        abstractC0428aArr[8] = new V20.u(8, "iconst_5");
        abstractC0428aArr[9] = new V20.u(9, "lconst_0");
        abstractC0428aArr[10] = new V20.u(10, "lconst_1");
        abstractC0428aArr[11] = new V20.u(11, "fconst_0");
        abstractC0428aArr[12] = new V20.u(12, "fconst_1");
        abstractC0428aArr[13] = new V20.u(13, "fconst_2");
        abstractC0428aArr[14] = new V20.u(14, "dconst_0");
        abstractC0428aArr[15] = new V20.u(15, "dconst_1");
        abstractC0428aArr[16] = new V20.C0429b(16, "bipush", new int[]{16, -1});
        abstractC0428aArr[17] = new V20.w(17, "sipush", new int[]{17, -1, -1});
        abstractC0428aArr[18] = new V20.y(18, "ldc", new int[]{18, -1});
        abstractC0428aArr[19] = new V20.y(19, "ldc_w", new int[]{19, -1, -1}, true);
        abstractC0428aArr[20] = new V20.n(20, "ldc2_w", new int[]{20, -1, -1});
        abstractC0428aArr[21] = new V20.m(21, "iload", new int[]{21, -1});
        abstractC0428aArr[22] = new V20.m(22, "lload", new int[]{22, -1});
        abstractC0428aArr[23] = new V20.m(23, "fload", new int[]{23, -1});
        abstractC0428aArr[24] = new V20.m(24, "dload", new int[]{24, -1});
        abstractC0428aArr[25] = new V20.m(25, "aload", new int[]{25, -1});
        abstractC0428aArr[26] = new V20.u(26, "iload_0");
        abstractC0428aArr[27] = new V20.u(27, "iload_1");
        abstractC0428aArr[28] = new V20.u(28, "iload_2");
        abstractC0428aArr[29] = new V20.u(29, "iload_3");
        abstractC0428aArr[30] = new V20.u(30, "lload_0");
        abstractC0428aArr[31] = new V20.u(31, "lload_1");
        abstractC0428aArr[32] = new V20.u(32, "lload_2");
        abstractC0428aArr[33] = new V20.u(33, "lload_3");
        abstractC0428aArr[34] = new V20.u(34, "fload_0");
        abstractC0428aArr[35] = new V20.u(35, "fload_1");
        abstractC0428aArr[36] = new V20.u(36, "fload_2");
        abstractC0428aArr[37] = new V20.u(37, "fload_3");
        abstractC0428aArr[38] = new V20.u(38, "dload_0");
        abstractC0428aArr[39] = new V20.u(39, "dload_1");
        abstractC0428aArr[40] = new V20.u(40, "dload_2");
        abstractC0428aArr[41] = new V20.u(41, "dload_3");
        abstractC0428aArr[42] = new V20.u(42, "aload_0");
        abstractC0428aArr[43] = new V20.u(43, "aload_1");
        abstractC0428aArr[44] = new V20.u(44, "aload_2");
        abstractC0428aArr[45] = new V20.u(45, "aload_3");
        abstractC0428aArr[46] = new V20.u(46, "iaload");
        abstractC0428aArr[47] = new V20.u(47, "laload");
        abstractC0428aArr[48] = new V20.u(48, "faload");
        abstractC0428aArr[49] = new V20.u(49, "daload");
        abstractC0428aArr[50] = new V20.u(50, "aaload");
        abstractC0428aArr[51] = new V20.u(51, "baload");
        abstractC0428aArr[52] = new V20.u(52, "caload");
        abstractC0428aArr[53] = new V20.u(53, "saload");
        abstractC0428aArr[54] = new V20.m(54, "istore", new int[]{54, -1});
        abstractC0428aArr[55] = new V20.m(55, "lstore", new int[]{55, -1});
        abstractC0428aArr[56] = new V20.m(56, "fstore", new int[]{56, -1});
        abstractC0428aArr[57] = new V20.m(57, "dstore", new int[]{57, -1});
        abstractC0428aArr[58] = new V20.m(58, "astore", new int[]{58, -1});
        abstractC0428aArr[59] = new V20.u(59, "istore_0");
        abstractC0428aArr[60] = new V20.u(60, "istore_1");
        abstractC0428aArr[61] = new V20.u(61, "istore_2");
        abstractC0428aArr[62] = new V20.u(62, "istore_3");
        abstractC0428aArr[63] = new V20.u(63, "lstore_0");
        abstractC0428aArr[64] = new V20.u(64, "lstore_1");
        abstractC0428aArr[65] = new V20.u(65, "lstore_2");
        abstractC0428aArr[66] = new V20.u(66, "lstore_3");
        abstractC0428aArr[67] = new V20.u(67, "fstore_0");
        abstractC0428aArr[68] = new V20.u(68, "fstore_1");
        abstractC0428aArr[69] = new V20.u(69, "fstore_2");
        abstractC0428aArr[70] = new V20.u(70, "fstore_3");
        abstractC0428aArr[71] = new V20.u(71, "dstore_0");
        abstractC0428aArr[72] = new V20.u(72, "dstore_1");
        abstractC0428aArr[73] = new V20.u(73, "dstore_2");
        abstractC0428aArr[74] = new V20.u(74, "dstore_3");
        abstractC0428aArr[75] = new V20.u(75, "astore_0");
        abstractC0428aArr[76] = new V20.u(76, "astore_1");
        abstractC0428aArr[77] = new V20.u(77, "astore_2");
        abstractC0428aArr[78] = new V20.u(78, "astore_3");
        abstractC0428aArr[79] = new V20.u(79, "iastore");
        abstractC0428aArr[80] = new V20.u(80, "lastore");
        abstractC0428aArr[81] = new V20.u(81, "fastore");
        abstractC0428aArr[82] = new V20.u(82, "dastore");
        abstractC0428aArr[83] = new V20.u(83, "aastore");
        abstractC0428aArr[84] = new V20.u(84, "bastore");
        abstractC0428aArr[85] = new V20.u(85, "castore");
        abstractC0428aArr[86] = new V20.u(86, "sastore");
        abstractC0428aArr[87] = new V20.u(87, "pop");
        abstractC0428aArr[88] = new V20.u(88, "pop2");
        abstractC0428aArr[89] = new V20.u(89, "dup");
        abstractC0428aArr[90] = new V20.u(90, "dup_x1");
        abstractC0428aArr[91] = new V20.u(91, "dup_x2");
        abstractC0428aArr[92] = new V20.u(92, "dup2");
        abstractC0428aArr[93] = new V20.u(93, "dup2_x1");
        abstractC0428aArr[94] = new V20.u(94, "dup2_x2");
        abstractC0428aArr[95] = new V20.u(95, "swap");
        abstractC0428aArr[96] = new V20.u(96, "iadd");
        abstractC0428aArr[97] = new V20.u(97, "ladd");
        abstractC0428aArr[98] = new V20.u(98, "fadd");
        abstractC0428aArr[99] = new V20.u(99, "dadd");
        abstractC0428aArr[100] = new V20.u(100, "isub");
        abstractC0428aArr[101] = new V20.u(101, "lsub");
        abstractC0428aArr[102] = new V20.u(102, "fsub");
        abstractC0428aArr[103] = new V20.u(103, "dsub");
        abstractC0428aArr[104] = new V20.u(104, "imul");
        abstractC0428aArr[105] = new V20.u(com.mihoyo.platform.utilities.permissions.XPermissionUtils.CODE_CAMERA, "lmul");
        abstractC0428aArr[106] = new V20.u(106, "fmul");
        abstractC0428aArr[107] = new V20.u(107, "dmul");
        abstractC0428aArr[108] = new V20.u(108, "idiv");
        abstractC0428aArr[109] = new V20.u(109, "ldiv");
        abstractC0428aArr[110] = new V20.u(110, "fdiv");
        abstractC0428aArr[111] = new V20.u(111, "ddiv");
        abstractC0428aArr[112] = new V20.u(I20.e.y, "irem");
        abstractC0428aArr[113] = new V20.u(113, "lrem");
        abstractC0428aArr[114] = new V20.u(114, "frem");
        abstractC0428aArr[115] = new V20.u(115, "drem");
        abstractC0428aArr[116] = new V20.u(116, "");
        abstractC0428aArr[117] = new V20.u(117, "lneg");
        abstractC0428aArr[118] = new V20.u(118, "fneg");
        abstractC0428aArr[119] = new V20.u(119, "dneg");
        abstractC0428aArr[120] = new V20.u(F20.a.e, "ishl");
        abstractC0428aArr[121] = new V20.u(121, "lshl");
        abstractC0428aArr[122] = new V20.u(122, "ishr");
        abstractC0428aArr[123] = new V20.u(123, "lshr");
        abstractC0428aArr[124] = new V20.u(124, "iushr");
        abstractC0428aArr[125] = new V20.u(125, "lushr");
        abstractC0428aArr[126] = new V20.u(U50.C0402m0.m, "iand");
        abstractC0428aArr[127] = new V20.u(127, "land");
        abstractC0428aArr[128] = new V20.u(128, "ior");
        abstractC0428aArr[129] = new V20.u(M60.a.l, "lor");
        abstractC0428aArr[130] = new V20.u(M60.a.m, "ixor");
        abstractC0428aArr[131] = new V20.u(131, "lxor");
        abstractC0428aArr[132] = new V20.C0436i(132, "iinc", new int[]{132, -1, -1});
        abstractC0428aArr[133] = new V20.u(133, "i2l");
        abstractC0428aArr[134] = new V20.u(134, "i2f");
        abstractC0428aArr[135] = new V20.u(135, "i2d");
        abstractC0428aArr[136] = new V20.u(136, "l2i");
        abstractC0428aArr[137] = new V20.u(137, "l2f");
        abstractC0428aArr[138] = new V20.u(138, "l2d");
        abstractC0428aArr[139] = new V20.u(139, "f2i");
        abstractC0428aArr[140] = new V20.u(140, "f2l");
        abstractC0428aArr[141] = new V20.u(141, "f2d");
        abstractC0428aArr[142] = new V20.u(142, "d2i");
        abstractC0428aArr[143] = new V20.u(n50.C1207b.c, "d2l");
        abstractC0428aArr[144] = new V20.u(144, "d2f");
        abstractC0428aArr[145] = new V20.u(145, "i2b");
        abstractC0428aArr[146] = new V20.u(146, "i2c");
        abstractC0428aArr[147] = new V20.u(147, "i2s");
        abstractC0428aArr[148] = new V20.u(A20.i.m0, "lcmp");
        abstractC0428aArr[149] = new V20.u(149, "fcmpl");
        abstractC0428aArr[150] = new V20.u(S20.O.N, "fcmpg");
        abstractC0428aArr[151] = new V20.u(151, "dcmpl");
        abstractC0428aArr[152] = new V20.u(152, "dcmpg");
        abstractC0428aArr[153] = new V20.l(153, "ifeq", new int[]{153, -1, -1});
        abstractC0428aArr[154] = new V20.l(154, "ifne", new int[]{154, -1, -1});
        abstractC0428aArr[155] = new V20.l(A20.i.x0, "iflt", new int[]{A20.i.x0, -1, -1});
        abstractC0428aArr[156] = new V20.l(F20.a.h, "ifge", new int[]{F20.a.h, -1, -1});
        abstractC0428aArr[157] = new V20.l(P20.a.s, "ifgt", new int[]{P20.a.s, -1, -1});
        abstractC0428aArr[158] = new V20.l(158, "ifle", new int[]{158, -1, -1});
        abstractC0428aArr[159] = new V20.l(159, "if_icmpeq", new int[]{159, -1, -1});
        abstractC0428aArr[160] = new V20.l(160, "if_icmpne", new int[]{160, -1, -1});
        abstractC0428aArr[161] = new V20.l(161, "if_icmplt", new int[]{161, -1, -1});
        abstractC0428aArr[162] = new V20.l(162, "if_icmpge", new int[]{162, -1, -1});
        abstractC0428aArr[163] = new V20.l(163, "if_icmpgt", new int[]{163, -1, -1});
        abstractC0428aArr[164] = new V20.l(164, "if_icmple", new int[]{164, -1, -1});
        abstractC0428aArr[165] = new V20.l(165, "if_acmpeq", new int[]{165, -1, -1});
        abstractC0428aArr[166] = new V20.l(166, "if_acmpne", new int[]{166, -1, -1});
        abstractC0428aArr[167] = new V20.l(167, "goto", new int[]{167, -1, -1});
        abstractC0428aArr[168] = new V20.l(168, "jsr", new int[]{168, -1, -1});
        abstractC0428aArr[169] = new V20.m(169, "ret", new int[]{169, -1});
        abstractC0428aArr[170] = new V20.D(S20.C0323f.O, "tableswitch");
        abstractC0428aArr[171] = new V20.o(S20.C0323f.Q, "lookupswitch");
        abstractC0428aArr[172] = new V20.u(172, "ireturn");
        abstractC0428aArr[173] = new V20.u(173, "lreturn");
        abstractC0428aArr[174] = new V20.u(174, "freturn");
        abstractC0428aArr[175] = new V20.u(175, "dreturn");
        abstractC0428aArr[176] = new V20.u(176, "areturn");
        abstractC0428aArr[177] = new V20.u(177, "return");
        abstractC0428aArr[178] = new V20.C0433f(178, "getstatic", new int[]{178, -1, -1});
        abstractC0428aArr[179] = new V20.C0433f(179, "putstatic", new int[]{179, -1, -1});
        abstractC0428aArr[180] = new V20.C0433f(180, "getfield", new int[]{180, -1, -1});
        abstractC0428aArr[181] = new V20.C0433f(181, "putfield", new int[]{181, -1, -1});
        abstractC0428aArr[182] = new V20.p(182, "invokevirtual", new int[]{182, -1, -1});
        abstractC0428aArr[183] = new V20.p(183, "invokespecial", new int[]{183, -1, -1});
        abstractC0428aArr[184] = new V20.p(184, "invokestatic", new int[]{184, -1, -1});
        abstractC0428aArr[185] = new V20.C0435h(S20.C0323f.N, "invokeinterface", new int[]{S20.C0323f.N, -1, -1, -1, 0});
        abstractC0428aArr[186] = new V20.u(186, "xxxunusedxxx");
        abstractC0428aArr[187] = new V20.s(187, "new", new int[]{187, -1, -1});
        abstractC0428aArr[188] = new V20.C0429b(188, "newarray", new int[]{188, -1});
        abstractC0428aArr[189] = new V20.C0430c(189, "anewarray", new int[]{189, -1, -1});
        abstractC0428aArr[190] = new V20.u(190, "arraylength");
        abstractC0428aArr[191] = new V20.u(191, "athrow");
        abstractC0428aArr[192] = new V20.C0430c(192, "checkcast", new int[]{192, -1, -1});
        abstractC0428aArr[193] = new V20.C0430c(M60.a.q, "instanceof", new int[]{M60.a.q, -1, -1});
        abstractC0428aArr[194] = new V20.u(M60.a.r, "monitorenter");
        abstractC0428aArr[195] = new V20.u(M60.a.s, "monitorexit");
        abstractC0428aArr[196] = new V20.I(196, "wide");
        abstractC0428aArr[197] = new V20.q(S20.C0323f.K, "multianewarray", new int[]{S20.C0323f.K, -1, -1, -1});
        abstractC0428aArr[198] = new V20.l(198, "ifnull", new int[]{198, -1, -1});
        abstractC0428aArr[199] = new V20.l(199, "ifnonnull", new int[]{199, -1, -1});
        abstractC0428aArr[200] = new V20.l(200, "goto_w", new int[]{200, -1, -1, -1, -1}, true);
        abstractC0428aArr[201] = new V20.l(P30.A.e, "jsr_w", new int[]{P30.A.e, -1, -1, -1, -1}, true);
        abstractC0428aArr[202] = new V20.E(P30.A.f, "getstatic_this", new int[]{178, -1, -1});
        abstractC0428aArr[203] = new V20.E(203, "putstatic_this", new int[]{179, -1, -1});
        abstractC0428aArr[204] = new V20.E(P30.A.h, "getfield_this", new int[]{180, -1, -1});
        abstractC0428aArr[205] = new V20.E(P30.A.i, "putfield_this", new int[]{181, -1, -1});
        abstractC0428aArr[206] = new V20.G(P30.A.j, "invokevirtual_this", new int[]{182, -1, -1});
        abstractC0428aArr[207] = new V20.G(P30.A.k, "invokespecial_this", new int[]{183, -1, -1});
        abstractC0428aArr[208] = new V20.G(208, "invokestatic_this", new int[]{184, -1, -1});
        abstractC0428aArr[209] = new V20.E(209, "aload_0_getstatic_this", new int[]{42, 178, -1, -1});
        abstractC0428aArr[210] = new V20.E(210, "aload_0_putstatic_this", new int[]{42, 179, -1, -1});
        abstractC0428aArr[211] = new V20.E(211, "aload_0_getfield_this", new int[]{42, 180, -1, -1});
        abstractC0428aArr[212] = new V20.E(212, "aload_0_putfield_this", new int[]{42, 181, -1, -1});
        abstractC0428aArr[213] = new V20.G(213, "aload_0_invokevirtual_this", new int[]{42, 182, -1, -1});
        abstractC0428aArr[214] = new V20.G(214, "aload_0_invokespecial_this", new int[]{42, 183, -1, -1});
        abstractC0428aArr[215] = new V20.G(215, "aload_0_invokestatic_this", new int[]{42, 184, -1, -1});
        abstractC0428aArr[216] = new V20.z(216, "getstatic_super", new int[]{178, -1, -1});
        abstractC0428aArr[217] = new V20.z(217, "putstatic_super", new int[]{179, -1, -1});
        abstractC0428aArr[218] = new V20.z(F20.a.i, "getfield_super", new int[]{180, -1, -1});
        abstractC0428aArr[219] = new V20.z(219, "putfield_super", new int[]{181, -1, -1});
        abstractC0428aArr[220] = new V20.B(220, "invokevirtual_super", new int[]{182, -1, -1});
        abstractC0428aArr[221] = new V20.B(221, "invokespecial_super", new int[]{183, -1, -1});
        abstractC0428aArr[222] = new V20.B(222, "invokestatic_super", new int[]{184, -1, -1});
        abstractC0428aArr[223] = new V20.z(223, "aload_0_getstatic_super", new int[]{42, 178, -1, -1});
        abstractC0428aArr[224] = new V20.z(224, "aload_0_putstatic_super", new int[]{42, 179, -1, -1});
        abstractC0428aArr[225] = new V20.z(225, "aload_0_getfield_super", new int[]{42, 180, -1, -1});
        abstractC0428aArr[226] = new V20.z(226, "aload_0_putfield_super", new int[]{42, 181, -1, -1});
        abstractC0428aArr[227] = new V20.B(227, "aload_0_invokevirtual_super", new int[]{42, 182, -1, -1});
        abstractC0428aArr[228] = new V20.B(228, "aload_0_invokespecial_super", new int[]{42, 183, -1, -1});
        abstractC0428aArr[229] = new V20.B(229, "aload_0_invokestatic_super", new int[]{42, 184, -1, -1});
        abstractC0428aArr[230] = new V20.F(230, "invokespecial_this_init", new int[]{183, -1, -1});
        abstractC0428aArr[231] = new V20.A(231, "invokespecial_super_init", new int[]{183, -1, -1});
        abstractC0428aArr[232] = new V20.t(232, "invokespecial_new_init", new int[]{183, -1, -1});
        abstractC0428aArr[233] = new V20.r(233, "cldc", new int[]{18, -1});
        abstractC0428aArr[234] = new V20.k(v20.C1643b.j, "ildc", new int[]{18, -1});
        abstractC0428aArr[235] = new V20.C0434g(235, "fldc", new int[]{18, -1});
        abstractC0428aArr[236] = new V20.r(236, "cldc_w", new int[]{19, -1, -1}, true);
        abstractC0428aArr[237] = new V20.k(237, "ildc_w", new int[]{19, -1, -1}, true);
        abstractC0428aArr[238] = new V20.C0434g(238, "fldc_w", new int[]{19, -1, -1}, true);
        abstractC0428aArr[239] = new V20.C0432e(239, "dldc2_w", new int[]{20, -1, -1});
        abstractC0428aArr[254] = new V20.u(254, "impdep1");
        abstractC0428aArr[255] = new V20.u(255, "impdep2");
        int i = 0;
        while (true) {
            V20.AbstractC0428a[] abstractC0428aArr2 = g;
            if (i >= abstractC0428aArr2.length) {
                return;
            }
            V20.AbstractC0428a abstractC0428a = abstractC0428aArr2[i];
            if (abstractC0428a != null) {
                h.put(abstractC0428a.e(), abstractC0428a);
            }
            i++;
        }
    }

    public AbstractC0428a(int i, java.lang.String str) {
        this(i, str, new int[]{i});
    }

    public static V20.AbstractC0428a d(int i) {
        return g[i];
    }

    public void a() {
        int i = -1;
        this.d = -1;
        this.e = -1;
        int length = 0;
        while (true) {
            int[] iArr = this.c;
            if (length >= iArr.length) {
                break;
            }
            if (iArr[length] < 0) {
                this.d = length;
                length = iArr.length;
            } else {
                length++;
            }
        }
        int i2 = this.d;
        if (i2 == -1) {
            return;
        }
        while (true) {
            int[] iArr2 = this.c;
            if (i2 >= iArr2.length) {
                break;
            }
            if (iArr2[i2] < 0) {
                i = i2;
            }
            i2++;
        }
        int i3 = i - this.d;
        if (i3 < 0) {
            throw new java.lang.Error("Logic error: not finding rewrite operands correctly");
        }
        this.e = i3 + 1;
    }

    public int b() {
        return this.d;
    }

    public void c(U20.C0362e c0362e, U20.C c) {
    }

    public java.lang.String e() {
        return this.b;
    }

    public int f() {
        return this.a;
    }

    public int[] g() {
        return this.c;
    }

    public int[] h() {
        int[] iArr = this.c;
        int[] iArr2 = new int[iArr.length];
        java.lang.System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    public boolean i() {
        int[] iArr = this.c;
        return iArr.length > 1 && iArr[0] == 42 && iArr[1] > 0;
    }

    public boolean j() {
        return false;
    }

    public boolean k() {
        return false;
    }

    public int l() {
        return this.e;
    }

    public abstract void m(U20.C0362e c0362e, U20.O o, int i);

    public java.lang.String toString() {
        return getClass().getName() + "(" + e() + ")";
    }

    public AbstractC0428a(int i, java.lang.String str, int[] iArr) {
        this.a = i;
        this.b = str;
        this.c = iArr;
        a();
    }
}
