package com.kakao.keditor.plugin.itemspec.unsupport;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.W;
import androidx.databinding.i;
import androidx.recyclerview.widget.a1;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.KeditorState;
import com.kakao.keditor.R.layout;
import com.kakao.keditor.cdm.CDM.Item;
import com.kakao.keditor.databinding.KeItemUnsupportedBinding;
import com.kakao.keditor.databinding.KeToolbarSimpleDeletionMenuBinding;
import com.kakao.keditor.exception.NotMatchedModelException;
import com.kakao.keditor.plugin.HasItemDecoration;
import com.kakao.keditor.plugin.KeditorItemType;
import com.kakao.keditor.plugin.itemspec.RootItemSpec;
import com.kakao.keditor.plugin.itemspec.menulistener.SimpleDeleteMenuClickListener;
import com.kakao.keditor.util.eventbus.KeEvent;
import com.kakao.keditor.util.eventbus.ViewRequest.RemoveItem;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@KeditorItemType(type = "unsupported")
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000E\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007\u00A2\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001A\u00020\b2\u0006\u0010\u0007\u001A\u00020\u0006H\u0016\u00A2\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001A\u0004\u0018\u00010\u000BH\u0016\u00A2\u0006\u0004\b\f\u0010\rJ3\u0010\u0014\u001A\u00020\u00022\u0006\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\u0007\u001A\u00020\u00062\u0012\u0010\u0013\u001A\u000E\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010H\u0014\u00A2\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001A\u00020\u00062\u0006\u0010\u0007\u001A\u00020\u0002H\u0014\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u000F\u0010\u0019\u001A\u00020\u0018H\u0016\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u001F\u0010 \u001A\u00020\u001F2\u0006\u0010\u001C\u001A\u00020\u001B2\u0006\u0010\u001E\u001A\u00020\u001DH\u0016\u00A2\u0006\u0004\b \u0010!J/\u0010(\u001A\u00020\'2\u0006\u0010\"\u001A\u00020\u001F2\u0006\u0010\u0007\u001A\u00020\u000B2\u0006\u0010$\u001A\u00020#2\u0006\u0010&\u001A\u00020%H\u0016\u00A2\u0006\u0004\b(\u0010)J\u0017\u0010*\u001A\u00020\'2\u0006\u0010\u000F\u001A\u00020\u000EH\u0016\u00A2\u0006\u0004\b*\u0010+J#\u0010,\u001A\u00020\'2\b\u0010\u0007\u001A\u0004\u0018\u00010\u000B2\b\u0010\"\u001A\u0004\u0018\u00010\u001FH\u0016\u00A2\u0006\u0004\b,\u0010-J\u000F\u0010/\u001A\u00020.H\u0016\u00A2\u0006\u0004\b/\u00100R\"\u00101\u001A\u00020#8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b1\u00102\u001A\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00107\u001A\u00020#8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b7\u00102\u001A\u0004\b8\u00104\"\u0004\b9\u00106R\"\u0010:\u001A\u00020#8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b:\u00102\u001A\u0004\b;\u00104\"\u0004\b<\u00106R\"\u0010=\u001A\u00020\u001F8\u0016@\u0016X\u0096.\u00A2\u0006\u0012\n\u0004\b=\u0010>\u001A\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010D\u001A\u00020C8\u0006@\u0006X\u0086.\u00A2\u0006\u0012\n\u0004\bD\u0010E\u001A\u0004\bF\u0010G\"\u0004\bH\u0010I\u00A8\u0006J"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/unsupport/UnsupportItemSpec;", "Lcom/kakao/keditor/plugin/itemspec/RootItemSpec;", "Lcom/kakao/keditor/plugin/itemspec/unsupport/UnSupportedItem;", "Lcom/kakao/keditor/plugin/HasItemDecoration;", "<init>", "()V", "Lcom/kakao/keditor/cdm/CDM$Item;", "item", "", "isSupport", "(Lcom/kakao/keditor/cdm/CDM$Item;)Z", "Lcom/kakao/keditor/KeditorItem;", "createKeditorItem", "()Lcom/kakao/keditor/KeditorItem;", "Landroid/content/Context;", "context", "", "", "", "attr", "toKeditorItem", "(Landroid/content/Context;Lcom/kakao/keditor/cdm/CDM$Item;Ljava/util/Map;)Lcom/kakao/keditor/plugin/itemspec/unsupport/UnSupportedItem;", "toCdmItem", "(Lcom/kakao/keditor/plugin/itemspec/unsupport/UnSupportedItem;)Lcom/kakao/keditor/cdm/CDM$Item;", "Landroidx/recyclerview/widget/a1;", "itemDecoration", "()Landroidx/recyclerview/widget/a1;", "Landroid/view/ViewGroup;", "parent", "Landroid/view/LayoutInflater;", "layoutInflater", "Landroid/view/View;", "onViewCreated", "(Landroid/view/ViewGroup;Landroid/view/LayoutInflater;)Landroid/view/View;", "view", "", "position", "Lcom/kakao/keditor/KeditorState;", "editorState", "Lkotlin/L;", "onItemBound", "(Landroid/view/View;Lcom/kakao/keditor/KeditorItem;ILcom/kakao/keditor/KeditorState;)V", "createContextMenu", "(Landroid/content/Context;)V", "bind", "(Lcom/kakao/keditor/KeditorItem;Landroid/view/View;)V", "Landroidx/databinding/W;", "getContextMenuBinding", "()Landroidx/databinding/W;", "editorId", "I", "getEditorId", "()I", "setEditorId", "(I)V", "layout", "getLayout", "setLayout", "contextMenulayout", "getContextMenulayout", "setContextMenulayout", "contextMenuLayoutView", "Landroid/view/View;", "getContextMenuLayoutView", "()Landroid/view/View;", "setContextMenuLayoutView", "(Landroid/view/View;)V", "Lcom/kakao/keditor/databinding/KeToolbarSimpleDeletionMenuBinding;", "menuBinding", "Lcom/kakao/keditor/databinding/KeToolbarSimpleDeletionMenuBinding;", "getMenuBinding", "()Lcom/kakao/keditor/databinding/KeToolbarSimpleDeletionMenuBinding;", "setMenuBinding", "(Lcom/kakao/keditor/databinding/KeToolbarSimpleDeletionMenuBinding;)V", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class UnsupportItemSpec extends RootItemSpec implements HasItemDecoration {
    public View contextMenuLayoutView;
    private int contextMenulayout;
    private int editorId;
    private int layout;
    public KeToolbarSimpleDeletionMenuBinding menuBinding;

    public UnsupportItemSpec() {
        super();
        this.layout = layout.ke_item_unsupported;
        this.contextMenulayout = layout.ke_toolbar_simple_deletion_menu;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ContextMenuHandler
    public void bind(KeditorItem keditorItem0, View view0) {
        this.getMenuBinding().setDeleteListener(new SimpleDeleteMenuClickListener(keditorItem0) {
            final KeditorItem $item;

            {
                UnsupportItemSpec.this = unsupportItemSpec0;
                this.$item = keditorItem0;
                super();
            }

            @Override  // com.kakao.keditor.plugin.itemspec.menulistener.SimpleDeleteMenuClickListener
            public void onRemoveMenuClicked() {
                A.checkNotNull(this.$item);
                RemoveItem viewRequest$RemoveItem0 = new RemoveItem(UnsupportItemSpec.this.indexOf(this.$item), false, 2, null);
                KeEvent.INSTANCE.postInScope(viewRequest$RemoveItem0);
            }
        });
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ContextMenuHandler
    public void createContextMenu(Context context0) {
        A.checkNotNullParameter(context0, "context");
        W w0 = i.inflate(LayoutInflater.from(context0), this.getContextMenulayout(), null, false);
        A.checkNotNullExpressionValue(w0, "inflate(...)");
        this.setMenuBinding(((KeToolbarSimpleDeletionMenuBinding)w0));
        View view0 = this.getMenuBinding().getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        this.setContextMenuLayoutView(view0);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public KeditorItem createKeditorItem() {
        return null;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ContextMenuHandler
    public W getContextMenuBinding() {
        return this.getMenuBinding();
    }

    @Override  // com.kakao.keditor.plugin.itemspec.RootItemSpec
    public View getContextMenuLayoutView() {
        View view0 = this.contextMenuLayoutView;
        if(view0 != null) {
            return view0;
        }
        A.throwUninitializedPropertyAccessException("contextMenuLayoutView");
        return null;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.RootItemSpec
    public int getContextMenulayout() {
        return this.contextMenulayout;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public int getEditorId() {
        return this.editorId;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.RootItemSpec
    public int getLayout() {
        return this.layout;
    }

    public final KeToolbarSimpleDeletionMenuBinding getMenuBinding() {
        KeToolbarSimpleDeletionMenuBinding keToolbarSimpleDeletionMenuBinding0 = this.menuBinding;
        if(keToolbarSimpleDeletionMenuBinding0 != null) {
            return keToolbarSimpleDeletionMenuBinding0;
        }
        A.throwUninitializedPropertyAccessException("menuBinding");
        return null;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ItemSpec
    public boolean isSupport(Item cDM$Item0) {
        A.checkNotNullParameter(cDM$Item0, "item");
        return true;
    }

    @Override  // com.kakao.keditor.plugin.HasItemDecoration
    public a1 itemDecoration() {
        return UnSupportedItemDecorationPolicy.INSTANCE;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ItemViewHandler
    public void onItemBound(View view0, KeditorItem keditorItem0, int v, KeditorState keditorState0) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(keditorItem0, "item");
        A.checkNotNullParameter(keditorState0, "editorState");
        KeItemUnsupportedBinding keItemUnsupportedBinding0 = (KeItemUnsupportedBinding)i.bind(view0);
        if(keItemUnsupportedBinding0 != null) {
            UnSupportedItem unSupportedItem0 = keditorItem0 instanceof UnSupportedItem ? ((UnSupportedItem)keditorItem0) : null;
            boolean z = true;
            if(unSupportedItem0 == null) {
                unSupportedItem0 = new UnSupportedItem(null, 1, null);
            }
            keItemUnsupportedBinding0.setUnSupportedItem(unSupportedItem0);
            if(v != keditorState0.getFocusedItemPosition()) {
                z = false;
            }
            keItemUnsupportedBinding0.setHasFocus(z);
        }
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ItemViewHandler
    public View onViewCreated(ViewGroup viewGroup0, LayoutInflater layoutInflater0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(layoutInflater0, "layoutInflater");
        View view0 = ((KeItemUnsupportedBinding)i.inflate(layoutInflater0, this.getLayout(), viewGroup0, false)).getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.RootItemSpec
    public void setContextMenuLayoutView(View view0) {
        A.checkNotNullParameter(view0, "<set-?>");
        this.contextMenuLayoutView = view0;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.RootItemSpec
    public void setContextMenulayout(int v) {
        this.contextMenulayout = v;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public void setEditorId(int v) {
        this.editorId = v;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.RootItemSpec
    public void setLayout(int v) {
        this.layout = v;
    }

    public final void setMenuBinding(KeToolbarSimpleDeletionMenuBinding keToolbarSimpleDeletionMenuBinding0) {
        A.checkNotNullParameter(keToolbarSimpleDeletionMenuBinding0, "<set-?>");
        this.menuBinding = keToolbarSimpleDeletionMenuBinding0;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public Item toCdmItem(KeditorItem keditorItem0) {
        return this.toCdmItem(((UnSupportedItem)keditorItem0));
    }

    public Item toCdmItem(UnSupportedItem unSupportedItem0) {
        A.checkNotNullParameter(unSupportedItem0, "item");
        Item cDM$Item0 = unSupportedItem0.getItem();
        if(cDM$Item0 == null) {
            throw new NotMatchedModelException();
        }
        return cDM$Item0;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public KeditorItem toKeditorItem(Context context0, Item cDM$Item0, Map map0) {
        return this.toKeditorItem(context0, cDM$Item0, map0);
    }

    public UnSupportedItem toKeditorItem(Context context0, Item cDM$Item0, Map map0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(cDM$Item0, "item");
        A.checkNotNullParameter(map0, "attr");
        return new UnSupportedItem(cDM$Item0);
    }
}

