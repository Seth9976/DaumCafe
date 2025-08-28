package com.kakao.adfit.e;

import L1.k;
import W7.d;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View.AccessibilityDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout.LayoutParams;
import android.widget.ImageView.ScaleType;
import android.widget.ImageView;
import androidx.viewpager.widget.ViewPager;
import com.kakao.adfit.ads.R.id;
import com.kakao.adfit.ads.R.layout;
import com.kakao.adfit.ads.media.widget.ImageMediaView;
import com.kakao.adfit.d.i;
import com.kakao.adfit.d.l0;
import com.kakao.adfit.d.y;
import com.kakao.adfit.d.z;
import com.kakao.adfit.n.j;
import java.util.List;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.T;

public final class f extends a implements k, y {
    static final class b extends i {
        public abstract class com.kakao.adfit.e.f.b.a {
            public static final int[] a;

            static {
                int[] arr_v = new int[l0.values().length];
                try {
                    arr_v[l0.b.ordinal()] = 1;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                try {
                    arr_v[l0.d.ordinal()] = 2;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                com.kakao.adfit.e.f.b.a.a = arr_v;
            }
        }

        private final Drawable c;

        public b(List list0, Drawable drawable0) {
            A.checkNotNullParameter(list0, "items");
            A.checkNotNullParameter(drawable0, "defaultImageDrawable");
            super(list0);
            this.c = drawable0;
        }

        private static final void a(com.kakao.adfit.d.z.a z$a0, int v, View view0) {
            A.checkNotNullParameter(z$a0, "$item");
            z$a0.a(v);
        }

        private static final void a(com.kakao.adfit.d.z.a z$a0, View view0) {
            A.checkNotNullParameter(z$a0, "$item");
            z$a0.g();
        }

        private final void a(e e0, com.kakao.adfit.d.z.a z$a0) {
            View view0 = e0.getCardView();
            StringBuilder stringBuilder0 = new StringBuilder();
            if(!T.isBlank(z$a0.j())) {
                stringBuilder0.append(z$a0.j());
            }
            if(!T.isBlank(z$a0.m())) {
                if(!T.isBlank(stringBuilder0)) {
                    stringBuilder0.append(", ");
                }
                if(T.isBlank(z$a0.h())) {
                    stringBuilder0.append(z$a0.m());
                }
                else {
                    stringBuilder0.append(z$a0.h());
                }
            }
            if(!T.isBlank(z$a0.b())) {
                if(!T.isBlank(stringBuilder0)) {
                    stringBuilder0.append(", ");
                }
                stringBuilder0.append(z$a0.b());
            }
            String s = stringBuilder0.toString();
            A.checkNotNullExpressionValue(s, "StringBuilder().apply(builderAction).toString()");
            view0.setContentDescription(s);
        }

        private final void a(e e0, com.kakao.adfit.d.z.a z$a0, int v) {
            if(z$a0.l() == null) {
                if(z$a0.a() == l0.b) {
                    e0.setOnClickListener(null);
                }
                else {
                    e0.setOnClickListener(new n(z$a0, 0));
                }
                e0.getImageView().setOnClickListener(null);
            }
            else {
                e0.setOnClickListener(new m(z$a0, v, 0));
                e0.getImageView().setOnClickListener(new m(z$a0, v, 1));
            }
            e0.getCardView().setOnClickListener(new m(z$a0, v, 2));
            e0.getCtaButton().setOnClickListener(new m(z$a0, v, 3));
        }

        @Override  // com.kakao.adfit.d.i
        public View a(ViewGroup viewGroup0) {
            A.checkNotNullParameter(viewGroup0, "container");
            Context context0 = viewGroup0.getContext();
            A.checkNotNullExpressionValue(context0, "container.context");
            return new e(context0, null, 0, 6, null);
        }

        @Override  // com.kakao.adfit.d.i
        public void a(View view0, int v) {
            A.checkNotNullParameter(view0, "v");
            com.kakao.adfit.d.z.a z$a0 = (com.kakao.adfit.d.z.a)s0.getOrNull(this.c(), this.a(v));
            if(z$a0 == null) {
                return;
            }
            this.c(((e)view0), z$a0);
            this.d(((e)view0), z$a0);
            this.b(((e)view0), z$a0);
            this.a(((e)view0), z$a0);
            this.a(((e)view0), z$a0, v);
        }

        private static final void b(com.kakao.adfit.d.z.a z$a0, int v, View view0) {
            A.checkNotNullParameter(z$a0, "$item");
            z$a0.a(v);
        }

        private final void b(e e0, com.kakao.adfit.d.z.a z$a0) {
            if(T.isBlank(z$a0.b())) {
                e0.getCtaButton().setVisibility(8);
                return;
            }
            e0.getCtaButtonBackgroundDrawable().setColor(z$a0.d());
            e0.getCtaButtonBackgroundDrawable().setAlpha(230);
            e0.getCtaButton().setText(z$a0.b());
            e0.getCtaButton().setVisibility(0);
        }

        private static final void c(com.kakao.adfit.d.z.a z$a0, int v, View view0) {
            A.checkNotNullParameter(z$a0, "$item");
            z$a0.c(v);
        }

        private final void c(e e0, com.kakao.adfit.d.z.a z$a0) {
            if(z$a0.l() == null) {
                e0.getImageView().setImageDrawable(this.c);
                switch(com.kakao.adfit.e.f.b.a.a[z$a0.a().ordinal()]) {
                    case 1: {
                        e0.getLoadingProgressBar().setVisibility(0);
                        e0.getErrorLayout().setVisibility(8);
                        return;
                    }
                    case 2: {
                        e0.getLoadingProgressBar().setVisibility(8);
                        e0.getErrorLayout().setVisibility(0);
                        return;
                    }
                    default: {
                        e0.getLoadingProgressBar().setVisibility(8);
                        e0.getErrorLayout().setVisibility(8);
                        return;
                    }
                }
            }
            e0.getImageView().setImageDrawable(z$a0.l());
            e0.getLoadingProgressBar().setVisibility(8);
            e0.getErrorLayout().setVisibility(8);
        }

        private static final void d(com.kakao.adfit.d.z.a z$a0, int v, View view0) {
            A.checkNotNullParameter(z$a0, "$item");
            z$a0.b(v);
        }

        private final void d(e e0, com.kakao.adfit.d.z.a z$a0) {
            if(T.isBlank(z$a0.j())) {
                e0.getTitleTextView().setVisibility(8);
            }
            else {
                e0.getTitleTextView().setText(z$a0.j());
                e0.getTitleTextView().setVisibility(0);
            }
            if(T.isBlank(z$a0.m())) {
                e0.getTitleTextView().setSingleLine(false);
                e0.getTitleTextView().setMaxLines(2);
                e0.getPriceTextView().setVisibility(8);
                e0.getOriginalPriceTextView().setVisibility(8);
                return;
            }
            e0.getTitleTextView().setSingleLine(true);
            e0.getTitleTextView().setMaxLines(1);
            if(T.isBlank(z$a0.h())) {
                e0.getPriceTextView().setText(z$a0.m());
                e0.getPriceTextView().setVisibility(0);
                e0.getOriginalPriceTextView().setVisibility(8);
                return;
            }
            e0.getPriceTextView().setText(z$a0.h());
            e0.getPriceTextView().setVisibility(0);
            e0.getOriginalPriceTextView().setText(z$a0.m());
            e0.getOriginalPriceTextView().setVisibility(0);
        }
    }

