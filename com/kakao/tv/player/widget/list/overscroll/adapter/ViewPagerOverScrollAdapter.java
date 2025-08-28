package com.kakao.tv.player.widget.list.overscroll.adapter;

import L1.a;
import L1.k;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000B\u0018\u00002\u00020\u00012\u00020\u0002B\u000F\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000F\u0010\b\u001A\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000F\u0010\u000B\u001A\u00020\nH\u0016¢\u0006\u0004\b\u000B\u0010\fJ\u000F\u0010\r\u001A\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0011\u001A\u00020\u00102\u0006\u0010\u000F\u001A\u00020\u000EH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\'\u0010\u0017\u001A\u00020\u00102\u0006\u0010\u0013\u001A\u00020\u000E2\u0006\u0010\u0015\u001A\u00020\u00142\u0006\u0010\u0016\u001A\u00020\u000EH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001A\u00020\u00102\u0006\u0010\u0013\u001A\u00020\u000EH\u0016¢\u0006\u0004\b\u0019\u0010\u0012R\u0016\u0010\u001A\u001A\u00020\u000E8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u001A\u0010\u001BR\u0016\u0010\u001C\u001A\u00020\u00148\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u001C\u0010\u001DR\u0014\u0010\u0004\u001A\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001E¨\u0006\u001F"}, d2 = {"Lcom/kakao/tv/player/widget/list/overscroll/adapter/ViewPagerOverScrollAdapter;", "Lcom/kakao/tv/player/widget/list/overscroll/adapter/IOverScrollAdapter;", "LL1/k;", "Landroidx/viewpager/widget/ViewPager;", "viewPager", "<init>", "(Landroidx/viewpager/widget/ViewPager;)V", "Landroid/view/View;", "getView", "()Landroid/view/View;", "", "isInAbsoluteStart", "()Z", "isInAbsoluteEnd", "", "state", "Lkotlin/L;", "onPageScrollStateChanged", "(I)V", "position", "", "positionOffset", "positionOffsetPixels", "onPageScrolled", "(IFI)V", "onPageSelected", "lastPagerPosition", "I", "lastPagerScrollOffset", "F", "Landroidx/viewpager/widget/ViewPager;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class ViewPagerOverScrollAdapter implements k, IOverScrollAdapter {
    private int lastPagerPosition;
    private float lastPagerScrollOffset;
    private final ViewPager viewPager;

    public ViewPagerOverScrollAdapter(ViewPager viewPager0) {
        A.checkNotNullParameter(viewPager0, "viewPager");
        super();
        this.viewPager = viewPager0;
        viewPager0.addOnPageChangeListener(this);
        this.lastPagerPosition = viewPager0.getCurrentItem();
        this.lastPagerScrollOffset = 0.0f;
    }

    @Override  // com.kakao.tv.player.widget.list.overscroll.adapter.IOverScrollAdapter
    public View getView() {
        return this.viewPager;
    }

    @Override  // com.kakao.tv.player.widget.list.overscroll.adapter.IOverScrollAdapter
    public boolean isInAbsoluteEnd() {
        int v = this.lastPagerPosition;
        a a0 = this.viewPager.getAdapter();
        return v == (a0 == null ? 0 : a0.getCount()) - 1 && this.lastPagerScrollOffset == 0.0f;
    }

    @Override  // com.kakao.tv.player.widget.list.overscroll.adapter.IOverScrollAdapter
    public boolean isInAbsoluteStart() {
        return this.lastPagerPosition == 0 && this.lastPagerScrollOffset == 0.0f;
    }

    @Override  // L1.k
    public void onPageScrollStateChanged(int v) {
    }

    @Override  // L1.k
    public void onPageScrolled(int v, float f, int v1) {
        this.lastPagerPosition = v;
        this.lastPagerScrollOffset = f;
    }

    @Override  // L1.k
    public void onPageSelected(int v) {
    }
}

