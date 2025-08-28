package com.kakao.tv.player.widget.list.overscroll.adapter;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.f1;
import androidx.recyclerview.widget.j0;
import androidx.recyclerview.widget.o0;
import androidx.recyclerview.widget.z1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0004\u001B\u001C\u001D\u001EB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\n\u001A\u00020\t¢\u0006\u0004\b\u0004\u0010\u000BB!\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\n\u001A\u00020\t¢\u0006\u0004\b\u0004\u0010\fJ\u0017\u0010\u000E\u001A\u00020\r2\u0006\u0010\n\u001A\u00020\tH\u0004¢\u0006\u0004\b\u000E\u0010\u000FJ\u000F\u0010\u0011\u001A\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000F\u0010\u0014\u001A\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000F\u0010\u0016\u001A\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0007\u001A\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u0016\u0010\u0019\u001A\u00020\u00138\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0019\u0010\u001A¨\u0006\u001F"}, d2 = {"Lcom/kakao/tv/player/widget/list/overscroll/adapter/RecyclerViewOverScrollAdapter;", "Lcom/kakao/tv/player/widget/list/overscroll/adapter/IOverScrollAdapter;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "<init>", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Lcom/kakao/tv/player/widget/list/overscroll/adapter/RecyclerViewOverScrollAdapter$Impl;", "impl", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/kakao/tv/player/widget/list/overscroll/adapter/RecyclerViewOverScrollAdapter$Impl;)V", "Landroidx/recyclerview/widget/j0;", "itemTouchHelperCallback", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/j0;)V", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/kakao/tv/player/widget/list/overscroll/adapter/RecyclerViewOverScrollAdapter$Impl;Landroidx/recyclerview/widget/j0;)V", "Lkotlin/L;", "setUpTouchHelperCallback", "(Landroidx/recyclerview/widget/j0;)V", "Landroid/view/View;", "getView", "()Landroid/view/View;", "", "isInAbsoluteStart", "()Z", "isInAbsoluteEnd", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/kakao/tv/player/widget/list/overscroll/adapter/RecyclerViewOverScrollAdapter$Impl;", "isItemTouchInEffect", "Z", "Impl", "ImplHorizLayout", "ImplVerticalLayout", "ItemTouchHelperCallbackWrapper", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class RecyclerViewOverScrollAdapter implements IOverScrollAdapter {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001A\u00020\u0003X¦\u0004¢\u0006\u0006\u001A\u0004\b\u0002\u0010\u0004R\u0012\u0010\u0005\u001A\u00020\u0003X¦\u0004¢\u0006\u0006\u001A\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/kakao/tv/player/widget/list/overscroll/adapter/RecyclerViewOverScrollAdapter$Impl;", "", "isInAbsoluteEnd", "", "()Z", "isInAbsoluteStart", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public interface Impl {
        boolean isInAbsoluteEnd();

        boolean isInAbsoluteStart();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001A\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u0003\u0010\u0005R\u0014\u0010\u0006\u001A\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u0006\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/tv/player/widget/list/overscroll/adapter/RecyclerViewOverScrollAdapter$ImplHorizLayout;", "Lcom/kakao/tv/player/widget/list/overscroll/adapter/RecyclerViewOverScrollAdapter$Impl;", "(Lcom/kakao/tv/player/widget/list/overscroll/adapter/RecyclerViewOverScrollAdapter;)V", "isInAbsoluteEnd", "", "()Z", "isInAbsoluteStart", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public final class ImplHorizLayout implements Impl {
        public ImplHorizLayout(RecyclerViewOverScrollAdapter recyclerViewOverScrollAdapter0) {
            RecyclerViewOverScrollAdapter.this = recyclerViewOverScrollAdapter0;
            super();
        }

        @Override  // com.kakao.tv.player.widget.list.overscroll.adapter.RecyclerViewOverScrollAdapter$Impl
        public boolean isInAbsoluteEnd() {
            return !RecyclerViewOverScrollAdapter.this.recyclerView.canScrollHorizontally(1);
        }

        @Override  // com.kakao.tv.player.widget.list.overscroll.adapter.RecyclerViewOverScrollAdapter$Impl
        public boolean isInAbsoluteStart() {
            return !RecyclerViewOverScrollAdapter.this.recyclerView.canScrollHorizontally(-1);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001A\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u0003\u0010\u0005R\u0014\u0010\u0006\u001A\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u0006\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/tv/player/widget/list/overscroll/adapter/RecyclerViewOverScrollAdapter$ImplVerticalLayout;", "Lcom/kakao/tv/player/widget/list/overscroll/adapter/RecyclerViewOverScrollAdapter$Impl;", "(Lcom/kakao/tv/player/widget/list/overscroll/adapter/RecyclerViewOverScrollAdapter;)V", "isInAbsoluteEnd", "", "()Z", "isInAbsoluteStart", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public final class ImplVerticalLayout implements Impl {
        public ImplVerticalLayout(RecyclerViewOverScrollAdapter recyclerViewOverScrollAdapter0) {
            RecyclerViewOverScrollAdapter.this = recyclerViewOverScrollAdapter0;
            super();
        }

        @Override  // com.kakao.tv.player.widget.list.overscroll.adapter.RecyclerViewOverScrollAdapter$Impl
        public boolean isInAbsoluteEnd() {
            return !RecyclerViewOverScrollAdapter.this.recyclerView.canScrollVertically(1);
        }

        @Override  // com.kakao.tv.player.widget.list.overscroll.adapter.RecyclerViewOverScrollAdapter$Impl
        public boolean isInAbsoluteStart() {
            return !RecyclerViewOverScrollAdapter.this.recyclerView.canScrollVertically(-1);
        }
    }

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u000F\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0001\u00A2\u0006\u0004\b\u0003\u0010\u0004J\u001F\u0010\n\u001A\u00020\t2\u0006\u0010\u0006\u001A\u00020\u00052\u0006\u0010\b\u001A\u00020\u0007H\u0016\u00A2\u0006\u0004\b\n\u0010\u000BJ\'\u0010\u000E\u001A\u00020\r2\u0006\u0010\u0006\u001A\u00020\u00052\u0006\u0010\b\u001A\u00020\u00072\u0006\u0010\f\u001A\u00020\u0007H\u0016\u00A2\u0006\u0004\b\u000E\u0010\u000FJ\u001F\u0010\u0012\u001A\u00020\u00112\u0006\u0010\b\u001A\u00020\u00072\u0006\u0010\u0010\u001A\u00020\tH\u0016\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u001F\u0010\u0016\u001A\u00020\t2\u0006\u0010\u0014\u001A\u00020\t2\u0006\u0010\u0015\u001A\u00020\tH\u0016\u00A2\u0006\u0004\b\u0016\u0010\u0017J\'\u0010\u0019\u001A\u00020\r2\u0006\u0010\u0006\u001A\u00020\u00052\u0006\u0010\u0018\u001A\u00020\u00072\u0006\u0010\f\u001A\u00020\u0007H\u0016\u00A2\u0006\u0004\b\u0019\u0010\u000FJ\u000F\u0010\u001A\u001A\u00020\rH\u0016\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u000F\u0010\u001C\u001A\u00020\rH\u0016\u00A2\u0006\u0004\b\u001C\u0010\u001BJ\u000F\u0010\u001D\u001A\u00020\tH\u0016\u00A2\u0006\u0004\b\u001D\u0010\u001EJ\u0017\u0010 \u001A\u00020\u001F2\u0006\u0010\b\u001A\u00020\u0007H\u0016\u00A2\u0006\u0004\b \u0010!J\u0017\u0010\"\u001A\u00020\u001F2\u0006\u0010\b\u001A\u00020\u0007H\u0016\u00A2\u0006\u0004\b\"\u0010!J5\u0010(\u001A\u00020\u00072\u0006\u0010#\u001A\u00020\u00072\f\u0010%\u001A\b\u0012\u0004\u0012\u00020\u00070$2\u0006\u0010&\u001A\u00020\t2\u0006\u0010\'\u001A\u00020\tH\u0016\u00A2\u0006\u0004\b(\u0010)J!\u0010+\u001A\u00020\u00112\b\u0010\b\u001A\u0004\u0018\u00010\u00072\u0006\u0010*\u001A\u00020\tH\u0016\u00A2\u0006\u0004\b+\u0010\u0013JG\u00100\u001A\u00020\u00112\u0006\u0010\u0006\u001A\u00020\u00052\u0006\u0010\b\u001A\u00020\u00072\u0006\u0010,\u001A\u00020\t2\u0006\u0010\f\u001A\u00020\u00072\u0006\u0010-\u001A\u00020\t2\u0006\u0010.\u001A\u00020\t2\u0006\u0010/\u001A\u00020\tH\u0016\u00A2\u0006\u0004\b0\u00101J\u001F\u00102\u001A\u00020\u00112\u0006\u0010\u0006\u001A\u00020\u00052\u0006\u0010\b\u001A\u00020\u0007H\u0016\u00A2\u0006\u0004\b2\u00103JG\u00109\u001A\u00020\u00112\u0006\u00105\u001A\u0002042\u0006\u0010\u0006\u001A\u00020\u00052\u0006\u0010\b\u001A\u00020\u00072\u0006\u00106\u001A\u00020\u001F2\u0006\u00107\u001A\u00020\u001F2\u0006\u0010*\u001A\u00020\t2\u0006\u00108\u001A\u00020\rH\u0016\u00A2\u0006\u0004\b9\u0010:JG\u0010;\u001A\u00020\u00112\u0006\u00105\u001A\u0002042\u0006\u0010\u0006\u001A\u00020\u00052\u0006\u0010\b\u001A\u00020\u00072\u0006\u00106\u001A\u00020\u001F2\u0006\u00107\u001A\u00020\u001F2\u0006\u0010*\u001A\u00020\t2\u0006\u00108\u001A\u00020\rH\u0016\u00A2\u0006\u0004\b;\u0010:J/\u0010@\u001A\u00020?2\u0006\u0010\u0006\u001A\u00020\u00052\u0006\u0010<\u001A\u00020\t2\u0006\u0010=\u001A\u00020\u001F2\u0006\u0010>\u001A\u00020\u001FH\u0016\u00A2\u0006\u0004\b@\u0010AJ7\u0010F\u001A\u00020\t2\u0006\u0010\u0006\u001A\u00020\u00052\u0006\u0010B\u001A\u00020\t2\u0006\u0010C\u001A\u00020\t2\u0006\u0010D\u001A\u00020\t2\u0006\u0010E\u001A\u00020?H\u0016\u00A2\u0006\u0004\bF\u0010GR\u0014\u0010\u0002\u001A\u00020\u00018\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0002\u0010H\u00A8\u0006I"}, d2 = {"Lcom/kakao/tv/player/widget/list/overscroll/adapter/RecyclerViewOverScrollAdapter$ItemTouchHelperCallbackWrapper;", "Landroidx/recyclerview/widget/j0;", "callback", "<init>", "(Landroidx/recyclerview/widget/j0;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/z1;", "viewHolder", "", "getMovementFlags", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/z1;)I", "target", "", "onMove", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/z1;Landroidx/recyclerview/widget/z1;)Z", "direction", "Lkotlin/L;", "onSwiped", "(Landroidx/recyclerview/widget/z1;I)V", "flags", "layoutDirection", "convertToAbsoluteDirection", "(II)I", "current", "canDropOver", "isLongPressDragEnabled", "()Z", "isItemViewSwipeEnabled", "getBoundingBoxMargin", "()I", "", "getSwipeThreshold", "(Landroidx/recyclerview/widget/z1;)F", "getMoveThreshold", "selected", "", "dropTargets", "curX", "curY", "chooseDropTarget", "(Landroidx/recyclerview/widget/z1;Ljava/util/List;II)Landroidx/recyclerview/widget/z1;", "actionState", "onSelectedChanged", "fromPos", "toPos", "x", "y", "onMoved", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/z1;ILandroidx/recyclerview/widget/z1;III)V", "clearView", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/z1;)V", "Landroid/graphics/Canvas;", "c", "dX", "dY", "isCurrentlyActive", "onChildDraw", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/z1;FFIZ)V", "onChildDrawOver", "animationType", "animateDx", "animateDy", "", "getAnimationDuration", "(Landroidx/recyclerview/widget/RecyclerView;IFF)J", "viewSize", "viewSizeOutOfBounds", "totalSize", "msSinceStartScroll", "interpolateOutOfBoundsScroll", "(Landroidx/recyclerview/widget/RecyclerView;IIIJ)I", "Landroidx/recyclerview/widget/j0;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static class ItemTouchHelperCallbackWrapper extends j0 {
        private final j0 callback;

        public ItemTouchHelperCallbackWrapper(j0 j00) {
            A.checkNotNullParameter(j00, "callback");
            super();
            this.callback = j00;
        }

        @Override  // androidx.recyclerview.widget.j0
        public boolean canDropOver(RecyclerView recyclerView0, z1 z10, z1 z11) {
            A.checkNotNullParameter(recyclerView0, "recyclerView");
            A.checkNotNullParameter(z10, "current");
            A.checkNotNullParameter(z11, "target");
            return this.callback.canDropOver(recyclerView0, z10, z11);
        }

        @Override  // androidx.recyclerview.widget.j0
        public z1 chooseDropTarget(z1 z10, List list0, int v, int v1) {
            A.checkNotNullParameter(z10, "selected");
            A.checkNotNullParameter(list0, "dropTargets");
            z1 z11 = this.callback.chooseDropTarget(z10, list0, v, v1);
            A.checkNotNullExpressionValue(z11, "callback.chooseDropTarge… dropTargets, curX, curY)");
            return z11;
        }

        @Override  // androidx.recyclerview.widget.j0
        public void clearView(RecyclerView recyclerView0, z1 z10) {
            A.checkNotNullParameter(recyclerView0, "recyclerView");
            A.checkNotNullParameter(z10, "viewHolder");
            this.callback.clearView(recyclerView0, z10);
        }

        @Override  // androidx.recyclerview.widget.j0
        public int convertToAbsoluteDirection(int v, int v1) {
            return this.callback.convertToAbsoluteDirection(v, v1);
        }

        @Override  // androidx.recyclerview.widget.j0
        public long getAnimationDuration(RecyclerView recyclerView0, int v, float f, float f1) {
            A.checkNotNullParameter(recyclerView0, "recyclerView");
            return this.callback.getAnimationDuration(recyclerView0, v, f, f1);
        }

        @Override  // androidx.recyclerview.widget.j0
        public int getBoundingBoxMargin() {
            return this.callback.getBoundingBoxMargin();
        }

        @Override  // androidx.recyclerview.widget.j0
        public float getMoveThreshold(z1 z10) {
            A.checkNotNullParameter(z10, "viewHolder");
            return this.callback.getMoveThreshold(z10);
        }

        @Override  // androidx.recyclerview.widget.j0
        public int getMovementFlags(RecyclerView recyclerView0, z1 z10) {
            A.checkNotNullParameter(recyclerView0, "recyclerView");
            A.checkNotNullParameter(z10, "viewHolder");
            return this.callback.getMovementFlags(recyclerView0, z10);
        }

        @Override  // androidx.recyclerview.widget.j0
        public float getSwipeThreshold(z1 z10) {
            A.checkNotNullParameter(z10, "viewHolder");
            return this.callback.getSwipeThreshold(z10);
        }

        @Override  // androidx.recyclerview.widget.j0
        public int interpolateOutOfBoundsScroll(RecyclerView recyclerView0, int v, int v1, int v2, long v3) {
            A.checkNotNullParameter(recyclerView0, "recyclerView");
            return this.callback.interpolateOutOfBoundsScroll(recyclerView0, v, v1, v2, v3);
        }

        @Override  // androidx.recyclerview.widget.j0
        public boolean isItemViewSwipeEnabled() {
            return this.callback.isItemViewSwipeEnabled();
        }

        @Override  // androidx.recyclerview.widget.j0
        public boolean isLongPressDragEnabled() {
            return this.callback.isLongPressDragEnabled();
        }

        @Override  // androidx.recyclerview.widget.j0
        public void onChildDraw(Canvas canvas0, RecyclerView recyclerView0, z1 z10, float f, float f1, int v, boolean z) {
            A.checkNotNullParameter(canvas0, "c");
            A.checkNotNullParameter(recyclerView0, "recyclerView");
            A.checkNotNullParameter(z10, "viewHolder");
            this.callback.onChildDraw(canvas0, recyclerView0, z10, f, f1, v, z);
        }

        @Override  // androidx.recyclerview.widget.j0
        public void onChildDrawOver(Canvas canvas0, RecyclerView recyclerView0, z1 z10, float f, float f1, int v, boolean z) {
            A.checkNotNullParameter(canvas0, "c");
            A.checkNotNullParameter(recyclerView0, "recyclerView");
            A.checkNotNullParameter(z10, "viewHolder");
            this.callback.onChildDrawOver(canvas0, recyclerView0, z10, f, f1, v, z);
        }

        @Override  // androidx.recyclerview.widget.j0
        public boolean onMove(RecyclerView recyclerView0, z1 z10, z1 z11) {
            A.checkNotNullParameter(recyclerView0, "recyclerView");
            A.checkNotNullParameter(z10, "viewHolder");
            A.checkNotNullParameter(z11, "target");
            return this.callback.onMove(recyclerView0, z10, z11);
        }

        @Override  // androidx.recyclerview.widget.j0
        public void onMoved(RecyclerView recyclerView0, z1 z10, int v, z1 z11, int v1, int v2, int v3) {
            A.checkNotNullParameter(recyclerView0, "recyclerView");
            A.checkNotNullParameter(z10, "viewHolder");
            A.checkNotNullParameter(z11, "target");
            this.callback.onMoved(recyclerView0, z10, v, z11, v1, v2, v3);
        }

        @Override  // androidx.recyclerview.widget.j0
        public void onSelectedChanged(z1 z10, int v) {
            this.callback.onSelectedChanged(z10, v);
        }

        @Override  // androidx.recyclerview.widget.j0
        public void onSwiped(z1 z10, int v) {
            A.checkNotNullParameter(z10, "viewHolder");
            this.callback.onSwiped(z10, v);
        }
    }

    private final Impl impl;
    private boolean isItemTouchInEffect;
    private final RecyclerView recyclerView;

    public RecyclerViewOverScrollAdapter(RecyclerView recyclerView0) {
        A.checkNotNullParameter(recyclerView0, "recyclerView");
        super();
        this.recyclerView = recyclerView0;
        f1 f10 = recyclerView0.getLayoutManager();
        if(!(f10 instanceof LinearLayoutManager) && !(f10 instanceof StaggeredGridLayoutManager)) {
            throw new IllegalArgumentException("Recycler views with custom layout managers are not supported by this adapter out of the box.Try implementing and providing an explicit \'impl\' parameter to the other c\'tors, or otherwise create a custom adapter subclass of your own.");
        }
        ImplHorizLayout recyclerViewOverScrollAdapter$ImplHorizLayout0 = (f10 instanceof LinearLayoutManager ? ((LinearLayoutManager)f10).getOrientation() : ((StaggeredGridLayoutManager)f10).getOrientation()) == 0 ? new ImplHorizLayout(this) : new ImplVerticalLayout(this);
        this.impl = recyclerViewOverScrollAdapter$ImplHorizLayout0;
    }

    public RecyclerViewOverScrollAdapter(RecyclerView recyclerView0, j0 j00) {
        A.checkNotNullParameter(recyclerView0, "recyclerView");
        A.checkNotNullParameter(j00, "itemTouchHelperCallback");
        this(recyclerView0);
        this.setUpTouchHelperCallback(j00);
    }

    public RecyclerViewOverScrollAdapter(RecyclerView recyclerView0, Impl recyclerViewOverScrollAdapter$Impl0) {
        A.checkNotNullParameter(recyclerView0, "recyclerView");
        A.checkNotNullParameter(recyclerViewOverScrollAdapter$Impl0, "impl");
        super();
        this.recyclerView = recyclerView0;
        this.impl = recyclerViewOverScrollAdapter$Impl0;
    }

    public RecyclerViewOverScrollAdapter(RecyclerView recyclerView0, Impl recyclerViewOverScrollAdapter$Impl0, j0 j00) {
        A.checkNotNullParameter(recyclerView0, "recyclerView");
        A.checkNotNullParameter(recyclerViewOverScrollAdapter$Impl0, "impl");
        A.checkNotNullParameter(j00, "itemTouchHelperCallback");
        this(recyclerView0, recyclerViewOverScrollAdapter$Impl0);
        this.setUpTouchHelperCallback(j00);
    }

    public static final boolean access$isItemTouchInEffect$p(RecyclerViewOverScrollAdapter recyclerViewOverScrollAdapter0) {
        return recyclerViewOverScrollAdapter0.isItemTouchInEffect;
    }

    @Override  // com.kakao.tv.player.widget.list.overscroll.adapter.IOverScrollAdapter
    public View getView() {
        return this.recyclerView;
    }

    // 去混淆评级： 低(20)
    @Override  // com.kakao.tv.player.widget.list.overscroll.adapter.IOverScrollAdapter
    public boolean isInAbsoluteEnd() {
        return !this.isItemTouchInEffect && this.impl.isInAbsoluteEnd();
    }

    // 去混淆评级： 低(20)
    @Override  // com.kakao.tv.player.widget.list.overscroll.adapter.IOverScrollAdapter
    public boolean isInAbsoluteStart() {
        return !this.isItemTouchInEffect && this.impl.isInAbsoluteStart();
    }

    public final void setUpTouchHelperCallback(j0 j00) {
        A.checkNotNullParameter(j00, "itemTouchHelperCallback");
        new o0(new ItemTouchHelperCallbackWrapper(j00, j00) {
            final j0 $itemTouchHelperCallback;

            {
                RecyclerViewOverScrollAdapter.this = recyclerViewOverScrollAdapter0;
                this.$itemTouchHelperCallback = j00;
                super(j01);
            }

            @Override  // com.kakao.tv.player.widget.list.overscroll.adapter.RecyclerViewOverScrollAdapter$ItemTouchHelperCallbackWrapper
            public void onSelectedChanged(z1 z10, int v) {
                RecyclerViewOverScrollAdapter.this.isItemTouchInEffect = v != 0;
                super.onSelectedChanged(z10, v);
            }
        }).attachToRecyclerView(this.recyclerView);
    }
}

