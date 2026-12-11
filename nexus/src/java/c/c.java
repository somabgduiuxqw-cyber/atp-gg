package c;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class c extends a implements SubMenu {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f38e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Drawable f39f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Drawable f40g;
    View h;
    MenuItem i;
    a j;

    public c(Context context, a aVar, MenuItem menuItem) {
        super(context);
        this.f38e = "";
        this.f39f = null;
        this.f40g = null;
        this.h = null;
        this.i = menuItem;
        this.j = aVar;
    }

    @Override // android.view.SubMenu
    public void clearHeader() {
        this.h = null;
        this.f38e = "";
        this.f39f = null;
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.i;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i) {
        return setHeaderIcon(this.f28b.getDrawable(i));
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i) {
        return setHeaderTitle(this.f28b.getString(i));
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        this.h = view;
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i) {
        return setIcon(this.f28b.getDrawable(i));
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        this.f39f = drawable;
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        this.f38e = charSequence;
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.f40g = drawable;
        return this;
    }
}
