package org.vekendian.nexus.modules;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.vekendian.nexus.api.ModuleInfo;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
final class ModuleCards {
    private ModuleCards() {
    }

    static void bind(LayoutInflater layoutInflater, ViewGroup viewGroup, int[] iArr, String str, String str2, String str3, int i, final ModuleInfo moduleInfo) {
        try {
            View viewInflate = layoutInflater.inflate(iArr[2], viewGroup, false);
            if (viewInflate == null) {
                return;
            }
            viewGroup.addView(viewInflate);
            setText(viewInflate, iArr[3], str);
            setText(viewInflate, iArr[4], str2);
            setText(viewInflate, iArr[5], str3);
            setColor(viewInflate, iArr[5], i);
            View viewFindViewById = viewInflate.findViewById(iArr[6]);
            if (moduleInfo == null) {
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(8);
                }
            } else if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: org.vekendian.nexus.modules.ModuleCards.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        NexusHost.onRemoveClicked(moduleInfo);
                    }
                });
            }
        } catch (Throwable th) {
            NexusHost.log("card inflate failed: " + ModuleLoader.describe(th));
        }
    }

    private static void setText(View view, int i, String str) {
        if (i == 0 || str == null) {
            return;
        }
        View viewFindViewById = view.findViewById(i);
        if (viewFindViewById instanceof TextView) {
            ((TextView) viewFindViewById).setText(str);
        }
    }

    private static void setColor(View view, int i, int i2) {
        if (i == 0 || i2 == 0) {
            return;
        }
        View viewFindViewById = view.findViewById(i);
        if (viewFindViewById instanceof TextView) {
            ((TextView) viewFindViewById).setTextColor(i2);
        }
    }
}
