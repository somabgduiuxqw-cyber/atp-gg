package lasm;

import java.io.Serializable;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class i implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f210f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public i f211g;
    public i h;

    public i() {
    }

    public i(int i, String str) {
        this.f205a = i;
        this.f210f = str;
    }

    public String toString() {
        return this.f210f;
    }

    public static i a(int i, String str) {
        return new i(i, str);
    }
}
