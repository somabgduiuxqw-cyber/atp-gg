package org.vekendian.nexus.modules;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
final class NexusToast {
    static final int ERROR = 2;
    private static final long LONG_MS = 2600;
    static final int NEUTRAL = 0;
    static final int OK = 1;
    private static final long SHORT_MS = 1600;

    private NexusToast() {
    }

    static void show(final Context context, final String str, final int i) {
        if (context == null || str == null || str.length() == 0) {
            return;
        }
        if (NexusHost.app() != null) {
            context = NexusHost.app();
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: org.vekendian.nexus.modules.NexusToast.1
            @Override // java.lang.Runnable
            public void run() {
                NexusToast.present(context, str, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void present(final Context context, String str, int i) {
        try {
            final WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager == null) {
                return;
            }
            final View viewBuild = build(context, str, i);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, overlayType(), 24, -3);
            layoutParams.gravity = 81;
            layoutParams.y = -dp(context, 104);
            windowManager.addView(viewBuild, layoutParams);
            viewBuild.setTranslationY(dp(context, 100));
            viewBuild.setAlpha(0.0f);
            viewBuild.animate().translationY(0.0f).alpha(1.0f).setDuration(200L).setInterpolator(new DecelerateInterpolator()).start();
            viewBuild.setOnTouchListener(new View.OnTouchListener() { // from class: org.vekendian.nexus.modules.NexusToast.2
                private long startTime;
                private float startY;

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    int action = motionEvent.getAction();
                    if (action == 0) {
                        this.startY = motionEvent.getRawY();
                        this.startTime = System.currentTimeMillis();
                        return true;
                    }
                    if (action != 1) {
                        if (action == 2) {
                            float rawY = motionEvent.getRawY() - this.startY;
                            if (rawY > 0.0f) {
                                view.setTranslationY(NexusToast.dp(context, 50) * (rawY / NexusToast.dp(context, 100)));
                            }
                            return true;
                        }
                        if (action != 3) {
                            return false;
                        }
                    }
                    float rawY2 = motionEvent.getRawY() - this.startY;
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.startTime;
                    if (rawY2 > NexusToast.dp(context, 50) || (rawY2 > NexusToast.dp(context, 20) && jCurrentTimeMillis < 200)) {
                        NexusToast.dismissWithAnimation(viewBuild, windowManager);
                    } else {
                        view.animate().translationY(0.0f).setDuration(150L).start();
                    }
                    return true;
                }
            });
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: org.vekendian.nexus.modules.NexusToast.3
                @Override // java.lang.Runnable
                public void run() {
                    NexusToast.dismissWithAnimation(viewBuild, windowManager);
                }
            }, i == 0 ? SHORT_MS : LONG_MS);
        } catch (Throwable th) {
            NexusHost.log("toast failed: " + ModuleLoader.describe(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void dismissWithAnimation(final View view, final WindowManager windowManager) {
        if (view == null || windowManager == null) {
            return;
        }
        view.animate().translationY(dp(view.getContext(), 100)).alpha(0.0f).setDuration(150L).setInterpolator(new AccelerateInterpolator()).withEndAction(new Runnable() { // from class: org.vekendian.nexus.modules.NexusToast$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                windowManager.removeView(view);
            }
        }).start();
    }

    private static View build(Context context, String str, int i) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        int iResourceId = NexusHost.resourceId(context, "nexus_bg_toast", "drawable");
        if (iResourceId != 0) {
            linearLayout.setBackgroundResource(iResourceId);
        }
        linearLayout.setPadding(dp(context, 16), dp(context, 12), dp(context, 20), dp(context, 12));
        View view = new View(context);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(dotColor(context, i));
        view.setBackground(gradientDrawable);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dp(context, 8), dp(context, 8));
        layoutParams.rightMargin = dp(context, 12);
        linearLayout.addView(view, layoutParams);
        TextView textView = new TextView(context);
        textView.setText(str);
        int iResourceId2 = NexusHost.resourceId(context, "nexus_text", "color");
        if (iResourceId2 != 0) {
            textView.setTextColor(iResourceId2);
        }
        textView.setTextSize(14.0f);
        textView.setMaxWidth(dp(context, 280));
        linearLayout.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(linearLayout);
        return frameLayout;
    }

    private static int dotColor(Context context, int i) {
        int iResourceId = NexusHost.resourceId(context, i == 1 ? "nexus_ok" : i == 2 ? "nexus_bad" : "nexus_orange", "color");
        if (iResourceId != 0) {
            try {
                return context.getResources().getColor(iResourceId);
            } catch (Throwable unused) {
            }
        }
        if (i == 1) {
            return -11870592;
        }
        return i == 2 ? -41892 : -34304;
    }

    private static int overlayType() {
        return Build.VERSION.SDK_INT >= 26 ? 2038 : 2002;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int dp(Context context, int i) {
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
