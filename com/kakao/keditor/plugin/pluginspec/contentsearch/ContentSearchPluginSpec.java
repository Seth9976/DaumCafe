package com.kakao.keditor.plugin.pluginspec.contentsearch;

import U7.l;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.z1;
import com.google.gson.e;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.KeditorView;
import com.kakao.keditor.cdm.CDM.Item;
import com.kakao.keditor.delegate.JsonConverterKt;
import com.kakao.keditor.event.EventFlow;
import com.kakao.keditor.exception.MissingJsonConverterException;
import com.kakao.keditor.plugin.ActivityResultHandler;
import com.kakao.keditor.plugin.EditorSupporter;
import com.kakao.keditor.plugin.KeditorPluginType;
import com.kakao.keditor.plugin.PickerOpener.IntentLauncher;
import com.kakao.keditor.plugin.PickerOpener;
import com.kakao.keditor.plugin.PickerResultHandler;
import com.kakao.keditor.plugin.PickerSupporter;
import com.kakao.keditor.plugin.R.drawable;
import com.kakao.keditor.plugin.R.id;
import com.kakao.keditor.plugin.R.string;
import com.kakao.keditor.plugin.attrs.Alignment;
import com.kakao.keditor.plugin.attrs.AlignmentType.Others;
import com.kakao.keditor.plugin.itemspec.ItemSpecs;
import com.kakao.keditor.plugin.itemspec.contentsearch.ContentSearchItem;
import com.kakao.keditor.plugin.itemspec.contentsearch.ContentSearchType;
import com.kakao.keditor.plugin.itemspec.contentsearch.attrs.Kind.Companion;
import com.kakao.keditor.plugin.itemspec.contentsearch.attrs.Kind;
import com.kakao.keditor.plugin.itemspec.unsupport.UnSupportedItem;
import com.kakao.keditor.plugin.pluginspec.PluginSpec.DefaultImpls;
import com.kakao.keditor.plugin.pluginspec.PluginSpec;
import com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlayMenuItem;
import com.kakao.keditor.util.eventbus.KeEvent;
import com.kakao.keditor.util.eventbus.PluginSpecRequest.ConvertContentSearchToVideo;
import com.kakao.keditor.util.eventbus.PluginSpecRequest;
import com.kakao.keditor.util.eventbus.ViewRequest.AddKeditorItems;
import com.kakao.keditor.widget.KeditorEditText;
import com.squareup.moshi.e0;
import com.squareup.moshi.h0;
import f7.d;
import java.util.List;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.f0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import l.w;

