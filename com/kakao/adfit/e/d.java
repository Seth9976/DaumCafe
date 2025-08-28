package com.kakao.adfit.e;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout.LayoutParams;
import android.widget.ImageView.ScaleType;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.kakao.adfit.ads.R.id;
import com.kakao.adfit.ads.R.layout;
import com.kakao.adfit.ads.R.string;
import com.kakao.adfit.ads.media.widget.ImageMediaView;
import com.kakao.adfit.d.l0;
import com.kakao.adfit.d.u;
import com.kakao.adfit.d.v;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class d extends g implements u {
    public abstract class a {
        public static final int[] a;

        static {
            int[] arr_v = new int[l0.values().length];
            try {
                arr_v[l0.a.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[l0.b.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[l0.c.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[l0.d.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            a.a = arr_v;
        }
    }

    private l0 m;
    private final ImageMediaView n;
    private final View o;
    private final ViewGroup p;
    private final ProgressBar q;
    private final Button r;
    private final ImageView s;
    private float t;

    public d(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.m = l0.a;
        ImageMediaView imageMediaView0 = new ImageMediaView(context0, attributeSet0, v);
        imageMediaView0.setImageDrawable(this.getDefaultImageDrawable());
        imageMediaView0.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageMediaView0.setAdjustViewBounds(true);
        imageMediaView0.setFocusable(false);
        imageMediaView0.setImportantForAccessibility(2);
        imageMediaView0.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 17));
        this.n = imageMediaView0;
        View view0 = LayoutInflater.from(context0).inflate(layout.adfit_bizboard_image_ad_layout, this.getWrapperLayout(), false);
        A.checkNotNullExpressionValue(view0, "from(context).inflate(R.…ut, wrapperLayout, false)");
        this.o = view0;
        View view1 = this.getPanelLayout().findViewById(id.errorLayout);
        A.checkNotNull(view1, "null cannot be cast to non-null type android.view.ViewGroup");
        ((TextView)((ViewGroup)view1).findViewById(id.errorMessageView)).setText(string.adfit_error_message_image_loading_error);
        this.p = (ViewGroup)view1;
        View view2 = this.getPanelLayout().findViewById(id.loadingProgressBar);
        A.checkNotNullExpressionValue(view2, "panelLayout.findViewById(R.id.loadingProgressBar)");
        this.q = (ProgressBar)view2;
        View view3 = this.getPanelLayout().findViewById(id.ctaButton);
        A.checkNotNullExpressionValue(view3, "panelLayout.findViewById(R.id.ctaButton)");
        this.r = (Button)view3;
        View view4 = this.getPanelLayout().findViewById(id.closeButton);
        A.checkNotNullExpressionValue(view4, "panelLayout.findViewById(R.id.closeButton)");
        this.s = (ImageView)view4;
        this.t = 1.777778f;
        this.getWrapperLayout().addView(this.getImageView());
        this.getWrapperLayout().addView(this.getPanelLayout());
        this.getWrapperLayout().setAspectRatio(this.getAspectRatio());
        this.getImageView().setAspectRatio(this.getAspectRatio());
        this.getImageView().setOnClickListener(new k(this, 0));
        ((ViewGroup)view1).setOnClickListener(new k(this, 1));
        this.getCtaButton().setOnClickListener(new k(this, 2));
        ((ImageView)view4).setOnClickListener(new k(this, 3));
    }

    public d(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    private static final void a(d d0, View view0) {
        A.checkNotNullParameter(d0, "this$0");
        v v0 = (v)d0.getViewModel();
        if(v0 != null) {
            v0.w();
        }
    }

    private static final void b(d d0, View view0) {
        A.checkNotNullParameter(d0, "this$0");
        v v0 = (v)d0.getViewModel();
        if(v0 != null) {
            v0.f();
        }
    }

    private static final void c(d d0, View view0) {
        A.checkNotNullParameter(d0, "this$0");
        v v0 = (v)d0.getViewModel();
        if(v0 != null) {
            v0.i();
        }
    }

    private static final void d(d d0, View view0) {
        A.checkNotNullParameter(d0, "this$0");
        v v0 = (v)d0.getViewModel();
        if(v0 != null) {
            v0.p();
        }
    }

    @Override  // com.kakao.adfit.d.u
    public void d() {
        l0 l00;
        v v0 = (v)this.getViewModel();
        if(v0 == null) {
            l00 = l0.a;
        }
        else {
            l00 = v0.a();
            if(l00 == null) {
                l00 = l0.a;
            }
        }
        if(l00 == this.m) {
            return;
        }
        this.m = l00;
        switch(a.a[l00.ordinal()]) {
            case 1: {
                this.o();
                return;
            }
            case 2: {
                this.q();
                return;
            }
            case 3: {
                this.p();
                return;
            }
            case 4: {
                this.n();
            }
        }
    }

    @Override  // com.kakao.adfit.e.a
    public float getAspectRatio() {
        return this.t;
    }

    @Override  // com.kakao.adfit.e.g
    public Button getCtaButton() {
        return this.r;
    }

    @Override  // com.kakao.adfit.e.a
    public ImageView getImageView() {
        return this.getImageView();
    }

    public ImageMediaView getImageView() {
        return this.n;
    }

    @Override  // com.kakao.adfit.e.a
    public View getPanelLayout() {
        return this.o;
    }

    @Override  // com.kakao.adfit.e.a
    public void k() {
        this.getPanelLayout().setVisibility(8);
    }

    private final void n() {
        this.p.setVisibility(0);
        this.q.setVisibility(8);
    }

    private final void o() {
        this.p.setVisibility(8);
        this.q.setVisibility(8);
    }

    private final void p() {
        this.p.setVisibility(8);
        this.q.setVisibility(8);
    }

    private final void q() {
        this.p.setVisibility(8);
        int v = this.getVisibility();
        this.q.setVisibility(v);
    }

    public void r() {
        com.kakao.adfit.d.u.a.a(this);
    }

    @Override  // com.kakao.adfit.e.a
    public void setAspectRatio(float f) {
        if(this.t != f) {
            this.t = f;
            this.getWrapperLayout().setAspectRatio(f);
            this.getImageView().setAspectRatio(f);
        }
    }

    public final void setImageAdViewModel(v v0) {
        if(A.areEqual(this.getViewModel(), v0)) {
            return;
        }
        this.setViewModel(v0);
        this.r();
    }

    @Override  // com.kakao.adfit.d.s
    public void updateImageAdImage() {
        Drawable drawable0;
        ImageMediaView imageMediaView0 = this.getImageView();
        v v0 = (v)this.getViewModel();
        if(v0 == null) {
            drawable0 = this.getDefaultImageDrawable();
        }
        else {
            drawable0 = v0.l();
            if(drawable0 == null) {
                drawable0 = this.getDefaultImageDrawable();
            }
        }
        imageMediaView0.setImageDrawable(drawable0);
    }

    @Override  // com.kakao.adfit.d.s
    public void updateImageAdSize() {
        v v0 = (v)this.getViewModel();
        if(v0 == null) {
            return;
        }
        this.setAspectRatio(((float)v0.e()) / ((float)v0.c()));
    }
}

