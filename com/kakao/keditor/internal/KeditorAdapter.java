package com.kakao.keditor.internal;

import U7.a;
import Z7.B;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.z1;
import com.google.common.base.z;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.KeditorState;
import com.kakao.keditor.R.layout;
import com.kakao.keditor.plugin.attrs.item.RepresentativeImageProvider;
import com.kakao.keditor.plugin.itemspec.ItemSpecs;
import com.kakao.keditor.plugin.itemspec.ItemViewHandler.DefaultImpls;
import com.kakao.keditor.plugin.itemspec.RootItemSpec;
import com.kakao.keditor.plugin.itemspec.paragraph.ParagraphItem;
import com.kakao.keditor.plugin.itemspec.paragraph.ParagraphItemKt;
import com.kakao.keditor.standard.IntStandardKt;
import com.kakao.keditor.standard.KeditorStandardKt;
import com.kakao.keditor.standard.ViewStandardKt;
import com.kakao.keditor.util.eventbus.KeEvent;
import com.kakao.keditor.util.eventbus.ViewRequest.AddKeditorItems;
import com.kakao.keditor.util.eventbus.ViewRequest.AdjustItem;
import com.kakao.keditor.util.eventbus.ViewRequest.RequestFocus;
import com.kakao.keditor.util.eventbus.ViewRequest.UpdateRepresentState;
import com.kakao.keditor.util.eventbus.ViewRequest;
import com.kakao.keditor.widget.KeditorEditText;
import com.kakao.keditor.widget.extention.ItemActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000F\u0018\u0000 i2\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001iB3\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0007\u0012\f\u0010\n\u001A\b\u0012\u0004\u0012\u00020\u00050\t\u0012\f\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\u00050\t\u00A2\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001A\u00020\u00102\u0006\u0010\u000F\u001A\u00020\u000E\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u000F\u0010\u0013\u001A\u0004\u0018\u00010\u000E\u00A2\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001A\u00020\u0010\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u001F\u0010\u001A\u001A\u00020\u00032\u0006\u0010\u0018\u001A\u00020\u00172\u0006\u0010\u0019\u001A\u00020\u0005H\u0016\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u001F\u0010\u001E\u001A\u00020\u00102\u0006\u0010\u001C\u001A\u00020\u00032\u0006\u0010\u001D\u001A\u00020\u0005H\u0016\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\u0017\u0010 \u001A\u00020\u00052\u0006\u0010\u001D\u001A\u00020\u0005H\u0016\u00A2\u0006\u0004\b \u0010!J\u000F\u0010\"\u001A\u00020\u0010H\u0016\u00A2\u0006\u0004\b\"\u0010\u0016J\u0017\u0010#\u001A\u00020\u00102\u0006\u0010\u001D\u001A\u00020\u0005H\u0016\u00A2\u0006\u0004\b#\u0010$J\u001F\u0010\'\u001A\u00020\u00102\u0006\u0010%\u001A\u00020\u00052\u0006\u0010&\u001A\u00020\u0005H\u0016\u00A2\u0006\u0004\b\'\u0010(J\u0015\u0010+\u001A\u00020\u00102\u0006\u0010*\u001A\u00020)\u00A2\u0006\u0004\b+\u0010,J\u000F\u0010.\u001A\u00020\u0010H\u0000\u00A2\u0006\u0004\b-\u0010\u0016J\u0015\u00100\u001A\u00020\u00052\u0006\u0010/\u001A\u00020\u0005\u00A2\u0006\u0004\b0\u0010!J\u0015\u00102\u001A\u00020\u00052\u0006\u00101\u001A\u00020\u0005\u00A2\u0006\u0004\b2\u0010!J\r\u00103\u001A\u00020\u0005\u00A2\u0006\u0004\b3\u00104J\u000F\u00105\u001A\u00020\u0005H\u0016\u00A2\u0006\u0004\b5\u00104J\r\u00107\u001A\u000206\u00A2\u0006\u0004\b7\u00108J)\u0010;\u001A\u00020\u00052\u0006\u0010\u001D\u001A\u00020\u00052\u0012\u0010:\u001A\n\u0012\u0006\b\u0001\u0012\u00020\u000209\"\u00020\u0002\u00A2\u0006\u0004\b;\u0010<J+\u0010=\u001A\u00020\u00052\u0006\u0010\u001D\u001A\u00020\u00052\u0012\u0010:\u001A\n\u0012\u0006\b\u0001\u0012\u00020\u000209\"\u00020\u0002H\u0016\u00A2\u0006\u0004\b=\u0010<J\u0017\u0010>\u001A\u00020\u00102\u0006\u0010\u001D\u001A\u00020\u0005H\u0016\u00A2\u0006\u0004\b>\u0010$J\u001D\u0010@\u001A\u00020\u00102\u0006\u0010\u001D\u001A\u00020\u00052\u0006\u0010?\u001A\u00020\u0002\u00A2\u0006\u0004\b@\u0010AJ\u001F\u0010B\u001A\u00020\u00102\u0006\u0010\u001D\u001A\u00020\u00052\u0006\u0010?\u001A\u00020\u0002H\u0016\u00A2\u0006\u0004\bB\u0010AJ\r\u0010C\u001A\u00020\u0010\u00A2\u0006\u0004\bC\u0010\u0016J\u001F\u0010E\u001A\u00020\u00102\u0006\u0010\u000B\u001A\u00020\u00052\b\b\u0002\u0010D\u001A\u000206\u00A2\u0006\u0004\bE\u0010FJ+\u0010J\u001A\u00020\u00102\u0006\u0010\u001D\u001A\u00020\u00052\f\u0010H\u001A\b\u0012\u0004\u0012\u00020\u00020G2\u0006\u0010I\u001A\u000206\u00A2\u0006\u0004\bJ\u0010KJ\'\u0010:\u001A\u00020\u00052\u000E\u0010:\u001A\n\u0012\u0006\b\u0001\u0012\u00020\u0002092\u0006\u0010L\u001A\u00020\u0005H\u0002\u00A2\u0006\u0004\b:\u0010MR\u0017\u0010\u0006\u001A\u00020\u00058\u0006\u00A2\u0006\f\n\u0004\b\u0006\u0010N\u001A\u0004\bO\u00104R\u0017\u0010\b\u001A\u00020\u00078\u0006\u00A2\u0006\f\n\u0004\b\b\u0010P\u001A\u0004\bQ\u0010RR\u001D\u0010\n\u001A\b\u0012\u0004\u0012\u00020\u00050\t8\u0006\u00A2\u0006\f\n\u0004\b\n\u0010S\u001A\u0004\bT\u0010UR\u001D\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\u00050\t8\u0006\u00A2\u0006\f\n\u0004\b\u000B\u0010S\u001A\u0004\bV\u0010UR\u0018\u0010W\u001A\u0004\u0018\u00010\u000E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010Y\u001A\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bY\u0010ZR\u001B\u0010`\u001A\u00020[8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\\\u0010]\u001A\u0004\b^\u0010_R\u0011\u0010b\u001A\u0002068F\u00A2\u0006\u0006\u001A\u0004\ba\u00108R\u0011\u0010d\u001A\u00020\u00058F\u00A2\u0006\u0006\u001A\u0004\bc\u00104R\u0011\u0010f\u001A\u00020\u00058F\u00A2\u0006\u0006\u001A\u0004\be\u00104R\u0014\u0010h\u001A\u00020\u00058BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\bg\u00104\u00A8\u0006j"}, d2 = {"Lcom/kakao/keditor/internal/KeditorAdapter;", "Lcom/kakao/keditor/internal/BaseAdapter;", "Lcom/kakao/keditor/KeditorItem;", "Landroidx/recyclerview/widget/z1;", "Lcom/kakao/keditor/widget/extention/ItemActionListener;", "", "editorId", "Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "itemSpecs", "Lkotlin/Function0;", "editorState", "focusedPosition", "<init>", "(ILcom/kakao/keditor/plugin/itemspec/ItemSpecs;LU7/a;LU7/a;)V", "Landroid/view/View;", "view", "Lkotlin/L;", "setHeaderView", "(Landroid/view/View;)V", "getHeaderView", "()Landroid/view/View;", "removeHeaderView", "()V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/z1;", "holder", "position", "onBindViewHolder", "(Landroidx/recyclerview/widget/z1;I)V", "getItemViewType", "(I)I", "onDragStart", "onDragEnd", "(I)V", "from", "to", "onItemMoved", "(II)V", "Lcom/kakao/keditor/util/eventbus/ViewRequest;", "request", "onViewRequest", "(Lcom/kakao/keditor/util/eventbus/ViewRequest;)V", "adjustItems$keditor_release", "adjustItems", "viewPosition", "itemIndexAt", "itemIndex", "viewPositionAt", "lastItemIndex", "()I", "getItemCount", "", "isEmpty", "()Z", "", "addItems", "insert", "(I[Lcom/kakao/keditor/KeditorItem;)I", "add", "delete", "item", "setItemWithSkipRendering", "(ILcom/kakao/keditor/KeditorItem;)V", "setItem", "resetAllItems", "needAdjust", "removeItem", "(IZ)V", "", "items", "notify", "replaceItem", "(ILjava/util/List;Z)V", "index", "([Lcom/kakao/keditor/KeditorItem;I)I", "I", "getEditorId", "Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "getItemSpecs", "()Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "LU7/a;", "getEditorState", "()LU7/a;", "getFocusedPosition", "headerView", "Landroid/view/View;", "savedFocusedItemOnDrag", "Lcom/kakao/keditor/KeditorItem;", "Landroid/os/Handler;", "handler$delegate", "Lkotlin/l;", "getHandler", "()Landroid/os/Handler;", "handler", "getHasHeaderView", "hasHeaderView", "getFirstItemViewPosition", "firstItemViewPosition", "getKeditorItemCount", "keditorItemCount", "getHeaderCount", "headerCount", "Companion", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class KeditorAdapter extends BaseAdapter implements ItemActionListener {
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/kakao/keditor/internal/KeditorAdapter$Companion;", "", "()V", "HEADER", "", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    public static final Companion Companion;
    public static final int HEADER;
    private final int editorId;
    private final a editorState;
    private final a focusedPosition;
    private final l handler$delegate;
    private View headerView;
    private final ItemSpecs itemSpecs;
    private KeditorItem savedFocusedItemOnDrag;

    static {
        KeditorAdapter.Companion = new Companion(null);
    }

    public KeditorAdapter(int v, ItemSpecs itemSpecs0, a a0, a a1) {
        A.checkNotNullParameter(itemSpecs0, "itemSpecs");
        A.checkNotNullParameter(a0, "editorState");
        A.checkNotNullParameter(a1, "focusedPosition");
        super();
        this.editorId = v;
        this.itemSpecs = itemSpecs0;
        this.editorState = a0;
        this.focusedPosition = a1;
        this.handler$delegate = n.lazy(com.kakao.keditor.internal.KeditorAdapter.handler.2.INSTANCE);

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/os/Handler;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.keditor.internal.KeditorAdapter.handler.2 extends Lambda implements a {
            public static final com.kakao.keditor.internal.KeditorAdapter.handler.2 INSTANCE;

            static {
                com.kakao.keditor.internal.KeditorAdapter.handler.2.INSTANCE = new com.kakao.keditor.internal.KeditorAdapter.handler.2();
            }

            public com.kakao.keditor.internal.KeditorAdapter.handler.2() {
                super(0);
            }

            public final Handler invoke() {
                return new Handler(Keditor.INSTANCE.getContext().getMainLooper());
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }

    }

    public int add(int v, KeditorItem[] arr_keditorItem) {
        A.checkNotNullParameter(arr_keditorItem, "addItems");
        int v1 = B.coerceAtMost(v, this.getItems().size());
        return v1 >= 0 ? this.addItems(arr_keditorItem, v1 + 1) : this.addItems(arr_keditorItem, this.getItems().size());
    }

    @Override  // com.kakao.keditor.internal.BaseAdapter
    public int add(int v, Object[] arr_object) {
        return this.add(v, ((KeditorItem[])arr_object));
    }

    private final int addItems(KeditorItem[] arr_keditorItem, int v) {
        if(arr_keditorItem.length == 1) {
            this.getItems().add(B.coerceIn(v, 0, this.getItems().size()), arr_keditorItem[0]);
            this.notifyItemInserted(this.viewPositionAt(v));
            return v;
        }
        if(arr_keditorItem.length > 1) {
            this.getItems().addAll(B.coerceIn(v, 0, this.getItems().size()), b0.toList(arr_keditorItem));
            this.notifyDataSetChanged();
            return v;
        }
        return B.coerceAtMost(0, this.getItems().size() - 1);
    }

    public final void adjustItems$keditor_release() {
        Boolean boolean1;
        Keditor keditor0 = Keditor.INSTANCE;
        Integer integer0 = this.editorId;
        Boolean boolean0 = Boolean.TRUE;
        Object object0 = null;
        if(KeditorStandardKt.getOr(keditor0.getLocalConfigs(), integer0, null) == null || !((Map)z.h(keditor0, integer0)).containsKey("automatic_paragraph_merge_enabled")) {
            Object object2 = keditor0.getConfig().get("automatic_paragraph_merge_enabled");
            if(object2 instanceof Boolean) {
                object0 = object2;
            }
        }
        else {
            Object object1 = ((Map)z.h(keditor0, integer0)).get("automatic_paragraph_merge_enabled");
            if(object1 instanceof Boolean) {
                object0 = object1;
            }
        }
        boolean1 = (Boolean)object0;
        if(boolean1 != null) {
            boolean0 = boolean1;
        }
        if(A.areEqual(boolean0, Boolean.FALSE)) {
            return;
        }
        int v = 0;
        while(v < h0.getLastIndex(this.getItems())) {
            KeditorItem keditorItem0 = (KeditorItem)this.get(v);
            KeditorItem keditorItem1 = (KeditorItem)this.get(v + 1);
            if(keditorItem0 instanceof ParagraphItem && keditorItem1 instanceof ParagraphItem && !((ParagraphItem)keditorItem0).isParagraphHeadType() && !((ParagraphItem)keditorItem1).isParagraphHeadType() && ((ParagraphItem)keditorItem0).getParagraphStyle() == ((ParagraphItem)keditorItem1).getParagraphStyle() && A.areEqual(((ParagraphItem)keditorItem0).getAlignment(), ((ParagraphItem)keditorItem1).getAlignment())) {
                ParagraphItemKt.merge(((ParagraphItem)keditorItem0), ((ParagraphItem)keditorItem1));
                this.delete(keditorItem1);
                this.notifyItemChanged(this.viewPositionAt(v));
            }
            else {
                ++v;
            }
        }
    }

    @Override  // com.kakao.keditor.internal.BaseAdapter
    public void delete(int v) {
        this.getItems().remove(v);
        this.notifyItemRemoved(this.viewPositionAt(v));
        if(this.getItems().isEmpty()) {
            AddKeditorItems viewRequest$AddKeditorItems0 = new AddKeditorItems(f0.listOf(com.kakao.keditor.plugin.itemspec.paragraph.ParagraphItem.Companion.newInstance$default(ParagraphItem.Companion, true, false, 2, null)), 0, false, false, 14, null);
            KeEvent.INSTANCE.postInScope(viewRequest$AddKeditorItems0);
        }
    }

    public final int getEditorId() {
        return this.editorId;
    }

    public final a getEditorState() {
        return this.editorState;
    }

    public final int getFirstItemViewPosition() {
        return this.getHeaderCount();
    }

    public final a getFocusedPosition() {
        return this.focusedPosition;
    }

    private final Handler getHandler() {
        return (Handler)this.handler$delegate.getValue();
    }

    public final boolean getHasHeaderView() {
        return this.headerView != null;
    }

    private final int getHeaderCount() {
        return this.headerView == null ? 0 : 1;
    }

    public final View getHeaderView() {
        return this.headerView;
    }

    @Override  // com.kakao.keditor.internal.BaseAdapter
    public int getItemCount() {
        return super.getItemCount() + this.getHeaderCount();
    }

    public final ItemSpecs getItemSpecs() {
        return this.itemSpecs;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemViewType(int v) {
        if(this.getHasHeaderView() && v == 0) {
            return 0;
        }
        String s = ((KeditorItem)this.getItems().get(this.itemIndexAt(v))).getType();
        return this.itemSpecs.indexByType(s) + this.getHeaderCount();
    }

    public final int getKeditorItemCount() {
        return this.getItems().size();
    }

    public final int insert(int v, KeditorItem[] arr_keditorItem) {
        A.checkNotNullParameter(arr_keditorItem, "addItems");
        int v1 = B.coerceAtMost(v, this.getItems().size());
        if(v1 < 0) {
            v1 = this.getItems().size();
        }
        return this.addItems(arr_keditorItem, v1);
    }

    public final boolean isEmpty() {
        return this.getItems().isEmpty();
    }

    public final int itemIndexAt(int v) {
        return Math.max(v - this.getHeaderCount(), -1);
    }

    public final int lastItemIndex() {
        return h0.getLastIndex(this.getItems());
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        A.checkNotNullParameter(z10, "holder");
        if(!this.getHasHeaderView() || this.getItemViewType(v) != 0) {
            int v1 = this.itemIndexAt(v);
            KeditorItem keditorItem0 = (KeditorItem)this.getItems().get(v1);
            String s = keditorItem0.getType();
            RootItemSpec rootItemSpec0 = this.itemSpecs.byType(s);
            A.checkNotNullExpressionValue(z10.itemView, "itemView");
            KeditorState keditorState0 = new KeditorState(((Number)this.editorState.invoke()).intValue(), this.getItemCount() - this.getHeaderCount(), ((Number)this.focusedPosition.invoke()).intValue());
            rootItemSpec0.onItemBound(z10.itemView, keditorItem0, v1, keditorState0);
            boolean z = IntStandardKt.containsFlag(((Number)this.editorState.invoke()).intValue(), 2);
            boolean z1 = IntStandardKt.containsFlag(((Number)this.editorState.invoke()).intValue(), 4);
            if(z) {
                A.checkNotNullExpressionValue(z10.itemView, "itemView");
                ViewStandardKt.disableWithChild(z10.itemView);
            }
            else if(z1) {
                A.checkNotNullExpressionValue(z10.itemView, "itemView");
                ViewStandardKt.disableFocusableWithChild(z10.itemView);
            }
            if(z || z1) {
                A.checkNotNullExpressionValue(z10.itemView, "itemView");
                ViewStandardKt.findAllKeditorEditText$default(z10.itemView, null, com.kakao.keditor.internal.KeditorAdapter.onBindViewHolder.1.1.INSTANCE, 1, null);
            }
        }

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/kakao/keditor/widget/KeditorEditText;", "it", "Lkotlin/L;", "invoke", "(Lcom/kakao/keditor/widget/KeditorEditText;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.keditor.internal.KeditorAdapter.onBindViewHolder.1.1 extends Lambda implements U7.l {
            public static final com.kakao.keditor.internal.KeditorAdapter.onBindViewHolder.1.1 INSTANCE;

            static {
                com.kakao.keditor.internal.KeditorAdapter.onBindViewHolder.1.1.INSTANCE = new com.kakao.keditor.internal.KeditorAdapter.onBindViewHolder.1.1();
            }

            public com.kakao.keditor.internal.KeditorAdapter.onBindViewHolder.1.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((KeditorEditText)object0));
                return L.INSTANCE;
            }

            public final void invoke(KeditorEditText keditorEditText0) {
                A.checkNotNullParameter(keditorEditText0, "it");
                keditorEditText0.enableClickableSpans();
            }
        }

    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        if(this.getHasHeaderView() && v == 0) {
            View view0 = this.headerView == null ? LayoutInflater.from(viewGroup0.getContext()).inflate(layout.ke_sample_header, viewGroup0, false) : this.headerView;
            A.checkNotNull(view0);
            return new HeaderViewHolder(view0);
        }
        int v1 = this.getHeaderCount();
        return new KeditorViewHolder(DefaultImpls.onViewCreated$default(this.itemSpecs.byIndex(v - v1), viewGroup0, null, 2, null));
    }

    @Override  // com.kakao.keditor.widget.extention.ItemActionListener
    public void onDragEnd(int v) {
        KeEvent keEvent0 = KeEvent.INSTANCE;
        keEvent0.postInScope(new RequestFocus(this.itemIndexAt(v), false, 2, null));
        int v1 = s0.indexOf(this.getItems(), this.savedFocusedItemOnDrag);
        if(v1 >= 0) {
            this.notifyItemChanged(this.viewPositionAt(v1));
        }
        this.savedFocusedItemOnDrag = null;
        keEvent0.postInScope(AdjustItem.INSTANCE);
    }

    @Override  // com.kakao.keditor.widget.extention.ItemActionListener
    public void onDragStart() {
        this.savedFocusedItemOnDrag = (KeditorItem)s0.getOrNull(this.getItems(), ((Number)this.focusedPosition.invoke()).intValue());
    }

    @Override  // com.kakao.keditor.widget.extention.ItemActionListener
    public void onItemMoved(int v, int v1) {
        if(this.getHasHeaderView() && this.getItemViewType(v1) == 0) {
            return;
        }
        if(v == v1) {
            return;
        }
        this.getItems().add(this.itemIndexAt(v1), ((KeditorItem)this.getItems().remove(this.itemIndexAt(v))));
        this.notifyItemMoved(v, v1);
    }

    public final void onViewRequest(ViewRequest viewRequest0) {
        A.checkNotNullParameter(viewRequest0, "request");
        if(viewRequest0 instanceof UpdateRepresentState && ((UpdateRepresentState)viewRequest0).isSet()) {
            Iterable iterable0 = this.getItems();
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            int v = 0;
            for(Object object0: iterable0) {
                if(v < 0) {
                    h0.throwIndexOverflow();
                }
                arrayList0.add(new Pair(v, ((KeditorItem)object0)));
                ++v;
            }
            ArrayList arrayList1 = new ArrayList();
            for(Object object1: arrayList0) {
                Object object2 = ((Pair)object1).getSecond();
                RepresentativeImageProvider representativeImageProvider0 = object2 instanceof RepresentativeImageProvider ? ((RepresentativeImageProvider)object2) : null;
                if((representativeImageProvider0 == null ? false : representativeImageProvider0.containsRepresentativeImage())) {
                    arrayList1.add(object1);
                }
            }
            for(Object object3: arrayList1) {
                int v1 = ((Number)((Pair)object3).getFirst()).intValue();
                if(v1 != ((UpdateRepresentState)viewRequest0).getPosition()) {
                    UpdateRepresentState viewRequest$UpdateRepresentState0 = new UpdateRepresentState(v1, false, null, 4, null);
                    KeEvent.INSTANCE.postInScope(viewRequest$UpdateRepresentState0);
                }
            }
        }
    }

    public final void removeHeaderView() {
        this.headerView = null;
    }

    public final void removeItem(int v, boolean z) {
        if(!this.isValidIndex(v)) {
            return;
        }
        this.delete(v);
        if(z) {
            this.adjustItems$keditor_release();
        }
    }

    public static void removeItem$default(KeditorAdapter keditorAdapter0, int v, boolean z, int v1, Object object0) {
        if((v1 & 2) != 0) {
            z = true;
        }
        keditorAdapter0.removeItem(v, z);
    }

    public final void replaceItem(int v, List list0, boolean z) {
        A.checkNotNullParameter(list0, "items");
        if(this.isValidIndex(v)) {
            if(z) {
                if(list0.size() == 1) {
                    this.setItem(v, ((KeditorItem)list0.get(0)));
                }
                else {
                    this.getItems().remove(v);
                    this.getItems().addAll(v, list0);
                    this.notifyDataSetChanged();
                }
                this.adjustItems$keditor_release();
                return;
            }
            if(list0.size() == 1) {
                this.setItemWithSkipRendering(v, ((KeditorItem)list0.get(0)));
                return;
            }
            this.getItems().remove(v);
            this.getItems().addAll(v, list0);
        }
    }

    public final void resetAllItems() {
        this.setItems(f0.listOf(com.kakao.keditor.plugin.itemspec.paragraph.ParagraphItem.Companion.newInstance$default(ParagraphItem.Companion, true, false, 2, null)));
    }

    public final void setHeaderView(View view0) {
        A.checkNotNullParameter(view0, "view");
        this.headerView = view0;
    }

    public void setItem(int v, KeditorItem keditorItem0) {
        A.checkNotNullParameter(keditorItem0, "item");
        this.getItems().set(v, keditorItem0);
        this.notifyItemChanged(this.viewPositionAt(v));
    }

    @Override  // com.kakao.keditor.internal.BaseAdapter
    public void setItem(int v, Object object0) {
        this.setItem(v, ((KeditorItem)object0));
    }

    public final void setItemWithSkipRendering(int v, KeditorItem keditorItem0) {
        A.checkNotNullParameter(keditorItem0, "item");
        this.getItems().set(v, keditorItem0);
    }

    public final int viewPositionAt(int v) {
        return v + this.getHeaderCount();
    }
}

