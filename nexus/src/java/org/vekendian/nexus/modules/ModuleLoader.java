package org.vekendian.nexus.modules;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import dalvik.system.DexClassLoader;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
final class ModuleLoader {
    private static final String ASSET_DIR = "dexexec";
    private static final String ASSET_NAME = "nexus_dexexec.dex";
    static final String[] ENTRIES = {"nexus.ModuleRegistry"};
    private static final String STATE_KEY = "length";
    private static final String STATE_PREFS = "nexus_dexexec_asset";

    static final class Meta {
        int version;
        String name = "";
        String description = "";
        boolean autostart = true;

        Meta() {
        }
    }

    private ModuleLoader() {
    }

    static File extract(Context context, int i) {
        FileOutputStream fileOutputStream;
        if (context == null || i == 0) {
            return null;
        }
        int i2 = 0;
        File dir = context.getDir(ASSET_DIR, 0);
        if (!dir.isDirectory() && !dir.mkdirs()) {
            Log.e(NexusHost.TAG, "asset dir not created: " + dir);
            return null;
        }
        File file = new File(dir, ASSET_NAME);
        SharedPreferences sharedPreferences = context.getSharedPreferences(STATE_PREFS, 0);
        long j = sharedPreferences.getLong(STATE_KEY, -1L);
        try {
            InputStream inputStreamOpenRawResource = context.getResources().openRawResource(i);
            inputStreamOpenRawResource.available();
            File file2 = new File(dir, "nexus_dexexec.dex.part");
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    byte[] bArr = new byte[8192];
                    long j2 = 0;
                    while (true) {
                        int i3 = inputStreamOpenRawResource.read(bArr);
                        if (i3 <= 0) {
                            break;
                        }
                        fileOutputStream.write(bArr, i2, i3);
                        j2 += (long) i3;
                        file = file;
                        i2 = 0;
                    }
                    File file3 = file;
                    fileOutputStream.flush();
                    fileOutputStream.getFD().sync();
                    close(fileOutputStream);
                    close(inputStreamOpenRawResource);
                    if (j2 == 0) {
                        delete(file2);
                        return null;
                    }
                    if (file3.isFile() && file3.length() == j2 && j == j2) {
                        delete(file2);
                        return file3;
                    }
                    if (!file2.renameTo(file3)) {
                        delete(file3);
                        if (!file2.renameTo(file3)) {
                            Log.e(NexusHost.TAG, "asset rename failed: " + file2);
                            delete(file2);
                            return null;
                        }
                    }
                    sharedPreferences.edit().putLong(STATE_KEY, j2).commit();
                    Log.e(NexusHost.TAG, "asset extracted: " + file3 + " (" + j2 + " bytes)");
                    return file3;
                } catch (Throwable th) {
                    th = th;
                    Log.e(NexusHost.TAG, "asset copy failed: " + th);
                    close(fileOutputStream);
                    close(inputStreamOpenRawResource);
                    delete(file2);
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = null;
            }
        } catch (Throwable th3) {
            Log.e(NexusHost.TAG, "asset open failed: " + th3);
            return null;
        }
    }

    static Object load(Context context, ClassLoader classLoader, File file, Meta meta, String[] strArr) {
        DexClassLoader dexClassLoader;
        Class<?> clsLoadClass;
        try {
            dexClassLoader = new DexClassLoader(file.getAbsolutePath(), optimizedDir(context), null, classLoader);
            try {
                String[] strArr2 = ENTRIES;
                int length = strArr2.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        clsLoadClass = null;
                        break;
                    }
                    try {
                        clsLoadClass = dexClassLoader.loadClass(strArr2[i]);
                        break;
                    } catch (ClassNotFoundException unused) {
                        i++;
                    }
                }
                if (clsLoadClass == null) {
                    strArr[0] = "no entry class (looked for " + join(ENTRIES) + ")";
                    closeQuietly(dexClassLoader);
                    return null;
                }
                readMeta(clsLoadClass, meta);
                return clsLoadClass.newInstance();
            } catch (Throwable th) {
                th = th;
                closeQuietly(dexClassLoader);
                strArr[0] = describe(th);
                Log.e(NexusHost.TAG, "module load failed: " + strArr[0]);
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            dexClassLoader = null;
        }
    }

    private static String optimizedDir(Context context) {
        try {
            File dir = context.getDir("dex", 0);
            dir.mkdirs();
            return dir.getAbsolutePath();
        } catch (Throwable unused) {
            return null;
        }
    }

    static void delete(File file) {
        if (file != null) {
            file.delete();
        }
    }

    private static void readMeta(Class<?> cls, Meta meta) {
        for (Annotation annotation : cls.getAnnotations()) {
            if ("org.vekendian.nexus.api.ModuleManifest".equals(annotation.annotationType().getName())) {
                try {
                    meta.name = (String) annotation.annotationType().getMethod("name", new Class[0]).invoke(annotation, new Object[0]);
                    meta.description = (String) annotation.annotationType().getMethod("description", new Class[0]).invoke(annotation, new Object[0]);
                    meta.version = ((Integer) annotation.annotationType().getMethod("version", new Class[0]).invoke(annotation, new Object[0])).intValue();
                    meta.autostart = ((Boolean) annotation.annotationType().getMethod("autostart", new Class[0]).invoke(annotation, new Object[0])).booleanValue();
                    return;
                } catch (Throwable th) {
                    Log.e(NexusHost.TAG, "annotation read failed: " + th);
                    return;
                }
            }
        }
    }

    static void call(Object obj, String str, Class<?>[] clsArr, Object[] objArr, String[] strArr) {
        if (obj == null) {
            return;
        }
        try {
            obj.getClass().getMethod(str, clsArr).invoke(obj, objArr);
        } catch (NoSuchMethodException unused) {
        } catch (Throwable th) {
            String str2 = str + "() failed: " + describe(th);
            strArr[0] = str2;
            Log.e(NexusHost.TAG, str2);
        }
    }

    static String describe(Throwable th) {
        if (th == null) {
            return "?";
        }
        String message = th.getMessage();
        return (message == null || message.length() == 0) ? th.getClass().getSimpleName() : message;
    }

    static String join(String[] strArr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < strArr.length; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(strArr[i]);
        }
        return sb.toString();
    }

    static void closeQuietly(Object obj) {
        if (obj instanceof Closeable) {
            try {
                ((Closeable) obj).close();
            } catch (Throwable unused) {
            }
        }
    }

    static void close(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }
}
