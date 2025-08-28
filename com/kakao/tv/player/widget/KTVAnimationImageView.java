package com.kakao.tv.player.widget;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000F\u0010\u000B\u001A\u00020\nH\u0014¢\u0006\u0004\b\u000B\u0010\fJ\u000F\u0010\r\u001A\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\fR\u0016\u0010\u0011\u001A\u0004\u0018\u00010\u000E8BX\u0082\u0004¢\u0006\u0006\u001A\u0004\b\u000F\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/kakao/tv/player/widget/KTVAnimationImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/L;", "onAttachedToWindow", "()V", "onDetachedFromWindow", "Landroid/graphics/drawable/AnimationDrawable;", "getImageDrawable", "()Landroid/graphics/drawable/AnimationDrawable;", "imageDrawable", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KTVAnimationImageView extends AppCompatImageView {
    private HashMap _$_findViewCache;

    public KTVAnimationImageView(Context context0) {
        this(context0, null, 0, 6, null);
    }

    public KTVAnimationImageView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0, 4, null);
    }

    public KTVAnimationImageView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
    }

    public KTVAnimationImageView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap0 = this._$_findViewCache;
        if(hashMap0 != null) {
            hashMap0.clear();
        }
    }

    public View _$_findCachedViewById(int v) {
        if(this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view0 = (View)this._$_findViewCache.get(v);
        if(view0 == null) {
            view0 = this.findViewById(v);
            this._$_findViewCache.put(v, view0);
        }
        return view0;
    }

    private final AnimationDrawable getImageDrawable() {
        Drawable drawable0 = this.getDrawable();
        if(!(drawable0 instanceof AnimationDrawable)) {
            drawable0 = null;
        }
        return (AnimationDrawable)drawable0;
    }

    @Override  // android.widget.ImageView
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        AnimationDrawable animationDrawable0 = this.getImageDrawable();
        if(animationDrawable0 != null) {
            animationDrawable0.start();
        }
    }

    @Override  // android.widget.ImageView
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AnimationDrawable animationDrawable0 = this.getImageDrawable();
        if(animationDrawable0 != null) {
            animationDrawable0.stop();
        }
    }
}

