package com.kakao.keditor.plugin.pluginspec.emoticon;

import U7.l;
import U7.p;
import U7.s;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.z1;
import com.google.common.base.z;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.KeditorView;
import com.kakao.keditor.plugin.KeditorPluginType;
import com.kakao.keditor.plugin.R.drawable;
import com.kakao.keditor.plugin.R.string;
import com.kakao.keditor.plugin.attrs.Alignment.Center;
import com.kakao.keditor.plugin.itemspec.ItemSpecs;
import com.kakao.keditor.plugin.itemspec.emoticon.EmoticonItem;
import com.kakao.keditor.plugin.itemspec.emoticon.KakaoEmoticonProvider;
import com.kakao.keditor.plugin.itemspec.emoticon.KeditorEmoticonProvider;
import com.kakao.keditor.plugin.pluginspec.PluginSpec.DefaultImpls;
import com.kakao.keditor.plugin.pluginspec.PluginSpec;
import com.kakao.keditor.standard.KeditorStandardKt;
import com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlayMenuItem;
import com.kakao.keditor.util.eventbus.KeEvent;
import com.kakao.keditor.util.eventbus.PluginSpecRequest.ApplyOverlayCategory;
import com.kakao.keditor.util.eventbus.PluginSpecRequest;
import com.kakao.keditor.util.eventbus.ToolbarRequest.ShowSoftInputOverlay;
import com.kakao.keditor.util.eventbus.ViewRequest.AddKeditorItems;
import com.kakao.keditor.widget.KeditorEditText;
import com.kakao.kemoticon.Emoticon;
import com.kakao.kemoticon.EmoticonKeyboard;
import java.util.List;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.f0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@KeditorPluginType(type = "emoticon")
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J\u001F\u0010\t\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u0006H\u0016\u00A2\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001A\u00020\b2\u0006\u0010\f\u001A\u00020\u000BH\u0016\u00A2\u0006\u0004\b\r\u0010\u000EJ\u000F\u0010\u000F\u001A\u00020\bH\u0016\u00A2\u0006\u0004\b\u000F\u0010\u0003R\"\u0010\u0011\u001A\u00020\u00108\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001A\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R*\u0010\u0019\u001A\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00178\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\u0019\u0010\u001A\u001A\u0004\b\u001B\u0010\u001C\"\u0004\b\u001D\u0010\u001ER$\u0010 \u001A\u0004\u0018\u00010\u001F8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b \u0010!\u001A\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010&\u001A\u0004\u0018\u00010\u00108\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b&\u0010\'\u001A\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010,\u001A\u0004\u0018\u00010\u00108\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b,\u0010\'\u001A\u0004\b-\u0010)\"\u0004\b.\u0010+R$\u0010\u0007\u001A\u0004\u0018\u00010\u00068\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\u0007\u0010/\u001A\u0004\b0\u00101\"\u0004\b2\u00103R$\u00105\u001A\u0004\u0018\u0001048\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b5\u00106\u001A\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010<\u001A\u00020;8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b<\u0010=\u001A\u0004\b>\u0010?\"\u0004\b@\u0010AR*\u0010B\u001A\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00178\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bB\u0010\u001A\u001A\u0004\bC\u0010\u001C\"\u0004\bD\u0010\u001ER\"\u0010F\u001A\u00020E8\u0006@\u0006X\u0086.\u00A2\u0006\u0012\n\u0004\bF\u0010G\u001A\u0004\bH\u0010I\"\u0004\bJ\u0010K\u00A8\u0006L"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/emoticon/EmoticonPluginSpec;", "Lcom/kakao/keditor/plugin/pluginspec/PluginSpec;", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "itemSpecs", "Lkotlin/L;", "initPluginSpec", "(Landroid/content/Context;Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;)V", "Lcom/kakao/keditor/util/eventbus/PluginSpecRequest;", "request", "onRequest", "(Lcom/kakao/keditor/util/eventbus/PluginSpecRequest;)V", "runIconClick", "", "editorId", "I", "getEditorId", "()I", "setEditorId", "(I)V", "", "", "itemSpecKeys", "Ljava/util/List;", "getItemSpecKeys", "()Ljava/util/List;", "setItemSpecKeys", "(Ljava/util/List;)V", "Landroid/view/View;", "contextMenuIcon", "Landroid/view/View;", "getContextMenuIcon", "()Landroid/view/View;", "setContextMenuIcon", "(Landroid/view/View;)V", "contextMenuResource", "Ljava/lang/Integer;", "getContextMenuResource", "()Ljava/lang/Integer;", "setContextMenuResource", "(Ljava/lang/Integer;)V", "contextMenuDescription", "getContextMenuDescription", "setContextMenuDescription", "Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "getItemSpecs", "()Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "setItemSpecs", "(Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;)V", "Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;", "toolbarOverlayMenuItem", "Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;", "getToolbarOverlayMenuItem", "()Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;", "setToolbarOverlayMenuItem", "(Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;)V", "Lcom/kakao/keditor/plugin/itemspec/emoticon/KeditorEmoticonProvider;", "emoticonProvider", "Lcom/kakao/keditor/plugin/itemspec/emoticon/KeditorEmoticonProvider;", "getEmoticonProvider", "()Lcom/kakao/keditor/plugin/itemspec/emoticon/KeditorEmoticonProvider;", "setEmoticonProvider", "(Lcom/kakao/keditor/plugin/itemspec/emoticon/KeditorEmoticonProvider;)V", "activeEmoticons", "getActiveEmoticons", "setActiveEmoticons", "Lcom/kakao/kemoticon/EmoticonKeyboard;", "emoticonKeyboard", "Lcom/kakao/kemoticon/EmoticonKeyboard;", "getEmoticonKeyboard", "()Lcom/kakao/kemoticon/EmoticonKeyboard;", "setEmoticonKeyboard", "(Lcom/kakao/kemoticon/EmoticonKeyboard;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class EmoticonPluginSpec implements PluginSpec {
    private List activeEmoticons;
    private Integer contextMenuDescription;
    private View contextMenuIcon;
    private Integer contextMenuResource;
    private int editorId;
    public EmoticonKeyboard emoticonKeyboard;
    private KeditorEmoticonProvider emoticonProvider;
    private List itemSpecKeys;
    private ItemSpecs itemSpecs;
    private ToolbarOverlayMenuItem toolbarOverlayMenuItem;

    public EmoticonPluginSpec() {
        super();
        List list1;
        this.itemSpecKeys = f0.listOf("emoticon");
        this.contextMenuResource = drawable.ke_toolbar_btn_emoticon_menu_item;
        this.contextMenuDescription = string.cd_add_emoticon;
        this.emoticonProvider = KakaoEmoticonProvider.INSTANCE;
        Keditor keditor0 = Keditor.INSTANCE;
        Integer integer0 = this.getEditorId();
        List list0 = null;
        if(KeditorStandardKt.getOr(keditor0.getLocalConfigs(), integer0, null) == null || !((Map)z.h(keditor0, integer0)).containsKey("emoticon_set")) {
            Object object1 = keditor0.getConfig().get("emoticon_set");
            if(!(object1 instanceof List)) {
                object1 = null;
            }
            list1 = (List)object1;
        }
        else {
            Object object0 = ((Map)z.h(keditor0, integer0)).get("emoticon_set");
            if(!(object0 instanceof List)) {
                object0 = null;
            }
            list1 = (List)object0;
        }
        if(list1 != null) {
            list0 = list1;
        }
        this.activeEmoticons = list0;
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
        return DefaultImpls.createKeditorItems(this, v);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public Activity findActivity() {
        return DefaultImpls.findActivity(this);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public KeditorView findKeditorView() {
        return DefaultImpls.findKeditorView(this);
    }

    public final List getActiveEmoticons() {
        return this.activeEmoticons;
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

    public final EmoticonKeyboard getEmoticonKeyboard() {
        EmoticonKeyboard emoticonKeyboard0 = this.emoticonKeyboard;
        if(emoticonKeyboard0 != null) {
            return emoticonKeyboard0;
        }
        A.throwUninitializedPropertyAccessException("emoticonKeyboard");
        return null;
    }

    public final KeditorEmoticonProvider getEmoticonProvider() {
        return this.emoticonProvider;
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
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(itemSpecs0, "itemSpecs");
        DefaultImpls.initPluginSpec(this, context0, itemSpecs0);
        EmoticonKeyboard emoticonKeyboard0 = new EmoticonKeyboard(context0, new s() {
            {
                EmoticonPluginSpec.this = emoticonPluginSpec0;
                super(5);
            }

            @Override  // U7.s
            public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4) {
                return this.invoke(((String)object0), ((String)object1), ((Number)object2).intValue(), ((String)object3), ((Boolean)object4).booleanValue());
            }

            public final String invoke(String s, String s1, int v, String s2, boolean z) {
                A.checkNotNullParameter(s, "packId");
                A.checkNotNullParameter(s1, "id");
                A.checkNotNullParameter(s2, "ext");
                return EmoticonPluginSpec.this.getEmoticonProvider().getEmoticonUri(s, s1, v, A.areEqual(s2, "gif"), z);
            }
        }, new p() {
            {
                EmoticonPluginSpec.this = emoticonPluginSpec0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((String)object0), ((Boolean)object1).booleanValue());
            }

            public final String invoke(String s, boolean z) {
                A.checkNotNullParameter(s, "packId");
                return EmoticonPluginSpec.this.getEmoticonProvider().getEmoticonTabIconUri(s, z);
            }
        }, this.activeEmoticons, null, 0, 0x30, null);
        emoticonKeyboard0.setEmoticonClickListener(com.kakao.keditor.plugin.pluginspec.emoticon.EmoticonPluginSpec.initPluginSpec.3.1.INSTANCE);
        emoticonKeyboard0.setToolbarClickListener(com.kakao.keditor.plugin.pluginspec.emoticon.EmoticonPluginSpec.initPluginSpec.3.2.INSTANCE);
        this.setEmoticonKeyboard(emoticonKeyboard0);

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u00042\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/kakao/kemoticon/EmoticonKeyboard;", "keyboard", "Lcom/kakao/kemoticon/Emoticon;", "emoticon", "Lkotlin/L;", "invoke", "(Lcom/kakao/kemoticon/EmoticonKeyboard;Lcom/kakao/kemoticon/Emoticon;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.keditor.plugin.pluginspec.emoticon.EmoticonPluginSpec.initPluginSpec.3.1 extends Lambda implements p {
            public static final com.kakao.keditor.plugin.pluginspec.emoticon.EmoticonPluginSpec.initPluginSpec.3.1 INSTANCE;

            static {
                com.kakao.keditor.plugin.pluginspec.emoticon.EmoticonPluginSpec.initPluginSpec.3.1.INSTANCE = new com.kakao.keditor.plugin.pluginspec.emoticon.EmoticonPluginSpec.initPluginSpec.3.1();
            }

            public com.kakao.keditor.plugin.pluginspec.emoticon.EmoticonPluginSpec.initPluginSpec.3.1() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((EmoticonKeyboard)object0), ((Emoticon)object1));
                return L.INSTANCE;
            }

            public final void invoke(EmoticonKeyboard emoticonKeyboard0, Emoticon emoticon0) {
                A.checkNotNullParameter(emoticonKeyboard0, "keyboard");
                A.checkNotNullParameter(emoticon0, "emoticon");
                AddKeditorItems viewRequest$AddKeditorItems0 = new AddKeditorItems(f0.listOf(new EmoticonItem(emoticon0.getPackId(), emoticon0.getId(), emoticon0.getSrc(), Center.INSTANCE)), 0, false, false, 14, null);
                KeEvent.INSTANCE.postInScope(viewRequest$AddKeditorItems0);
                emoticonKeyboard0.pushToHistory(emoticon0);
            }
        }


        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u00042\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "index", "", "setId", "Lkotlin/L;", "invoke", "(ILjava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.keditor.plugin.pluginspec.emoticon.EmoticonPluginSpec.initPluginSpec.3.2 extends Lambda implements p {
            public static final com.kakao.keditor.plugin.pluginspec.emoticon.EmoticonPluginSpec.initPluginSpec.3.2 INSTANCE;

            static {
                com.kakao.keditor.plugin.pluginspec.emoticon.EmoticonPluginSpec.initPluginSpec.3.2.INSTANCE = new com.kakao.keditor.plugin.pluginspec.emoticon.EmoticonPluginSpec.initPluginSpec.3.2();
            }

            public com.kakao.keditor.plugin.pluginspec.emoticon.EmoticonPluginSpec.initPluginSpec.3.2() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((Number)object0).intValue(), ((String)object1));
                return L.INSTANCE;
            }

            public final void invoke(int v, String s) {
                A.checkNotNullParameter(s, "setId");
                if(v == 0) {
                    s = "history";
                }
                Keditor.clickEvent$default(Keditor.INSTANCE, "emoticon-toolbar", s, null, 4, null);
            }
        }

    }

    @Override  // com.kakao.keditor.plugin.pluginspec.RequestHandler
    public void onRequest(PluginSpecRequest pluginSpecRequest0) {
        A.checkNotNullParameter(pluginSpecRequest0, "request");
        if(pluginSpecRequest0 instanceof ApplyOverlayCategory) {
            View view0 = this.getContextMenuIcon();
            if(view0 != null) {
                view0.setSelected(A.areEqual(((ApplyOverlayCategory)pluginSpecRequest0).getOverlayCategory(), com.kakao.keditor.toolbar.category.OverlayCategory.Emoticon.INSTANCE));
            }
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
        ShowSoftInputOverlay toolbarRequest$ShowSoftInputOverlay0 = new ShowSoftInputOverlay(this.getEmoticonKeyboard(), com.kakao.keditor.toolbar.category.OverlayCategory.Emoticon.INSTANCE, true);
        KeEvent.INSTANCE.postInScope(toolbarRequest$ShowSoftInputOverlay0);
        Keditor.clickEvent$default(Keditor.INSTANCE, "toolbar", "emoticon", null, 4, null);
    }

    public final void setActiveEmoticons(List list0) {
        this.activeEmoticons = list0;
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

    public final void setEmoticonKeyboard(EmoticonKeyboard emoticonKeyboard0) {
        A.checkNotNullParameter(emoticonKeyboard0, "<set-?>");
        this.emoticonKeyboard = emoticonKeyboard0;
    }

    public final void setEmoticonProvider(KeditorEmoticonProvider keditorEmoticonProvider0) {
        A.checkNotNullParameter(keditorEmoticonProvider0, "<set-?>");
        this.emoticonProvider = keditorEmoticonProvider0;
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

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public String type() {
        return DefaultImpls.type(this);
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public boolean typeOf(String s) {
        return DefaultImpls.typeOf(this, s);
    }
}

