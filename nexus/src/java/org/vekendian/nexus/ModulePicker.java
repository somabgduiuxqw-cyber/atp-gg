package org.vekendian.nexus;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import org.vekendian.nexus.modules.NexusHost;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class ModulePicker extends Activity {
    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        Uri data;
        Log.e("NexusPick", "onActivityResult req=" + i + " res=" + i2 + " data=" + intent);
        if (i == 20056 && i2 != 0 && intent != null && (data = intent.getData()) != null) {
            NexusHost.parkFromActivity(this, data);
            Log.e("NexusPick", "parked ".concat(data.toString()));
        }
        super.onActivityResult(i, i2, intent);
        finish();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.setType("*/*");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"application/octet-stream", "application/vnd.android.dex-archive"});
        startActivityForResult(intent, 20056);
    }
}
