package com.kakao.tv.player.widget.list.overscroll;

import android.view.View;
import android.widget.GridView;
import android.widget.HorizontalScrollView;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.kakao.tv.player.widget.list.overscroll.adapter.AbsListViewOverScrollAdapter;
import com.kakao.tv.player.widget.list.overscroll.adapter.HorizontalScrollViewOverScrollAdapter;
import com.kakao.tv.player.widget.list.overscroll.adapter.RecyclerViewOverScrollAdapter;
import com.kakao.tv.player.widget.list.overscroll.adapter.ScrollViewOverScrollAdapter;
import com.kakao.tv.player.widget.list.overscroll.adapter.StaticOverScrollAdapter;
import com.kakao.tv.player.widget.list.overscroll.adapter.ViewPagerOverScrollAdapter;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001A\u0010\u0010\u0000\u001A\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0002H\u0000\u001A\u0010\u0010\u0000\u001A\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0003H\u0000\u001A\u0010\u0010\u0000\u001A\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0004H\u0000\u001A\u0010\u0010\u0000\u001A\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0005H\u0000\u001A\u0010\u0010\u0000\u001A\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0006H\u0000\u001A\u0010\u0010\u0007\u001A\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\bH\u0000\u001A\u0010\u0010\u0007\u001A\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\tH\u0000\u001A\u0010\u0010\n\u001A\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\bH\u0000\u001A\u0010\u0010\n\u001A\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\tH\u0000¨\u0006\u000B"}, d2 = {"bound", "Lcom/kakao/tv/player/widget/list/overscroll/IOverScroll;", "Landroid/widget/GridView;", "Landroid/widget/HorizontalScrollView;", "Landroid/widget/ListView;", "Landroid/widget/ScrollView;", "Landroidx/viewpager/widget/ViewPager;", "horizontalBound", "Landroid/view/View;", "Landroidx/recyclerview/widget/RecyclerView;", "verticalBound", "kakaotv-player-release"}, k = 2, mv = {1, 4, 1})
public final class OverScrollHelperKt {
    public static final IOverScroll bound(GridView gridView0) {
        return gridView0 != null ? new VerticalOverScrollBounceEffect(new AbsListViewOverScrollAdapter(gridView0), 0.0f, 0.0f, 0.0f, 14, null) : null;
    }

    public static final IOverScroll bound(HorizontalScrollView horizontalScrollView0) {
        return horizontalScrollView0 != null ? new HorizontalOverScrollBounceEffect(new HorizontalScrollViewOverScrollAdapter(horizontalScrollView0), 0.0f, 0.0f, 0.0f, 14, null) : null;
    }

    public static final IOverScroll bound(ListView listView0) {
        return listView0 != null ? new VerticalOverScrollBounceEffect(new AbsListViewOverScrollAdapter(listView0), 0.0f, 0.0f, 0.0f, 14, null) : null;
    }

    public static final IOverScroll bound(ScrollView scrollView0) {
        return scrollView0 != null ? new VerticalOverScrollBounceEffect(new ScrollViewOverScrollAdapter(scrollView0), 0.0f, 0.0f, 0.0f, 14, null) : null;
    }

    public static final IOverScroll bound(ViewPager viewPager0) {
        return viewPager0 != null ? new HorizontalOverScrollBounceEffect(new ViewPagerOverScrollAdapter(viewPager0), 0.0f, 0.0f, 0.0f, 14, null) : null;
    }

    public static final IOverScroll horizontalBound(View view0) {
        return view0 != null ? new HorizontalOverScrollBounceEffect(new StaticOverScrollAdapter(view0), 0.0f, 0.0f, 0.0f, 14, null) : null;
    }

    public static final IOverScroll horizontalBound(RecyclerView recyclerView0) {
        return recyclerView0 != null ? new HorizontalOverScrollBounceEffect(new RecyclerViewOverScrollAdapter(recyclerView0), 0.0f, 0.0f, 0.0f, 14, null) : null;
    }

    public static final IOverScroll verticalBound(View view0) {
        return view0 != null ? new VerticalOverScrollBounceEffect(new StaticOverScrollAdapter(view0), 0.0f, 0.0f, 0.0f, 14, null) : null;
    }

    public static final IOverScroll verticalBound(RecyclerView recyclerView0) {
        return recyclerView0 != null ? new VerticalOverScrollBounceEffect(new RecyclerViewOverScrollAdapter(recyclerView0), 0.0f, 0.0f, 0.0f, 14, null) : null;
    }
}

