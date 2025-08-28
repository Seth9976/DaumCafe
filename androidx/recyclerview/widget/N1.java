package androidx.recyclerview.widget;

import B.e;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import androidx.compose.ui.contentcapture.a;
import androidx.core.view.G0;
import androidx.core.view.b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.daum.android.cafe.widget.errorlayout.d;

public final class n1 {
    public final ArrayList a;
    public ArrayList b;
    public final ArrayList c;
    public final List d;
    public int e;
    public int f;
    public m1 g;
    public x1 h;
    public final RecyclerView i;

    public n1(RecyclerView recyclerView0) {
        this.i = recyclerView0;
        super();
        ArrayList arrayList0 = new ArrayList();
        this.a = arrayList0;
        this.b = null;
        this.c = new ArrayList();
        this.d = Collections.unmodifiableList(arrayList0);
        this.e = 2;
        this.f = 2;
    }

    public final void a(z1 z10, boolean z) {
        RecyclerView.clearNestedRecyclerViewIfNotNested(z10);
        View view0 = z10.itemView;
        RecyclerView recyclerView0 = this.i;
        B1 b10 = recyclerView0.mAccessibilityDelegate;
        if(b10 != null) {
            b b0 = b10.getItemDelegate();
            G0.setAccessibilityDelegate(view0, (b0 instanceof A1 ? ((b)((A1)b0).e.remove(view0)) : null));
        }
        if(z) {
            if(recyclerView0.mRecyclerListeners.size() > 0) {
                recyclerView0.mRecyclerListeners.get(0).getClass();
                throw new ClassCastException();
            }
            Q0 q00 = recyclerView0.mAdapter;
            if(q00 != null) {
                q00.onViewRecycled(z10);
            }
            if(recyclerView0.mState != null) {
                recyclerView0.mViewInfoStore.d(z10);
            }
            if(RecyclerView.sVerboseLoggingEnabled) {
                Log.d("RecyclerView", "dispatchViewRecycled: " + z10);
                z10.mBindingAdapter = null;
                z10.mOwnerRecyclerView = null;
                this.b().putRecycledView(z10);
                return;
            }
        }
        z10.mBindingAdapter = null;
        z10.mOwnerRecyclerView = null;
        this.b().putRecycledView(z10);
    }

    public final m1 b() {
        if(this.g == null) {
            this.g = new m1();
            this.d();
        }
        return this.g;
    }

