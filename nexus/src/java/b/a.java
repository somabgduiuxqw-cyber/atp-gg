package b;

import java.io.OutputStream;
import java.io.PrintStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import java.util.Formatter;
import java.util.Locale;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public abstract class a extends PrintStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StringBuilder f22a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f23b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CharBuffer f24c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CharsetDecoder f25d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Formatter f26e;

    /* JADX INFO: renamed from: b.a$a, reason: collision with other inner class name */
    class C0002a extends OutputStream {
        C0002a() {
        }

        @Override // java.io.OutputStream
        public void write(int i) {
            throw new AssertionError();
        }
    }

    protected a() {
        super(new C0002a());
        StringBuilder sb = new StringBuilder();
        this.f22a = sb;
        this.f26e = new Formatter(sb, (Locale) null);
    }

    private void a(boolean z) {
        int length = this.f22a.length();
        int i = 0;
        while (i < length) {
            int iIndexOf = this.f22a.indexOf("\n", i);
            if (iIndexOf == -1) {
                break;
            }
            b(this.f22a.substring(i, iIndexOf));
            i = iIndexOf + 1;
        }
        if (!z) {
            this.f22a.delete(0, i);
            return;
        }
        if (i < length || length == 0) {
            b(this.f22a.substring(i));
        }
        this.f22a.setLength(0);
    }

    @Override // java.io.PrintStream, java.lang.Appendable
    public synchronized PrintStream append(char c2) {
        print(c2);
        return this;
    }

    protected abstract void b(String str);

    @Override // java.io.PrintStream
    public boolean checkError() {
        return false;
    }

    @Override // java.io.PrintStream, java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.PrintStream, java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public synchronized void flush() {
        a(true);
    }

    @Override // java.io.PrintStream
    public PrintStream format(String str, Object... objArr) {
        return format(Locale.getDefault(), str, objArr);
    }

    @Override // java.io.PrintStream
    public synchronized void print(char c2) {
        this.f22a.append(c2);
        if (c2 == '\n') {
            a(false);
        }
    }

    @Override // java.io.PrintStream
    public PrintStream printf(String str, Object... objArr) {
        return format(str, objArr);
    }

    @Override // java.io.PrintStream
    public synchronized void println() {
        a(true);
    }

    @Override // java.io.PrintStream
    protected void setError() {
    }

    @Override // java.io.PrintStream, java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i) {
        write(new byte[]{(byte) i}, 0, 1);
    }

    @Override // java.io.PrintStream, java.lang.Appendable
    public synchronized PrintStream append(CharSequence charSequence) {
        this.f22a.append(charSequence);
        a(false);
        return this;
    }

    @Override // java.io.PrintStream
    public synchronized PrintStream format(Locale locale, String str, Object... objArr) {
        if (str == null) {
            throw new NullPointerException("format");
        }
        this.f26e.format(locale, str, objArr);
        a(false);
        return this;
    }

    @Override // java.io.PrintStream
    public synchronized void print(double d2) {
        this.f22a.append(d2);
    }

    @Override // java.io.PrintStream
    public PrintStream printf(Locale locale, String str, Object... objArr) {
        return format(locale, str, objArr);
    }

    @Override // java.io.PrintStream
    public synchronized void println(char c2) {
        this.f22a.append(c2);
        a(true);
    }

    @Override // java.io.PrintStream, java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.PrintStream, java.lang.Appendable
    public synchronized PrintStream append(CharSequence charSequence, int i, int i2) {
        this.f22a.append(charSequence, i, i2);
        a(false);
        return this;
    }

    @Override // java.io.PrintStream
    public synchronized void print(float f2) {
        this.f22a.append(f2);
    }

    @Override // java.io.PrintStream
    public synchronized void println(double d2) {
        this.f22a.append(d2);
        a(true);
    }

    @Override // java.io.PrintStream, java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(byte[] bArr, int i, int i2) {
        CoderResult coderResultDecode;
        try {
            if (this.f25d == null) {
                this.f23b = ByteBuffer.allocate(80);
                this.f24c = CharBuffer.allocate(80);
                CharsetDecoder charsetDecoderNewDecoder = Charset.defaultCharset().newDecoder();
                CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
                this.f25d = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
            }
            int i3 = i2 + i;
            while (i < i3) {
                int iMin = Math.min(this.f23b.remaining(), i3 - i);
                this.f23b.put(bArr, i, iMin);
                i += iMin;
                this.f23b.flip();
                do {
                    coderResultDecode = this.f25d.decode(this.f23b, this.f24c, false);
                    this.f24c.flip();
                    this.f22a.append((CharSequence) this.f24c);
                    this.f24c.clear();
                } while (coderResultDecode.isOverflow());
                this.f23b.compact();
            }
            a(false);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.PrintStream
    public synchronized void print(int i) {
        this.f22a.append(i);
    }

    @Override // java.io.PrintStream
    public synchronized void println(float f2) {
        this.f22a.append(f2);
        a(true);
    }

    @Override // java.io.PrintStream
    public synchronized void print(long j) {
        this.f22a.append(j);
    }

    @Override // java.io.PrintStream
    public synchronized void println(int i) {
        this.f22a.append(i);
        a(true);
    }

    @Override // java.io.PrintStream
    public synchronized void print(Object obj) {
        this.f22a.append(obj);
        a(false);
    }

    @Override // java.io.PrintStream
    public synchronized void println(long j) {
        this.f22a.append(j);
        a(true);
    }

    @Override // java.io.PrintStream
    public synchronized void print(String str) {
        this.f22a.append(str);
        a(false);
    }

    @Override // java.io.PrintStream
    public synchronized void println(Object obj) {
        this.f22a.append(obj);
        a(true);
    }

    @Override // java.io.PrintStream
    public synchronized void print(boolean z) {
        this.f22a.append(z);
    }

    @Override // java.io.PrintStream
    public synchronized void println(String str) {
        try {
            if (this.f22a.length() != 0 || str == null) {
                this.f22a.append(str);
                a(true);
            } else {
                int length = str.length();
                int i = 0;
                while (i < length) {
                    int iIndexOf = str.indexOf(10, i);
                    if (iIndexOf == -1) {
                        break;
                    }
                    b(str.substring(i, iIndexOf));
                    i = iIndexOf + 1;
                }
                if (i < length) {
                    b(str.substring(i));
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.PrintStream
    public synchronized void print(char[] cArr) {
        this.f22a.append(cArr);
        a(false);
    }

    @Override // java.io.PrintStream
    public synchronized void println(boolean z) {
        this.f22a.append(z);
        a(true);
    }

    @Override // java.io.PrintStream
    public synchronized void println(char[] cArr) {
        this.f22a.append(cArr);
        a(true);
    }
}
