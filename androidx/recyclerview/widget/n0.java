package androidx.recyclerview.widget;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import androidx.compose.ui.contentcapture.a;

public final class N0 implements o {
    public final RecyclerView a;

    public N0(RecyclerView recyclerView0) {
        super();
        this.a = recyclerView0;
    }

    @Override  // androidx.recyclerview.widget.o
    public void addView(View view0, int v) {
        this.a.addView(view0, v);
        this.a.dispatchChildAttached(view0);
    }

    @Override  // androidx.recyclerview.widget.o
    public void attachViewToParent(View view0, int v, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        z1 z10 = RecyclerView.getChildViewHolderInt(view0);
        RecyclerView recyclerView0 = this.a;
        boolean z = false;
        if(z10 != null) {
            z = true;
            if(!z10.isTmpDetached() && !z10.shouldIgnore()) {
                StringBuilder stringBuilder0 = new StringBuilder("Called attach on a child which is not detached: ");
                stringBuilder0.append(z10);
                throw new IllegalArgumentException(a.k(recyclerView0, stringBuilder0));
            }
            if(RecyclerView.sVerboseLoggingEnabled) {
                Log.d("RecyclerView", "reAttach " + z10);
            }
            z10.clearTmpDetachFlag();
        }
        else if(!RecyclerView.sDebugAssertionsEnabled) {
            z = true;
        }
        if(z) {
            recyclerView0.attachViewToParent(view0, v, viewGroup$LayoutParams0);
            return;
        }
        StringBuilder stringBuilder1 = new StringBuilder("No ViewHolder found for child: ");
        stringBuilder1.append(view0);
        stringBuilder1.append(", index: ");
        stringBuilder1.append(v);
        throw new IllegalArgumentException(a.k(recyclerView0, stringBuilder1));
    }

    @Override  // androidx.recyclerview.widget.o
    public void detachViewFromParent(int v) {
        View view0 = this.getChildAt(v);
        RecyclerView recyclerView0 = this.a;
        boolean z = false;
        if(view0 != null) {
            z = true;
            z1 z10 = RecyclerView.getChildViewHolderInt(view0);
            if(z10 == null) {
                recyclerView0.detachViewFromParent(v);
                return;
            }
            if(z10.isTmpDetached() && !z10.shouldIgnore()) {
                StringBuilder stringBuilder0 = new StringBuilder("called detach on an already detached child ");
                stringBuilder0.append(z10);
                throw new IllegalArgumentException(a.k(recyclerView0, stringBuilder0));
            }
            if(RecyclerView.sVerboseLoggingEnabled) {
                Log.d("RecyclerView", "tmpDetach " + z10);
            }
            z10.addFlags(0x100);
        }
        else if(!RecyclerView.sDebugAssertionsEnabled) {
            z = true;
        }
        if(z) {
            recyclerView0.detachViewFromParent(v);
            return;
        }
        StringBuilder stringBuilder1 = new StringBuilder("No view at offset ");
        stringBuilder1.append(v);
        throw new IllegalArgumentException(a.k(recyclerView0, stringBuilder1));
    }

    @Override  // androidx.recyclerview.widget.o
    public View getChildAt(int v) {
        return this.a.getChildAt(v);
    }

    @Override  // androidx.recyclerview.widget.o
    public int getChildCount() {
        return this.a.getChildCount();
    }

    @Override  // androidx.recyclerview.widget.o
    public z1 getChildViewHolder(View view0) {
        return RecyclerView.getChildViewHolderInt(view0);
    }

    @Override  // androidx.recyclerview.widget.o
    public int indexOfChild(View view0) {
        return this.a.indexOfChild(view0);
    }

    @Override  // androidx.recyclerview.widget.o
    public void onEnteredHiddenState(View view0) {
        z1 z10 = RecyclerView.getChildViewHolderInt(view0);
        if(z10 != null) {
            z10.onEnteredHiddenState(this.a);
        }
    }

    @Override  // androidx.recyclerview.widget.o
    public void onLeftHiddenState(View view0) {
        z1 z10 = RecyclerView.getChildViewHolderInt(view0);
        if(z10 != null) {
            z10.onLeftHiddenState(this.a);
        }
    }

    @Override  // androidx.recyclerview.widget.o
    public void removeAllViews() {
        RecyclerView recyclerView0;
        int v = this.getChildCount();
        for(int v1 = 0; true; ++v1) {
            recyclerView0 = this.a;
            if(v1 >= v) {
                break;
            }
            View view0 = this.getChildAt(v1);
            recyclerView0.dispatchChildDetached(view0);
            view0.clearAnimation();
        }
        recyclerView0.removeAllViews();
    }

    @Override  // androidx.recyclerview.widget.o
    public void removeViewAt(int v) {
        RecyclerView recyclerView0 = this.a;
        View view0 = recyclerView0.getChildAt(v);
        if(view0 != null) {
            recyclerView0.dispatchChildDetached(view0);
            view0.clearAnimation();
        }
        recyclerView0.removeViewAt(v);
    }
}

