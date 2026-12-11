package luaj.lib.jse;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.RandomAccessFile;
import luaj.LuaString;
import luaj.d;
import luaj.lib.IoLib;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class JseIoLib extends IoLib {

    private final class FileImpl extends IoLib.File {
        private boolean closed;
        private final RandomAccessFile file;
        private final InputStream is;
        private boolean nobuffer;
        private final OutputStream os;

        public FileImpl(JseIoLib jseIoLib, InputStream inputStream) {
            this(null, inputStream, null);
        }

        public FileImpl(JseIoLib jseIoLib, OutputStream outputStream) {
            this(null, null, outputStream);
        }

        public FileImpl(JseIoLib jseIoLib, RandomAccessFile randomAccessFile) {
            this(randomAccessFile, null, null);
        }

        public FileImpl(RandomAccessFile randomAccessFile, InputStream inputStream, OutputStream outputStream) {
            super();
            this.closed = false;
            this.nobuffer = false;
            this.file = randomAccessFile;
            if (inputStream == null) {
                inputStream = null;
            } else if (!inputStream.markSupported()) {
                inputStream = new BufferedInputStream(inputStream);
            }
            this.is = inputStream;
            this.os = outputStream;
        }

        public void S() throws IOException {
            OutputStream outputStream = this.os;
            if (outputStream != null) {
                outputStream.flush();
            }
        }

        public boolean T() {
            return this.file == null;
        }

        public void U() throws IOException {
            this.closed = true;
            RandomAccessFile randomAccessFile = this.file;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
        }

        public boolean V() {
            return this.closed;
        }

        public int W() throws IOException {
            RandomAccessFile randomAccessFile = this.file;
            if (randomAccessFile != null) {
                return (int) (randomAccessFile.length() - this.file.getFilePointer());
            }
            return -1;
        }

        public int X() throws IOException {
            InputStream inputStream = this.is;
            if (inputStream != null) {
                inputStream.mark(1);
                int i = this.is.read();
                this.is.reset();
                return i;
            }
            RandomAccessFile randomAccessFile = this.file;
            if (randomAccessFile == null) {
                JseIoLib.notimplemented();
                return 0;
            }
            long filePointer = randomAccessFile.getFilePointer();
            int i2 = this.file.read();
            this.file.seek(filePointer);
            return i2;
        }

        public int a(byte[] bArr, int i, int i2) throws IOException {
            RandomAccessFile randomAccessFile = this.file;
            if (randomAccessFile != null) {
                return randomAccessFile.read(bArr, i, i2);
            }
            InputStream inputStream = this.is;
            if (inputStream != null) {
                return inputStream.read(bArr, i, i2);
            }
            JseIoLib.notimplemented();
            return i2;
        }

        public int af() throws IOException {
            InputStream inputStream = this.is;
            if (inputStream != null) {
                return inputStream.read();
            }
            RandomAccessFile randomAccessFile = this.file;
            if (randomAccessFile != null) {
                return randomAccessFile.read();
            }
            JseIoLib.notimplemented();
            return 0;
        }

        public int c(String str, int i) throws IOException {
            if (this.file == null) {
                JseIoLib.notimplemented();
                return 0;
            }
            if ("set".equals(str)) {
                this.file.seek(i);
            } else if ("end".equals(str)) {
                RandomAccessFile randomAccessFile = this.file;
                randomAccessFile.seek(randomAccessFile.length() + ((long) i));
            } else {
                RandomAccessFile randomAccessFile2 = this.file;
                randomAccessFile2.seek(randomAccessFile2.getFilePointer() + ((long) i));
            }
            return (int) this.file.getFilePointer();
        }

        public void d(String str, int i) {
            this.nobuffer = "no".equals(str);
        }

        public String d_() {
            StringBuilder sb = new StringBuilder();
            sb.append("file (");
            sb.append(this.closed ? "closed" : String.valueOf(hashCode()));
            sb.append(")");
            return sb.toString();
        }

        public void e(LuaString luaString) throws IOException {
            OutputStream outputStream = this.os;
            if (outputStream != null) {
                outputStream.write(luaString.P, luaString.Q, luaString.R);
            } else {
                RandomAccessFile randomAccessFile = this.file;
                if (randomAccessFile != null) {
                    randomAccessFile.write(luaString.P, luaString.Q, luaString.R);
                } else {
                    JseIoLib.notimplemented();
                }
            }
            if (this.nobuffer) {
                S();
            }
        }
    }

    private final class StdinFile extends IoLib.File {
        public StdinFile() {
            super();
        }

        public void S() throws IOException {
        }

        public boolean T() {
            return true;
        }

        public void U() throws IOException {
        }

        public boolean V() {
            return false;
        }

        public int W() throws IOException {
            return -1;
        }

        public int X() throws IOException {
            JseIoLib.this.Y.STDIN.mark(1);
            int i = JseIoLib.this.Y.STDIN.read();
            JseIoLib.this.Y.STDIN.reset();
            return i;
        }

        public int a(byte[] bArr, int i, int i2) throws IOException {
            return JseIoLib.this.Y.STDIN.read(bArr, i, i2);
        }

        public int af() throws IOException {
            return JseIoLib.this.Y.STDIN.read();
        }

        public int c(String str, int i) throws IOException {
            return 0;
        }

        public void d(String str, int i) {
        }

        public String d_() {
            return "file (" + hashCode() + ")";
        }

        public void e(LuaString luaString) throws IOException {
        }
    }

    private final class StdoutFile extends IoLib.File {
        private final int file_type;

        public StdoutFile(int i) {
            super();
            this.file_type = i;
        }

        private final PrintStream ah() {
            return this.file_type == 2 ? JseIoLib.this.Y.d0 : JseIoLib.this.Y.c0;
        }

        public void S() throws IOException {
            ah().flush();
        }

        public boolean T() {
            return true;
        }

        public void U() throws IOException {
        }

        public boolean V() {
            return false;
        }

        public int W() throws IOException {
            return 0;
        }

        public int X() throws IOException {
            return 0;
        }

        public int a(byte[] bArr, int i, int i2) throws IOException {
            return 0;
        }

        public int af() throws IOException {
            return 0;
        }

        public int c(String str, int i) throws IOException {
            return 0;
        }

        public void d(String str, int i) {
        }

        public String d_() {
            return "file (" + hashCode() + ")";
        }

        public void e(LuaString luaString) throws IOException {
            ah().write(luaString.P, luaString.Q, luaString.R);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void notimplemented() {
        throw new d("not implemented");
    }

    protected IoLib.File U() throws IOException {
        return new StdoutFile(1);
    }

    protected IoLib.File V() throws IOException {
        return new StdoutFile(2);
    }

    protected IoLib.File W() throws IOException {
        File fileCreateTempFile = File.createTempFile(".luaj", "bin");
        fileCreateTempFile.deleteOnExit();
        return new FileImpl(this, new RandomAccessFile(fileCreateTempFile, "rw"));
    }

    protected IoLib.File openFile(String str, boolean z, boolean z2, boolean z3, boolean z4) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(str, z ? "r" : "rw");
        if (z2) {
            randomAccessFile.seek(randomAccessFile.length());
        } else if (!z) {
            randomAccessFile.setLength(0L);
        }
        return new FileImpl(this, randomAccessFile);
    }

    protected IoLib.File openProgram(String str, String str2) throws IOException {
        Process processExec = Runtime.getRuntime().exec(str);
        return "w".equals(str2) ? new FileImpl(this, processExec.getOutputStream()) : new FileImpl(this, processExec.getInputStream());
    }

    protected IoLib.File wrapStdin() throws IOException {
        return new StdinFile();
    }
}
