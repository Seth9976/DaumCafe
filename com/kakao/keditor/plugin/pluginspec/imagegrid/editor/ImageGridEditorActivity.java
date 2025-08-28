package com.kakao.keditor.plugin.pluginspec.imagegrid.editor;

import U7.a;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore.Images.Media;
import android.widget.Toast;
import androidx.activity.ComponentActivity;
import androidx.activity.G;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.f;
import androidx.databinding.W;
import androidx.databinding.i;
import androidx.lifecycle.FlowExtKt;
import androidx.lifecycle.J0;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.O0;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.y;
import com.google.common.base.z;
import com.kakao.common.widget.KeditorAlertDialog.Companion;
import com.kakao.common.widget.KeditorAlertDialog;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.base.KeditorBaseAppCompatActivity;
import com.kakao.keditor.plugin.R.color;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.R.string;
import com.kakao.keditor.plugin.databinding.KeActivityImageGridEditorBinding;
import com.kakao.keditor.plugin.extension.IntentKt;
import com.kakao.keditor.plugin.itemspec.imagegrid.ImageGridCellItem;
import com.kakao.keditor.plugin.itemspec.imagegrid.ImageGridItem;
import com.kakao.keditor.plugin.pluginspec.PluginSpecRequester;
import com.kakao.keditor.plugin.pluginspec.imagegrid.CellEditorOpener;
import com.kakao.keditor.plugin.pluginspec.imagegrid.CellEditorResultHandler;
import com.kakao.keditor.plugin.pluginspec.imagegrid.CellPickerOpener.IntentLauncher;
import com.kakao.keditor.plugin.pluginspec.imagegrid.CellPickerOpener;
import com.kakao.keditor.plugin.pluginspec.imagegrid.CellPickerResultHandler;
import com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridAdapter;
import com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridCellEditorSupporter.DefaultImpls;
import com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridCellEditorSupporter;
import com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridCellPickerSupporter;
import com.kakao.keditor.plugin.pluginspec.imagegrid.OnImageGridSpecCellEditorResult;
import com.kakao.keditor.plugin.pluginspec.imagegrid.OnImageGridSpecCellPickerResult;
import com.kakao.keditor.plugin.pluginspec.imagegrid.OpenImageGridSpecCellEditor;
import com.kakao.keditor.plugin.pluginspec.imagegrid.OpenImageGridSpecCellPicker;
import com.kakao.keditor.plugin.pluginspec.imagegrid.editor.actions.Action;
import com.kakao.keditor.plugin.pluginspec.imagegrid.editor.actions.OnAddClicked;
import com.kakao.keditor.plugin.pluginspec.imagegrid.editor.actions.OnCloseClicked;
import com.kakao.keditor.plugin.pluginspec.imagegrid.editor.actions.OnConfirmClicked;
import com.kakao.keditor.plugin.pluginspec.imagegrid.editor.actions.OnDeleteClicked;
import com.kakao.keditor.plugin.pluginspec.imagegrid.editor.actions.OnEditClicked;
import com.kakao.keditor.plugin.pluginspec.imagegrid.layout.AutoTemplateLayout.OnCellDragListener;
import com.kakao.keditor.plugin.pluginspec.imagegrid.layout.KeditorImageGridLayout;
import com.kakao.keditor.standard.KeditorStandardKt;
import com.kakao.keditor.util.eventbus.PluginSpecRequest;
import j.p;
import java.util.List;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.U;
import l.w;
import n1.c;
import u0.h;

