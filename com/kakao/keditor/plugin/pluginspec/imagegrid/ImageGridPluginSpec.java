package com.kakao.keditor.plugin.pluginspec.imagegrid;

import U7.l;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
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
import com.kakao.keditor.plugin.PickerOpener;
import com.kakao.keditor.plugin.PickerResultHandler;
import com.kakao.keditor.plugin.PickerSupporter;
import com.kakao.keditor.plugin.extension.IntentKt;
import com.kakao.keditor.plugin.itemspec.ItemSpecs;
import com.kakao.keditor.plugin.itemspec.imagegrid.ImageGridCellItem;
import com.kakao.keditor.plugin.itemspec.imagegrid.ImageGridItem;
import com.kakao.keditor.plugin.pluginspec.PluginSpec.DefaultImpls;
import com.kakao.keditor.plugin.pluginspec.PluginSpec;
import com.kakao.keditor.plugin.pluginspec.RequestHandler;
import com.kakao.keditor.plugin.pluginspec.imagegrid.editor.ImageGridEditorActivity;
import com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlayMenuItem;
import com.kakao.keditor.util.eventbus.KeEvent;
import com.kakao.keditor.util.eventbus.PluginSpecRequest.EditKeditorItem;
import com.kakao.keditor.util.eventbus.PluginSpecRequest;
import com.kakao.keditor.util.eventbus.ViewRequest.AddKeditorItems;
import com.kakao.keditor.util.eventbus.ViewRequest.ReplaceItems;
import com.kakao.keditor.util.eventbus.ViewRequest.UpdateRepresentState;
import com.kakao.keditor.widget.KeditorEditText;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import l.w;

