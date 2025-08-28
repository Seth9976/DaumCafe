package com.kakao.keditor.plugin.itemspec.video;

import U7.a;
import U7.l;
import Va.b;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.databinding.W;
import androidx.databinding.i;
import androidx.recyclerview.widget.a1;
import com.google.common.base.z;
import com.kakao.common.util.UnitConversionKt;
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
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.attrs.Alignment;
import com.kakao.keditor.plugin.attrs.AlignmentType.Others;
import com.kakao.keditor.plugin.attrs.LoadingStatus.Failed;
import com.kakao.keditor.plugin.attrs.LoadingStatus.OnLoading;
import com.kakao.keditor.plugin.attrs.LoadingStatus.Succeed;
import com.kakao.keditor.plugin.attrs.Style.Left;
import com.kakao.keditor.plugin.attrs.Style;
import com.kakao.keditor.plugin.attrs.item.Location;
import com.kakao.keditor.plugin.attrs.item.MobileStyle;
import com.kakao.keditor.plugin.attrs.item.Styled;
import com.kakao.keditor.plugin.databinding.KeItemVideoBinding;
import com.kakao.keditor.plugin.databinding.KeToolbarVideoMenuBinding;
import com.kakao.keditor.plugin.itemspec.ItemValidatorKt;
import com.kakao.keditor.plugin.itemspec.RootItemSpec;
import com.kakao.keditor.plugin.itemspec.menulistener.MediaMenuClickListener;
import com.kakao.keditor.standard.EditTextStandardKt;
import com.kakao.keditor.standard.KeditorStandardKt;
import com.kakao.keditor.util.eventbus.KeEvent;
import com.kakao.keditor.util.eventbus.ViewRequest.RefreshPosition;
import com.kakao.keditor.util.eventbus.ViewRequest.RemoveItem;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.t;
import kotlin.text.Regex;

