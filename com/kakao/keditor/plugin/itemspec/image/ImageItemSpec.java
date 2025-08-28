package com.kakao.keditor.plugin.itemspec.image;

import U7.a;
import U7.p;
import Va.b;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout.LayoutParams;
import android.widget.LinearLayout.LayoutParams;
import androidx.databinding.W;
import androidx.databinding.i;
import androidx.fragment.app.A0;
import androidx.recyclerview.widget.a1;
import com.google.common.base.z;
import com.kakao.common.util.UnitConversionKt;
import com.kakao.common.view.ScreenKt;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.KeditorState;
import com.kakao.keditor.KeditorView;
import com.kakao.keditor.cdm.CDM.Item;
import com.kakao.keditor.delegate.ImageLoader.DefaultImpls;
import com.kakao.keditor.delegate.ImageLoader;
import com.kakao.keditor.media.MediaItemDecoration;
import com.kakao.keditor.plugin.HasItemDecoration;
import com.kakao.keditor.plugin.KeditorItemType;
import com.kakao.keditor.plugin.R.color;
import com.kakao.keditor.plugin.R.dimen;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.attrs.Alignment;
import com.kakao.keditor.plugin.attrs.AlignmentType.Others;
import com.kakao.keditor.plugin.attrs.LoadingStatus.Failed;
import com.kakao.keditor.plugin.attrs.LoadingStatus.OnLoading;
import com.kakao.keditor.plugin.attrs.LoadingStatus.Succeed;
import com.kakao.keditor.plugin.attrs.Style.Left;
import com.kakao.keditor.plugin.attrs.Style;
import com.kakao.keditor.plugin.attrs.item.Linkable;
import com.kakao.keditor.plugin.attrs.item.Location;
import com.kakao.keditor.plugin.attrs.item.MobileStyle;
import com.kakao.keditor.plugin.attrs.item.Styled;
import com.kakao.keditor.plugin.common.LinkFormDialog;
import com.kakao.keditor.plugin.databinding.KeItemImageBinding;
import com.kakao.keditor.plugin.databinding.KeToolbarImageMenuBinding;
import com.kakao.keditor.plugin.itemspec.ItemValidatorKt;
import com.kakao.keditor.plugin.itemspec.RootItemSpec;
import com.kakao.keditor.plugin.itemspec.menulistener.MediaMenuClickListener;
import com.kakao.keditor.plugin.pluginspec.image.ImageItem;
import com.kakao.keditor.standard.EditTextStandardKt;
import com.kakao.keditor.standard.KeditorStandardKt;
import com.kakao.keditor.util.eventbus.KeEvent;
import com.kakao.keditor.util.eventbus.PluginSpecRequest.EditKeditorItem;
import com.kakao.keditor.util.eventbus.ViewRequest.RefreshPosition;
import com.kakao.keditor.util.eventbus.ViewRequest.RemoveItem;
import com.kakao.keditor.util.eventbus.ViewRequest.RequestFocus;
import com.kakao.keditor.util.eventbus.ViewRequest.UpdateRepresentState;
import com.kakao.keditor.util.eventbus.ViewRequest;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kotlin.n;
import kotlin.t;
import kotlin.text.Regex;
import l.w;

