package com.kakao.keditor.plugin.pluginspec.html;

import U7.l;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.z1;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.KeditorView;
import com.kakao.keditor.event.EventFlow;
import com.kakao.keditor.plugin.ActivityResultHandler;
import com.kakao.keditor.plugin.EditorOpener.IntentLauncher;
import com.kakao.keditor.plugin.EditorOpener;
import com.kakao.keditor.plugin.EditorResultHandler;
import com.kakao.keditor.plugin.EditorSupporter;
import com.kakao.keditor.plugin.KeditorPluginType;
import com.kakao.keditor.plugin.PickerSupporter;
import com.kakao.keditor.plugin.R.drawable;
import com.kakao.keditor.plugin.R.id;
import com.kakao.keditor.plugin.R.string;
import com.kakao.keditor.plugin.extension.IntentKt;
import com.kakao.keditor.plugin.itemspec.ItemSpecs;
import com.kakao.keditor.plugin.itemspec.RootItemSpec;
import com.kakao.keditor.plugin.itemspec.html.HtmlItem;
import com.kakao.keditor.plugin.pluginspec.PluginSpec.DefaultImpls;
import com.kakao.keditor.plugin.pluginspec.PluginSpec;
import com.kakao.keditor.plugin.pluginspec.html.editor.HtmlEditorActivity;
import com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlayMenuItem;
import com.kakao.keditor.util.eventbus.KeEvent;
import com.kakao.keditor.util.eventbus.PluginSpecRequest.EditKeditorItem;
import com.kakao.keditor.util.eventbus.PluginSpecRequest;
import com.kakao.keditor.util.eventbus.ViewRequest.AddKeditorItems;
import com.kakao.keditor.util.eventbus.ViewRequest.ReplaceItems;
import com.kakao.keditor.widget.KeditorEditText;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.f0;
import kotlin.jvm.internal.A;
import l.w;

