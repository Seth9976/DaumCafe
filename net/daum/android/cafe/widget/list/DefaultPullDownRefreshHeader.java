package net.daum.android.cafe.widget.list;

import Gd.a;
import Gd.g;
import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import net.daum.android.cafe.N0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.util.z0;

public class DefaultPullDownRefreshHeader extends RelativeLayout implements g {
    public static final int b;

    public DefaultPullDownRefreshHeader(Context context0) {
        super(context0);
    }

    public DefaultPullDownRefreshHeader(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
    }

    public DefaultPullDownRefreshHeader(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
    }

    @Override  // Gd.g
    public int getGap() {
        return z0.convertDipToPx(this.getContext(), 58);
    }

    @Override  // Gd.g
    public void onLoading() {
        this.findViewById(T0.list_header_pre_load).setVisibility(8);
        this.findViewById(T0.list_header_load_wrap).setVisibility(0);
        Animation animation0 = AnimationUtils.loadAnimation(this.getContext(), N0.loading);
        this.findViewById(T0.list_header_load).startAnimation(animation0);
    }

    @Override  // Gd.g
    public void onTouch(float f) {
    }

    @Override  // Gd.g
    public void onUpdateDisable() {
        this.findViewById(T0.list_header_pre_load).setVisibility(0);
        this.findViewById(T0.list_header_load_wrap).setVisibility(8);
    }

    @Override  // Gd.g
    public void onUpdateEnable() {
        this.findViewById(T0.list_header_pre_load).setVisibility(8);
        this.findViewById(T0.list_header_load_wrap).setVisibility(0);
    }

    @Override  // Gd.g
    public void onUpdated() {
        this.postDelayed(new a(this), 100L);
    }
}

