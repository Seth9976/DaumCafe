package com.kakao.keditor.plugin.pluginspec.textlist;

import U7.l;
import android.app.Activity;
import android.content.Context;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.view.View;
import androidx.recyclerview.widget.z1;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.KeditorView;
import com.kakao.keditor.R.string;
import com.kakao.keditor.plugin.KeditorPluginType;
import com.kakao.keditor.plugin.R.drawable;
import com.kakao.keditor.plugin.R.id;
import com.kakao.keditor.plugin.itemspec.ItemSpecs;
import com.kakao.keditor.plugin.itemspec.RootItemSpec;
import com.kakao.keditor.plugin.itemspec.paragraph.ParagraphItem;
import com.kakao.keditor.plugin.itemspec.paragraph.ParagraphItemKt;
import com.kakao.keditor.plugin.itemspec.textlist.TextListItem;
import com.kakao.keditor.plugin.itemspec.textlist.TextListItemContent;
import com.kakao.keditor.plugin.pluginspec.PluginSpec.DefaultImpls;
import com.kakao.keditor.plugin.pluginspec.PluginSpec;
import com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlayMenuItem;
import com.kakao.keditor.util.eventbus.KeEvent;
import com.kakao.keditor.util.eventbus.PluginSpecRequest.CreateTextListItem;
import com.kakao.keditor.util.eventbus.PluginSpecRequest;
import com.kakao.keditor.util.eventbus.ViewRequest.AddKeditorItems;
import com.kakao.keditor.util.eventbus.ViewRequest.ReplaceItems;
import com.kakao.keditor.widget.KeditorEditText;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.text.T;

