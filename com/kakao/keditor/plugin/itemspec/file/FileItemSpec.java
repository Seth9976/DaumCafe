package com.kakao.keditor.plugin.itemspec.file;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.W;
import androidx.databinding.i;
import androidx.recyclerview.widget.a1;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.KeditorState;
import com.kakao.keditor.cdm.CDM.Item;
import com.kakao.keditor.plugin.HasItemDecoration;
import com.kakao.keditor.plugin.KeditorItemType;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.attrs.Alignment;
import com.kakao.keditor.plugin.attrs.AlignmentType.Others;
import com.kakao.keditor.plugin.attrs.item.Location;
import com.kakao.keditor.plugin.databinding.KeItemFileBinding;
import com.kakao.keditor.plugin.databinding.KeToolbarSimpleAlignmentMenuBinding;
import com.kakao.keditor.plugin.itemspec.ItemValidatorKt;
import com.kakao.keditor.plugin.itemspec.RootItemSpec;
import com.kakao.keditor.plugin.itemspec.menulistener.SimpleAlignMenuClickListener;
import com.kakao.keditor.standard.EditTextStandardKt;
import com.kakao.keditor.standard.ViewStandardKt;
import com.kakao.keditor.util.eventbus.KeEvent;
import com.kakao.keditor.util.eventbus.ViewRequest.RemoveItem;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.F0;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.t;
import kotlin.text.Regex;