@KeditorItemType(type = "image")
@Metadata(d1 = {"\u0000\u00A4\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000E\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007\u00A2\u0006\u0004\b\u0004\u0010\u0005J\u000F\u0010\u0007\u001A\u00020\u0006H\u0016\u00A2\u0006\u0004\b\u0007\u0010\bJ3\u0010\u0011\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\t2\u0006\u0010\f\u001A\u00020\u000B2\u0012\u0010\u0010\u001A\u000E\u0012\u0004\u0012\u00020\u000E\u0012\u0004\u0012\u00020\u000F0\rH\u0014\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001A\u00020\u000B2\u0006\u0010\f\u001A\u00020\u0002H\u0014\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u000F\u0010\u0016\u001A\u00020\u0015H\u0016\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u001F\u0010\u001D\u001A\u00020\u001C2\u0006\u0010\u0019\u001A\u00020\u00182\u0006\u0010\u001B\u001A\u00020\u001AH\u0016\u00A2\u0006\u0004\b\u001D\u0010\u001EJ/\u0010%\u001A\u00020$2\u0006\u0010\u001F\u001A\u00020\u001C2\u0006\u0010\f\u001A\u00020\u00062\u0006\u0010!\u001A\u00020 2\u0006\u0010#\u001A\u00020\"H\u0016\u00A2\u0006\u0004\b%\u0010&J\u0017\u0010\'\u001A\u00020$2\u0006\u0010\n\u001A\u00020\tH\u0016\u00A2\u0006\u0004\b\'\u0010(J#\u0010)\u001A\u00020$2\b\u0010\f\u001A\u0004\u0018\u00010\u00062\b\u0010\u001F\u001A\u0004\u0018\u00010\u001CH\u0016\u00A2\u0006\u0004\b)\u0010*J\u000F\u0010,\u001A\u00020+H\u0016\u00A2\u0006\u0004\b,\u0010-J!\u00101\u001A\u00020$2\b\u0010.\u001A\u0004\u0018\u00010\u001C2\u0006\u00100\u001A\u00020/H\u0016\u00A2\u0006\u0004\b1\u00102J\u001C\u00104\u001A\u00020$*\u0002032\u0006\u0010\f\u001A\u00020\u0002H\u0082\u0004\u00A2\u0006\u0004\b4\u00105J+\u0010:\u001A\u00020$*\u0002032\u0006\u00107\u001A\u0002062\u0006\u00108\u001A\u00020 2\u0006\u00109\u001A\u00020 H\u0002\u00A2\u0006\u0004\b:\u0010;J\u0017\u0010<\u001A\u00020 2\u0006\u00107\u001A\u000206H\u0002\u00A2\u0006\u0004\b<\u0010=J\u001F\u0010@\u001A\u00020 2\u0006\u0010>\u001A\u00020 2\u0006\u0010?\u001A\u00020 H\u0002\u00A2\u0006\u0004\b@\u0010AJ\u001C\u0010B\u001A\u00020$*\u0002032\u0006\u0010\f\u001A\u00020\u0002H\u0082\u0004\u00A2\u0006\u0004\bB\u00105R\"\u0010C\u001A\u00020 8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bC\u0010D\u001A\u0004\bE\u0010F\"\u0004\bG\u0010HR,\u0010K\u001A\u0014\u0012\u0004\u0012\u00020\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000E0J0I8\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\bK\u0010L\u001A\u0004\bM\u0010NR\"\u0010O\u001A\u00020 8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bO\u0010D\u001A\u0004\bP\u0010F\"\u0004\bQ\u0010HR\u001B\u0010U\u001A\u00020 8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\bR\u0010S\u001A\u0004\bT\u0010FR\u001B\u0010X\u001A\u00020 8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\bV\u0010S\u001A\u0004\bW\u0010FR\"\u0010Y\u001A\u00020 8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bY\u0010D\u001A\u0004\bZ\u0010F\"\u0004\b[\u0010HR\"\u0010\\\u001A\u00020\u001C8\u0016@\u0016X\u0096.\u00A2\u0006\u0012\n\u0004\b\\\u0010]\u001A\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010c\u001A\u00020b8\u0006@\u0006X\u0086.\u00A2\u0006\u0012\n\u0004\bc\u0010d\u001A\u0004\be\u0010f\"\u0004\bg\u0010hR\u0014\u0010l\u001A\u00020i8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\bj\u0010k\u00A8\u0006m"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/image/ImageItemSpec;", "Lcom/kakao/keditor/plugin/itemspec/RootItemSpec;", "Lcom/kakao/keditor/plugin/pluginspec/image/ImageItem;", "Lcom/kakao/keditor/plugin/HasItemDecoration;", "<init>", "()V", "Lcom/kakao/keditor/KeditorItem;", "createKeditorItem", "()Lcom/kakao/keditor/KeditorItem;", "Landroid/content/Context;", "context", "Lcom/kakao/keditor/cdm/CDM$Item;", "item", "", "", "", "attr", "toKeditorItem", "(Landroid/content/Context;Lcom/kakao/keditor/cdm/CDM$Item;Ljava/util/Map;)Lcom/kakao/keditor/plugin/pluginspec/image/ImageItem;", "toCdmItem", "(Lcom/kakao/keditor/plugin/pluginspec/image/ImageItem;)Lcom/kakao/keditor/cdm/CDM$Item;", "Landroidx/recyclerview/widget/a1;", "itemDecoration", "()Landroidx/recyclerview/widget/a1;", "Landroid/view/ViewGroup;", "parent", "Landroid/view/LayoutInflater;", "layoutInflater", "Landroid/view/View;", "onViewCreated", "(Landroid/view/ViewGroup;Landroid/view/LayoutInflater;)Landroid/view/View;", "view", "", "position", "Lcom/kakao/keditor/KeditorState;", "editorState", "Lkotlin/L;", "onItemBound", "(Landroid/view/View;Lcom/kakao/keditor/KeditorItem;ILcom/kakao/keditor/KeditorState;)V", "createContextMenu", "(Landroid/content/Context;)V", "bind", "(Lcom/kakao/keditor/KeditorItem;Landroid/view/View;)V", "Landroidx/databinding/W;", "getContextMenuBinding", "()Landroidx/databinding/W;", "itemView", "Lcom/kakao/keditor/util/eventbus/ViewRequest;", "request", "onRenderingRequest", "(Landroid/view/View;Lcom/kakao/keditor/util/eventbus/ViewRequest;)V", "Lcom/kakao/keditor/plugin/databinding/KeItemImageBinding;", "loadImage", "(Lcom/kakao/keditor/plugin/databinding/KeItemImageBinding;Lcom/kakao/keditor/plugin/pluginspec/image/ImageItem;)V", "Lcom/kakao/keditor/plugin/attrs/item/MobileStyle;", "mobileStyle", "originWidth", "originHeight", "updateLayoutParams", "(Lcom/kakao/keditor/plugin/databinding/KeItemImageBinding;Lcom/kakao/keditor/plugin/attrs/item/MobileStyle;II)V", "getMobileStylePadding", "(Lcom/kakao/keditor/plugin/attrs/item/MobileStyle;)I", "width", "height", "calculateSamplingSize", "(II)I", "updateViewAlign", "editorId", "I", "getEditorId", "()I", "setEditorId", "(I)V", "", "", "knownEnumValues", "Ljava/util/Map;", "getKnownEnumValues", "()Ljava/util/Map;", "layout", "getLayout", "setLayout", "minWidthImageForRepresentativeButton$delegate", "Lkotlin/l;", "getMinWidthImageForRepresentativeButton", "minWidthImageForRepresentativeButton", "minHeightImageForRepresentativeButton$delegate", "getMinHeightImageForRepresentativeButton", "minHeightImageForRepresentativeButton", "contextMenulayout", "getContextMenulayout", "setContextMenulayout", "contextMenuLayoutView", "Landroid/view/View;", "getContextMenuLayoutView", "()Landroid/view/View;", "setContextMenuLayoutView", "(Landroid/view/View;)V", "Lcom/kakao/keditor/plugin/databinding/KeToolbarImageMenuBinding;", "menuBinding", "Lcom/kakao/keditor/plugin/databinding/KeToolbarImageMenuBinding;", "getMenuBinding", "()Lcom/kakao/keditor/plugin/databinding/KeToolbarImageMenuBinding;", "setMenuBinding", "(Lcom/kakao/keditor/plugin/databinding/KeToolbarImageMenuBinding;)V", "", "getRepresentativeImageEnable", "()Z", "representativeImageEnable", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ImageItemSpec extends RootItemSpec implements HasItemDecoration {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] arr_v = new int[MobileStyle.values().length];
            try {
                arr_v[MobileStyle.Origin.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[MobileStyle.Full.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[MobileStyle.Content.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$0 = arr_v;
        }
    }

    public View contextMenuLayoutView;
    private int contextMenulayout;
    private int editorId;
    private final Map knownEnumValues;
    private int layout;
    public KeToolbarImageMenuBinding menuBinding;
    private final l minHeightImageForRepresentativeButton$delegate;
    private final l minWidthImageForRepresentativeButton$delegate;

    public ImageItemSpec() {
        super();
        this.knownEnumValues = G0.mapOf(new Pair[]{t.to("style", Style.Companion.typeSet()), t.to("mobileStyle", MobileStyle.Companion.typeSet())});
        this.layout = layout.ke_item_image;
        this.minWidthImageForRepresentativeButton$delegate = n.lazy(new a() {
            {
                ImageItemSpec.this = imageItemSpec0;
                super(0);
            }

            public final Integer invoke() {
                Activity activity0 = ImageItemSpec.this.findActivity();
                if(activity0 != null) {
                    Resources resources0 = activity0.getResources();
                    return resources0 == null ? 0 : resources0.getDimensionPixelOffset(dimen.ke_image_min_width_for_representative_image);
                }
                return 0;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.minHeightImageForRepresentativeButton$delegate = n.lazy(new a() {
            {
                ImageItemSpec.this = imageItemSpec0;
                super(0);
            }

            public final Integer invoke() {
                Activity activity0 = ImageItemSpec.this.findActivity();
                if(activity0 != null) {
                    Resources resources0 = activity0.getResources();
                    return resources0 == null ? 0 : resources0.getDimensionPixelOffset(dimen.ke_image_min_height_for_representative_image);
                }
                return 0;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.contextMenulayout = layout.ke_toolbar_image_menu;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ContextMenuHandler
    public void bind(KeditorItem keditorItem0, View view0) {
        KeToolbarImageMenuBinding keToolbarImageMenuBinding0 = this.getMenuBinding();
        A.checkNotNull(keditorItem0, "null cannot be cast to non-null type com.kakao.keditor.plugin.pluginspec.image.ImageItem");
        keToolbarImageMenuBinding0.setImageItem(((ImageItem)keditorItem0));
        this.getMenuBinding().setMediaMenuListener(new MediaMenuClickListener(this) {
            final KeditorItem $item;

            {
                this.$item = keditorItem0;
                ImageItemSpec.this = imageItemSpec0;
                super();
            }

            @Override  // com.kakao.keditor.plugin.itemspec.menulistener.MediaMenuClickListener
            public void onAlignmentChanged(Alignment alignment0) {
                A.checkNotNullParameter(alignment0, "alignment");
                Others alignmentType$Others0 = Others.INSTANCE;
                Alignment alignment1 = alignment0.next(alignmentType$Others0);
                if(((ImageItem)this.$item) == null) {
                    ((ImageItem)this.$item).setAlignment(alignment1);
                }
                else {
                    Style style0 = alignment1.toStyle();
                    ((ImageItem)this.$item).setStyle(style0);
                }
                ImageItemSpec.this.getMenuBinding().setImageItem(((ImageItem)this.$item));
                RefreshPosition viewRequest$RefreshPosition0 = new RefreshPosition(ImageItemSpec.this.indexOf(this.$item));
                KeEvent.INSTANCE.postInScope(viewRequest$RefreshPosition0);
                String s = ((ImageItem)this.$item).getAlignment().toCdmValue(alignmentType$Others0);
                Keditor.clickEvent$default(Keditor.INSTANCE, "image-toolbar", s, null, 4, null);
            }

            @Override  // com.kakao.keditor.plugin.itemspec.menulistener.MediaMenuClickListener
            public void onEditImageClicked() {
                EditKeditorItem pluginSpecRequest$EditKeditorItem0 = new EditKeditorItem("image", ImageItemSpec.this.indexOf(this.$item), this.$item);
                KeEvent.INSTANCE.postInScope(pluginSpecRequest$EditKeditorItem0);
                Keditor.clickEvent$default(Keditor.INSTANCE, "image-toolbar", "edit", null, 4, null);
                Keditor.INSTANCE.loadEventWithVersion("photos-android-0.0.0");
            }

            @Override  // com.kakao.keditor.plugin.itemspec.menulistener.MediaMenuClickListener
            public void onEditImageGridClicked() {
            }

            @Override  // com.kakao.keditor.plugin.itemspec.menulistener.MediaMenuClickListener
            public void onLinkClicked() {
                if(this.$item instanceof Linkable && ImageItemSpec.this.findActivity() instanceof w) {
                    Activity activity0 = ImageItemSpec.this.findActivity();
                    A.checkNotNull(activity0, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                    A0 a00 = ((w)activity0).getSupportFragmentManager();
                    com.kakao.keditor.plugin.itemspec.image.ImageItemSpec.bind.1.onLinkClicked.1.1 imageItemSpec$bind$1$onLinkClicked$1$10 = new p(ImageItemSpec.this) {
                        final KeditorItem $item;

                        {
                            this.$item = keditorItem0;
                            ImageItemSpec.this = imageItemSpec0;
                            super(2);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            this.invoke(((String)object0), ((String)object1));
                            return L.INSTANCE;
                        }

                        public final void invoke(String s, String s1) {
                            A.checkNotNullParameter(s1, "<anonymous parameter 1>");
                            ((ImageItem)this.$item).setLink(s);
                            RequestFocus viewRequest$RequestFocus0 = new RequestFocus(ImageItemSpec.this.indexOf(this.$item), false, 2, null);
                            KeEvent.INSTANCE.postInScope(viewRequest$RequestFocus0);
                        }
                    };
                    LinkFormDialog.Companion.newInstance("", ((ImageItem)this.$item).getLink(), true, imageItemSpec$bind$1$onLinkClicked$1$10).show(a00, "LinkFormDialog");
                }
                Keditor.clickEvent$default(Keditor.INSTANCE, "image-toolbar", "link", null, 4, null);
            }

            @Override  // com.kakao.keditor.plugin.itemspec.menulistener.MediaMenuClickListener
            public void onMobileStyleChangeClicked(MobileStyle mobileStyle0) {
                A.checkNotNullParameter(mobileStyle0, "mobileStyle");
                KeditorItem keditorItem0 = this.$item;
                if(keditorItem0 instanceof Styled) {
                    ((ImageItem)keditorItem0).setMobileStyle(mobileStyle0);
                }
                ImageItemSpec.this.getMenuBinding().setImageItem(((ImageItem)this.$item));
                RefreshPosition viewRequest$RefreshPosition0 = new RefreshPosition(ImageItemSpec.this.indexOf(this.$item));
                KeEvent.INSTANCE.postInScope(viewRequest$RefreshPosition0);
                String s = mobileStyle0.name().toLowerCase(Locale.ROOT);
                A.checkNotNullExpressionValue(s, "toLowerCase(...)");
                Keditor.INSTANCE.clickEvent("image-toolbar", "mobilestyle", s);
            }

            @Override  // com.kakao.keditor.plugin.itemspec.menulistener.MediaMenuClickListener
            public void onRemoveMenuClicked() {
                RemoveItem viewRequest$RemoveItem0 = new RemoveItem(ImageItemSpec.this.indexOf(this.$item), false, 2, null);
                KeEvent.INSTANCE.postInScope(viewRequest$RemoveItem0);
                Keditor.clickEvent$default(Keditor.INSTANCE, "image-toolbar", "remove", null, 4, null);
            }
        });
    }

    private final int calculateSamplingSize(int v, int v1) {
        int v2 = 1;
        if(v * v1 > 0xC80000) {
            while(v1 / 2 / v2 * (v / 2 / v2) > 0xC80000) {
                ++v2;
            }
        }
        return v2;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ContextMenuHandler
    public void createContextMenu(Context context0) {
        Boolean boolean1;
        List list0;
        A.checkNotNullParameter(context0, "context");
        Boolean boolean0 = null;
        W w0 = i.inflate(LayoutInflater.from(context0), this.getContextMenulayout(), null, false);
        A.checkNotNullExpressionValue(w0, "inflate(...)");
        this.setMenuBinding(((KeToolbarImageMenuBinding)w0));
        KeToolbarImageMenuBinding keToolbarImageMenuBinding0 = this.getMenuBinding();
        Keditor keditor0 = Keditor.INSTANCE;
        KeditorView keditorView0 = this.findKeditorView();
        Integer integer0 = keditorView0 == null ? null : keditorView0.getEditorId();
        if(integer0 == null || KeditorStandardKt.getOr(keditor0.getLocalConfigs(), integer0, null) == null || !((Map)z.h(keditor0, integer0)).containsKey("image_style")) {
            Object object1 = keditor0.getConfig().get("image_style");
            if(!(object1 instanceof List)) {
                object1 = null;
            }
            list0 = (List)object1;
        }
        else {
            Object object0 = ((Map)z.h(keditor0, integer0)).get("image_style");
            if(!(object0 instanceof List)) {
                object0 = null;
            }
            list0 = (List)object0;
        }
        if(list0 == null) {
            list0 = null;
        }
        keToolbarImageMenuBinding0.setImageStyles(list0);
        KeToolbarImageMenuBinding keToolbarImageMenuBinding1 = this.getMenuBinding();
        KeditorView keditorView1 = this.findKeditorView();
        Integer integer1 = keditorView1 == null ? null : keditorView1.getEditorId();
        if(integer1 == null || KeditorStandardKt.getOr(keditor0.getLocalConfigs(), integer1, null) == null || !((Map)z.h(keditor0, integer1)).containsKey("enable_image_edit")) {
            Object object3 = keditor0.getConfig().get("enable_image_edit");
            if(!(object3 instanceof Boolean)) {
                object3 = null;
            }
            boolean1 = (Boolean)object3;
        }
        else {
            Object object2 = ((Map)z.h(keditor0, integer1)).get("enable_image_edit");
            if(!(object2 instanceof Boolean)) {
                object2 = null;
            }
            boolean1 = (Boolean)object2;
        }
        if(boolean1 != null) {
            boolean0 = boolean1;
        }
        keToolbarImageMenuBinding1.setIsEnableImageEdit((boolean0 == null ? true : boolean0.booleanValue()));
        View view0 = this.getMenuBinding().getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        this.setContextMenuLayoutView(view0);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public KeditorItem createKeditorItem() {
        return new ImageItem();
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

    public final KeToolbarImageMenuBinding getMenuBinding() {
        KeToolbarImageMenuBinding keToolbarImageMenuBinding0 = this.menuBinding;
        if(keToolbarImageMenuBinding0 != null) {
            return keToolbarImageMenuBinding0;
        }
        A.throwUninitializedPropertyAccessException("menuBinding");
        return null;
    }

    private final int getMinHeightImageForRepresentativeButton() {
        return ((Number)this.minHeightImageForRepresentativeButton$delegate.getValue()).intValue();
    }

    private final int getMinWidthImageForRepresentativeButton() {
        return ((Number)this.minWidthImageForRepresentativeButton$delegate.getValue()).intValue();
    }

    private final int getMobileStylePadding(MobileStyle mobileStyle0) {
        switch(WhenMappings.$EnumSwitchMapping$0[mobileStyle0.ordinal()]) {
            case 1: 
            case 2: {
                return 0;
            }
            case 3: {
                return (int)UnitConversionKt.dp2px(20.0f);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    private final boolean getRepresentativeImageEnable() {
        Boolean boolean1;
        Keditor keditor0 = Keditor.INSTANCE;
        Integer integer0 = this.getEditorId();
        Boolean boolean0 = null;
        if(KeditorStandardKt.getOr(keditor0.getLocalConfigs(), integer0, null) == null || !((Map)z.h(keditor0, integer0)).containsKey("representative_image_enabled")) {
            Object object1 = keditor0.getConfig().get("representative_image_enabled");
            if(!(object1 instanceof Boolean)) {
                object1 = null;
            }
            boolean1 = (Boolean)object1;
        }
        else {
            Object object0 = ((Map)z.h(keditor0, integer0)).get("representative_image_enabled");
            if(!(object0 instanceof Boolean)) {
                object0 = null;
            }
            boolean1 = (Boolean)object0;
        }
        if(boolean1 != null) {
            boolean0 = boolean1;
        }
        return boolean0 == null ? false : boolean0.booleanValue();
    }

    @Override  // com.kakao.keditor.plugin.HasItemDecoration
    public a1 itemDecoration() {
        return MediaItemDecoration.INSTANCE;
    }

    private final void loadImage(KeItemImageBinding keItemImageBinding0, ImageItem imageItem0) {
        ImageLoader imageLoader0 = Keditor.INSTANCE.getImageLoader();
        if(imageLoader0 != null) {
            A.checkNotNullExpressionValue(keItemImageBinding0.keItemImage, "keItemImage");
            String s = imageItem0.getSrc();
            com.kakao.keditor.plugin.itemspec.image.ImageItemSpec.loadImage.1 imageItemSpec$loadImage$10 = new a() {
                final ImageItem $item;

                {
                    this.$item = imageItem0;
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
            };
            com.kakao.keditor.plugin.itemspec.image.ImageItemSpec.loadImage.2 imageItemSpec$loadImage$20 = new a(keItemImageBinding0) {
                final ImageItem $item;
                final KeItemImageBinding $this_loadImage;

                {
                    this.$item = imageItem0;
                    this.$this_loadImage = keItemImageBinding0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    this.$item.setLoadingStatus(Failed.INSTANCE);
                    ColorDrawable colorDrawable0 = new ColorDrawable(this.$this_loadImage.getRoot().getContext().getResources().getColor(color.ke_gray_box_bg));
                    this.$this_loadImage.keItemImageWrapper.setForeground(colorDrawable0);
                }
            };
            com.kakao.keditor.plugin.itemspec.image.ImageItemSpec.loadImage.3 imageItemSpec$loadImage$30 = new a(imageItem0) {
                final ImageItem $item;
                final KeItemImageBinding $this_loadImage;

                {
                    this.$this_loadImage = keItemImageBinding0;
                    this.$item = imageItem0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    this.$this_loadImage.setImageItem(this.$item);
                }
            };
            DefaultImpls.loadImage$default(imageLoader0, keItemImageBinding0.keItemImage, s, "image", null, null, imageItemSpec$loadImage$10, imageItemSpec$loadImage$20, imageItemSpec$loadImage$30, true, 24, null);
        }
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ItemViewHandler
    public void onItemBound(View view0, KeditorItem keditorItem0, int v, KeditorState keditorState0) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(keditorItem0, "item");
        A.checkNotNullParameter(keditorState0, "editorState");
        KeItemImageBinding keItemImageBinding0 = (KeItemImageBinding)i.bind(view0);
        if(keItemImageBinding0 != null) {
            keItemImageBinding0.setHasFocus(v == keditorState0.getFocusedItemPosition());
            keItemImageBinding0.setImageItem(((ImageItem)keditorItem0));
            keItemImageBinding0.setPosition(v);
            keItemImageBinding0.setRepresentativeImageEnable(this.getRepresentativeImageEnable());
            Integer integer0 = ((ImageItem)keditorItem0).getWidth();
            int v1 = integer0 == null ? ((ImageItem)keditorItem0).getOriginWidth() : ((int)integer0);
            Integer integer1 = ((ImageItem)keditorItem0).getHeight();
            this.updateLayoutParams(keItemImageBinding0, ((ImageItem)keditorItem0).getMobileStyle(), v1, (integer1 == null ? ((ImageItem)keditorItem0).getOriginHeight() : ((int)integer1)));
            ((ImageItem)keditorItem0).setLoadingStatus(OnLoading.INSTANCE);
            this.updateViewAlign(keItemImageBinding0, ((ImageItem)keditorItem0));
            this.loadImage(keItemImageBinding0, ((ImageItem)keditorItem0));
        }
    }

    @Override  // com.kakao.keditor.plugin.itemspec.RootItemSpec
    public void onRenderingRequest(View view0, ViewRequest viewRequest0) {
        A.checkNotNullParameter(viewRequest0, "request");
        if(viewRequest0 instanceof UpdateRepresentState) {
            Keditor.clickEvent$default(Keditor.INSTANCE, "kImage", "representation", null, 4, null);
            KeditorItem keditorItem0 = ((UpdateRepresentState)viewRequest0).getItem();
            ImageItem imageItem0 = keditorItem0 instanceof ImageItem ? ((ImageItem)keditorItem0) : null;
            if(imageItem0 != null) {
                imageItem0.setRepresent(((UpdateRepresentState)viewRequest0).isSet());
                RefreshPosition viewRequest$RefreshPosition0 = new RefreshPosition(((UpdateRepresentState)viewRequest0).getPosition());
                KeEvent.INSTANCE.postInScope(viewRequest$RefreshPosition0);
            }
        }
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ItemViewHandler
    public View onViewCreated(ViewGroup viewGroup0, LayoutInflater layoutInflater0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(layoutInflater0, "layoutInflater");
        KeItemImageBinding keItemImageBinding0 = (KeItemImageBinding)i.inflate(layoutInflater0, this.getLayout(), viewGroup0, false);
        b b0 = new b(this, 2);
        keItemImageBinding0.keItemImageLayoutWrapper.setOnFocusChangeListener(b0);
        A.checkNotNullExpressionValue(keItemImageBinding0.keItemImageCaptionEditText, "keItemImageCaptionEditText");
        EditTextStandardKt.applyCustomFont(keItemImageBinding0.keItemImageCaptionEditText);
        A.checkNotNullExpressionValue(keItemImageBinding0.keItemImageCaptionEditText, "keItemImageCaptionEditText");
        com.kakao.keditor.plugin.itemspec.image.ImageItemSpec.onViewCreated..inlined.addTextChangedListener.default.1 imageItemSpec$onViewCreated$$inlined$addTextChangedListener$default$10 = new TextWatcher(this) {
            final KeItemImageBinding $binding$inlined;

            {
                this.$binding$inlined = keItemImageBinding0;
                ImageItemSpec.this = imageItemSpec0;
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
                    this.$binding$inlined.keItemImageCaptionEditText.getText().delete(v, v + 1);
                }
                View view0 = this.$binding$inlined.getRoot();
                A.checkNotNullExpressionValue(view0, "getRoot(...)");
                com.kakao.keditor.plugin.itemspec.image.ImageItemSpec.onViewCreated.2.1 imageItemSpec$onViewCreated$2$10 = new com.kakao.keditor.plugin.itemspec.image.ImageItemSpec.onViewCreated.2.1(charSequence0);
                ImageItemSpec.this.ifFoundItem(view0, imageItemSpec$onViewCreated$2$10);
            }
        };
        keItemImageBinding0.keItemImageCaptionEditText.addTextChangedListener(imageItemSpec$onViewCreated$$inlined$addTextChangedListener$default$10);
        View view0 = keItemImageBinding0.getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/image/ImageItem;", "it", "Lkotlin/L;", "invoke", "(Lcom/kakao/keditor/plugin/pluginspec/image/ImageItem;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.keditor.plugin.itemspec.image.ImageItemSpec.onViewCreated.2.1 extends Lambda implements U7.l {
            final CharSequence $s;

            public com.kakao.keditor.plugin.itemspec.image.ImageItemSpec.onViewCreated.2.1(CharSequence charSequence0) {
                this.$s = charSequence0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((ImageItem)object0));
                return L.INSTANCE;
            }

            public final void invoke(ImageItem imageItem0) {
                A.checkNotNullParameter(imageItem0, "it");
                imageItem0.setCaption(String.valueOf(this.$s));
            }
        }

    }

    private static final void onViewCreated$lambda$10(ImageItemSpec imageItemSpec0, View view0, boolean z) {
        A.checkNotNullParameter(imageItemSpec0, "this$0");
        if(z) {
            KeditorView keditorView0 = imageItemSpec0.findKeditorView();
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

    public final void setMenuBinding(KeToolbarImageMenuBinding keToolbarImageMenuBinding0) {
        A.checkNotNullParameter(keToolbarImageMenuBinding0, "<set-?>");
        this.menuBinding = keToolbarImageMenuBinding0;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public Item toCdmItem(KeditorItem keditorItem0) {
        return this.toCdmItem(((ImageItem)keditorItem0));
    }

    public Item toCdmItem(ImageItem imageItem0) {
        A.checkNotNullParameter(imageItem0, "item");
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        linkedHashMap0.put("src", imageItem0.getSrc());
        linkedHashMap0.put("originWidth", imageItem0.getOriginWidth());
        linkedHashMap0.put("originHeight", imageItem0.getOriginHeight());
        linkedHashMap0.put("style", imageItem0.getValueOrBypass("style", imageItem0.getStyle().toCdm()));
        linkedHashMap0.put("mobileStyle", imageItem0.getValueOrBypass("mobileStyle", imageItem0.getMobileStyle().getStr()));
        Integer integer0 = imageItem0.getWidth();
        if(integer0 != null) {
            linkedHashMap0.put("width", integer0.intValue());
        }
        Integer integer1 = imageItem0.getHeight();
        if(integer1 != null) {
            linkedHashMap0.put("height", integer1.intValue());
        }
        String s = imageItem0.getLink();
        if(s != null) {
            linkedHashMap0.put("link", s);
        }
        Boolean boolean0 = imageItem0.isLinkNewWindow();
        if(boolean0 != null) {
            linkedHashMap0.put("isLinkNewWindow", boolean0);
        }
        String s1 = imageItem0.getTitle();
        if(s1 != null) {
            linkedHashMap0.put("title", s1);
        }
        String s2 = imageItem0.getAlt();
        if(s2 != null) {
            linkedHashMap0.put("alt", s2);
        }
        String s3 = imageItem0.getCaption();
        if(s3 != null) {
            linkedHashMap0.put("caption", s3);
        }
        String s4 = imageItem0.getMimeType();
        if(s4 != null) {
            linkedHashMap0.put("mimeType", s4);
        }
        return new Item("image", linkedHashMap0, null, 4, null);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public KeditorItem toKeditorItem(Context context0, Item cDM$Item0, Map map0) {
        return this.toKeditorItem(context0, cDM$Item0, map0);
    }

    public ImageItem toKeditorItem(Context context0, Item cDM$Item0, Map map0) {
        String s;
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(cDM$Item0, "item");
        A.checkNotNullParameter(map0, "attr");
        ImageItem imageItem0 = new ImageItem();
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
        imageItem0.setSrc(s);
        Object object1 = ItemValidatorKt.pop(map0, "originWidth", true);
        String s1 = null;
        Number number0 = object1 instanceof Number ? ((Number)object1) : null;
        imageItem0.setOriginWidth((number0 == null ? 0 : number0.intValue()));
        Object object2 = ItemValidatorKt.pop(map0, "originHeight", true);
        Number number1 = object2 instanceof Number ? ((Number)object2) : null;
        imageItem0.setOriginHeight((number1 == null ? 0 : number1.intValue()));
        String s2 = this.popValueOrDefault(map0, "style", Left.INSTANCE.toCdm(), true);
        imageItem0.setStyle(Style.Companion.byName(s2));
        String s3 = MobileStyle.Origin.getStr().toLowerCase();
        A.checkNotNullExpressionValue(s3, "toLowerCase(...)");
        String s4 = this.popValueOrDefault(map0, "mobileStyle", s3, true);
        imageItem0.setMobileStyle(MobileStyle.Companion.byName(s4));
        Object object3 = ItemValidatorKt.pop$default(map0, "width", false, 2, null);
        Number number2 = object3 instanceof Number ? ((Number)object3) : null;
        imageItem0.setWidth((number2 == null ? null : number2.intValue()));
        Object object4 = ItemValidatorKt.pop$default(map0, "height", false, 2, null);
        Number number3 = object4 instanceof Number ? ((Number)object4) : null;
        imageItem0.setHeight((number3 == null ? null : number3.intValue()));
        Object object5 = ItemValidatorKt.pop$default(map0, "link", false, 2, null);
        imageItem0.setLink((object5 == null ? null : object5.toString()));
        Object object6 = ItemValidatorKt.pop$default(map0, "isLinkNewWindow", false, 2, null);
        Boolean boolean0 = object6 instanceof Boolean ? ((Boolean)object6) : null;
        if(boolean0 == null) {
            boolean0 = Boolean.FALSE;
        }
        imageItem0.setLinkNewWindow(boolean0);
        Object object7 = ItemValidatorKt.pop$default(map0, "title", false, 2, null);
        imageItem0.setTitle((object7 == null ? null : object7.toString()));
        Object object8 = ItemValidatorKt.pop$default(map0, "alt", false, 2, null);
        imageItem0.setAlt((object8 == null ? null : object8.toString()));
        Object object9 = ItemValidatorKt.pop$default(map0, "caption", false, 2, null);
        imageItem0.setCaption((object9 == null ? null : object9.toString()));
        Object object10 = ItemValidatorKt.pop$default(map0, "mimeType", false, 2, null);
        if(object10 != null) {
            s1 = object10.toString();
        }
        imageItem0.setMimeType(s1);
        imageItem0.setLocation((new Regex("https?://").containsMatchIn(imageItem0.getSrc()) ? Location.UPLOADED : Location.LOCAL));
        imageItem0.setLoadingStatus(OnLoading.INSTANCE);
        return imageItem0;
    }

    private final void updateLayoutParams(KeItemImageBinding keItemImageBinding0, MobileStyle mobileStyle0, int v, int v1) {
        int v7;
        int v3;
        int v2 = this.getMobileStylePadding(mobileStyle0);
        ViewParent viewParent0 = keItemImageBinding0.getRoot().getParent();
        ViewGroup viewGroup0 = viewParent0 instanceof ViewGroup ? ((ViewGroup)viewParent0) : null;
        if(viewGroup0 == null) {
            Context context0 = keItemImageBinding0.getRoot().getContext();
            A.checkNotNullExpressionValue(context0, "getContext(...)");
            v3 = ScreenKt.getScreenWidth(context0);
        }
        else {
            v3 = viewGroup0.getWidth();
        }
        int v4 = v3 - v2 * 2;
        int v5 = v == 0 ? ((int)(((float)(v4 * 3)) / 4.0f)) : v1 * v4 / v;
        if(v <= 0 || v1 <= 0 || !mobileStyle0.isOriginStyle()) {
            v7 = v5;
        }
        else {
            int v6 = v4 * v / 720;
            if(v6 < v4) {
                v7 = v1 * v6 / v;
                v4 = v6;
            }
            else {
                v7 = v5;
            }
        }
        int v8 = this.calculateSamplingSize(v4, v7);
        int v9 = v4 / v8;
        int v10 = v7 / v8;
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = keItemImageBinding0.keItemImage.getLayoutParams();
        viewGroup$LayoutParams0.width = v9;
        viewGroup$LayoutParams0.height = v10;
        keItemImageBinding0.keItemImage.setLayoutParams(viewGroup$LayoutParams0);
        keItemImageBinding0.keItemImageLoadingLayout.getLayoutParams().height = v5;
        keItemImageBinding0.setTooSmallToShow(v9 < this.getMinWidthImageForRepresentativeButton() || v10 < this.getMinHeightImageForRepresentativeButton());
    }

    private final void updateViewAlign(KeItemImageBinding keItemImageBinding0, ImageItem imageItem0) {
        int v = 17;
        Style style0 = imageItem0.getStyle();
        int v1 = WhenMappings.$EnumSwitchMapping$0[imageItem0.getMobileStyle().ordinal()];
        if(v1 == 1) {
            v = style0.toAlignment().toGravity();
        }
        else if(v1 != 2 && v1 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = keItemImageBinding0.keItemImageWrapper.getLayoutParams();
        A.checkNotNull(viewGroup$LayoutParams0, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams)viewGroup$LayoutParams0).gravity = v | 16;
        ViewGroup.LayoutParams viewGroup$LayoutParams1 = keItemImageBinding0.keItemImageCaptionEditText.getLayoutParams();
        A.checkNotNull(viewGroup$LayoutParams1, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams)viewGroup$LayoutParams1).gravity = v;
        keItemImageBinding0.keItemImageLayout.requestLayout();
    }
}

