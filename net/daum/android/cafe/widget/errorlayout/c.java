package net.daum.android.cafe.widget.errorlayout;

import android.content.Context;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout.LayoutParams;
import android.widget.LinearLayout;
import android.widget.TextView;
import kotlin.jvm.internal.A;
import m.a;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.util.z0;

public final class c {
    public static final int $stable = 8;
    public final Context a;
    public final int b;
    public final LinearLayout c;
    public final int d;
    public final int e;

    public c(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super();
        this.a = context0;
        LinearLayout linearLayout0 = new LinearLayout(context0);
        this.c = linearLayout0;
        int v = (int)TypedValue.applyDimension(1, 18.0f, context0.getResources().getDisplayMetrics());
        linearLayout0.setPadding(v, 0, v, 0);
        linearLayout0.setGravity(1);
        linearLayout0.setOrientation(1);
        this.d = (int)TypedValue.applyDimension(1, 42.0f, context0.getResources().getDisplayMetrics());
        this.b = z0.dp2px(24.0f);
        this.e = context0.getColor(Q0.type_2);
    }

    public final TextView a(int v, CharSequence charSequence0) {
        TextView textView0 = new TextView(this.a);
        LinearLayout.LayoutParams linearLayout$LayoutParams0 = new LinearLayout.LayoutParams(-2, -2);
        linearLayout$LayoutParams0.topMargin = z0.dp2px(12);
        linearLayout$LayoutParams0.gravity = 1;
        textView0.setLayoutParams(linearLayout$LayoutParams0);
        textView0.setPadding(v, 0, v, 0);
        textView0.setGravity(1);
        textView0.setText(charSequence0);
        textView0.setMaxWidth(z0.dp2px(280));
        textView0.setTextColor(this.e);
        textView0.setTextSize(14.0f);
        textView0.setLineSpacing(((float)z0.sp2px(4.0f)), 1.0f);
        return textView0;
    }

    public final c addBackButton(View.OnClickListener view$OnClickListener0) {
        this.addButton(T0.error_layout_button_back, Z0.ErrorLayout_button_back, view$OnClickListener0);
        return this;
    }

    public final c addButton(int v, int v1, View.OnClickListener view$OnClickListener0) {
        int v2 = S0.comm_btn_create;
        int v3 = Q0.selector_text_only_white_disabled_white_disable;
        TextView textView0 = new TextView(this.a);
        LinearLayout.LayoutParams linearLayout$LayoutParams0 = new LinearLayout.LayoutParams(-2, this.d);
        linearLayout$LayoutParams0.topMargin = z0.dp2px(12);
        textView0.setLayoutParams(linearLayout$LayoutParams0);
        textView0.setText(v1);
        textView0.setTextColor(a.getColorStateList(textView0.getContext(), v3));
        textView0.setTextSize(1, 14.0f);
        textView0.setTypeface(Typeface.DEFAULT_BOLD);
        textView0.setPadding(this.b, 0, this.b, 0);
        textView0.setBackgroundResource(v2);
        ViewKt.onClick$default(textView0, 0L, 0, false, false, false, new b(view$OnClickListener0, textView0, 0), 0x1F, null);
        textView0.setIncludeFontPadding(false);
        textView0.setGravity(17);
        textView0.setId(v);
        this.c.addView(textView0);
        return this;
    }

    public final c addDescription(int v) {
        String s = this.a.getString(v);
        A.checkNotNullExpressionValue(s, "getString(...)");
        this.addDescriptionWithText(s);
        return this;
    }

    public final c addDescriptionWithAdditionalPadding(CharSequence charSequence0) {
        A.checkNotNullParameter(charSequence0, "text");
        TextView textView0 = this.a(z0.dp2px(42.0f), charSequence0);
        this.c.addView(textView0);
        return this;
    }

    public final c addDescriptionWithOption(int v, int v1) {
        return c.addDescriptionWithOption$default(this, v, v1, 0.0f, 0, 12, null);
    }

    public final c addDescriptionWithOption(int v, int v1, float f) {
        return c.addDescriptionWithOption$default(this, v, v1, f, 0, 8, null);
    }

