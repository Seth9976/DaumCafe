package com.kakao.keditor.plugin.itemspec.opengraph;

import U7.l;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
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
import com.kakao.keditor.plugin.attrs.LoadingStatus.Completed;
import com.kakao.keditor.plugin.attrs.LoadingStatus.Failed;
import com.kakao.keditor.plugin.attrs.LoadingStatus.Ready;
import com.kakao.keditor.plugin.attrs.LoadingStatus.Succeed;
import com.kakao.keditor.plugin.databinding.KeItemOpengraphBinding;
import com.kakao.keditor.plugin.databinding.KeToolbarSimpleAlignmentMenuBinding;
import com.kakao.keditor.plugin.itemspec.ItemValidatorKt;
import com.kakao.keditor.plugin.itemspec.RootItemSpec;
import com.kakao.keditor.plugin.itemspec.menulistener.SimpleAlignMenuClickListener;
import com.kakao.keditor.plugin.itemspec.opengraph.loader.Loader;
import com.kakao.keditor.plugin.itemspec.opengraph.loader.OpenGraphAsyncLoader;
import com.kakao.keditor.plugin.itemspec.opengraph.loader.OpenGraphLoader;
import com.kakao.keditor.standard.EditTextStandardKt;
import com.kakao.keditor.standard.ViewStandardKt;
import com.kakao.keditor.util.eventbus.KeEvent;
import com.kakao.keditor.util.eventbus.PluginSpecRequest.ConvertOpenGraphToVideo;
import com.kakao.keditor.util.eventbus.ViewRequest.RemoveItem;
import com.kakao.keditor.util.eventbus.ViewRequest.ReplaceItems;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.F0;
import kotlin.collections.f0;
import kotlin.jvm.internal.A;
import kotlin.t;

