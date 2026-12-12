package org.apache.commons.compress.archivers.zip;

/* renamed from: org.apache.commons.compress.archivers.zip.m, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1266m implements org.apache.commons.compress.archivers.zip.Y, org.apache.commons.compress.archivers.zip.InterfaceC1258e {
    public static final char c = '?';
    public static final byte[] d = {63};
    public static final java.lang.String e = java.lang.String.valueOf('?');
    public static final char[] f = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final java.nio.charset.Charset a;
    public final boolean b;

    public C1266m(java.nio.charset.Charset charset, boolean z) {
        this.a = charset;
        this.b = z;
    }

    public static java.nio.ByteBuffer b(java.nio.charset.CharsetEncoder charsetEncoder, java.nio.CharBuffer charBuffer, java.nio.ByteBuffer byteBuffer) {
        while (charBuffer.hasRemaining()) {
            if (charsetEncoder.encode(charBuffer, byteBuffer, false).isOverflow()) {
                byteBuffer = org.apache.commons.compress.archivers.zip.Z.b(byteBuffer, f(charsetEncoder, charBuffer.remaining()));
            }
        }
        return byteBuffer;
    }

    public static java.nio.CharBuffer d(java.nio.CharBuffer charBuffer, char c2) {
        charBuffer.position(0).limit(6);
        charBuffer.put('%');
        charBuffer.put('U');
        char[] cArr = f;
        charBuffer.put(cArr[(c2 >> '\f') & 15]);
        charBuffer.put(cArr[(c2 >> '\b') & 15]);
        charBuffer.put(cArr[(c2 >> 4) & 15]);
        charBuffer.put(cArr[c2 & 15]);
        charBuffer.flip();
        return charBuffer;
    }

    public static int f(java.nio.charset.CharsetEncoder charsetEncoder, int i) {
        return (int) java.lang.Math.ceil(i * charsetEncoder.averageBytesPerChar());
    }

    public static int g(java.nio.charset.CharsetEncoder charsetEncoder, int i) {
        return (int) java.lang.Math.ceil(charsetEncoder.maxBytesPerChar() + ((i - 1) * charsetEncoder.averageBytesPerChar()));
    }

    @Override // org.apache.commons.compress.archivers.zip.Y
    public boolean a(java.lang.String str) {
        return i().canEncode(str);
    }

    @Override // org.apache.commons.compress.archivers.zip.InterfaceC1258e
    public java.nio.charset.Charset c() {
        return this.a;
    }

    @Override // org.apache.commons.compress.archivers.zip.Y
    public java.lang.String decode(byte[] bArr) throws java.io.IOException {
        return h().decode(java.nio.ByteBuffer.wrap(bArr)).toString();
    }

    @Override // org.apache.commons.compress.archivers.zip.Y
    public java.nio.ByteBuffer e(java.lang.String str) {
        java.nio.charset.CharsetEncoder charsetEncoderI = i();
        java.nio.CharBuffer charBufferWrap = java.nio.CharBuffer.wrap(str);
        java.nio.ByteBuffer byteBufferAllocate = java.nio.ByteBuffer.allocate(g(charsetEncoderI, charBufferWrap.remaining()));
        java.nio.CharBuffer charBufferAllocate = null;
        while (charBufferWrap.hasRemaining()) {
            java.nio.charset.CoderResult coderResultEncode = charsetEncoderI.encode(charBufferWrap, byteBufferAllocate, false);
            if (!coderResultEncode.isUnmappable() && !coderResultEncode.isMalformed()) {
                if (!coderResultEncode.isOverflow()) {
                    if (coderResultEncode.isUnderflow() || coderResultEncode.isError()) {
                        break;
                    }
                } else {
                    byteBufferAllocate = org.apache.commons.compress.archivers.zip.Z.b(byteBufferAllocate, f(charsetEncoderI, charBufferWrap.remaining()));
                }
            } else {
                if (f(charsetEncoderI, coderResultEncode.length() * 6) > byteBufferAllocate.remaining()) {
                    int i = 0;
                    for (int iPosition = charBufferWrap.position(); iPosition < charBufferWrap.limit(); iPosition++) {
                        i += !charsetEncoderI.canEncode(charBufferWrap.get(iPosition)) ? 6 : 1;
                    }
                    byteBufferAllocate = org.apache.commons.compress.archivers.zip.Z.b(byteBufferAllocate, f(charsetEncoderI, i) - byteBufferAllocate.remaining());
                }
                if (charBufferAllocate == null) {
                    charBufferAllocate = java.nio.CharBuffer.allocate(6);
                }
                for (int i2 = 0; i2 < coderResultEncode.length(); i2++) {
                    byteBufferAllocate = b(charsetEncoderI, d(charBufferAllocate, charBufferWrap.get()), byteBufferAllocate);
                }
            }
        }
        charsetEncoderI.encode(charBufferWrap, byteBufferAllocate, true);
        byteBufferAllocate.limit(byteBufferAllocate.position());
        byteBufferAllocate.rewind();
        return byteBufferAllocate;
    }

    public final java.nio.charset.CharsetDecoder h() {
        if (this.b) {
            java.nio.charset.CharsetDecoder charsetDecoderNewDecoder = this.a.newDecoder();
            java.nio.charset.CodingErrorAction codingErrorAction = java.nio.charset.CodingErrorAction.REPLACE;
            return charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).replaceWith(e);
        }
        java.nio.charset.CharsetDecoder charsetDecoderNewDecoder2 = this.a.newDecoder();
        java.nio.charset.CodingErrorAction codingErrorAction2 = java.nio.charset.CodingErrorAction.REPORT;
        return charsetDecoderNewDecoder2.onMalformedInput(codingErrorAction2).onUnmappableCharacter(codingErrorAction2);
    }

    public final java.nio.charset.CharsetEncoder i() {
        if (this.b) {
            java.nio.charset.CharsetEncoder charsetEncoderNewEncoder = this.a.newEncoder();
            java.nio.charset.CodingErrorAction codingErrorAction = java.nio.charset.CodingErrorAction.REPLACE;
            return charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).replaceWith(d);
        }
        java.nio.charset.CharsetEncoder charsetEncoderNewEncoder2 = this.a.newEncoder();
        java.nio.charset.CodingErrorAction codingErrorAction2 = java.nio.charset.CodingErrorAction.REPORT;
        return charsetEncoderNewEncoder2.onMalformedInput(codingErrorAction2).onUnmappableCharacter(codingErrorAction2);
    }
}