@KeditorPluginType(type = "list")
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010!\n\u0002\b\u000E\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001D\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000F\u0010\u000B\u001A\u00020\nH\u0016¢\u0006\u0004\b\u000B\u0010\u0003J\u0017\u0010\u000E\u001A\u00020\n2\u0006\u0010\r\u001A\u00020\fH\u0016¢\u0006\u0004\b\u000E\u0010\u000FJ%\u0010\u0015\u001A\b\u0012\u0004\u0012\u00020\u00100\u00142\u0006\u0010\u0011\u001A\u00020\u00102\u0006\u0010\u0013\u001A\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0017\u001A\u00020\u00048\u0016@\u0016X\u0096\u000E¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001A\u0004\b\u0019\u0010\u001A\"\u0004\b\u001B\u0010\u001CR*\u0010\u001D\u001A\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00068\u0016@\u0016X\u0096\u000E¢\u0006\u0012\n\u0004\b\u001D\u0010\u001E\u001A\u0004\b\u001F\u0010 \"\u0004\b!\u0010\"R$\u0010$\u001A\u0004\u0018\u00010#8\u0016@\u0016X\u0096\u000E¢\u0006\u0012\n\u0004\b$\u0010%\u001A\u0004\b&\u0010\'\"\u0004\b(\u0010)R$\u0010*\u001A\u0004\u0018\u00010\u00048\u0016@\u0016X\u0096\u000E¢\u0006\u0012\n\u0004\b*\u0010+\u001A\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00100\u001A\u0004\u0018\u00010\u00048\u0016@\u0016X\u0096\u000E¢\u0006\u0012\n\u0004\b0\u0010+\u001A\u0004\b1\u0010-\"\u0004\b2\u0010/R$\u00104\u001A\u0004\u0018\u0001038\u0016@\u0016X\u0096\u000E¢\u0006\u0012\n\u0004\b4\u00105\u001A\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010;\u001A\u0004\u0018\u00010:8\u0016@\u0016X\u0096\u000E¢\u0006\u0012\n\u0004\b;\u0010<\u001A\u0004\b=\u0010>\"\u0004\b?\u0010@¨\u0006A"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/textlist/TextListPluginSpec;", "Lcom/kakao/keditor/plugin/pluginspec/PluginSpec;", "<init>", "()V", "", "focusPosition", "", "Lcom/kakao/keditor/KeditorItem;", "createKeditorItems", "(I)Ljava/util/List;", "Lkotlin/L;", "runIconClick", "Lcom/kakao/keditor/util/eventbus/PluginSpecRequest;", "request", "onRequest", "(Lcom/kakao/keditor/util/eventbus/PluginSpecRequest;)V", "Landroid/text/SpannableStringBuilder;", "unsegmented", "", "delimiter", "", "split", "(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)Ljava/util/List;", "editorId", "I", "getEditorId", "()I", "setEditorId", "(I)V", "itemSpecKeys", "Ljava/util/List;", "getItemSpecKeys", "()Ljava/util/List;", "setItemSpecKeys", "(Ljava/util/List;)V", "Landroid/view/View;", "contextMenuIcon", "Landroid/view/View;", "getContextMenuIcon", "()Landroid/view/View;", "setContextMenuIcon", "(Landroid/view/View;)V", "contextMenuResource", "Ljava/lang/Integer;", "getContextMenuResource", "()Ljava/lang/Integer;", "setContextMenuResource", "(Ljava/lang/Integer;)V", "contextMenuDescription", "getContextMenuDescription", "setContextMenuDescription", "Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "itemSpecs", "Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "getItemSpecs", "()Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "setItemSpecs", "(Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;)V", "Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;", "toolbarOverlayMenuItem", "Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;", "getToolbarOverlayMenuItem", "()Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;", "setToolbarOverlayMenuItem", "(Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class TextListPluginSpec implements PluginSpec {
    private Integer contextMenuDescription;
    private View contextMenuIcon;
    private Integer contextMenuResource;
    private int editorId;
    private List itemSpecKeys;
    private ItemSpecs itemSpecs;
    private ToolbarOverlayMenuItem toolbarOverlayMenuItem;

    public TextListPluginSpec() {
        super();
        this.itemSpecKeys = f0.listOf("list");
        this.toolbarOverlayMenuItem = new ToolbarOverlayMenuItem(id.ke_overlay_text_list, drawable.ke_toolbar_btn_menu_item_list, string.cd_add_list, string.plugin_more_list, null, 16, null);
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public boolean addToolbarOverlayMenu() {
        return true;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public View createIconForContextMenu(Context context0) {
        return DefaultImpls.createIconForContextMenu(this, context0);
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public List createKeditorItems(int v) {
        List list0 = new ArrayList();
        ItemSpecs itemSpecs0 = this.getItemSpecs();
        if(itemSpecs0 != null) {
            RootItemSpec rootItemSpec0 = itemSpecs0.byType("list");
            if(rootItemSpec0 != null) {
                KeditorItem keditorItem0 = rootItemSpec0.createKeditorItem();
                if(keditorItem0 != null) {
                    list0.add(keditorItem0);
                }
            }
        }
        return list0;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public Activity findActivity() {
        return DefaultImpls.findActivity(this);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public KeditorView findKeditorView() {
        return DefaultImpls.findKeditorView(this);
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public Integer getContextMenuDescription() {
        return this.contextMenuDescription;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public View getContextMenuIcon() {
        return this.contextMenuIcon;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public Integer getContextMenuResource() {
        return this.contextMenuResource;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public int getEditorId() {
        return this.editorId;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public z1 getHolder(View view0) {
        return DefaultImpls.getHolder(this, view0);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public KeditorItem getItem(int v) {
        return DefaultImpls.getItem(this, v);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public KeditorItem getItem(View view0) {
        return DefaultImpls.getItem(this, view0);
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public List getItemSpecKeys() {
        return this.itemSpecKeys;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public ItemSpecs getItemSpecs() {
        return this.itemSpecs;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public Integer getPosition(View view0) {
        return DefaultImpls.getPosition(this, view0);
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public ToolbarOverlayMenuItem getToolbarOverlayMenuItem() {
        return this.toolbarOverlayMenuItem;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public boolean hasItemSpec(String s) {
        return DefaultImpls.hasItemSpec(this, s);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public L ifFoundItem(View view0, l l0) {
        return DefaultImpls.ifFoundItem(this, view0, l0);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public L ifFoundPosition(View view0, l l0) {
        return DefaultImpls.ifFoundPosition(this, view0, l0);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public int indexOf(KeditorItem keditorItem0) {
        return DefaultImpls.indexOf(this, keditorItem0);
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public void initPluginSpec(Context context0, ItemSpecs itemSpecs0) {
        DefaultImpls.initPluginSpec(this, context0, itemSpecs0);
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.RequestHandler
    public void onRequest(PluginSpecRequest pluginSpecRequest0) {
        A.checkNotNullParameter(pluginSpecRequest0, "request");
        if(pluginSpecRequest0 instanceof CreateTextListItem) {
            if(((CreateTextListItem)pluginSpecRequest0).getItem() != null) {
                ParagraphItem paragraphItem0 = ((CreateTextListItem)pluginSpecRequest0).getItem();
                A.checkNotNull(paragraphItem0);
                int v = pluginSpecRequest0.getFocusedPosition();
                Triple triple0 = ParagraphItemKt.splitText(paragraphItem0);
                ArrayList arrayList0 = new ArrayList();
                if(((SpannableStringBuilder)triple0.getFirst()) != null) {
                    Object object0 = triple0.getFirst();
                    A.checkNotNull(object0);
                    ParagraphItem paragraphItem1 = new ParagraphItem(((Spannable)object0), false, false, 6, null);
                    paragraphItem1.setAlignment(paragraphItem0.getAlignment());
                    paragraphItem1.setParagraphStyle(paragraphItem0.getParagraphStyle());
                    arrayList0.add(paragraphItem1);
                    ++v;
                }
                TextListItem textListItem0 = new TextListItem(true);
                textListItem0.getItems().clear();
                List list0 = textListItem0.getItems();
                Iterable iterable0 = this.split(((SpannableStringBuilder)triple0.getSecond()), "\n");
                ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                for(Object object1: iterable0) {
                    arrayList1.add(new TextListItemContent(((SpannableStringBuilder)object1), null, null, 6, null));
                }
                list0.addAll(arrayList1);
                textListItem0.setFocused(textListItem0.getItems().size() - 1);
                textListItem0.setSelectionStart(((SpannableStringBuilder)triple0.getSecond()).length());
                textListItem0.setSelectionEnd(textListItem0.getSelectionStart());
                arrayList0.add(textListItem0);
                SpannableStringBuilder spannableStringBuilder0 = (SpannableStringBuilder)triple0.getThird();
                if(spannableStringBuilder0 == null) {
                    spannableStringBuilder0 = new SpannableStringBuilder("");
                }
                ParagraphItem paragraphItem2 = new ParagraphItem(spannableStringBuilder0, false, false, 6, null);
                paragraphItem2.setAlignment(paragraphItem0.getAlignment());
                paragraphItem2.setParagraphStyle(paragraphItem0.getParagraphStyle());
                arrayList0.add(paragraphItem2);
                ReplaceItems viewRequest$ReplaceItems0 = new ReplaceItems(pluginSpecRequest0.getFocusedPosition(), arrayList0, v, false, 8, null);
                KeEvent.INSTANCE.postInScope(viewRequest$ReplaceItems0);
                return;
            }
            AddKeditorItems viewRequest$AddKeditorItems0 = new AddKeditorItems(f0.listOf(TextListItem.Companion.newInstance(true)), 0, false, false, 10, null);
            KeEvent.INSTANCE.postInScope(viewRequest$AddKeditorItems0);
        }
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public int pluginId(int v) {
        return DefaultImpls.pluginId(this, v);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public void renderEditTextScrollToOffset(KeditorEditText keditorEditText0, int v) {
        DefaultImpls.renderEditTextScrollToOffset(this, keditorEditText0, v);
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public void runIconClick() {
        AddKeditorItems viewRequest$AddKeditorItems0 = new AddKeditorItems(DefaultImpls.createKeditorItems$default(this, 0, 1, null), 0, false, true, 2, null);
        KeEvent.INSTANCE.postInScope(viewRequest$AddKeditorItems0);
        Keditor.clickEvent$default(Keditor.INSTANCE, "moremenu", "textlist", null, 4, null);
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public void setContextMenuDescription(Integer integer0) {
        this.contextMenuDescription = integer0;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public void setContextMenuIcon(View view0) {
        this.contextMenuIcon = view0;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public void setContextMenuResource(Integer integer0) {
        this.contextMenuResource = integer0;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public void setEditorId(int v) {
        this.editorId = v;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public void setItemSpecKeys(List list0) {
        this.itemSpecKeys = list0;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public void setItemSpecs(ItemSpecs itemSpecs0) {
        this.itemSpecs = itemSpecs0;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public void setToolbarOverlayMenuItem(ToolbarOverlayMenuItem toolbarOverlayMenuItem0) {
        this.toolbarOverlayMenuItem = toolbarOverlayMenuItem0;
    }

    private final List split(SpannableStringBuilder spannableStringBuilder0, String s) {
        spannableStringBuilder0.clearSpans();
        int v = T.indexOf(spannableStringBuilder0, s, 0, false);
        if(v == -1) {
            return h0.mutableListOf(new SpannableStringBuilder[]{spannableStringBuilder0});
        }
        List list0 = new ArrayList();
        int v1 = spannableStringBuilder0.length();
        int v2 = 0;
        do {
            list0.add(new SpannableStringBuilder(spannableStringBuilder0, v2, v));
            v2 = s.length() + v;
            v = T.indexOf(spannableStringBuilder0, s, v2, false);
        }
        while(v != -1);
        list0.add(new SpannableStringBuilder(spannableStringBuilder0, v2, v1));
        return list0;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public String type() {
        return DefaultImpls.type(this);
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public boolean typeOf(String s) {
        return DefaultImpls.typeOf(this, s);
    }
}

