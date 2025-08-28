package com.kakao.keditor.widget.extention;

import U7.l;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j0;
import androidx.recyclerview.widget.z1;
import com.kakao.keditor.KeditorView;
import com.kakao.keditor.standard.ViewStandardKt;
import com.kakao.keditor.widget.KeditorEditText;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0013\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001F\u0010\u000B\u001A\u00020\n2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\t\u001A\u00020\bH\u0002¢\u0006\u0004\b\u000B\u0010\fJ\u001F\u0010\r\u001A\u00020\n2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\t\u001A\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ\u001F\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\t\u001A\u00020\bH\u0016¢\u0006\u0004\b\u000F\u0010\u0010J\'\u0010\u0013\u001A\u00020\u00122\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\t\u001A\u00020\b2\u0006\u0010\u0011\u001A\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014JG\u0010\u0019\u001A\u00020\n2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\t\u001A\u00020\b2\u0006\u0010\u0015\u001A\u00020\u000E2\u0006\u0010\u0011\u001A\u00020\b2\u0006\u0010\u0016\u001A\u00020\u000E2\u0006\u0010\u0017\u001A\u00020\u000E2\u0006\u0010\u0018\u001A\u00020\u000EH\u0016¢\u0006\u0004\b\u0019\u0010\u001AJ\u001F\u0010\u001B\u001A\u00020\n2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\t\u001A\u00020\bH\u0016¢\u0006\u0004\b\u001B\u0010\fJ\u001F\u0010\u001D\u001A\u00020\n2\u0006\u0010\t\u001A\u00020\b2\u0006\u0010\u001C\u001A\u00020\u000EH\u0016¢\u0006\u0004\b\u001D\u0010\u001EJ\u000F\u0010\u001F\u001A\u00020\u0012H\u0016¢\u0006\u0004\b\u001F\u0010 J\u000F\u0010!\u001A\u00020\u0012H\u0016¢\u0006\u0004\b!\u0010 R\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001A\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/kakao/keditor/widget/extention/ItemTouchHelperCallback;", "Landroidx/recyclerview/widget/j0;", "Lcom/kakao/keditor/widget/extention/ItemActionListener;", "listener", "<init>", "(Lcom/kakao/keditor/widget/extention/ItemActionListener;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/z1;", "viewHolder", "Lkotlin/L;", "onStartDrag", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/z1;)V", "onFinishDrag", "", "getMovementFlags", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/z1;)I", "target", "", "onMove", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/z1;Landroidx/recyclerview/widget/z1;)Z", "fromPos", "toPos", "x", "y", "onMoved", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/z1;ILandroidx/recyclerview/widget/z1;III)V", "clearView", "direction", "onSwiped", "(Landroidx/recyclerview/widget/z1;I)V", "isItemViewSwipeEnabled", "()Z", "isLongPressDragEnabled", "Lcom/kakao/keditor/widget/extention/ItemActionListener;", "getListener", "()Lcom/kakao/keditor/widget/extention/ItemActionListener;", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ItemTouchHelperCallback extends j0 {
    private final ItemActionListener listener;

    public ItemTouchHelperCallback(ItemActionListener itemActionListener0) {
        A.checkNotNullParameter(itemActionListener0, "listener");
        super();
        this.listener = itemActionListener0;
    }

    @Override  // androidx.recyclerview.widget.j0
    public void clearView(RecyclerView recyclerView0, z1 z10) {
        A.checkNotNullParameter(recyclerView0, "recyclerView");
        A.checkNotNullParameter(z10, "viewHolder");
        this.onFinishDrag(recyclerView0, z10);
        super.clearView(recyclerView0, z10);
    }

    public final ItemActionListener getListener() {
        return this.listener;
    }

    @Override  // androidx.recyclerview.widget.j0
    public int getMovementFlags(RecyclerView recyclerView0, z1 z10) {
        A.checkNotNullParameter(recyclerView0, "recyclerView");
        A.checkNotNullParameter(z10, "viewHolder");
        if(recyclerView0 instanceof KeditorView) {
            if(!((KeditorView)recyclerView0).isEnableDragAndDrop$keditor_release(z10)) {
                return 0;
            }
            if(((KeditorView)recyclerView0).getHeight() != ((KeditorView)recyclerView0).getInitialHeight() * 2) {
                this.onStartDrag(recyclerView0, z10);
            }
            return j0.makeMovementFlags(3, 0x30);
        }
        return j0.makeMovementFlags(3, 0x30);
    }

    @Override  // androidx.recyclerview.widget.j0
    public boolean isItemViewSwipeEnabled() {
        return false;
    }

    @Override  // androidx.recyclerview.widget.j0
    public boolean isLongPressDragEnabled() {
        return true;
    }

    private final void onFinishDrag(RecyclerView recyclerView0, z1 z10) {
        if(!(recyclerView0 instanceof KeditorView)) {
            return;
        }
        ((KeditorView)recyclerView0).setFocusBlocked$keditor_release(false);
        A.checkNotNullExpressionValue(z10.itemView, "itemView");
        ViewStandardKt.findAllKeditorEditText$default(z10.itemView, null, com.kakao.keditor.widget.extention.ItemTouchHelperCallback.onFinishDrag.1.1.INSTANCE, 1, null);
        ((KeditorView)recyclerView0).requestLayout();
        A.checkNotNullExpressionValue(z10.itemView, "itemView");
        ViewStandardKt.setScale(z10.itemView, 1.0f);
        z10.itemView.setAlpha(1.0f);
        recyclerView0.post(new a(0, this, z10));

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/kakao/keditor/widget/KeditorEditText;", "it", "Lkotlin/L;", "invoke", "(Lcom/kakao/keditor/widget/KeditorEditText;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.keditor.widget.extention.ItemTouchHelperCallback.onFinishDrag.1.1 extends Lambda implements l {
            public static final com.kakao.keditor.widget.extention.ItemTouchHelperCallback.onFinishDrag.1.1 INSTANCE;

            static {
                com.kakao.keditor.widget.extention.ItemTouchHelperCallback.onFinishDrag.1.1.INSTANCE = new com.kakao.keditor.widget.extention.ItemTouchHelperCallback.onFinishDrag.1.1();
            }

            public com.kakao.keditor.widget.extention.ItemTouchHelperCallback.onFinishDrag.1.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((KeditorEditText)object0));
                return L.INSTANCE;
            }

            public final void invoke(KeditorEditText keditorEditText0) {
                A.checkNotNullParameter(keditorEditText0, "it");
                if(ViewStandardKt.hasIsEnableState(keditorEditText0)) {
                    ViewStandardKt.restoreIsEnableState(keditorEditText0);
                }
            }
        }

    }

    private static final void onFinishDrag$lambda$2(ItemTouchHelperCallback itemTouchHelperCallback0, z1 z10) {
        A.checkNotNullParameter(itemTouchHelperCallback0, "this$0");
        A.checkNotNullParameter(z10, "$viewHolder");
        int v = z10.getAdapterPosition();
        itemTouchHelperCallback0.listener.onDragEnd(v);
    }

    @Override  // androidx.recyclerview.widget.j0
    public boolean onMove(RecyclerView recyclerView0, z1 z10, z1 z11) {
        A.checkNotNullParameter(recyclerView0, "recyclerView");
        A.checkNotNullParameter(z10, "viewHolder");
        A.checkNotNullParameter(z11, "target");
        int v = z10.getAdapterPosition();
        int v1 = z11.getAdapterPosition();
        this.listener.onItemMoved(v, v1);
        return true;
    }

    @Override  // androidx.recyclerview.widget.j0
    public void onMoved(RecyclerView recyclerView0, z1 z10, int v, z1 z11, int v1, int v2, int v3) {
        A.checkNotNullParameter(recyclerView0, "recyclerView");
        A.checkNotNullParameter(z10, "viewHolder");
        A.checkNotNullParameter(z11, "target");
        super.onMoved(recyclerView0, z10, v, z11, v1, v2, v3);
        recyclerView0.scrollBy(0, recyclerView0.getPaddingTop());
    }

    private final void onStartDrag(RecyclerView recyclerView0, z1 z10) {
        if(recyclerView0 instanceof KeditorView && !((KeditorView)recyclerView0).isReadOnly() && !((KeditorView)recyclerView0).isRequestOnly()) {
            this.listener.onDragStart();
            ((KeditorView)recyclerView0).setFocusBlocked$keditor_release(true);
            A.checkNotNullExpressionValue(z10.itemView, "itemView");
            ViewStandardKt.findAllKeditorEditText$default(z10.itemView, null, com.kakao.keditor.widget.extention.ItemTouchHelperCallback.onStartDrag.1.1.INSTANCE, 1, null);
            ((KeditorView)recyclerView0).clearEditTextFocusIfNecessary();
            ((KeditorView)recyclerView0).requestLayout();
            z10.itemView.setAlpha(0.7f);
            A.checkNotNullExpressionValue(z10.itemView, "itemView");
            ViewStandardKt.setScale(z10.itemView, 0.9f);
        }

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/kakao/keditor/widget/KeditorEditText;", "it", "Lkotlin/L;", "invoke", "(Lcom/kakao/keditor/widget/KeditorEditText;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.keditor.widget.extention.ItemTouchHelperCallback.onStartDrag.1.1 extends Lambda implements l {
            public static final com.kakao.keditor.widget.extention.ItemTouchHelperCallback.onStartDrag.1.1 INSTANCE;

            static {
                com.kakao.keditor.widget.extention.ItemTouchHelperCallback.onStartDrag.1.1.INSTANCE = new com.kakao.keditor.widget.extention.ItemTouchHelperCallback.onStartDrag.1.1();
            }

            public com.kakao.keditor.widget.extention.ItemTouchHelperCallback.onStartDrag.1.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((KeditorEditText)object0));
                return L.INSTANCE;
            }

            public final void invoke(KeditorEditText keditorEditText0) {
                A.checkNotNullParameter(keditorEditText0, "it");
                if(!ViewStandardKt.hasIsEnableState(keditorEditText0)) {
                    ViewStandardKt.saveIsEnableState(keditorEditText0);
                }
                keditorEditText0.setEnabled(false);
            }
        }

    }

    @Override  // androidx.recyclerview.widget.j0
    public void onSwiped(z1 z10, int v) {
        A.checkNotNullParameter(z10, "viewHolder");
    }
}

