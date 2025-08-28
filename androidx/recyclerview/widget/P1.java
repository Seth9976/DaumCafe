package androidx.recyclerview.widget;

import androidx.core.view.G0;

public final class p1 extends S0 {
    public final RecyclerView a;

    public p1(RecyclerView recyclerView0) {
        this.a = recyclerView0;
        super();
    }

    public final void a() {
        RecyclerView recyclerView0 = this.a;
        if(RecyclerView.POST_UPDATES_ON_ANIMATION && recyclerView0.mHasFixedSize && recyclerView0.mIsAttached) {
            G0.postOnAnimation(recyclerView0, recyclerView0.mUpdateChildViewsRunnable);
            return;
        }
        recyclerView0.mAdapterUpdateDuringMeasure = true;
        recyclerView0.requestLayout();
    }

    @Override  // androidx.recyclerview.widget.S0
    public void onChanged() {
        RecyclerView recyclerView0 = this.a;
        recyclerView0.assertNotInLayoutOrScroll(null);
        recyclerView0.mState.g = true;
        recyclerView0.processDataSetCompletelyChanged(true);
        if(!recyclerView0.mAdapterHelper.g()) {
            recyclerView0.requestLayout();
        }
    }

    @Override  // androidx.recyclerview.widget.S0
    public void onItemRangeChanged(int v, int v1, Object object0) {
        this.a.assertNotInLayoutOrScroll(null);
        c c0 = this.a.mAdapterHelper;
        if(v1 < 1) {
            c0.getClass();
            return;
        }
        b b0 = c0.obtainUpdateOp(4, v, v1, object0);
        c0.b.add(b0);
        c0.f |= 4;
        if(c0.b.size() == 1) {
            this.a();
        }
    }

    @Override  // androidx.recyclerview.widget.S0
    public void onItemRangeInserted(int v, int v1) {
        this.a.assertNotInLayoutOrScroll(null);
        c c0 = this.a.mAdapterHelper;
        if(v1 < 1) {
            c0.getClass();
            return;
        }
        b b0 = c0.obtainUpdateOp(1, v, v1, null);
        c0.b.add(b0);
        c0.f |= 1;
        if(c0.b.size() == 1) {
            this.a();
        }
    }

    @Override  // androidx.recyclerview.widget.S0
    public void onItemRangeMoved(int v, int v1, int v2) {
        this.a.assertNotInLayoutOrScroll(null);
        c c0 = this.a.mAdapterHelper;
        c0.getClass();
        if(v != v1) {
            if(v2 != 1) {
                throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
            }
            b b0 = c0.obtainUpdateOp(8, v, v1, null);
            c0.b.add(b0);
            c0.f |= 8;
            if(c0.b.size() == 1) {
                this.a();
            }
        }
    }

    @Override  // androidx.recyclerview.widget.S0
    public void onItemRangeRemoved(int v, int v1) {
        this.a.assertNotInLayoutOrScroll(null);
        c c0 = this.a.mAdapterHelper;
        if(v1 < 1) {
            c0.getClass();
            return;
        }
        b b0 = c0.obtainUpdateOp(2, v, v1, null);
        c0.b.add(b0);
        c0.f |= 2;
        if(c0.b.size() == 1) {
            this.a();
        }
    }

    @Override  // androidx.recyclerview.widget.S0
    public void onStateRestorationPolicyChanged() {
        RecyclerView recyclerView0 = this.a;
        if(recyclerView0.mPendingSavedState == null) {
            return;
        }
        if(recyclerView0.mAdapter != null && recyclerView0.mAdapter.canRestoreState()) {
            recyclerView0.requestLayout();
        }
    }
}

