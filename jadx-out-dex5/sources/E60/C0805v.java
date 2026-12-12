package e60;

/* renamed from: e60.v, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0805v {
    public static final java.lang.String A = "stash";
    public static final java.lang.String A0 = "diff";
    public static final java.lang.String B = "refs/heads/";
    public static final java.lang.String B0 = "binary";
    public static final java.lang.String C = "refs/remotes/";
    public static final java.lang.String C0 = "MERGE_MSG";
    public static final java.lang.String D = "refs/tags/";
    public static final java.lang.String D0 = "MERGE_HEAD";
    public static final java.lang.String E = "refs/notes/";
    public static final java.lang.String E0 = "CHERRY_PICK_HEAD";
    public static final java.lang.String F = "refs/notes/commits";
    public static final java.lang.String F0 = "SQUASH_MSG";
    public static final java.lang.String G = "refs/";
    public static final java.lang.String G0 = "REVERT_HEAD";
    public static final java.lang.String H = "refs/stash";
    public static final java.lang.String H0 = "ORIG_HEAD";
    public static final java.lang.String I = "logs";
    public static final java.lang.String I0 = "COMMIT_EDITMSG";
    public static final java.lang.String J = "objects";
    public static final e60.M J0;
    public static final java.lang.String K = "reftable";
    public static final e60.M K0;
    public static final java.lang.String L = "tables.list";
    public static final java.lang.String L0 = ".lock";
    public static final java.lang.String M = "info/refs";
    public static final java.lang.String N = "info/alternates";
    public static final java.lang.String O = "info/http-alternates";
    public static final java.lang.String P = "packed-refs";
    public static final java.lang.String Q = "info/exclude";
    public static final java.lang.String R = "info/attributes";
    public static final java.lang.String S = "user.dir";
    public static final java.lang.String T = "user.name";
    public static final java.lang.String U = "GIT_AUTHOR_NAME";
    public static final java.lang.String V = "GIT_AUTHOR_EMAIL";
    public static final java.lang.String W = "GIT_COMMITTER_NAME";
    public static final java.lang.String X = "GIT_COMMITTER_EMAIL";
    public static final java.lang.String Y = "GIT_CONFIG_NOSYSTEM";
    public static final java.lang.String Z = "XDG_CONFIG_HOME";
    public static final java.lang.String a = "SHA-1";
    public static final java.lang.String a0 = "GIT_CEILING_DIRECTORIES";
    public static final int b = 20;
    public static final java.lang.String b0 = "GIT_DIR";
    public static final int c = 40;
    public static final java.lang.String c0 = "GIT_WORK_TREE";
    public static final java.lang.String d = "HEAD";
    public static final java.lang.String d0 = "GIT_INDEX_FILE";
    public static final java.lang.String e = "FETCH_HEAD";
    public static final java.lang.String e0 = "GIT_OBJECT_DIRECTORY";
    public static final java.lang.String f = "commit";
    public static final java.lang.String f0 = "GIT_ALTERNATE_OBJECT_DIRECTORIES";
    public static final java.lang.String g0 = "unknown-user";
    public static final java.lang.String h0 = "Signed-off-by: ";
    public static final java.lang.String i0 = ".gitignore";
    public static final java.lang.String j0 = "origin";
    public static final java.lang.String k0 = ".git";
    public static final java.lang.String l0 = "config";
    public static final java.lang.String m0 = ".git";
    public static final int n = -1;
    public static final java.lang.String n0 = ".bundle";
    public static final int o = 0;
    public static final java.lang.String o0 = ".gitattributes";
    public static final int p = 1;
    public static final java.lang.String p0 = "filter";
    public static final int q = 2;
    public static final java.lang.String q0 = "clean";
    public static final int r = 3;
    public static final java.lang.String r0 = "smudge";
    public static final int s = 4;
    public static final java.lang.String s0 = "jgit://builtin/";
    public static final int t = 5;
    public static final java.lang.String t0 = ".gitignore";
    public static final int u = 6;
    public static final java.lang.String u0 = ".gitmodules";
    public static final int v = 7;
    public static final java.lang.String v0 = "shallow";
    public static final java.lang.String w0 = "gitdir: ";

    @java.lang.Deprecated
    public static final java.nio.charset.Charset x;
    public static final java.lang.String x0 = "modules";

    @java.lang.Deprecated
    public static final java.lang.String y;
    public static final java.lang.String y0 = "hooks";
    public static final java.lang.String z = "master";
    public static final java.lang.String z0 = "merge";
    public static final byte[] j = d("commit");
    public static final java.lang.String g = "blob";
    public static final byte[] k = d(g);
    public static final java.lang.String h = "tree";
    public static final byte[] l = d(h);
    public static final java.lang.String i = "tag";
    public static final byte[] m = d(i);
    public static final byte[] w = {80, 65, 67, A20.i.a1};

    static {
        if (20 != f().getDigestLength()) {
            throw new java.lang.LinkageError(P50.a.d().i5);
        }
        java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.UTF_8;
        x = charset;
        y = charset.name();
        J0 = e60.M.J0("e69de29bb2d1d6434b8b29ae775ad8c2e48c5391");
        K0 = e60.M.J0("4b825dc642cb6eb9a060e54bf8d69288fbee4904");
    }

    public static int a(e60.AbstractC0782b abstractC0782b, byte[] bArr, byte b2, v60.H h2) throws H50.C0247h {
        try {
            int i2 = h2.a;
            byte b3 = bArr[i2];
            if (b3 == 98) {
                if (bArr[i2 + 1] != 108 || bArr[i2 + 2] != 111 || bArr[i2 + 3] != 98 || bArr[i2 + 4] != b2) {
                    throw new H50.C0247h(abstractC0782b, P50.a.d().i2);
                }
                h2.a = i2 + 5;
                return 3;
            }
            if (b3 == 99) {
                if (bArr[i2 + 1] != 111 || bArr[i2 + 2] != 109 || bArr[i2 + 3] != 109 || bArr[i2 + 4] != 105 || bArr[i2 + 5] != 116 || bArr[i2 + 6] != b2) {
                    throw new H50.C0247h(abstractC0782b, P50.a.d().i2);
                }
                h2.a = i2 + 7;
                return 1;
            }
            if (b3 != 116) {
                throw new H50.C0247h(abstractC0782b, P50.a.d().i2);
            }
            byte b4 = bArr[i2 + 1];
            if (b4 == 97) {
                if (bArr[i2 + 2] != 103 || bArr[i2 + 3] != b2) {
                    throw new H50.C0247h(abstractC0782b, P50.a.d().i2);
                }
                h2.a = i2 + 4;
                return 4;
            }
            if (b4 != 114) {
                throw new H50.C0247h(abstractC0782b, P50.a.d().i2);
            }
            if (bArr[i2 + 2] != 101 || bArr[i2 + 3] != 101 || bArr[i2 + 4] != b2) {
                throw new H50.C0247h(abstractC0782b, P50.a.d().i2);
            }
            h2.a = i2 + 5;
            return 2;
        } catch (java.lang.ArrayIndexOutOfBoundsException e2) {
            H50.C0247h c0247h = new H50.C0247h(abstractC0782b, P50.a.d().i2);
            c0247h.initCause(e2);
            throw c0247h;
        }
    }

    public static byte[] b(java.lang.String str) {
        java.nio.ByteBuffer byteBufferEncode = java.nio.charset.StandardCharsets.UTF_8.encode(str);
        int iLimit = byteBufferEncode.limit();
        if (byteBufferEncode.hasArray() && byteBufferEncode.arrayOffset() == 0) {
            byte[] bArrArray = byteBufferEncode.array();
            if (bArrArray.length == iLimit) {
                return bArrArray;
            }
        }
        byte[] bArr = new byte[iLimit];
        byteBufferEncode.get(bArr);
        return bArr;
    }

    public static byte[] c(long j2) {
        return d(java.lang.Long.toString(j2));
    }

    public static byte[] d(java.lang.String str) {
        int length = str.length();
        byte[] bArr = new byte[length];
        for (int i2 = length - 1; i2 >= 0; i2--) {
            char cCharAt = str.charAt(i2);
            if (cCharAt > 127) {
                throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().c8, str));
            }
            bArr[i2] = (byte) cCharAt;
        }
        return bArr;
    }

    public static byte[] e(int i2) {
        if (i2 == 1) {
            return j;
        }
        if (i2 == 2) {
            return l;
        }
        if (i2 == 3) {
            return k;
        }
        if (i2 == 4) {
            return m;
        }
        throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().F, java.lang.Integer.valueOf(i2)));
    }

    public static java.security.MessageDigest f() {
        try {
            return java.security.MessageDigest.getInstance(a);
        } catch (java.security.NoSuchAlgorithmException e2) {
            throw new java.lang.RuntimeException(java.text.MessageFormat.format(P50.a.d().wa, a), e2);
        }
    }

    public static java.lang.String g(int i2) {
        if (i2 == 1) {
            return "commit";
        }
        if (i2 == 2) {
            return h;
        }
        if (i2 == 3) {
            return g;
        }
        if (i2 == 4) {
            return i;
        }
        throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().F, java.lang.Integer.valueOf(i2)));
    }
}