@KeditorPluginType(type = "html")
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004B\u0007\u00A2\u0006\u0004\b\u0005\u0010\u0006J\u001D\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\b\u001A\u00020\u0007H\u0016\u00A2\u0006\u0004\b\u000B\u0010\fJ\u000F\u0010\u000E\u001A\u00020\rH\u0016\u00A2\u0006\u0004\b\u000E\u0010\u000FJ\u000F\u0010\u0011\u001A\u00020\u0010H\u0016\u00A2\u0006\u0004\b\u0011\u0010\u0006J\u0017\u0010\u0014\u001A\u00020\u00102\u0006\u0010\u0013\u001A\u00020\u0012H\u0016\u00A2\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0016\u001A\u00020\u00078\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001A\u0004\b\u0018\u0010\u0019\"\u0004\b\u001A\u0010\u001BR*\u0010\u001D\u001A\n\u0012\u0004\u0012\u00020\u001C\u0018\u00010\t8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\u001D\u0010\u001E\u001A\u0004\b\u001F\u0010 \"\u0004\b!\u0010\"R$\u0010$\u001A\u0004\u0018\u00010#8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b$\u0010%\u001A\u0004\b&\u0010\'\"\u0004\b(\u0010)R$\u0010*\u001A\u0004\u0018\u00010\u00078\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b*\u0010+\u001A\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00100\u001A\u0004\u0018\u00010\u00078\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b0\u0010+\u001A\u0004\b1\u0010-\"\u0004\b2\u0010/R$\u00104\u001A\u0004\u0018\u0001038\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b4\u00105\u001A\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010;\u001A\u0004\u0018\u00010:8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b;\u0010<\u001A\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010\u000E\u001A\u00020\r8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\u000E\u0010A\u001A\u0004\bB\u0010\u000F\"\u0004\bC\u0010DR\"\u0010E\u001A\u00020\u00078V@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bE\u0010\u0017\u001A\u0004\bF\u0010\u0019\"\u0004\bG\u0010\u001BR*\u0010I\u001A\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010H8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bI\u0010J\u001A\u0004\bK\u0010L\"\u0004\bM\u0010NR$\u0010P\u001A\u0004\u0018\u00010O8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bP\u0010Q\u001A\u0004\bR\u0010S\"\u0004\bT\u0010U\u00A8\u0006V"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/html/HtmlPluginSpec;", "Lcom/kakao/keditor/plugin/pluginspec/PluginSpec;", "Lcom/kakao/keditor/plugin/EditorSupporter;", "Lcom/kakao/keditor/plugin/itemspec/html/HtmlItem;", "Lcom/kakao/keditor/plugin/ActivityResultHandler;", "<init>", "()V", "", "focusPosition", "", "Lcom/kakao/keditor/KeditorItem;", "createKeditorItems", "(I)Ljava/util/List;", "", "addToolbarOverlayMenu", "()Z", "Lkotlin/L;", "runIconClick", "Lcom/kakao/keditor/util/eventbus/PluginSpecRequest;", "request", "onRequest", "(Lcom/kakao/keditor/util/eventbus/PluginSpecRequest;)V", "editorId", "I", "getEditorId", "()I", "setEditorId", "(I)V", "", "itemSpecKeys", "Ljava/util/List;", "getItemSpecKeys", "()Ljava/util/List;", "setItemSpecKeys", "(Ljava/util/List;)V", "Landroid/view/View;", "contextMenuIcon", "Landroid/view/View;", "getContextMenuIcon", "()Landroid/view/View;", "setContextMenuIcon", "(Landroid/view/View;)V", "contextMenuResource", "Ljava/lang/Integer;", "getContextMenuResource", "()Ljava/lang/Integer;", "setContextMenuResource", "(Ljava/lang/Integer;)V", "contextMenuDescription", "getContextMenuDescription", "setContextMenuDescription", "Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "itemSpecs", "Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "getItemSpecs", "()Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "setItemSpecs", "(Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;)V", "Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;", "toolbarOverlayMenuItem", "Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;", "getToolbarOverlayMenuItem", "()Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;", "setToolbarOverlayMenuItem", "(Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;)V", "Z", "getAddToolbarOverlayMenu", "setAddToolbarOverlayMenu", "(Z)V", "editorRequestCode", "getEditorRequestCode", "setEditorRequestCode", "Lcom/kakao/keditor/plugin/EditorOpener;", "editorOpener", "Lcom/kakao/keditor/plugin/EditorOpener;", "getEditorOpener", "()Lcom/kakao/keditor/plugin/EditorOpener;", "setEditorOpener", "(Lcom/kakao/keditor/plugin/EditorOpener;)V", "Lcom/kakao/keditor/plugin/EditorResultHandler;", "editorResultHandler", "Lcom/kakao/keditor/plugin/EditorResultHandler;", "getEditorResultHandler", "()Lcom/kakao/keditor/plugin/EditorResultHandler;", "setEditorResultHandler", "(Lcom/kakao/keditor/plugin/EditorResultHandler;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class HtmlPluginSpec implements ActivityResultHandler, EditorSupporter, PluginSpec {
    private boolean addToolbarOverlayMenu;
    private Integer contextMenuDescription;
    private View contextMenuIcon;
    private Integer contextMenuResource;
    private int editorId;
    private EditorOpener editorOpener;
    private int editorRequestCode;
    private EditorResultHandler editorResultHandler;
    private List itemSpecKeys;
    private ItemSpecs itemSpecs;
    private ToolbarOverlayMenuItem toolbarOverlayMenuItem;

    public HtmlPluginSpec() {
        super();
        this.itemSpecKeys = f0.listOf("html");
        this.toolbarOverlayMenuItem = new ToolbarOverlayMenuItem(id.ke_overlay_html, drawable.ke_toolbar_btn_menu_item_html, string.cd_add_html, string.plugin_more_html, null, 16, null);
        this.addToolbarOverlayMenu = true;
        this.editorRequestCode = -1;
        this.editorOpener = new com.kakao.keditor.plugin.pluginspec.html.HtmlPluginSpec.editorOpener.1();
        this.editorResultHandler = new com.kakao.keditor.plugin.pluginspec.html.HtmlPluginSpec.editorResultHandler.1();

        @Metadata(d1 = {"\u0000\u001D\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J!\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0004\u001A\u00020\u00032\b\u0010\u0005\u001A\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/kakao/keditor/plugin/pluginspec/html/HtmlPluginSpec$editorOpener$1", "Lcom/kakao/keditor/plugin/EditorOpener$IntentLauncher;", "Lcom/kakao/keditor/plugin/itemspec/html/HtmlItem;", "Ll/w;", "activity", "item", "Landroid/content/Intent;", "getEditorIntent", "(Ll/w;Lcom/kakao/keditor/plugin/itemspec/html/HtmlItem;)Landroid/content/Intent;", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
        public final class com.kakao.keditor.plugin.pluginspec.html.HtmlPluginSpec.editorOpener.1 extends IntentLauncher {
            public com.kakao.keditor.plugin.pluginspec.html.HtmlPluginSpec.editorOpener.1() {
                super();
            }

            @Override  // com.kakao.keditor.plugin.EditorOpener$IntentLauncher
            public Intent getEditorIntent(w w0, KeditorItem keditorItem0) {
                return this.getEditorIntent(w0, ((HtmlItem)keditorItem0));
            }

            public Intent getEditorIntent(w w0, HtmlItem htmlItem0) {
                A.checkNotNullParameter(w0, "activity");
                Intent intent0 = new Intent(w0, HtmlEditorActivity.class);
                if(htmlItem0 != null) {
                    intent0.putExtra("data", htmlItem0);
                }
                return intent0;
            }
        }


        @Metadata(d1 = {"\u0000\u001D\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0003\u001A\u00020\u00022\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/kakao/keditor/plugin/pluginspec/html/HtmlPluginSpec$editorResultHandler$1", "Lcom/kakao/keditor/plugin/EditorResultHandler;", "", "resultCode", "Landroid/content/Intent;", "data", "Lkotlin/L;", "onEditorResult", "(ILandroid/content/Intent;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
        public final class com.kakao.keditor.plugin.pluginspec.html.HtmlPluginSpec.editorResultHandler.1 implements EditorResultHandler {
            public com.kakao.keditor.plugin.pluginspec.html.HtmlPluginSpec.editorResultHandler.1() {
                super();
            }

            @Override  // com.kakao.keditor.plugin.EditorResultHandler
            public void onEditorResult(int v, Intent intent0) {
                if(v != -1) {
                    return;
                }
                if(intent0 != null) {
                    HtmlItem htmlItem0 = (HtmlItem)IntentKt.getSerializableExtraCompat(intent0, "data", HtmlItem.class);
                    if(htmlItem0 != null) {
                        if(intent0.getBooleanExtra("is_edit_flag", false)) {
                            ReplaceItems viewRequest$ReplaceItems0 = new ReplaceItems(0, f0.listOf(htmlItem0), 0, false, 13, null);
                            KeEvent.INSTANCE.postInScope(viewRequest$ReplaceItems0);
                            return;
                        }
                        AddKeditorItems viewRequest$AddKeditorItems0 = new AddKeditorItems(f0.listOf(htmlItem0), 0, false, false, 14, null);
                        KeEvent.INSTANCE.postInScope(viewRequest$AddKeditorItems0);
                    }
                }
            }
        }

    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public boolean addToolbarOverlayMenu() {
        return this.addToolbarOverlayMenu;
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
            RootItemSpec rootItemSpec0 = itemSpecs0.byType("html");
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

    public final boolean getAddToolbarOverlayMenu() {
        return this.addToolbarOverlayMenu;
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

    @Override  // com.kakao.keditor.plugin.EditorSupporter
    public EditorOpener getEditorOpener() {
        return this.editorOpener;
    }

    @Override  // com.kakao.keditor.plugin.EditorSupporter
    public int getEditorRequestCode() {
        return this.editorRequestCode == -1 ? DefaultImpls.pluginId$default(this, 0, 1, null) : this.editorRequestCode;
    }

    @Override  // com.kakao.keditor.plugin.EditorSupporter
    public EditorResultHandler getEditorResultHandler() {
        return this.editorResultHandler;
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

    @Override  // com.kakao.keditor.plugin.ActivityResultHandler
    public void onActivityResult(int v, int v1, Intent intent0) {
        com.kakao.keditor.plugin.ActivityResultHandler.DefaultImpls.onActivityResult(this, v, v1, intent0);
    }

    @Override  // com.kakao.keditor.plugin.ActivityResultHandler
    public L onEditorActivityResult(EditorSupporter editorSupporter0, int v, Intent intent0) {
        return com.kakao.keditor.plugin.ActivityResultHandler.DefaultImpls.onEditorActivityResult(this, editorSupporter0, v, intent0);
    }

    @Override  // com.kakao.keditor.plugin.ActivityResultHandler
    public L onPickerActivityResult(PickerSupporter pickerSupporter0, int v, Intent intent0) {
        return com.kakao.keditor.plugin.ActivityResultHandler.DefaultImpls.onPickerActivityResult(this, pickerSupporter0, v, intent0);
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.RequestHandler
    public void onRequest(PluginSpecRequest pluginSpecRequest0) {
        A.checkNotNullParameter(pluginSpecRequest0, "request");
        if(pluginSpecRequest0 instanceof EditKeditorItem) {
            Activity activity0 = this.findActivity();
            if(activity0 != null) {
                KeditorItem keditorItem0 = ((EditKeditorItem)pluginSpecRequest0).getItem();
                A.checkNotNull(keditorItem0, "null cannot be cast to non-null type com.kakao.keditor.plugin.itemspec.html.HtmlItem");
                com.kakao.keditor.plugin.EditorSupporter.DefaultImpls.openEditor$default(this, activity0, null, ((HtmlItem)keditorItem0), 2, null);
            }
        }
    }

    @Override  // com.kakao.keditor.plugin.EditorSupporter
    public void openEditor(Activity activity0, EventFlow eventFlow0, KeditorItem keditorItem0) {
        this.openEditor(activity0, eventFlow0, ((HtmlItem)keditorItem0));
    }

    public void openEditor(Activity activity0, EventFlow eventFlow0, HtmlItem htmlItem0) {
        com.kakao.keditor.plugin.EditorSupporter.DefaultImpls.openEditor(this, activity0, eventFlow0, htmlItem0);
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public int pluginId(int v) {
        return DefaultImpls.pluginId(this, v);
    }

    @Override  // com.kakao.keditor.plugin.ActivityResultHandler
    public void registerForActivityResult(w w0) {
        com.kakao.keditor.plugin.ActivityResultHandler.DefaultImpls.registerForActivityResult(this, w0);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public void renderEditTextScrollToOffset(KeditorEditText keditorEditText0, int v) {
        DefaultImpls.renderEditTextScrollToOffset(this, keditorEditText0, v);
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public void runIconClick() {
        Activity activity0 = this.findActivity();
        if(activity0 != null) {
            com.kakao.keditor.plugin.EditorSupporter.DefaultImpls.openEditor$default(this, activity0, null, null, 2, null);
        }
        Keditor.clickEvent$default(Keditor.INSTANCE, "moremenu", "html", null, 4, null);
    }

    public final void setAddToolbarOverlayMenu(boolean z) {
        this.addToolbarOverlayMenu = z;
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

    @Override  // com.kakao.keditor.plugin.EditorSupporter
    public void setEditorOpener(EditorOpener editorOpener0) {
        this.editorOpener = editorOpener0;
    }

    @Override  // com.kakao.keditor.plugin.EditorSupporter
    public void setEditorRequestCode(int v) {
        this.editorRequestCode = v;
    }

    @Override  // com.kakao.keditor.plugin.EditorSupporter
    public void setEditorResultHandler(EditorResultHandler editorResultHandler0) {
        this.editorResultHandler = editorResultHandler0;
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