@KeditorPluginType(type = "contentSearch")
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007\u00A2\u0006\u0004\b\u0004\u0010\u0005J\u000F\u0010\u0007\u001A\u00020\u0006H\u0016\u00A2\u0006\u0004\b\u0007\u0010\u0005J+\u0010\u000F\u001A\u00020\u000E2\u0012\u0010\u000B\u001A\u000E\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\r\u001A\u00020\fH\u0002\u00A2\u0006\u0004\b\u000F\u0010\u0010R\"\u0010\u0012\u001A\u00020\u00118\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001A\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010\u0019\u001A\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00188\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\u0019\u0010\u001A\u001A\u0004\b\u001B\u0010\u001C\"\u0004\b\u001D\u0010\u001ER$\u0010 \u001A\u0004\u0018\u00010\u001F8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b \u0010!\u001A\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010&\u001A\u0004\u0018\u00010\u00118\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b&\u0010\'\u001A\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010,\u001A\u0004\u0018\u00010\u00118\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b,\u0010\'\u001A\u0004\b-\u0010)\"\u0004\b.\u0010+R$\u00100\u001A\u0004\u0018\u00010/8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b0\u00101\u001A\u0004\b2\u00103\"\u0004\b4\u00105R$\u00107\u001A\u0004\u0018\u0001068\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b7\u00108\u001A\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010>\u001A\u00020=8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b>\u0010?\u001A\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010D\u001A\u00020\t8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bD\u0010E\u001A\u0004\bF\u0010G\"\u0004\bH\u0010IR(\u0010K\u001A\b\u0012\u0004\u0012\u00020J0\u00188\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bK\u0010\u001A\u001A\u0004\bL\u0010\u001C\"\u0004\bM\u0010\u001ER\"\u0010N\u001A\u00020\u00118V@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bN\u0010\u0013\u001A\u0004\bO\u0010\u0015\"\u0004\bP\u0010\u0017R$\u0010R\u001A\u0004\u0018\u00010Q8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bR\u0010S\u001A\u0004\bT\u0010U\"\u0004\bV\u0010WR$\u0010Y\u001A\u0004\u0018\u00010X8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bY\u0010Z\u001A\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u0014\u0010`\u001A\u00020\t8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b_\u0010G\u00A8\u0006a"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/contentsearch/ContentSearchPluginSpec;", "Lcom/kakao/keditor/plugin/pluginspec/PluginSpec;", "Lcom/kakao/keditor/plugin/PickerSupporter;", "Lcom/kakao/keditor/plugin/ActivityResultHandler;", "<init>", "()V", "Lkotlin/L;", "runIconClick", "", "", "", "attribute", "Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind;", "kind", "Lcom/kakao/keditor/plugin/itemspec/contentsearch/ContentSearchItem;", "toContentSearchItem", "(Ljava/util/Map;Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind;)Lcom/kakao/keditor/plugin/itemspec/contentsearch/ContentSearchItem;", "", "editorId", "I", "getEditorId", "()I", "setEditorId", "(I)V", "", "itemSpecKeys", "Ljava/util/List;", "getItemSpecKeys", "()Ljava/util/List;", "setItemSpecKeys", "(Ljava/util/List;)V", "Landroid/view/View;", "contextMenuIcon", "Landroid/view/View;", "getContextMenuIcon", "()Landroid/view/View;", "setContextMenuIcon", "(Landroid/view/View;)V", "contextMenuResource", "Ljava/lang/Integer;", "getContextMenuResource", "()Ljava/lang/Integer;", "setContextMenuResource", "(Ljava/lang/Integer;)V", "contextMenuDescription", "getContextMenuDescription", "setContextMenuDescription", "Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "itemSpecs", "Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "getItemSpecs", "()Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "setItemSpecs", "(Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;)V", "Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;", "toolbarOverlayMenuItem", "Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;", "getToolbarOverlayMenuItem", "()Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;", "setToolbarOverlayMenuItem", "(Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;)V", "Lcom/kakao/keditor/plugin/pluginspec/contentsearch/ContentSearchPhase;", "phase", "Lcom/kakao/keditor/plugin/pluginspec/contentsearch/ContentSearchPhase;", "getPhase", "()Lcom/kakao/keditor/plugin/pluginspec/contentsearch/ContentSearchPhase;", "setPhase", "(Lcom/kakao/keditor/plugin/pluginspec/contentsearch/ContentSearchPhase;)V", "serviceType", "Ljava/lang/String;", "getServiceType", "()Ljava/lang/String;", "setServiceType", "(Ljava/lang/String;)V", "Lcom/kakao/keditor/plugin/itemspec/contentsearch/ContentSearchType;", "contentTypeList", "getContentTypeList", "setContentTypeList", "pickerRequestCode", "getPickerRequestCode", "setPickerRequestCode", "Lcom/kakao/keditor/plugin/PickerOpener;", "pickerOpener", "Lcom/kakao/keditor/plugin/PickerOpener;", "getPickerOpener", "()Lcom/kakao/keditor/plugin/PickerOpener;", "setPickerOpener", "(Lcom/kakao/keditor/plugin/PickerOpener;)V", "Lcom/kakao/keditor/plugin/PickerResultHandler;", "pickerResultHandler", "Lcom/kakao/keditor/plugin/PickerResultHandler;", "getPickerResultHandler", "()Lcom/kakao/keditor/plugin/PickerResultHandler;", "setPickerResultHandler", "(Lcom/kakao/keditor/plugin/PickerResultHandler;)V", "getContentType", "contentType", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ContentSearchPluginSpec implements ActivityResultHandler, PickerSupporter, PluginSpec {
    private List contentTypeList;
    private Integer contextMenuDescription;
    private View contextMenuIcon;
    private Integer contextMenuResource;
    private int editorId;
    private List itemSpecKeys;
    private ItemSpecs itemSpecs;
    private ContentSearchPhase phase;
    private PickerOpener pickerOpener;
    private int pickerRequestCode;
    private PickerResultHandler pickerResultHandler;
    private String serviceType;
    private ToolbarOverlayMenuItem toolbarOverlayMenuItem;

    public ContentSearchPluginSpec() {
        super();
        this.itemSpecKeys = f0.listOf("contentSearch");
        this.toolbarOverlayMenuItem = new ToolbarOverlayMenuItem(id.ke_overlay_content_search, drawable.ke_toolbar_btn_menu_item_content_search, string.cd_add_content_search, string.plugin_more_content_search, null, 16, null);
        this.phase = ContentSearchPhase.PRODUCTION;
        Object object0 = Keditor.INSTANCE.getConfig().get("kakao_tv_service_name");
        String s = null;
        if(!(object0 instanceof String)) {
            object0 = null;
        }
        if(((String)object0) != null) {
            s = (String)object0;
        }
        if(s == null) {
            s = "";
        }
        this.serviceType = s;
        this.contentTypeList = ContentSearchType.Companion.all();
        this.pickerRequestCode = -1;
        this.pickerOpener = new IntentLauncher() {
            {
                ContentSearchPluginSpec.this = contentSearchPluginSpec0;
                super();
            }

            @Override  // com.kakao.keditor.plugin.PickerOpener$IntentLauncher
            public Intent getPickerIntent(w w0) {
                A.checkNotNullParameter(w0, "activity");
                Intent intent0 = new Intent(w0, ContentSearchActivity.class);
                intent0.putExtra("phase", ContentSearchPluginSpec.this.getPhase());
                intent0.putExtra("serviceType", ContentSearchPluginSpec.this.getServiceType());
                intent0.putExtra("contentType", ContentSearchPluginSpec.access$getContentType(ContentSearchPluginSpec.this));
                return intent0;
            }
        };
        this.pickerResultHandler = new PickerResultHandler() {
            {
                ContentSearchPluginSpec.this = contentSearchPluginSpec0;
                super();
            }

            @Override  // com.kakao.keditor.plugin.PickerResultHandler
            public void onPickerResult(int v, Intent intent0) {
                Object object0;
                if(v != -1) {
                    return;
                }
                if(intent0 != null) {
                    String s = intent0.getStringExtra("cdmItemJson");
                    if(s != null) {
                        Class class0 = JsonConverterKt.jsonConverterClass();
                        boolean z = A.areEqual(class0, h0.class);
                        Class class1 = Item.class;
                        if(z) {
                            object0 = new e0().add(new d()).build().adapter(class1).fromJson(s);
                        }
                        else {
                            if(!A.areEqual(class0, com.google.gson.d.class)) {
                                throw new MissingJsonConverterException();
                            }
                            object0 = new e().create().fromJson(s, class1);
                        }
                        if(((Item)object0) != null) {
                            ContentSearchPluginSpec contentSearchPluginSpec0 = ContentSearchPluginSpec.this;
                            Map map0 = ((Item)object0).getAttribute();
                            A.checkNotNull(map0);
                            if(A.areEqual(((Item)object0).getType(), "contentSearch")) {
                                Companion kind$Companion0 = Kind.Companion;
                                Object object1 = map0.get("kind");
                                A.checkNotNull(object1);
                                if(kind$Companion0.byNameText(object1.toString()) != null) {
                                    Object object2 = map0.get("kind");
                                    A.checkNotNull(object2);
                                    Kind kind0 = kind$Companion0.byNameText(object2.toString());
                                    A.checkNotNull(kind0);
                                    AddKeditorItems viewRequest$AddKeditorItems0 = new AddKeditorItems(f0.listOf(ContentSearchPluginSpec.access$toContentSearchItem(contentSearchPluginSpec0, map0, kind0)), 0, false, false, 14, null);
                                    KeEvent.INSTANCE.postInScope(viewRequest$AddKeditorItems0);
                                    return;
                                }
                            }
                            if(A.areEqual(((Item)object0).getType(), "video") && contentSearchPluginSpec0.hasItemSpec("video")) {
                                ConvertContentSearchToVideo pluginSpecRequest$ConvertContentSearchToVideo0 = new ConvertContentSearchToVideo(0, map0, 1, null);
                                KeEvent.INSTANCE.postInScope(pluginSpecRequest$ConvertContentSearchToVideo0);
                                return;
                            }
                            AddKeditorItems viewRequest$AddKeditorItems1 = new AddKeditorItems(f0.listOf(new UnSupportedItem(((Item)object0))), 0, false, false, 14, null);
                            KeEvent.INSTANCE.postInScope(viewRequest$AddKeditorItems1);
                        }
                    }
                }
            }
        };
    }

    public static final String access$getContentType(ContentSearchPluginSpec contentSearchPluginSpec0) {
        return contentSearchPluginSpec0.getContentType();
    }

    public static final ContentSearchItem access$toContentSearchItem(ContentSearchPluginSpec contentSearchPluginSpec0, Map map0, Kind kind0) {
        return contentSearchPluginSpec0.toContentSearchItem(map0, kind0);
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

    private final String getContentType() {
        List list0 = s0.toMutableList(this.contentTypeList);
        if(list0.isEmpty()) {
            list0.addAll(ContentSearchType.Companion.all());
        }
        ContentSearchType contentSearchType0 = ContentSearchType.VIDEO;
        if((list0.contains(contentSearchType0) & (!this.hasItemSpec("video") | (this.serviceType.length() == 0 ? 1 : 0))) != 0) {
            list0.remove(contentSearchType0);
        }
        return s0.joinToString$default(list0, ",", null, null, 0, null, com.kakao.keditor.plugin.pluginspec.contentsearch.ContentSearchPluginSpec.contentType.2.INSTANCE, 30, null);

        @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/kakao/keditor/plugin/itemspec/contentsearch/ContentSearchType;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.keditor.plugin.pluginspec.contentsearch.ContentSearchPluginSpec.contentType.2 extends Lambda implements l {
            public static final com.kakao.keditor.plugin.pluginspec.contentsearch.ContentSearchPluginSpec.contentType.2 INSTANCE;

            static {
                com.kakao.keditor.plugin.pluginspec.contentsearch.ContentSearchPluginSpec.contentType.2.INSTANCE = new com.kakao.keditor.plugin.pluginspec.contentsearch.ContentSearchPluginSpec.contentType.2();
            }

            public com.kakao.keditor.plugin.pluginspec.contentsearch.ContentSearchPluginSpec.contentType.2() {
                super(1);
            }

            public final CharSequence invoke(ContentSearchType contentSearchType0) {
                A.checkNotNullParameter(contentSearchType0, "it");
                return contentSearchType0.getValue();
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((ContentSearchType)object0));
            }
        }

    }

    public final List getContentTypeList() {
        return this.contentTypeList;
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

    public final ContentSearchPhase getPhase() {
        return this.phase;
    }

    @Override  // com.kakao.keditor.plugin.PickerSupporter
    public PickerOpener getPickerOpener() {
        return this.pickerOpener;
    }

    @Override  // com.kakao.keditor.plugin.PickerSupporter
    public int getPickerRequestCode() {
        return this.pickerRequestCode == -1 ? DefaultImpls.pluginId$default(this, 0, 1, null) : this.pickerRequestCode;
    }

    @Override  // com.kakao.keditor.plugin.PickerSupporter
    public PickerResultHandler getPickerResultHandler() {
        return this.pickerResultHandler;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public Integer getPosition(View view0) {
        return DefaultImpls.getPosition(this, view0);
    }

    public final String getServiceType() {
        return this.serviceType;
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
        DefaultImpls.onRequest(this, pluginSpecRequest0);
    }

    @Override  // com.kakao.keditor.plugin.PickerSupporter
    public void openPicker(Activity activity0, EventFlow eventFlow0) {
        com.kakao.keditor.plugin.PickerSupporter.DefaultImpls.openPicker(this, activity0, eventFlow0);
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
            com.kakao.keditor.plugin.PickerSupporter.DefaultImpls.openPicker$default(this, activity0, null, 2, null);
        }
        Keditor.clickEvent$default(Keditor.INSTANCE, "moremenu", "contentSearch", null, 4, null);
    }

    public final void setContentTypeList(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.contentTypeList = list0;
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

    public final void setPhase(ContentSearchPhase contentSearchPhase0) {
        A.checkNotNullParameter(contentSearchPhase0, "<set-?>");
        this.phase = contentSearchPhase0;
    }

    @Override  // com.kakao.keditor.plugin.PickerSupporter
    public void setPickerOpener(PickerOpener pickerOpener0) {
        this.pickerOpener = pickerOpener0;
    }

    @Override  // com.kakao.keditor.plugin.PickerSupporter
    public void setPickerRequestCode(int v) {
        this.pickerRequestCode = v;
    }

    @Override  // com.kakao.keditor.plugin.PickerSupporter
    public void setPickerResultHandler(PickerResultHandler pickerResultHandler0) {
        this.pickerResultHandler = pickerResultHandler0;
    }

    public final void setServiceType(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.serviceType = s;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public void setToolbarOverlayMenuItem(ToolbarOverlayMenuItem toolbarOverlayMenuItem0) {
        this.toolbarOverlayMenuItem = toolbarOverlayMenuItem0;
    }

    private final ContentSearchItem toContentSearchItem(Map map0, Kind kind0) {
        Object object0 = map0.get("align");
        A.checkNotNull(object0);
        Alignment alignment0 = Alignment.Companion.byNameText(object0.toString(), Others.INSTANCE);
        Object object1 = map0.get("data");
        A.checkNotNull(object1);
        return new ContentSearchItem(kind0, alignment0, ((Map)object1));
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

