package com.kakao.kphotopicker.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a1;
import androidx.recyclerview.widget.f1;
import androidx.recyclerview.widget.g1;
import androidx.recyclerview.widget.v1;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 !2\u00020\u0001:\u0001!B)\b\u0002\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0004\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0002\u0012\u0006\u0010\u0006\u001A\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ7\u0010\u0011\u001A\u00020\u00102\u0006\u0010\n\u001A\u00020\t2\u0006\u0010\u000B\u001A\u00020\u00022\u0006\u0010\f\u001A\u00020\u00022\u0006\u0010\r\u001A\u00020\u00022\u0006\u0010\u000F\u001A\u00020\u000EH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\'\u0010\u0014\u001A\u00020\u00102\u0006\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\u000B\u001A\u00020\u00022\u0006\u0010\u0013\u001A\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u001C\u001A\u00020\u00102\u0006\u0010\n\u001A\u00020\t2\u0006\u0010\u0017\u001A\u00020\u00162\u0006\u0010\u0019\u001A\u00020\u00182\u0006\u0010\u001B\u001A\u00020\u001AH\u0016¢\u0006\u0004\b\u001C\u0010\u001DJ\u001F\u0010\u001E\u001A\u00020\u000E2\u0006\u0010\u0017\u001A\u00020\u00162\u0006\u0010\u0019\u001A\u00020\u0018H\u0004¢\u0006\u0004\b\u001E\u0010\u001FR\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0014\u0010\u0004\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010 R\u0014\u0010\u0005\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010\u0006\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010 ¨\u0006\""}, d2 = {"Lcom/kakao/kphotopicker/widget/SpacesItemDecoration;", "Landroidx/recyclerview/widget/a1;", "", "itemSplitMarginEven", "itemSplitMarginLarge", "itemSplitMarginSmall", "verticalSpacing", "<init>", "(IIII)V", "Landroid/graphics/Rect;", "outRect", "itemPosition", "childCount", "spanCount", "Lcom/kakao/kphotopicker/widget/SpanLookup;", "spanLookup", "Lkotlin/L;", "applyItemVerticalOffsets", "(Landroid/graphics/Rect;IIILcom/kakao/kphotopicker/widget/SpanLookup;)V", "offsets", "applyItemHorizontalOffsets", "(Lcom/kakao/kphotopicker/widget/SpanLookup;ILandroid/graphics/Rect;)V", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/v1;", "state", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/v1;)V", "getSpanLookup", "(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;)Lcom/kakao/kphotopicker/widget/SpanLookup;", "I", "Companion", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class SpacesItemDecoration extends a1 {
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u00062\u0006\u0010\u0007\u001A\u00020\u00042\u0006\u0010\b\u001A\u00020\u00042\u0006\u0010\t\u001A\u00020\u0004H\u0002J0\u0010\n\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u00062\u0006\u0010\u0007\u001A\u00020\u00042\u0006\u0010\b\u001A\u00020\u00042\u0006\u0010\u000B\u001A\u00020\u00042\u0006\u0010\t\u001A\u00020\u0004H\u0002J\u0018\u0010\f\u001A\u00020\r2\u0006\u0010\u0005\u001A\u00020\u00062\u0006\u0010\b\u001A\u00020\u0004H\u0002J\u0018\u0010\u000E\u001A\u00020\r2\u0006\u0010\u0005\u001A\u00020\u00062\u0006\u0010\b\u001A\u00020\u0004H\u0002J\u0018\u0010\u000F\u001A\u00020\r2\u0006\u0010\u0005\u001A\u00020\u00062\u0006\u0010\b\u001A\u00020\u0004H\u0002J\u0018\u0010\u0010\u001A\u00020\r2\u0006\u0010\u0005\u001A\u00020\u00062\u0006\u0010\b\u001A\u00020\u0004H\u0002J \u0010\u0011\u001A\u00020\r2\u0006\u0010\u0005\u001A\u00020\u00062\u0006\u0010\b\u001A\u00020\u00042\u0006\u0010\t\u001A\u00020\u0004H\u0002J(\u0010\u0012\u001A\u00020\r2\u0006\u0010\u0005\u001A\u00020\u00062\u0006\u0010\b\u001A\u00020\u00042\u0006\u0010\u000B\u001A\u00020\u00042\u0006\u0010\t\u001A\u00020\u0004H\u0002J\u0018\u0010\u0013\u001A\u00020\r2\u0006\u0010\u0005\u001A\u00020\u00062\u0006\u0010\b\u001A\u00020\u0004H\u0002J\u001E\u0010\u0014\u001A\u00020\u00152\u0006\u0010\u0016\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u00042\u0006\u0010\u000B\u001A\u00020\u0004¨\u0006\u0017"}, d2 = {"Lcom/kakao/kphotopicker/widget/SpacesItemDecoration$Companion;", "", "()V", "getItemBottomSpacing", "", "spanLookup", "Lcom/kakao/kphotopicker/widget/SpanLookup;", "verticalSpacing", "itemPosition", "childCount", "getItemTopSpacing", "spanCount", "itemEndsAtTheRightEdge", "", "itemIsFullSpan", "itemIsNextToAnItemThatEndsOnTheRightEdge", "itemIsNextToAnItemThatStartsOnTheLeftEdge", "itemIsOnTheBottomRow", "itemIsOnTheTopRow", "itemStartsAtTheLeftEdge", "newInstance", "Lcom/kakao/kphotopicker/widget/SpacesItemDecoration;", "horizontalSpacing", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public static final int access$getItemBottomSpacing(Companion spacesItemDecoration$Companion0, SpanLookup spanLookup0, int v, int v1, int v2) {
            return spacesItemDecoration$Companion0.getItemBottomSpacing(spanLookup0, v, v1, v2);
        }

        public static final int access$getItemTopSpacing(Companion spacesItemDecoration$Companion0, SpanLookup spanLookup0, int v, int v1, int v2, int v3) {
            return spacesItemDecoration$Companion0.getItemTopSpacing(spanLookup0, v, v1, v2, v3);
        }

        public static final boolean access$itemEndsAtTheRightEdge(Companion spacesItemDecoration$Companion0, SpanLookup spanLookup0, int v) {
            return spacesItemDecoration$Companion0.itemEndsAtTheRightEdge(spanLookup0, v);
        }

        public static final boolean access$itemIsFullSpan(Companion spacesItemDecoration$Companion0, SpanLookup spanLookup0, int v) {
            return spacesItemDecoration$Companion0.itemIsFullSpan(spanLookup0, v);
        }

        public static final boolean access$itemIsNextToAnItemThatEndsOnTheRightEdge(Companion spacesItemDecoration$Companion0, SpanLookup spanLookup0, int v) {
            return spacesItemDecoration$Companion0.itemIsNextToAnItemThatEndsOnTheRightEdge(spanLookup0, v);
        }

        public static final boolean access$itemIsNextToAnItemThatStartsOnTheLeftEdge(Companion spacesItemDecoration$Companion0, SpanLookup spanLookup0, int v) {
            return spacesItemDecoration$Companion0.itemIsNextToAnItemThatStartsOnTheLeftEdge(spanLookup0, v);
        }

        public static final boolean access$itemStartsAtTheLeftEdge(Companion spacesItemDecoration$Companion0, SpanLookup spanLookup0, int v) {
            return spacesItemDecoration$Companion0.itemStartsAtTheLeftEdge(spanLookup0, v);
        }

        // 去混淆评级： 低(20)
        private final int getItemBottomSpacing(SpanLookup spanLookup0, int v, int v1, int v2) {
            return this.itemIsOnTheBottomRow(spanLookup0, v1, v2) ? 0 : ((int)(((float)v) * 0.5f));
        }

        // 去混淆评级： 低(20)
        private final int getItemTopSpacing(SpanLookup spanLookup0, int v, int v1, int v2, int v3) {
            return this.itemIsOnTheTopRow(spanLookup0, v1, v2, v3) ? 0 : ((int)(((float)v) * 0.5f));
        }

        private final boolean itemEndsAtTheRightEdge(SpanLookup spanLookup0, int v) {
            int v1 = spanLookup0.getSpanIndex(v);
            return spanLookup0.getSpanSize(v) + v1 == spanLookup0.getSpanCount();
        }

        // 去混淆评级： 低(20)
        private final boolean itemIsFullSpan(SpanLookup spanLookup0, int v) {
            return this.itemStartsAtTheLeftEdge(spanLookup0, v) && this.itemEndsAtTheRightEdge(spanLookup0, v);
        }

        // 去混淆评级： 低(20)
        private final boolean itemIsNextToAnItemThatEndsOnTheRightEdge(SpanLookup spanLookup0, int v) {
            return !this.itemEndsAtTheRightEdge(spanLookup0, v) && this.itemEndsAtTheRightEdge(spanLookup0, v + 1);
        }

        // 去混淆评级： 低(20)
        private final boolean itemIsNextToAnItemThatStartsOnTheLeftEdge(SpanLookup spanLookup0, int v) {
            return !this.itemStartsAtTheLeftEdge(spanLookup0, v) && this.itemStartsAtTheLeftEdge(spanLookup0, v - 1);
        }

        private final boolean itemIsOnTheBottomRow(SpanLookup spanLookup0, int v, int v1) {
            int v2 = v1 - 1;
            int v3 = 0;
            while(true) {
                if(-1 >= v2) {
                    v2 = v3;
                    break;
                }
                if(spanLookup0.getSpanIndex(v2) == 0) {
                    break;
                }
                v3 = v2;
                --v2;
            }
            return v >= v2;
        }

        private final boolean itemIsOnTheTopRow(SpanLookup spanLookup0, int v, int v1, int v2) {
            int v3 = 0;
            int v4 = 0;
            while(true) {
                if(v3 >= v2) {
                    v3 = v4;
                    break;
                }
                int v5 = spanLookup0.getSpanIndex(v3);
                if(spanLookup0.getSpanSize(v3) + v5 - 1 == v1 - 1) {
                    break;
                }
                v4 = v3;
                ++v3;
            }
            return v <= v3;
        }

        private final boolean itemStartsAtTheLeftEdge(SpanLookup spanLookup0, int v) {
            return spanLookup0.getSpanIndex(v) == 0;
        }

        public final SpacesItemDecoration newInstance(int v, int v1, int v2) {
            int v3 = (v2 - 1) * v / v2;
            return new SpacesItemDecoration(((int)(((float)v) * 0.5f)), v3, v - v3, v1, null);
        }
    }

    public static final Companion Companion;
    private final int itemSplitMarginEven;
    private final int itemSplitMarginLarge;
    private final int itemSplitMarginSmall;
    private final int verticalSpacing;

    static {
        SpacesItemDecoration.Companion = new Companion(null);
    }

    private SpacesItemDecoration(int v, int v1, int v2, int v3) {
        super();
        this.itemSplitMarginEven = v;
        this.itemSplitMarginLarge = v1;
        this.itemSplitMarginSmall = v2;
        this.verticalSpacing = v3;
    }

    public SpacesItemDecoration(int v, int v1, int v2, int v3, s s0) {
        this(v, v1, v2, v3);
    }

    private final void applyItemHorizontalOffsets(SpanLookup spanLookup0, int v, Rect rect0) {
        Companion spacesItemDecoration$Companion0 = SpacesItemDecoration.Companion;
        if(Companion.access$itemIsFullSpan(spacesItemDecoration$Companion0, spanLookup0, v)) {
            rect0.left = 0;
            rect0.right = 0;
            return;
        }
        if(Companion.access$itemStartsAtTheLeftEdge(spacesItemDecoration$Companion0, spanLookup0, v)) {
            rect0.left = 0;
            rect0.right = this.itemSplitMarginLarge;
            return;
        }
        if(Companion.access$itemEndsAtTheRightEdge(spacesItemDecoration$Companion0, spanLookup0, v)) {
            rect0.left = this.itemSplitMarginLarge;
            rect0.right = 0;
            return;
        }
        rect0.left = Companion.access$itemIsNextToAnItemThatStartsOnTheLeftEdge(spacesItemDecoration$Companion0, spanLookup0, v) ? this.itemSplitMarginSmall : this.itemSplitMarginEven;
        if(Companion.access$itemIsNextToAnItemThatEndsOnTheRightEdge(spacesItemDecoration$Companion0, spanLookup0, v)) {
            rect0.right = this.itemSplitMarginSmall;
            return;
        }
        rect0.right = this.itemSplitMarginEven;
    }

    private final void applyItemVerticalOffsets(Rect rect0, int v, int v1, int v2, SpanLookup spanLookup0) {
        rect0.top = Companion.access$getItemTopSpacing(SpacesItemDecoration.Companion, spanLookup0, this.verticalSpacing, v, v2, v1);
        rect0.bottom = Companion.access$getItemBottomSpacing(SpacesItemDecoration.Companion, spanLookup0, this.verticalSpacing, v, v1);
    }

    @Override  // androidx.recyclerview.widget.a1
    public void getItemOffsets(Rect rect0, View view0, RecyclerView recyclerView0, v1 v10) {
        A.checkNotNullParameter(rect0, "outRect");
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(recyclerView0, "parent");
        A.checkNotNullParameter(v10, "state");
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
        A.checkNotNull(viewGroup$LayoutParams0, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        int v = ((g1)viewGroup$LayoutParams0).getViewPosition();
        Q0 q00 = recyclerView0.getAdapter();
        A.checkNotNull(q00);
        int v1 = q00.getItemCount();
        SpanLookup spanLookup0 = this.getSpanLookup(view0, recyclerView0);
        this.applyItemHorizontalOffsets(spanLookup0, v, rect0);
        this.applyItemVerticalOffsets(rect0, v, v1, spanLookup0.getSpanCount(), spanLookup0);
    }

    public final SpanLookup getSpanLookup(View view0, RecyclerView recyclerView0) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(recyclerView0, "parent");
        f1 f10 = recyclerView0.getLayoutManager();
        return f10 instanceof GridLayoutManager ? SpanLookupFactory.INSTANCE.gridLayoutSpanLookup(((GridLayoutManager)f10)) : SpanLookupFactory.INSTANCE.singleSpan();
    }
}

