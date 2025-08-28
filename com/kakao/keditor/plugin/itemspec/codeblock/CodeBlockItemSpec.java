package com.kakao.keditor.plugin.itemspec.codeblock;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.W;
import androidx.databinding.i;
import androidx.recyclerview.widget.a1;
import com.google.common.base.z;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.KeditorState;
import com.kakao.keditor.cdm.CDM.Item;
import com.kakao.keditor.plugin.HasItemDecoration;
import com.kakao.keditor.plugin.KeditorItemType;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.databinding.KeItemCodeBlockBinding;
import com.kakao.keditor.plugin.databinding.KeToolbarCodeBlockMenuBinding;
import com.kakao.keditor.plugin.itemspec.ItemValidatorKt;
import com.kakao.keditor.plugin.itemspec.RootItemSpec;
import com.kakao.keditor.plugin.itemspec.menulistener.CodeMenuClickListener;
import com.kakao.keditor.standard.KeditorStandardKt;
import com.kakao.keditor.util.eventbus.KeEvent;
import com.kakao.keditor.util.eventbus.PluginSpecRequest.EditKeditorItem;
import com.kakao.keditor.util.eventbus.ViewRequest.RemoveItem;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.t;

@KeditorItemType(type = "codeblock")
@Metadata(d1 = {"\u0000\u008C\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000E\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007\u00A2\u0006\u0004\b\u0004\u0010\u0005J\u000F\u0010\u0007\u001A\u00020\u0006H\u0016\u00A2\u0006\u0004\b\u0007\u0010\bJ3\u0010\u0011\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\t2\u0006\u0010\f\u001A\u00020\u000B2\u0012\u0010\u0010\u001A\u000E\u0012\u0004\u0012\u00020\u000E\u0012\u0004\u0012\u00020\u000F0\rH\u0014\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001A\u00020\u000B2\u0006\u0010\f\u001A\u00020\u0002H\u0014\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u000F\u0010\u0016\u001A\u00020\u0015H\u0016\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u001F\u0010\u001D\u001A\u00020\u001C2\u0006\u0010\u0019\u001A\u00020\u00182\u0006\u0010\u001B\u001A\u00020\u001AH\u0016\u00A2\u0006\u0004\b\u001D\u0010\u001EJ/\u0010%\u001A\u00020$2\u0006\u0010\u001F\u001A\u00020\u001C2\u0006\u0010\f\u001A\u00020\u00062\u0006\u0010!\u001A\u00020 2\u0006\u0010#\u001A\u00020\"H\u0016\u00A2\u0006\u0004\b%\u0010&J\u0017\u0010\'\u001A\u00020$2\u0006\u0010\n\u001A\u00020\tH\u0016\u00A2\u0006\u0004\b\'\u0010(J#\u0010)\u001A\u00020$2\b\u0010\f\u001A\u0004\u0018\u00010\u00062\b\u0010\u001F\u001A\u0004\u0018\u00010\u001CH\u0016\u00A2\u0006\u0004\b)\u0010*J\u000F\u0010,\u001A\u00020+H\u0016\u00A2\u0006\u0004\b,\u0010-R\"\u0010.\u001A\u00020 8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b.\u0010/\u001A\u0004\b0\u00101\"\u0004\b2\u00103R(\u00105\u001A\b\u0012\u0004\u0012\u00020\u000E048\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b5\u00106\u001A\u0004\b7\u00108\"\u0004\b9\u0010:R,\u0010=\u001A\u0014\u0012\u0004\u0012\u00020\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000E0<0;8\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b=\u0010>\u001A\u0004\b?\u0010@R\"\u0010A\u001A\u00020 8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bA\u0010/\u001A\u0004\bB\u00101\"\u0004\bC\u00103R\"\u0010D\u001A\u00020 8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bD\u0010/\u001A\u0004\bE\u00101\"\u0004\bF\u00103R\"\u0010G\u001A\u00020\u001C8\u0016@\u0016X\u0096.\u00A2\u0006\u0012\n\u0004\bG\u0010H\u001A\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010N\u001A\u00020M8\u0006@\u0006X\u0086.\u00A2\u0006\u0012\n\u0004\bN\u0010O\u001A\u0004\bP\u0010Q\"\u0004\bR\u0010S\u00A8\u0006T"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/codeblock/CodeBlockItemSpec;", "Lcom/kakao/keditor/plugin/itemspec/RootItemSpec;", "Lcom/kakao/keditor/plugin/itemspec/codeblock/CodeBlockItem;", "Lcom/kakao/keditor/plugin/HasItemDecoration;", "<init>", "()V", "Lcom/kakao/keditor/KeditorItem;", "createKeditorItem", "()Lcom/kakao/keditor/KeditorItem;", "Landroid/content/Context;", "context", "Lcom/kakao/keditor/cdm/CDM$Item;", "item", "", "", "", "attr", "toKeditorItem", "(Landroid/content/Context;Lcom/kakao/keditor/cdm/CDM$Item;Ljava/util/Map;)Lcom/kakao/keditor/plugin/itemspec/codeblock/CodeBlockItem;", "toCdmItem", "(Lcom/kakao/keditor/plugin/itemspec/codeblock/CodeBlockItem;)Lcom/kakao/keditor/cdm/CDM$Item;", "Landroidx/recyclerview/widget/a1;", "itemDecoration", "()Landroidx/recyclerview/widget/a1;", "Landroid/view/ViewGroup;", "parent", "Landroid/view/LayoutInflater;", "layoutInflater", "Landroid/view/View;", "onViewCreated", "(Landroid/view/ViewGroup;Landroid/view/LayoutInflater;)Landroid/view/View;", "view", "", "position", "Lcom/kakao/keditor/KeditorState;", "editorState", "Lkotlin/L;", "onItemBound", "(Landroid/view/View;Lcom/kakao/keditor/KeditorItem;ILcom/kakao/keditor/KeditorState;)V", "createContextMenu", "(Landroid/content/Context;)V", "bind", "(Lcom/kakao/keditor/KeditorItem;Landroid/view/View;)V", "Landroidx/databinding/W;", "getContextMenuBinding", "()Landroidx/databinding/W;", "editorId", "I", "getEditorId", "()I", "setEditorId", "(I)V", "Ljava/util/ArrayList;", "supportedLanguages", "Ljava/util/ArrayList;", "getSupportedLanguages", "()Ljava/util/ArrayList;", "setSupportedLanguages", "(Ljava/util/ArrayList;)V", "", "", "knownEnumValues", "Ljava/util/Map;", "getKnownEnumValues", "()Ljava/util/Map;", "layout", "getLayout", "setLayout", "contextMenulayout", "getContextMenulayout", "setContextMenulayout", "contextMenuLayoutView", "Landroid/view/View;", "getContextMenuLayoutView", "()Landroid/view/View;", "setContextMenuLayoutView", "(Landroid/view/View;)V", "Lcom/kakao/keditor/plugin/databinding/KeToolbarCodeBlockMenuBinding;", "menuBinding", "Lcom/kakao/keditor/plugin/databinding/KeToolbarCodeBlockMenuBinding;", "getMenuBinding", "()Lcom/kakao/keditor/plugin/databinding/KeToolbarCodeBlockMenuBinding;", "setMenuBinding", "(Lcom/kakao/keditor/plugin/databinding/KeToolbarCodeBlockMenuBinding;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class CodeBlockItemSpec extends RootItemSpec implements HasItemDecoration {
    public View contextMenuLayoutView;
    private int contextMenulayout;
    private int editorId;
    private final Map knownEnumValues;
    private int layout;
    public KeToolbarCodeBlockMenuBinding menuBinding;
    private ArrayList supportedLanguages;

    public CodeBlockItemSpec() {
        super();
        ArrayList arrayList1;
        Keditor keditor0 = Keditor.INSTANCE;
        Integer integer0 = this.getEditorId();
        ArrayList arrayList0 = null;
        if(KeditorStandardKt.getOr(keditor0.getLocalConfigs(), integer0, null) == null || !((Map)z.h(keditor0, integer0)).containsKey("code_block_languages")) {
            Object object1 = keditor0.getConfig().get("code_block_languages");
            if(!(object1 instanceof ArrayList)) {
                object1 = null;
            }
            arrayList1 = (ArrayList)object1;
        }
        else {
            Object object0 = ((Map)z.h(keditor0, integer0)).get("code_block_languages");
            if(!(object0 instanceof ArrayList)) {
                object0 = null;
            }
            arrayList1 = (ArrayList)object0;
        }
        if(arrayList1 != null) {
            arrayList0 = arrayList1;
        }
        if(arrayList0 == null) {
            arrayList0 = h0.arrayListOf(new String[]{"HTML", "Javascript", "Python", "Java", "C++", "Kotlin", "Swift", "PHP", "Go", "C#", "SQL", "Scala", "R"});
        }
        this.supportedLanguages = arrayList0;
        ArrayList arrayList2 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
        for(Object object2: arrayList0) {
            arrayList2.add(z.m(Locale.ROOT, "ROOT", ((String)object2), Locale.ROOT, "toLowerCase(...)"));
        }
        this.knownEnumValues = G0.mutableMapOf(new Pair[]{t.to("language", s0.toSet(arrayList2))});
        this.layout = layout.ke_item_code_block;
        this.contextMenulayout = layout.ke_toolbar_code_block_menu;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ContextMenuHandler
    public void bind(KeditorItem keditorItem0, View view0) {
        A.checkNotNull(keditorItem0, "null cannot be cast to non-null type com.kakao.keditor.plugin.itemspec.codeblock.CodeBlockItem");
        CodeBlockItem codeBlockItem0 = (CodeBlockItem)keditorItem0;
        int v = this.indexOf(keditorItem0);
        this.getMenuBinding().setCodeMenuListener(new CodeMenuClickListener(this) {
            final int $currentPosition;

            {
                this.$currentPosition = v;
                CodeBlockItemSpec.this = codeBlockItemSpec0;
                super();
            }

            @Override  // com.kakao.keditor.plugin.itemspec.menulistener.CodeMenuClickListener
            public void onItemEditClicked() {
                KeditorItem keditorItem0 = CodeBlockItemSpec.this.getItem(this.$currentPosition);
                EditKeditorItem pluginSpecRequest$EditKeditorItem0 = new EditKeditorItem("codeblock", this.$currentPosition, keditorItem0);
                KeEvent.INSTANCE.postInScope(pluginSpecRequest$EditKeditorItem0);
                Keditor.clickEvent$default(Keditor.INSTANCE, "codeblock-toolbar", "edit", null, 4, null);
            }

            @Override  // com.kakao.keditor.plugin.itemspec.menulistener.CodeMenuClickListener
            public void onRemoveMenuClicked() {
                RemoveItem viewRequest$RemoveItem0 = new RemoveItem(this.$currentPosition, false, 2, null);
                KeEvent.INSTANCE.postInScope(viewRequest$RemoveItem0);
                Keditor.clickEvent$default(Keditor.INSTANCE, "codeblock-toolbar", "remove", null, 4, null);
            }
        });
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ContextMenuHandler
    public void createContextMenu(Context context0) {
        A.checkNotNullParameter(context0, "context");
        W w0 = i.inflate(LayoutInflater.from(context0), this.getContextMenulayout(), null, false);
        A.checkNotNullExpressionValue(w0, "inflate(...)");
        this.setMenuBinding(((KeToolbarCodeBlockMenuBinding)w0));
        View view0 = this.getMenuBinding().getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        this.setContextMenuLayoutView(view0);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public KeditorItem createKeditorItem() {
        return new CodeBlockItem();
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

    public final KeToolbarCodeBlockMenuBinding getMenuBinding() {
        KeToolbarCodeBlockMenuBinding keToolbarCodeBlockMenuBinding0 = this.menuBinding;
        if(keToolbarCodeBlockMenuBinding0 != null) {
            return keToolbarCodeBlockMenuBinding0;
        }
        A.throwUninitializedPropertyAccessException("menuBinding");
        return null;
    }

    public final ArrayList getSupportedLanguages() {
        return this.supportedLanguages;
    }

    @Override  // com.kakao.keditor.plugin.HasItemDecoration
    public a1 itemDecoration() {
        return CodeBlockItemDecoration.INSTANCE;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ItemViewHandler
    public void onItemBound(View view0, KeditorItem keditorItem0, int v, KeditorState keditorState0) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(keditorItem0, "item");
        A.checkNotNullParameter(keditorState0, "editorState");
        KeItemCodeBlockBinding keItemCodeBlockBinding0 = (KeItemCodeBlockBinding)i.bind(view0);
        if(keItemCodeBlockBinding0 != null) {
            keItemCodeBlockBinding0.setHasFocus(v == keditorState0.getFocusedItemPosition());
            keItemCodeBlockBinding0.setItem(((CodeBlockItem)keditorItem0));
        }
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ItemViewHandler
    public View onViewCreated(ViewGroup viewGroup0, LayoutInflater layoutInflater0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(layoutInflater0, "layoutInflater");
        View view0 = ((KeItemCodeBlockBinding)i.inflate(layoutInflater0, this.getLayout(), viewGroup0, false)).getRoot();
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

    public final void setMenuBinding(KeToolbarCodeBlockMenuBinding keToolbarCodeBlockMenuBinding0) {
        A.checkNotNullParameter(keToolbarCodeBlockMenuBinding0, "<set-?>");
        this.menuBinding = keToolbarCodeBlockMenuBinding0;
    }

    public final void setSupportedLanguages(ArrayList arrayList0) {
        A.checkNotNullParameter(arrayList0, "<set-?>");
        this.supportedLanguages = arrayList0;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public Item toCdmItem(KeditorItem keditorItem0) {
        return this.toCdmItem(((CodeBlockItem)keditorItem0));
    }

    public Item toCdmItem(CodeBlockItem codeBlockItem0) {
        A.checkNotNullParameter(codeBlockItem0, "item");
        String s = codeBlockItem0.getType();
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        linkedHashMap0.put("text", codeBlockItem0.getCode());
        String s1 = codeBlockItem0.getValueOrBypass("language", codeBlockItem0.getLanguageName());
        linkedHashMap0.put("language", z.m(Locale.ROOT, "ROOT", s1, Locale.ROOT, "toLowerCase(...)"));
        return new Item(s, linkedHashMap0, null, 4, null);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public KeditorItem toKeditorItem(Context context0, Item cDM$Item0, Map map0) {
        return this.toKeditorItem(context0, cDM$Item0, map0);
    }

    public CodeBlockItem toKeditorItem(Context context0, Item cDM$Item0, Map map0) {
        String s;
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(cDM$Item0, "item");
        A.checkNotNullParameter(map0, "attr");
        CodeBlockItem codeBlockItem0 = new CodeBlockItem();
        Object object0 = ItemValidatorKt.pop(map0, "text", true);
        if(object0 == null) {
            s = "";
        }
        else {
            s = object0.toString();
            if(s == null) {
                s = "";
            }
        }
        codeBlockItem0.setCode(s);
        String s1 = this.popValueOrDefault(map0, "language", String.valueOf(s0.firstOrNull(this.supportedLanguages)), true);
        for(Object object1: this.supportedLanguages) {
            Locale locale0 = Locale.ROOT;
            if(!A.areEqual(z.m(locale0, "ROOT", ((String)object1), locale0, "toLowerCase(...)"), z.m(locale0, "ROOT", s1, locale0, "toLowerCase(...)"))) {
                continue;
            }
            goto label_20;
        }
        object1 = null;
    label_20:
        String s2 = (String)object1;
        if(s2 == null) {
            s2 = String.valueOf(s0.firstOrNull(this.supportedLanguages));
        }
        codeBlockItem0.setLanguageName(s2);
        return codeBlockItem0;
    }
}

