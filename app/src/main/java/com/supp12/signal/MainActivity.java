package com.supp12.signal;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;

public class MainActivity extends Activity {

    private static final String URL = "https://sup12.freed091266.workers.dev/x/ee64ec2e2a0e4793874c52744d5a4389";
    private static final String STATE_ENTERED_GAME = "entered_game";

    private static final int NAVY = Color.rgb(7, 3, 18);
    private static final int DEEP_PURPLE = Color.rgb(18, 8, 31);
    private static final int MAGENTA = Color.rgb(255, 43, 154);
    private static final int CYAN = Color.rgb(49, 230, 193);
    private static final int AMBER = Color.rgb(255, 196, 49);
    private static final int LAVENDER = Color.rgb(246, 237, 255);
    private static final int MUTED = Color.rgb(177, 157, 194);

    private WebView webView;
    private boolean hasEnteredGame;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(NAVY);
        getWindow().setNavigationBarColor(NAVY);

        webView = new WebView(this);
        webView.setBackgroundColor(NAVY);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        webView.setWebViewClient(new WebViewClient());
        if (savedInstanceState != null) {
            hasEnteredGame = savedInstanceState.getBoolean(STATE_ENTERED_GAME, false);
            if (hasEnteredGame) {
                setContentView(webView);
                webView.restoreState(savedInstanceState);
                return;
            }
        }

        showWelcomeScreen();
    }

    private void showWelcomeScreen() {
        FrameLayout root = new FrameLayout(this);
        root.setBackground(createBackground());

        View glow = new View(this);
        glow.setBackground(circleDrawable(Color.rgb(39, 11, 55)));
        FrameLayout.LayoutParams glowParams = new FrameLayout.LayoutParams(dp(300), dp(300));
        glowParams.gravity = Gravity.TOP | Gravity.END;
        glowParams.leftMargin = dp(120);
        glowParams.topMargin = -dp(100);
        root.addView(glow, glowParams);

        View glowSmall = new View(this);
        glowSmall.setBackground(circleDrawable(Color.rgb(42, 7, 38)));
        FrameLayout.LayoutParams smallGlowParams = new FrameLayout.LayoutParams(dp(190), dp(190));
        smallGlowParams.gravity = Gravity.BOTTOM | Gravity.START;
        smallGlowParams.leftMargin = -dp(75);
        smallGlowParams.bottomMargin = dp(65);
        root.addView(glowSmall, smallGlowParams);

        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(dp(28), dp(26), dp(28), dp(24));

        TextView eyebrow = textView("SUPP / 12", 12, AMBER);
        eyebrow.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        eyebrow.setLetterSpacing(.22f);
        content.addView(eyebrow, wrap());

        Space spacerTop = new Space(this);
        content.addView(spacerTop, new LinearLayout.LayoutParams(1, dp(68)));

        TextView title = textView("AVIATOR\nSIGNAL", 42, LAVENDER);
        title.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        title.setLetterSpacing(.02f);
        content.addView(title, wrap());

        TextView subtitle = textView("SECURE ROUND SCAN  •  SUPP12", 13, CYAN);
        subtitle.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        subtitle.setLetterSpacing(.08f);
        LinearLayout.LayoutParams subtitleParams = wrap();
        subtitleParams.topMargin = dp(16);
        content.addView(subtitle, subtitleParams);

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(18), dp(18), dp(18), dp(18));
        card.setBackground(roundDrawableWithStroke(DEEP_PURPLE, MAGENTA, dp(20), dp(1)));
        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        cardParams.topMargin = dp(32);
        content.addView(card, cardParams);

        TextView cardLabel = textView("ACCESS CHECK", 11, MAGENTA);
        cardLabel.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        cardLabel.setLetterSpacing(.14f);
        card.addView(cardLabel, wrap());

        TextView disclaimer = textView(getString(R.string.disclaimer_message), 16, LAVENDER);
        disclaimer.setLineSpacing(0, 1.15f);
        LinearLayout.LayoutParams disclaimerParams = wrap();
        disclaimerParams.topMargin = dp(10);
        card.addView(disclaimer, disclaimerParams);

        TextView continueButton = textView("RUN SIGNAL", 14, Color.WHITE);
        continueButton.setGravity(Gravity.CENTER);
        continueButton.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        continueButton.setLetterSpacing(.12f);
        continueButton.setBackground(buttonGradient());
        continueButton.setElevation(dp(4));
        continueButton.setOnClickListener(v -> {
            hasEnteredGame = true;
            setContentView(webView);
            webView.loadUrl(URL);
        });
        LinearLayout.LayoutParams buttonParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(54));
        buttonParams.topMargin = dp(24);
        card.addView(continueButton, buttonParams);

        TextView exitButton = textView(getString(R.string.disclaimer_exit), 14, MUTED);
        exitButton.setGravity(Gravity.CENTER);
        exitButton.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        exitButton.setLetterSpacing(.1f);
        exitButton.setOnClickListener(v -> finish());
        LinearLayout.LayoutParams exitParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(48));
        exitParams.topMargin = dp(8);
        card.addView(exitButton, exitParams);

        TextView footer = textView("SCAN SMART  •  STAY SHARP", 11, AMBER);
        footer.setGravity(Gravity.CENTER);
        footer.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        footer.setLetterSpacing(.12f);
        LinearLayout.LayoutParams footerParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        footerParams.topMargin = dp(22);
        content.addView(footer, footerParams);

        FrameLayout.LayoutParams contentParams = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        contentParams.gravity = Gravity.TOP;
        root.addView(content, contentParams);
        setContentView(root);
    }

    private TextView textView(String text, float size, int color) {
        TextView view = new TextView(this);
        view.setText(text);
        view.setTextSize(size);
        view.setTextColor(color);
        return view;
    }

    private LinearLayout.LayoutParams wrap() {
        return new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
    }

    private GradientDrawable createBackground() {
        return new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{Color.rgb(20, 5, 30), NAVY});
    }

    private GradientDrawable buttonGradient() {
        GradientDrawable drawable = new GradientDrawable(
                GradientDrawable.Orientation.LEFT_RIGHT,
                new int[]{MAGENTA, Color.rgb(155, 98, 230), CYAN});
        drawable.setCornerRadius(dp(14));
        return drawable;
    }

    private GradientDrawable roundDrawableWithStroke(int color, int strokeColor, int radius, int width) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(color);
        drawable.setCornerRadius(radius);
        drawable.setStroke(width, strokeColor);
        return drawable;
    }

    private GradientDrawable circleDrawable(int color) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(color);
        drawable.setShape(GradientDrawable.OVAL);
        return drawable;
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        outState.putBoolean(STATE_ENTERED_GAME, hasEnteredGame);
        super.onSaveInstanceState(outState);
        webView.saveState(outState);
    }

    @Override
    public void onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
