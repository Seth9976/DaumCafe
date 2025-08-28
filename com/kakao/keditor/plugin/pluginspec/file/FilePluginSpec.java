package com.kakao.keditor.plugin.pluginspec.file;

import U7.l;
import android.app.Activity;
import android.content.ClipData;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.net.Uri;
import android.view.View;
import androidx.activity.result.f;
import androidx.recyclerview.widget.z1;
import com.google.common.base.z;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.KeditorView;
import com.kakao.keditor.R.string;
import com.kakao.keditor.event.EventFlow;
import com.kakao.keditor.plugin.ActivityResultHandler;
import com.kakao.keditor.plugin.EditorSupporter;
import com.kakao.keditor.plugin.KeditorPluginType;
import com.kakao.keditor.plugin.PickerOpener.IntentLauncher;
import com.kakao.keditor.plugin.PickerOpener;
import com.kakao.keditor.plugin.PickerResultHandler;
import com.kakao.keditor.plugin.PickerSupporter;
import com.kakao.keditor.plugin.R.drawable;
import com.kakao.keditor.plugin.R.id;
import com.kakao.keditor.plugin.itemspec.ItemSpecs;
import com.kakao.keditor.plugin.itemspec.file.FileItem;
import com.kakao.keditor.plugin.pluginspec.PluginSpec.DefaultImpls;
import com.kakao.keditor.plugin.pluginspec.PluginSpec;
import com.kakao.keditor.standard.KeditorStandardKt;
import com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlayMenuItem;
import com.kakao.keditor.util.eventbus.KeEvent;
import com.kakao.keditor.util.eventbus.PluginSpecRequest;
import com.kakao.keditor.util.eventbus.ViewRequest.AddKeditorItems;
import com.kakao.keditor.widget.KeditorEditText;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.f0;
import kotlin.io.c;
import kotlin.jvm.internal.A;
import l.w;

