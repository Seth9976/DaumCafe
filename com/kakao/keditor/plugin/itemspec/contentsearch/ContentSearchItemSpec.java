package com.kakao.keditor.plugin.itemspec.contentsearch;

import U7.a;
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
import com.kakao.keditor.delegate.ImageLoader.DefaultImpls;
import com.kakao.keditor.delegate.ImageLoader;
import com.kakao.keditor.exception.NotMatchedModelException;
import com.kakao.keditor.plugin.HasItemDecoration;
import com.kakao.keditor.plugin.KeditorItemType;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.attrs.Alignment;
import com.kakao.keditor.plugin.attrs.AlignmentType.Others;
import com.kakao.keditor.plugin.attrs.LoadingStatus.Failed;
import com.kakao.keditor.plugin.attrs.LoadingStatus.Succeed;
import com.kakao.keditor.plugin.databinding.KeItemContentSearchBinding;
import com.kakao.keditor.plugin.databinding.KeToolbarSimpleAlignmentMenuBinding;
import com.kakao.keditor.plugin.itemspec.ItemValidatorKt;
import com.kakao.keditor.plugin.itemspec.RootItemSpec;
import com.kakao.keditor.plugin.itemspec.contentsearch.attrs.Kind;
import com.kakao.keditor.plugin.itemspec.contentsearch.entity.ContentItem;
import com.kakao.keditor.plugin.itemspec.contentsearch.util.KeItemContentSearchBindingKt;
import com.kakao.keditor.plugin.itemspec.menulistener.SimpleAlignMenuClickListener;
import com.kakao.keditor.standard.ViewStandardKt;
import com.kakao.keditor.util.eventbus.KeEvent;
import com.kakao.keditor.util.eventbus.ViewRequest.RemoveItem;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.t;

