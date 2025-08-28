package com.kakao.keditor.plugin.pluginspec.image;

import com.google.common.base.z;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.media.MediaItem;
import com.kakao.keditor.plugin.KeditorItemType;
import com.kakao.keditor.plugin.attrs.Alignment;
import com.kakao.keditor.plugin.attrs.LoadingStatus.Ready;
import com.kakao.keditor.plugin.attrs.LoadingStatus;
import com.kakao.keditor.plugin.attrs.Style.Center;
import com.kakao.keditor.plugin.attrs.Style;
import com.kakao.keditor.plugin.attrs.item.ImageUploadable;
import com.kakao.keditor.plugin.attrs.item.Linkable;
import com.kakao.keditor.plugin.attrs.item.Location;
import com.kakao.keditor.plugin.attrs.item.MobileStyle.Companion;
import com.kakao.keditor.plugin.attrs.item.MobileStyle;
import com.kakao.keditor.plugin.attrs.item.RepresentativeImageProvider;
import com.kakao.keditor.plugin.attrs.item.Styled.DefaultImpls;
import com.kakao.keditor.plugin.attrs.item.Styled;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.f0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.text.Regex;
import kotlin.text.T;

@KeditorItemType(type = "image")
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001E\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0007\u00A2\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001A\u00020\b\u00A2\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001A\u00020\b2\u0006\u0010\f\u001A\u00020\u000BH\u0016\u00A2\u0006\u0004\b\r\u0010\u000EJ\u0015\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u000B0\u000FH\u0016\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001A\u0004\u0018\u00010\u000BH\u0016\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001A\u00020\u00152\u0006\u0010\u0014\u001A\u00020\u000BH\u0016\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u000F\u0010\u0018\u001A\u00020\bH\u0016\u00A2\u0006\u0004\b\u0018\u0010\nJ\u0017\u0010\u001A\u001A\u00020\u00152\u0006\u0010\u0019\u001A\u00020\u000BH\u0016\u00A2\u0006\u0004\b\u001A\u0010\u0017J\u000F\u0010\u001B\u001A\u00020\u000BH\u0016\u00A2\u0006\u0004\b\u001B\u0010\u0013R*\u0010\u0019\u001A\u00020\u000B2\u0006\u0010\u001C\u001A\u00020\u000B8\u0016@VX\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\u0019\u0010\u001D\u001A\u0004\b\u001E\u0010\u0013\"\u0004\b\u001F\u0010\u0017R$\u0010!\u001A\u0004\u0018\u00010 8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b!\u0010\"\u001A\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010\'\u001A\u0004\u0018\u00010 8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\'\u0010\"\u001A\u0004\b(\u0010$\"\u0004\b)\u0010&R\"\u0010*\u001A\u00020 8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b*\u0010+\u001A\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00100\u001A\u00020 8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b0\u0010+\u001A\u0004\b1\u0010-\"\u0004\b2\u0010/R*\u00104\u001A\u0002032\u0006\u0010\u001C\u001A\u0002038\u0016@VX\u0096\u000E\u00A2\u0006\u0012\n\u0004\b4\u00105\u001A\u0004\b6\u00107\"\u0004\b8\u00109R*\u0010;\u001A\u00020:2\u0006\u0010\u001C\u001A\u00020:8\u0016@VX\u0096\u000E\u00A2\u0006\u0012\n\u0004\b;\u0010<\u001A\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010A\u001A\u0004\u0018\u00010\u000B8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bA\u0010\u001D\u001A\u0004\bB\u0010\u0013\"\u0004\bC\u0010\u0017R$\u0010D\u001A\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bD\u0010E\u001A\u0004\bD\u0010F\"\u0004\bG\u0010HR$\u0010I\u001A\u0004\u0018\u00010\u000B8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bI\u0010\u001D\u001A\u0004\bJ\u0010\u0013\"\u0004\bK\u0010\u0017R$\u0010L\u001A\u0004\u0018\u00010\u000B8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bL\u0010\u001D\u001A\u0004\bM\u0010\u0013\"\u0004\bN\u0010\u0017R$\u0010O\u001A\u0004\u0018\u00010\u000B8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bO\u0010\u001D\u001A\u0004\bP\u0010\u0013\"\u0004\bQ\u0010\u0017R$\u0010R\u001A\u0004\u0018\u00010\u000B8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bR\u0010\u001D\u001A\u0004\bS\u0010\u0013\"\u0004\bT\u0010\u0017R\"\u0010U\u001A\u00020\b8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bU\u0010V\u001A\u0004\bU\u0010\n\"\u0004\bW\u0010XR\"\u0010Z\u001A\u00020Y8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bZ\u0010[\u001A\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010a\u001A\u00020`8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\ba\u0010b\u001A\u0004\bc\u0010d\"\u0004\be\u0010fR\u0014\u0010h\u001A\u00020\u000B8VX\u0096\u0004\u00A2\u0006\u0006\u001A\u0004\bg\u0010\u0013\u00A8\u0006i"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/image/ImageItem;", "Lcom/kakao/keditor/media/MediaItem;", "Lcom/kakao/keditor/plugin/attrs/item/ImageUploadable;", "Lcom/kakao/keditor/plugin/attrs/item/Styled;", "Lcom/kakao/keditor/plugin/attrs/item/Linkable;", "Lcom/kakao/keditor/plugin/attrs/item/RepresentativeImageProvider;", "<init>", "()V", "", "isGif", "()Z", "", "representativeImageSrc", "hasImage", "(Ljava/lang/String;)Z", "", "getImageSrcList", "()Ljava/util/List;", "getRepresentativeImage", "()Ljava/lang/String;", "representativeImage", "Lkotlin/L;", "setRepresentativeImage", "(Ljava/lang/String;)V", "containsRepresentativeImage", "src", "uploadSucceed", "toString", "value", "Ljava/lang/String;", "getSrc", "setSrc", "", "width", "Ljava/lang/Integer;", "getWidth", "()Ljava/lang/Integer;", "setWidth", "(Ljava/lang/Integer;)V", "height", "getHeight", "setHeight", "originWidth", "I", "getOriginWidth", "()I", "setOriginWidth", "(I)V", "originHeight", "getOriginHeight", "setOriginHeight", "Lcom/kakao/keditor/plugin/attrs/Style;", "style", "Lcom/kakao/keditor/plugin/attrs/Style;", "getStyle", "()Lcom/kakao/keditor/plugin/attrs/Style;", "setStyle", "(Lcom/kakao/keditor/plugin/attrs/Style;)V", "Lcom/kakao/keditor/plugin/attrs/item/MobileStyle;", "mobileStyle", "Lcom/kakao/keditor/plugin/attrs/item/MobileStyle;", "getMobileStyle", "()Lcom/kakao/keditor/plugin/attrs/item/MobileStyle;", "setMobileStyle", "(Lcom/kakao/keditor/plugin/attrs/item/MobileStyle;)V", "link", "getLink", "setLink", "isLinkNewWindow", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setLinkNewWindow", "(Ljava/lang/Boolean;)V", "title", "getTitle", "setTitle", "alt", "getAlt", "setAlt", "caption", "getCaption", "setCaption", "mimeType", "getMimeType", "setMimeType", "isRepresent", "Z", "setRepresent", "(Z)V", "Lcom/kakao/keditor/plugin/attrs/item/Location;", "location", "Lcom/kakao/keditor/plugin/attrs/item/Location;", "getLocation", "()Lcom/kakao/keditor/plugin/attrs/item/Location;", "setLocation", "(Lcom/kakao/keditor/plugin/attrs/item/Location;)V", "Lcom/kakao/keditor/plugin/attrs/LoadingStatus;", "loadingStatus", "Lcom/kakao/keditor/plugin/attrs/LoadingStatus;", "getLoadingStatus", "()Lcom/kakao/keditor/plugin/attrs/LoadingStatus;", "setLoadingStatus", "(Lcom/kakao/keditor/plugin/attrs/LoadingStatus;)V", "getPath", "path", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ImageItem extends MediaItem implements ImageUploadable, Linkable, RepresentativeImageProvider, Styled {
    private String alt;
    private String caption;
    private Integer height;
    private Boolean isLinkNewWindow;
    private boolean isRepresent;
    private String link;
    private LoadingStatus loadingStatus;
    private Location location;
    private String mimeType;
    private MobileStyle mobileStyle;
    private int originHeight;
    private int originWidth;
    private String src;
    private Style style;
    private String title;
    private Integer width;

    public ImageItem() {
        super();
        this.src = "";
        this.style = Center.INSTANCE;
        Companion mobileStyle$Companion0 = MobileStyle.Companion;
        Object object0 = Keditor.INSTANCE.getConfig().get("image_style");
        String s = null;
        if(!(object0 instanceof List)) {
            object0 = null;
        }
        List list0 = (List)object0;
        if(list0 == null) {
            list0 = null;
        }
        if(list0 != null) {
            s = (String)s0.first(list0);
        }
        this.mobileStyle = mobileStyle$Companion0.byName("width" + s);
        this.location = Location.LOCAL;
        this.loadingStatus = Ready.INSTANCE;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.RepresentativeImageProvider
    public boolean containsRepresentativeImage() {
        return this.isRepresent;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Styled
    public Alignment getAlignment() {
        return DefaultImpls.getAlignment(this);
    }

    public final String getAlt() {
        return this.alt;
    }

    public final String getCaption() {
        return this.caption;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.MediaUploadable
    public Integer getHeight() {
        return this.height;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.RepresentativeImageProvider
    public List getImageSrcList() {
        return f0.listOf(this.getSrc());
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Linkable
    public String getLink() {
        return this.link;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Loadable
    public LoadingStatus getLoadingStatus() {
        return this.loadingStatus;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Uploadable
    public Location getLocation() {
        return this.location;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Styled
    public MobileStyle getMobileStyle() {
        return this.mobileStyle;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.MediaUploadable
    public int getOriginHeight() {
        return this.originHeight;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.MediaUploadable
    public int getOriginWidth() {
        return this.originWidth;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Uploadable
    public String getPath() {
        return this.getSrc();
    }

    // 去混淆评级： 低(20)
    @Override  // com.kakao.keditor.plugin.attrs.item.RepresentativeImageProvider
    public String getRepresentativeImage() {
        return this.isRepresent ? this.getSrc() : null;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.ImageUploadable
    public String getSrc() {
        return this.src;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Styled
    public Style getStyle() {
        return this.style;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.MediaUploadable
    public Integer getWidth() {
        return this.width;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.RepresentativeImageProvider
    public boolean hasImage(String s) {
        A.checkNotNullParameter(s, "representativeImageSrc");
        return A.areEqual(this.getSrc(), s);
    }

    public final boolean isGif() {
        return this.mimeType == null ? false : T.contains(this.mimeType, "image/gif", true);
    }

    public final Boolean isLinkNewWindow() {
        return this.isLinkNewWindow;
    }

    public final boolean isRepresent() {
        return this.isRepresent;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Styled
    public void setAlignment(Alignment alignment0) {
        DefaultImpls.setAlignment(this, alignment0);
    }

    public final void setAlt(String s) {
        this.alt = s;
    }

    public final void setCaption(String s) {
        this.caption = s;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.MediaUploadable
    public void setHeight(Integer integer0) {
        this.height = integer0;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Linkable
    public void setLink(String s) {
        this.link = s;
    }

    public final void setLinkNewWindow(Boolean boolean0) {
        this.isLinkNewWindow = boolean0;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Loadable
    public void setLoadingStatus(LoadingStatus loadingStatus0) {
        A.checkNotNullParameter(loadingStatus0, "<set-?>");
        this.loadingStatus = loadingStatus0;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Uploadable
    public void setLocation(Location location0) {
        A.checkNotNullParameter(location0, "<set-?>");
        this.location = location0;
    }

    public final void setMimeType(String s) {
        this.mimeType = s;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Styled
    public void setMobileStyle(MobileStyle mobileStyle0) {
        A.checkNotNullParameter(mobileStyle0, "value");
        this.removeBypass("mobileStyle");
        this.mobileStyle = mobileStyle0;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.MediaUploadable
    public void setOriginHeight(int v) {
        this.originHeight = v;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.MediaUploadable
    public void setOriginWidth(int v) {
        this.originWidth = v;
    }

    public final void setRepresent(boolean z) {
        this.isRepresent = z;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.RepresentativeImageProvider
    public void setRepresentativeImage(String s) {
        A.checkNotNullParameter(s, "representativeImage");
        if(this.hasImage(s)) {
            this.isRepresent = true;
        }
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.ImageUploadable
    public void setSrc(String s) {
        A.checkNotNullParameter(s, "value");
        this.src = s;
        this.setLocation((new Regex("https?://").containsMatchIn(s) ? Location.UPLOADED : Location.LOCAL));
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Styled
    public void setStyle(Style style0) {
        A.checkNotNullParameter(style0, "value");
        this.removeBypass("style");
        this.style = style0;
    }

    public final void setTitle(String s) {
        this.title = s;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.MediaUploadable
    public void setWidth(Integer integer0) {
        this.width = integer0;
    }

    @Override
    public String toString() {
        Boolean boolean0 = this.isLinkNewWindow;
        String s = this.title;
        String s1 = this.alt;
        String s2 = this.caption;
        String s3 = this.mimeType;
        boolean z = this.isRepresent;
        StringBuilder stringBuilder0 = new StringBuilder("ImageItem(src=\'");
        stringBuilder0.append(this.getSrc());
        stringBuilder0.append("\', width=");
        stringBuilder0.append(this.getWidth());
        stringBuilder0.append(", height=");
        stringBuilder0.append(this.getHeight());
        stringBuilder0.append(", originWidth=");
        stringBuilder0.append(this.getOriginWidth());
        stringBuilder0.append(", originHeight=");
        stringBuilder0.append(this.getOriginHeight());
        stringBuilder0.append(", style=");
        stringBuilder0.append(this.getStyle());
        stringBuilder0.append(", mobileStyle=");
        stringBuilder0.append(this.getMobileStyle());
        stringBuilder0.append(", link=");
        stringBuilder0.append(this.getLink());
        stringBuilder0.append(", isLinkNewWindow=");
        stringBuilder0.append(boolean0);
        stringBuilder0.append(", title=");
        stringBuilder0.append(s);
        stringBuilder0.append(", alt=");
        z.z(stringBuilder0, s1, ", caption=", s2, ", mimeType=");
        stringBuilder0.append(s3);
        stringBuilder0.append(", isRepresent=");
        stringBuilder0.append(z);
        stringBuilder0.append(", location=");
        stringBuilder0.append(this.getLocation());
        stringBuilder0.append(", loadingStatus=");
        stringBuilder0.append(this.getLoadingStatus());
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Uploadable
    public void uploadFailed(String s) {
        com.kakao.keditor.plugin.attrs.item.ImageUploadable.DefaultImpls.uploadFailed(this, s);
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Uploadable
    public void uploadSucceed(String s) {
        A.checkNotNullParameter(s, "src");
        com.kakao.keditor.plugin.attrs.item.ImageUploadable.DefaultImpls.uploadSucceed(this, s);
        this.setSrc(s);
    }
}