@KeditorPluginType(type = "file")
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007\u00A2\u0006\u0004\b\u0004\u0010\u0005J\u000F\u0010\u0007\u001A\u00020\u0006H\u0016\u00A2\u0006\u0004\b\u0007\u0010\u0005J\u001B\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u000B0\n2\u0006\u0010\t\u001A\u00020\b\u00A2\u0006\u0004\b\f\u0010\rJ\'\u0010\u0011\u001A\u00020\u00062\u0018\u0010\u0010\u001A\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000B0\u000F\u0012\u0004\u0012\u00020\u00060\u000E\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u001B\u0010\u0014\u001A\u00020\u00062\f\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u000B0\u000F\u00A2\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001A\u0004\u0018\u00010\u000B2\u0006\u0010\u0017\u001A\u00020\u0016H\u0002\u00A2\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u001B\u001A\u00020\u001A8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\u001B\u0010\u001C\u001A\u0004\b\u001D\u0010\u001E\"\u0004\b\u001F\u0010 R*\u0010\"\u001A\n\u0012\u0004\u0012\u00020!\u0018\u00010\u000F8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\"\u0010#\u001A\u0004\b$\u0010%\"\u0004\b&\u0010\u0015R$\u0010(\u001A\u0004\u0018\u00010\'8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b(\u0010)\u001A\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u0010.\u001A\u0004\u0018\u00010\u001A8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b.\u0010/\u001A\u0004\b0\u00101\"\u0004\b2\u00103R$\u00104\u001A\u0004\u0018\u00010\u001A8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b4\u0010/\u001A\u0004\b5\u00101\"\u0004\b6\u00103R$\u00108\u001A\u0004\u0018\u0001078\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b8\u00109\u001A\u0004\b:\u0010;\"\u0004\b<\u0010=R$\u0010?\u001A\u0004\u0018\u00010>8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b?\u0010@\u001A\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010E\u001A\u00020\u001A8V@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bE\u0010\u001C\u001A\u0004\bF\u0010\u001E\"\u0004\bG\u0010 R$\u0010I\u001A\u0004\u0018\u00010H8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bI\u0010J\u001A\u0004\bK\u0010L\"\u0004\bM\u0010NR$\u0010P\u001A\u0004\u0018\u00010O8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bP\u0010Q\u001A\u0004\bR\u0010S\"\u0004\bT\u0010U\u00A8\u0006V"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/file/FilePluginSpec;", "Lcom/kakao/keditor/plugin/pluginspec/PluginSpec;", "Lcom/kakao/keditor/plugin/PickerSupporter;", "Lcom/kakao/keditor/plugin/ActivityResultHandler;", "<init>", "()V", "Lkotlin/L;", "runIconClick", "Landroid/content/Intent;", "intent", "", "Lcom/kakao/keditor/plugin/itemspec/file/FileItem;", "getItemsByIntent", "(Landroid/content/Intent;)Ljava/util/List;", "Lkotlin/Function1;", "", "callback", "withAttachedFiles", "(LU7/l;)V", "items", "requestAddFileItems", "(Ljava/util/List;)V", "Landroid/net/Uri;", "uri", "getFile", "(Landroid/net/Uri;)Lcom/kakao/keditor/plugin/itemspec/file/FileItem;", "", "editorId", "I", "getEditorId", "()I", "setEditorId", "(I)V", "", "itemSpecKeys", "Ljava/util/List;", "getItemSpecKeys", "()Ljava/util/List;", "setItemSpecKeys", "Landroid/view/View;", "contextMenuIcon", "Landroid/view/View;", "getContextMenuIcon", "()Landroid/view/View;", "setContextMenuIcon", "(Landroid/view/View;)V", "contextMenuResource", "Ljava/lang/Integer;", "getContextMenuResource", "()Ljava/lang/Integer;", "setContextMenuResource", "(Ljava/lang/Integer;)V", "contextMenuDescription", "getContextMenuDescription", "setContextMenuDescription", "Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "itemSpecs", "Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "getItemSpecs", "()Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "setItemSpecs", "(Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;)V", "Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;", "toolbarOverlayMenuItem", "Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;", "getToolbarOverlayMenuItem", "()Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;", "setToolbarOverlayMenuItem", "(Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;)V", "pickerRequestCode", "getPickerRequestCode", "setPickerRequestCode", "Lcom/kakao/keditor/plugin/PickerOpener;", "pickerOpener", "Lcom/kakao/keditor/plugin/PickerOpener;", "getPickerOpener", "()Lcom/kakao/keditor/plugin/PickerOpener;", "setPickerOpener", "(Lcom/kakao/keditor/plugin/PickerOpener;)V", "Lcom/kakao/keditor/plugin/PickerResultHandler;", "pickerResultHandler", "Lcom/kakao/keditor/plugin/PickerResultHandler;", "getPickerResultHandler", "()Lcom/kakao/keditor/plugin/PickerResultHandler;", "setPickerResultHandler", "(Lcom/kakao/keditor/plugin/PickerResultHandler;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class FilePluginSpec implements ActivityResultHandler, PickerSupporter, PluginSpec {
    private Integer contextMenuDescription;
    private View contextMenuIcon;
    private Integer contextMenuResource;
    private int editorId;
    private List itemSpecKeys;
    private ItemSpecs itemSpecs;
    private PickerOpener pickerOpener;
    private int pickerRequestCode;
    private PickerResultHandler pickerResultHandler;
    private ToolbarOverlayMenuItem toolbarOverlayMenuItem;

    public FilePluginSpec() {
        super();
        this.itemSpecKeys = f0.listOf("file");
        this.toolbarOverlayMenuItem = new ToolbarOverlayMenuItem(id.ke_overlay_file, drawable.ke_toolbar_btn_menu_item_file, string.cd_add_file, string.plugin_more_attach_file, null, 16, null);
        this.pickerRequestCode = -1;
        this.pickerOpener = new IntentLauncher() {
            {
                FilePluginSpec.this = filePluginSpec0;
                super();
            }

            @Override  // com.kakao.keditor.plugin.PickerOpener$IntentLauncher
            public Intent getPickerIntent(w w0) {
                Boolean boolean1;
                A.checkNotNullParameter(w0, "activity");
                Intent intent0 = new Intent("android.intent.action.GET_CONTENT");
                intent0.setType("*/*");
                Keditor keditor0 = Keditor.INSTANCE;
                Integer integer0 = FilePluginSpec.this.getEditorId();
                Boolean boolean0 = Boolean.FALSE;
                Object object0 = null;
                if(KeditorStandardKt.getOr(keditor0.getLocalConfigs(), integer0, null) == null || !((Map)z.h(keditor0, integer0)).containsKey("file_multi_select_enabled")) {
                    Object object2 = keditor0.getConfig().get("file_multi_select_enabled");
                    if(object2 instanceof Boolean) {
                        object0 = object2;
                    }
                }
                else {
                    Object object1 = ((Map)z.h(keditor0, integer0)).get("file_multi_select_enabled");
                    if(object1 instanceof Boolean) {
                        object0 = object1;
                    }
                }
                boolean1 = (Boolean)object0;
                if(boolean1 != null) {
                    boolean0 = boolean1;
                }
                if(A.areEqual(boolean0, Boolean.TRUE)) {
                    intent0.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                }
                Intent intent1 = Intent.createChooser(intent0, keditor0.getContext().getString(com.kakao.keditor.plugin.R.string.cd_add_file));
                A.checkNotNullExpressionValue(intent1, "createChooser(...)");
                return intent1;
            }
        };
        this.pickerResultHandler = new PickerResultHandler() {
            {
                FilePluginSpec.this = filePluginSpec0;
                super();
            }

            @Override  // com.kakao.keditor.plugin.PickerResultHandler
            public void onPickerResult(int v, Intent intent0) {
                if(v != -1) {
                    return;
                }
                if(intent0 == null) {
                    return;
                }
                AddKeditorItems viewRequest$AddKeditorItems0 = new AddKeditorItems(FilePluginSpec.this.getItemsByIntent(intent0), 0, false, false, 14, null);
                KeEvent.INSTANCE.postInScope(viewRequest$AddKeditorItems0);
            }
        };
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

    private final FileItem getFile(Uri uri0) {
        FileItem fileItem0;
        Cursor cursor0;
        try {
            cursor0 = Keditor.INSTANCE.getContext().getContentResolver().query(uri0, new String[]{"_display_name", "_size", "mime_type"}, null, null, null);
            if(cursor0 != null) {
                goto label_2;
            }
        }
        catch(Exception unused_ex) {
        }
        return null;
        try {
        label_2:
            cursor0.moveToFirst();
            ContentValues contentValues0 = new ContentValues();
            DatabaseUtils.cursorRowToContentValues(cursor0, contentValues0);
            fileItem0 = new FileItem();
            String s = uri0.toString();
            A.checkNotNullExpressionValue(s, "toString(...)");
            fileItem0.setSrc(s);
            String s1 = contentValues0.getAsString("_display_name");
            A.checkNotNullExpressionValue(s1, "getAsString(...)");
            fileItem0.setName(s1);
            Long long0 = contentValues0.getAsLong("_size");
            A.checkNotNullExpressionValue(long0, "getAsLong(...)");
            fileItem0.setSize(long0.longValue());
            String s2 = contentValues0.getAsString("mime_type");
            if(s2 == null) {
                s2 = "";
            }
            fileItem0.setMimeType(s2);
            goto label_25;
        }
        catch(Throwable throwable0) {
        }
        try {
            throw throwable0;
        }
        catch(Throwable throwable1) {
            try {
                c.closeFinally(cursor0, throwable0);
                throw throwable1;
            label_25:
                c.closeFinally(cursor0, null);
                return fileItem0;
            }
            catch(Exception unused_ex) {
            }
        }
        return null;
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

    public final List getItemsByIntent(Intent intent0) {
        A.checkNotNullParameter(intent0, "intent");
        List list0 = new ArrayList();
        Uri uri0 = intent0.getData();
        ClipData clipData0 = intent0.getClipData();
        if(clipData0 != null) {
            int v = clipData0.getItemCount();
            for(int v1 = 0; v1 < v; ++v1) {
                Uri uri1 = clipData0.getItemAt(v1).getUri();
                if(uri1 != null) {
                    FileItem fileItem0 = this.getFile(uri1);
                    if(fileItem0 != null) {
                        list0.add(fileItem0);
                    }
                }
            }
            return list0;
        }
        if(uri0 != null) {
            FileItem fileItem1 = this.getFile(uri0);
            if(fileItem1 != null) {
                list0.add(fileItem1);
            }
        }
        return list0;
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

    public final void requestAddFileItems(List list0) {
        A.checkNotNullParameter(list0, "items");
        AddKeditorItems viewRequest$AddKeditorItems0 = new AddKeditorItems(list0, 0, false, false, 14, null);
        KeEvent.INSTANCE.postInScope(viewRequest$AddKeditorItems0);
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public void runIconClick() {
        Activity activity0 = this.findActivity();
        if(activity0 instanceof w && this.getPickerOpener() instanceof IntentLauncher) {
            PickerOpener pickerOpener0 = this.getPickerOpener();
            A.checkNotNull(pickerOpener0, "null cannot be cast to non-null type com.kakao.keditor.plugin.PickerOpener.IntentLauncher");
            Intent intent0 = ((IntentLauncher)pickerOpener0).getPickerIntent(((w)activity0));
            if(intent0 != null) {
                f f0 = ((IntentLauncher)pickerOpener0).getPickerResultLauncher();
                if(f0 != null) {
                    f0.launch(intent0);
                }
            }
        }
        Keditor.clickEvent$default(Keditor.INSTANCE, "moremenu", "file", null, 4, null);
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

    public final void withAttachedFiles(l l0) {
        A.checkNotNullParameter(l0, "callback");
        KeditorView keditorView0 = this.findKeditorView();
        if(keditorView0 != null) {
            keditorView0.getItems(new l() {
                final l $callback;

                {
                    this.$callback = l0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((List)object0));
                    return L.INSTANCE;
                }

                public final void invoke(List list0) {
                    A.checkNotNullParameter(list0, "it");
                    l l0 = this.$callback;
                    ArrayList arrayList0 = new ArrayList();
                    for(Object object0: list0) {
                        if(object0 instanceof FileItem) {
                            arrayList0.add(object0);
                        }
                    }
                    l0.invoke(arrayList0);
                }
            });
        }
    }
}

