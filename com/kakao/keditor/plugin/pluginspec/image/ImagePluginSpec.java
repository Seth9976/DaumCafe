package com.kakao.keditor.plugin.pluginspec.image;

import U7.l;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory.Options;
import android.graphics.BitmapFactory;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore.Images.Media;
import android.view.View;
import android.webkit.MimeTypeMap;
import androidx.recyclerview.widget.z1;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.KeditorView;
import com.kakao.keditor.event.EventFlow;
import com.kakao.keditor.media.MediaSupportKt;
import com.kakao.keditor.plugin.ActivityResultHandler;
import com.kakao.keditor.plugin.EditorOpener;
import com.kakao.keditor.plugin.EditorResultHandler;
import com.kakao.keditor.plugin.EditorSupporter;
import com.kakao.keditor.plugin.KeditorPluginType;
import com.kakao.keditor.plugin.PickerOpener.IntentLauncher;
import com.kakao.keditor.plugin.PickerOpener;
import com.kakao.keditor.plugin.PickerResultHandler;
import com.kakao.keditor.plugin.PickerSupporter;
import com.kakao.keditor.plugin.R.drawable;
import com.kakao.keditor.plugin.R.string;
import com.kakao.keditor.plugin.attrs.item.Location;
import com.kakao.keditor.plugin.itemspec.ItemSpecs;
import com.kakao.keditor.plugin.pluginspec.PluginSpec.DefaultImpls;
import com.kakao.keditor.plugin.pluginspec.PluginSpec;
import com.kakao.keditor.plugin.pluginspec.RequestHandler;
import com.kakao.keditor.plugin.pluginspec.imagegrid.OnPickerActivityResult;
import com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlayMenuItem;
import com.kakao.keditor.util.eventbus.KeEvent;
import com.kakao.keditor.util.eventbus.PluginSpecRequest.EditKeditorItem;
import com.kakao.keditor.util.eventbus.PluginSpecRequest.UpdateFocusedImageUri;
import com.kakao.keditor.util.eventbus.PluginSpecRequest;
import com.kakao.keditor.util.eventbus.ViewRequest.AddKeditorItems;
import com.kakao.keditor.util.eventbus.ViewRequest.GetFocusedItem;
import com.kakao.keditor.util.eventbus.ViewRequest.RefreshFocus;
import com.kakao.keditor.widget.KeditorEditText;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.f0;
import kotlin.io.c;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import l.w;

