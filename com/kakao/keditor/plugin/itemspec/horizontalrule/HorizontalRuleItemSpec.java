package com.kakao.keditor.plugin.itemspec.horizontalrule;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.W;
import androidx.databinding.i;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.KeditorState;
import com.kakao.keditor.cdm.CDM.Item;
import com.kakao.keditor.plugin.KeditorItemType;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.attrs.Alignment.Center;
import com.kakao.keditor.plugin.attrs.Alignment;
import com.kakao.keditor.plugin.attrs.AlignmentType.Others;
import com.kakao.keditor.plugin.databinding.KeItemHorizontalRuleBinding;
import com.kakao.keditor.plugin.databinding.KeToolbarHorizontalRuleMenuBinding;
import com.kakao.keditor.plugin.itemspec.ItemValidator.DefaultImpls;
import com.kakao.keditor.plugin.itemspec.RootItemSpec;
import com.kakao.keditor.util.eventbus.KeEvent;
import com.kakao.keditor.util.eventbus.ViewRequest.RefreshPosition;
import com.kakao.keditor.util.eventbus.ViewRequest.RemoveFocusItem;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.collections.T0;
import kotlin.jvm.internal.A;
import kotlin.t;

@KeditorItemType(type = "horizontalRule")
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000E\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00A2\u0006\u0004\b\u0003\u0010\u0004J\u000F\u0010\u0006\u001A\u00020\u0005H\u0016\u00A2\u0006\u0004\b\u0006\u0010\u0007J3\u0010\u0010\u001A\u00020\u00022\u0006\u0010\t\u001A\u00020\b2\u0006\u0010\u000B\u001A\u00020\n2\u0012\u0010\u000F\u001A\u000E\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000E0\fH\u0014\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001A\u00020\n2\u0006\u0010\u000B\u001A\u00020\u0002H\u0014\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u001F\u0010\u0019\u001A\u00020\u00182\u0006\u0010\u0015\u001A\u00020\u00142\u0006\u0010\u0017\u001A\u00020\u0016H\u0016\u00A2\u0006\u0004\b\u0019\u0010\u001AJ/\u0010!\u001A\u00020 2\u0006\u0010\u001B\u001A\u00020\u00182\u0006\u0010\u000B\u001A\u00020\u00052\u0006\u0010\u001D\u001A\u00020\u001C2\u0006\u0010\u001F\u001A\u00020\u001EH\u0016\u00A2\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001A\u00020 2\u0006\u0010\t\u001A\u00020\bH\u0016\u00A2\u0006\u0004\b#\u0010$J#\u0010%\u001A\u00020 2\b\u0010\u000B\u001A\u0004\u0018\u00010\u00052\b\u0010\u001B\u001A\u0004\u0018\u00010\u0018H\u0016\u00A2\u0006\u0004\b%\u0010&J\u000F\u0010(\u001A\u00020\'H\u0016\u00A2\u0006\u0004\b(\u0010)R\"\u0010*\u001A\u00020\u001C8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b*\u0010+\u001A\u0004\b,\u0010-\"\u0004\b.\u0010/R,\u00102\u001A\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r01008\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b2\u00103\u001A\u0004\b4\u00105R\"\u00106\u001A\u00020\u001C8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b6\u0010+\u001A\u0004\b7\u0010-\"\u0004\b8\u0010/R\"\u00109\u001A\u00020\u001C8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b9\u0010+\u001A\u0004\b:\u0010-\"\u0004\b;\u0010/R\"\u0010<\u001A\u00020\u00188\u0016@\u0016X\u0096.\u00A2\u0006\u0012\n\u0004\b<\u0010=\u001A\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010C\u001A\u00020B8\u0006@\u0006X\u0086.\u00A2\u0006\u0012\n\u0004\bC\u0010D\u001A\u0004\bE\u0010F\"\u0004\bG\u0010H\u00A8\u0006I"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/horizontalrule/HorizontalRuleItemSpec;", "Lcom/kakao/keditor/plugin/itemspec/RootItemSpec;", "Lcom/kakao/keditor/plugin/itemspec/horizontalrule/HorizontalRuleItem;", "<init>", "()V", "Lcom/kakao/keditor/KeditorItem;", "createKeditorItem", "()Lcom/kakao/keditor/KeditorItem;", "Landroid/content/Context;", "context", "Lcom/kakao/keditor/cdm/CDM$Item;", "item", "", "", "", "attr", "toKeditorItem", "(Landroid/content/Context;Lcom/kakao/keditor/cdm/CDM$Item;Ljava/util/Map;)Lcom/kakao/keditor/plugin/itemspec/horizontalrule/HorizontalRuleItem;", "toCdmItem", "(Lcom/kakao/keditor/plugin/itemspec/horizontalrule/HorizontalRuleItem;)Lcom/kakao/keditor/cdm/CDM$Item;", "Landroid/view/ViewGroup;", "parent", "Landroid/view/LayoutInflater;", "layoutInflater", "Landroid/view/View;", "onViewCreated", "(Landroid/view/ViewGroup;Landroid/view/LayoutInflater;)Landroid/view/View;", "view", "", "position", "Lcom/kakao/keditor/KeditorState;", "editorState", "Lkotlin/L;", "onItemBound", "(Landroid/view/View;Lcom/kakao/keditor/KeditorItem;ILcom/kakao/keditor/KeditorState;)V", "createContextMenu", "(Landroid/content/Context;)V", "bind", "(Lcom/kakao/keditor/KeditorItem;Landroid/view/View;)V", "Landroidx/databinding/W;", "getContextMenuBinding", "()Landroidx/databinding/W;", "editorId", "I", "getEditorId", "()I", "setEditorId", "(I)V", "", "", "knownEnumValues", "Ljava/util/Map;", "getKnownEnumValues", "()Ljava/util/Map;", "layout", "getLayout", "setLayout", "contextMenulayout", "getContextMenulayout", "setContextMenulayout", "contextMenuLayoutView", "Landroid/view/View;", "getContextMenuLayoutView", "()Landroid/view/View;", "setContextMenuLayoutView", "(Landroid/view/View;)V", "Lcom/kakao/keditor/plugin/databinding/KeToolbarHorizontalRuleMenuBinding;", "menuBinding", "Lcom/kakao/keditor/plugin/databinding/KeToolbarHorizontalRuleMenuBinding;", "getMenuBinding", "()Lcom/kakao/keditor/plugin/databinding/KeToolbarHorizontalRuleMenuBinding;", "setMenuBinding", "(Lcom/kakao/keditor/plugin/databinding/KeToolbarHorizontalRuleMenuBinding;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class HorizontalRuleItemSpec extends RootItemSpec {
    public View contextMenuLayoutView;
    private int contextMenulayout;
    private int editorId;
    private final Map knownEnumValues;
    private int layout;
    public KeToolbarHorizontalRuleMenuBinding menuBinding;

    public HorizontalRuleItemSpec() {
        super();
        this.knownEnumValues = G0.mapOf(new Pair[]{t.to("style", T0.setOf(new String[]{"style1", "style2", "style3", "style4", "style5", "style6", "style7", "style8"})), t.to("align", Alignment.Companion.typeSet())});
        this.layout = layout.ke_item_horizontal_rule;
        this.contextMenulayout = layout.ke_toolbar_horizontal_rule_menu;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ContextMenuHandler
    public void bind(KeditorItem keditorItem0, View view0) {
        KeToolbarHorizontalRuleMenuBinding keToolbarHorizontalRuleMenuBinding0 = this.getMenuBinding();
        A.checkNotNull(keditorItem0, "null cannot be cast to non-null type com.kakao.keditor.plugin.itemspec.horizontalrule.HorizontalRuleItem");
        keToolbarHorizontalRuleMenuBinding0.setHorizontalRule(((HorizontalRuleItem)keditorItem0));
        this.getMenuBinding().setListener(new HorizontalRuleMenuClickListener() {
            {
                HorizontalRuleItemSpec.this = horizontalRuleItemSpec0;
                super();
            }

            @Override  // com.kakao.keditor.plugin.itemspec.horizontalrule.HorizontalRuleMenuClickListener
            public void removeItem() {
                KeEvent.INSTANCE.postInScope(RemoveFocusItem.INSTANCE);
                Keditor.clickEvent$default(Keditor.INSTANCE, "horizontalrule-toolbar", "remove", null, 4, null);
            }

            @Override  // com.kakao.keditor.plugin.itemspec.horizontalrule.HorizontalRuleMenuClickListener
            public void setStyle(HorizontalRuleItem horizontalRuleItem0, String s) {
                A.checkNotNullParameter(horizontalRuleItem0, "item");
                A.checkNotNullParameter(s, "style");
                horizontalRuleItem0.setStyle(s);
                HorizontalRuleItemSpec.this.getMenuBinding().setHorizontalRule(horizontalRuleItem0);
                RefreshPosition viewRequest$RefreshPosition0 = new RefreshPosition(0, 1, null);
                KeEvent.INSTANCE.postInScope(viewRequest$RefreshPosition0);
                Keditor.clickEvent$default(Keditor.INSTANCE, "horizontalrule-toolbar", s, null, 4, null);
            }
        });
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ContextMenuHandler
    public void createContextMenu(Context context0) {
        A.checkNotNullParameter(context0, "context");
        W w0 = i.inflate(LayoutInflater.from(context0), this.getContextMenulayout(), null, false);
        A.checkNotNullExpressionValue(w0, "inflate(...)");
        this.setMenuBinding(((KeToolbarHorizontalRuleMenuBinding)w0));
        View view0 = this.getMenuBinding().getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        this.setContextMenuLayoutView(view0);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public KeditorItem createKeditorItem() {
        return new HorizontalRuleItem();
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

    @Override  // com.kakao.keditor.plugin.itemspec.ItemSpec
    public Map getKnownEnumValues() {
        return this.knownEnumValues;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.RootItemSpec
    public int getLayout() {
        return this.layout;
    }

    public final KeToolbarHorizontalRuleMenuBinding getMenuBinding() {
        KeToolbarHorizontalRuleMenuBinding keToolbarHorizontalRuleMenuBinding0 = this.menuBinding;
        if(keToolbarHorizontalRuleMenuBinding0 != null) {
            return keToolbarHorizontalRuleMenuBinding0;
        }
        A.throwUninitializedPropertyAccessException("menuBinding");
        return null;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ItemViewHandler
    public void onItemBound(View view0, KeditorItem keditorItem0, int v, KeditorState keditorState0) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(keditorItem0, "item");
        A.checkNotNullParameter(keditorState0, "editorState");
        KeItemHorizontalRuleBinding keItemHorizontalRuleBinding0 = (KeItemHorizontalRuleBinding)i.bind(view0);
        if(keItemHorizontalRuleBinding0 == null) {
            keItemHorizontalRuleBinding0 = null;
        }
        else {
            keItemHorizontalRuleBinding0.setHorizontalRule(((HorizontalRuleItem)keditorItem0));
        }
        if(keItemHorizontalRuleBinding0 != null) {
            keItemHorizontalRuleBinding0.setHasFocus(v == keditorState0.getFocusedItemPosition());
        }
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ItemViewHandler
    public View onViewCreated(ViewGroup viewGroup0, LayoutInflater layoutInflater0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(layoutInflater0, "layoutInflater");
        View view0 = ((KeItemHorizontalRuleBinding)i.inflate(layoutInflater0, this.getLayout(), viewGroup0, false)).getRoot();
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

    public final void setMenuBinding(KeToolbarHorizontalRuleMenuBinding keToolbarHorizontalRuleMenuBinding0) {
        A.checkNotNullParameter(keToolbarHorizontalRuleMenuBinding0, "<set-?>");
        this.menuBinding = keToolbarHorizontalRuleMenuBinding0;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public Item toCdmItem(KeditorItem keditorItem0) {
        return this.toCdmItem(((HorizontalRuleItem)keditorItem0));
    }

    public Item toCdmItem(HorizontalRuleItem horizontalRuleItem0) {
        A.checkNotNullParameter(horizontalRuleItem0, "item");
        String s = horizontalRuleItem0.getType();
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        linkedHashMap0.put("style", horizontalRuleItem0.getValueOrBypass("style", horizontalRuleItem0.getStyle()));
        linkedHashMap0.put("align", horizontalRuleItem0.getValueOrBypass("align", Center.INSTANCE.toCdmValue(Others.INSTANCE)));
        return new Item(s, linkedHashMap0, null, 4, null);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public KeditorItem toKeditorItem(Context context0, Item cDM$Item0, Map map0) {
        return this.toKeditorItem(context0, cDM$Item0, map0);
    }

    public HorizontalRuleItem toKeditorItem(Context context0, Item cDM$Item0, Map map0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(cDM$Item0, "item");
        A.checkNotNullParameter(map0, "attr");
        HorizontalRuleItem horizontalRuleItem0 = new HorizontalRuleItem();
        horizontalRuleItem0.setStyle(this.popValueOrDefault(map0, "style", "style1", true));
        String s = DefaultImpls.popValueOrDefault$default(this, map0, "align", Alignment.Companion.defaultCDM(Others.INSTANCE), false, 8, null);
        horizontalRuleItem0.setAlignment(Alignment.Companion.byNameText(s, Others.INSTANCE));
        return horizontalRuleItem0;
    }
}