@KeditorItemType(type = "opengraph")
@Metadata(d1 = {"\u0000\u009C\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000E\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007\u00A2\u0006\u0004\b\u0004\u0010\u0005J\u000F\u0010\u0007\u001A\u00020\u0006H\u0016\u00A2\u0006\u0004\b\u0007\u0010\bJ3\u0010\u0011\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\t2\u0006\u0010\f\u001A\u00020\u000B2\u0012\u0010\u0010\u001A\u000E\u0012\u0004\u0012\u00020\u000E\u0012\u0004\u0012\u00020\u000F0\rH\u0014\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001A\u00020\u000B2\u0006\u0010\f\u001A\u00020\u0002H\u0014\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u000F\u0010\u0016\u001A\u00020\u0015H\u0016\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u001F\u0010\u001D\u001A\u00020\u001C2\u0006\u0010\u0019\u001A\u00020\u00182\u0006\u0010\u001B\u001A\u00020\u001AH\u0016\u00A2\u0006\u0004\b\u001D\u0010\u001EJ/\u0010%\u001A\u00020$2\u0006\u0010\u001F\u001A\u00020\u001C2\u0006\u0010\f\u001A\u00020\u00062\u0006\u0010!\u001A\u00020 2\u0006\u0010#\u001A\u00020\"H\u0016\u00A2\u0006\u0004\b%\u0010&J\u0017\u0010\'\u001A\u00020$2\u0006\u0010\n\u001A\u00020\tH\u0016\u00A2\u0006\u0004\b\'\u0010(J#\u0010)\u001A\u00020$2\b\u0010\f\u001A\u0004\u0018\u00010\u00062\b\u0010\u001F\u001A\u0004\u0018\u00010\u001CH\u0016\u00A2\u0006\u0004\b)\u0010*J\u000F\u0010,\u001A\u00020+H\u0016\u00A2\u0006\u0004\b,\u0010-J\u001F\u0010.\u001A\u00020$2\u0006\u0010!\u001A\u00020 2\u0006\u0010\f\u001A\u00020\u0002H\u0002\u00A2\u0006\u0004\b.\u0010/J\u0017\u00102\u001A\u0002012\u0006\u00100\u001A\u00020\u0002H\u0002\u00A2\u0006\u0004\b2\u00103J\u001F\u00106\u001A\u00020$2\u0006\u00105\u001A\u0002042\u0006\u0010\f\u001A\u00020\u0002H\u0003\u00A2\u0006\u0004\b6\u00107R\"\u00108\u001A\u00020 8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b8\u00109\u001A\u0004\b:\u0010;\"\u0004\b<\u0010=R$\u0010?\u001A\u0004\u0018\u00010>8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b?\u0010@\u001A\u0004\bA\u0010B\"\u0004\bC\u0010DR$\u0010E\u001A\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bE\u0010F\u001A\u0004\bG\u0010H\"\u0004\bI\u0010JR,\u0010M\u001A\u0014\u0012\u0004\u0012\u00020\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000E0L0K8\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\bM\u0010N\u001A\u0004\bO\u0010PR\"\u0010Q\u001A\u00020 8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bQ\u00109\u001A\u0004\bR\u0010;\"\u0004\bS\u0010=R\"\u0010T\u001A\u00020 8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bT\u00109\u001A\u0004\bU\u0010;\"\u0004\bV\u0010=R\"\u0010W\u001A\u00020\u001C8\u0016@\u0016X\u0096.\u00A2\u0006\u0012\n\u0004\bW\u0010X\u001A\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\"\u0010^\u001A\u00020]8\u0006@\u0006X\u0086.\u00A2\u0006\u0012\n\u0004\b^\u0010_\u001A\u0004\b`\u0010a\"\u0004\bb\u0010c\u00A8\u0006d"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/opengraph/OpenGraphItemSpec;", "Lcom/kakao/keditor/plugin/itemspec/RootItemSpec;", "Lcom/kakao/keditor/plugin/itemspec/opengraph/OpenGraphItem;", "Lcom/kakao/keditor/plugin/HasItemDecoration;", "<init>", "()V", "Lcom/kakao/keditor/KeditorItem;", "createKeditorItem", "()Lcom/kakao/keditor/KeditorItem;", "Landroid/content/Context;", "context", "Lcom/kakao/keditor/cdm/CDM$Item;", "item", "", "", "", "attr", "toKeditorItem", "(Landroid/content/Context;Lcom/kakao/keditor/cdm/CDM$Item;Ljava/util/Map;)Lcom/kakao/keditor/plugin/itemspec/opengraph/OpenGraphItem;", "toCdmItem", "(Lcom/kakao/keditor/plugin/itemspec/opengraph/OpenGraphItem;)Lcom/kakao/keditor/cdm/CDM$Item;", "Lcom/kakao/keditor/plugin/itemspec/opengraph/OpenGraphItemDecoration;", "itemDecoration", "()Lcom/kakao/keditor/plugin/itemspec/opengraph/OpenGraphItemDecoration;", "Landroid/view/ViewGroup;", "parent", "Landroid/view/LayoutInflater;", "layoutInflater", "Landroid/view/View;", "onViewCreated", "(Landroid/view/ViewGroup;Landroid/view/LayoutInflater;)Landroid/view/View;", "view", "", "position", "Lcom/kakao/keditor/KeditorState;", "editorState", "Lkotlin/L;", "onItemBound", "(Landroid/view/View;Lcom/kakao/keditor/KeditorItem;ILcom/kakao/keditor/KeditorState;)V", "createContextMenu", "(Landroid/content/Context;)V", "bind", "(Lcom/kakao/keditor/KeditorItem;Landroid/view/View;)V", "Landroidx/databinding/W;", "getContextMenuBinding", "()Landroidx/databinding/W;", "onLoaded", "(ILcom/kakao/keditor/plugin/itemspec/opengraph/OpenGraphItem;)V", "openGraphModel", "", "isVideo", "(Lcom/kakao/keditor/plugin/itemspec/opengraph/OpenGraphItem;)Z", "Lcom/kakao/keditor/plugin/databinding/KeItemOpengraphBinding;", "binding", "bindViewInternal", "(Lcom/kakao/keditor/plugin/databinding/KeItemOpengraphBinding;Lcom/kakao/keditor/plugin/itemspec/opengraph/OpenGraphItem;)V", "editorId", "I", "getEditorId", "()I", "setEditorId", "(I)V", "Lcom/kakao/keditor/plugin/itemspec/opengraph/loader/Loader;", "loader", "Lcom/kakao/keditor/plugin/itemspec/opengraph/loader/Loader;", "getLoader", "()Lcom/kakao/keditor/plugin/itemspec/opengraph/loader/Loader;", "setLoader", "(Lcom/kakao/keditor/plugin/itemspec/opengraph/loader/Loader;)V", "defaultImageResource", "Ljava/lang/Integer;", "getDefaultImageResource", "()Ljava/lang/Integer;", "setDefaultImageResource", "(Ljava/lang/Integer;)V", "", "", "knownEnumValues", "Ljava/util/Map;", "getKnownEnumValues", "()Ljava/util/Map;", "layout", "getLayout", "setLayout", "contextMenulayout", "getContextMenulayout", "setContextMenulayout", "contextMenuLayoutView", "Landroid/view/View;", "getContextMenuLayoutView", "()Landroid/view/View;", "setContextMenuLayoutView", "(Landroid/view/View;)V", "Lcom/kakao/keditor/plugin/databinding/KeToolbarSimpleAlignmentMenuBinding;", "menuBinding", "Lcom/kakao/keditor/plugin/databinding/KeToolbarSimpleAlignmentMenuBinding;", "getMenuBinding", "()Lcom/kakao/keditor/plugin/databinding/KeToolbarSimpleAlignmentMenuBinding;", "setMenuBinding", "(Lcom/kakao/keditor/plugin/databinding/KeToolbarSimpleAlignmentMenuBinding;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class OpenGraphItemSpec extends RootItemSpec implements HasItemDecoration {
    public View contextMenuLayoutView;
    private int contextMenulayout;
    private Integer defaultImageResource;
    private int editorId;
    private final Map knownEnumValues;
    private int layout;
    private Loader loader;
    public KeToolbarSimpleAlignmentMenuBinding menuBinding;

    public OpenGraphItemSpec() {
        super();
        this.knownEnumValues = F0.mapOf(t.to("align", Alignment.Companion.typeSet()));
        this.layout = layout.ke_item_opengraph;
        this.contextMenulayout = layout.ke_toolbar_simple_alignment_menu;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ContextMenuHandler
    public void bind(KeditorItem keditorItem0, View view0) {
        A.checkNotNull(keditorItem0, "null cannot be cast to non-null type com.kakao.keditor.plugin.itemspec.opengraph.OpenGraphItem");
        this.getMenuBinding().setAlignment(((OpenGraphItem)keditorItem0).getAlignment());
        this.getMenuBinding().setAlignMenuClickListener(new SimpleAlignMenuClickListener(this) {
            final KeditorItem $item;

            {
                this.$item = keditorItem0;
                OpenGraphItemSpec.this = openGraphItemSpec0;
                super();
            }

            @Override  // com.kakao.keditor.plugin.itemspec.menulistener.SimpleAlignMenuClickListener
            public void onAlignmentClicked(Alignment alignment0) {
                A.checkNotNullParameter(alignment0, "alignment");
                Alignment alignment1 = alignment0.next(Others.INSTANCE);
                ((OpenGraphItem)this.$item).setAlignment(alignment1);
                OpenGraphItemSpec.this.getMenuBinding().setAlignment(((OpenGraphItem)this.$item).getAlignment());
            }

            @Override  // com.kakao.keditor.plugin.itemspec.menulistener.SimpleAlignMenuClickListener
            public void onRemoveMenuClicked() {
                RemoveItem viewRequest$RemoveItem0 = new RemoveItem(OpenGraphItemSpec.this.indexOf(this.$item), false, 2, null);
                KeEvent.INSTANCE.postInScope(viewRequest$RemoveItem0);
            }
        });
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    private final void bindViewInternal(KeItemOpengraphBinding keItemOpengraphBinding0, OpenGraphItem openGraphItem0) {
        keItemOpengraphBinding0.setItem(openGraphItem0);
        String s = openGraphItem0.getImage();
        if(s == null) {
            return;
        }
        ImageLoader imageLoader0 = Keditor.INSTANCE.getImageLoader();
        if(imageLoader0 != null) {
            A.checkNotNullExpressionValue(keItemOpengraphBinding0.keItemOpengraphThumbnail, "keItemOpengraphThumbnail");
            Integer integer0 = this.defaultImageResource;
            Drawable drawable0 = integer0 == null ? null : keItemOpengraphBinding0.getRoot().getContext().getDrawable(integer0.intValue());
            DefaultImpls.loadImage$default(imageLoader0, keItemOpengraphBinding0.keItemOpengraphThumbnail, s, "opengraph", null, drawable0, null, null, null, false, 488, null);
        }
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
        return new OpenGraphItem();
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

    public final Integer getDefaultImageResource() {
        return this.defaultImageResource;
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

    public final Loader getLoader() {
        return this.loader;
    }

    public final KeToolbarSimpleAlignmentMenuBinding getMenuBinding() {
        KeToolbarSimpleAlignmentMenuBinding keToolbarSimpleAlignmentMenuBinding0 = this.menuBinding;
        if(keToolbarSimpleAlignmentMenuBinding0 != null) {
            return keToolbarSimpleAlignmentMenuBinding0;
        }
        A.throwUninitializedPropertyAccessException("menuBinding");
        return null;
    }

    // 去混淆评级： 低(26)
    private final boolean isVideo(OpenGraphItem openGraphItem0) {
        String s = openGraphItem0.getResourceType();
        String s1 = openGraphItem0.getHost();
        return (A.areEqual(s, "video.other") || A.areEqual(s, "video")) && (A.areEqual(s1, "www.youtube.com") || A.areEqual(s1, "tv.kakao.com") || A.areEqual(s1, "vimeo.com"));
    }

    @Override  // com.kakao.keditor.plugin.HasItemDecoration
    public a1 itemDecoration() {
        return this.itemDecoration();
    }

    public OpenGraphItemDecoration itemDecoration() {
        return OpenGraphItemDecoration.INSTANCE;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ItemViewHandler
    public void onItemBound(View view0, KeditorItem keditorItem0, int v, KeditorState keditorState0) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(keditorItem0, "item");
        A.checkNotNullParameter(keditorState0, "editorState");
        KeItemOpengraphBinding keItemOpengraphBinding0 = (KeItemOpengraphBinding)i.bind(view0);
        if(keItemOpengraphBinding0 == null) {
            return;
        }
        keItemOpengraphBinding0.keItemOpengraphThumbnail.setImageDrawable(null);
        keItemOpengraphBinding0.keItemOpengraphTitleText.setText("");
        keItemOpengraphBinding0.keItemOpengraphHostText.setText("");
        keItemOpengraphBinding0.setItem(((OpenGraphItem)keditorItem0));
        keItemOpengraphBinding0.setIsNowLoading(((OpenGraphItem)keditorItem0).isNowLoading());
        keItemOpengraphBinding0.setHasFocus(keditorState0.getFocusedItemPosition() == v);
        if(A.areEqual(((OpenGraphItem)keditorItem0).getLoadingStatus(), Ready.INSTANCE)) {
            ((OpenGraphItem)keditorItem0).startedLoading();
            Loader loader0 = this.loader;
            if(loader0 != null) {
                if(loader0 instanceof OpenGraphAsyncLoader) {
                    ((OpenGraphAsyncLoader)loader0).loadAsync(((OpenGraphItem)keditorItem0), new l(keditorItem0) {
                        final KeditorItem $item;

                        {
                            OpenGraphItemSpec.this = openGraphItemSpec0;
                            this.$item = keditorItem0;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((OpenGraphItem)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(OpenGraphItem openGraphItem0) {
                            A.checkNotNullParameter(openGraphItem0, "it");
                            int v = OpenGraphItemSpec.this.indexOf(this.$item);
                            OpenGraphItemSpec openGraphItemSpec0 = OpenGraphItemSpec.this;
                            if(v >= 0) {
                                openGraphItemSpec0.onLoaded(v, openGraphItem0);
                            }
                        }
                    });
                    return;
                }
                if(loader0 instanceof OpenGraphLoader) {
                    this.onLoaded(v, ((OpenGraphLoader)loader0).load(((OpenGraphItem)keditorItem0)));
                }
            }
        }
        else {
            this.bindViewInternal(keItemOpengraphBinding0, ((OpenGraphItem)keditorItem0));
        }
    }

    private final void onLoaded(int v, OpenGraphItem openGraphItem0) {
        if(A.areEqual(openGraphItem0.getLoadingStatus(), Failed.INSTANCE)) {
            RemoveItem viewRequest$RemoveItem0 = new RemoveItem(v, true);
            KeEvent.INSTANCE.postInScope(viewRequest$RemoveItem0);
            return;
        }
        openGraphItem0.setLoadingStatus(new Completed());
        if(this.hasItemSpec("video") && this.isVideo(openGraphItem0)) {
            ConvertOpenGraphToVideo pluginSpecRequest$ConvertOpenGraphToVideo0 = new ConvertOpenGraphToVideo(v, openGraphItem0);
            KeEvent.INSTANCE.postInScope(pluginSpecRequest$ConvertOpenGraphToVideo0);
            return;
        }
        ReplaceItems viewRequest$ReplaceItems0 = new ReplaceItems(v, f0.listOf(openGraphItem0), v + 1, false, 8, null);
        KeEvent.INSTANCE.postInScope(viewRequest$ReplaceItems0);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ItemViewHandler
    public View onViewCreated(ViewGroup viewGroup0, LayoutInflater layoutInflater0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(layoutInflater0, "layoutInflater");
        KeItemOpengraphBinding keItemOpengraphBinding0 = (KeItemOpengraphBinding)i.inflate(layoutInflater0, this.getLayout(), viewGroup0, false);
        View view0 = keItemOpengraphBinding0.getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        ViewStandardKt.setShadowBlur(view0);
        A.checkNotNullExpressionValue(keItemOpengraphBinding0.keItemOpengraphTitleText, "keItemOpengraphTitleText");
        EditTextStandardKt.applyCustomFont(keItemOpengraphBinding0.keItemOpengraphTitleText);
        A.checkNotNullExpressionValue(keItemOpengraphBinding0.keItemOpengraphLoading, "keItemOpengraphLoading");
        EditTextStandardKt.applyCustomFont(keItemOpengraphBinding0.keItemOpengraphLoading);
        View view1 = keItemOpengraphBinding0.getRoot();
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

    public final void setDefaultImageResource(Integer integer0) {
        this.defaultImageResource = integer0;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public void setEditorId(int v) {
        this.editorId = v;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.RootItemSpec
    public void setLayout(int v) {
        this.layout = v;
    }

    public final void setLoader(Loader loader0) {
        this.loader = loader0;
    }

    public final void setMenuBinding(KeToolbarSimpleAlignmentMenuBinding keToolbarSimpleAlignmentMenuBinding0) {
        A.checkNotNullParameter(keToolbarSimpleAlignmentMenuBinding0, "<set-?>");
        this.menuBinding = keToolbarSimpleAlignmentMenuBinding0;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public Item toCdmItem(KeditorItem keditorItem0) {
        return this.toCdmItem(((OpenGraphItem)keditorItem0));
    }

    public Item toCdmItem(OpenGraphItem openGraphItem0) {
        A.checkNotNullParameter(openGraphItem0, "item");
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        linkedHashMap0.put("url", openGraphItem0.getUrl());
        linkedHashMap0.put("sourceUrl", openGraphItem0.getSourceUrl());
        linkedHashMap0.put("align", openGraphItem0.getValueOrBypass("align", openGraphItem0.getAlignment().toCdmValue(Others.INSTANCE)));
        String s = openGraphItem0.getHost();
        String s1 = "";
        if(s == null) {
            s = "";
        }
        linkedHashMap0.put("host", s);
        linkedHashMap0.put("title", (openGraphItem0.getTitle() == null ? "" : openGraphItem0.getTitle()));
        linkedHashMap0.put("image", (openGraphItem0.getImage() == null ? "" : openGraphItem0.getImage()));
        String s2 = openGraphItem0.getDesc();
        if(s2 != null) {
            s1 = s2;
        }
        linkedHashMap0.put("desc", s1);
        return new Item("opengraph", linkedHashMap0, null, 4, null);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public KeditorItem toKeditorItem(Context context0, Item cDM$Item0, Map map0) {
        return this.toKeditorItem(context0, cDM$Item0, map0);
    }

    public OpenGraphItem toKeditorItem(Context context0, Item cDM$Item0, Map map0) {
        String s5;
        String s4;
        String s3;
        String s2;
        String s1;
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(cDM$Item0, "item");
        A.checkNotNullParameter(map0, "attr");
        if(map0.get("sourceUrl") == null || map0.get("url") == null || map0.get("host") == null) {
            throw new NotMatchedModelException();
        }
        OpenGraphItem openGraphItem0 = new OpenGraphItem();
        Object object0 = ItemValidatorKt.pop(map0, "url", true);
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
        openGraphItem0.setUrl(s1);
        Object object1 = ItemValidatorKt.pop(map0, "host", true);
        if(object1 == null) {
            s2 = "";
        }
        else {
            s2 = object1.toString();
            if(s2 == null) {
                s2 = "";
            }
        }
        openGraphItem0.setHost(s2);
        Object object2 = ItemValidatorKt.pop(map0, "sourceUrl", true);
        if(object2 == null) {
            s3 = "";
        }
        else {
            s3 = object2.toString();
            if(s3 == null) {
                s3 = "";
            }
        }
        openGraphItem0.setSourceUrl(s3);
        Object object3 = ItemValidatorKt.pop$default(map0, "title", false, 2, null);
        if(object3 == null) {
            s4 = "";
        }
        else {
            s4 = object3.toString();
            if(s4 == null) {
                s4 = "";
            }
        }
        openGraphItem0.setTitle(s4);
        Object object4 = ItemValidatorKt.pop$default(map0, "desc", false, 2, null);
        if(object4 == null) {
            s5 = "";
        }
        else {
            s5 = object4.toString();
            if(s5 == null) {
                s5 = "";
            }
        }
        openGraphItem0.setDesc(s5);
        Object object5 = ItemValidatorKt.pop$default(map0, "image", false, 2, null);
        if(object5 != null) {
            String s6 = object5.toString();
            if(s6 != null) {
                s = s6;
            }
        }
        openGraphItem0.setImage(s);
        String s7 = this.popValueOrDefault(map0, "align", "alignCenter", true);
        openGraphItem0.setAlignment(Alignment.Companion.byNameText(s7, Others.INSTANCE));
        openGraphItem0.setLoadingStatus(Succeed.INSTANCE);
        return openGraphItem0;
    }
}

