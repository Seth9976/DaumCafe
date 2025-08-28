package com.kakao.keditor.plugin.pluginspec.poll.creator;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j0;
import androidx.recyclerview.widget.z1;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001F\u0010\u000B\u001A\u00020\n2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\t\u001A\u00020\bH\u0016¢\u0006\u0004\b\u000B\u0010\fJ\'\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\t\u001A\u00020\b2\u0006\u0010\r\u001A\u00020\bH\u0016¢\u0006\u0004\b\u000F\u0010\u0010J\u001F\u0010\u0013\u001A\u00020\u00122\u0006\u0010\t\u001A\u00020\b2\u0006\u0010\u0011\u001A\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000F\u0010\u0015\u001A\u00020\u000EH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollItemTouchHelperCallback;", "Landroidx/recyclerview/widget/j0;", "Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollCreatorAdapter;", "adapter", "<init>", "(Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollCreatorAdapter;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/z1;", "viewHolder", "", "getMovementFlags", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/z1;)I", "target", "", "onMove", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/z1;Landroidx/recyclerview/widget/z1;)Z", "direction", "Lkotlin/L;", "onSwiped", "(Landroidx/recyclerview/widget/z1;I)V", "isItemViewSwipeEnabled", "()Z", "Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollCreatorAdapter;", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class PollItemTouchHelperCallback extends j0 {
    private final PollCreatorAdapter adapter;

    public PollItemTouchHelperCallback(PollCreatorAdapter pollCreatorAdapter0) {
        A.checkNotNullParameter(pollCreatorAdapter0, "adapter");
        super();
        this.adapter = pollCreatorAdapter0;
    }

    @Override  // androidx.recyclerview.widget.j0
    public int getMovementFlags(RecyclerView recyclerView0, z1 z10) {
        A.checkNotNullParameter(recyclerView0, "recyclerView");
        A.checkNotNullParameter(z10, "viewHolder");
        return z10 instanceof PollItemViewHolder ? j0.makeMovementFlags(3, 12) : j0.makeMovementFlags(0, 0);
    }

    @Override  // androidx.recyclerview.widget.j0
    public boolean isItemViewSwipeEnabled() {
        return false;
    }

    @Override  // androidx.recyclerview.widget.j0
    public boolean onMove(RecyclerView recyclerView0, z1 z10, z1 z11) {
        A.checkNotNullParameter(recyclerView0, "recyclerView");
        A.checkNotNullParameter(z10, "viewHolder");
        A.checkNotNullParameter(z11, "target");
        if(z11 instanceof PollItemViewHolder) {
            int v = z10.getAdapterPosition();
            int v1 = ((PollItemViewHolder)z11).getAdapterPosition();
            this.adapter.onItemMove(v, v1);
            return true;
        }
        return false;
    }

    @Override  // androidx.recyclerview.widget.j0
    public void onSwiped(z1 z10, int v) {
        A.checkNotNullParameter(z10, "viewHolder");
    }
}