    public final c addDescriptionWithOption(int v, int v1, float f, int v2) {
        String s = this.a.getString(v);
        A.checkNotNullExpressionValue(s, "getString(...)");
        TextView textView0 = this.a(0, s);
        textView0.setTextColor(this.a.getColor(v1));
        if(v2 != 0) {
            LinearLayout.LayoutParams linearLayout$LayoutParams0 = new LinearLayout.LayoutParams(-1, -2);
            linearLayout$LayoutParams0.topMargin = z0.dp2px(v2);
            textView0.setLayoutParams(linearLayout$LayoutParams0);
        }
        if(f != 0.0f) {
            textView0.setTextSize(f);
        }
        this.c.addView(textView0);
        return this;
    }

    public static c addDescriptionWithOption$default(c c0, int v, int v1, float f, int v2, int v3, Object object0) {
        if((v3 & 4) != 0) {
            f = 0.0f;
        }
        if((v3 & 8) != 0) {
            v2 = 0;
        }
        return c0.addDescriptionWithOption(v, v1, f, v2);
    }

    public final c addDescriptionWithText(CharSequence charSequence0) {
        A.checkNotNullParameter(charSequence0, "text");
        TextView textView0 = this.a(0, charSequence0);
        this.c.addView(textView0);
        return this;
    }

    public final c addIcon(int v) {
        ImageView imageView0 = new ImageView(this.a);
        imageView0.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        imageView0.setImageResource(v);
        this.c.addView(imageView0);
        return this;
    }

    public final c addJoinButton(View.OnClickListener view$OnClickListener0) {
        this.addButton(T0.error_layout_button_join, Z0.join, view$OnClickListener0);
        return this;
    }

    public final c addLoginButton(View.OnClickListener view$OnClickListener0) {
        this.addButton(T0.error_layout_button_login, Z0.login, view$OnClickListener0);
        return this;
    }

    public final c addMoreContentButton(View.OnClickListener view$OnClickListener0) {
        this.addButton(T0.error_layout_button_more_content, Z0.ErrorLayout_button_open_related_content, view$OnClickListener0);
        return this;
    }

    public final c addMoreContentWhiteButton(View.OnClickListener view$OnClickListener0) {
        int v = Z0.ErrorLayout_button_open_related_content;
        TextView textView0 = new TextView(this.a);
        LinearLayout.LayoutParams linearLayout$LayoutParams0 = new LinearLayout.LayoutParams(-2, -2);
        linearLayout$LayoutParams0.topMargin = z0.dp2px(12);
        textView0.setLayoutParams(linearLayout$LayoutParams0);
        textView0.setText(v);
        textView0.setTextSize(1, 14.0f);
        int v1 = z0.dp2px(24.0f);
        int v2 = z0.dp2px(13.0f);
        textView0.setPadding(v1, v2, v1, v2);
        textView0.setTextColor(textView0.getContext().getColor(Q0.type_1));
        textView0.setBackgroundResource(S0.round_50_btn);
        ViewKt.onClick$default(textView0, 0L, 0, false, false, false, new b(view$OnClickListener0, textView0, 1), 0x1F, null);
        textView0.setIncludeFontPadding(false);
        textView0.setGravity(17);
        textView0.setId(T0.error_layout_button_more_content);
        this.c.addView(textView0);
        return this;
    }

    public final c addReLoadButton(View.OnClickListener view$OnClickListener0) {
        this.addButton(T0.error_layout_button_retry, Z0.ErrorLayout_button_reload, view$OnClickListener0);
        return this;
    }

    public final c addRetryButton(View.OnClickListener view$OnClickListener0) {
        this.addButton(T0.error_layout_button_retry, Z0.ErrorLayout_button_retry, view$OnClickListener0);
        return this;
    }

    public final c addSearchButton(View.OnClickListener view$OnClickListener0) {
        this.addButton(T0.error_layout_button_search, Z0.ErrorLayout_button_search, view$OnClickListener0);
        return this;
    }

    public final View build() {
        return this.c;
    }
}