@Metadata(d1 = {"\u0000\u009A\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007\u00A2\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001A\u00020\b2\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006H\u0014\u00A2\u0006\u0004\b\t\u0010\nJ)\u0010\u0010\u001A\u00020\b2\u0006\u0010\f\u001A\u00020\u000B2\u0006\u0010\r\u001A\u00020\u000B2\b\u0010\u000F\u001A\u0004\u0018\u00010\u000EH\u0014\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u000F\u0010\u0012\u001A\u00020\bH\u0002\u00A2\u0006\u0004\b\u0012\u0010\u0005J\u000F\u0010\u0013\u001A\u00020\bH\u0002\u00A2\u0006\u0004\b\u0013\u0010\u0005J\u000F\u0010\u0014\u001A\u00020\bH\u0002\u00A2\u0006\u0004\b\u0014\u0010\u0005J\u000F\u0010\u0015\u001A\u00020\bH\u0002\u00A2\u0006\u0004\b\u0015\u0010\u0005J\u000F\u0010\u0016\u001A\u00020\bH\u0002\u00A2\u0006\u0004\b\u0016\u0010\u0005J\u0017\u0010\u0019\u001A\u00020\b2\u0006\u0010\u0018\u001A\u00020\u0017H\u0002\u00A2\u0006\u0004\b\u0019\u0010\u001AR\"\u0010\u001C\u001A\u00020\u001B8\u0006@\u0006X\u0086.\u00A2\u0006\u0012\n\u0004\b\u001C\u0010\u001D\u001A\u0004\b\u001E\u0010\u001F\"\u0004\b \u0010!R\u0018\u0010#\u001A\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b#\u0010$R\u001E\u0010&\u001A\n\u0012\u0004\u0012\u00020\u000E\u0018\u00010%8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b&\u0010\'R\u001E\u0010(\u001A\n\u0012\u0004\u0012\u00020\u000E\u0018\u00010%8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b(\u0010\'R\u0016\u0010*\u001A\u00020)8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010,\u001A\u00020)8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b,\u0010+R\u001B\u00102\u001A\u00020-8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b.\u0010/\u001A\u0004\b0\u00101R\u001B\u00106\u001A\u00020\u000B8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b3\u0010/\u001A\u0004\b4\u00105R\u0016\u00108\u001A\u0002078\u0002@\u0002X\u0082.\u00A2\u0006\u0006\n\u0004\b8\u00109R\u001B\u0010<\u001A\u00020\u000B8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b:\u0010/\u001A\u0004\b;\u00105R\u001B\u0010A\u001A\u00020=8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b>\u0010/\u001A\u0004\b?\u0010@R$\u0010C\u001A\u0004\u0018\u00010B8\u0014@\u0014X\u0094\u000E\u00A2\u0006\u0012\n\u0004\bC\u0010D\u001A\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010I\u001A\u00020\u000B8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bI\u0010J\u001A\u0004\bK\u00105\"\u0004\bL\u0010MR$\u0010O\u001A\u0004\u0018\u00010N8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bO\u0010P\u001A\u0004\bQ\u0010R\"\u0004\bS\u0010TR$\u0010V\u001A\u0004\u0018\u00010U8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bV\u0010W\u001A\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\"\u0010\\\u001A\u00020\u000B8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\\\u0010J\u001A\u0004\b]\u00105\"\u0004\b^\u0010MR$\u0010`\u001A\u0004\u0018\u00010_8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b`\u0010a\u001A\u0004\bb\u0010c\"\u0004\bd\u0010eR$\u0010g\u001A\u0004\u0018\u00010f8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bg\u0010h\u001A\u0004\bi\u0010j\"\u0004\bk\u0010l\u00A8\u0006m"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/imagegrid/editor/ImageGridEditorActivity;", "Lcom/kakao/keditor/base/KeditorBaseAppCompatActivity;", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/ImageGridCellPickerSupporter;", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/ImageGridCellEditorSupporter;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/L;", "onCreate", "(Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "intent", "onActivityResult", "(IILandroid/content/Intent;)V", "dndStateIdle", "onDeleteClicked", "onConfirmClicked", "close", "onUpdatedImageCount", "Lcom/kakao/keditor/util/eventbus/PluginSpecRequest;", "request", "sendRequestToImageGrid", "(Lcom/kakao/keditor/util/eventbus/PluginSpecRequest;)V", "Lcom/kakao/keditor/plugin/databinding/KeActivityImageGridEditorBinding;", "binding", "Lcom/kakao/keditor/plugin/databinding/KeActivityImageGridEditorBinding;", "getBinding", "()Lcom/kakao/keditor/plugin/databinding/KeActivityImageGridEditorBinding;", "setBinding", "(Lcom/kakao/keditor/plugin/databinding/KeActivityImageGridEditorBinding;)V", "", "origin", "Ljava/lang/String;", "Landroidx/activity/result/f;", "pickerResultLauncher", "Landroidx/activity/result/f;", "editorResultLauncher", "", "isPickerIntentLauncher", "Z", "isEditorIntentLauncher", "Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridItem;", "item$delegate", "Lkotlin/l;", "getItem", "()Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridItem;", "item", "keditorItemIndex$delegate", "getKeditorItemIndex", "()I", "keditorItemIndex", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/ImageGridAdapter;", "imageGridAdapter", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/ImageGridAdapter;", "editorId$delegate", "getEditorId", "editorId", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/editor/ImageGridViewModel;", "vm$delegate", "getVm", "()Lcom/kakao/keditor/plugin/pluginspec/imagegrid/editor/ImageGridViewModel;", "vm", "Landroidx/activity/G;", "onBackPressedCallback", "Landroidx/activity/G;", "getOnBackPressedCallback", "()Landroidx/activity/G;", "setOnBackPressedCallback", "(Landroidx/activity/G;)V", "cellPickerRequestCode", "I", "getCellPickerRequestCode", "setCellPickerRequestCode", "(I)V", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellPickerOpener;", "cellPickerOpener", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellPickerOpener;", "getCellPickerOpener", "()Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellPickerOpener;", "setCellPickerOpener", "(Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellPickerOpener;)V", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellPickerResultHandler;", "cellPickerResultHandler", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellPickerResultHandler;", "getCellPickerResultHandler", "()Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellPickerResultHandler;", "setCellPickerResultHandler", "(Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellPickerResultHandler;)V", "cellEditorRequestCode", "getCellEditorRequestCode", "setCellEditorRequestCode", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellEditorOpener;", "cellEditorOpener", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellEditorOpener;", "getCellEditorOpener", "()Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellEditorOpener;", "setCellEditorOpener", "(Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellEditorOpener;)V", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellEditorResultHandler;", "cellEditorResultHandler", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellEditorResultHandler;", "getCellEditorResultHandler", "()Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellEditorResultHandler;", "setCellEditorResultHandler", "(Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellEditorResultHandler;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ImageGridEditorActivity extends KeditorBaseAppCompatActivity implements ImageGridCellEditorSupporter, ImageGridCellPickerSupporter {
    public KeActivityImageGridEditorBinding binding;
    private CellEditorOpener cellEditorOpener;
    private int cellEditorRequestCode;
    private CellEditorResultHandler cellEditorResultHandler;
    private CellPickerOpener cellPickerOpener;
    private int cellPickerRequestCode;
    private CellPickerResultHandler cellPickerResultHandler;
    private final l editorId$delegate;
    private f editorResultLauncher;
    private ImageGridAdapter imageGridAdapter;
    private boolean isEditorIntentLauncher;
    private boolean isPickerIntentLauncher;
    private final l item$delegate;
    private final l keditorItemIndex$delegate;
    private G onBackPressedCallback;
    private String origin;
    private f pickerResultLauncher;
    private final l vm$delegate;

    public ImageGridEditorActivity() {
        super();
        this.item$delegate = n.lazy(new a() {
            {
                ImageGridEditorActivity.this = imageGridEditorActivity0;
                super(0);
            }

            public final ImageGridItem invoke() {
                Intent intent0 = ImageGridEditorActivity.this.getIntent();
                A.checkNotNullExpressionValue(intent0, "getIntent(...)");
                ImageGridItem imageGridItem0 = (ImageGridItem)IntentKt.getSerializableExtraCompat(intent0, "data", ImageGridItem.class);
                if(imageGridItem0 == null) {
                    throw new IllegalArgumentException("Missing serializable extra DATA: ImageGridItem");
                }
                return imageGridItem0;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.keditorItemIndex$delegate = n.lazy(new a() {
            {
                ImageGridEditorActivity.this = imageGridEditorActivity0;
                super(0);
            }

            public final Integer invoke() {
                return ImageGridEditorActivity.this.getIntent().getIntExtra("keditor_item_index", -1);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.editorId$delegate = n.lazy(new a() {
            {
                ImageGridEditorActivity.this = imageGridEditorActivity0;
                super(0);
            }

            public final Integer invoke() {
                return ImageGridEditorActivity.this.getIntent().getIntExtra("editor_id", -1);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        com.kakao.keditor.plugin.pluginspec.imagegrid.editor.ImageGridEditorActivity.special..inlined.viewModels.default.1 imageGridEditorActivity$special$$inlined$viewModels$default$10 = new a() {
            final ComponentActivity $this_viewModels;

            {
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            public final J0 invoke() {
                return this.$this_viewModels.getDefaultViewModelProviderFactory();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        this.vm$delegate = new ViewModelLazy(kotlin.jvm.internal.G.getOrCreateKotlinClass(ImageGridViewModel.class), new a() {
            final ComponentActivity $this_viewModels;

            {
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            public final O0 invoke() {
                return this.$this_viewModels.getViewModelStore();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, imageGridEditorActivity$special$$inlined$viewModels$default$10, new a(this) {
            final a $extrasProducer;
            final ComponentActivity $this_viewModels;

            {
                this.$extrasProducer = a0;
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final c invoke() {
                a a0 = this.$extrasProducer;
                if(a0 != null) {
                    c c0 = (c)a0.invoke();
                    return c0 == null ? this.$this_viewModels.getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_viewModels.getDefaultViewModelCreationExtras();
            }
        });
        this.onBackPressedCallback = new G() {
            {
                ImageGridEditorActivity.this = imageGridEditorActivity0;
                super(true);
            }

            @Override  // androidx.activity.G
            public void handleOnBackPressed() {
                ImageGridEditorActivity.access$close(ImageGridEditorActivity.this);
            }
        };
        this.cellPickerRequestCode = 2000;
        this.cellPickerOpener = new IntentLauncher() {
            private f cellPickerResultLauncher;

            {
                super();
                this.cellPickerResultLauncher = imageGridEditorActivity0.registerForActivityResult(new p(), new com.kakao.keditor.plugin.pluginspec.imagegrid.editor.a(imageGridEditorActivity0, 3));
            }

            private static final void cellPickerResultLauncher$lambda$1(ImageGridEditorActivity imageGridEditorActivity0, ActivityResult activityResult0) {
                A.checkNotNullParameter(imageGridEditorActivity0, "this$0");
                ImageGridAdapter imageGridAdapter0 = ImageGridEditorActivity.access$getImageGridAdapter$p(imageGridEditorActivity0);
                if(imageGridAdapter0 == null) {
                    A.throwUninitializedPropertyAccessException("imageGridAdapter");
                    imageGridAdapter0 = null;
                }
                ImageGridEditorActivity.access$sendRequestToImageGrid(imageGridEditorActivity0, new OnImageGridSpecCellPickerResult(imageGridEditorActivity0, imageGridAdapter0, -1, activityResult0.getData()));
                ImageGridEditorActivity.access$onUpdatedImageCount(imageGridEditorActivity0);
            }

            @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.CellPickerOpener$IntentLauncher
            public Intent getCellPickerIntent(w w0, int v, List list0, List list1) {
                A.checkNotNullParameter(w0, "activity");
                A.checkNotNullParameter(list1, "currentCells");
                Intent intent0 = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                intent0.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                intent0.setType("image/*");
                return Intent.createChooser(intent0, Keditor.INSTANCE.getContext().getString(string.cd_add_image));
            }

            @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.CellPickerOpener$IntentLauncher
            public f getCellPickerResultLauncher() {
                return this.cellPickerResultLauncher;
            }

            @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.CellPickerOpener$IntentLauncher
            public void setCellPickerResultLauncher(f f0) {
                this.cellPickerResultLauncher = f0;
            }
        };
        this.cellEditorRequestCode = 1000;
        this.cellEditorOpener = new com.kakao.keditor.plugin.pluginspec.imagegrid.CellEditorOpener.IntentLauncher() {
            private f cellEditorResultLauncher;

            {
                super();
                this.cellEditorResultLauncher = imageGridEditorActivity0.registerForActivityResult(new p(), new com.kakao.keditor.plugin.pluginspec.imagegrid.editor.a(imageGridEditorActivity0, 2));
            }

            private static final void cellEditorResultLauncher$lambda$1(ImageGridEditorActivity imageGridEditorActivity0, ActivityResult activityResult0) {
                A.checkNotNullParameter(imageGridEditorActivity0, "this$0");
                ImageGridAdapter imageGridAdapter0 = ImageGridEditorActivity.access$getImageGridAdapter$p(imageGridEditorActivity0);
                if(imageGridAdapter0 == null) {
                    A.throwUninitializedPropertyAccessException("imageGridAdapter");
                    imageGridAdapter0 = null;
                }
                ImageGridEditorActivity.access$sendRequestToImageGrid(imageGridEditorActivity0, new OnImageGridSpecCellEditorResult(imageGridEditorActivity0, imageGridAdapter0, -1, activityResult0.getData()));
            }

            @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.CellEditorOpener$IntentLauncher
            public Intent getCellEditorIntent(w w0, ImageGridCellItem imageGridCellItem0) {
                String s;
                A.checkNotNullParameter(w0, "imageGridEditorActivity");
                Intent intent0 = new Intent("android.intent.action.EDIT");
                if(imageGridCellItem0 == null) {
                    s = "";
                }
                else {
                    s = imageGridCellItem0.getSrc();
                    if(s == null) {
                        s = "";
                    }
                }
                intent0.setDataAndType(Uri.parse(s), "image/*");
                intent0.setFlags(1);
                return intent0;
            }

            @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.CellEditorOpener$IntentLauncher
            public f getCellEditorResultLauncher() {
                return this.cellEditorResultLauncher;
            }

            @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.CellEditorOpener$IntentLauncher
            public void setCellEditorResultLauncher(f f0) {
                this.cellEditorResultLauncher = f0;
            }
        };
    }

    public static final void access$onUpdatedImageCount(ImageGridEditorActivity imageGridEditorActivity0) {
        imageGridEditorActivity0.onUpdatedImageCount();
    }

    private final void close() {
        String s = this.origin;
        ImageGridAdapter imageGridAdapter0 = this.imageGridAdapter;
        if(imageGridAdapter0 == null) {
            A.throwUninitializedPropertyAccessException("imageGridAdapter");
            imageGridAdapter0 = null;
        }
        ImageGridItem imageGridItem0 = imageGridAdapter0.getImageGridItem();
        if(!A.areEqual(s, (imageGridItem0 == null ? null : imageGridItem0.toComparableJsonString()))) {
            Integer integer0 = string.ke_group_cancel_edit_title;
            Integer integer1 = string.ke_group_cancel_edit_body;
            int v = string.ke_do_cancel;
            int v1 = string.ke_no;
            com.kakao.keditor.plugin.pluginspec.imagegrid.editor.ImageGridEditorActivity.close.1 imageGridEditorActivity$close$10 = new a() {
                {
                    ImageGridEditorActivity.this = imageGridEditorActivity0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    ImageGridEditorActivity.this.finish();
                }
            };
            Companion.newInstance$default(KeditorAlertDialog.Companion, integer0, integer1, v, v1, false, imageGridEditorActivity$close$10, 16, null).show(this.getSupportFragmentManager(), null);
            return;
        }
        this.finish();
    }

    private final void dndStateIdle() {
        Keditor.clickEvent$default(Keditor.INSTANCE, "kImageGrid", "dnd", null, 4, null);
    }

    public final KeActivityImageGridEditorBinding getBinding() {
        KeActivityImageGridEditorBinding keActivityImageGridEditorBinding0 = this.binding;
        if(keActivityImageGridEditorBinding0 != null) {
            return keActivityImageGridEditorBinding0;
        }
        A.throwUninitializedPropertyAccessException("binding");
        return null;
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

    private final int getEditorId() {
        return ((Number)this.editorId$delegate.getValue()).intValue();
    }

    private final ImageGridItem getItem() {
        return (ImageGridItem)this.item$delegate.getValue();
    }

    private final int getKeditorItemIndex() {
        return ((Number)this.keditorItemIndex$delegate.getValue()).intValue();
    }

    @Override  // com.kakao.keditor.base.KeditorBaseAppCompatActivity
    public G getOnBackPressedCallback() {
        return this.onBackPressedCallback;
    }

    private final ImageGridViewModel getVm() {
        return (ImageGridViewModel)this.vm$delegate.getValue();
    }

    @Override  // androidx.fragment.app.O
    public void onActivityResult(int v, int v1, Intent intent0) {
        ImageGridAdapter imageGridAdapter0 = null;
        super.onActivityResult(v, v1, intent0);
        if(v1 == -1) {
            if(v == this.getCellEditorRequestCode() && !this.isEditorIntentLauncher) {
                ImageGridAdapter imageGridAdapter1 = this.imageGridAdapter;
                if(imageGridAdapter1 == null) {
                    A.throwUninitializedPropertyAccessException("imageGridAdapter");
                }
                else {
                    imageGridAdapter0 = imageGridAdapter1;
                }
                this.sendRequestToImageGrid(new OnImageGridSpecCellEditorResult(this, imageGridAdapter0, -1, intent0));
                return;
            }
            if(v == this.getCellPickerRequestCode() && !this.isEditorIntentLauncher) {
                ImageGridAdapter imageGridAdapter2 = this.imageGridAdapter;
                if(imageGridAdapter2 == null) {
                    A.throwUninitializedPropertyAccessException("imageGridAdapter");
                }
                else {
                    imageGridAdapter0 = imageGridAdapter2;
                }
                this.sendRequestToImageGrid(new OnImageGridSpecCellPickerResult(this, imageGridAdapter0, -1, intent0));
                this.onUpdatedImageCount();
            }
        }
    }

    private final void onConfirmClicked() {
        this.setResult(-1, this.getIntent());
        Intent intent0 = this.getIntent();
        ImageGridAdapter imageGridAdapter0 = this.imageGridAdapter;
        if(imageGridAdapter0 == null) {
            A.throwUninitializedPropertyAccessException("imageGridAdapter");
            imageGridAdapter0 = null;
        }
        intent0.putExtra("data", imageGridAdapter0.getImageGridItem());
        intent0.putExtra("keditor_item_index", this.getKeditorItemIndex());
        this.finish();
    }

    @Override  // com.kakao.keditor.base.KeditorBaseAppCompatActivity
    public void onCreate(Bundle bundle0) {
        Boolean boolean0;
        super.onCreate(bundle0);
        W w0 = i.setContentView(this, layout.ke_activity_image_grid_editor);
        A.checkNotNullExpressionValue(w0, "setContentView(...)");
        this.setBinding(((KeActivityImageGridEditorBinding)w0));
        this.getBinding().setVm(this.getVm());
        int v = this.getIntent().getIntExtra("editor_id", -1);
        if(this.getItem().getImages().size() > 0) {
            this.getItem().setFocusedImage(0);
        }
        this.origin = this.getItem().toComparableJsonString();
        KeditorImageGridLayout keditorImageGridLayout0 = this.getBinding().keImageGridLayout;
        A.checkNotNullExpressionValue(keditorImageGridLayout0, "keImageGridLayout");
        ImageGridItem imageGridItem0 = this.getItem();
        Keditor keditor0 = Keditor.INSTANCE;
        Integer integer0 = v;
        if(KeditorStandardKt.getOr(keditor0.getLocalConfigs(), integer0, null) == null || !((Map)z.h(keditor0, integer0)).containsKey("representative_image_enabled")) {
            Object object1 = keditor0.getConfig().get("representative_image_enabled");
            if(!(object1 instanceof Boolean)) {
                object1 = null;
            }
            boolean0 = (Boolean)object1;
        }
        else {
            Object object0 = ((Map)z.h(keditor0, integer0)).get("representative_image_enabled");
            if(!(object0 instanceof Boolean)) {
                object0 = null;
            }
            boolean0 = (Boolean)object0;
        }
        if(boolean0 == null) {
            boolean0 = null;
        }
        this.imageGridAdapter = new ImageGridAdapter(keditorImageGridLayout0, imageGridItem0, true, (boolean0 == null ? false : boolean0.booleanValue()));
        this.getBinding().setImageCount(this.getItem().getImages().size());
        this.getBinding().setDragState(DragState.Idle);
        KeditorImageGridLayout keditorImageGridLayout1 = this.getBinding().keImageGridLayout;
        ImageGridAdapter imageGridAdapter0 = this.imageGridAdapter;
        if(imageGridAdapter0 == null) {
            A.throwUninitializedPropertyAccessException("imageGridAdapter");
            imageGridAdapter0 = null;
        }
        keditorImageGridLayout1.setAdapter(imageGridAdapter0);
        keditorImageGridLayout1.setDragAndDropEnabled(true);
        keditorImageGridLayout1.setGuideLineTint(h.getColor(keditorImageGridLayout1.getContext(), color.ke_imagegrid_color_guideline));
        keditorImageGridLayout1.setCellDragListener(new OnCellDragListener() {
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
            public final class WhenMappings {
                public static final int[] $EnumSwitchMapping$0;

                static {
                    int[] arr_v = new int[com.kakao.keditor.plugin.pluginspec.imagegrid.layout.AutoTemplateLayout.DragState.values().length];
                    try {
                        arr_v[com.kakao.keditor.plugin.pluginspec.imagegrid.layout.AutoTemplateLayout.DragState.IDLE.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError unused_ex) {
                    }
                    try {
                        arr_v[com.kakao.keditor.plugin.pluginspec.imagegrid.layout.AutoTemplateLayout.DragState.START_DRAG.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError unused_ex) {
                    }
                    WhenMappings.$EnumSwitchMapping$0 = arr_v;
                }
            }

            {
                ImageGridEditorActivity.this = imageGridEditorActivity0;
                super();
            }

            @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.layout.AutoTemplateLayout$OnCellDragListener
            public void onDragStateChanged(com.kakao.keditor.plugin.pluginspec.imagegrid.layout.AutoTemplateLayout.DragState autoTemplateLayout$DragState0) {
                A.checkNotNullParameter(autoTemplateLayout$DragState0, "dragState");
                switch(WhenMappings.$EnumSwitchMapping$0[autoTemplateLayout$DragState0.ordinal()]) {
                    case 1: {
                        ImageGridEditorActivity.this.getBinding().setDragState(DragState.Idle);
                        ImageGridEditorActivity.this.dndStateIdle();
                        return;
                    }
                    case 2: {
                        ImageGridEditorActivity.this.getBinding().setDragState(DragState.OnDrag);
                    }
                }
            }
        });
        keditorImageGridLayout1.setAnimationEnabled(true);
        keditorImageGridLayout1.setScrollableLayout(this.getBinding().keImageGridScrollView);
        this.setCellEditorRequestCode(this.getIntent().getIntExtra("image_editor_request_code", 2000));
        this.setCellPickerRequestCode(this.getIntent().getIntExtra("image_picker_request_code", 1000));
        this.isPickerIntentLauncher = this.getIntent().getBooleanExtra("cell_picker_is_intent_launcher", false);
        this.isEditorIntentLauncher = this.getIntent().getBooleanExtra("cell_editor_is_intent_launcher", false);
        if(this.isPickerIntentLauncher) {
            this.pickerResultLauncher = this.registerForActivityResult(new p(), new com.kakao.keditor.plugin.pluginspec.imagegrid.editor.a(this, 0));
        }
        if(this.isEditorIntentLauncher) {
            this.editorResultLauncher = this.registerForActivityResult(new p(), new com.kakao.keditor.plugin.pluginspec.imagegrid.editor.a(this, 1));
        }
        kotlinx.coroutines.l.launch$default(androidx.lifecycle.G.getLifecycleScope(this), null, null, new U7.p(null) {
            int label;

            {
                ImageGridEditorActivity.this = imageGridEditorActivity0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.keditor.plugin.pluginspec.imagegrid.editor.ImageGridEditorActivity.onCreate.3(ImageGridEditorActivity.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.keditor.plugin.pluginspec.imagegrid.editor.ImageGridEditorActivity.onCreate.3)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        U u0 = ImageGridEditorActivity.this.getVm().getAction();
                        y y0 = ImageGridEditorActivity.this.getLifecycle();
                        A.checkNotNullExpressionValue(y0, "<get-lifecycle>(...)");
                        kotlinx.coroutines.flow.h h0 = FlowExtKt.flowWithLifecycle(u0, y0, Lifecycle.State.CREATED);
                        com.kakao.keditor.plugin.pluginspec.imagegrid.editor.ImageGridEditorActivity.onCreate.3.1 imageGridEditorActivity$onCreate$3$10 = new kotlinx.coroutines.flow.i() {
                            {
                                ImageGridEditorActivity.this = imageGridEditorActivity0;
                                super();
                            }

                            public final Object emit(Action action0, d d0) {
                                Object object0 = null;
                                if(A.areEqual(action0, OnCloseClicked.INSTANCE)) {
                                    Keditor.clickEvent$default(Keditor.INSTANCE, "kImageGrid", "close", null, 4, null);
                                    ImageGridEditorActivity.this.close();
                                    return L.INSTANCE;
                                }
                                if(A.areEqual(action0, OnDeleteClicked.INSTANCE)) {
                                    Keditor.clickEvent$default(Keditor.INSTANCE, "kImageGrid", "removeImage", null, 4, null);
                                    ImageGridEditorActivity.this.onDeleteClicked();
                                    return L.INSTANCE;
                                }
                                if(action0 instanceof OnAddClicked) {
                                    Keditor.clickEvent$default(Keditor.INSTANCE, "kImageGrid", "addImage", null, 4, null);
                                    if(ImageGridEditorActivity.this.isPickerIntentLauncher) {
                                        List list0 = ImageGridEditorActivity.this.getItem().getImages();
                                        ImageGridEditorActivity.this.openCellPicker(ImageGridEditorActivity.this, 14, null, list0);
                                        return L.INSTANCE;
                                    }
                                    int v = ImageGridEditorActivity.this.getKeditorItemIndex();
                                    List list1 = ImageGridEditorActivity.this.getItem().getImages();
                                    OpenImageGridSpecCellPicker openImageGridSpecCellPicker0 = new OpenImageGridSpecCellPicker(ImageGridEditorActivity.this, v, list1);
                                    ImageGridEditorActivity.this.sendRequestToImageGrid(openImageGridSpecCellPicker0);
                                    return L.INSTANCE;
                                }
                                if(A.areEqual(action0, OnConfirmClicked.INSTANCE)) {
                                    Keditor.clickEvent$default(Keditor.INSTANCE, "kImageGrid", "confirm", null, 4, null);
                                    ImageGridEditorActivity.this.onConfirmClicked();
                                    return L.INSTANCE;
                                }
                                if(A.areEqual(action0, OnEditClicked.INSTANCE)) {
                                    Keditor.clickEvent$default(Keditor.INSTANCE, "kImageGrid", "editImage", null, 4, null);
                                    Keditor.INSTANCE.loadEventWithVersion("photos-android-0.0.0");
                                    if(ImageGridEditorActivity.this.isEditorIntentLauncher) {
                                        ImageGridEditorActivity imageGridEditorActivity0 = ImageGridEditorActivity.this;
                                        ImageGridAdapter imageGridAdapter0 = imageGridEditorActivity0.imageGridAdapter;
                                        if(imageGridAdapter0 == null) {
                                            A.throwUninitializedPropertyAccessException("imageGridAdapter");
                                            imageGridAdapter0 = null;
                                        }
                                        for(Object object1: imageGridAdapter0.getItems()) {
                                            if(((ImageGridCellItem)object1).isFocused()) {
                                                object0 = object1;
                                                break;
                                            }
                                            if(false) {
                                                break;
                                            }
                                        }
                                        imageGridEditorActivity0.openCellEditor(imageGridEditorActivity0, ((ImageGridCellItem)object0));
                                        return L.INSTANCE;
                                    }
                                    ImageGridEditorActivity imageGridEditorActivity1 = ImageGridEditorActivity.this;
                                    ImageGridAdapter imageGridAdapter1 = imageGridEditorActivity1.imageGridAdapter;
                                    if(imageGridAdapter1 == null) {
                                        A.throwUninitializedPropertyAccessException("imageGridAdapter");
                                        imageGridAdapter1 = null;
                                    }
                                    for(Object object2: imageGridAdapter1.getItems()) {
                                        if(((ImageGridCellItem)object2).isFocused()) {
                                            object0 = object2;
                                            break;
                                        }
                                        if(false) {
                                            break;
                                        }
                                    }
                                    imageGridEditorActivity1.sendRequestToImageGrid(new OpenImageGridSpecCellEditor(imageGridEditorActivity1, ((ImageGridCellItem)object0)));
                                }
                                return L.INSTANCE;
                            }

                            @Override  // kotlinx.coroutines.flow.i
                            public Object emit(Object object0, d d0) {
                                return this.emit(((Action)object0), d0);
                            }
                        };
                        this.label = 1;
                        return h0.collect(imageGridEditorActivity$onCreate$3$10, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
        Toast.makeText(this, string.ke_group_edit_hint, 0).show();
    }

    private static final void onCreate$lambda$3$lambda$1(ImageGridEditorActivity imageGridEditorActivity0, ActivityResult activityResult0) {
        A.checkNotNullParameter(imageGridEditorActivity0, "this$0");
        ImageGridAdapter imageGridAdapter0 = imageGridEditorActivity0.imageGridAdapter;
        if(imageGridAdapter0 == null) {
            A.throwUninitializedPropertyAccessException("imageGridAdapter");
            imageGridAdapter0 = null;
        }
        imageGridEditorActivity0.sendRequestToImageGrid(new OnImageGridSpecCellEditorResult(imageGridEditorActivity0, imageGridAdapter0, activityResult0.getResultCode(), activityResult0.getData()));
    }

    private static final void onCreate$lambda$3$lambda$2(ImageGridEditorActivity imageGridEditorActivity0, ActivityResult activityResult0) {
        A.checkNotNullParameter(imageGridEditorActivity0, "this$0");
        ImageGridAdapter imageGridAdapter0 = imageGridEditorActivity0.imageGridAdapter;
        if(imageGridAdapter0 == null) {
            A.throwUninitializedPropertyAccessException("imageGridAdapter");
            imageGridAdapter0 = null;
        }
        imageGridEditorActivity0.sendRequestToImageGrid(new OnImageGridSpecCellPickerResult(imageGridEditorActivity0, imageGridAdapter0, activityResult0.getResultCode(), activityResult0.getData()));
        imageGridEditorActivity0.onUpdatedImageCount();
    }

    private final void onDeleteClicked() {
        ImageGridAdapter imageGridAdapter0 = this.imageGridAdapter;
        ImageGridAdapter imageGridAdapter1 = null;
        if(imageGridAdapter0 == null) {
            A.throwUninitializedPropertyAccessException("imageGridAdapter");
            imageGridAdapter0 = null;
        }
        ImageGridItem imageGridItem0 = imageGridAdapter0.getImageGridItem();
        if(imageGridItem0 != null) {
            int v = imageGridItem0.getFocusedImageIndex();
            imageGridItem0.removeImageAndFocusNext();
            ImageGridAdapter imageGridAdapter2 = this.imageGridAdapter;
            if(imageGridAdapter2 == null) {
                A.throwUninitializedPropertyAccessException("imageGridAdapter");
            }
            else {
                imageGridAdapter1 = imageGridAdapter2;
            }
            imageGridAdapter1.notifyItemRemoved(v);
            this.onUpdatedImageCount();
        }
    }

    private final void onUpdatedImageCount() {
        int v;
        KeActivityImageGridEditorBinding keActivityImageGridEditorBinding0 = this.getBinding();
        ImageGridAdapter imageGridAdapter0 = this.imageGridAdapter;
        if(imageGridAdapter0 == null) {
            A.throwUninitializedPropertyAccessException("imageGridAdapter");
            imageGridAdapter0 = null;
        }
        ImageGridItem imageGridItem0 = imageGridAdapter0.getImageGridItem();
        if(imageGridItem0 == null) {
            v = 0;
        }
        else {
            List list0 = imageGridItem0.getImages();
            v = list0 == null ? 0 : list0.size();
        }
        keActivityImageGridEditorBinding0.setImageCount(v);
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridCellEditorSupporter
    public void openCellEditor(Activity activity0, ImageGridCellItem imageGridCellItem0) {
        DefaultImpls.openCellEditor(this, activity0, imageGridCellItem0);
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridCellPickerSupporter
    public void openCellPicker(Activity activity0, int v, List list0, List list1) {
        com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridCellPickerSupporter.DefaultImpls.openCellPicker(this, activity0, v, list0, list1);
    }

    private final void sendRequestToImageGrid(PluginSpecRequest pluginSpecRequest0) {
        int v = this.getEditorId();
        PluginSpecRequester.INSTANCE.request(pluginSpecRequest0, v);
    }

    public final void setBinding(KeActivityImageGridEditorBinding keActivityImageGridEditorBinding0) {
        A.checkNotNullParameter(keActivityImageGridEditorBinding0, "<set-?>");
        this.binding = keActivityImageGridEditorBinding0;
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

    @Override  // com.kakao.keditor.base.KeditorBaseAppCompatActivity
    public void setOnBackPressedCallback(G g0) {
        this.onBackPressedCallback = g0;
    }
}

