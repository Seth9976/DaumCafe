package com.kakao.keditor.plugin.itemspec.video;

import com.google.common.base.z;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.media.MediaItem;
import com.kakao.keditor.media.VideoHost;
import com.kakao.keditor.plugin.KeditorItemType;
import com.kakao.keditor.plugin.attrs.Alignment;
import com.kakao.keditor.plugin.attrs.LoadingStatus.Ready;
import com.kakao.keditor.plugin.attrs.LoadingStatus;
import com.kakao.keditor.plugin.attrs.Style.Center;
import com.kakao.keditor.plugin.attrs.Style;
import com.kakao.keditor.plugin.attrs.item.Location;
import com.kakao.keditor.plugin.attrs.item.MobileStyle.Companion;
import com.kakao.keditor.plugin.attrs.item.MobileStyle;
import com.kakao.keditor.plugin.attrs.item.Styled.DefaultImpls;
import com.kakao.keditor.plugin.attrs.item.Styled;
import com.kakao.keditor.plugin.attrs.item.VideoUploadable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.text.Regex;

@KeditorItemType(type = "video")
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007\u00A2\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001A\u00020\u000B2\b\u0010\n\u001A\u0004\u0018\u00010\t\u00A2\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000F\u001A\u00020\u000B2\u0006\u0010\u000E\u001A\u00020\tH\u0016\u00A2\u0006\u0004\b\u000F\u0010\rJ\u000F\u0010\u0010\u001A\u00020\tH\u0016\u00A2\u0006\u0004\b\u0010\u0010\u0011R*\u0010\u0013\u001A\u00020\t2\u0006\u0010\u0012\u001A\u00020\t8\u0016@VX\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001A\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\rR$\u0010\u0018\u001A\u0004\u0018\u00010\u00178\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001A\u0004\b\u001A\u0010\u001B\"\u0004\b\u001C\u0010\u001DR$\u0010\u001E\u001A\u0004\u0018\u00010\u00178\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\u001E\u0010\u0019\u001A\u0004\b\u001F\u0010\u001B\"\u0004\b \u0010\u001DR\"\u0010!\u001A\u00020\u00178\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b!\u0010\"\u001A\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010\'\u001A\u00020\u00178\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\'\u0010\"\u001A\u0004\b(\u0010$\"\u0004\b)\u0010&R*\u0010+\u001A\u00020*2\u0006\u0010\u0012\u001A\u00020*8\u0016@VX\u0096\u000E\u00A2\u0006\u0012\n\u0004\b+\u0010,\u001A\u0004\b-\u0010.\"\u0004\b/\u00100R*\u00102\u001A\u0002012\u0006\u0010\u0012\u001A\u0002018\u0016@VX\u0096\u000E\u00A2\u0006\u0012\n\u0004\b2\u00103\u001A\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00108\u001A\u00020\t8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b8\u0010\u0014\u001A\u0004\b9\u0010\u0011\"\u0004\b:\u0010\rR.\u0010\n\u001A\u0004\u0018\u00010\t2\b\u0010;\u001A\u0004\u0018\u00010\t8\u0006@@X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\n\u0010\u0014\u001A\u0004\b<\u0010\u0011\"\u0004\b=\u0010\rR.\u0010>\u001A\u0004\u0018\u00010\t2\b\u0010;\u001A\u0004\u0018\u00010\t8\u0006@@X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b>\u0010\u0014\u001A\u0004\b?\u0010\u0011\"\u0004\b@\u0010\rR$\u0010A\u001A\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bA\u0010\u0014\u001A\u0004\bB\u0010\u0011\"\u0004\bC\u0010\rR$\u0010D\u001A\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bD\u0010\u0014\u001A\u0004\bE\u0010\u0011\"\u0004\bF\u0010\rR\"\u0010H\u001A\u00020G8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bH\u0010I\u001A\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010O\u001A\u00020N8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bO\u0010P\u001A\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u0014\u0010V\u001A\u00020\t8VX\u0096\u0004\u00A2\u0006\u0006\u001A\u0004\bU\u0010\u0011\u00A8\u0006W"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/video/VideoItem;", "Lcom/kakao/keditor/media/MediaItem;", "Lcom/kakao/keditor/plugin/attrs/item/VideoUploadable;", "Lcom/kakao/keditor/plugin/attrs/item/Styled;", "<init>", "()V", "", "isYoutubeHost", "()Z", "", "host", "Lkotlin/L;", "updateHostInfo", "(Ljava/lang/String;)V", "src", "uploadSucceed", "toString", "()Ljava/lang/String;", "value", "url", "Ljava/lang/String;", "getUrl", "setUrl", "", "width", "Ljava/lang/Integer;", "getWidth", "()Ljava/lang/Integer;", "setWidth", "(Ljava/lang/Integer;)V", "height", "getHeight", "setHeight", "originWidth", "I", "getOriginWidth", "()I", "setOriginWidth", "(I)V", "originHeight", "getOriginHeight", "setOriginHeight", "Lcom/kakao/keditor/plugin/attrs/Style;", "style", "Lcom/kakao/keditor/plugin/attrs/Style;", "getStyle", "()Lcom/kakao/keditor/plugin/attrs/Style;", "setStyle", "(Lcom/kakao/keditor/plugin/attrs/Style;)V", "Lcom/kakao/keditor/plugin/attrs/item/MobileStyle;", "mobileStyle", "Lcom/kakao/keditor/plugin/attrs/item/MobileStyle;", "getMobileStyle", "()Lcom/kakao/keditor/plugin/attrs/item/MobileStyle;", "setMobileStyle", "(Lcom/kakao/keditor/plugin/attrs/item/MobileStyle;)V", "thumbnail", "getThumbnail", "setThumbnail", "<set-?>", "getHost", "setHost$commonplugins_release", "service", "getService", "setService$commonplugins_release", "caption", "getCaption", "setCaption", "title", "getTitle", "setTitle", "Lcom/kakao/keditor/plugin/attrs/item/Location;", "location", "Lcom/kakao/keditor/plugin/attrs/item/Location;", "getLocation", "()Lcom/kakao/keditor/plugin/attrs/item/Location;", "setLocation", "(Lcom/kakao/keditor/plugin/attrs/item/Location;)V", "Lcom/kakao/keditor/plugin/attrs/LoadingStatus;", "loadingStatus", "Lcom/kakao/keditor/plugin/attrs/LoadingStatus;", "getLoadingStatus", "()Lcom/kakao/keditor/plugin/attrs/LoadingStatus;", "setLoadingStatus", "(Lcom/kakao/keditor/plugin/attrs/LoadingStatus;)V", "getPath", "path", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class VideoItem extends MediaItem implements Styled, VideoUploadable {
    private String caption;
    private Integer height;
    private String host;
    private LoadingStatus loadingStatus;
    private Location location;
    private MobileStyle mobileStyle;
    private int originHeight;
    private int originWidth;
    private String service;
    private Style style;
    private String thumbnail;
    private String title;
    private String url;
    private Integer width;

    public VideoItem() {
        super();
        this.url = "";
        this.style = Center.INSTANCE;
        Companion mobileStyle$Companion0 = MobileStyle.Companion;
        Object object0 = Keditor.INSTANCE.getConfig().get("video_style");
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
        this.thumbnail = "";
        this.location = Location.LOCAL;
        this.loadingStatus = Ready.INSTANCE;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Styled
    public Alignment getAlignment() {
        return DefaultImpls.getAlignment(this);
    }

    public final String getCaption() {
        return this.caption;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.MediaUploadable
    public Integer getHeight() {
        return this.height;
    }

    public final String getHost() {
        return this.host;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Loadable
    public LoadingStatus getLoadingStatus() {
        return this.loadingStatus;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Uploadable
    public Location getLocation() {
        return this.location;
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
        return this.getUrl();
    }

    public final String getService() {
        return this.service;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Styled
    public Style getStyle() {
        return this.style;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.VideoUploadable
    public String getThumbnail() {
        return this.thumbnail;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.VideoUploadable
    public String getUrl() {
        return this.url;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.MediaUploadable
    public Integer getWidth() {
        return this.width;
    }

    public final boolean isYoutubeHost() {
        String s = this.host;
        if(s != null) {
            String s1 = s.toLowerCase();
            A.checkNotNullExpressionValue(s1, "toLowerCase(...)");
            return A.areEqual(s1, "youtube");
        }
        return A.areEqual(null, "youtube");
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Styled
    public void setAlignment(Alignment alignment0) {
        DefaultImpls.setAlignment(this, alignment0);
    }

    public final void setCaption(String s) {
        this.caption = s;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.MediaUploadable
    public void setHeight(Integer integer0) {
        this.height = integer0;
    }

    public final void setHost$commonplugins_release(String s) {
        this.host = s;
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

    public final void setService$commonplugins_release(String s) {
        this.service = s;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Styled
    public void setStyle(Style style0) {
        A.checkNotNullParameter(style0, "value");
        this.removeBypass("style");
        this.style = style0;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.VideoUploadable
    public void setThumbnail(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.thumbnail = s;
    }

    public final void setTitle(String s) {
        this.title = s;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.VideoUploadable
    public void setUrl(String s) {
        A.checkNotNullParameter(s, "value");
        this.url = s;
        this.setLocation((new Regex("https?://").containsMatchIn(s) ? Location.UPLOADED : Location.LOCAL));
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.MediaUploadable
    public void setWidth(Integer integer0) {
        this.width = integer0;
    }

    @Override
    public String toString() {
        String s = this.service;
        String s1 = this.host;
        String s2 = this.caption;
        String s3 = this.title;
        StringBuilder stringBuilder0 = new StringBuilder("VideoItem(url=\'");
        stringBuilder0.append(this.getUrl());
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
        stringBuilder0.append(", thumbnail=\'");
        stringBuilder0.append(this.getThumbnail());
        stringBuilder0.append("\', service=");
        z.z(stringBuilder0, s, ", host=", s1, ", caption=");
        z.z(stringBuilder0, s2, ", title=", s3, ", location=");
        stringBuilder0.append(this.getLocation());
        stringBuilder0.append(", loadingStatus=");
        stringBuilder0.append(this.getLoadingStatus());
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public final void updateHostInfo(String s) {
        this.host = s;
        if(A.areEqual(s, VideoHost.KakaoTv.getHost()) && (this.service == null || this.service.length() == 0)) {
            Object object0 = Keditor.INSTANCE.getConfig().get("kakao_tv_service_name");
            String s1 = null;
            if(!(object0 instanceof String)) {
                object0 = null;
            }
            if(((String)object0) != null) {
                s1 = (String)object0;
            }
            if(s1 == null) {
                s1 = "kakao_tv";
            }
            this.service = s1;
        }
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Uploadable
    public void uploadFailed(String s) {
        com.kakao.keditor.plugin.attrs.item.VideoUploadable.DefaultImpls.uploadFailed(this, s);
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Uploadable
    public void uploadSucceed(String s) {
        A.checkNotNullParameter(s, "src");
        com.kakao.keditor.plugin.attrs.item.VideoUploadable.DefaultImpls.uploadSucceed(this, s);
        this.setUrl(s);
    }
}