@KeditorPluginType(type = "imageGrid")
@Metadata(d1 = {"\u0000\u00B2\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\b\u0012\u0004\u0012\u00020\u00060\u00052\u00020\u00072\u00020\bB\u0007\u00A2\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000E\u001A\u00020\r2\u0006\u0010\f\u001A\u00020\u000BH\u0016\u00A2\u0006\u0004\b\u000E\u0010\u000FJ\'\u0010\u0016\u001A\u00020\r2\u0006\u0010\u0011\u001A\u00020\u00102\b\u0010\u0013\u001A\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001A\u00020\u0014\u00A2\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001A\u001A\u00020\r2\u0006\u0010\u0011\u001A\u00020\u00102\b\u0010\u0013\u001A\u0004\u0018\u00010\u00122\f\u0010\u0019\u001A\b\u0012\u0004\u0012\u00020\u00140\u0018\u00A2\u0006\u0004\b\u001A\u0010\u001BR\"\u0010\u001C\u001A\u00020\u00128\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\u001C\u0010\u001D\u001A\u0004\b\u001E\u0010\u001F\"\u0004\b \u0010!R*\u0010#\u001A\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u00188\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b#\u0010$\u001A\u0004\b%\u0010&\"\u0004\b\'\u0010(R$\u0010*\u001A\u0004\u0018\u00010)8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b*\u0010+\u001A\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00100\u001A\u0004\u0018\u00010\u00128\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b0\u00101\u001A\u0004\b2\u00103\"\u0004\b4\u00105R$\u00106\u001A\u0004\u0018\u00010\u00128\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b6\u00101\u001A\u0004\b7\u00103\"\u0004\b8\u00105R$\u0010:\u001A\u0004\u0018\u0001098\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b:\u0010;\u001A\u0004\b<\u0010=\"\u0004\b>\u0010?R$\u0010A\u001A\u0004\u0018\u00010@8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bA\u0010B\u001A\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010G\u001A\u00020\u00128V@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bG\u0010\u001D\u001A\u0004\bH\u0010\u001F\"\u0004\bI\u0010!R$\u0010K\u001A\u0004\u0018\u00010J8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bK\u0010L\u001A\u0004\bM\u0010N\"\u0004\bO\u0010PR$\u0010R\u001A\u0004\u0018\u00010Q8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bR\u0010S\u001A\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010X\u001A\u00020\u00128V@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bX\u0010\u001D\u001A\u0004\bY\u0010\u001F\"\u0004\bZ\u0010!R*\u0010\\\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010[8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\\\u0010]\u001A\u0004\b^\u0010_\"\u0004\b`\u0010aR$\u0010c\u001A\u0004\u0018\u00010b8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bc\u0010d\u001A\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010i\u001A\u00020\u00128\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bi\u0010\u001D\u001A\u0004\bj\u0010\u001F\"\u0004\bk\u0010!R$\u0010m\u001A\u0004\u0018\u00010l8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bm\u0010n\u001A\u0004\bo\u0010p\"\u0004\bq\u0010rR$\u0010t\u001A\u0004\u0018\u00010s8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bt\u0010u\u001A\u0004\bv\u0010w\"\u0004\bx\u0010yR\u0016\u0010z\u001A\u00020\u00128\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bz\u0010\u001DR\"\u0010{\u001A\u00020\u00128\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b{\u0010\u001D\u001A\u0004\b|\u0010\u001F\"\u0004\b}\u0010!R)\u0010\u007F\u001A\u0004\u0018\u00010~8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0017\n\u0005\b\u007F\u0010\u0080\u0001\u001A\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R,\u0010\u0086\u0001\u001A\u0005\u0018\u00010\u0085\u00018\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001A\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008A\u0001\u0010\u008B\u0001\u00A8\u0006\u008C\u0001"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/imagegrid/ImageGridPluginSpec;", "Lcom/kakao/keditor/plugin/pluginspec/PluginSpec;", "Lcom/kakao/keditor/plugin/pluginspec/RequestHandler;", "Lcom/kakao/keditor/plugin/ActivityResultHandler;", "Lcom/kakao/keditor/plugin/PickerSupporter;", "Lcom/kakao/keditor/plugin/EditorSupporter;", "Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridItem;", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/ImageGridCellEditorSupporter;", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/ImageGridCellPickerSupporter;", "<init>", "()V", "Lcom/kakao/keditor/util/eventbus/PluginSpecRequest;", "request", "Lkotlin/L;", "onRequest", "(Lcom/kakao/keditor/util/eventbus/PluginSpecRequest;)V", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/ImageGridAdapter;", "imageGridAdapter", "", "targetCellIndex", "Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridCellItem;", "newItem", "updateImageCellItem", "(Lcom/kakao/keditor/plugin/pluginspec/imagegrid/ImageGridAdapter;Ljava/lang/Integer;Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridCellItem;)V", "", "cellItems", "addImageCellItems", "(Lcom/kakao/keditor/plugin/pluginspec/imagegrid/ImageGridAdapter;Ljava/lang/Integer;Ljava/util/List;)V", "editorId", "I", "getEditorId", "()I", "setEditorId", "(I)V", "", "itemSpecKeys", "Ljava/util/List;", "getItemSpecKeys", "()Ljava/util/List;", "setItemSpecKeys", "(Ljava/util/List;)V", "Landroid/view/View;", "contextMenuIcon", "Landroid/view/View;", "getContextMenuIcon", "()Landroid/view/View;", "setContextMenuIcon", "(Landroid/view/View;)V", "contextMenuResource", "Ljava/lang/Integer;", "getContextMenuResource", "()Ljava/lang/Integer;", "setContextMenuResource", "(Ljava/lang/Integer;)V", "contextMenuDescription", "getContextMenuDescription", "setContextMenuDescription", "Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "itemSpecs", "Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "getItemSpecs", "()Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "setItemSpecs", "(Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;)V", "Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;", "toolbarOverlayMenuItem", "Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;", "getToolbarOverlayMenuItem", "()Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;", "setToolbarOverlayMenuItem", "(Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;)V", "pickerRequestCode", "getPickerRequestCode", "setPickerRequestCode", "Lcom/kakao/keditor/plugin/PickerOpener;", "pickerOpener", "Lcom/kakao/keditor/plugin/PickerOpener;", "getPickerOpener", "()Lcom/kakao/keditor/plugin/PickerOpener;", "setPickerOpener", "(Lcom/kakao/keditor/plugin/PickerOpener;)V", "Lcom/kakao/keditor/plugin/PickerResultHandler;", "pickerResultHandler", "Lcom/kakao/keditor/plugin/PickerResultHandler;", "getPickerResultHandler", "()Lcom/kakao/keditor/plugin/PickerResultHandler;", "setPickerResultHandler", "(Lcom/kakao/keditor/plugin/PickerResultHandler;)V", "editorRequestCode", "getEditorRequestCode", "setEditorRequestCode", "Lcom/kakao/keditor/plugin/EditorOpener;", "editorOpener", "Lcom/kakao/keditor/plugin/EditorOpener;", "getEditorOpener", "()Lcom/kakao/keditor/plugin/EditorOpener;", "setEditorOpener", "(Lcom/kakao/keditor/plugin/EditorOpener;)V", "Lcom/kakao/keditor/plugin/EditorResultHandler;", "editorResultHandler", "Lcom/kakao/keditor/plugin/EditorResultHandler;", "getEditorResultHandler", "()Lcom/kakao/keditor/plugin/EditorResultHandler;", "setEditorResultHandler", "(Lcom/kakao/keditor/plugin/EditorResultHandler;)V", "cellEditorRequestCode", "getCellEditorRequestCode", "setCellEditorRequestCode", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellEditorOpener;", "cellEditorOpener", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellEditorOpener;", "getCellEditorOpener", "()Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellEditorOpener;", "setCellEditorOpener", "(Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellEditorOpener;)V", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellEditorResultHandler;", "cellEditorResultHandler", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellEditorResultHandler;", "getCellEditorResultHandler", "()Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellEditorResultHandler;", "setCellEditorResultHandler", "(Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellEditorResultHandler;)V", "maxImageCount", "cellPickerRequestCode", "getCellPickerRequestCode", "setCellPickerRequestCode", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellPickerOpener;", "cellPickerOpener", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellPickerOpener;", "getCellPickerOpener", "()Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellPickerOpener;", "setCellPickerOpener", "(Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellPickerOpener;)V", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellPickerResultHandler;", "cellPickerResultHandler", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellPickerResultHandler;", "getCellPickerResultHandler", "()Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellPickerResultHandler;", "setCellPickerResultHandler", "(Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellPickerResultHandler;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ImageGridPluginSpec implements ActivityResultHandler, EditorSupporter, PickerSupporter, PluginSpec, RequestHandler, ImageGridCellEditorSupporter, ImageGridCellPickerSupporter {
    private CellEditorOpener cellEditorOpener;
    private int cellEditorRequestCode;
    private CellEditorResultHandler cellEditorResultHandler;
    private CellPickerOpener cellPickerOpener;
    private int cellPickerRequestCode;
    private CellPickerResultHandler cellPickerResultHandler;
    private Integer contextMenuDescription;
    private View contextMenuIcon;
    private Integer contextMenuResource;
    private int editorId;
    private EditorOpener editorOpener;
    private int editorRequestCode;
    private EditorResultHandler editorResultHandler;
    private List itemSpecKeys;
    private ItemSpecs itemSpecs;
    private int maxImageCount;
    private PickerOpener pickerOpener;
    private int pickerRequestCode;
    private PickerResultHandler pickerResultHandler;
    private ToolbarOverlayMenuItem toolbarOverlayMenuItem;

    public ImageGridPluginSpec() {
        super();
        this.itemSpecKeys = h0.listOf(new String[]{"image", "imageGrid"});
        this.pickerRequestCode = -1;
        this.pickerResultHandler = new PickerResultHandler() {
            {
                ImageGridPluginSpec.this = imageGridPluginSpec0;
                super();
            }

            @Override  // com.kakao.keditor.plugin.PickerResultHandler
            public void onPickerResult(int v, Intent intent0) {
                if(v != -1) {
                    return;
                }
                if(intent0 != null) {
                    ClipData clipData0 = intent0.getClipData();
                    if(clipData0 != null) {
                        ImageGridItem imageGridItem0 = new ImageGridItem(null, null, null, 7, null);
                        ImageGridPluginSpec imageGridPluginSpec0 = ImageGridPluginSpec.this;
                        List list0 = imageGridItem0.getImages();
                        ArrayList arrayList0 = new ArrayList();
                        int v1 = clipData0.getItemCount();
                        for(int v2 = 0; v2 < v1; ++v2) {
                            Uri uri0 = clipData0.getItemAt(v2).getUri();
                            if(uri0 != null) {
                                A.checkNotNull(uri0);
                                arrayList0.add(ImageGridPluginSpecKt.pathToItem(uri0, imageGridPluginSpec0.findActivity()));
                            }
                        }
                        list0.addAll(arrayList0);
                        AddKeditorItems viewRequest$AddKeditorItems0 = new AddKeditorItems(f0.listOf(imageGridItem0), 0, false, false, 14, null);
                        KeEvent.INSTANCE.postInScope(viewRequest$AddKeditorItems0);
                    }
                }
            }
        };
        this.editorRequestCode = -1;
        this.editorOpener = new IntentLauncher() {
            {
                ImageGridPluginSpec.this = imageGridPluginSpec0;
                super();
            }

            @Override  // com.kakao.keditor.plugin.EditorOpener$IntentLauncher
            public Intent getEditorIntent(w w0, KeditorItem keditorItem0) {
                return this.getEditorIntent(w0, ((ImageGridItem)keditorItem0));
            }

            public Intent getEditorIntent(w w0, ImageGridItem imageGridItem0) {
                A.checkNotNullParameter(w0, "activity");
                Intent intent0 = new Intent(w0, ImageGridEditorActivity.class);
                ImageGridPluginSpec imageGridPluginSpec0 = ImageGridPluginSpec.this;
                if(imageGridItem0 != null) {
                    intent0.putExtra("data", imageGridItem0);
                    intent0.putExtra("keditor_item_index", imageGridPluginSpec0.indexOf(imageGridItem0));
                    intent0.putExtra("image_picker_request_code", imageGridPluginSpec0.getCellPickerRequestCode());
                    intent0.putExtra("image_editor_request_code", imageGridPluginSpec0.getCellEditorRequestCode());
                    intent0.putExtra("cell_picker_is_intent_launcher", !(imageGridPluginSpec0.getCellPickerOpener() instanceof Requester));
                    intent0.putExtra("cell_editor_is_intent_launcher", !(imageGridPluginSpec0.getCellEditorOpener() instanceof com.kakao.keditor.plugin.pluginspec.imagegrid.CellEditorOpener.Requester));
                }
                intent0.putExtra("editor_id", imageGridPluginSpec0.getEditorId());
                return intent0;
            }
        };
        this.editorResultHandler = new com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridPluginSpec.editorResultHandler.1();
        this.cellEditorRequestCode = 1000;
        this.cellEditorResultHandler = new CellEditorResultHandler() {
            {
                ImageGridPluginSpec.this = imageGridPluginSpec0;
                super();
            }

            @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.CellEditorResultHandler
            public void onCellEditorResult(Activity activity0, ImageGridAdapter imageGridAdapter0, int v, Intent intent0, Integer integer0) {
                A.checkNotNullParameter(activity0, "imageGridEditorActivity");
                A.checkNotNullParameter(imageGridAdapter0, "imageGridAdapter");
                if(v != -1) {
                    return;
                }
                if(intent0 == null) {
                    return;
                }
                Uri uri0 = intent0.getData();
                ClipData clipData0 = intent0.getClipData();
                if(clipData0 != null && clipData0.getItemCount() > 0) {
                    Uri uri1 = clipData0.getItemAt(0).getUri();
                    if(uri1 != null) {
                        ImageGridCellItem imageGridCellItem0 = ImageGridPluginSpecKt.pathToItem(uri1, activity0);
                        if(imageGridCellItem0 != null) {
                            ImageGridPluginSpec.this.updateImageCellItem(imageGridAdapter0, integer0, imageGridCellItem0);
                        }
                    }
                }
                else if(uri0 != null) {
                    ImageGridCellItem imageGridCellItem1 = ImageGridPluginSpecKt.pathToItem(uri0, activity0);
                    ImageGridPluginSpec.this.updateImageCellItem(imageGridAdapter0, integer0, imageGridCellItem1);
                }
            }
        };
        this.maxImageCount = 14;
        this.cellPickerRequestCode = 2000;
        this.cellPickerResultHandler = new CellPickerResultHandler() {
            {
                ImageGridPluginSpec.this = imageGridPluginSpec0;
                super();
            }

            @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.CellPickerResultHandler
            public void onCellPickerResult(Activity activity0, ImageGridAdapter imageGridAdapter0, int v, Intent intent0, Integer integer0) {
                A.checkNotNullParameter(activity0, "activity");
                A.checkNotNullParameter(imageGridAdapter0, "imageGridAdapter");
                if(v != -1) {
                    return;
                }
                if(intent0 == null) {
                    return;
                }
                Uri uri0 = intent0.getData();
                ClipData clipData0 = intent0.getClipData();
                ArrayList arrayList0 = new ArrayList();
                if(clipData0 != null) {
                    int v1 = clipData0.getItemCount();
                    for(int v2 = 0; v2 < v1; ++v2) {
                        Uri uri1 = clipData0.getItemAt(v2).getUri();
                        if(uri1 != null) {
                            arrayList0.add(ImageGridPluginSpecKt.pathToItem(uri1, activity0));
                        }
                    }
                }
                else if(uri0 != null) {
                    arrayList0.add(ImageGridPluginSpecKt.pathToItem(uri0, activity0));
                }
                ImageGridPluginSpec.this.addImageCellItems(imageGridAdapter0, integer0, arrayList0);
            }
        };

        @Metadata(d1 = {"\u0000\u001D\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0003\u001A\u00020\u00022\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/kakao/keditor/plugin/pluginspec/imagegrid/ImageGridPluginSpec$editorResultHandler$1", "Lcom/kakao/keditor/plugin/EditorResultHandler;", "", "resultCode", "Landroid/content/Intent;", "data", "Lkotlin/L;", "onEditorResult", "(ILandroid/content/Intent;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
        public final class com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridPluginSpec.editorResultHandler.1 implements EditorResultHandler {
            public com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridPluginSpec.editorResultHandler.1() {
                super();
            }

            @Override  // com.kakao.keditor.plugin.EditorResultHandler
            public void onEditorResult(int v, Intent intent0) {
                int v1 = -1;
                if(v != -1) {
                    return;
                }
                if(intent0 != null) {
                    v1 = intent0.getIntExtra("keditor_item_index", -1);
                }
                if(intent0 != null) {
                    ImageGridItem imageGridItem0 = (ImageGridItem)IntentKt.getSerializableExtraCompat(intent0, "data", ImageGridItem.class);
                    if(imageGridItem0 != null) {
                        if(imageGridItem0.getRepresentativeImageIndex() >= 0) {
                            UpdateRepresentState viewRequest$UpdateRepresentState0 = new UpdateRepresentState(v1, imageGridItem0.containsRepresentativeImage(), null, 4, null);
                            KeEvent.INSTANCE.postInScope(viewRequest$UpdateRepresentState0);
                        }
                        ReplaceItems viewRequest$ReplaceItems0 = new ReplaceItems(0, f0.listOf(imageGridItem0), 0, false, 13, null);
                        KeEvent.INSTANCE.postInScope(viewRequest$ReplaceItems0);
                    }
                }
            }
        }

    }

    public final void addImageCellItems(ImageGridAdapter imageGridAdapter0, Integer integer0, List list0) {
        A.checkNotNullParameter(imageGridAdapter0, "imageGridAdapter");
        A.checkNotNullParameter(list0, "cellItems");
        int v = integer0 == null ? -1 : ((int)integer0);
        if(v < -1) {
            v = h0.getLastIndex(imageGridAdapter0.getItems());
        }
        ImageGridItem imageGridItem0 = imageGridAdapter0.getImageGridItem();
        if(imageGridItem0 != null) {
            imageGridItem0.addImagesAndFocusLastAdded(list0, this.maxImageCount);
        }
        imageGridAdapter0.notifyItemRangeInserted(v + 1, list0.size());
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

    @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridCellEditorSupporter
    public CellEditorOpener getCellEditorOpener() {
        return this.cellEditorOpener;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridCellEditorSupporter
    public int getCellEditorRequestCode() {
        return this.cellEditorRequestCode;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridCellEditorSupporter
    public CellEditorResultHandler getCellEditorResultHandler() {
        return this.cellEditorResultHandler;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridCellPickerSupporter
    public CellPickerOpener getCellPickerOpener() {
        return this.cellPickerOpener;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridCellPickerSupporter
    public int getCellPickerRequestCode() {
        return this.cellPickerRequestCode;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridCellPickerSupporter
    public CellPickerResultHandler getCellPickerResultHandler() {
        return this.cellPickerResultHandler;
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
        String s = null;
        A.checkNotNullParameter(pluginSpecRequest0, "request");
        if(pluginSpecRequest0 instanceof EditKeditorItem) {
            Activity activity0 = this.findActivity();
            if(activity0 != null) {
                KeditorItem keditorItem0 = ((EditKeditorItem)pluginSpecRequest0).getItem();
                A.checkNotNull(keditorItem0, "null cannot be cast to non-null type com.kakao.keditor.plugin.itemspec.imagegrid.ImageGridItem");
                com.kakao.keditor.plugin.EditorSupporter.DefaultImpls.openEditor$default(this, activity0, null, ((ImageGridItem)keditorItem0), 2, null);
            }
        }
        else {
            if(pluginSpecRequest0 instanceof OnPickerActivityResult) {
                Intent intent0 = ((OnPickerActivityResult)pluginSpecRequest0).getData();
                if(intent0 != null) {
                    ClipData clipData0 = intent0.getClipData();
                    if(clipData0 != null) {
                        ImageGridItem imageGridItem0 = new ImageGridItem(null, null, null, 7, null);
                        List list0 = imageGridItem0.getImages();
                        ArrayList arrayList0 = new ArrayList();
                        int v = clipData0.getItemCount();
                        for(int v1 = 0; v1 < v; ++v1) {
                            Uri uri0 = clipData0.getItemAt(v1).getUri();
                            if(uri0 != null) {
                                A.checkNotNull(uri0);
                                arrayList0.add(ImageGridPluginSpecKt.pathToItem(uri0, this.findActivity()));
                            }
                        }
                        list0.addAll(arrayList0);
                        AddKeditorItems viewRequest$AddKeditorItems0 = new AddKeditorItems(f0.listOf(imageGridItem0), 0, false, false, 14, null);
                        KeEvent.INSTANCE.postInScope(viewRequest$AddKeditorItems0);
                        return;
                    }
                }
                return;
            }
            if(pluginSpecRequest0 instanceof OpenImageGridSpecCellPicker) {
                this.openCellPicker(((OpenImageGridSpecCellPicker)pluginSpecRequest0).getActivity(), this.maxImageCount, null, ((OpenImageGridSpecCellPicker)pluginSpecRequest0).getImageGridCells());
                return;
            }
            if(pluginSpecRequest0 instanceof OnImageGridSpecCellPickerResult) {
                CellPickerResultHandler cellPickerResultHandler0 = this.getCellPickerResultHandler();
                if(cellPickerResultHandler0 != null) {
                    cellPickerResultHandler0.onCellPickerResult(((OnImageGridSpecCellPickerResult)pluginSpecRequest0).getActivity(), ((OnImageGridSpecCellPickerResult)pluginSpecRequest0).getImageGridAdapter(), ((OnImageGridSpecCellPickerResult)pluginSpecRequest0).getResultCode(), ((OnImageGridSpecCellPickerResult)pluginSpecRequest0).getIntent(), null);
                }
            }
            else if(pluginSpecRequest0 instanceof OpenImageGridSpecCellEditor) {
                ImageGridCellItem imageGridCellItem0 = ((OpenImageGridSpecCellEditor)pluginSpecRequest0).getItem();
                if(imageGridCellItem0 != null) {
                    s = imageGridCellItem0.getSrc();
                }
                if(s != null && s.length() != 0) {
                    this.openCellEditor(((OpenImageGridSpecCellEditor)pluginSpecRequest0).getActivity(), ((OpenImageGridSpecCellEditor)pluginSpecRequest0).getItem());
                }
            }
            else if(pluginSpecRequest0 instanceof OnImageGridSpecCellEditorResult) {
                CellEditorResultHandler cellEditorResultHandler0 = this.getCellEditorResultHandler();
                if(cellEditorResultHandler0 != null) {
                    cellEditorResultHandler0.onCellEditorResult(((OnImageGridSpecCellEditorResult)pluginSpecRequest0).getActivity(), ((OnImageGridSpecCellEditorResult)pluginSpecRequest0).getImageGridAdapter(), ((OnImageGridSpecCellEditorResult)pluginSpecRequest0).getResultCode(), ((OnImageGridSpecCellEditorResult)pluginSpecRequest0).getIntent(), null);
                }
            }
        }
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridCellEditorSupporter
    public void openCellEditor(Activity activity0, ImageGridCellItem imageGridCellItem0) {
        com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridCellEditorSupporter.DefaultImpls.openCellEditor(this, activity0, imageGridCellItem0);
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridCellPickerSupporter
    public void openCellPicker(Activity activity0, int v, List list0, List list1) {
        com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridCellPickerSupporter.DefaultImpls.openCellPicker(this, activity0, v, list0, list1);
    }

    @Override  // com.kakao.keditor.plugin.EditorSupporter
    public void openEditor(Activity activity0, EventFlow eventFlow0, KeditorItem keditorItem0) {
        this.openEditor(activity0, eventFlow0, ((ImageGridItem)keditorItem0));
    }

    public void openEditor(Activity activity0, EventFlow eventFlow0, ImageGridItem imageGridItem0) {
        com.kakao.keditor.plugin.EditorSupporter.DefaultImpls.openEditor(this, activity0, eventFlow0, imageGridItem0);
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
        DefaultImpls.runIconClick(this);
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridCellEditorSupporter
    public void setCellEditorOpener(CellEditorOpener cellEditorOpener0) {
        this.cellEditorOpener = cellEditorOpener0;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridCellEditorSupporter
    public void setCellEditorRequestCode(int v) {
        this.cellEditorRequestCode = v;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridCellEditorSupporter
    public void setCellEditorResultHandler(CellEditorResultHandler cellEditorResultHandler0) {
        this.cellEditorResultHandler = cellEditorResultHandler0;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridCellPickerSupporter
    public void setCellPickerOpener(CellPickerOpener cellPickerOpener0) {
        this.cellPickerOpener = cellPickerOpener0;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridCellPickerSupporter
    public void setCellPickerRequestCode(int v) {
        this.cellPickerRequestCode = v;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridCellPickerSupporter
    public void setCellPickerResultHandler(CellPickerResultHandler cellPickerResultHandler0) {
        this.cellPickerResultHandler = cellPickerResultHandler0;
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

    public final void updateImageCellItem(ImageGridAdapter imageGridAdapter0, Integer integer0, ImageGridCellItem imageGridCellItem0) {
        A.checkNotNullParameter(imageGridAdapter0, "imageGridAdapter");
        A.checkNotNullParameter(imageGridCellItem0, "newItem");
        ImageGridItem imageGridItem0 = imageGridAdapter0.getImageGridItem();
        if(imageGridItem0 != null) {
            int v = integer0 == null || ((int)integer0) <= -1 ? imageGridItem0.getFocusedImageIndex() : ((int)integer0);
            imageGridItem0.updateImage(imageGridCellItem0);
            imageGridAdapter0.notifyItemChanged(v);
        }
        Keditor.clickEventWithVersion$default(Keditor.INSTANCE, "photos-android-0.0.0", "photoeditor", "photo_edit_success", null, 8, null);
    }
}