@KeditorItemType(type = "contentSearch")
@Metadata(d1 = {"\u0000\u008A\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000E\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007\u00A2\u0006\u0004\b\u0004\u0010\u0005J\u001C\u0010\n\u001A\u00020\t*\u00020\u00062\u0006\u0010\b\u001A\u00020\u0007H\u0082\u0004\u00A2\u0006\u0004\b\n\u0010\u000BJ3\u0010\u0013\u001A\u00020\u00022\u0006\u0010\r\u001A\u00020\f2\u0006\u0010\b\u001A\u00020\u000E2\u0012\u0010\u0012\u001A\u000E\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000FH\u0014\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001A\u00020\u000E2\u0006\u0010\b\u001A\u00020\u0002H\u0014\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u000F\u0010\u0018\u001A\u00020\u0017H\u0016\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u001F\u0010\u001F\u001A\u00020\u001E2\u0006\u0010\u001B\u001A\u00020\u001A2\u0006\u0010\u001D\u001A\u00020\u001CH\u0016\u00A2\u0006\u0004\b\u001F\u0010 J/\u0010\'\u001A\u00020\t2\u0006\u0010!\u001A\u00020\u001E2\u0006\u0010\b\u001A\u00020\"2\u0006\u0010$\u001A\u00020#2\u0006\u0010&\u001A\u00020%H\u0016\u00A2\u0006\u0004\b\'\u0010(J\u0017\u0010)\u001A\u00020\t2\u0006\u0010\r\u001A\u00020\fH\u0016\u00A2\u0006\u0004\b)\u0010*J#\u0010+\u001A\u00020\t2\b\u0010\b\u001A\u0004\u0018\u00010\"2\b\u0010!\u001A\u0004\u0018\u00010\u001EH\u0016\u00A2\u0006\u0004\b+\u0010,J\u000F\u0010.\u001A\u00020-H\u0016\u00A2\u0006\u0004\b.\u0010/R\"\u00100\u001A\u00020#8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b0\u00101\u001A\u0004\b2\u00103\"\u0004\b4\u00105R,\u00108\u001A\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001007068\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b8\u00109\u001A\u0004\b:\u0010;R\"\u0010<\u001A\u00020#8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b<\u00101\u001A\u0004\b=\u00103\"\u0004\b>\u00105R\"\u0010?\u001A\u00020#8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b?\u00101\u001A\u0004\b@\u00103\"\u0004\bA\u00105R\"\u0010B\u001A\u00020\u001E8\u0016@\u0016X\u0096.\u00A2\u0006\u0012\n\u0004\bB\u0010C\u001A\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010I\u001A\u00020H8\u0006@\u0006X\u0086.\u00A2\u0006\u0012\n\u0004\bI\u0010J\u001A\u0004\bK\u0010L\"\u0004\bM\u0010N\u00A8\u0006O"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/contentsearch/ContentSearchItemSpec;", "Lcom/kakao/keditor/plugin/itemspec/RootItemSpec;", "Lcom/kakao/keditor/plugin/itemspec/contentsearch/ContentSearchItem;", "Lcom/kakao/keditor/plugin/HasItemDecoration;", "<init>", "()V", "Lcom/kakao/keditor/plugin/databinding/KeItemContentSearchBinding;", "Lcom/kakao/keditor/plugin/itemspec/contentsearch/entity/ContentItem;", "item", "Lkotlin/L;", "loadImage", "(Lcom/kakao/keditor/plugin/databinding/KeItemContentSearchBinding;Lcom/kakao/keditor/plugin/itemspec/contentsearch/entity/ContentItem;)V", "Landroid/content/Context;", "context", "Lcom/kakao/keditor/cdm/CDM$Item;", "", "", "", "attr", "toKeditorItem", "(Landroid/content/Context;Lcom/kakao/keditor/cdm/CDM$Item;Ljava/util/Map;)Lcom/kakao/keditor/plugin/itemspec/contentsearch/ContentSearchItem;", "toCdmItem", "(Lcom/kakao/keditor/plugin/itemspec/contentsearch/ContentSearchItem;)Lcom/kakao/keditor/cdm/CDM$Item;", "Landroidx/recyclerview/widget/a1;", "itemDecoration", "()Landroidx/recyclerview/widget/a1;", "Landroid/view/ViewGroup;", "parent", "Landroid/view/LayoutInflater;", "layoutInflater", "Landroid/view/View;", "onViewCreated", "(Landroid/view/ViewGroup;Landroid/view/LayoutInflater;)Landroid/view/View;", "view", "Lcom/kakao/keditor/KeditorItem;", "", "position", "Lcom/kakao/keditor/KeditorState;", "editorState", "onItemBound", "(Landroid/view/View;Lcom/kakao/keditor/KeditorItem;ILcom/kakao/keditor/KeditorState;)V", "createContextMenu", "(Landroid/content/Context;)V", "bind", "(Lcom/kakao/keditor/KeditorItem;Landroid/view/View;)V", "Landroidx/databinding/W;", "getContextMenuBinding", "()Landroidx/databinding/W;", "editorId", "I", "getEditorId", "()I", "setEditorId", "(I)V", "", "", "knownEnumValues", "Ljava/util/Map;", "getKnownEnumValues", "()Ljava/util/Map;", "layout", "getLayout", "setLayout", "contextMenulayout", "getContextMenulayout", "setContextMenulayout", "contextMenuLayoutView", "Landroid/view/View;", "getContextMenuLayoutView", "()Landroid/view/View;", "setContextMenuLayoutView", "(Landroid/view/View;)V", "Lcom/kakao/keditor/plugin/databinding/KeToolbarSimpleAlignmentMenuBinding;", "menuBinding", "Lcom/kakao/keditor/plugin/databinding/KeToolbarSimpleAlignmentMenuBinding;", "getMenuBinding", "()Lcom/kakao/keditor/plugin/databinding/KeToolbarSimpleAlignmentMenuBinding;", "setMenuBinding", "(Lcom/kakao/keditor/plugin/databinding/KeToolbarSimpleAlignmentMenuBinding;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ContentSearchItemSpec extends RootItemSpec implements HasItemDecoration {
    public View contextMenuLayoutView;
    private int contextMenulayout;
    private int editorId;
    private final Map knownEnumValues;
    private int layout;
    public KeToolbarSimpleAlignmentMenuBinding menuBinding;

    public ContentSearchItemSpec() {
        super();
        this.knownEnumValues = G0.mapOf(new Pair[]{t.to("kind", Kind.Companion.typeSet()), t.to("align", Alignment.Companion.typeSet())});
        this.layout = layout.ke_item_content_search;
        this.contextMenulayout = layout.ke_toolbar_simple_alignment_menu;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ContextMenuHandler
    public void bind(KeditorItem keditorItem0, View view0) {
        A.checkNotNull(keditorItem0, "null cannot be cast to non-null type com.kakao.keditor.plugin.itemspec.contentsearch.ContentSearchItem");
        this.getMenuBinding().setAlignment(((ContentSearchItem)keditorItem0).getAlignment());
        this.getMenuBinding().setAlignMenuClickListener(new SimpleAlignMenuClickListener(this) {
            final KeditorItem $item;

            {
                this.$item = keditorItem0;
                ContentSearchItemSpec.this = contentSearchItemSpec0;
                super();
            }

            @Override  // com.kakao.keditor.plugin.itemspec.menulistener.SimpleAlignMenuClickListener
            public void onAlignmentClicked(Alignment alignment0) {
                A.checkNotNullParameter(alignment0, "alignment");
                Alignment alignment1 = alignment0.next(Others.INSTANCE);
                ((ContentSearchItem)this.$item).setAlignment(alignment1);
                ContentSearchItemSpec.this.getMenuBinding().setAlignment(((ContentSearchItem)this.$item).getAlignment());
                String s = ((ContentSearchItem)this.$item).getAlignment().toCdmValue(Others.INSTANCE);
                Keditor.clickEvent$default(Keditor.INSTANCE, "contentSearch-toolbar", s, null, 4, null);
            }

            @Override  // com.kakao.keditor.plugin.itemspec.menulistener.SimpleAlignMenuClickListener
            public void onRemoveMenuClicked() {
                RemoveItem viewRequest$RemoveItem0 = new RemoveItem(ContentSearchItemSpec.this.indexOf(this.$item), false, 2, null);
                KeEvent.INSTANCE.postInScope(viewRequest$RemoveItem0);
                Keditor.clickEvent$default(Keditor.INSTANCE, "contentSearch-toolbar", "remove", null, 4, null);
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
        return ContentSearchItemDecoration.INSTANCE;
    }

    private final void loadImage(KeItemContentSearchBinding keItemContentSearchBinding0, ContentItem contentItem0) {
        ImageLoader imageLoader0 = Keditor.INSTANCE.getImageLoader();
        if(imageLoader0 != null) {
            DefaultImpls.loadImage$default(imageLoader0, KeItemContentSearchBindingKt.getImageViewBy(keItemContentSearchBinding0, contentItem0.getKind()), contentItem0.getImage(), "contentSearch", null, null, new a() {
                final ContentItem $item;

                {
                    this.$item = contentItem0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    this.$item.setLoadingStatus(Succeed.INSTANCE);
                }
            }, new a() {
                final ContentItem $item;

                {
                    this.$item = contentItem0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    this.$item.setLoadingStatus(Failed.INSTANCE);
                }
            }, new a(contentItem0) {
                final ContentItem $item;
                final KeItemContentSearchBinding $this_loadImage;

                {
                    this.$this_loadImage = keItemContentSearchBinding0;
                    this.$item = contentItem0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    this.$this_loadImage.setContentItem(this.$item);
                }
            }, true, 24, null);
        }
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ItemViewHandler
    public void onItemBound(View view0, KeditorItem keditorItem0, int v, KeditorState keditorState0) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(keditorItem0, "item");
        A.checkNotNullParameter(keditorState0, "editorState");
        ContentItem contentItem0 = ((ContentSearchItem)keditorItem0).getContentItem();
        KeItemContentSearchBinding keItemContentSearchBinding0 = (KeItemContentSearchBinding)i.bind(view0);
        if(keItemContentSearchBinding0 != null) {
            KeItemContentSearchBindingKt.setChildVisibleBy(keItemContentSearchBinding0, contentItem0.getKind());
            keItemContentSearchBinding0.setContentItem(contentItem0);
            keItemContentSearchBinding0.setHasFocus(v == keditorState0.getFocusedItemPosition());
            this.loadImage(keItemContentSearchBinding0, contentItem0);
        }
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ItemViewHandler
    public View onViewCreated(ViewGroup viewGroup0, LayoutInflater layoutInflater0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(layoutInflater0, "layoutInflater");
        KeItemContentSearchBinding keItemContentSearchBinding0 = (KeItemContentSearchBinding)i.inflate(layoutInflater0, this.getLayout(), viewGroup0, false);
        View view0 = keItemContentSearchBinding0.getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        ViewStandardKt.setShadowBlur(view0);
        A.checkNotNull(keItemContentSearchBinding0);
        KeItemContentSearchBindingKt.applyCustomFont(keItemContentSearchBinding0);
        View view1 = keItemContentSearchBinding0.getRoot();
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
        return this.toCdmItem(((ContentSearchItem)keditorItem0));
    }

    public Item toCdmItem(ContentSearchItem contentSearchItem0) {
        A.checkNotNullParameter(contentSearchItem0, "item");
        String s = contentSearchItem0.getType();
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        linkedHashMap0.put("kind", contentSearchItem0.getValueOrBypass("kind", contentSearchItem0.getKind().toCdmValue()));
        linkedHashMap0.put("align", contentSearchItem0.getValueOrBypass("align", contentSearchItem0.getAlignment().toCdmValue(Others.INSTANCE)));
        linkedHashMap0.put("data", contentSearchItem0.getData());
        return new Item(s, linkedHashMap0, null, 4, null);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public KeditorItem toKeditorItem(Context context0, Item cDM$Item0, Map map0) {
        return this.toKeditorItem(context0, cDM$Item0, map0);
    }

    public ContentSearchItem toKeditorItem(Context context0, Item cDM$Item0, Map map0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(cDM$Item0, "item");
        A.checkNotNullParameter(map0, "attr");
        String s = this.popValueOrDefault(map0, "kind", "", true);
        Kind kind0 = Kind.Companion.byNameText(s);
        if(kind0 == null) {
            throw new NotMatchedModelException();
        }
        String s1 = this.popValueOrDefault(map0, "align", "alignCenter", true);
        Alignment alignment0 = Alignment.Companion.byNameText(s1, Others.INSTANCE);
        Object object0 = ItemValidatorKt.pop(map0, "data", true);
        A.checkNotNull(object0);
        return new ContentSearchItem(kind0, alignment0, ((Map)object0));
    }
}

