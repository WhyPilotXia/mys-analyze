package J50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class d extends J50.a {
    public static final java.util.regex.Pattern e = java.util.regex.Pattern.compile("([^-][-][^-]|\\[[.:=].*?[.:=]\\])");
    public final java.util.List<J50.d.a> c;
    public final boolean d;

    public interface a {
        boolean a(char c);
    }

    public static final class b implements J50.d.a {
        public final char a;
        public final char b;

        public b(char c, char c2) {
            this.a = c;
            this.b = c2;
        }

        @Override // J50.d.a
        public final boolean a(char c) {
            return this.a <= c && c <= this.b;
        }
    }

    public static final class c implements J50.d.a {
        public static final J50.d.c a = new J50.d.c();

        @Override // J50.d.a
        public final boolean a(char c) {
            return java.lang.Character.isDigit(c);
        }
    }

    /* renamed from: J50.d$d, reason: collision with other inner class name */
    public static final class C0039d implements J50.d.a {
        public static final J50.d.C0039d a = new J50.d.C0039d();

        @Override // J50.d.a
        public final boolean a(char c) {
            return java.lang.Character.isLetter(c);
        }
    }

    public static final class e implements J50.d.a {
        public static final J50.d.e a = new J50.d.e();

        @Override // J50.d.a
        public final boolean a(char c) {
            return java.lang.Character.isLowerCase(c);
        }
    }

    public static final class f implements J50.d.a {
        public char a;

        public f(char c) {
            this.a = c;
        }

        @Override // J50.d.a
        public final boolean a(char c) {
            return this.a == c;
        }
    }

    public static final class g implements J50.d.a {
        public static final J50.d.g a = new J50.d.g();
        public static java.lang.String b = "-!\"#$%&'()*+,./:;<=>?@[\\]_`{|}~";

        @Override // J50.d.a
        public boolean a(char c) {
            return b.indexOf(c) != -1;
        }
    }

    public static final class h implements J50.d.a {
        public static final J50.d.h a = new J50.d.h();

        @Override // J50.d.a
        public final boolean a(char c) {
            return java.lang.Character.isUpperCase(c);
        }
    }

    public static final class i implements J50.d.a {
        public static final J50.d.i a = new J50.d.i();

        @Override // J50.d.a
        public final boolean a(char c) {
            return java.lang.Character.isWhitespace(c);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(java.lang.String str, java.lang.String str2) throws H50.r {
        super(false);
        this.c = new java.util.ArrayList();
        boolean zStartsWith = str.startsWith("!");
        this.d = zStartsWith;
        str = zStartsWith ? str.substring(1) : str;
        java.util.regex.Matcher matcher = e.matcher(str);
        while (matcher.find()) {
            java.lang.String strGroup = matcher.group(0);
            if (strGroup.length() == 3 && strGroup.charAt(1) == '-') {
                this.c.add(new J50.d.b(strGroup.charAt(0), strGroup.charAt(2)));
            } else if (strGroup.equals("[:alnum:]")) {
                this.c.add(J50.d.C0039d.a);
                this.c.add(J50.d.c.a);
            } else if (strGroup.equals("[:alpha:]")) {
                this.c.add(J50.d.C0039d.a);
            } else if (strGroup.equals("[:blank:]")) {
                this.c.add(new J50.d.f(' '));
                this.c.add(new J50.d.f('\t'));
            } else if (strGroup.equals("[:cntrl:]")) {
                this.c.add(new J50.d.b((char) 0, (char) 31));
                this.c.add(new J50.d.f((char) 127));
            } else if (strGroup.equals("[:digit:]")) {
                this.c.add(J50.d.c.a);
            } else if (strGroup.equals("[:graph:]")) {
                this.c.add(new J50.d.b('!', '~'));
                this.c.add(J50.d.C0039d.a);
                this.c.add(J50.d.c.a);
            } else if (strGroup.equals("[:lower:]")) {
                this.c.add(J50.d.e.a);
            } else if (strGroup.equals("[:print:]")) {
                this.c.add(new J50.d.b(' ', '~'));
                this.c.add(J50.d.C0039d.a);
                this.c.add(J50.d.c.a);
            } else if (strGroup.equals("[:punct:]")) {
                this.c.add(J50.d.g.a);
            } else if (strGroup.equals("[:space:]")) {
                this.c.add(J50.d.i.a);
            } else if (strGroup.equals("[:upper:]")) {
                this.c.add(J50.d.h.a);
            } else if (strGroup.equals("[:xdigit:]")) {
                this.c.add(new J50.d.b('0', '9'));
                this.c.add(new J50.d.b('a', 'f'));
                this.c.add(new J50.d.b('A', 'F'));
            } else {
                if (!strGroup.equals("[:word:]")) {
                    throw new H50.r(java.text.MessageFormat.format(P50.a.d().i1, strGroup), str2);
                }
                this.c.add(new J50.d.f('_'));
                this.c.add(J50.d.C0039d.a);
                this.c.add(J50.d.c.a);
            }
            str = matcher.replaceFirst("");
            matcher.reset(str);
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            this.c.add(new J50.d.f(str.charAt(i2)));
        }
    }

    @Override // J50.a
    public final boolean c(char c2) {
        java.util.Iterator<J50.d.a> it = this.c.iterator();
        while (it.hasNext()) {
            if (it.next().a(c2)) {
                return !this.d;
            }
        }
        return this.d;
    }
}
