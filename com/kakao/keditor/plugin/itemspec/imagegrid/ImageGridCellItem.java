package com.kakao.keditor.plugin.itemspec.imagegrid;

import androidx.compose.ui.contentcapture.a;
import com.kakao.keditor.plugin.attrs.LoadingStatus.Ready;
import com.kakao.keditor.plugin.attrs.LoadingStatus;
import com.kakao.keditor.plugin.attrs.item.ImageUploadable;
import com.kakao.keditor.plugin.attrs.item.Loadable.DefaultImpls;
import com.kakao.keditor.plugin.attrs.item.Loadable;
import com.kakao.keditor.plugin.attrs.item.Location;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.t;
import kotlin.text.Regex;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003Bg\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0006\u0012\b\b\u0002\u0010\b\u001A\u00020\u0006\u0012\b\b\u0002\u0010\n\u001A\u00020\t\u0012\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u000F\u001A\u00020\u000E\u0012\b\b\u0002\u0010\u0010\u001A\u00020\u000E\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001A\u00020\u00132\u0006\u0010\u0005\u001A\u00020\u0004H\u0016\u00A2\u0006\u0004\b\u0014\u0010\u0015J\u000F\u0010\u0016\u001A\u00020\u0004H\u0016\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u001B\u0010\u001A\u001A\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\b\u0001\u0012\u00020\u00190\u0018\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\r\u0010\u001C\u001A\u00020\u0004\u00A2\u0006\u0004\b\u001C\u0010\u0017R\"\u0010\u0005\u001A\u00020\u00048\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\u0005\u0010\u001D\u001A\u0004\b\u001E\u0010\u0017\"\u0004\b\u001F\u0010\u0015R\"\u0010\u0007\u001A\u00020\u00068\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\u0007\u0010 \u001A\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010\b\u001A\u00020\u00068\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\b\u0010 \u001A\u0004\b%\u0010\"\"\u0004\b&\u0010$R\"\u0010\n\u001A\u00020\t8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\n\u0010\'\u001A\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010\u000B\u001A\u0004\u0018\u00010\u00068\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\u000B\u0010,\u001A\u0004\b-\u0010.\"\u0004\b/\u00100R$\u0010\f\u001A\u0004\u0018\u00010\u00068\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\f\u0010,\u001A\u0004\b1\u0010.\"\u0004\b2\u00100R$\u0010\r\u001A\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\r\u0010\u001D\u001A\u0004\b3\u0010\u0017\"\u0004\b4\u0010\u0015R\"\u0010\u000F\u001A\u00020\u000E8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\u000F\u00105\u001A\u0004\b\u000F\u00106\"\u0004\b7\u00108R\"\u0010\u0010\u001A\u00020\u000E8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\u0010\u00105\u001A\u0004\b\u0010\u00106\"\u0004\b9\u00108R.\u0010:\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00190\u00188\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b:\u0010;\u001A\u0004\b<\u0010\u001B\"\u0004\b=\u0010>R\"\u0010@\u001A\u00020?8V@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b@\u0010A\u001A\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010G\u001A\u00020F8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bG\u0010H\u001A\u0004\bI\u0010J\"\u0004\bK\u0010LR\u0014\u0010N\u001A\u00020\u00048VX\u0096\u0004\u00A2\u0006\u0006\u001A\u0004\bM\u0010\u0017\u00A8\u0006O"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridCellItem;", "Lcom/kakao/keditor/plugin/attrs/item/Loadable;", "Lcom/kakao/keditor/plugin/attrs/item/ImageUploadable;", "Ljava/io/Serializable;", "", "src", "", "originWidth", "originHeight", "", "widthPercent", "width", "height", "alt", "", "isRepresent", "isFocused", "<init>", "(Ljava/lang/String;IIDLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;ZZ)V", "Lkotlin/L;", "uploadSucceed", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "", "toMap", "()Ljava/util/Map;", "toComparableJsonString", "Ljava/lang/String;", "getSrc", "setSrc", "I", "getOriginWidth", "()I", "setOriginWidth", "(I)V", "getOriginHeight", "setOriginHeight", "D", "getWidthPercent", "()D", "setWidthPercent", "(D)V", "Ljava/lang/Integer;", "getWidth", "()Ljava/lang/Integer;", "setWidth", "(Ljava/lang/Integer;)V", "getHeight", "setHeight", "getAlt", "setAlt", "Z", "()Z", "setRepresent", "(Z)V", "setFocused", "bypassStored", "Ljava/util/Map;", "getBypassStored", "setBypassStored", "(Ljava/util/Map;)V", "Lcom/kakao/keditor/plugin/attrs/item/Location;", "location", "Lcom/kakao/keditor/plugin/attrs/item/Location;", "getLocation", "()Lcom/kakao/keditor/plugin/attrs/item/Location;", "setLocation", "(Lcom/kakao/keditor/plugin/attrs/item/Location;)V", "Lcom/kakao/keditor/plugin/attrs/LoadingStatus;", "loadingStatus", "Lcom/kakao/keditor/plugin/attrs/LoadingStatus;", "getLoadingStatus", "()Lcom/kakao/keditor/plugin/attrs/LoadingStatus;", "setLoadingStatus", "(Lcom/kakao/keditor/plugin/attrs/LoadingStatus;)V", "getPath", "path", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ImageGridCellItem implements ImageUploadable, Loadable, Serializable {
    private String alt;
    private Map bypassStored;
    private Integer height;
    private boolean isFocused;
    private boolean isRepresent;
    private LoadingStatus loadingStatus;
    private Location location;
    private int originHeight;
    private int originWidth;
    private String src;
    private Integer width;
    private double widthPercent;

    public ImageGridCellItem() {
        this(null, 0, 0, 0.0, null, null, null, false, false, 0x1FF, null);
    }

    public ImageGridCellItem(String s, int v, int v1, double f, Integer integer0, Integer integer1, String s1, boolean z, boolean z1) {
        A.checkNotNullParameter(s, "src");
        super();
        this.src = s;
        this.originWidth = v;
        this.originHeight = v1;
        this.widthPercent = f;
        this.width = integer0;
        this.height = integer1;
        this.alt = s1;
        this.isRepresent = z;
        this.isFocused = z1;
        this.bypassStored = new LinkedHashMap();
        this.location = Location.LOCAL;
        this.loadingStatus = Ready.INSTANCE;
    }

    public ImageGridCellItem(String s, int v, int v1, double f, Integer integer0, Integer integer1, String s1, boolean z, boolean z1, int v2, s s2) {
        this(((v2 & 1) == 0 ? s : ""), ((v2 & 2) == 0 ? v : 0), ((v2 & 4) == 0 ? v1 : 0), ((v2 & 8) == 0 ? f : 0.0), ((v2 & 16) == 0 ? integer0 : null), ((v2 & 0x20) == 0 ? integer1 : null), ((v2 & 0x40) == 0 ? s1 : null), ((v2 & 0x80) == 0 ? z : false), ((v2 & 0x100) == 0 ? z1 : false));
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Loadable
    public void completedLoading() {
        DefaultImpls.completedLoading(this);
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Loadable
    public void failedLoading() {
        DefaultImpls.failedLoading(this);
    }

    public final String getAlt() {
        return this.alt;
    }

    public final Map getBypassStored() {
        return this.bypassStored;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.MediaUploadable
    public Integer getHeight() {
        return this.height;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Loadable
    public LoadingStatus getLoadingStatus() {
        return this.loadingStatus;
    }

    // 去混淆评级： 低(20)
    @Override  // com.kakao.keditor.plugin.attrs.item.Uploadable
    public Location getLocation() {
        return new Regex("https?://").containsMatchIn(this.getSrc()) ? Location.UPLOADED : Location.LOCAL;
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

    @Override  // com.kakao.keditor.plugin.attrs.item.ImageUploadable
    public String getSrc() {
        return this.src;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.MediaUploadable
    public Integer getWidth() {
        return this.width;
    }

    public final double getWidthPercent() {
        return this.widthPercent;
    }

    public final boolean isFocused() {
        return this.isFocused;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Loadable
    public boolean isNowLoading() {
        return DefaultImpls.isNowLoading(this);
    }

    public final boolean isRepresent() {
        return this.isRepresent;
    }

    public final void setAlt(String s) {
        this.alt = s;
    }

    public final void setBypassStored(Map map0) {
        A.checkNotNullParameter(map0, "<set-?>");
        this.bypassStored = map0;
    }

    public final void setFocused(boolean z) {
        this.isFocused = z;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.MediaUploadable
    public void setHeight(Integer integer0) {
        this.height = integer0;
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

    @Override  // com.kakao.keditor.plugin.attrs.item.ImageUploadable
    public void setSrc(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.src = s;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.MediaUploadable
    public void setWidth(Integer integer0) {
        this.width = integer0;
    }

    public final void setWidthPercent(double f) {
        this.widthPercent = f;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Loadable
    public void startedLoading() {
        DefaultImpls.startedLoading(this);
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Loadable
    public void succeedLoading() {
        DefaultImpls.succeedLoading(this);
    }

    public final String toComparableJsonString() {
        return "{\n\"src\":\"" + this.getSrc() + "\",\"width\":" + this.getWidth() + ",\"height\":" + this.getHeight() + ",\"originWidth\":" + this.getOriginWidth() + ",\"originHeight\":" + this.getOriginHeight() + ",\"widthPercent\":" + this.widthPercent + ",\"alt\":" + this.alt + ",\"isRepresent\":" + this.isRepresent + ",\"isFocused\":" + this.isFocused + ",\"location\":\"" + this.getLocation() + "\",\"loadingStatus\":\"" + this.getLoadingStatus() + "\"\n}";
    }

    public final Map toMap() {
        Map map0 = G0.mutableMapOf(new Pair[]{t.to("src", this.getSrc()), t.to("originWidth", this.getOriginWidth()), t.to("originHeight", this.getOriginHeight()), t.to("widthPercent", this.widthPercent)});
        String s = this.alt;
        if(s != null) {
            map0.put("alt", s);
        }
        return map0;
    }

    @Override
    public String toString() {
        boolean z = this.isRepresent;
        double f = this.widthPercent;
        String s = this.alt;
        StringBuilder stringBuilder0 = a.v("ImageGridCellItem(src=\'", this.getOriginWidth(), this.getSrc(), "\', originWidth=", ", originHeight=");
        stringBuilder0.append(this.getOriginHeight());
        stringBuilder0.append(", isRepresent=");
        stringBuilder0.append(z);
        stringBuilder0.append(", widthPercent=");
        stringBuilder0.append(f);
        stringBuilder0.append(", alt=");
        stringBuilder0.append(s);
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

