/*
 * ASN Calc. — kalkulator Android, bagian dari ASN Suite (ASN Studio).
 *
 * Copyright (C) 2026 Alpi Sukrian Nasution
 *
 * Program ini adalah perangkat lunak bebas: Anda dapat mendistribusikan dan/atau
 * memodifikasinya berdasarkan ketentuan GNU General Public License versi 3
 * sebagaimana diterbitkan oleh Free Software Foundation. Lihat berkas LICENSE.
 */

package com.asnstudio.asncalc.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.asnstudio.asncalc.R;

public final class AsnSnack {
    private static final String TAG = AsnSnack.class.getName();
    private static final int DURATION_MS = 4000;

    private AsnSnack() {}

    public static void show(Activity activity, @StringRes int message) {
        if (activity.isFinishing()) return;
        final ViewGroup content = activity.findViewById(android.R.id.content);
        if (!(content instanceof FrameLayout)) return;

        View old = content.findViewWithTag(TAG);
        if (old != null) content.removeView(old);

        final float d = activity.getResources().getDisplayMetrics().density;

        final LinearLayout bar = new LinearLayout(activity);
        bar.setTag(TAG);
        bar.setOrientation(LinearLayout.HORIZONTAL);
        bar.setGravity(Gravity.CENTER_VERTICAL);
        bar.setBackgroundResource(R.drawable.asn_snackbar_bg);
        bar.setMinimumHeight(Math.round(48 * d));
        bar.setPadding(Math.round(16 * d), Math.round(12 * d), Math.round(16 * d), Math.round(12 * d));
        bar.setClickable(true);
        bar.setAccessibilityLiveRegion(View.ACCESSIBILITY_LIVE_REGION_POLITE);

        TextView text = new TextView(activity);
        text.setText(message);
        text.setTextSize(14);
        text.setIncludeFontPadding(false);
        text.setLineSpacing(Math.round(4 * d), 1f);
        text.setTextColor(ContextCompat.getColor(activity, R.color.asn_text_primary));
        text.setTypeface(ResourcesCompat.getFont(activity, R.font.manrope_regular));
        bar.addView(text, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT, Gravity.BOTTOM);
        int margin = Math.round(16 * d);
        params.setMargins(margin, 0, margin, margin + bottomInset(activity, content));
        content.addView(bar, params);

        bar.setAlpha(0f);
        bar.setTranslationY(16 * d);
        bar.animate().alpha(1f).translationY(0f).setDuration(250)
                .setInterpolator(AnimationUtils.loadInterpolator(activity, R.interpolator.asn_ease_decelerate))
                .start();

        bar.postDelayed(new Runnable() {
            @Override
            public void run() {
                dismiss(content, bar);
            }
        }, DURATION_MS);
    }

    private static void dismiss(final ViewGroup content, final View bar) {
        if (bar.getParent() == null) return;
        bar.animate().cancel();
        bar.animate().alpha(0f).setDuration(150).setListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                content.removeView(bar);
            }
        }).start();
    }

    private static int bottomInset(Activity activity, ViewGroup content) {
        WindowInsetsCompat insets = ViewCompat.getRootWindowInsets(content);
        if (insets == null) return 0;
        int bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout()).bottom;
        int[] location = new int[2];
        content.getLocationInWindow(location);
        int decorHeight = activity.getWindow().getDecorView().getHeight();
        int below = Math.max(0, decorHeight - (location[1] + content.getHeight()));
        return Math.max(0, bars - below);
    }
}