@KeditorItemType(type = "file")
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000E\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007\u00A2\u0006\u0004\b\u0004\u0010\u0005J\u000F\u0010\u0007\u001A\u00020\u0006H\u0016\u00A2\u0006\u0004\b\u0007\u0010\bJ3\u0010\u0011\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\t2\u0006\u0010\f\u001A\u00020\u000B2\u0012\u0010\u0010\u001A\u000E\u0012\u0004\u0012\u00020\u000E\u0012\u0004\u0012\u00020\u000F0\rH\u0014\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001A\u00020\u000B2\u0006\u0010\f\u001A\u00020\u0002H\u0014\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u000F\u0010\u0016\u001A\u00020\u0015H\u0016\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u001F\u0010\u001D\u001A\u00020\u001C2\u0006\u0010\u0019\u001A\u00020\u00182\u0006\u0010\u001B\u001A\u00020\u001AH\u0016\u00A2\u0006\u0004\b\u001D\u0010\u001EJ/\u0010%\u001A\u00020$2\u0006\u0010\u001F\u001A\u00020\u001C2\u0006\u0010\f\u001A\u00020\u00062\u0006\u0010!\u001A\u00020 2\u0006\u0010#\u001A\u00020\"H\u0016\u00A2\u0006\u0004\b%\u0010&J\u0017\u0010\'\u001A\u00020$2\u0006\u0010\n\u001A\u00020\tH\u0016\u00A2\u0006\u0004\b\'\u0010(J#\u0010)\u001A\u00020$2\b\u0010\f\u001A\u0004\u0018\u00010\u00062\b\u0010\u001F\u001A\u0004\u0018\u00010\u001CH\u0016\u00A2\u0006\u0004\b)\u0010*J\u000F\u0010,\u001A\u00020+H\u0016\u00A2\u0006\u0004\b,\u0010-R\"\u0010.\u001A\u00020 8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b.\u0010/\u001A\u0004\b0\u00101\"\u0004\b2\u00103R,\u00106\u001A\u0014\u0012\u0004\u0012\u00020\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000E05048\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b6\u00107\u001A\u0004\b8\u00109R\"\u0010:\u001A\u00020 8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b:\u0010/\u001A\u0004\b;\u00101\"\u0004\b<\u00103R\"\u0010=\u001A\u00020 8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b=\u0010/\u001A\u0004\b>\u00101\"\u0004\b?\u00103R\"\u0010@\u001A\u00020\u001C8\u0016@\u0016X\u0096.\u00A2\u0006\u0012\n\u0004\b@\u0010A\u001A\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010G\u001A\u00020F8\u0006@\u0006X\u0086.\u00A2\u0006\u0012\n\u0004\bG\u0010H\u001A\u0004\bI\u0010J\"\u0004\bK\u0010L\u00A8\u0006M"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/file/FileItemSpec;", "Lcom/kakao/keditor/plugin/itemspec/RootItemSpec;", "Lcom/kakao/keditor/plugin/itemspec/file/FileItem;", "Lcom/kakao/keditor/plugin/HasItemDecoration;", "<init>", "()V", "Lcom/kakao/keditor/KeditorItem;", "createKeditorItem", "()Lcom/kakao/keditor/KeditorItem;", "Landroid/content/Context;", "context", "Lcom/kakao/keditor/cdm/CDM$Item;", "item", "", "", "", "attr", "toKeditorItem", "(Landroid/content/Context;Lcom/kakao/keditor/cdm/CDM$Item;Ljava/util/Map;)Lcom/kakao/keditor/plugin/itemspec/file/FileItem;", "toCdmItem", "(Lcom/kakao/keditor/plugin/itemspec/file/FileItem;)Lcom/kakao/keditor/cdm/CDM$Item;", "Lcom/kakao/keditor/plugin/itemspec/file/FileItemDecoration;", "itemDecoration", "()Lcom/kakao/keditor/plugin/itemspec/file/FileItemDecoration;", "Landroid/view/ViewGroup;", "parent", "Landroid/view/LayoutInflater;", "layoutInflater", "Landroid/view/View;", "onViewCreated", "(Landroid/view/ViewGroup;Landroid/view/LayoutInflater;)Landroid/view/View;", "view", "", "position", "Lcom/kakao/keditor/KeditorState;", "editorState", "Lkotlin/L;", "onItemBound", "(Landroid/view/View;Lcom/kakao/keditor/KeditorItem;ILcom/kakao/keditor/KeditorState;)V", "createContextMenu", "(Landroid/content/Context;)V", "bind", "(Lcom/kakao/keditor/KeditorItem;Landroid/view/View;)V", "Landroidx/databinding/W;", "getContextMenuBinding", "()Landroidx/databinding/W;", "editorId", "I", "getEditorId", "()I", "setEditorId", "(I)V", "", "", "knownEnumValues", "Ljava/util/Map;", "getKnownEnumValues", "()Ljava/util/Map;", "layout", "getLayout", "setLayout", "contextMenulayout", "getContextMenulayout", "setContextMenulayout", "contextMenuLayoutView", "Landroid/view/View;", "getContextMenuLayoutView", "()Landroid/view/View;", "setContextMenuLayoutView", "(Landroid/view/View;)V", "Lcom/kakao/keditor/plugin/databinding/KeToolbarSimpleAlignmentMenuBinding;", "menuBinding", "Lcom/kakao/keditor/plugin/databinding/KeToolbarSimpleAlignmentMenuBinding;", "getMenuBinding", "()Lcom/kakao/keditor/plugin/databinding/KeToolbarSimpleAlignmentMenuBinding;", "setMenuBinding", "(Lcom/kakao/keditor/plugin/databinding/KeToolbarSimpleAlignmentMenuBinding;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class FileItemSpec extends RootItemSpec implements HasItemDecoration {
    public View contextMenuLayoutView;
    private int contextMenulayout;
    private int editorId;
    private final Map knownEnumValues;
    private int layout;
    public KeToolbarSimpleAlignmentMenuBinding menuBinding;

    public FileItemSpec() {
        super();
        this.knownEnumValues = F0.mapOf(t.to("align", Alignment.Companion.typeSet()));
        this.layout = layout.ke_item_file;
        this.contextMenulayout = layout.ke_toolbar_simple_alignment_menu;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ContextMenuHandler
    public void bind(KeditorItem keditorItem0, View view0) {
        A.checkNotNull(keditorItem0, "null cannot be cast to non-null type com.kakao.keditor.plugin.itemspec.file.FileItem");
        this.getMenuBinding().setAlignment(((FileItem)keditorItem0).getAlignment());
        this.getMenuBinding().setAlignMenuClickListener(new SimpleAlignMenuClickListener(this) {
            final KeditorItem $item;

            {
                this.$item = keditorItem0;
                FileItemSpec.this = fileItemSpec0;
                super();
            }

            @Override  // com.kakao.keditor.plugin.itemspec.menulistener.SimpleAlignMenuClickListener
            public void onAlignmentClicked(Alignment alignment0) {
                A.checkNotNullParameter(alignment0, "alignment");
                Alignment alignment1 = alignment0.next(Others.INSTANCE);
                ((FileItem)this.$item).setAlignment(alignment1);
                FileItemSpec.this.getMenuBinding().setAlignment(((FileItem)this.$item).getAlignment());
                String s = ((FileItem)this.$item).getAlignment().toCdmValue(Others.INSTANCE);
                Keditor.clickEvent$default(Keditor.INSTANCE, "file-toolbar", s, null, 4, null);
            }

            @Override  // com.kakao.keditor.plugin.itemspec.menulistener.SimpleAlignMenuClickListener
            public void onRemoveMenuClicked() {
                RemoveItem viewRequest$RemoveItem0 = new RemoveItem(FileItemSpec.this.indexOf(this.$item), false, 2, null);
                KeEvent.INSTANCE.postInScope(viewRequest$RemoveItem0);
                Keditor.clickEvent$default(Keditor.INSTANCE, "file-toolbar", "remove", null, 4, null);
            }
        });
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ContextMenuHandler
    public void createContextMenu(Context context0) {
        A.checkNotNullParameter(context0, "context");
        W w0 = i.inflate(LayoutInflater.from(context0), this.getContextMenulayout(), null, false);
        A.checkNotNullExpressionValue(w0, "inflate(...)");
        this.setMenuBinding(((KeToolbarSimpleAlignmentMenuBinding)w0));
        View view0 = this.getMenuBinding().getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        this.setContextMenuLayoutView(view0);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public KeditorItem createKeditorItem() {
        return new FileItem();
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

    public final KeToolbarSimpleAlignmentMenuBinding getMenuBinding() {
        KeToolbarSimpleAlignmentMenuBinding keToolbarSimpleAlignmentMenuBinding0 = this.menuBinding;
        if(keToolbarSimpleAlignmentMenuBinding0 != null) {
            return keToolbarSimpleAlignmentMenuBinding0;
        }
        A.throwUninitializedPropertyAccessException("menuBinding");
        return null;
    }

    @Override  // com.kakao.keditor.plugin.HasItemDecoration
    public a1 itemDecoration() {
        return this.itemDecoration();
    }

    public FileItemDecoration itemDecoration() {
        return FileItemDecoration.INSTANCE;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ItemViewHandler
    public void onItemBound(View view0, KeditorItem keditorItem0, int v, KeditorState keditorState0) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(keditorItem0, "item");
        A.checkNotNullParameter(keditorState0, "editorState");
        KeItemFileBinding keItemFileBinding0 = (KeItemFileBinding)i.bind(view0);
        if(keItemFileBinding0 != null) {
            keItemFileBinding0.setFileItem(((FileItem)keditorItem0));
            keItemFileBinding0.setHasFocus(keditorState0.getFocusedItemPosition() == v);
        }
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ItemViewHandler
    public View onViewCreated(ViewGroup viewGroup0, LayoutInflater layoutInflater0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(layoutInflater0, "layoutInflater");
        KeItemFileBinding keItemFileBinding0 = (KeItemFileBinding)i.inflate(layoutInflater0, this.getLayout(), viewGroup0, false);
        View view0 = keItemFileBinding0.getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        ViewStandardKt.setShadowBlur(view0);
        A.checkNotNullExpressionValue(keItemFileBinding0.keItemFileName, "keItemFileName");
        EditTextStandardKt.applyCustomFont(keItemFileBinding0.keItemFileName);
        View view1 = keItemFileBinding0.getRoot();
        A.checkNotNullExpressionValue(view1, "getRoot(...)");
        return view1;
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

    public final void setMenuBinding(KeToolbarSimpleAlignmentMenuBinding keToolbarSimpleAlignmentMenuBinding0) {
        A.checkNotNullParameter(keToolbarSimpleAlignmentMenuBinding0, "<set-?>");
        this.menuBinding = keToolbarSimpleAlignmentMenuBinding0;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public Item toCdmItem(KeditorItem keditorItem0) {
        return this.toCdmItem(((FileItem)keditorItem0));
    }

    public Item toCdmItem(FileItem fileItem0) {
        A.checkNotNullParameter(fileItem0, "item");
        Map map0 = G0.mutableMapOf(new Pair[]{t.to("src", fileItem0.getSrc()), t.to("name", fileItem0.getName()), t.to("size", fileItem0.getSize()), t.to("align", fileItem0.getAlignment().toCdmValue(Others.INSTANCE))});
        String s = fileItem0.getMimeType();
        if(s != null) {
            map0.put("mimeType", s);
        }
        return new Item("file", map0, null, 4, null);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public KeditorItem toKeditorItem(Context context0, Item cDM$Item0, Map map0) {
        return this.toKeditorItem(context0, cDM$Item0, map0);
    }

    public FileItem toKeditorItem(Context context0, Item cDM$Item0, Map map0) {
        String s2;
        String s1;
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(cDM$Item0, "item");
        A.checkNotNullParameter(map0, "attr");
        FileItem fileItem0 = new FileItem();
        Object object0 = ItemValidatorKt.pop(map0, "src", true);
        String s = "";
        if(object0 == null) {
            s1 = "";
        }
        else {
            s1 = object0.toString();
            if(s1 == null) {
                s1 = "";
            }
        }
        fileItem0.setSrc(s1);
        Object object1 = ItemValidatorKt.pop(map0, "name", true);
        if(object1 == null) {
            s2 = "";
        }
        else {
            s2 = object1.toString();
            if(s2 == null) {
                s2 = "";
            }
        }
        fileItem0.setName(s2);
        Object object2 = ItemValidatorKt.pop(map0, "size", true);
        Double double0 = object2 instanceof Double ? ((Double)object2) : null;
        fileItem0.setSize((double0 == null ? 0L : ((long)(((double)double0)))));
        String s3 = this.popValueOrDefault(map0, "align", Alignment.Companion.defaultCDM(Others.INSTANCE), true);
        fileItem0.setAlignment(Alignment.Companion.byNameText(s3, Others.INSTANCE));
        Object object3 = ItemValidatorKt.pop$default(map0, "mimeType", false, 2, null);
        if(object3 != null) {
            String s4 = object3.toString();
            if(s4 != null) {
                s = s4;
            }
        }
        fileItem0.setMimeType(s);
        fileItem0.setLocation((new Regex("https?://").containsMatchIn(fileItem0.getSrc()) ? Location.UPLOADED : Location.LOCAL));
        return fileItem0;
    }
}