@KeditorItemType(type = "video")
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000E\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007\u00A2\u0006\u0004\b\u0004\u0010\u0005J\u000F\u0010\u0006\u001A\u00020\u0002H\u0016\u00A2\u0006\u0004\b\u0006\u0010\u0007J3\u0010\u0010\u001A\u00020\u00022\u0006\u0010\t\u001A\u00020\b2\u0006\u0010\u000B\u001A\u00020\n2\u0012\u0010\u000F\u001A\u000E\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000E0\fH\u0014\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001A\u00020\n2\u0006\u0010\u000B\u001A\u00020\u0002H\u0014\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u000F\u0010\u0015\u001A\u00020\u0014H\u0016\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u001F\u0010\u001C\u001A\u00020\u001B2\u0006\u0010\u0018\u001A\u00020\u00172\u0006\u0010\u001A\u001A\u00020\u0019H\u0016\u00A2\u0006\u0004\b\u001C\u0010\u001DJ/\u0010%\u001A\u00020$2\u0006\u0010\u001E\u001A\u00020\u001B2\u0006\u0010\u000B\u001A\u00020\u001F2\u0006\u0010!\u001A\u00020 2\u0006\u0010#\u001A\u00020\"H\u0016\u00A2\u0006\u0004\b%\u0010&J\u0017\u0010\'\u001A\u00020$2\u0006\u0010\t\u001A\u00020\bH\u0016\u00A2\u0006\u0004\b\'\u0010(J#\u0010)\u001A\u00020$2\b\u0010\u000B\u001A\u0004\u0018\u00010\u001F2\b\u0010\u001E\u001A\u0004\u0018\u00010\u001BH\u0016\u00A2\u0006\u0004\b)\u0010*J\u000F\u0010,\u001A\u00020+H\u0016\u00A2\u0006\u0004\b,\u0010-J\u001C\u0010/\u001A\u00020$*\u00020.2\u0006\u0010\u000B\u001A\u00020\u0002H\u0082\u0004\u00A2\u0006\u0004\b/\u00100J\u001C\u00101\u001A\u00020$*\u00020.2\u0006\u0010\u000B\u001A\u00020\u0002H\u0082\u0004\u00A2\u0006\u0004\b1\u00100J\u0017\u00104\u001A\u00020 2\u0006\u00103\u001A\u000202H\u0002\u00A2\u0006\u0004\b4\u00105J\u001C\u00106\u001A\u00020$*\u00020.2\u0006\u00103\u001A\u000202H\u0082\u0004\u00A2\u0006\u0004\b6\u00107J\u001E\u00109\u001A\u00020$*\u00020.2\b\u00108\u001A\u0004\u0018\u00010\rH\u0082\u0004\u00A2\u0006\u0004\b9\u0010:J\u0013\u0010;\u001A\u00020$*\u00020.H\u0002\u00A2\u0006\u0004\b;\u0010<R\"\u0010=\u001A\u00020 8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b=\u0010>\u001A\u0004\b?\u0010@\"\u0004\bA\u0010BR,\u0010E\u001A\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0D0C8\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\bE\u0010F\u001A\u0004\bG\u0010HR\"\u0010I\u001A\u00020 8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bI\u0010>\u001A\u0004\bJ\u0010@\"\u0004\bK\u0010BR\"\u0010L\u001A\u00020 8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bL\u0010>\u001A\u0004\bM\u0010@\"\u0004\bN\u0010BR\"\u0010O\u001A\u00020\u001B8\u0016@\u0016X\u0096.\u00A2\u0006\u0012\n\u0004\bO\u0010P\u001A\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010V\u001A\u00020U8\u0006@\u0006X\u0086.\u00A2\u0006\u0012\n\u0004\bV\u0010W\u001A\u0004\bX\u0010Y\"\u0004\bZ\u0010[\u00A8\u0006\\"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/video/VideoItemSpec;", "Lcom/kakao/keditor/plugin/itemspec/RootItemSpec;", "Lcom/kakao/keditor/plugin/itemspec/video/VideoItem;", "Lcom/kakao/keditor/plugin/HasItemDecoration;", "<init>", "()V", "createKeditorItem", "()Lcom/kakao/keditor/plugin/itemspec/video/VideoItem;", "Landroid/content/Context;", "context", "Lcom/kakao/keditor/cdm/CDM$Item;", "item", "", "", "", "attr", "toKeditorItem", "(Landroid/content/Context;Lcom/kakao/keditor/cdm/CDM$Item;Ljava/util/Map;)Lcom/kakao/keditor/plugin/itemspec/video/VideoItem;", "toCdmItem", "(Lcom/kakao/keditor/plugin/itemspec/video/VideoItem;)Lcom/kakao/keditor/cdm/CDM$Item;", "Landroidx/recyclerview/widget/a1;", "itemDecoration", "()Landroidx/recyclerview/widget/a1;", "Landroid/view/ViewGroup;", "parent", "Landroid/view/LayoutInflater;", "layoutInflater", "Landroid/view/View;", "onViewCreated", "(Landroid/view/ViewGroup;Landroid/view/LayoutInflater;)Landroid/view/View;", "view", "Lcom/kakao/keditor/KeditorItem;", "", "position", "Lcom/kakao/keditor/KeditorState;", "editorState", "Lkotlin/L;", "onItemBound", "(Landroid/view/View;Lcom/kakao/keditor/KeditorItem;ILcom/kakao/keditor/KeditorState;)V", "createContextMenu", "(Landroid/content/Context;)V", "bind", "(Lcom/kakao/keditor/KeditorItem;Landroid/view/View;)V", "Landroidx/databinding/W;", "getContextMenuBinding", "()Landroidx/databinding/W;", "Lcom/kakao/keditor/plugin/databinding/KeItemVideoBinding;", "loadingLayout", "(Lcom/kakao/keditor/plugin/databinding/KeItemVideoBinding;Lcom/kakao/keditor/plugin/itemspec/video/VideoItem;)V", "loadImage", "Lcom/kakao/keditor/plugin/attrs/item/MobileStyle;", "mobileStyle", "getMobileStylePadding", "(Lcom/kakao/keditor/plugin/attrs/item/MobileStyle;)I", "updateMobileStyle", "(Lcom/kakao/keditor/plugin/databinding/KeItemVideoBinding;Lcom/kakao/keditor/plugin/attrs/item/MobileStyle;)V", "caption", "updateCaption", "(Lcom/kakao/keditor/plugin/databinding/KeItemVideoBinding;Ljava/lang/String;)V", "showCaptionText", "(Lcom/kakao/keditor/plugin/databinding/KeItemVideoBinding;)V", "editorId", "I", "getEditorId", "()I", "setEditorId", "(I)V", "", "", "knownEnumValues", "Ljava/util/Map;", "getKnownEnumValues", "()Ljava/util/Map;", "layout", "getLayout", "setLayout", "contextMenulayout", "getContextMenulayout", "setContextMenulayout", "contextMenuLayoutView", "Landroid/view/View;", "getContextMenuLayoutView", "()Landroid/view/View;", "setContextMenuLayoutView", "(Landroid/view/View;)V", "Lcom/kakao/keditor/plugin/databinding/KeToolbarVideoMenuBinding;", "menuBinding", "Lcom/kakao/keditor/plugin/databinding/KeToolbarVideoMenuBinding;", "getMenuBinding", "()Lcom/kakao/keditor/plugin/databinding/KeToolbarVideoMenuBinding;", "setMenuBinding", "(Lcom/kakao/keditor/plugin/databinding/KeToolbarVideoMenuBinding;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class VideoItemSpec extends RootItemSpec implements HasItemDecoration {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] arr_v = new int[MobileStyle.values().length];
            try {
                arr_v[MobileStyle.Full.ordinal()] = 1;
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
    public KeToolbarVideoMenuBinding menuBinding;

    public VideoItemSpec() {
        super();
        this.knownEnumValues = G0.mapOf(new Pair[]{t.to("style", Style.Companion.typeSet()), t.to("mobileStyle", MobileStyle.Companion.typeSet())});
        this.layout = layout.ke_item_video;
        this.contextMenulayout = layout.ke_toolbar_video_menu;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ContextMenuHandler
    public void bind(KeditorItem keditorItem0, View view0) {
        KeToolbarVideoMenuBinding keToolbarVideoMenuBinding0 = this.getMenuBinding();
        A.checkNotNull(keditorItem0, "null cannot be cast to non-null type com.kakao.keditor.plugin.itemspec.video.VideoItem");
        keToolbarVideoMenuBinding0.setVideoItem(((VideoItem)keditorItem0));
        this.getMenuBinding().setMediaMenuListener(new MediaMenuClickListener(this) {
            final KeditorItem $item;

            {
                this.$item = keditorItem0;
                VideoItemSpec.this = videoItemSpec0;
                super();
            }

            @Override  // com.kakao.keditor.plugin.itemspec.menulistener.MediaMenuClickListener
            public void onAlignmentChanged(Alignment alignment0) {
                A.checkNotNullParameter(alignment0, "alignment");
                Others alignmentType$Others0 = Others.INSTANCE;
                Alignment alignment1 = alignment0.next(alignmentType$Others0);
                if(((VideoItem)this.$item) == null) {
                    ((VideoItem)this.$item).setAlignment(alignment1);
                }
                else {
                    Style style0 = alignment1.toStyle();
                    ((VideoItem)this.$item).setStyle(style0);
                }
                VideoItemSpec.this.getMenuBinding().setVideoItem(((VideoItem)this.$item));
                RefreshPosition viewRequest$RefreshPosition0 = new RefreshPosition(VideoItemSpec.this.indexOf(this.$item));
                KeEvent.INSTANCE.postInScope(viewRequest$RefreshPosition0);
                String s = ((VideoItem)this.$item).getAlignment().toCdmValue(alignmentType$Others0);
                Keditor.clickEvent$default(Keditor.INSTANCE, "video-toolbar", s, null, 4, null);
            }

            @Override  // com.kakao.keditor.plugin.itemspec.menulistener.MediaMenuClickListener
            public void onEditImageClicked() {
            }

            @Override  // com.kakao.keditor.plugin.itemspec.menulistener.MediaMenuClickListener
            public void onEditImageGridClicked() {
            }

            @Override  // com.kakao.keditor.plugin.itemspec.menulistener.MediaMenuClickListener
            public void onLinkClicked() {
            }

            @Override  // com.kakao.keditor.plugin.itemspec.menulistener.MediaMenuClickListener
            public void onMobileStyleChangeClicked(MobileStyle mobileStyle0) {
                A.checkNotNullParameter(mobileStyle0, "mobileStyle");
                KeditorItem keditorItem0 = this.$item;
                if(keditorItem0 instanceof Styled) {
                    ((VideoItem)keditorItem0).setMobileStyle(mobileStyle0);
                }
                VideoItemSpec.this.getMenuBinding().setVideoItem(((VideoItem)this.$item));
                RefreshPosition viewRequest$RefreshPosition0 = new RefreshPosition(VideoItemSpec.this.indexOf(this.$item));
                KeEvent.INSTANCE.postInScope(viewRequest$RefreshPosition0);
                String s = mobileStyle0.name().toLowerCase(Locale.ROOT);
                A.checkNotNullExpressionValue(s, "toLowerCase(...)");
                Keditor.INSTANCE.clickEvent("video-toolbar", "mobilestyle", s);
            }

            @Override  // com.kakao.keditor.plugin.itemspec.menulistener.MediaMenuClickListener
            public void onRemoveMenuClicked() {
                RemoveItem viewRequest$RemoveItem0 = new RemoveItem(VideoItemSpec.this.indexOf(this.$item), false, 2, null);
                KeEvent.INSTANCE.postInScope(viewRequest$RemoveItem0);
                Keditor.clickEvent$default(Keditor.INSTANCE, "video-toolbar", "remove", null, 4, null);
            }
        });
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ContextMenuHandler
    public void createContextMenu(Context context0) {
        List list1;
        A.checkNotNullParameter(context0, "context");
        List list0 = null;
        W w0 = i.inflate(LayoutInflater.from(context0), this.getContextMenulayout(), null, false);
        A.checkNotNullExpressionValue(w0, "inflate(...)");
        this.setMenuBinding(((KeToolbarVideoMenuBinding)w0));
        KeToolbarVideoMenuBinding keToolbarVideoMenuBinding0 = this.getMenuBinding();
        Keditor keditor0 = Keditor.INSTANCE;
        KeditorView keditorView0 = this.findKeditorView();
        Integer integer0 = keditorView0 == null ? null : keditorView0.getEditorId();
        if(integer0 == null || KeditorStandardKt.getOr(keditor0.getLocalConfigs(), integer0, null) == null || !((Map)z.h(keditor0, integer0)).containsKey("video_style")) {
            Object object1 = keditor0.getConfig().get("video_style");
            if(!(object1 instanceof List)) {
                object1 = null;
            }
            list1 = (List)object1;
        }
        else {
            Object object0 = ((Map)z.h(keditor0, integer0)).get("video_style");
            if(!(object0 instanceof List)) {
                object0 = null;
            }
            list1 = (List)object0;
        }
        if(list1 != null) {
            list0 = list1;
        }
        keToolbarVideoMenuBinding0.setVideoStyles(list0);
        View view0 = this.getMenuBinding().getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        this.setContextMenuLayoutView(view0);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public KeditorItem createKeditorItem() {
        return this.createKeditorItem();
    }

    public VideoItem createKeditorItem() {
        return new VideoItem();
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

    public final KeToolbarVideoMenuBinding getMenuBinding() {
        KeToolbarVideoMenuBinding keToolbarVideoMenuBinding0 = this.menuBinding;
        if(keToolbarVideoMenuBinding0 != null) {
            return keToolbarVideoMenuBinding0;
        }
        A.throwUninitializedPropertyAccessException("menuBinding");
        return null;
    }

    private final int getMobileStylePadding(MobileStyle mobileStyle0) {
        return WhenMappings.$EnumSwitchMapping$0[mobileStyle0.ordinal()] == 1 ? 0 : UnitConversionKt.dp2pxRoundDown(20.0f);
    }

    @Override  // com.kakao.keditor.plugin.HasItemDecoration
    public a1 itemDecoration() {
        return MediaItemDecoration.INSTANCE;
    }

    private final void loadImage(KeItemVideoBinding keItemVideoBinding0, VideoItem videoItem0) {
        ImageLoader imageLoader0 = Keditor.INSTANCE.getImageLoader();
        if(imageLoader0 != null) {
            A.checkNotNullExpressionValue(keItemVideoBinding0.keItemVideo, "keItemVideo");
            String s = videoItem0.getThumbnail().length() <= 0 ? videoItem0.getUrl() : videoItem0.getThumbnail();
            DefaultImpls.loadImage$default(imageLoader0, keItemVideoBinding0.keItemVideo, s, "video", null, null, new a() {
                final VideoItem $item;

                {
                    this.$item = videoItem0;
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
                final VideoItem $item;

                {
                    this.$item = videoItem0;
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
            }, new a(videoItem0) {
                final VideoItem $item;
                final KeItemVideoBinding $this_loadImage;

                {
                    this.$this_loadImage = keItemVideoBinding0;
                    this.$item = videoItem0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    this.$this_loadImage.setVideoItem(this.$item);
                }
            }, true, 24, null);
        }
    }

    private final void loadingLayout(KeItemVideoBinding keItemVideoBinding0, VideoItem videoItem0) {
        int v = this.getMobileStylePadding(videoItem0.getMobileStyle());
        KeditorView keditorView0 = this.findKeditorView();
        int v1 = keditorView0 == null ? -(v * 2) : keditorView0.getMeasuredWidth();
        keItemVideoBinding0.keItemVideoLoadingLayout.getLayoutParams().height = videoItem0.getOriginWidth() <= 0 || videoItem0.getOriginHeight() <= 0 ? v1 * 3 / 4 : videoItem0.getOriginHeight() * v1 / videoItem0.getOriginWidth();
        videoItem0.setLoadingStatus(OnLoading.INSTANCE);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ItemViewHandler
    public void onItemBound(View view0, KeditorItem keditorItem0, int v, KeditorState keditorState0) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(keditorItem0, "item");
        A.checkNotNullParameter(keditorState0, "editorState");
        KeItemVideoBinding keItemVideoBinding0 = (KeItemVideoBinding)i.bind(view0);
        if(keItemVideoBinding0 != null) {
            keItemVideoBinding0.setVideoItem(((VideoItem)keditorItem0));
            keItemVideoBinding0.setHasFocus(v == keditorState0.getFocusedItemPosition());
            this.loadingLayout(keItemVideoBinding0, ((VideoItem)keditorItem0));
            this.loadImage(keItemVideoBinding0, ((VideoItem)keditorItem0));
            this.updateMobileStyle(keItemVideoBinding0, ((VideoItem)keditorItem0).getMobileStyle());
            this.updateCaption(keItemVideoBinding0, ((VideoItem)keditorItem0).getCaption());
        }
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ItemViewHandler
    public View onViewCreated(ViewGroup viewGroup0, LayoutInflater layoutInflater0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(layoutInflater0, "layoutInflater");
        KeItemVideoBinding keItemVideoBinding0 = (KeItemVideoBinding)i.inflate(layoutInflater0, this.getLayout(), viewGroup0, false);
        b b0 = new b(this, 4);
        keItemVideoBinding0.keItemVideoLayoutWrapper.setOnFocusChangeListener(b0);
        A.checkNotNullExpressionValue(keItemVideoBinding0.keItemVideoCaptionEditText, "keItemVideoCaptionEditText");
        EditTextStandardKt.applyCustomFont(keItemVideoBinding0.keItemVideoCaptionEditText);
        A.checkNotNullExpressionValue(keItemVideoBinding0.keItemVideoCaptionEditText, "keItemVideoCaptionEditText");
        com.kakao.keditor.plugin.itemspec.video.VideoItemSpec.onViewCreated..inlined.addTextChangedListener.default.1 videoItemSpec$onViewCreated$$inlined$addTextChangedListener$default$10 = new TextWatcher(this) {
            final KeItemVideoBinding $binding$inlined;

            {
                this.$binding$inlined = keItemVideoBinding0;
                VideoItemSpec.this = videoItemSpec0;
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
                    this.$binding$inlined.keItemVideoCaptionEditText.getText().delete(v, v + 1);
                }
                View view0 = this.$binding$inlined.getRoot();
                A.checkNotNullExpressionValue(view0, "getRoot(...)");
                com.kakao.keditor.plugin.itemspec.video.VideoItemSpec.onViewCreated.2.1 videoItemSpec$onViewCreated$2$10 = new com.kakao.keditor.plugin.itemspec.video.VideoItemSpec.onViewCreated.2.1(charSequence0);
                VideoItemSpec.this.ifFoundItem(view0, videoItemSpec$onViewCreated$2$10);
            }
        };
        keItemVideoBinding0.keItemVideoCaptionEditText.addTextChangedListener(videoItemSpec$onViewCreated$$inlined$addTextChangedListener$default$10);
        View view0 = keItemVideoBinding0.getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/video/VideoItem;", "it", "Lkotlin/L;", "invoke", "(Lcom/kakao/keditor/plugin/itemspec/video/VideoItem;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.keditor.plugin.itemspec.video.VideoItemSpec.onViewCreated.2.1 extends Lambda implements l {
            final CharSequence $s;

            public com.kakao.keditor.plugin.itemspec.video.VideoItemSpec.onViewCreated.2.1(CharSequence charSequence0) {
                this.$s = charSequence0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((VideoItem)object0));
                return L.INSTANCE;
            }

            public final void invoke(VideoItem videoItem0) {
                A.checkNotNullParameter(videoItem0, "it");
                videoItem0.setCaption(String.valueOf(this.$s));
            }
        }

    }

    private static final void onViewCreated$lambda$7(VideoItemSpec videoItemSpec0, View view0, boolean z) {
        A.checkNotNullParameter(videoItemSpec0, "this$0");
        if(z) {
            KeditorView keditorView0 = videoItemSpec0.findKeditorView();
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

    public final void setMenuBinding(KeToolbarVideoMenuBinding keToolbarVideoMenuBinding0) {
        A.checkNotNullParameter(keToolbarVideoMenuBinding0, "<set-?>");
        this.menuBinding = keToolbarVideoMenuBinding0;
    }

    private final void showCaptionText(KeItemVideoBinding keItemVideoBinding0) {
        boolean z;
        int v = 0;
        if(keItemVideoBinding0.getHasFocus()) {
            z = true;
        }
        else {
            Editable editable0 = keItemVideoBinding0.keItemVideoCaptionEditText.getText();
            A.checkNotNullExpressionValue(editable0, "getText(...)");
            z = editable0.length() == 0 ? false : true;
        }
        EditText editText0 = keItemVideoBinding0.keItemVideoCaptionEditText;
        if(!z) {
            v = 8;
        }
        editText0.setVisibility(v);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public Item toCdmItem(KeditorItem keditorItem0) {
        return this.toCdmItem(((VideoItem)keditorItem0));
    }

    public Item toCdmItem(VideoItem videoItem0) {
        A.checkNotNullParameter(videoItem0, "item");
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        linkedHashMap0.put("url", videoItem0.getUrl());
        linkedHashMap0.put("thumbnail", videoItem0.getThumbnail());
        linkedHashMap0.put("originWidth", videoItem0.getOriginWidth());
        linkedHashMap0.put("originHeight", videoItem0.getOriginHeight());
        linkedHashMap0.put("style", videoItem0.getValueOrBypass("style", videoItem0.getStyle().toCdm()));
        linkedHashMap0.put("mobileStyle", videoItem0.getValueOrBypass("mobileStyle", videoItem0.getMobileStyle().getStr()));
        linkedHashMap0.put("host", (videoItem0.getHost() == null ? "local" : videoItem0.getHost()));
        Integer integer0 = videoItem0.getWidth();
        if(integer0 != null) {
            linkedHashMap0.put("width", integer0.intValue());
        }
        Integer integer1 = videoItem0.getHeight();
        if(integer1 != null) {
            linkedHashMap0.put("height", integer1.intValue());
        }
        String s = videoItem0.getCaption();
        if(s != null) {
            linkedHashMap0.put("caption", s);
        }
        String s1 = videoItem0.getService();
        if(s1 != null) {
            linkedHashMap0.put("service", s1);
        }
        String s2 = videoItem0.getTitle();
        if(s2 != null) {
            linkedHashMap0.put("title", s2);
        }
        return new Item("video", linkedHashMap0, null, 4, null);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public KeditorItem toKeditorItem(Context context0, Item cDM$Item0, Map map0) {
        return this.toKeditorItem(context0, cDM$Item0, map0);
    }

    public VideoItem toKeditorItem(Context context0, Item cDM$Item0, Map map0) {
        String s1;
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(cDM$Item0, "item");
        A.checkNotNullParameter(map0, "attr");
        VideoItem videoItem0 = new VideoItem();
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
        videoItem0.setUrl(s1);
        Object object1 = ItemValidatorKt.pop(map0, "thumbnail", true);
        if(object1 != null) {
            String s2 = object1.toString();
            if(s2 != null) {
                s = s2;
            }
        }
        videoItem0.setThumbnail(s);
        Object object2 = ItemValidatorKt.pop(map0, "originWidth", true);
        String s3 = null;
        Number number0 = object2 instanceof Number ? ((Number)object2) : null;
        videoItem0.setOriginWidth((number0 == null ? 0 : number0.intValue()));
        Object object3 = ItemValidatorKt.pop(map0, "originHeight", true);
        Number number1 = object3 instanceof Number ? ((Number)object3) : null;
        videoItem0.setOriginHeight((number1 == null ? 0 : number1.intValue()));
        Object object4 = ItemValidatorKt.pop$default(map0, "width", false, 2, null);
        Number number2 = object4 instanceof Number ? ((Number)object4) : null;
        videoItem0.setWidth((number2 == null ? null : number2.intValue()));
        Object object5 = ItemValidatorKt.pop$default(map0, "height", false, 2, null);
        Number number3 = object5 instanceof Number ? ((Number)object5) : null;
        videoItem0.setHeight((number3 == null ? null : number3.intValue()));
        String s4 = this.popValueOrDefault(map0, "style", Left.INSTANCE.toCdm(), true);
        videoItem0.setStyle(Style.Companion.byName(s4));
        String s5 = MobileStyle.Origin.getStr().toLowerCase();
        A.checkNotNullExpressionValue(s5, "toLowerCase(...)");
        String s6 = this.popValueOrDefault(map0, "mobileStyle", s5, true);
        videoItem0.setMobileStyle(MobileStyle.Companion.byName(s6));
        Object object6 = ItemValidatorKt.pop$default(map0, "caption", false, 2, null);
        videoItem0.setCaption((object6 == null ? null : object6.toString()));
        Object object7 = ItemValidatorKt.pop$default(map0, "title", false, 2, null);
        videoItem0.setTitle((object7 == null ? null : object7.toString()));
        videoItem0.setLocation((new Regex("https?://").containsMatchIn(videoItem0.getUrl()) ? Location.UPLOADED : Location.LOCAL));
        videoItem0.setLoadingStatus(OnLoading.INSTANCE);
        Object object8 = ItemValidatorKt.pop(map0, "host", true);
        videoItem0.setHost$commonplugins_release((object8 == null ? null : object8.toString()));
        Object object9 = ItemValidatorKt.pop$default(map0, "service", false, 2, null);
        if(object9 != null) {
            s3 = object9.toString();
        }
        videoItem0.setService$commonplugins_release(s3);
        return videoItem0;
    }

    private final void updateCaption(KeItemVideoBinding keItemVideoBinding0, String s) {
        EditText editText0 = keItemVideoBinding0.keItemVideoCaptionEditText;
        if(s == null) {
            s = "";
        }
        editText0.setText(s);
        this.showCaptionText(keItemVideoBinding0);
    }

    private final void updateMobileStyle(KeItemVideoBinding keItemVideoBinding0, MobileStyle mobileStyle0) {
        int v = this.getMobileStylePadding(mobileStyle0);
        keItemVideoBinding0.keItemVideoLayout.setPadding(v, 0, v, 0);
    }
}

