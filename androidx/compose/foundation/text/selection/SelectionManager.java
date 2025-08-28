package androidx.compose.foundation.text.selection;

import O.i;
import O.j;
import R.a;
import R.c;
import U7.l;
import U7.p;
import U7.r;
import android.view.KeyEvent;
import androidx.collection.C;
import androidx.collection.T;
import androidx.collection.U;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.P;
import androidx.compose.foundation.text.input.internal.C0;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.ui.focus.D;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.b;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.Q;
import androidx.compose.ui.layout.B0;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.layout.O;
import androidx.compose.ui.platform.TextToolbarStatus;
import androidx.compose.ui.platform.q;
import androidx.compose.ui.platform.s1;
import androidx.compose.ui.platform.x0;
import androidx.compose.ui.text.e;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.w;
import g0.A;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Pair;
import kotlin.coroutines.d;
import kotlin.jvm.internal.Lambda;

public final class SelectionManager {
    public static final int $stable = 8;
    public final SelectionRegistrarImpl a;
    public final D0 b;
    public final D0 c;
    public Lambda d;
    public a e;
    public x0 f;
    public s1 g;
    public FocusRequester h;
    public final D0 i;
    public i j;
    public N k;
    public final D0 l;
    public final D0 m;
    public final D0 n;
    public final D0 o;
    public final D0 p;
    public final D0 q;
    public z r;
    public boolean s;

