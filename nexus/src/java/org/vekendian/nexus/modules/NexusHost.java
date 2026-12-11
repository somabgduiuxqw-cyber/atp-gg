package org.vekendian.nexus.modules;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.io.InputStream;
import java.util.List;
import java.util.Locale;
import org.vekendian.nexus.api.ModuleApi;
import org.vekendian.nexus.api.ModuleInfo;
import org.vekendian.nexus.api.NexusExecutor;
import org.vekendian.nexus.modules.ModuleLoader;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public final class NexusHost {
    private static final int I_CARD = 2;
    private static final int I_DESC = 5;
    private static final int I_EMPTY = 1;
    private static final int I_ERROR = 13;
    private static final int I_EXEC = 7;
    private static final int I_FIN = 11;
    private static final int I_IDLE = 9;
    private static final int I_LIST = 0;
    private static final int I_LOADED = 8;
    private static final int I_META = 4;
    private static final int I_REMOVE = 6;
    private static final int I_REMOVE_MSG = 15;
    private static final int I_REMOVE_TITLE = 14;
    private static final int I_RUN = 10;
    private static final int I_STOP = 12;
    private static final int I_TITLE = 3;
    private static final String MODULES_DIR = "modules";
    private static final String PICKER_CLASS = "org.vekendian.nexus.ModulePicker";
    public static final String TAG = "NexusMod";
    private static Activity activity;
    private static ModuleApiImpl api;
    private static Context app;
    private static NexusExecutor executor;
    private static String failure;
    private static int[] ids;
    private static Object module;
    private static int moduleVersion;
    private static volatile Uri pending;
    private static int rawId;
    private static final String[] PICK_MIME = {"application/octet-stream", "application/vnd.android.dex-archive", "application/java-archive", "text/plain"};
    private static String moduleName = "";

    private NexusHost() {
    }

    public static void pick(Activity activity2) {
        if (activity2 == null) {
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType("*/*");
            intent.putExtra("android.intent.extra.MIME_TYPES", PICK_MIME);
            intent.setClassName(activity2, PICKER_CLASS);
            activity2.startActivity(intent);
        } catch (Throwable th) {
            log("picker failed: " + ModuleLoader.describe(th));
        }
    }

    public static void parkFromActivity(Activity activity2, Uri uri) {
        if (uri != null && activity2 != null) {
            try {
                activity2.getContentResolver().takePersistableUriPermission(uri, 1);
            } catch (Throwable th) {
                log("persistable grant refused at pick: " + ModuleLoader.describe(th));
            }
        }
        park(uri);
    }

    public static void park(Uri uri) {
        pending = uri;
        if (uri != null) {
            log("parked " + uri);
        }
    }

    public static void boot(Activity activity2, int i) {
        if (activity2 == null) {
            return;
        }
        if (app == null) {
            app = activity2.getApplicationContext();
            api = new ModuleApiImpl();
        }
        activity = activity2;
        rawId = i;
        ensureExecutor();
        Uri uri = pending;
        if (uri != null) {
            pending = null;
            importUri(uri);
        }
        powerOn();
    }

    public static void render(Activity activity2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        if (activity2 == null) {
            return;
        }
        activity = activity2;
        int[] iArr = {i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16};
        ids = iArr;
        draw(activity2, iArr);
    }

    public static void powerOn() {
        NexusExecutor nexusExecutor = executor;
        if (nexusExecutor == null) {
            return;
        }
        try {
            nexusExecutor.runAll();
        } catch (Throwable th) {
            log("runAll failed: " + ModuleLoader.describe(th));
        }
    }

    private static void toast(Context context, String str) {
        NexusToast.show(context, str, 0);
    }

    public static void powerOff() {
        NexusExecutor nexusExecutor = executor;
        if (nexusExecutor == null) {
            return;
        }
        try {
            nexusExecutor.stopAll();
        } catch (Throwable th) {
            log("stopAll failed: " + ModuleLoader.describe(th));
        }
    }

    static Context app() {
        return app;
    }

    static Activity activity() {
        return activity;
    }

    public static NexusExecutor executor() {
        return executor;
    }

    public static void permissions(Context context, final int[] iArr) {
        String str = "";
        if (context == null || iArr == null || iArr.length < I_FIN) {
            return;
        }
        final Context contextDialogContext = dialogContext();
        if (contextDialogContext == null) {
            log("permissions dialog needs a running Nexus host");
            return;
        }
        try {
            LuaBridge.migrateBroadGrants();
            final String[] strArrCapabilities = LuaBridge.capabilities();
            final Button[] buttonArr = new Button[strArrCapabilities.length];
            final Button[] buttonArr2 = new Button[strArrCapabilities.length];
            int i = 1;
            AlertDialog[] alertDialogArr = new AlertDialog[1];
            LinearLayout linearLayout = new LinearLayout(contextDialogContext);
            linearLayout.setOrientation(1);
            linearLayout.setPadding(dp(contextDialogContext, 20), dp(contextDialogContext, I_LOADED), dp(contextDialogContext, 20), dp(contextDialogContext, 4));
            TextView textView = new TextView(contextDialogContext);
            textView.setText(text(contextDialogContext, "nexus_str_perm_default_note", ""));
            float f2 = 12.0f;
            textView.setTextSize(12.0f);
            textView.setTextColor(colorValue(contextDialogContext, "nexus_orange_dim", -19610));
            int i2 = 0;
            textView.setPadding(0, 0, 0, dp(contextDialogContext, 4));
            linearLayout.addView(textView);
            int i3 = 0;
            while (i3 < strArrCapabilities.length) {
                final String str2 = strArrCapabilities[i3];
                LinearLayout linearLayout2 = new LinearLayout(contextDialogContext);
                linearLayout2.setOrientation(i2);
                linearLayout2.setGravity(16);
                linearLayout2.setPadding(i2, dp(contextDialogContext, I_REMOVE), i2, dp(contextDialogContext, I_REMOVE));
                LinearLayout linearLayout3 = new LinearLayout(contextDialogContext);
                linearLayout3.setOrientation(i);
                TextView textView2 = new TextView(contextDialogContext);
                int i4 = i3 + I_LOADED;
                if (i4 < iArr.length) {
                    textView2.setText(iArr[i4]);
                } else {
                    textView2.setText(str2);
                }
                textView2.setTextSize(15.0f);
                linearLayout3.addView(textView2);
                if (LuaBridge.scriptOverride(str2)) {
                    TextView textView3 = new TextView(contextDialogContext);
                    textView3.setText(text(contextDialogContext, "nexus_str_perm_script_override", str));
                    textView3.setTextSize(f2);
                    textView3.setTextColor(colorValue(contextDialogContext, "nexus_text2", -5723984));
                    linearLayout3.addView(textView3);
                }
                linearLayout3.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
                linearLayout2.addView(linearLayout3);
                Button buttonPermissionButton = permissionButton(contextDialogContext, iArr[1]);
                Button buttonPermissionButton2 = permissionButton(contextDialogContext, iArr[2]);
                buttonArr[i3] = buttonPermissionButton;
                buttonArr2[i3] = buttonPermissionButton2;
                buttonPermissionButton.setOnClickListener(new View.OnClickListener() { // from class: org.vekendian.nexus.modules.NexusHost.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        LuaBridge.setGlobal(str2, true);
                        NexusHost.syncPermissionButtons(contextDialogContext, strArrCapabilities, buttonArr, buttonArr2);
                    }
                });
                buttonPermissionButton2.setOnClickListener(new View.OnClickListener() { // from class: org.vekendian.nexus.modules.NexusHost.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        LuaBridge.setGlobal(str2, false);
                        NexusHost.syncPermissionButtons(contextDialogContext, strArrCapabilities, buttonArr, buttonArr2);
                    }
                });
                linearLayout2.addView(buttonPermissionButton);
                linearLayout2.addView(buttonPermissionButton2);
                linearLayout.addView(linearLayout2);
                i3++;
                str = str;
                alertDialogArr = alertDialogArr;
                i2 = 0;
                f2 = 12.0f;
                i = 1;
            }
            final AlertDialog[] alertDialogArr2 = alertDialogArr;
            LinearLayout linearLayout4 = new LinearLayout(contextDialogContext);
            linearLayout4.setOrientation(0);
            linearLayout4.setPadding(0, dp(contextDialogContext, I_RUN), 0, 0);
            Button buttonPermissionButton3 = permissionButton(contextDialogContext, iArr[3], false);
            buttonPermissionButton3.setLayoutParams(footerParams(contextDialogContext));
            buttonPermissionButton3.setOnClickListener(new View.OnClickListener() { // from class: org.vekendian.nexus.modules.NexusHost.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    for (String str3 : strArrCapabilities) {
                        LuaBridge.setGlobal(str3, true);
                    }
                    NexusHost.syncPermissionButtons(contextDialogContext, strArrCapabilities, buttonArr, buttonArr2);
                }
            });
            Button buttonPermissionButton4 = permissionButton(contextDialogContext, iArr[4], false);
            buttonPermissionButton4.setLayoutParams(footerParams(contextDialogContext));
            buttonPermissionButton4.setOnClickListener(new View.OnClickListener() { // from class: org.vekendian.nexus.modules.NexusHost.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    for (String str3 : strArrCapabilities) {
                        LuaBridge.setGlobal(str3, false);
                    }
                    NexusHost.syncPermissionButtons(contextDialogContext, strArrCapabilities, buttonArr, buttonArr2);
                }
            });
            linearLayout4.addView(buttonPermissionButton3);
            linearLayout4.addView(buttonPermissionButton4);
            linearLayout.addView(linearLayout4);
            LinearLayout linearLayout5 = new LinearLayout(contextDialogContext);
            linearLayout5.setOrientation(0);
            linearLayout5.setPadding(0, dp(contextDialogContext, I_REMOVE), 0, 0);
            Button buttonPermissionButton5 = permissionButton(contextDialogContext, iArr[I_DESC], false);
            buttonPermissionButton5.setLayoutParams(footerParams(contextDialogContext));
            buttonPermissionButton5.setOnClickListener(new View.OnClickListener() { // from class: org.vekendian.nexus.modules.NexusHost.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    LuaBridge.clearRemembered();
                    Context context2 = contextDialogContext;
                    NexusToast.show(context2, context2.getString(iArr[NexusHost.I_REMOVE]), 0);
                }
            });
            Button buttonPermissionButton6 = permissionButton(contextDialogContext, iArr[I_EXEC], false);
            buttonPermissionButton6.setLayoutParams(footerParams(contextDialogContext));
            buttonPermissionButton6.setOnClickListener(new View.OnClickListener() { // from class: org.vekendian.nexus.modules.NexusHost.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    AlertDialog alertDialog = alertDialogArr2[0];
                    if (alertDialog != null) {
                        alertDialog.dismiss();
                    }
                }
            });
            linearLayout5.addView(buttonPermissionButton5);
            linearLayout5.addView(buttonPermissionButton6);
            linearLayout.addView(linearLayout5);
            alertDialogArr2[0] = new AlertDialog.Builder(contextDialogContext).setTitle(iArr[0]).setView(linearLayout).setCancelable(true).create();
            syncPermissionButtons(contextDialogContext, strArrCapabilities, buttonArr, buttonArr2);
            showDialog(contextDialogContext, alertDialogArr2[0]);
        } catch (Throwable th) {
            log("permissions dialog failed: " + ModuleLoader.describe(th));
        }
    }

    private static Context dialogContext() {
        Context context = app;
        if (context == null) {
            context = activity;
        }
        if (context == null) {
            return null;
        }
        return themedContext(context);
    }

    private static Context themedContext(Context context) {
        int iResourceId = resourceId(context, "NexusDialog", "style");
        if (iResourceId == 0) {
            iResourceId = R.style.Theme.Material.Dialog.Alert;
        }
        return new ContextThemeWrapper(context, iResourceId);
    }

    public static AlertDialog.Builder dialogBuilder() {
        Context contextDialogContext = dialogContext();
        if (contextDialogContext == null) {
            return null;
        }
        return new AlertDialog.Builder(contextDialogContext);
    }

    public static AlertDialog.Builder dialogBuilder(Context context) {
        if (context == null) {
            return null;
        }
        return new AlertDialog.Builder(themedContext(context));
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x002c -> B:33:0x0044). Please report as a decompilation issue!!! */
    private static void showDialog(Context context, AlertDialog alertDialog) {
        if (context == null || alertDialog == null) {
            return;
        }
        Window window = alertDialog.getWindow();
        if (window != null) {
            int iResourceId = resourceId(context, "nexus_bg_dialog", "drawable");
            if (iResourceId != 0) {
                window.setBackgroundDrawableResource(iResourceId);
            }
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    window.setType(2038);
                } else {
                    window.setType(2002);
                }
            } catch (Throwable th) {
                log("dialog overlay type failed: " + ModuleLoader.describe(th));
            }
        }
        try {
            alertDialog.show();
            Button button = alertDialog.getButton(-1);
            Button button2 = alertDialog.getButton(-2);
            Button button3 = alertDialog.getButton(-3);
            int iDp = dp(context, I_STOP);
            if (button != null) {
                int iResourceId2 = resourceId(context, "nexus_bg_primary", "drawable");
                if (iResourceId2 != 0) {
                    button.setBackgroundResource(iResourceId2);
                }
                button.setTextColor(-15066596);
                button.setPadding(iDp, 0, iDp, 0);
            }
            if (button2 != null) {
                button2.setTextColor(colorValue(context, "nexus_text2", -5723984));
                button2.setPadding(iDp, 0, iDp, 0);
            }
            if (button3 != null) {
                button3.setTextColor(colorValue(context, "nexus_text2", -5723984));
                button3.setPadding(iDp, 0, iDp, 0);
            }
        } catch (Throwable th2) {
            log("dialog show failed: " + ModuleLoader.describe(th2));
        }
    }

    static int resourceId(Context context, String str, String str2) {
        try {
            return context.getResources().getIdentifier(str, str2, context.getPackageName());
        } catch (Throwable unused) {
            return 0;
        }
    }

    private static String text(Context context, String str, String str2) {
        int iResourceId = resourceId(context, str, "string");
        if (iResourceId == 0) {
            return str2;
        }
        try {
            return context.getString(iResourceId);
        } catch (Throwable unused) {
            return str2;
        }
    }

    private static int color(Context context, String str) {
        return resourceId(context, str, "color");
    }

    private static int colorValue(Context context, String str, int i) {
        int iColor = color(context, str);
        if (iColor == 0) {
            return i;
        }
        try {
            return context.getResources().getColor(iColor);
        } catch (Throwable unused) {
            return i;
        }
    }

    private static Button permissionButton(Context context, int i) {
        return permissionButton(context, i, true);
    }

    private static Button permissionButton(Context context, int i, boolean z) {
        Button button = new Button(context);
        button.setText(i);
        button.setAllCaps(false);
        button.setGravity(17);
        button.setMinWidth(dp(context, 88));
        button.setMinimumWidth(dp(context, 88));
        button.setPadding(dp(context, I_RUN), 0, dp(context, I_RUN), 0);
        int iResourceId = resourceId(context, z ? "nexus_bg_choice" : "nexus_bg_button", "drawable");
        if (iResourceId != 0) {
            button.setBackgroundResource(iResourceId);
        }
        button.setBackgroundTintList(null);
        if (z) {
            int iResourceId2 = resourceId(context, "nexus_choice_text", "color");
            if (iResourceId2 != 0) {
                button.setTextColor(button.getResources().getColorStateList(iResourceId2));
            }
        } else {
            button.setTextColor(colorValue(context, "nexus_text", -1));
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(dp(context, I_REMOVE), 0, 0, 0);
        button.setLayoutParams(layoutParams);
        return button;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void syncPermissionButtons(Context context, String[] strArr, Button[] buttonArr, Button[] buttonArr2) {
        int iResourceId = resourceId(context, "nexus_ic_check", "drawable");
        for (int i = 0; i < strArr.length; i++) {
            boolean zGlobal = LuaBridge.global(strArr[i]);
            Button button = buttonArr[i];
            if (button != null) {
                button.setSelected(zGlobal);
                buttonArr[i].setEnabled(true);
                markChosen(buttonArr[i], zGlobal, iResourceId);
            }
            Button button2 = buttonArr2[i];
            if (button2 != null) {
                button2.setSelected(!zGlobal);
                buttonArr2[i].setEnabled(true);
                markChosen(buttonArr2[i], !zGlobal, iResourceId);
            }
        }
    }

    private static void markChosen(Button button, boolean z, int i) {
        if (z && i != 0) {
            button.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, i, 0);
        } else {
            button.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
        }
    }

    private static LinearLayout.LayoutParams footerParams(Context context) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.setMargins(dp(context, 4), 0, dp(context, 4), 0);
        return layoutParams;
    }

    private static int dp(Context context, int i) {
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    static String modulesDir() {
        return new File(app.getFilesDir(), MODULES_DIR).getAbsolutePath();
    }

    static void log(String str) {
        Log.e(TAG, str);
    }

    private static void importUri(final Uri uri) {
        if (executor == null) {
            String str = failure;
            if (str == null) {
                str = "executor not loaded";
            }
            importFailed(str);
            return;
        }
        new Thread(new Runnable() { // from class: org.vekendian.nexus.modules.NexusHost.7
            @Override // java.lang.Runnable
            public void run() {
                NexusHost.importUriNow(uri);
            }
        }, "NexusModules:import").start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void importUriNow(Uri uri) {
        String strProbeReadable = probeReadable(uri);
        if (strProbeReadable != null) {
            importFailed(strProbeReadable);
            return;
        }
        try {
            String strAdd = executor.add(app, uri);
            StringBuilder sb = new StringBuilder();
            sb.append("import -> ");
            sb.append(strAdd == null ? "rejected" : strAdd);
            log(sb.toString());
            if (strAdd == null) {
                importFailed("the picked file is not a loadable module (.lua or .jar)");
            } else {
                rerender();
            }
        } catch (Throwable th) {
            importFailed(ModuleLoader.describe(th));
        }
    }

    private static String probeReadable(Uri uri) {
        Throwable th;
        InputStream inputStreamOpenInputStream;
        try {
            inputStreamOpenInputStream = app.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (Throwable unused) {
                    }
                }
                return "the picked file cannot be opened";
            }
            try {
                if (inputStreamOpenInputStream.read() < 0) {
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (Throwable unused2) {
                        }
                    }
                    return "the picked file is empty";
                }
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (Throwable unused3) {
                    }
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                try {
                    String strDescribe = ModuleLoader.describe(th);
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (Throwable unused4) {
                        }
                    }
                    return strDescribe;
                } catch (Throwable th3) {
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (Throwable unused5) {
                        }
                    }
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            inputStreamOpenInputStream = null;
        }
    }

    private static void importFailed(final String str) {
        log("import failed: " + str);
        Activity activity2 = activity;
        if (activity2 == null || app == null) {
            return;
        }
        activity2.runOnUiThread(new Runnable() { // from class: org.vekendian.nexus.modules.NexusHost.8
            @Override // java.lang.Runnable
            public void run() {
                NexusToast.show(NexusHost.app, "Module not added: " + str, 2);
            }
        });
    }

    private static void ensureExecutor() {
        Context context;
        int i;
        if (executor != null || failure != null || (context = app) == null || (i = rawId) == 0) {
            return;
        }
        File fileExtract = ModuleLoader.extract(context, i);
        if (fileExtract == null) {
            failure = "executor asset unavailable";
            return;
        }
        ModuleLoader.Meta meta = new ModuleLoader.Meta();
        String[] strArr = new String[1];
        Object objLoad = ModuleLoader.load(app, NexusHost.class.getClassLoader(), fileExtract, meta, strArr);
        if (objLoad == null) {
            failure = strArr[0];
            return;
        }
        if (!(objLoad instanceof NexusExecutor)) {
            failure = "entry class does not implement NexusExecutor";
            return;
        }
        module = objLoad;
        executor = (NexusExecutor) objLoad;
        moduleName = meta.name.length() == 0 ? "Nexus module" : meta.name;
        moduleVersion = meta.version;
        ModuleLoader.call(objLoad, "onLoad", new Class[]{ModuleApi.class}, new Object[]{api}, strArr);
        String str = strArr[0];
        if (str != null) {
            failure = str;
        }
        log("Module Registry loaded: " + moduleName + " v" + moduleVersion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void draw(Activity activity2, int[] iArr) {
        int i;
        String str;
        View viewFindViewById = activity2.findViewById(iArr[0]);
        if (viewFindViewById instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) viewFindViewById;
            viewGroup.removeAllViews();
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(activity2);
            List<ModuleInfo> listModules = null;
            NexusExecutor nexusExecutor = executor;
            if (nexusExecutor != null) {
                try {
                    listModules = nexusExecutor.modules();
                } catch (Throwable th) {
                    log("modules() failed: " + ModuleLoader.describe(th));
                }
            }
            if (listModules != null) {
                i = 0;
                for (ModuleInfo moduleInfo : listModules) {
                    ModuleCards.bind(layoutInflaterFrom, viewGroup, iArr, moduleInfo.name(), moduleMeta(activity2, moduleInfo), moduleDesc(activity2, iArr, moduleInfo), statusColor(activity2, moduleInfo), moduleInfo);
                    i++;
                }
            } else {
                i = 0;
            }
            View viewFindViewById2 = activity2.findViewById(iArr[1]);
            if (viewFindViewById2 != null) {
                if (i == 0 && (str = failure) != null && (viewFindViewById2 instanceof TextView)) {
                    ((TextView) viewFindViewById2).setText(str);
                }
                viewFindViewById2.setVisibility(i != 0 ? I_LOADED : 0);
            }
        }
    }

    private static String moduleMeta(Context context, ModuleInfo moduleInfo) {
        String strPath = moduleInfo.path() == null ? "" : moduleInfo.path();
        String strModulesDir = modulesDir();
        String strSubstring = strPath.startsWith(strModulesDir) ? strPath.substring(strModulesDir.length()) : strPath;
        while (strSubstring.startsWith("/")) {
            strSubstring = strSubstring.substring(1);
        }
        if (strSubstring.length() == 0) {
            strSubstring = new File(strPath).getName();
        }
        String str = strSubstring + String.format(Locale.US, " · %.1f KB", Double.valueOf(moduleInfo.size() / 1024.0d));
        if (moduleInfo.autostart()) {
            str = str + " · " + text(context, "nexus_str_extension_autostart", "autostart");
        }
        if (moduleInfo.type() == ModuleInfo.Type.JAR) {
            return str + " · " + text(context, "nexus_str_extension_jar", "JAR Module");
        }
        if (moduleInfo.type() != ModuleInfo.Type.DEX) {
            return str;
        }
        return str + " · " + text(context, "nexus_str_extension_dex", "DEX Module");
    }

    static int statusColor(Context context, ModuleInfo moduleInfo) {
        if (moduleInfo.type() == ModuleInfo.Type.JAR || moduleInfo.type() == ModuleInfo.Type.DEX) {
            return color(context, "nexus_ok");
        }
        int iState = moduleInfo.state();
        if (iState == 1) {
            return color(context, "nexus_ok");
        }
        if (iState == 2) {
            return color(context, "nexus_text");
        }
        if (iState == 4) {
            return color(context, "nexus_bad");
        }
        return color(context, "nexus_text2");
    }

    private static String moduleDesc(Activity activity2, int[] iArr, ModuleInfo moduleInfo) {
        if (moduleInfo.type() == ModuleInfo.Type.JAR || moduleInfo.type() == ModuleInfo.Type.DEX) {
            return activity2.getString(iArr[I_LOADED]);
        }
        int iState = moduleInfo.state();
        if (iState == 1) {
            return activity2.getString(iArr[I_RUN]);
        }
        if (iState == 2) {
            return activity2.getString(iArr[I_FIN]);
        }
        if (iState == 3) {
            return activity2.getString(iArr[I_STOP]);
        }
        if (iState != 4) {
            return (moduleInfo.description() == null || moduleInfo.description().length() == 0) ? activity2.getString(iArr[I_IDLE]) : moduleInfo.description();
        }
        return activity2.getString(iArr[I_ERROR]).replace("%s", moduleInfo.message() == null ? "?" : moduleInfo.message());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void removeModule(ModuleInfo moduleInfo) {
        if (executor == null || moduleInfo == null) {
            return;
        }
        try {
            log("remove " + moduleInfo.path() + " -> " + executor.remove(moduleInfo.path()));
        } catch (Throwable th) {
            log("remove failed: " + ModuleLoader.describe(th));
        }
        rerender();
    }

    static void rerender() {
        final Activity activity2 = activity;
        final int[] iArr = ids;
        if (activity2 == null || iArr == null) {
            return;
        }
        activity2.runOnUiThread(new Runnable() { // from class: org.vekendian.nexus.modules.NexusHost.9
            @Override // java.lang.Runnable
            public void run() {
                Activity unused = NexusHost.activity = activity2;
                NexusHost.draw(activity2, iArr);
            }
        });
    }

    static void onRemoveClicked(final ModuleInfo moduleInfo) {
        if (moduleInfo == null) {
            return;
        }
        Activity activity2 = activity;
        int[] iArr = ids;
        if (activity2 == null || iArr == null) {
            removeModule(moduleInfo);
            return;
        }
        Context contextDialogContext = dialogContext();
        if (contextDialogContext == null) {
            removeModule(moduleInfo);
            return;
        }
        AlertDialog.Builder title = new AlertDialog.Builder(contextDialogContext).setTitle(iArr[I_REMOVE_TITLE]);
        int i = iArr[I_REMOVE_MSG];
        Object[] objArr = new Object[1];
        objArr[0] = moduleInfo.name() == null ? moduleInfo.path() : moduleInfo.name();
        showDialog(contextDialogContext, title.setMessage(contextDialogContext.getString(i, objArr)).setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: org.vekendian.nexus.modules.NexusHost.10
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
                NexusHost.removeModule(moduleInfo);
            }
        }).setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) null).create());
    }
}