@KeditorPluginType(type = "image")
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u00032\u00020\u00052\u00020\u0006B\u0007\u00A2\u0006\u0004\b\u0007\u0010\bJ\u000F\u0010\n\u001A\u00020\tH\u0016\u00A2\u0006\u0004\b\n\u0010\bJ\'\u0010\u000F\u001A\u0004\u0018\u00010\t*\u00020\u00022\u0006\u0010\f\u001A\u00020\u000B2\b\u0010\u000E\u001A\u0004\u0018\u00010\rH\u0016\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u0011\u0010\u0012\u001A\u00020\u0004*\u00020\u0011\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001A\u00020\t2\u0006\u0010\u0015\u001A\u00020\u0014H\u0016\u00A2\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001A\u001A\u0010\u0012\u0004\u0012\u00020\u000B\u0012\u0004\u0012\u00020\u000B\u0018\u00010\u00192\u0006\u0010\u0018\u001A\u00020\u0011H\u0002\u00A2\u0006\u0004\b\u001A\u0010\u001BR\"\u0010\u001C\u001A\u00020\u000B8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\u001C\u0010\u001D\u001A\u0004\b\u001E\u0010\u001F\"\u0004\b \u0010!R*\u0010$\u001A\n\u0012\u0004\u0012\u00020#\u0018\u00010\"8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b$\u0010%\u001A\u0004\b&\u0010\'\"\u0004\b(\u0010)R$\u0010+\u001A\u0004\u0018\u00010*8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b+\u0010,\u001A\u0004\b-\u0010.\"\u0004\b/\u00100R$\u00101\u001A\u0004\u0018\u00010\u000B8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b1\u00102\u001A\u0004\b3\u00104\"\u0004\b5\u00106R$\u00107\u001A\u0004\u0018\u00010\u000B8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b7\u00102\u001A\u0004\b8\u00104\"\u0004\b9\u00106R$\u0010;\u001A\u0004\u0018\u00010:8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b;\u0010<\u001A\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010B\u001A\u0004\u0018\u00010A8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bB\u0010C\u001A\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010H\u001A\u00020\u000B8V@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bH\u0010\u001D\u001A\u0004\bI\u0010\u001F\"\u0004\bJ\u0010!R$\u0010L\u001A\u0004\u0018\u00010K8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bL\u0010M\u001A\u0004\bN\u0010O\"\u0004\bP\u0010QR$\u0010S\u001A\u0004\u0018\u00010R8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bS\u0010T\u001A\u0004\bU\u0010V\"\u0004\bW\u0010XR\"\u0010Y\u001A\u00020\u000B8V@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bY\u0010\u001D\u001A\u0004\bZ\u0010\u001F\"\u0004\b[\u0010!R*\u0010]\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\\8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b]\u0010^\u001A\u0004\b_\u0010`\"\u0004\ba\u0010bR$\u0010d\u001A\u0004\u0018\u00010c8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bd\u0010e\u001A\u0004\bf\u0010g\"\u0004\bh\u0010i\u00A8\u0006j"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/image/ImagePluginSpec;", "Lcom/kakao/keditor/plugin/pluginspec/PluginSpec;", "Lcom/kakao/keditor/plugin/PickerSupporter;", "Lcom/kakao/keditor/plugin/EditorSupporter;", "Lcom/kakao/keditor/plugin/pluginspec/image/ImageItem;", "Lcom/kakao/keditor/plugin/ActivityResultHandler;", "Lcom/kakao/keditor/plugin/pluginspec/RequestHandler;", "<init>", "()V", "Lkotlin/L;", "runIconClick", "", "resultCode", "Landroid/content/Intent;", "data", "onPickerActivityResult", "(Lcom/kakao/keditor/plugin/PickerSupporter;ILandroid/content/Intent;)Lkotlin/L;", "Landroid/net/Uri;", "pathToItem", "(Landroid/net/Uri;)Lcom/kakao/keditor/plugin/pluginspec/image/ImageItem;", "Lcom/kakao/keditor/util/eventbus/PluginSpecRequest;", "request", "onRequest", "(Lcom/kakao/keditor/util/eventbus/PluginSpecRequest;)V", "uri", "Lkotlin/Pair;", "imageSize", "(Landroid/net/Uri;)Lkotlin/Pair;", "editorId", "I", "getEditorId", "()I", "setEditorId", "(I)V", "", "", "itemSpecKeys", "Ljava/util/List;", "getItemSpecKeys", "()Ljava/util/List;", "setItemSpecKeys", "(Ljava/util/List;)V", "Landroid/view/View;", "contextMenuIcon", "Landroid/view/View;", "getContextMenuIcon", "()Landroid/view/View;", "setContextMenuIcon", "(Landroid/view/View;)V", "contextMenuResource", "Ljava/lang/Integer;", "getContextMenuResource", "()Ljava/lang/Integer;", "setContextMenuResource", "(Ljava/lang/Integer;)V", "contextMenuDescription", "getContextMenuDescription", "setContextMenuDescription", "Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "itemSpecs", "Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "getItemSpecs", "()Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "setItemSpecs", "(Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;)V", "Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;", "toolbarOverlayMenuItem", "Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;", "getToolbarOverlayMenuItem", "()Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;", "setToolbarOverlayMenuItem", "(Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;)V", "pickerRequestCode", "getPickerRequestCode", "setPickerRequestCode", "Lcom/kakao/keditor/plugin/PickerOpener;", "pickerOpener", "Lcom/kakao/keditor/plugin/PickerOpener;", "getPickerOpener", "()Lcom/kakao/keditor/plugin/PickerOpener;", "setPickerOpener", "(Lcom/kakao/keditor/plugin/PickerOpener;)V", "Lcom/kakao/keditor/plugin/PickerResultHandler;", "pickerResultHandler", "Lcom/kakao/keditor/plugin/PickerResultHandler;", "getPickerResultHandler", "()Lcom/kakao/keditor/plugin/PickerResultHandler;", "setPickerResultHandler", "(Lcom/kakao/keditor/plugin/PickerResultHandler;)V", "editorRequestCode", "getEditorRequestCode", "setEditorRequestCode", "Lcom/kakao/keditor/plugin/EditorOpener;", "editorOpener", "Lcom/kakao/keditor/plugin/EditorOpener;", "getEditorOpener", "()Lcom/kakao/keditor/plugin/EditorOpener;", "setEditorOpener", "(Lcom/kakao/keditor/plugin/EditorOpener;)V", "Lcom/kakao/keditor/plugin/EditorResultHandler;", "editorResultHandler", "Lcom/kakao/keditor/plugin/EditorResultHandler;", "getEditorResultHandler", "()Lcom/kakao/keditor/plugin/EditorResultHandler;", "setEditorResultHandler", "(Lcom/kakao/keditor/plugin/EditorResultHandler;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ImagePluginSpec implements ActivityResultHandler, EditorSupporter, PickerSupporter, PluginSpec, RequestHandler {
    private Integer contextMenuDescription;
    private View contextMenuIcon;
    private Integer contextMenuResource;
    private int editorId;
    private EditorOpener editorOpener;
    private int editorRequestCode;
    private EditorResultHandler editorResultHandler;
    private List itemSpecKeys;
    private ItemSpecs itemSpecs;
    private PickerOpener pickerOpener;
    private int pickerRequestCode;
    private PickerResultHandler pickerResultHandler;
    private ToolbarOverlayMenuItem toolbarOverlayMenuItem;

    public ImagePluginSpec() {
        super();
        this.itemSpecKeys = f0.listOf("image");
        this.contextMenuResource = drawable.ke_toolbar_btn_image_menu_item;
        this.contextMenuDescription = string.cd_add_image;
        this.pickerRequestCode = -1;
        this.pickerOpener = new com.kakao.keditor.plugin.pluginspec.image.ImagePluginSpec.pickerOpener.1();
        this.pickerResultHandler = new PickerResultHandler() {
            {
                ImagePluginSpec.this = imagePluginSpec0;
                super();
            }

            @Override  // com.kakao.keditor.plugin.PickerResultHandler
            public void onPickerResult(int v, Intent intent0) {
                if(v != -1) {
                    return;
                }
                ArrayList arrayList0 = new ArrayList();
                Uri uri0 = null;
                ClipData clipData0 = intent0 == null ? null : intent0.getClipData();
                if(intent0 != null) {
                    uri0 = intent0.getData();
                }
                if(clipData0 != null) {
                    int v1 = clipData0.getItemCount();
                    for(int v2 = 0; v2 < v1; ++v2) {
                        Uri uri1 = clipData0.getItemAt(v2).getUri();
                        if(uri1 != null) {
                            ImagePluginSpec imagePluginSpec0 = ImagePluginSpec.this;
                            if(imagePluginSpec0.findActivity() != null) {
                                arrayList0.add(imagePluginSpec0.pathToItem(uri1));
                            }
                        }
                    }
                }
                else if(uri0 != null && ImagePluginSpec.this.findActivity() != null) {
                    arrayList0.add(ImagePluginSpec.this.pathToItem(uri0));
                }
                AddKeditorItems viewRequest$AddKeditorItems0 = new AddKeditorItems(arrayList0, 0, false, false, 14, null);
                KeEvent.INSTANCE.postInScope(viewRequest$AddKeditorItems0);
            }
        };
        this.editorRequestCode = -1;

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0003\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/kakao/keditor/plugin/pluginspec/image/ImagePluginSpec$pickerOpener$1", "Lcom/kakao/keditor/plugin/PickerOpener$IntentLauncher;", "Ll/w;", "activity", "Landroid/content/Intent;", "getPickerIntent", "(Ll/w;)Landroid/content/Intent;", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
        public final class com.kakao.keditor.plugin.pluginspec.image.ImagePluginSpec.pickerOpener.1 extends IntentLauncher {
            public com.kakao.keditor.plugin.pluginspec.image.ImagePluginSpec.pickerOpener.1() {
                super();
            }

            @Override  // com.kakao.keditor.plugin.PickerOpener$IntentLauncher
            public Intent getPickerIntent(w w0) {
                A.checkNotNullParameter(w0, "activity");
                Intent intent0 = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                intent0.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                intent0.setType("image/*");
                Intent intent1 = Intent.createChooser(intent0, Keditor.INSTANCE.getContext().getString(string.cd_add_image));
                A.checkNotNullExpressionValue(intent1, "createChooser(...)");
                return intent1;
            }
        }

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

    @Override  // com.kakao.keditor.plugin.EditorSupporter
    public EditorOpener getEditorOpener() {
        return this.editorOpener;
    }

    @Override  // com.kakao.keditor.plugin.EditorSupporter
    public int getEditorRequestCode() {
        int v = this.editorRequestCode;
        if(v == -1) {
            int v1 = this.getPickerRequestCode();
            KeditorView keditorView0 = this.findKeditorView();
            if(keditorView0 != null) {
                List list0 = keditorView0.activeAllPluginTypes();
                return list0 == null ? v1 + 1 : v1 + list0.size();
            }
            return v1 + 1;
        }
        return v;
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

    private final Pair imageSize(Uri uri0) {
        Pair pair0;
        Activity activity0 = this.findActivity();
        if(activity0 != null) {
            try {
                String s = uri0.toString();
                A.checkNotNullExpressionValue(s, "toString(...)");
                if(!N.startsWith$default(s, "content", false, 2, null)) {
                    BitmapFactory.Options bitmapFactory$Options0 = new BitmapFactory.Options();
                    bitmapFactory$Options0.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(uri0.toString(), bitmapFactory$Options0);
                    return MediaSupportKt.byOrientation(bitmapFactory$Options0, new ExifInterface(uri0.toString()));
                }
                ParcelFileDescriptor parcelFileDescriptor0 = activity0.getContentResolver().openFileDescriptor(uri0, "r");
                if(parcelFileDescriptor0 != null) {
                    try {
                        BitmapFactory.Options bitmapFactory$Options1 = new BitmapFactory.Options();
                        bitmapFactory$Options1.inJustDecodeBounds = true;
                        BitmapFactory.decodeFileDescriptor(parcelFileDescriptor0.getFileDescriptor(), null, bitmapFactory$Options1);
                        pair0 = MediaSupportKt.byOrientation(bitmapFactory$Options1, new ExifInterface(parcelFileDescriptor0.getFileDescriptor()));
                    }
                    catch(Throwable throwable0) {
                        c.closeFinally(parcelFileDescriptor0, throwable0);
                        throw throwable0;
                    }
                    c.closeFinally(parcelFileDescriptor0, null);
                    return pair0;
                }
            }
            catch(Exception exception0) {
                Keditor.INSTANCE.log(this, "Fail to found uri [" + uri0 + "]: " + exception0.getMessage());
            }
        }
        return null;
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
        A.checkNotNullParameter(pickerSupporter0, "<this>");
        if(this.hasItemSpec("imageGrid") && intent0 != null && intent0.getBooleanExtra("ke_image_grid", false)) {
            OnPickerActivityResult onPickerActivityResult0 = new OnPickerActivityResult("imageGrid", intent0);
            KeEvent.INSTANCE.postInScope(onPickerActivityResult0);
            return null;
        }
        PickerResultHandler pickerResultHandler0 = pickerSupporter0.getPickerResultHandler();
        if(pickerResultHandler0 != null) {
            pickerResultHandler0.onPickerResult(v, intent0);
        }
        return null;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.RequestHandler
    public void onRequest(PluginSpecRequest pluginSpecRequest0) {
        A.checkNotNullParameter(pluginSpecRequest0, "request");
        if(pluginSpecRequest0 instanceof EditKeditorItem) {
            Activity activity0 = this.findActivity();
            KeditorItem keditorItem0 = ((EditKeditorItem)pluginSpecRequest0).getItem();
            String s = null;
            ImageItem imageItem0 = keditorItem0 instanceof ImageItem ? ((ImageItem)keditorItem0) : null;
            if(activity0 != null) {
                if(imageItem0 != null) {
                    s = imageItem0.getSrc();
                }
                if(s != null && s.length() != 0) {
                    com.kakao.keditor.plugin.EditorSupporter.DefaultImpls.openEditor$default(this, activity0, null, imageItem0, 2, null);
                }
            }
        }
        else if(pluginSpecRequest0 instanceof UpdateFocusedImageUri) {
            GetFocusedItem viewRequest$GetFocusedItem0 = new GetFocusedItem(new l(this) {
                final PluginSpecRequest $request;

                {
                    this.$request = pluginSpecRequest0;
                    ImagePluginSpec.this = imagePluginSpec0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((KeditorItem)object0));
                    return L.INSTANCE;
                }

                public final void invoke(KeditorItem keditorItem0) {
                    ImageItem imageItem0 = keditorItem0 instanceof ImageItem ? ((ImageItem)keditorItem0) : null;
                    if(imageItem0 != null) {
                        String s = ((UpdateFocusedImageUri)this.$request).getUri().toString();
                        A.checkNotNullExpressionValue(s, "toString(...)");
                        imageItem0.setSrc(s);
                        Uri uri0 = ((UpdateFocusedImageUri)this.$request).getUri();
                        Pair pair0 = ImagePluginSpec.this.imageSize(uri0);
                        if(pair0 != null) {
                            imageItem0.setOriginWidth(((Number)pair0.getFirst()).intValue());
                            imageItem0.setOriginHeight(((Number)pair0.getSecond()).intValue());
                        }
                        imageItem0.setLocation(Location.LOCAL);
                        String s1 = MimeTypeMap.getFileExtensionFromUrl(imageItem0.getSrc());
                        if(s1 == null) {
                            s1 = "jpg";
                        }
                        else {
                            A.checkNotNull(s1);
                        }
                        imageItem0.setMimeType("image/" + s1);
                    }
                    KeEvent.INSTANCE.postInScope(RefreshFocus.INSTANCE);
                }
            });
            KeEvent.INSTANCE.postInScope(viewRequest$GetFocusedItem0);
            Keditor.clickEventWithVersion$default(Keditor.INSTANCE, "photos-android-0.0.0", "photoeditor", "photo_edit_success", null, 8, null);
        }
    }

    @Override  // com.kakao.keditor.plugin.EditorSupporter
    public void openEditor(Activity activity0, EventFlow eventFlow0, KeditorItem keditorItem0) {
        this.openEditor(activity0, eventFlow0, ((ImageItem)keditorItem0));
    }

    public void openEditor(Activity activity0, EventFlow eventFlow0, ImageItem imageItem0) {
        com.kakao.keditor.plugin.EditorSupporter.DefaultImpls.openEditor(this, activity0, eventFlow0, imageItem0);
    }

    @Override  // com.kakao.keditor.plugin.PickerSupporter
    public void openPicker(Activity activity0, EventFlow eventFlow0) {
        com.kakao.keditor.plugin.PickerSupporter.DefaultImpls.openPicker(this, activity0, eventFlow0);
    }

    public final ImageItem pathToItem(Uri uri0) {
        A.checkNotNullParameter(uri0, "<this>");
        ImageItem imageItem0 = new ImageItem();
        String s = uri0.toString();
        A.checkNotNullExpressionValue(s, "toString(...)");
        imageItem0.setSrc(s);
        Pair pair0 = this.imageSize(uri0);
        if(pair0 != null) {
            imageItem0.setOriginWidth(((Number)pair0.getFirst()).intValue());
            imageItem0.setOriginHeight(((Number)pair0.getSecond()).intValue());
        }
        imageItem0.setLocation(Location.LOCAL);
        String s1 = MimeTypeMap.getFileExtensionFromUrl(imageItem0.getSrc());
        if(s1 == null) {
            s1 = "jpg";
        }
        else {
            A.checkNotNull(s1);
        }
        imageItem0.setMimeType("image/" + s1);
        return imageItem0;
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
        Keditor.clickEvent$default(Keditor.INSTANCE, "toolbar", "image", null, 4, null);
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
}

