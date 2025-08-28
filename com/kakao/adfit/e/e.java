package com.kakao.adfit.e;

import android.content.Context;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.kakao.adfit.ads.R.id;
import com.kakao.adfit.ads.R.layout;
import com.kakao.adfit.ads.R.string;
import com.kakao.adfit.n.j;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class e extends LinearLayout {
    private final View a;
    private final ImageView b;
    private final TextView c;
    private final TextView d;
    private final TextView e;
    private final Button f;
    private final GradientDrawable g;
    private final ProgressBar h;
    private final View i;

    public e(Context context0, AttributeSet attributeSet0, int v) {
        public static final class a extends ViewOutlineProvider {
            final float a;

            public a(float f) {
                this.a = f;
                super();
            }

            @Override  // android.view.ViewOutlineProvider
            public void getOutline(View view0, Outline outline0) {
                A.checkNotNullParameter(view0, "view");
                A.checkNotNullParameter(outline0, "outline");
                outline0.setRoundRect(0, 0, view0.getWidth(), view0.getHeight(), this.a);
                outline0.setAlpha(0.88f);
            }
        }

        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        LayoutInflater.from(context0).inflate(layout.adfit_bizboard_expandable_multi_item_view, this, true);
        this.setOrientation(1);
        View view0 = this.findViewById(id.cardView);
        A.checkNotNullExpressionValue(view0, "findViewById(R.id.cardView)");
        this.a = view0;
        View view1 = view0.findViewById(id.imageView);
        A.checkNotNullExpressionValue(view1, "cardView.findViewById(R.id.imageView)");
        this.b = (ImageView)view1;
        View view2 = view0.findViewById(id.titleTextView);
        A.checkNotNullExpressionValue(view2, "cardView.findViewById(R.id.titleTextView)");
        this.c = (TextView)view2;
        View view3 = view0.findViewById(id.priceTextView);
        A.checkNotNullExpressionValue(view3, "cardView.findViewById(R.id.priceTextView)");
        this.d = (TextView)view3;
        View view4 = view0.findViewById(id.originalPriceTextView);
        A.checkNotNullExpressionValue(view4, "cardView.findViewById(R.id.originalPriceTextView)");
        this.e = (TextView)view4;
        View view5 = view0.findViewById(id.ctaButton);
        A.checkNotNullExpressionValue(view5, "cardView.findViewById(R.id.ctaButton)");
        this.f = (Button)view5;
        Drawable drawable0 = ((Button)view5).getBackground();
        A.checkNotNull(drawable0, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        this.g = (GradientDrawable)drawable0;
        View view6 = this.findViewById(id.loadingProgressBar);
        A.checkNotNullExpressionValue(view6, "findViewById(R.id.loadingProgressBar)");
        this.h = (ProgressBar)view6;
        View view7 = this.findViewById(id.errorLayout);
        view7.setBackgroundColor(0);
        ((TextView)view7.findViewById(id.errorMessageView)).setText(string.adfit_error_message_image_loading_error);
        A.checkNotNullExpressionValue(view7, "findViewById<View>(R.id.…mage_loading_error)\n    }");
        this.i = view7;
        view0.setOutlineProvider(new a(j.a(context0, 4.0f)));
        view0.setClipToOutline(true);
    }

    public e(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public final View getCardView() {
        return this.a;
    }

    public final Button getCtaButton() {
        return this.f;
    }

    public final GradientDrawable getCtaButtonBackgroundDrawable() {
        return this.g;
    }

    public final View getErrorLayout() {
        return this.i;
    }

    public final ImageView getImageView() {
        return this.b;
    }

    public final ProgressBar getLoadingProgressBar() {
        return this.h;
    }

    public final TextView getOriginalPriceTextView() {
        return this.e;
    }

    public final TextView getPriceTextView() {
        return this.d;
    }

    public final TextView getTitleTextView() {
        return this.c;
    }
}

