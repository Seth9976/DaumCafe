package com.kakao.keditor.toolbar.toolbaroverlay;

import U7.a;
import android.view.View;
import androidx.databinding.W;
import androidx.databinding.i;
import androidx.recyclerview.widget.z1;
import com.kakao.keditor.BR;
import com.kakao.keditor.internal.BaseAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000E\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002:\u0001\u0019B\u0017\u0012\u000E\u0010\u0005\u001A\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001D\u0010\n\u001A\u00020\t2\f\u0010\b\u001A\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000BJ%\u0010\u000E\u001A\u00020\t2\f\u0010\b\u001A\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\r\u001A\u00020\fH\u0016¢\u0006\u0004\b\u000E\u0010\u000FR\u001F\u0010\u0005\u001A\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001A\u0004\b\u0011\u0010\u0012R$\u0010\u0013\u001A\u0004\u0018\u00018\u00008\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001A\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001A"}, d2 = {"Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuAdapter;", "T", "Lcom/kakao/keditor/internal/BaseAdapter;", "Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuAdapter$OverlayItemViewHolder;", "Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuClickedListener;", "listener", "<init>", "(Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuClickedListener;)V", "holder", "Lkotlin/L;", "onViewAttachedToWindow", "(Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuAdapter$OverlayItemViewHolder;)V", "", "position", "onBindViewHolder", "(Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuAdapter$OverlayItemViewHolder;I)V", "Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuClickedListener;", "getListener", "()Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuClickedListener;", "selectedItem", "Ljava/lang/Object;", "getSelectedItem", "()Ljava/lang/Object;", "setSelectedItem", "(Ljava/lang/Object;)V", "OverlayItemViewHolder", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public abstract class ToolbarOverlayMenuAdapter extends BaseAdapter {
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\u000F\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\f\u001A\u00020\u000B2\u0006\u0010\u0007\u001A\u00028\u00012\b\u0010\b\u001A\u0004\u0018\u00018\u00012\u000E\u0010\n\u001A\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001A\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000E\u001A\u0004\b\u000F\u0010\u0010R\u001D\u0010\u0016\u001A\u0004\u0018\u00010\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001A\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuAdapter$OverlayItemViewHolder;", "T", "Landroidx/recyclerview/widget/z1;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "item", "selectedItem", "Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuClickedListener;", "listener", "Lkotlin/L;", "bind", "(Ljava/lang/Object;Ljava/lang/Object;Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuClickedListener;)V", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Landroidx/databinding/W;", "binding$delegate", "Lkotlin/l;", "getBinding", "()Landroidx/databinding/W;", "binding", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class OverlayItemViewHolder extends z1 {
        private final l binding$delegate;
        private final View view;

        public OverlayItemViewHolder(View view0) {
            A.checkNotNullParameter(view0, "view");
            super(view0);
            this.view = view0;
            this.binding$delegate = n.lazy(new a() {
                {
                    OverlayItemViewHolder.this = toolbarOverlayMenuAdapter$OverlayItemViewHolder0;
                    super(0);
                }

                public final W invoke() {
                    return i.bind(OverlayItemViewHolder.this.itemView);
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            });
        }

        public final void bind(Object object0, Object object1, ToolbarOverlayMenuClickedListener toolbarOverlayMenuClickedListener0) {
            W w0 = this.getBinding();
            if(w0 != null) {
                w0.setVariable(BR.item, object0);
            }
            W w1 = this.getBinding();
            if(w1 != null) {
                Boolean boolean0 = Boolean.valueOf(A.areEqual(object0, object1));
                w1.setVariable(BR.isSelected, boolean0);
            }
            if(toolbarOverlayMenuClickedListener0 != null) {
                W w2 = this.getBinding();
                if(w2 != null) {
                    w2.setVariable(BR.listener, toolbarOverlayMenuClickedListener0);
                }
            }
        }

        private final W getBinding() {
            return (W)this.binding$delegate.getValue();
        }

        public final View getView() {
            return this.view;
        }
    }

    private final ToolbarOverlayMenuClickedListener listener;
    private Object selectedItem;

    public ToolbarOverlayMenuAdapter(ToolbarOverlayMenuClickedListener toolbarOverlayMenuClickedListener0) {
        super();
        this.listener = toolbarOverlayMenuClickedListener0;
    }

    public static void a(View view0) {
        ToolbarOverlayMenuAdapter.onViewAttachedToWindow$lambda$1$lambda$0(view0);
    }

    public final ToolbarOverlayMenuClickedListener getListener() {
        return this.listener;
    }

    public final Object getSelectedItem() {
        return this.selectedItem;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        this.onBindViewHolder(((OverlayItemViewHolder)z10), v);
    }

    public void onBindViewHolder(OverlayItemViewHolder toolbarOverlayMenuAdapter$OverlayItemViewHolder0, int v) {
        A.checkNotNullParameter(toolbarOverlayMenuAdapter$OverlayItemViewHolder0, "holder");
        toolbarOverlayMenuAdapter$OverlayItemViewHolder0.bind(this.get(v), this.selectedItem, this.listener);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onViewAttachedToWindow(z1 z10) {
        this.onViewAttachedToWindow(((OverlayItemViewHolder)z10));
    }

    public void onViewAttachedToWindow(OverlayItemViewHolder toolbarOverlayMenuAdapter$OverlayItemViewHolder0) {
        A.checkNotNullParameter(toolbarOverlayMenuAdapter$OverlayItemViewHolder0, "holder");
        if(toolbarOverlayMenuAdapter$OverlayItemViewHolder0.getAdapterPosition() == 0) {
            T4.a a0 = new T4.a(toolbarOverlayMenuAdapter$OverlayItemViewHolder0.itemView, 4);
            toolbarOverlayMenuAdapter$OverlayItemViewHolder0.itemView.post(a0);
        }
    }

    private static final void onViewAttachedToWindow$lambda$1$lambda$0(View view0) {
        A.checkNotNullParameter(view0, "$this_run");
        view0.performAccessibilityAction(0x40, null);
        view0.sendAccessibilityEvent(8);
    }

    public final void setSelectedItem(Object object0) {
        this.selectedItem = object0;
    }
}