    private ImageMediaView m;
    private ImageMediaView n;
    private final ImageMediaView o;
    private final View p;
    private final View q;
    private final ViewPager r;
    private b s;
    private final ImageView t;
    private float u;
    private int v;
    private int w;
    private boolean x;
    private int y;
    private final Handler z;

    public f(Context context0, AttributeSet attributeSet0, int v) {
        public static final class com.kakao.adfit.e.f.a extends View.AccessibilityDelegate {
            public com.kakao.adfit.e.f.a() {
                super();
            }

            @Override  // android.view.View$AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view0, AccessibilityNodeInfo accessibilityNodeInfo0) {
                A.checkNotNullParameter(view0, "host");
                A.checkNotNullParameter(accessibilityNodeInfo0, "info");
                super.onInitializeAccessibilityNodeInfo(view0, accessibilityNodeInfo0);
                accessibilityNodeInfo0.setCollectionInfo(null);
                accessibilityNodeInfo0.setCollectionItemInfo(null);
            }
        }

        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        ImageMediaView imageMediaView0 = new ImageMediaView(context0, attributeSet0, v);
        imageMediaView0.setImageDrawable(this.getDefaultImageDrawable());
        ImageView.ScaleType imageView$ScaleType0 = ImageView.ScaleType.CENTER_CROP;
        imageMediaView0.setScaleType(imageView$ScaleType0);
        imageMediaView0.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 17));
        imageMediaView0.setVisibility(8);
        this.m = imageMediaView0;
        ImageMediaView imageMediaView1 = new ImageMediaView(context0, attributeSet0, v);
        imageMediaView1.setImageDrawable(this.getDefaultImageDrawable());
        imageMediaView1.setScaleType(imageView$ScaleType0);
        imageMediaView1.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 17));
        imageMediaView1.setVisibility(8);
        this.n = imageMediaView1;
        ImageMediaView imageMediaView2 = new ImageMediaView(context0, attributeSet0, v);
        imageMediaView2.setImageDrawable(this.getDefaultImageDrawable());
        imageMediaView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageMediaView2.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 17));
        this.o = imageMediaView2;
        View view0 = LayoutInflater.from(context0).inflate(layout.adfit_bizboard_multi_ad_layout, this.getWrapperLayout(), false);
        A.checkNotNullExpressionValue(view0, "from(context).inflate(R.…ut, wrapperLayout, false)");
        this.p = view0;
        View view1 = this.getPanelLayout().findViewById(id.bottomPanelLayout);
        A.checkNotNullExpressionValue(view1, "panelLayout.findViewById(R.id.bottomPanelLayout)");
        this.q = view1;
        View view2 = this.getBottomPanelLayout().findViewById(id.cardViewPager);
        A.checkNotNullExpressionValue(view2, "bottomPanelLayout.findViewById(R.id.cardViewPager)");
        this.r = (ViewPager)view2;
        b f$b0 = new b(h0.emptyList(), new ColorDrawable(0));
        ((ViewPager)view2).setAdapter(f$b0);
        this.s = f$b0;
        View view3 = this.getPanelLayout().findViewById(id.closeButton);
        A.checkNotNullExpressionValue(view3, "panelLayout.findViewById(R.id.closeButton)");
        this.t = (ImageView)view3;
        this.u = 1.241379f;
        this.v = -1;
        this.w = -1;
        this.y = -1;
        this.z = new Handler(Looper.getMainLooper(), new l(this));
        this.getWrapperLayout().addView(this.m);
        this.getWrapperLayout().addView(this.n);
        this.getWrapperLayout().addView(this.getImageView());
        this.getWrapperLayout().addView(this.getPanelLayout());
        this.getWrapperLayout().setAspectRatio(this.getAspectRatio());
        this.m.setAspectRatio(this.getAspectRatio());
        this.n.setAspectRatio(this.getAspectRatio());
        this.getImageView().setAspectRatio(this.getAspectRatio());
        ((ViewPager)view2).addOnPageChangeListener(this);
        ((ViewPager)view2).setAccessibilityDelegate(new com.kakao.adfit.e.f.a());
        ((ImageView)view3).setOnClickListener(new n(this, 1));
    }

    public f(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    private static final void a(f f0, View view0) {
        A.checkNotNullParameter(f0, "this$0");
        z z0 = (z)f0.getViewModel();
        if(z0 != null) {
            z0.p();
        }
    }

    private static final boolean a(f f0, Message message0) {
        A.checkNotNullParameter(f0, "this$0");
        A.checkNotNullParameter(message0, "it");
        f0.q();
        return true;
    }

    @Override  // com.kakao.adfit.d.y
    public int a(int v) {
        return this.s.a(v);
    }

    private final Drawable b(int v) {
        com.kakao.adfit.d.z.a z$a0 = (com.kakao.adfit.d.z.a)this.s.b(v);
        return z$a0 == null ? null : z$a0.l();
    }

    private final void c(int v) {
        Drawable drawable0 = this.b(v);
        ImageMediaView imageMediaView0 = this.m;
        if(drawable0 == null) {
            drawable0 = this.getDefaultImageDrawable();
        }
        imageMediaView0.setImageDrawable(drawable0);
        this.v = v;
    }

    @Override  // com.kakao.adfit.d.y
    public void c() {
        if(!this.z.hasMessages(0)) {
            this.z.sendEmptyMessage(0);
        }
    }

    // 去混淆评级： 低(20)
    @Override  // android.view.View
    public boolean canScrollHorizontally(int v) {
        return this.r.canScrollHorizontally(v) ? true : super.canScrollHorizontally(v);
    }

    private final void d(int v) {
        Drawable drawable0 = this.b(v);
        ImageMediaView imageMediaView0 = this.n;
        if(drawable0 == null) {
            drawable0 = this.getDefaultImageDrawable();
        }
        imageMediaView0.setImageDrawable(drawable0);
        this.w = v;
    }

    @Override  // com.kakao.adfit.e.a
    public float getAspectRatio() {
        return this.u;
    }

    @Override  // com.kakao.adfit.e.a
    public View getBottomPanelLayout() {
        return this.q;
    }

    @Override  // com.kakao.adfit.d.y
    public int getCurrentItemPosition() {
        return this.r.getCurrentItem();
    }

    @Override  // com.kakao.adfit.d.y
    public int getDraggingStartPosition() {
        return this.y;
    }

    @Override  // com.kakao.adfit.e.a
    public ImageView getImageView() {
        return this.getImageView();
    }

    public ImageMediaView getImageView() {
        return this.o;
    }

    @Override  // com.kakao.adfit.e.a
    public View getPanelLayout() {
        return this.p;
    }

    @Override  // com.kakao.adfit.e.a
    public void h() {
    }

    @Override  // com.kakao.adfit.e.a
    public void i() {
        this.m.setVisibility(8);
        this.n.setVisibility(8);
        this.getImageView().setVisibility(0);
    }

    @Override  // com.kakao.adfit.e.a
    public void j() {
        if(this.z.hasMessages(0)) {
            this.z.removeMessages(0);
            this.z.sendEmptyMessage(0);
        }
        else if(this.getImageView().getVisibility() == 0 && A.areEqual(this.getImageView().getDrawable(), this.getDefaultImageDrawable())) {
            this.c();
        }
        super.j();
    }

    @Override  // com.kakao.adfit.e.a
    public void k() {
        this.m.setVisibility(8);
        this.n.setVisibility(8);
        this.getImageView().setVisibility(0);
        this.getPanelLayout().setVisibility(8);
    }

    @Override  // com.kakao.adfit.e.a
    public void l() {
        this.p();
        super.l();
    }

    @Override  // com.kakao.adfit.e.a
    public void m() {
        this.p();
        super.m();
    }

    public boolean n() {
        return this.x;
    }

    private final void o() {
        ImageMediaView imageMediaView0 = this.m;
        int v = this.v;
        this.m = this.n;
        this.v = this.w;
        this.n = imageMediaView0;
        this.w = v;
        this.getWrapperLayout().removeView(imageMediaView0);
        this.getWrapperLayout().addView(imageMediaView0, 1);
    }

    @Override  // L1.k
    public void onPageScrollStateChanged(int v) {
        switch(v) {
            case 0: {
                int v1 = this.r.getCurrentItem();
                if(this.v != v1) {
                    if(this.w == v1) {
                        this.o();
                    }
                    else {
                        this.c(v1);
                    }
                }
                this.m.setAlpha(1.0f);
                this.m.setVisibility(0);
                this.n.setVisibility(4);
                this.x = false;
                z z0 = (z)this.getViewModel();
                if(z0 != null) {
                    z0.v();
                }
                this.y = -1;
                return;
            }
            case 1: {
                this.y = this.r.getCurrentItem();
                this.x = true;
                z z1 = (z)this.getViewModel();
                if(z1 != null) {
                    z1.k();
                }
            }
        }
    }

    @Override  // L1.k
    public void onPageScrolled(int v, float f, int v1) {
        if(this.a()) {
            return;
        }
        if(this.getImageView().getVisibility() == 0) {
            this.getImageView().setVisibility(8);
        }
        int v2 = this.v;
        if(v2 != v) {
            if(this.w == v) {
                this.o();
            }
            else {
                if(v2 == v + 1) {
                    this.o();
                }
                this.c(v);
            }
        }
        if(Float.compare(f, 0.0f) <= 0) {
            this.m.setAlpha(1.0f);
            this.m.setVisibility(0);
            this.n.setVisibility(4);
            return;
        }
        if(this.w != v + 1) {
            this.d(v + 1);
        }
        this.m.setAlpha(1.0f - f);
        this.m.setVisibility(0);
        this.n.setAlpha(f);
        this.n.setVisibility(0);
    }

    @Override  // L1.k
    public void onPageSelected(int v) {
    }

    @Override  // android.view.View
    public void onSizeChanged(int v, int v1, int v2, int v3) {
        super.onSizeChanged(v, v1, v2, v3);
        if(v != v2 && v > 0) {
            int v4 = d.roundToInt(((float)(v * 16)) / 360.0f);
            Context context0 = this.getContext();
            A.checkNotNullExpressionValue(context0, "context");
            int v5 = j.a(context0, 5);
            this.r.setPadding(v5 + v4, 0, v5 + v4, 0);
        }
    }

    private final void p() {
        Drawable drawable0 = this.b(this.r.getCurrentItem());
        Bitmap bitmap0 = null;
        BitmapDrawable bitmapDrawable0 = drawable0 instanceof BitmapDrawable ? ((BitmapDrawable)drawable0) : null;
        if(bitmapDrawable0 != null) {
            bitmap0 = bitmapDrawable0.getBitmap();
        }
        if(bitmap0 == null) {
            ImageMediaView imageMediaView0 = this.getImageView();
            if(drawable0 == null) {
                drawable0 = this.getDefaultImageDrawable();
            }
            imageMediaView0.setImageDrawable(drawable0);
            return;
        }
        int v = bitmap0.getWidth();
        int v1 = bitmap0.getHeight() * 290 / 360;
        Bitmap bitmap1 = Bitmap.createBitmap(bitmap0, 0, (bitmap0.getHeight() - v1) / 2, v, v1);
        A.checkNotNullExpressionValue(bitmap1, "createBitmap(bitmap, x, y, width, height)");
        this.getImageView().setImageBitmap(bitmap1);
    }

    private final void q() {
        if(this.a()) {
            if(this.z.hasMessages(0)) {
                this.z.removeMessages(0);
            }
            this.z.sendEmptyMessageDelayed(0, 500L);
            return;
        }
        if(this.getImageView().getVisibility() != 0 || !A.areEqual(this.getImageView().getDrawable(), this.getDefaultImageDrawable())) {
            int v1 = this.v;
            if(v1 >= 0) {
                this.c(v1);
            }
        }
        else {
            int v = this.r.getCurrentItem();
            this.v = v;
            this.c(v);
            this.m.setVisibility(0);
            this.getImageView().setVisibility(8);
        }
        int v2 = this.w;
        if(v2 >= 0) {
            this.d(v2);
        }
        L1.a a0 = this.r.getAdapter();
        if(a0 != null) {
            a0.notifyDataSetChanged();
        }
    }

    public void r() {
        z z0 = (z)this.getViewModel();
        List list0 = z0 == null ? null : z0.q();
        if(list0 != null && !A.areEqual(list0, this.s.c())) {
            this.s.a(list0);
            this.s.notifyDataSetChanged();
            if(this.s.b()) {
                this.r.setCurrentItem(0x3FFFFFFF - 0x3FFFFFFF % list0.size());
            }
            this.q();
        }
    }

    @Override  // com.kakao.adfit.e.a
    public void setAspectRatio(float f) {
        this.u = f;
    }

    @Override  // com.kakao.adfit.d.y
    public void setCurrentItemPosition(int v) {
        this.r.setCurrentItem(v);
    }

    public final void setMultiAdViewModel(z z0) {
        if(A.areEqual(this.getViewModel(), z0)) {
            return;
        }
        this.setViewModel(z0);
        this.r();
    }
}

