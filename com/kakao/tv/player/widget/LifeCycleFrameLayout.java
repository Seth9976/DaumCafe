package com.kakao.tv.player.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.kakao.tv.player.lifecycle.OnDestroyable;
import com.kakao.tv.player.lifecycle.SimpleLifecycleOwner;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u00012\u00020\u0002B\'\b\u0007\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001A\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000F\u0010\f\u001A\u00020\u000BH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000F\u0010\u000E\u001A\u00020\u000BH\u0014¢\u0006\u0004\b\u000E\u0010\rJ\u000F\u0010\u000F\u001A\u00020\u000BH\u0016¢\u0006\u0004\b\u000F\u0010\rR\u001A\u0010\u0011\u001A\u00020\u00108\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/kakao/tv/player/widget/LifeCycleFrameLayout;", "Landroid/widget/FrameLayout;", "Lcom/kakao/tv/player/lifecycle/OnDestroyable;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/L;", "onAttachedToWindow", "()V", "onDetachedFromWindow", "onDestroy", "Lcom/kakao/tv/player/lifecycle/SimpleLifecycleOwner;", "lifecycleOwner", "Lcom/kakao/tv/player/lifecycle/SimpleLifecycleOwner;", "getLifecycleOwner", "()Lcom/kakao/tv/player/lifecycle/SimpleLifecycleOwner;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public abstract class LifeCycleFrameLayout extends FrameLayout implements OnDestroyable {
    private HashMap _$_findViewCache;
    private final SimpleLifecycleOwner lifecycleOwner;

    public LifeCycleFrameLayout(Context context0) {
        this(context0, null, 0, 6, null);
    }

    public LifeCycleFrameLayout(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0, 4, null);
    }

    public LifeCycleFrameLayout(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        SimpleLifecycleOwner simpleLifecycleOwner0 = new SimpleLifecycleOwner();
        this.lifecycleOwner = simpleLifecycleOwner0;
        simpleLifecycleOwner0.onCreated();
    }

    public LifeCycleFrameLayout(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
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

    public final SimpleLifecycleOwner getLifecycleOwner() {
        return this.lifecycleOwner;
    }

    @Override  // android.view.ViewGroup
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.lifecycleOwner.onStart();
    }

    @Override  // com.kakao.tv.player.lifecycle.OnDestroyable
    public void onDestroy() {
        this.lifecycleOwner.onDestroy();
    }

    @Override  // android.view.ViewGroup
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.lifecycleOwner.onStop();
    }
}

