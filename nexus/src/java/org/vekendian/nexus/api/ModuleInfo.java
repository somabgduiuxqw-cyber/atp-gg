package org.vekendian.nexus.api;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public final class ModuleInfo {
    public static final int STATE_ERROR = 4;
    public static final int STATE_FINISHED = 2;
    public static final int STATE_IDLE = 0;
    public static final int STATE_RUNNING = 1;
    public static final int STATE_STOPPED = 3;
    private final boolean autostart;
    private final String[] dependsOn;
    private final String description;
    private final String message;
    private final String name;
    private final String path;
    private final long size;
    private final int state;
    private final Type type;
    private final int version;

    public enum Type {
        LUA,
        JAR,
        DEX
    }

    public ModuleInfo(String str, String str2, String str3, int i, int i2, String str4, long j, boolean z, Type type, String[] strArr) {
        this.path = str;
        this.name = str2;
        this.description = str3;
        this.version = i;
        this.state = i2;
        this.message = str4;
        this.size = j;
        this.autostart = z;
        this.type = type == null ? Type.LUA : type;
        this.dependsOn = strArr == null ? new String[0] : strArr;
    }

    public ModuleInfo(String str, String str2, String str3, int i, int i2, String str4, long j, boolean z) {
        this(str, str2, str3, i, i2, str4, j, z, Type.LUA, new String[0]);
    }

    public String path() {
        return this.path;
    }

    public String name() {
        return this.name;
    }

    public String description() {
        return this.description;
    }

    public int version() {
        return this.version;
    }

    public int state() {
        return this.state;
    }

    public String message() {
        return this.message;
    }

    public long size() {
        return this.size;
    }

    public boolean autostart() {
        return this.autostart;
    }

    public Type type() {
        return this.type;
    }

    public String[] dependsOn() {
        return this.dependsOn;
    }
}
