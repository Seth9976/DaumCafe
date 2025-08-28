package com.kakao.keditor.plugin.itemspec.poll;

import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.plugin.KeditorItemType;
import com.kakao.keditor.plugin.attrs.item.ImageUploadable.DefaultImpls;
import com.kakao.keditor.plugin.attrs.item.ImageUploadable;
import com.kakao.keditor.plugin.attrs.item.Location;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@KeditorItemType(type = "pollItem")
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007\u00A2\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001A\u00020\b2\u0006\u0010\u0007\u001A\u00020\u0006H\u0016\u00A2\u0006\u0004\b\t\u0010\nR.\u0010\r\u001A\u000E\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u000B8\u0014@\u0014X\u0094\u000E\u00A2\u0006\u0012\n\u0004\b\r\u0010\u000E\u001A\u0004\b\u000F\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0014\u001A\u0004\u0018\u00010\u00138\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001A\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001A\u001A\u0004\u0018\u00010\u00138\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\u001A\u0010\u0015\u001A\u0004\b\u001B\u0010\u0017\"\u0004\b\u001C\u0010\u0019R\"\u0010\u001D\u001A\u00020\u00138\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\u001D\u0010\u001E\u001A\u0004\b\u001F\u0010 \"\u0004\b!\u0010\"R\"\u0010#\u001A\u00020\u00138\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b#\u0010\u001E\u001A\u0004\b$\u0010 \"\u0004\b%\u0010\"R*\u0010\u0007\u001A\u00020\u00062\u0006\u0010&\u001A\u00020\u00068V@VX\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\u0007\u0010\'\u001A\u0004\b(\u0010)\"\u0004\b*\u0010\nR\"\u0010+\u001A\u00020\u00068\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b+\u0010\'\u001A\u0004\b,\u0010)\"\u0004\b-\u0010\nR\"\u0010.\u001A\u00020\u00068\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b.\u0010\'\u001A\u0004\b/\u0010)\"\u0004\b0\u0010\nR\"\u00101\u001A\u00020\u00068\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b1\u0010\'\u001A\u0004\b2\u0010)\"\u0004\b3\u0010\nR\"\u00105\u001A\u0002048\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b5\u00106\u001A\u0004\b7\u00108\"\u0004\b9\u0010:R\u0016\u0010<\u001A\u0004\u0018\u00010\u00068VX\u0096\u0004\u00A2\u0006\u0006\u001A\u0004\b;\u0010)\u00A8\u0006="}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/poll/PollSubItem;", "Lcom/kakao/keditor/KeditorItem;", "Ljava/io/Serializable;", "Lcom/kakao/keditor/plugin/attrs/item/ImageUploadable;", "<init>", "()V", "", "src", "Lkotlin/L;", "uploadSucceed", "(Ljava/lang/String;)V", "", "", "bypassStored", "Ljava/util/Map;", "getBypassStored", "()Ljava/util/Map;", "setBypassStored", "(Ljava/util/Map;)V", "", "width", "Ljava/lang/Integer;", "getWidth", "()Ljava/lang/Integer;", "setWidth", "(Ljava/lang/Integer;)V", "height", "getHeight", "setHeight", "originWidth", "I", "getOriginWidth", "()I", "setOriginWidth", "(I)V", "originHeight", "getOriginHeight", "setOriginHeight", "value", "Ljava/lang/String;", "getSrc", "()Ljava/lang/String;", "setSrc", "id", "getId", "setId", "title", "getTitle", "setTitle", "image", "getImage", "setImage", "Lcom/kakao/keditor/plugin/attrs/item/Location;", "location", "Lcom/kakao/keditor/plugin/attrs/item/Location;", "getLocation", "()Lcom/kakao/keditor/plugin/attrs/item/Location;", "setLocation", "(Lcom/kakao/keditor/plugin/attrs/item/Location;)V", "getPath", "path", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class PollSubItem extends KeditorItem implements ImageUploadable, Serializable {
    private Map bypassStored;
    private Integer height;
    private String id;
    private String image;
    private Location location;
    private int originHeight;
    private int originWidth;
    private String src;
    private String title;
    private Integer width;

    public PollSubItem() {
        super();
        this.bypassStored = new LinkedHashMap();
        this.src = "";
        this.id = "";
        this.title = "";
        this.image = "";
        this.location = Location.LOCAL;
    }

    @Override  // com.kakao.keditor.KeditorItem
    public Map getBypassStored() {
        return this.bypassStored;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.MediaUploadable
    public Integer getHeight() {
        return this.height;
    }

    public final String getId() {
        return this.id;
    }

    public final String getImage() {
        return this.image;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Uploadable
    public Location getLocation() {
        return this.location;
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
        return this.image;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.ImageUploadable
    public String getSrc() {
        return this.image;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.MediaUploadable
    public Integer getWidth() {
        return this.width;
    }

    @Override  // com.kakao.keditor.KeditorItem
    public void setBypassStored(Map map0) {
        A.checkNotNullParameter(map0, "<set-?>");
        this.bypassStored = map0;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.MediaUploadable
    public void setHeight(Integer integer0) {
        this.height = integer0;
    }

    public final void setId(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.id = s;
    }

    public final void setImage(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.image = s;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Uploadable
    public void setLocation(Location location0) {
        A.checkNotNullParameter(location0, "<set-?>");
        this.location = location0;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.MediaUploadable
    public void setOriginHeight(int v) {
        this.originHeight = v;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.MediaUploadable
    public void setOriginWidth(int v) {
        this.originWidth = v;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.ImageUploadable
    public void setSrc(String s) {
        A.checkNotNullParameter(s, "value");
        this.src = s;
        this.image = this.getSrc();
    }

    public final void setTitle(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.title = s;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.MediaUploadable
    public void setWidth(Integer integer0) {
        this.width = integer0;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Uploadable
    public void uploadFailed(String s) {
        DefaultImpls.uploadFailed(this, s);
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Uploadable
    public void uploadSucceed(String s) {
        A.checkNotNullParameter(s, "src");
        DefaultImpls.uploadSucceed(this, s);
        this.image = s;
    }
}