    public SelectionManager(SelectionRegistrarImpl selectionRegistrarImpl0) {
        super();
        this.a = selectionRegistrarImpl0;
        this.b = S1.mutableStateOf$default(null, null, 2, null);
        this.c = S1.mutableStateOf$default(Boolean.TRUE, null, 2, null);
        this.d = new l() {
            {
                SelectionManager.this = selectionManager0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((o)object0));
                return L.INSTANCE;
            }

            public final void invoke(o o0) {
                SelectionManager.this.setSelection(o0);
            }
        };
        this.h = new FocusRequester();
        this.i = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.l = S1.mutableStateOf$default(i.box-impl(i.Companion.getZero-F1C5BW0()), null, 2, null);
        this.m = S1.mutableStateOf$default(i.box-impl(i.Companion.getZero-F1C5BW0()), null, 2, null);
        this.n = S1.mutableStateOf$default(null, null, 2, null);
        this.o = S1.mutableStateOf$default(null, null, 2, null);
        this.p = S1.mutableStateOf$default(null, null, 2, null);
        this.q = S1.mutableStateOf$default(null, null, 2, null);
        selectionRegistrarImpl0.setOnPositionChangeCallback$foundation_release(new l() {
            {
                SelectionManager.this = selectionManager0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Number)object0).longValue());
                return L.INSTANCE;
            }

            public final void invoke(long v) {
                if(SelectionManager.access$getSelectionRegistrar$p(SelectionManager.this).getSubselections().contains(v)) {
                    SelectionManager.access$updateHandleOffsets(SelectionManager.this);
                    SelectionManager.access$updateSelectionToolbar(SelectionManager.this);
                }
            }
        });
        selectionRegistrarImpl0.setOnSelectionUpdateStartCallback$foundation_release(new r() {
            {
                SelectionManager.this = selectionManager0;
                super(4);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                this.invoke-Rg1IO4c(((Boolean)object0).booleanValue(), ((N)object1), ((i)object2).unbox-impl(), ((t)object3));
                return L.INSTANCE;
            }

            public final void invoke-Rg1IO4c(boolean z, N n0, long v, t t0) {
                long v1 = n0.getSize-YbymL2g();
                O.l l0 = new O.l(0.0f, 0.0f, ((float)A.getWidth-impl(v1)), ((float)A.getHeight-impl(v1)));
                if(!G.containsInclusive-Uv8p0NA(l0, v)) {
                    v = C0.coerceIn-3MmeM6k(v, l0);
                }
                long v2 = SelectionManager.access$convertToContainerCoordinates-R5De75A(SelectionManager.this, n0, v);
                if(j.isSpecified-k-4lQ0M(v2)) {
                    SelectionManager.this.setInTouchMode(z);
                    SelectionManager.access$startSelection-9KIMszo(SelectionManager.this, v2, false, t0);
                    SelectionManager.this.getFocusRequester().requestFocus();
                    SelectionManager.this.setShowToolbar$foundation_release(false);
                }
            }
        });
        selectionRegistrarImpl0.setOnSelectionUpdateSelectAll$foundation_release(new p() {
            {
                SelectionManager.this = selectionManager0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((Boolean)object0).booleanValue(), ((Number)object1).longValue());
                return L.INSTANCE;
            }

            public final void invoke(boolean z, long v) {
                o o0 = SelectionManager.this.getSelection();
                Pair pair0 = SelectionManager.this.selectAllInSelectable$foundation_release(v, o0);
                o o1 = (o)pair0.component1();
                C c0 = (C)pair0.component2();
                if(!kotlin.jvm.internal.A.areEqual(o1, SelectionManager.this.getSelection())) {
                    SelectionManager.access$getSelectionRegistrar$p(SelectionManager.this).setSubselections(c0);
                    SelectionManager.this.getOnSelectionChange().invoke(o1);
                }
                SelectionManager.this.setInTouchMode(z);
                SelectionManager.this.getFocusRequester().requestFocus();
                SelectionManager.this.setShowToolbar$foundation_release(false);
            }
        });
        selectionRegistrarImpl0.setOnSelectionUpdateCallback$foundation_release(new U7.t() {
            {
                SelectionManager.this = selectionManager0;
                super(6);
            }

            @Override  // U7.t
            public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5) {
                return this.invoke-pGV3PM0(((Boolean)object0).booleanValue(), ((N)object1), ((i)object2).unbox-impl(), ((i)object3).unbox-impl(), ((Boolean)object4).booleanValue(), ((t)object5));
            }

            public final Boolean invoke-pGV3PM0(boolean z, N n0, long v, long v1, boolean z1, t t0) {
                long v2 = SelectionManager.access$convertToContainerCoordinates-R5De75A(SelectionManager.this, n0, v);
                long v3 = SelectionManager.access$convertToContainerCoordinates-R5De75A(SelectionManager.this, n0, v1);
                SelectionManager.this.setInTouchMode(z);
                i i0 = i.box-impl(v2);
                return Boolean.valueOf(SelectionManager.this.updateSelection-qNKwrvQ$foundation_release(i0, v3, z1, t0));
            }
        });
        selectionRegistrarImpl0.setOnSelectionUpdateEndCallback$foundation_release(new U7.a() {
            {
                SelectionManager.this = selectionManager0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                SelectionManager.this.setShowToolbar$foundation_release(true);
                SelectionManager.access$setDraggingHandle(SelectionManager.this, null);
                SelectionManager.access$setCurrentDragPosition-_kEHs6E(SelectionManager.this, null);
            }
        });
        selectionRegistrarImpl0.setOnSelectableChangeCallback$foundation_release(new l() {
            {
                SelectionManager.this = selectionManager0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Number)object0).longValue());
                return L.INSTANCE;
            }

            public final void invoke(long v) {
                if(SelectionManager.access$getSelectionRegistrar$p(SelectionManager.this).getSubselections().contains(v)) {
                    SelectionManager.this.onRelease();
                    SelectionManager.this.setSelection(null);
                }
            }
        });
        selectionRegistrarImpl0.setAfterSelectableUnsubscribe$foundation_release(new l() {
            {
                SelectionManager.this = selectionManager0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Number)object0).longValue());
                return L.INSTANCE;
            }

            public final void invoke(long v) {
                o o0 = SelectionManager.this.getSelection();
                if(o0 != null) {
                    n n0 = o0.getStart();
                    if(n0 != null && v == n0.getSelectableId()) {
                        SelectionManager.access$setStartHandlePosition-_kEHs6E(SelectionManager.this, null);
                    }
                }
                o o1 = SelectionManager.this.getSelection();
                if(o1 != null) {
                    n n1 = o1.getEnd();
                    if(n1 != null && v == n1.getSelectableId()) {
                        SelectionManager.access$setEndHandlePosition-_kEHs6E(SelectionManager.this, null);
                    }
                }
                if(SelectionManager.access$getSelectionRegistrar$p(SelectionManager.this).getSubselections().contains(v)) {
                    SelectionManager.access$updateSelectionToolbar(SelectionManager.this);
                }
            }
        });
    }

    public final void a() {
        i i0;
        androidx.compose.foundation.text.selection.l l1;
        androidx.compose.foundation.text.selection.l l0;
        o o0 = this.getSelection();
        N n0 = this.k;
        Object object0 = null;
        if(o0 == null) {
            l0 = null;
        }
        else {
            n n1 = o0.getStart();
            l0 = n1 == null ? null : this.getAnchorSelectable$foundation_release(n1);
        }
        if(o0 == null) {
            l1 = null;
        }
        else {
            n n2 = o0.getEnd();
            l1 = n2 == null ? null : this.getAnchorSelectable$foundation_release(n2);
        }
        N n3 = l0 == null ? null : ((androidx.compose.foundation.text.selection.i)l0).getLayoutCoordinates();
        N n4 = l1 == null ? null : ((androidx.compose.foundation.text.selection.i)l1).getLayoutCoordinates();
        D0 d00 = this.o;
        D0 d01 = this.n;
        if(o0 != null && n0 != null && n0.isAttached() && (n3 != null || n4 != null)) {
            O.l l2 = G.visibleBounds(n0);
            if(n3 == null) {
                i0 = null;
            }
            else {
                long v = ((androidx.compose.foundation.text.selection.i)l0).getHandlePosition-dBAh8RU(o0, true);
                if(j.isUnspecified-k-4lQ0M(v)) {
                    i0 = null;
                }
                else {
                    i0 = i.box-impl(n0.localPositionOf-R5De75A(n3, v));
                    if(this.getDraggingHandle() != Handle.SelectionStart && !G.containsInclusive-Uv8p0NA(l2, i0.unbox-impl())) {
                        i0 = null;
                    }
                }
            }
            d01.setValue(i0);
            if(n4 != null) {
                long v1 = ((androidx.compose.foundation.text.selection.i)l1).getHandlePosition-dBAh8RU(o0, false);
                if(!j.isUnspecified-k-4lQ0M(v1)) {
                    i i1 = i.box-impl(n0.localPositionOf-R5De75A(n4, v1));
                    if(this.getDraggingHandle() == Handle.SelectionEnd || G.containsInclusive-Uv8p0NA(l2, i1.unbox-impl())) {
                        object0 = i1;
                    }
                }
            }
            d00.setValue(object0);
            return;
        }
        d01.setValue(null);
        d00.setValue(null);
    }

    public static final long access$convertToContainerCoordinates-R5De75A(SelectionManager selectionManager0, N n0, long v) {
        return selectionManager0.k == null || !selectionManager0.k.isAttached() ? i.Companion.getUnspecified-F1C5BW0() : selectionManager0.requireContainerCoordinates$foundation_release().localPositionOf-R5De75A(n0, v);
    }

    public static final Object access$detectNonConsumingTap(SelectionManager selectionManager0, H h0, l l0, d d0) {
        selectionManager0.getClass();
        Object object0 = ForEachGestureKt.awaitEachGesture(h0, new SelectionManager.detectNonConsumingTap.2(l0, null), d0);
        return object0 != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object0;
    }

    public static final SelectionRegistrarImpl access$getSelectionRegistrar$p(SelectionManager selectionManager0) {
        return selectionManager0.a;
    }

    public static final void access$setCurrentDragPosition-_kEHs6E(SelectionManager selectionManager0, i i0) {
        selectionManager0.q.setValue(i0);
    }

    public static final void access$setDragBeginPosition-k-4lQ0M(SelectionManager selectionManager0, long v) {
        i i0 = i.box-impl(v);
        selectionManager0.l.setValue(i0);
    }

    public static final void access$setDragTotalDistance-k-4lQ0M(SelectionManager selectionManager0, long v) {
        i i0 = i.box-impl(v);
        selectionManager0.m.setValue(i0);
    }

    public static final void access$setDraggingHandle(SelectionManager selectionManager0, Handle handle0) {
        selectionManager0.p.setValue(handle0);
    }

    public static final void access$setEndHandlePosition-_kEHs6E(SelectionManager selectionManager0, i i0) {
        selectionManager0.o.setValue(i0);
    }

    public static final void access$setStartHandlePosition-_kEHs6E(SelectionManager selectionManager0, i i0) {
        selectionManager0.n.setValue(i0);
    }

    public static final void access$startSelection-9KIMszo(SelectionManager selectionManager0, long v, boolean z, t t0) {
        selectionManager0.r = null;
        selectionManager0.updateSelection-jyLRC_s$foundation_release(v, i.Companion.getUnspecified-F1C5BW0(), z, t0);
    }

    public static final void access$toolbarCopy(SelectionManager selectionManager0) {
        selectionManager0.copy$foundation_release();
        selectionManager0.onRelease();
    }

    public static final void access$updateHandleOffsets(SelectionManager selectionManager0) {
        selectionManager0.a();
    }

    public static final void access$updateSelectionToolbar(SelectionManager selectionManager0) {
        selectionManager0.b();
    }

    public final void b() {
        O.l l4;
        if(!this.getHasFocus()) {
            return;
        }
        SelectionManager.updateSelectionToolbar.2 selectionManager$updateSelectionToolbar$20 = null;
        s1 s10 = this.g;
        if(s10 == null) {
            return;
        }
        if(this.s && this.isInTouchMode()) {
            if(this.getSelection() == null) {
                l4 = null;
            }
            else {
                N n0 = this.k;
                if(n0 == null || !n0.isAttached()) {
                    l4 = null;
                }
                else {
                    N n1 = this.requireContainerCoordinates$foundation_release();
                    SelectionRegistrarImpl selectionRegistrarImpl0 = this.a;
                    List list0 = selectionRegistrarImpl0.sort(n1);
                    ArrayList arrayList0 = new ArrayList(list0.size());
                    int v = list0.size();
                    for(int v1 = 0; v1 < v; ++v1) {
                        androidx.compose.foundation.text.selection.l l0 = (androidx.compose.foundation.text.selection.l)list0.get(v1);
                        o o0 = (o)selectionRegistrarImpl0.getSubselections().get(((androidx.compose.foundation.text.selection.i)l0).getSelectableId());
                        Pair pair0 = o0 == null ? null : kotlin.t.to(((androidx.compose.foundation.text.selection.i)l0), o0);
                        if(pair0 != null) {
                            arrayList0.add(pair0);
                        }
                    }
                    List list1 = G.access$firstAndLast(arrayList0);
                    if(list1.isEmpty()) {
                        l4 = null;
                    }
                    else {
                        O.l l1 = G.getSelectedRegionRect(list1, n0);
                        if(kotlin.jvm.internal.A.areEqual(l1, G.a)) {
                            l4 = null;
                        }
                        else {
                            O.l l2 = G.visibleBounds(n0).intersect(l1);
                            if(l2.getWidth() < 0.0f || l2.getHeight() < 0.0f) {
                                l4 = null;
                            }
                            else {
                                O.l l3 = l2.translate-k-4lQ0M(O.positionInRoot(n0));
                                l4 = O.l.copy$default(l3, 0.0f, 0.0f, 0.0f, y.getHandleHeight() * 4.0f + l3.getBottom(), 7, null);
                            }
                        }
                    }
                }
            }
            if(l4 == null) {
                return;
            }
            SelectionManager.updateSelectionToolbar.1 selectionManager$updateSelectionToolbar$10 = this.isNonEmptySelection$foundation_release() ? new SelectionManager.updateSelectionToolbar.1(this) : null;
            if(!this.isEntireContainerSelected$foundation_release()) {
                selectionManager$updateSelectionToolbar$20 = new SelectionManager.updateSelectionToolbar.2(this);
            }
            s1.showMenu$default(s10, l4, selectionManager$updateSelectionToolbar$10, null, null, selectionManager$updateSelectionToolbar$20, 12, null);
            return;
        }
        if(s10.getStatus() == TextToolbarStatus.Shown) {
            s10.hide();
        }
    }

    public final void contextMenuOpenAdjustment-k-4lQ0M(long v) {
        o o0 = this.getSelection();
        if((o0 == null ? true : h0.getCollapsed-impl(o0.toTextRange-d9O1mEE()))) {
            this.r = null;
            this.updateSelection-jyLRC_s$foundation_release(v, i.Companion.getUnspecified-F1C5BW0(), true, t.Companion.getWord());
        }
    }

    public final void copy$foundation_release() {
        androidx.compose.ui.text.i i0 = this.getSelectedText$foundation_release();
        if(i0 != null) {
            if(i0.length() <= 0) {
                i0 = null;
            }
            if(i0 != null) {
                x0 x00 = this.f;
                if(x00 != null) {
                    ((q)x00).setText(i0);
                }
            }
        }
    }

    public final androidx.compose.foundation.text.selection.l getAnchorSelectable$foundation_release(n n0) {
        return (androidx.compose.foundation.text.selection.l)this.a.getSelectableMap$foundation_release().get(n0.getSelectableId());
    }

    public final x0 getClipboardManager() {
        return this.f;
    }

    public final N getContainerLayoutCoordinates() {
        return this.k;
    }

    public final i getCurrentDragPosition-_m7T9-E() {
        return (i)this.q.getValue();
    }

    public final long getDragBeginPosition-F1C5BW0$foundation_release() {
        return ((i)this.l.getValue()).unbox-impl();
    }

    public final long getDragTotalDistance-F1C5BW0$foundation_release() {
        return ((i)this.m.getValue()).unbox-impl();
    }

    public final Handle getDraggingHandle() {
        return (Handle)this.p.getValue();
    }

    public final i getEndHandlePosition-_m7T9-E() {
        return (i)this.o.getValue();
    }

    public final FocusRequester getFocusRequester() {
        return this.h;
    }

    public final a getHapticFeedBack() {
        return this.e;
    }

    public final boolean getHasFocus() {
        return ((Boolean)this.i.getValue()).booleanValue();
    }

    public final w getModifier() {
        w w1;
        w w0 = w.Companion;
        androidx.compose.foundation.text.selection.SelectionManager.modifier.1 selectionManager$modifier$10 = new U7.a() {
            {
                SelectionManager.this = selectionManager0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                SelectionManager.this.onRelease();
            }
        };
        if(this.getHasFocus()) {
            SelectionManager.onClearSelectionRequested.1 selectionManager$onClearSelectionRequested$10 = new SelectionManager.onClearSelectionRequested.1(this, selectionManager$modifier$10, null);
            w1 = Q.pointerInput(w0, L.INSTANCE, selectionManager$onClearSelectionRequested$10);
        }
        else {
            w1 = w0;
        }
        w w2 = androidx.compose.ui.input.key.a.onKeyEvent(SelectionGesturesKt.updateSelectionTouchMode(FocusableKt.focusable$default(b.onFocusChanged(androidx.compose.ui.focus.A.focusRequester(B0.onGloballyPositioned(w1, new l() {
            {
                SelectionManager.this = selectionManager0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N)object0));
                return L.INSTANCE;
            }

            public final void invoke(N n0) {
                SelectionManager.this.setContainerLayoutCoordinates(n0);
            }
        }), this.h), new l() {
            {
                SelectionManager.this = selectionManager0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((D)object0));
                return L.INSTANCE;
            }

            public final void invoke(D d0) {
                if(!d0.isFocused() && SelectionManager.this.getHasFocus()) {
                    SelectionManager.this.onRelease();
                }
                boolean z = d0.isFocused();
                SelectionManager.this.setHasFocus(z);
            }
        }), false, null, 3, null), new l() {
            {
                SelectionManager.this = selectionManager0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Boolean)object0).booleanValue());
                return L.INSTANCE;
            }

            public final void invoke(boolean z) {
                SelectionManager.this.setInTouchMode(z);
            }
        }), new l() {
            {
                SelectionManager.this = selectionManager0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke-ZmokQxo(((T.d)object0).unbox-impl());
            }

            public final Boolean invoke-ZmokQxo(KeyEvent keyEvent0) {
                if(SelectionManager_androidKt.isCopyKeyEvent-ZmokQxo(keyEvent0)) {
                    SelectionManager.this.copy$foundation_release();
                    return true;
                }
                return false;
            }
        });
        if(this.getDraggingHandle() != null && this.isInTouchMode() && !this.isTriviallyCollapsedSelection$foundation_release()) {
            w0 = SelectionManager_androidKt.selectionMagnifier(w0, this);
        }
        return w2.then(w0);
    }

    public final l getOnSelectionChange() {
        return this.d;
    }

    public final z getPreviousSelectionLayout$foundation_release() {
        return this.r;
    }

    public static void getPreviousSelectionLayout$foundation_release$annotations() {
    }

    public final androidx.compose.ui.text.i getSelectedText$foundation_release() {
        if(this.getSelection() != null) {
            SelectionRegistrarImpl selectionRegistrarImpl0 = this.a;
            if(!selectionRegistrarImpl0.getSubselections().isEmpty()) {
                e e0 = new e(0, 1, null);
                List list0 = selectionRegistrarImpl0.sort(this.requireContainerCoordinates$foundation_release());
                int v1 = list0.size();
                for(int v = 0; v < v1; ++v) {
                    androidx.compose.foundation.text.selection.l l0 = (androidx.compose.foundation.text.selection.l)list0.get(v);
                    C c0 = selectionRegistrarImpl0.getSubselections();
                    androidx.compose.foundation.text.selection.i i0 = (androidx.compose.foundation.text.selection.i)l0;
                    o o0 = (o)c0.get(i0.getSelectableId());
                    if(o0 != null) {
                        androidx.compose.ui.text.i i1 = i0.getText();
                        e0.append((o0.getHandlesCrossed() ? i1.subSequence(o0.getEnd().getOffset(), o0.getStart().getOffset()) : i1.subSequence(o0.getStart().getOffset(), o0.getEnd().getOffset())));
                    }
                }
                return e0.toAnnotatedString();
            }
        }
        return null;
    }

    public final o getSelection() {
        return (o)this.b.getValue();
    }

    public final boolean getShowToolbar$foundation_release() {
        return this.s;
    }

    public final i getStartHandlePosition-_m7T9-E() {
        return (i)this.n.getValue();
    }

    public final s1 getTextToolbar() {
        return this.g;
    }

    public final P handleDragObserver(boolean z) {
        return new E(z, this);
    }

    public final boolean isEntireContainerSelected$foundation_release() {
        N n0 = this.requireContainerCoordinates$foundation_release();
        SelectionRegistrarImpl selectionRegistrarImpl0 = this.a;
        List list0 = selectionRegistrarImpl0.sort(n0);
        if(list0.isEmpty()) {
            return true;
        }
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            androidx.compose.foundation.text.selection.i i0 = (androidx.compose.foundation.text.selection.i)(((androidx.compose.foundation.text.selection.l)list0.get(v1)));
            androidx.compose.ui.text.i i1 = i0.getText();
            if(i1.length() != 0) {
                o o0 = (o)selectionRegistrarImpl0.getSubselections().get(i0.getSelectableId());
                if(o0 == null || Math.abs(o0.getStart().getOffset() - o0.getEnd().getOffset()) != i1.length()) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean isInTouchMode() {
        return ((Boolean)this.c.getValue()).booleanValue();
    }

    public final boolean isNonEmptySelection$foundation_release() {
        o o0 = this.getSelection();
        if(o0 == null) {
            return false;
        }
        if(kotlin.jvm.internal.A.areEqual(o0.getStart(), o0.getEnd())) {
            return false;
        }
        if(Long.compare(o0.getStart().getSelectableId(), o0.getEnd().getSelectableId()) == 0) {
            return true;
        }
        N n0 = this.requireContainerCoordinates$foundation_release();
        SelectionRegistrarImpl selectionRegistrarImpl0 = this.a;
        List list0 = selectionRegistrarImpl0.sort(n0);
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            androidx.compose.foundation.text.selection.l l0 = (androidx.compose.foundation.text.selection.l)list0.get(v1);
            o o1 = (o)selectionRegistrarImpl0.getSubselections().get(((androidx.compose.foundation.text.selection.i)l0).getSelectableId());
            if(o1 != null && o1.getStart().getOffset() != o1.getEnd().getOffset()) {
                return true;
            }
        }
        return false;
    }

    public final boolean isTriviallyCollapsedSelection$foundation_release() {
        o o0 = this.getSelection();
        return o0 == null ? true : kotlin.jvm.internal.A.areEqual(o0.getStart(), o0.getEnd());
    }

    public final void onRelease() {
        C c0 = androidx.collection.D.emptyLongObjectMap();
        this.a.setSubselections(c0);
        this.setShowToolbar$foundation_release(false);
        if(this.getSelection() != null) {
            ((l)this.d).invoke(null);
            if(this.isInTouchMode()) {
                a a0 = this.e;
                if(a0 != null) {
                    ((R.d)a0).performHapticFeedback-CdsT49E(c.Companion.getTextHandleMove-5zf0vsI());
                }
            }
        }
    }

    public final N requireContainerCoordinates$foundation_release() {
        N n0 = this.k;
        if(n0 == null) {
            throw new IllegalArgumentException("null coordinates");
        }
        if(!n0.isAttached()) {
            throw new IllegalArgumentException("unattached coordinates");
        }
        return n0;
    }

    public final void selectAll$foundation_release() {
        N n0 = this.requireContainerCoordinates$foundation_release();
        SelectionRegistrarImpl selectionRegistrarImpl0 = this.a;
        List list0 = selectionRegistrarImpl0.sort(n0);
        if(list0.isEmpty()) {
            return;
        }
        U u0 = androidx.collection.D.mutableLongObjectMapOf();
        int v = list0.size();
        o o0 = null;
        o o1 = null;
        for(int v1 = 0; v1 < v; ++v1) {
            androidx.compose.foundation.text.selection.i i0 = (androidx.compose.foundation.text.selection.i)(((androidx.compose.foundation.text.selection.l)list0.get(v1)));
            o o2 = i0.getSelectAllSelection();
            if(o2 != null) {
                if(o0 == null) {
                    o0 = o2;
                }
                u0.put(i0.getSelectableId(), o2);
                o1 = o2;
            }
        }
        if(u0.isEmpty()) {
            return;
        }
        if(o0 != o1) {
            kotlin.jvm.internal.A.checkNotNull(o0);
            kotlin.jvm.internal.A.checkNotNull(o1);
            o0 = new o(o0.getStart(), o1.getEnd(), false);
        }
        selectionRegistrarImpl0.setSubselections(u0);
        ((l)this.d).invoke(o0);
        this.r = null;
    }

    public final Pair selectAllInSelectable$foundation_release(long v, o o0) {
        U u0 = androidx.collection.D.mutableLongObjectMapOf();
        N n0 = this.requireContainerCoordinates$foundation_release();
        List list0 = this.a.sort(n0);
        int v1 = list0.size();
        Object object0 = null;
        for(int v2 = 0; v2 < v1; ++v2) {
            androidx.compose.foundation.text.selection.i i0 = (androidx.compose.foundation.text.selection.i)(((androidx.compose.foundation.text.selection.l)list0.get(v2)));
            o o1 = i0.getSelectableId() == v ? i0.getSelectAllSelection() : null;
            if(o1 != null) {
                u0.set(i0.getSelectableId(), o1);
            }
            object0 = G.merge(((o)object0), o1);
        }
        if(this.isInTouchMode() && !kotlin.jvm.internal.A.areEqual(object0, o0)) {
            a a0 = this.e;
            if(a0 != null) {
                ((R.d)a0).performHapticFeedback-CdsT49E(c.Companion.getTextHandleMove-5zf0vsI());
            }
        }
        return new Pair(object0, u0);
    }

    public final void setClipboardManager(x0 x00) {
        this.f = x00;
    }

    public final void setContainerLayoutCoordinates(N n0) {
        this.k = n0;
        if(this.getHasFocus() && this.getSelection() != null) {
            i i0 = n0 == null ? null : i.box-impl(O.positionInWindow(n0));
            if(!kotlin.jvm.internal.A.areEqual(this.j, i0)) {
                this.j = i0;
                this.a();
                this.b();
            }
        }
    }

    public final void setFocusRequester(FocusRequester focusRequester0) {
        this.h = focusRequester0;
    }

    public final void setHapticFeedBack(a a0) {
        this.e = a0;
    }

    public final void setHasFocus(boolean z) {
        this.i.setValue(Boolean.valueOf(z));
    }

    public final void setInTouchMode(boolean z) {
        D0 d00 = this.c;
        if(((Boolean)d00.getValue()).booleanValue() != z) {
            d00.setValue(Boolean.valueOf(z));
            this.b();
        }
    }

    public final void setOnSelectionChange(l l0) {
        this.d = new l(l0) {
            final l $newOnSelectionChange;

            {
                SelectionManager.this = selectionManager0;
                this.$newOnSelectionChange = l0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((o)object0));
                return L.INSTANCE;
            }

            public final void invoke(o o0) {
                SelectionManager.this.setSelection(o0);
                this.$newOnSelectionChange.invoke(o0);
            }
        };
    }

    public final void setPreviousSelectionLayout$foundation_release(z z0) {
        this.r = z0;
    }

    public final void setSelection(o o0) {
        this.b.setValue(o0);
        if(o0 != null) {
            this.a();
        }
    }

    public final void setShowToolbar$foundation_release(boolean z) {
        this.s = z;
        this.b();
    }

    public final void setTextToolbar(s1 s10) {
        this.g = s10;
    }

    public final boolean shouldPerformHaptics$foundation_release() {
        if(this.isInTouchMode()) {
            List list0 = this.a.getSelectables$foundation_release();
            int v = list0.size();
            for(int v1 = 0; v1 < v; ++v1) {
                if(((androidx.compose.foundation.text.selection.i)(((androidx.compose.foundation.text.selection.l)list0.get(v1)))).getText().length() > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean updateSelection-jyLRC_s$foundation_release(long v, long v1, boolean z, t t0) {
        this.p.setValue((z ? Handle.SelectionStart : Handle.SelectionEnd));
        i i0 = i.box-impl(v);
        this.q.setValue(i0);
        N n0 = this.requireContainerCoordinates$foundation_release();
        SelectionRegistrarImpl selectionRegistrarImpl0 = this.a;
        List list0 = selectionRegistrarImpl0.sort(n0);
        T t1 = androidx.collection.A.mutableLongIntMapOf();
        int v2 = list0.size();
        for(int v3 = 0; v3 < v2; ++v3) {
            t1.set(((androidx.compose.foundation.text.selection.i)(((androidx.compose.foundation.text.selection.l)list0.get(v3)))).getSelectableId(), v3);
        }
        androidx.compose.foundation.text.selection.D d0 = new androidx.compose.foundation.text.selection.D(t1);
        B b0 = new B(v, v1, n0, z, (j.isUnspecified-k-4lQ0M(v1) ? null : this.getSelection()), d0, null);
        int v4 = list0.size();
        for(int v5 = 0; v5 < v4; ++v5) {
            ((androidx.compose.foundation.text.selection.i)(((androidx.compose.foundation.text.selection.l)list0.get(v5)))).appendSelectableInfoToBuilder(b0);
        }
        z z1 = b0.build();
        if(!z1.shouldRecomputeSelection(this.r)) {
            return false;
        }
        o o0 = t0.adjust(z1);
        if(!kotlin.jvm.internal.A.areEqual(o0, this.getSelection())) {
            if(this.shouldPerformHaptics$foundation_release()) {
                a a0 = this.e;
                if(a0 != null) {
                    ((R.d)a0).performHapticFeedback-CdsT49E(c.Companion.getTextHandleMove-5zf0vsI());
                }
            }
            selectionRegistrarImpl0.setSubselections(z1.createSubSelections(o0));
            ((l)this.d).invoke(o0);
        }
        this.r = z1;
        return true;
    }

    public final boolean updateSelection-qNKwrvQ$foundation_release(i i0, long v, boolean z, t t0) {
        return i0 == null ? false : this.updateSelection-jyLRC_s$foundation_release(i0.unbox-impl(), v, z, t0);
    }
}