    public void bindViewToPosition(View view0, int v) {
        g1 g10;
        z1 z10 = RecyclerView.getChildViewHolderInt(view0);
        RecyclerView recyclerView0 = this.i;
        if(z10 == null) {
            throw new IllegalArgumentException(a.k(recyclerView0, new StringBuilder("The view does not have a ViewHolder. You cannot pass arbitrary views to this method, they should be created by the Adapter")));
        }
        boolean z = false;
        int v1 = recyclerView0.mAdapterHelper.f(v, 0);
        if(v1 >= 0 && v1 < recyclerView0.mAdapter.getItemCount()) {
            this.j(z10, v1, v, 0x7FFFFFFFFFFFFFFFL);
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = z10.itemView.getLayoutParams();
            if(viewGroup$LayoutParams0 == null) {
                g10 = (g1)recyclerView0.generateDefaultLayoutParams();
                z10.itemView.setLayoutParams(g10);
            }
            else if(recyclerView0.checkLayoutParams(viewGroup$LayoutParams0)) {
                g10 = (g1)viewGroup$LayoutParams0;
            }
            else {
                g10 = (g1)recyclerView0.generateLayoutParams(viewGroup$LayoutParams0);
                z10.itemView.setLayoutParams(g10);
            }
            g10.c = true;
            g10.a = z10;
            if(z10.itemView.getParent() == null) {
                z = true;
            }
            g10.d = z;
            return;
        }
        StringBuilder stringBuilder0 = e.t(v, v1, "Inconsistency detected. Invalid item position ", "(offset:", ").state:");
        stringBuilder0.append(recyclerView0.mState.getItemCount());
        stringBuilder0.append(recyclerView0.exceptionLabel());
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    public static void c(ViewGroup viewGroup0, boolean z) {
        for(int v = viewGroup0.getChildCount() - 1; v >= 0; --v) {
            View view0 = viewGroup0.getChildAt(v);
            if(view0 instanceof ViewGroup) {
                n1.c(((ViewGroup)view0), true);
            }
        }
        if(!z) {
            return;
        }
        if(viewGroup0.getVisibility() == 4) {
            viewGroup0.setVisibility(0);
            viewGroup0.setVisibility(4);
            return;
        }
        int v1 = viewGroup0.getVisibility();
        viewGroup0.setVisibility(4);
        viewGroup0.setVisibility(v1);
    }

    public void clear() {
        this.a.clear();
        this.f();
    }

    public int convertPreLayoutPositionToPostLayout(int v) {
        RecyclerView recyclerView0 = this.i;
        if(v >= 0 && v < recyclerView0.mState.getItemCount()) {
            return recyclerView0.mState.isPreLayout() ? recyclerView0.mAdapterHelper.f(v, 0) : v;
        }
        StringBuilder stringBuilder0 = d.f(v, "invalid position ", ". State item count is ");
        stringBuilder0.append(recyclerView0.mState.getItemCount());
        stringBuilder0.append(recyclerView0.exceptionLabel());
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    public final void d() {
        if(this.g != null) {
            RecyclerView recyclerView0 = this.i;
            if(recyclerView0.mAdapter != null && recyclerView0.isAttachedToWindow()) {
                this.g.c.add(recyclerView0.mAdapter);
            }
        }
    }

    public final void e(Q0 q00, boolean z) {
        m1 m10 = this.g;
        if(m10 != null) {
            m10.c.remove(q00);
            if(m10.c.size() == 0 && !z) {
                for(int v = 0; true; ++v) {
                    SparseArray sparseArray0 = m10.a;
                    if(v >= sparseArray0.size()) {
                        break;
                    }
                    ArrayList arrayList0 = ((l1)sparseArray0.get(sparseArray0.keyAt(v))).a;
                    for(int v1 = 0; v1 < arrayList0.size(); ++v1) {
                        M0.a.callPoolingContainerOnRelease(((z1)arrayList0.get(v1)).itemView);
                    }
                }
            }
        }
    }

    public final void f() {
        ArrayList arrayList0 = this.c;
        for(int v = arrayList0.size() - 1; v >= 0; --v) {
            this.g(v);
        }
        arrayList0.clear();
        if(RecyclerView.ALLOW_THREAD_GAP_WORK) {
            X x0 = this.i.mPrefetchRegistry;
            int[] arr_v = x0.c;
            if(arr_v != null) {
                Arrays.fill(arr_v, -1);
            }
            x0.d = 0;
        }
    }

    public final void g(int v) {
        if(RecyclerView.sVerboseLoggingEnabled) {
            Log.d("RecyclerView", "Recycling cached view at index " + v);
        }
        ArrayList arrayList0 = this.c;
        z1 z10 = (z1)arrayList0.get(v);
        if(RecyclerView.sVerboseLoggingEnabled) {
            Log.d("RecyclerView", "CachedViewHolder to be recycled: " + z10);
        }
        this.a(z10, true);
        arrayList0.remove(v);
    }

    public List getScrapList() {
        return this.d;
    }

    public View getViewForPosition(int v) {
        return this.k(v, 0x7FFFFFFFFFFFFFFFL).itemView;
    }

    public final void h(z1 z10) {
        boolean z4;
        boolean z = false;
        boolean z1 = true;
        RecyclerView recyclerView0 = this.i;
        if(!z10.isScrap() && z10.itemView.getParent() == null) {
            if(!z10.isTmpDetached()) {
                if(z10.shouldIgnore()) {
                    throw new IllegalArgumentException(a.k(recyclerView0, new StringBuilder("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.")));
                }
                boolean z2 = z10.doesTransientStatePreventRecycling();
                boolean z3 = recyclerView0.mAdapter != null && z2 && recyclerView0.mAdapter.onFailedToRecycleView(z10);
                ArrayList arrayList0 = this.c;
                if(RecyclerView.sDebugAssertionsEnabled && arrayList0.contains(z10)) {
                    StringBuilder stringBuilder0 = new StringBuilder("cached view received recycle internal? ");
                    stringBuilder0.append(z10);
                    throw new IllegalArgumentException(a.k(recyclerView0, stringBuilder0));
                }
                if(z3 || z10.isRecyclable()) {
                    if(this.f <= 0 || z10.hasAnyOfTheFlags(0x20E)) {
                        z4 = false;
                    }
                    else {
                        int v = arrayList0.size();
                        if(v >= this.f && v > 0) {
                            this.g(0);
                            --v;
                        }
                        if(RecyclerView.ALLOW_THREAD_GAP_WORK && v > 0) {
                            X x0 = recyclerView0.mPrefetchRegistry;
                            int v1 = z10.mPosition;
                            if(x0.c != null) {
                                int v2 = x0.d * 2;
                                int v3 = 0;
                                while(v3 < v2) {
                                    if(x0.c[v3] == v1) {
                                        goto label_47;
                                    }
                                    v3 += 2;
                                }
                            }
                            int v4 = v - 1;
                        label_34:
                            while(v4 >= 0) {
                                int v5 = ((z1)arrayList0.get(v4)).mPosition;
                                X x1 = recyclerView0.mPrefetchRegistry;
                                if(x1.c == null) {
                                    break;
                                }
                                int v6 = x1.d * 2;
                                int v7 = 0;
                                while(true) {
                                    if(v7 >= v6) {
                                        break label_34;
                                    }
                                    if(x1.c[v7] != v5) {
                                        v7 += 2;
                                        continue;
                                    }
                                    --v4;
                                    continue label_34;
                                }
                            }
                            v = v4 + 1;
                        }
                    label_47:
                        arrayList0.add(v, z10);
                        z4 = true;
                    }
                    if(z4) {
                        z1 = false;
                    }
                    else {
                        this.a(z10, true);
                    }
                    z = z4;
                }
                else {
                    if(RecyclerView.sVerboseLoggingEnabled) {
                        Log.d("RecyclerView", "trying to recycle a non-recycleable holder. Hopefully, it will re-visit here. We are still removing it from animation lists" + recyclerView0.exceptionLabel());
                    }
                    z1 = false;
                }
                recyclerView0.mViewInfoStore.d(z10);
                if(!z && !z1 && z2) {
                    M0.a.callPoolingContainerOnRelease(z10.itemView);
                    z10.mBindingAdapter = null;
                    z10.mOwnerRecyclerView = null;
                }
                return;
            }
            StringBuilder stringBuilder1 = new StringBuilder("Tmp detached view should be removed from RecyclerView before it can be recycled: ");
            stringBuilder1.append(z10);
            throw new IllegalArgumentException(a.k(recyclerView0, stringBuilder1));
        }
        StringBuilder stringBuilder2 = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
        stringBuilder2.append(z10.isScrap());
        stringBuilder2.append(" isAttached:");
        if(z10.itemView.getParent() != null) {
            z = true;
        }
        stringBuilder2.append(z);
        stringBuilder2.append(recyclerView0.exceptionLabel());
        throw new IllegalArgumentException(stringBuilder2.toString());
    }

    public final void i(View view0) {
        z1 z10 = RecyclerView.getChildViewHolderInt(view0);
        RecyclerView recyclerView0 = this.i;
        if(!z10.hasAnyOfTheFlags(12) && z10.isUpdated() && !recyclerView0.canReuseUpdatedViewHolder(z10)) {
            if(this.b == null) {
                this.b = new ArrayList();
            }
            z10.setScrapContainer(this, true);
            this.b.add(z10);
            return;
        }
        if(z10.isInvalid() && !z10.isRemoved() && !recyclerView0.mAdapter.hasStableIds()) {
            throw new IllegalArgumentException(a.k(recyclerView0, new StringBuilder("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.")));
        }
        z10.setScrapContainer(this, false);
        this.a.add(z10);
    }

    public final boolean j(z1 z10, int v, int v1, long v2) {
        z10.mBindingAdapter = null;
        RecyclerView recyclerView0 = this.i;
        z10.mOwnerRecyclerView = recyclerView0;
        int v3 = z10.getItemViewType();
        long v4 = recyclerView0.getNanoTime();
        boolean z = false;
        if(Long.compare(v2, 0x7FFFFFFFFFFFFFFFL) != 0) {
            long v5 = this.g.a(v3).d;
            if(v5 != 0L && v5 + v4 >= v2) {
                return false;
            }
        }
        if(z10.isTmpDetached()) {
            int v6 = recyclerView0.getChildCount();
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = z10.itemView.getLayoutParams();
            recyclerView0.attachViewToParent(z10.itemView, v6, viewGroup$LayoutParams0);
            z = true;
        }
        recyclerView0.mAdapter.bindViewHolder(z10, v);
        if(z) {
            recyclerView0.detachViewFromParent(z10.itemView);
        }
        m1 m10 = this.g;
        long v7 = recyclerView0.getNanoTime() - v4;
        l1 l10 = m10.a(z10.getItemViewType());
        long v8 = l10.d;
        if(v8 != 0L) {
            v7 = v7 / 4L + v8 / 4L * 3L;
        }
        l10.d = v7;
        if(recyclerView0.isAccessibilityEnabled()) {
            View view0 = z10.itemView;
            if(G0.getImportantForAccessibility(view0) == 0) {
                G0.setImportantForAccessibility(view0, 1);
            }
            B1 b10 = recyclerView0.mAccessibilityDelegate;
            if(b10 != null) {
                b b0 = b10.getItemDelegate();
                if(b0 instanceof A1) {
                    ((A1)b0).getClass();
                    b b1 = G0.getAccessibilityDelegate(view0);
                    if(b1 != null && b1 != ((A1)b0)) {
                        ((A1)b0).e.put(view0, b1);
                    }
                }
                G0.setAccessibilityDelegate(view0, b0);
            }
        }
        if(recyclerView0.mState.isPreLayout()) {
            z10.mPreLayoutPosition = v1;
        }
        return true;
    }

    public final z1 k(int v, long v1) {
        g1 g10;
        boolean z2;
        z1 z110;
        int v26;
        boolean z1;
        View view0;
        int v7;
        z1 z10;
        boolean z = false;
        RecyclerView recyclerView0 = this.i;
        if(v >= 0 && v < recyclerView0.mState.getItemCount()) {
            if(recyclerView0.mState.isPreLayout()) {
                ArrayList arrayList0 = this.b;
                if(arrayList0 != null) {
                    int v2 = arrayList0.size();
                    if(v2 != 0) {
                        int v3 = 0;
                        while(v3 < v2) {
                            z10 = (z1)this.b.get(v3);
                            if(!z10.wasReturnedFromScrap() && z10.getLayoutPosition() == v) {
                                z10.addFlags(0x20);
                                goto label_30;
                            }
                            ++v3;
                        }
                        if(recyclerView0.mAdapter.hasStableIds()) {
                            int v4 = recyclerView0.mAdapterHelper.f(v, 0);
                            if(v4 > 0 && v4 < recyclerView0.mAdapter.getItemCount()) {
                                long v5 = recyclerView0.mAdapter.getItemId(v4);
                                int v6 = 0;
                                while(v6 < v2) {
                                    z1 z11 = (z1)this.b.get(v6);
                                    if(!z11.wasReturnedFromScrap() && z11.getItemId() == v5) {
                                        z11.addFlags(0x20);
                                        z10 = z11;
                                        goto label_30;
                                    }
                                    ++v6;
                                }
                            }
                        }
                    }
                }
                z10 = null;
            label_30:
                v7 = z10 == null ? 0 : 1;
            }
            else {
                v7 = 0;
                z10 = null;
            }
            ArrayList arrayList1 = this.c;
            ArrayList arrayList2 = this.a;
            if(z10 == null) {
                int v8 = arrayList2.size();
                int v9 = 0;
            alab1:
                while(true) {
                    if(v9 < v8) {
                        z1 z12 = (z1)arrayList2.get(v9);
                        if(!z12.wasReturnedFromScrap() && z12.getLayoutPosition() == v && !z12.isInvalid() && (recyclerView0.mState.h || !z12.isRemoved())) {
                            z12.addFlags(0x20);
                            z10 = z12;
                            break;
                        }
                        ++v9;
                        continue;
                    }
                    p p0 = recyclerView0.mChildHelper;
                    ArrayList arrayList3 = p0.c;
                    int v10 = arrayList3.size();
                    int v11 = 0;
                    while(true) {
                        view0 = null;
                        if(v11 < v10) {
                            view0 = (View)arrayList3.get(v11);
                            z1 z13 = p0.a.getChildViewHolder(view0);
                            if(z13.getLayoutPosition() != v || z13.isInvalid() || z13.isRemoved()) {
                                ++v11;
                                continue;
                            }
                        }
                        break;
                    }
                    if(view0 == null) {
                        int v15 = arrayList1.size();
                        int v16 = 0;
                        while(true) {
                            z10 = null;
                            if(v16 < v15) {
                                z10 = (z1)arrayList1.get(v16);
                                if(!z10.isInvalid() && z10.getLayoutPosition() == v && !z10.isAttachedToTransitionOverlay()) {
                                    arrayList1.remove(v16);
                                    if(!RecyclerView.sVerboseLoggingEnabled) {
                                        break alab1;
                                    }
                                    Log.d("RecyclerView", "getScrapOrHiddenOrCachedHolderForPosition(" + v + ") found match in cache: " + z10);
                                    break alab1;
                                }
                                ++v16;
                                continue;
                            }
                            break alab1;
                        }
                    }
                    else {
                        z1 z14 = RecyclerView.getChildViewHolderInt(view0);
                        p p1 = recyclerView0.mChildHelper;
                        int v12 = p1.a.indexOfChild(view0);
                        if(v12 < 0) {
                            throw new IllegalArgumentException("view is not a child, cannot hide " + view0);
                        }
                        n n0 = p1.b;
                        if(!n0.d(v12)) {
                            throw new RuntimeException("trying to unhide a view that was not hidden" + view0);
                        }
                        n0.a(v12);
                        p1.h(view0);
                        int v13 = recyclerView0.mChildHelper.f(view0);
                        if(v13 != -1) {
                            p p2 = recyclerView0.mChildHelper;
                            int v14 = p2.e(v13);
                            p2.b.f(v14);
                            p2.a.detachViewFromParent(v14);
                            this.i(view0);
                            z14.addFlags(0x2020);
                            z10 = z14;
                            break;
                        }
                        StringBuilder stringBuilder0 = new StringBuilder("layout index should not be -1 after unhiding a view:");
                        stringBuilder0.append(z14);
                        throw new IllegalStateException(a.k(recyclerView0, stringBuilder0));
                    }
                    goto label_129;
                }
                if(z10 != null) {
                    if(z10.isRemoved()) {
                        if(RecyclerView.sDebugAssertionsEnabled && !recyclerView0.mState.isPreLayout()) {
                            throw new IllegalStateException(a.k(recyclerView0, new StringBuilder("should not receive a removed view unless it is pre layout")));
                        }
                        z1 = recyclerView0.mState.isPreLayout();
                    }
                    else {
                        if(z10.mPosition < 0 || z10.mPosition >= recyclerView0.mAdapter.getItemCount()) {
                            goto label_126;
                        }
                        if(!recyclerView0.mState.isPreLayout() && recyclerView0.mAdapter.getItemViewType(z10.mPosition) != z10.getItemViewType()) {
                            z1 = false;
                        }
                        else if(!recyclerView0.mAdapter.hasStableIds() || z10.getItemId() == recyclerView0.mAdapter.getItemId(z10.mPosition)) {
                            z1 = true;
                        }
                        else {
                            z1 = false;
                        }
                    }
                    if(z1) {
                        v7 = 1;
                        goto label_129;
                    label_126:
                        StringBuilder stringBuilder1 = new StringBuilder("Inconsistency detected. Invalid view holder adapter position");
                        stringBuilder1.append(z10);
                        throw new IndexOutOfBoundsException(a.k(recyclerView0, stringBuilder1));
                    }
                    else {
                        z10.addFlags(4);
                        if(z10.isScrap()) {
                            recyclerView0.removeDetachedView(z10.itemView, false);
                            z10.unScrap();
                        }
                        else if(z10.wasReturnedFromScrap()) {
                            z10.clearReturnedFromScrapFlag();
                        }
                        this.h(z10);
                        z10 = null;
                    }
                }
            }
        label_129:
            if(z10 == null) {
                int v17 = recyclerView0.mAdapterHelper.f(v, 0);
                if(v17 < 0 || v17 >= recyclerView0.mAdapter.getItemCount()) {
                    goto label_217;
                }
                int v18 = recyclerView0.mAdapter.getItemViewType(v17);
                if(recyclerView0.mAdapter.hasStableIds()) {
                    long v19 = recyclerView0.mAdapter.getItemId(v17);
                    int v20 = arrayList2.size() - 1;
                alab2:
                    while(true) {
                        if(v20 < 0) {
                            for(int v21 = arrayList1.size() - 1; v21 >= 0; --v21) {
                                z1 z17 = (z1)arrayList1.get(v21);
                                if(z17.getItemId() == v19 && !z17.isAttachedToTransitionOverlay()) {
                                    if(v18 == z17.getItemViewType()) {
                                        arrayList1.remove(v21);
                                        z10 = z17;
                                        break alab2;
                                    }
                                    this.g(v21);
                                    break;
                                }
                            }
                            z10 = null;
                            break;
                        }
                        z1 z15 = (z1)arrayList2.get(v20);
                        if(z15.getItemId() == v19 && !z15.wasReturnedFromScrap()) {
                            if(v18 == z15.getItemViewType()) {
                                z15.addFlags(0x20);
                                if(z15.isRemoved() && !recyclerView0.mState.isPreLayout()) {
                                    z15.setFlags(2, 14);
                                }
                                z10 = z15;
                                break;
                            }
                            arrayList2.remove(v20);
                            recyclerView0.removeDetachedView(z15.itemView, false);
                            z1 z16 = RecyclerView.getChildViewHolderInt(z15.itemView);
                            z16.mScrapContainer = null;
                            z16.mInChangeScrap = false;
                            z16.clearReturnedFromScrapFlag();
                            this.h(z16);
                        }
                        --v20;
                    }
                    if(z10 != null) {
                        z10.mPosition = v17;
                        v7 = 1;
                    }
                }
                if(z10 == null) {
                    x1 x10 = this.h;
                    if(x10 != null) {
                        View view1 = x10.getViewForPositionAndType(this, v, v18);
                        if(view1 != null) {
                            z10 = recyclerView0.getChildViewHolder(view1);
                            if(z10 == null) {
                                throw new IllegalArgumentException(a.k(recyclerView0, new StringBuilder("getViewForPositionAndType returned a view which does not have a ViewHolder")));
                            }
                            if(z10.shouldIgnore()) {
                                throw new IllegalArgumentException(a.k(recyclerView0, new StringBuilder("getViewForPositionAndType returned a view that is ignored. You must call stopIgnoring before returning this view.")));
                            }
                        }
                    }
                }
                if(z10 == null) {
                    if(RecyclerView.sVerboseLoggingEnabled) {
                        Log.d("RecyclerView", "tryGetViewHolderForPositionByDeadline(" + v + ") fetching from shared pool");
                    }
                    z1 z18 = this.b().getRecycledView(v18);
                    if(z18 != null) {
                        z18.resetInternal();
                        if(RecyclerView.FORCE_INVALIDATE_DISPLAY_LIST) {
                            View view2 = z18.itemView;
                            if(view2 instanceof ViewGroup) {
                                n1.c(((ViewGroup)view2), false);
                            }
                        }
                    }
                    z10 = z18;
                }
                if(z10 == null) {
                    long v22 = recyclerView0.getNanoTime();
                    if(Long.compare(v1, 0x7FFFFFFFFFFFFFFFL) != 0) {
                        long v23 = this.g.a(v18).c;
                        if(v23 != 0L && v23 + v22 >= v1) {
                            return null;
                        }
                    }
                    z1 z19 = recyclerView0.mAdapter.createViewHolder(recyclerView0, v18);
                    if(RecyclerView.ALLOW_THREAD_GAP_WORK) {
                        RecyclerView recyclerView1 = RecyclerView.findNestedRecyclerView(z19.itemView);
                        if(recyclerView1 != null) {
                            z19.mNestedRecyclerView = new WeakReference(recyclerView1);
                        }
                    }
                    long v24 = recyclerView0.getNanoTime() - v22;
                    l1 l10 = this.g.a(v18);
                    long v25 = l10.c;
                    if(v25 != 0L) {
                        v24 = v24 / 4L + v25 / 4L * 3L;
                    }
                    l10.c = v24;
                    if(RecyclerView.sVerboseLoggingEnabled) {
                        Log.d("RecyclerView", "tryGetViewHolderForPositionByDeadline created new ViewHolder");
                    }
                    v26 = v7;
                    z110 = z19;
                }
                else {
                    v26 = v7;
                    z110 = z10;
                    goto label_223;
                label_217:
                    StringBuilder stringBuilder2 = e.t(v, v17, "Inconsistency detected. Invalid item position ", "(offset:", ").state:");
                    stringBuilder2.append(recyclerView0.mState.getItemCount());
                    stringBuilder2.append(recyclerView0.exceptionLabel());
                    throw new IndexOutOfBoundsException(stringBuilder2.toString());
                }
            }
            else {
                v26 = v7;
                z110 = z10;
            }
        label_223:
            if(v26 != 0 && !recyclerView0.mState.isPreLayout() && z110.hasAnyOfTheFlags(0x2000)) {
                z110.setFlags(0, 0x2000);
                if(recyclerView0.mState.k) {
                    int v27 = Y0.a(z110);
                    Y0 y00 = recyclerView0.mItemAnimator;
                    List list0 = z110.getUnmodifiedPayloads();
                    recyclerView0.recordAnimationInfoIfBouncedHiddenView(z110, y00.recordPreLayoutInformation(recyclerView0.mState, z110, v27 | 0x1000, list0));
                }
            }
            if(recyclerView0.mState.isPreLayout() && z110.isBound()) {
                z110.mPreLayoutPosition = v;
                z2 = false;
            }
            else if(!z110.isBound() || z110.needsUpdate() || z110.isInvalid()) {
                if(RecyclerView.sDebugAssertionsEnabled && z110.isRemoved()) {
                    StringBuilder stringBuilder3 = new StringBuilder("Removed holder should be bound and it should come here only in pre-layout. Holder: ");
                    stringBuilder3.append(z110);
                    throw new IllegalStateException(a.k(recyclerView0, stringBuilder3));
                }
                z2 = this.j(z110, recyclerView0.mAdapterHelper.f(v, 0), v, v1);
            }
            else {
                z2 = false;
            }
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = z110.itemView.getLayoutParams();
            if(viewGroup$LayoutParams0 == null) {
                g10 = (g1)recyclerView0.generateDefaultLayoutParams();
                z110.itemView.setLayoutParams(g10);
            }
            else if(recyclerView0.checkLayoutParams(viewGroup$LayoutParams0)) {
                g10 = (g1)viewGroup$LayoutParams0;
            }
            else {
                g10 = (g1)recyclerView0.generateLayoutParams(viewGroup$LayoutParams0);
                z110.itemView.setLayoutParams(g10);
            }
            g10.a = z110;
            if(v26 != 0 && z2) {
                z = true;
            }
            g10.d = z;
            return z110;
        }
        StringBuilder stringBuilder4 = e.t(v, v, "Invalid item position ", "(", "). Item count:");
        stringBuilder4.append(recyclerView0.mState.getItemCount());
        stringBuilder4.append(recyclerView0.exceptionLabel());
        throw new IndexOutOfBoundsException(stringBuilder4.toString());
    }

    public final void l(z1 z10) {
        if(z10.mInChangeScrap) {
            this.b.remove(z10);
        }
        else {
            this.a.remove(z10);
        }
        z10.mScrapContainer = null;
        z10.mInChangeScrap = false;
        z10.clearReturnedFromScrapFlag();
    }

    public final void m() {
        f1 f10 = this.i.mLayout;
        this.f = this.e + (f10 == null ? 0 : f10.mPrefetchMaxCountObserved);
        ArrayList arrayList0 = this.c;
        for(int v = arrayList0.size() - 1; v >= 0 && arrayList0.size() > this.f; --v) {
            this.g(v);
        }
    }

    public void recycleView(View view0) {
        z1 z10 = RecyclerView.getChildViewHolderInt(view0);
        RecyclerView recyclerView0 = this.i;
        if(z10.isTmpDetached()) {
            recyclerView0.removeDetachedView(view0, false);
        }
        if(z10.isScrap()) {
            z10.unScrap();
        }
        else if(z10.wasReturnedFromScrap()) {
            z10.clearReturnedFromScrapFlag();
        }
        this.h(z10);
        if(recyclerView0.mItemAnimator != null && !z10.isRecyclable()) {
            recyclerView0.mItemAnimator.endAnimation(z10);
        }
    }

    public void setViewCacheSize(int v) {
        this.e = v;
        this.m();
    }
}

