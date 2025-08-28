package com.kakao.keditor.plugin.itemspec.imagegrid;

import U7.l;
import Va.b;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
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
import com.kakao.keditor.KeditorView;
import com.kakao.keditor.cdm.CDM.Item;
import com.kakao.keditor.media.MediaItemDecoration;
import com.kakao.keditor.plugin.HasItemDecoration;
import com.kakao.keditor.plugin.KeditorItemType;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.attrs.Alignment;
import com.kakao.keditor.plugin.attrs.item.MobileStyle;
import com.kakao.keditor.plugin.databinding.KeItemImageGridBinding;
import com.kakao.keditor.plugin.databinding.KeToolbarImageGridMenuBindingImpl;
import com.kakao.keditor.plugin.itemspec.ItemValidatorKt;
import com.kakao.keditor.plugin.itemspec.RootItemSpec;
import com.kakao.keditor.plugin.itemspec.menulistener.MediaMenuClickListener.DefaultImpls;
import com.kakao.keditor.plugin.itemspec.menulistener.MediaMenuClickListener;
import com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridAdapter;
import com.kakao.keditor.plugin.pluginspec.imagegrid.layout.AutoTemplateLayout.Adapter;
import com.kakao.keditor.plugin.pluginspec.imagegrid.layout.KeditorImageGridLayout;
import com.kakao.keditor.standard.EditTextStandardKt;
import com.kakao.keditor.standard.KeditorStandardKt;
import com.kakao.keditor.util.eventbus.KeEvent;
import com.kakao.keditor.util.eventbus.PluginSpecRequest.EditKeditorItem;
import com.kakao.keditor.util.eventbus.ViewRequest.RefreshPosition;
import com.kakao.keditor.util.eventbus.ViewRequest.RemoveItem;
import com.kakao.keditor.util.eventbus.ViewRequest.UpdateRepresentState;
import com.kakao.keditor.util.eventbus.ViewRequest;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.G0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@KeditorItemType(type = "imageGrid")
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000E\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007\u00A2\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000B\u001A\u00020\n2\u0012\u0010\t\u001A\u000E\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0002\u00A2\u0006\u0004\b\u000B\u0010\fJ\u000F\u0010\r\u001A\u00020\u0002H\u0016\u00A2\u0006\u0004\b\r\u0010\u000EJ3\u0010\u0014\u001A\u00020\u00022\u0006\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\u0012\u001A\u00020\u00112\u0012\u0010\u0013\u001A\u000E\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0014\u00A2\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001A\u00020\u00112\u0006\u0010\u0012\u001A\u00020\u0002H\u0014\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u000F\u0010\u0019\u001A\u00020\u0018H\u0016\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u001F\u0010 \u001A\u00020\u001F2\u0006\u0010\u001C\u001A\u00020\u001B2\u0006\u0010\u001E\u001A\u00020\u001DH\u0016\u00A2\u0006\u0004\b \u0010!J/\u0010)\u001A\u00020(2\u0006\u0010\"\u001A\u00020\u001F2\u0006\u0010\u0012\u001A\u00020#2\u0006\u0010%\u001A\u00020$2\u0006\u0010\'\u001A\u00020&H\u0016\u00A2\u0006\u0004\b)\u0010*J\u0017\u0010+\u001A\u00020(2\u0006\u0010\u0010\u001A\u00020\u000FH\u0016\u00A2\u0006\u0004\b+\u0010,J#\u0010-\u001A\u00020(2\b\u0010\u0012\u001A\u0004\u0018\u00010#2\b\u0010\"\u001A\u0004\u0018\u00010\u001FH\u0016\u00A2\u0006\u0004\b-\u0010.J\u000F\u00100\u001A\u00020/H\u0016\u00A2\u0006\u0004\b0\u00101J!\u00105\u001A\u00020(2\b\u00102\u001A\u0004\u0018\u00010\u001F2\u0006\u00104\u001A\u000203H\u0016\u00A2\u0006\u0004\b5\u00106R\"\u00107\u001A\u00020$8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b7\u00108\u001A\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0016\u0010=\u001A\u00020$8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b=\u00108R\"\u0010>\u001A\u00020$8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b>\u00108\u001A\u0004\b?\u0010:\"\u0004\b@\u0010<R\"\u0010A\u001A\u00020$8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bA\u00108\u001A\u0004\bB\u0010:\"\u0004\bC\u0010<R\"\u0010D\u001A\u00020\u001F8\u0016@\u0016X\u0096.\u00A2\u0006\u0012\n\u0004\bD\u0010E\u001A\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010K\u001A\u00020J8\u0006@\u0006X\u0086.\u00A2\u0006\u0012\n\u0004\bK\u0010L\u001A\u0004\bM\u0010N\"\u0004\bO\u0010P\u00A8\u0006Q"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridItemSpec;", "Lcom/kakao/keditor/plugin/itemspec/RootItemSpec;", "Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridItem;", "Lcom/kakao/keditor/plugin/HasItemDecoration;", "<init>", "()V", "", "", "", "map", "Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridCellItem;", "mapToCellItem", "(Ljava/util/Map;)Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridCellItem;", "createKeditorItem", "()Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridItem;", "Landroid/content/Context;", "context", "Lcom/kakao/keditor/cdm/CDM$Item;", "item", "attr", "toKeditorItem", "(Landroid/content/Context;Lcom/kakao/keditor/cdm/CDM$Item;Ljava/util/Map;)Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridItem;", "toCdmItem", "(Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridItem;)Lcom/kakao/keditor/cdm/CDM$Item;", "Landroidx/recyclerview/widget/a1;", "itemDecoration", "()Landroidx/recyclerview/widget/a1;", "Landroid/view/ViewGroup;", "parent", "Landroid/view/LayoutInflater;", "layoutInflater", "Landroid/view/View;", "onViewCreated", "(Landroid/view/ViewGroup;Landroid/view/LayoutInflater;)Landroid/view/View;", "view", "Lcom/kakao/keditor/KeditorItem;", "", "position", "Lcom/kakao/keditor/KeditorState;", "editorState", "Lkotlin/L;", "onItemBound", "(Landroid/view/View;Lcom/kakao/keditor/KeditorItem;ILcom/kakao/keditor/KeditorState;)V", "createContextMenu", "(Landroid/content/Context;)V", "bind", "(Lcom/kakao/keditor/KeditorItem;Landroid/view/View;)V", "Landroidx/databinding/W;", "getContextMenuBinding", "()Landroidx/databinding/W;", "itemView", "Lcom/kakao/keditor/util/eventbus/ViewRequest;", "request", "onRenderingRequest", "(Landroid/view/View;Lcom/kakao/keditor/util/eventbus/ViewRequest;)V", "editorId", "I", "getEditorId", "()I", "setEditorId", "(I)V", "maxImageCount", "layout", "getLayout", "setLayout", "contextMenulayout", "getContextMenulayout", "setContextMenulayout", "contextMenuLayoutView", "Landroid/view/View;", "getContextMenuLayoutView", "()Landroid/view/View;", "setContextMenuLayoutView", "(Landroid/view/View;)V", "Lcom/kakao/keditor/plugin/databinding/KeToolbarImageGridMenuBindingImpl;", "menuBinding", "Lcom/kakao/keditor/plugin/databinding/KeToolbarImageGridMenuBindingImpl;", "getMenuBinding", "()Lcom/kakao/keditor/plugin/databinding/KeToolbarImageGridMenuBindingImpl;", "setMenuBinding", "(Lcom/kakao/keditor/plugin/databinding/KeToolbarImageGridMenuBindingImpl;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ImageGridItemSpec extends RootItemSpec implements HasItemDecoration {
    public View contextMenuLayoutView;
    private int contextMenulayout;
    private int editorId;
    private int layout;
    private int maxImageCount;
    public KeToolbarImageGridMenuBindingImpl menuBinding;

    public ImageGridItemSpec() {
        super();
        this.maxImageCount = 14;
        this.layout = layout.ke_item_image_grid;
        this.contextMenulayout = layout.ke_toolbar_image_grid_menu;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ContextMenuHandler
    public void bind(KeditorItem keditorItem0, View view0) {
        KeToolbarImageGridMenuBindingImpl keToolbarImageGridMenuBindingImpl0 = this.getMenuBinding();
        A.checkNotNull(keditorItem0, "null cannot be cast to non-null type com.kakao.keditor.plugin.itemspec.imagegrid.ImageGridItem");
        keToolbarImageGridMenuBindingImpl0.setImageGrid(((ImageGridItem)keditorItem0));
        int v = this.indexOf(keditorItem0);
        this.getMenuBinding().setMediaMenuListener(new MediaMenuClickListener(this) {
            final int $currentPosition;

            {
                this.$currentPosition = v;
                ImageGridItemSpec.this = imageGridItemSpec0;
                super();
            }

            @Override  // com.kakao.keditor.plugin.itemspec.menulistener.MediaMenuClickListener
            public void onAlignmentChanged(Alignment alignment0) {
                DefaultImpls.onAlignmentChanged(this, alignment0);
            }

            @Override  // com.kakao.keditor.plugin.itemspec.menulistener.MediaMenuClickListener
            public void onEditImageClicked() {
            }

            @Override  // com.kakao.keditor.plugin.itemspec.menulistener.MediaMenuClickListener
            public void onEditImageGridClicked() {
                KeditorItem keditorItem0 = ImageGridItemSpec.this.getItem(this.$currentPosition);
                EditKeditorItem pluginSpecRequest$EditKeditorItem0 = new EditKeditorItem("imageGrid", this.$currentPosition, keditorItem0);
                KeEvent.INSTANCE.postInScope(pluginSpecRequest$EditKeditorItem0);
                Keditor.clickEvent$default(Keditor.INSTANCE, "imagegrid-toolbar", "edit", null, 4, null);
            }

            @Override  // com.kakao.keditor.plugin.itemspec.menulistener.MediaMenuClickListener
            public void onLinkClicked() {
            }

            @Override  // com.kakao.keditor.plugin.itemspec.menulistener.MediaMenuClickListener
            public void onMobileStyleChangeClicked(MobileStyle mobileStyle0) {
                DefaultImpls.onMobileStyleChangeClicked(this, mobileStyle0);
            }

            @Override  // com.kakao.keditor.plugin.itemspec.menulistener.MediaMenuClickListener
            public void onRemoveMenuClicked() {
                RemoveItem viewRequest$RemoveItem0 = new RemoveItem(this.$currentPosition, false, 2, null);
                KeEvent.INSTANCE.postInScope(viewRequest$RemoveItem0);
                Keditor.clickEvent$default(Keditor.INSTANCE, "imagegrid-toolbar", "remove", null, 4, null);
            }
        });
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ContextMenuHandler
    public void createContextMenu(Context context0) {
        A.checkNotNullParameter(context0, "context");
        W w0 = i.inflate(LayoutInflater.from(context0), this.getContextMenulayout(), null, false);
        A.checkNotNullExpressionValue(w0, "inflate(...)");
        this.setMenuBinding(((KeToolbarImageGridMenuBindingImpl)w0));
        View view0 = this.getMenuBinding().getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        this.setContextMenuLayoutView(view0);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public KeditorItem createKeditorItem() {
        return this.createKeditorItem();
    }

    public ImageGridItem createKeditorItem() {
        return new ImageGridItem(null, null, null, 7, null);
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

    @Override  // com.kakao.keditor.plugin.itemspec.RootItemSpec
    public int getLayout() {
        return this.layout;
    }

    public final KeToolbarImageGridMenuBindingImpl getMenuBinding() {
        KeToolbarImageGridMenuBindingImpl keToolbarImageGridMenuBindingImpl0 = this.menuBinding;
        if(keToolbarImageGridMenuBindingImpl0 != null) {
            return keToolbarImageGridMenuBindingImpl0;
        }
        A.throwUninitializedPropertyAccessException("menuBinding");
        return null;
    }

    @Override  // com.kakao.keditor.plugin.HasItemDecoration
    public a1 itemDecoration() {
        return MediaItemDecoration.INSTANCE;
    }

    private final ImageGridCellItem mapToCellItem(Map map0) {
        String s;
        ImageGridCellItem imageGridCellItem0 = new ImageGridCellItem(null, 0, 0, 0.0, null, null, null, false, false, 0x1FF, null);
        Object object0 = ItemValidatorKt.pop(map0, "src", true);
        if(object0 == null) {
            s = "";
        }
        else {
            s = object0.toString();
            if(s == null) {
                s = "";
            }
        }
        imageGridCellItem0.setSrc(s);
        Object object1 = ItemValidatorKt.pop(map0, "originWidth", true);
        String s1 = null;
        Number number0 = object1 instanceof Number ? ((Number)object1) : null;
        imageGridCellItem0.setOriginWidth((number0 == null ? 0 : number0.intValue()));
        Object object2 = ItemValidatorKt.pop(map0, "originHeight", true);
        Number number1 = object2 instanceof Number ? ((Number)object2) : null;
        imageGridCellItem0.setOriginHeight((number1 == null ? 0 : number1.intValue()));
        Object object3 = ItemValidatorKt.pop(map0, "widthPercent", true);
        Double double0 = object3 instanceof Double ? ((Double)object3) : null;
        imageGridCellItem0.setWidthPercent((double0 == null ? 0.0 : ((double)double0)));
        Object object4 = ItemValidatorKt.pop$default(map0, "alt", false, 2, null);
        if(object4 != null) {
            s1 = object4.toString();
        }
        imageGridCellItem0.setAlt(s1);
        imageGridCellItem0.setBypassStored(map0);
        return imageGridCellItem0;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ItemViewHandler
    public void onItemBound(View view0, KeditorItem keditorItem0, int v, KeditorState keditorState0) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(keditorItem0, "item");
        A.checkNotNullParameter(keditorState0, "editorState");
        KeItemImageGridBinding keItemImageGridBinding0 = (KeItemImageGridBinding)i.bind(view0);
        if(keItemImageGridBinding0 != null) {
            keItemImageGridBinding0.setImageGridItem(((ImageGridItem)keditorItem0));
            keItemImageGridBinding0.setHasFocus(v == keditorState0.getFocusedItemPosition());
            Adapter autoTemplateLayout$Adapter0 = keItemImageGridBinding0.keImageGridLayout.getAdapter();
            ImageGridAdapter imageGridAdapter0 = autoTemplateLayout$Adapter0 instanceof ImageGridAdapter ? ((ImageGridAdapter)autoTemplateLayout$Adapter0) : null;
            if(imageGridAdapter0 != null) {
                if(!A.areEqual(imageGridAdapter0.getImageGridItem(), keditorItem0)) {
                    imageGridAdapter0.setImageGridItem(((ImageGridItem)keditorItem0));
                    imageGridAdapter0.notifyDataSetChanged();
                }
                ((ImageGridItem)keditorItem0).consumePendingClearRepresentViewIndex(new l() {
                    final ImageGridAdapter $this_run;

                    {
                        this.$this_run = imageGridAdapter0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((Number)object0).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(int v) {
                        this.$this_run.notifyItemChanged(v);
                    }
                });
            }
        }
    }

    @Override  // com.kakao.keditor.plugin.itemspec.RootItemSpec
    public void onRenderingRequest(View view0, ViewRequest viewRequest0) {
        A.checkNotNullParameter(viewRequest0, "request");
        if(viewRequest0 instanceof UpdateRepresentState) {
            KeditorItem keditorItem0 = ((UpdateRepresentState)viewRequest0).getItem();
            ImageGridItem imageGridItem0 = keditorItem0 instanceof ImageGridItem ? ((ImageGridItem)keditorItem0) : null;
            if(imageGridItem0 != null) {
                if(!((UpdateRepresentState)viewRequest0).isSet()) {
                    imageGridItem0.clearRepresentativeInternal();
                }
                RefreshPosition viewRequest$RefreshPosition0 = new RefreshPosition(((UpdateRepresentState)viewRequest0).getPosition());
                KeEvent.INSTANCE.postInScope(viewRequest$RefreshPosition0);
            }
        }
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ItemViewHandler
    public View onViewCreated(ViewGroup viewGroup0, LayoutInflater layoutInflater0) {
        Double double1;
        Boolean boolean0;
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(layoutInflater0, "layoutInflater");
        boolean z = false;
        KeItemImageGridBinding keItemImageGridBinding0 = (KeItemImageGridBinding)i.inflate(layoutInflater0, this.getLayout(), viewGroup0, false);
        KeditorImageGridLayout keditorImageGridLayout0 = keItemImageGridBinding0.keImageGridLayout;
        A.checkNotNullExpressionValue(keditorImageGridLayout0, "keImageGridLayout");
        Keditor keditor0 = Keditor.INSTANCE;
        Integer integer0 = this.getEditorId();
        Double double0 = null;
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
        if(boolean0 != null) {
            z = boolean0.booleanValue();
        }
        ImageGridAdapter imageGridAdapter0 = new ImageGridAdapter(keditorImageGridLayout0, null, false, z, 6, null);
        keItemImageGridBinding0.keImageGridLayout.setAdapter(imageGridAdapter0);
        Integer integer1 = this.getEditorId();
        if(KeditorStandardKt.getOr(keditor0.getLocalConfigs(), integer1, null) == null || !((Map)z.h(keditor0, integer1)).containsKey("image_grid_max_count")) {
            Object object3 = keditor0.getConfig().get("image_grid_max_count");
            if(!(object3 instanceof Double)) {
                object3 = null;
            }
            double1 = (Double)object3;
        }
        else {
            Object object2 = ((Map)z.h(keditor0, integer1)).get("image_grid_max_count");
            if(!(object2 instanceof Double)) {
                object2 = null;
            }
            double1 = (Double)object2;
        }
        if(double1 != null) {
            double0 = double1;
        }
        this.maxImageCount = double0 == null ? 14 : ((int)(((double)double0)));
        b b0 = new b(this, 3);
        keItemImageGridBinding0.keItemImageGridLayoutWrapper.setOnFocusChangeListener(b0);
        A.checkNotNullExpressionValue(keItemImageGridBinding0.keItemImageGridCaptionEditText, "keItemImageGridCaptionEditText");
        EditTextStandardKt.applyCustomFont(keItemImageGridBinding0.keItemImageGridCaptionEditText);
        A.checkNotNullExpressionValue(keItemImageGridBinding0.keItemImageGridCaptionEditText, "keItemImageGridCaptionEditText");
        com.kakao.keditor.plugin.itemspec.imagegrid.ImageGridItemSpec.onViewCreated..inlined.addTextChangedListener.default.1 imageGridItemSpec$onViewCreated$$inlined$addTextChangedListener$default$10 = new TextWatcher(this) {
            final KeItemImageGridBinding $binding$inlined;

            {
                this.$binding$inlined = keItemImageGridBinding0;
                ImageGridItemSpec.this = imageGridItemSpec0;
                super();
            }

            @Override  // android.text.TextWatcher
            public void afterTextChanged(Editable editable0) {
            }

            @Override  // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
            }

            @Override  // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
                if(v2 == 1 && charSequence0 != null && charSequence0.length() > 0 && charSequence0.length() > v && charSequence0.charAt(v) == 10) {
                    this.$binding$inlined.keItemImageGridCaptionEditText.getText().delete(v, v + 1);
                }
                View view0 = this.$binding$inlined.getRoot();
                A.checkNotNullExpressionValue(view0, "getRoot(...)");
                com.kakao.keditor.plugin.itemspec.imagegrid.ImageGridItemSpec.onViewCreated.2.1 imageGridItemSpec$onViewCreated$2$10 = new com.kakao.keditor.plugin.itemspec.imagegrid.ImageGridItemSpec.onViewCreated.2.1(charSequence0);
                ImageGridItemSpec.this.ifFoundItem(view0, imageGridItemSpec$onViewCreated$2$10);
            }
        };
        keItemImageGridBinding0.keItemImageGridCaptionEditText.addTextChangedListener(imageGridItemSpec$onViewCreated$$inlined$addTextChangedListener$default$10);
        View view0 = keItemImageGridBinding0.getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridItem;", "it", "Lkotlin/L;", "invoke", "(Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridItem;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.keditor.plugin.itemspec.imagegrid.ImageGridItemSpec.onViewCreated.2.1 extends Lambda implements l {
            final CharSequence $s;

            public com.kakao.keditor.plugin.itemspec.imagegrid.ImageGridItemSpec.onViewCreated.2.1(CharSequence charSequence0) {
                this.$s = charSequence0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((ImageGridItem)object0));
                return L.INSTANCE;
            }

            public final void invoke(ImageGridItem imageGridItem0) {
                A.checkNotNullParameter(imageGridItem0, "it");
                imageGridItem0.setCaption(String.valueOf(this.$s));
            }
        }

    }

    private static final void onViewCreated$lambda$11(ImageGridItemSpec imageGridItemSpec0, View view0, boolean z) {
        A.checkNotNullParameter(imageGridItemSpec0, "this$0");
        if(z) {
            KeditorView keditorView0 = imageGridItemSpec0.findKeditorView();
            if(keditorView0 != null) {
                keditorView0.stopScroll();
            }
        }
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

    public final void setMenuBinding(KeToolbarImageGridMenuBindingImpl keToolbarImageGridMenuBindingImpl0) {
        A.checkNotNullParameter(keToolbarImageGridMenuBindingImpl0, "<set-?>");
        this.menuBinding = keToolbarImageGridMenuBindingImpl0;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public Item toCdmItem(KeditorItem keditorItem0) {
        return this.toCdmItem(((ImageGridItem)keditorItem0));
    }

    public Item toCdmItem(ImageGridItem imageGridItem0) {
        A.checkNotNullParameter(imageGridItem0, "item");
        String s = imageGridItem0.getType();
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        linkedHashMap0.put("caption", imageGridItem0.getCaption());
        ArrayList arrayList0 = new ArrayList();
        Iterable iterable0 = imageGridItem0.getImages();
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            Map map0 = G0.toMutableMap(((ImageGridCellItem)object0).toMap());
            map0.putAll(((ImageGridCellItem)object0).getBypassStored());
            arrayList1.add(map0);
        }
        List list0 = s0.toMutableList(arrayList1);
        int v = 0;
        for(Object object1: imageGridItem0.getShape()) {
            int v1 = ((Number)object1).intValue() + v;
            arrayList0.add(s0.toMutableList(list0.subList(v, v1)));
            v = v1;
        }
        linkedHashMap0.put("images", arrayList0);
        return new Item(s, linkedHashMap0, null, 4, null);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public KeditorItem toKeditorItem(Context context0, Item cDM$Item0, Map map0) {
        return this.toKeditorItem(context0, cDM$Item0, map0);
    }

    public ImageGridItem toKeditorItem(Context context0, Item cDM$Item0, Map map0) {
        String s;
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(cDM$Item0, "item");
        A.checkNotNullParameter(map0, "attr");
        ImageGridItem imageGridItem0 = new ImageGridItem(null, null, null, 7, null);
        Object object0 = ItemValidatorKt.pop$default(map0, "caption", false, 2, null);
        if(object0 == null) {
            s = "";
        }
        else {
            s = object0.toString();
            if(s == null) {
                s = "";
            }
        }
        imageGridItem0.setCaption(s);
        Object object1 = ItemValidatorKt.pop(map0, "images", true);
        A.checkNotNull(object1, "null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.Any>>>");
        ArrayList arrayList0 = new ArrayList();
        for(Object object2: ((List)object1)) {
            for(Object object3: ((List)object2)) {
                arrayList0.add(this.mapToCellItem(G0.toMutableMap(((Map)object3))));
            }
        }
        imageGridItem0.setImages(arrayList0);
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(((List)object1), 10));
        for(Object object4: ((List)object1)) {
            arrayList1.add(((List)object4).size());
        }
        imageGridItem0.setShape(arrayList1);
        return imageGridItem0;
    }
}

