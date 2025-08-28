package com.kakao.keditor.plugin.itemspec.file;

import androidx.compose.ui.contentcapture.a;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.plugin.KeditorItemType;
import com.kakao.keditor.plugin.attrs.Alignment.Center;
import com.kakao.keditor.plugin.attrs.Alignment;
import com.kakao.keditor.plugin.attrs.LoadingStatus.Ready;
import com.kakao.keditor.plugin.attrs.LoadingStatus;
import com.kakao.keditor.plugin.attrs.item.Aligned;
import com.kakao.keditor.plugin.attrs.item.FileUploadable;
import com.kakao.keditor.plugin.attrs.item.Loadable.DefaultImpls;
import com.kakao.keditor.plugin.attrs.item.Loadable;
import com.kakao.keditor.plugin.attrs.item.Location;
import com.kakao.keditor.plugin.attrs.item.NoUpdateWhenAlignmentChanged;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@KeditorItemType(type = "file")
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000F\u0010\t\u001A\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001A\u00020\f2\u0006\u0010\u000B\u001A\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000ER\"\u0010\u000B\u001A\u00020\b8\u0016@\u0016X\u0096\u000E¢\u0006\u0012\n\u0004\b\u000B\u0010\u000F\u001A\u0004\b\u0010\u0010\n\"\u0004\b\u0011\u0010\u000ER\"\u0010\u0012\u001A\u00020\b8\u0016@\u0016X\u0096\u000E¢\u0006\u0012\n\u0004\b\u0012\u0010\u000F\u001A\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\u000ER\"\u0010\u0016\u001A\u00020\u00158\u0016@\u0016X\u0096\u000E¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001A\u0004\b\u0018\u0010\u0019\"\u0004\b\u001A\u0010\u001BR$\u0010\u001C\u001A\u0004\u0018\u00010\b8\u0016@\u0016X\u0096\u000E¢\u0006\u0012\n\u0004\b\u001C\u0010\u000F\u001A\u0004\b\u001D\u0010\n\"\u0004\b\u001E\u0010\u000ER*\u0010!\u001A\u00020\u001F2\u0006\u0010 \u001A\u00020\u001F8\u0016@VX\u0096\u000E¢\u0006\u0012\n\u0004\b!\u0010\"\u001A\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010(\u001A\u00020\'8\u0016@\u0016X\u0096\u000E¢\u0006\u0012\n\u0004\b(\u0010)\u001A\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010/\u001A\u00020.8\u0016@\u0016X\u0096\u000E¢\u0006\u0012\n\u0004\b/\u00100\u001A\u0004\b1\u00102\"\u0004\b3\u00104R\u0016\u00106\u001A\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b5\u0010\n¨\u00067"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/file/FileItem;", "Lcom/kakao/keditor/KeditorItem;", "Lcom/kakao/keditor/plugin/attrs/item/Aligned;", "Lcom/kakao/keditor/plugin/attrs/item/Loadable;", "Lcom/kakao/keditor/plugin/attrs/item/FileUploadable;", "Lcom/kakao/keditor/plugin/attrs/item/NoUpdateWhenAlignmentChanged;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "src", "Lkotlin/L;", "uploadSucceed", "(Ljava/lang/String;)V", "Ljava/lang/String;", "getSrc", "setSrc", "name", "getName", "setName", "", "size", "J", "getSize", "()J", "setSize", "(J)V", "mimeType", "getMimeType", "setMimeType", "Lcom/kakao/keditor/plugin/attrs/Alignment;", "value", "alignment", "Lcom/kakao/keditor/plugin/attrs/Alignment;", "getAlignment", "()Lcom/kakao/keditor/plugin/attrs/Alignment;", "setAlignment", "(Lcom/kakao/keditor/plugin/attrs/Alignment;)V", "Lcom/kakao/keditor/plugin/attrs/LoadingStatus;", "loadingStatus", "Lcom/kakao/keditor/plugin/attrs/LoadingStatus;", "getLoadingStatus", "()Lcom/kakao/keditor/plugin/attrs/LoadingStatus;", "setLoadingStatus", "(Lcom/kakao/keditor/plugin/attrs/LoadingStatus;)V", "Lcom/kakao/keditor/plugin/attrs/item/Location;", "location", "Lcom/kakao/keditor/plugin/attrs/item/Location;", "getLocation", "()Lcom/kakao/keditor/plugin/attrs/item/Location;", "setLocation", "(Lcom/kakao/keditor/plugin/attrs/item/Location;)V", "getPath", "path", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class FileItem extends KeditorItem implements Aligned, FileUploadable, Loadable, NoUpdateWhenAlignmentChanged {
    private Alignment alignment;
    private LoadingStatus loadingStatus;
    private Location location;
    private String mimeType;
    private String name;
    private long size;
    private String src;

    public FileItem() {
        super();
        this.src = "";
        this.name = "";
        this.alignment = Center.INSTANCE;
        this.loadingStatus = Ready.INSTANCE;
        this.location = Location.LOCAL;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Loadable
    public void completedLoading() {
        DefaultImpls.completedLoading(this);
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Loadable
    public void failedLoading() {
        DefaultImpls.failedLoading(this);
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Aligned
    public Alignment getAlignment() {
        return this.alignment;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Loadable
    public LoadingStatus getLoadingStatus() {
        return this.loadingStatus;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Uploadable
    public Location getLocation() {
        return this.location;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.FileUploadable
    public String getMimeType() {
        return this.mimeType;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.FileUploadable
    public String getName() {
        return this.name;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Uploadable
    public String getPath() {
        return this.getSrc();
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.FileUploadable
    public long getSize() {
        return this.size;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.FileUploadable
    public String getSrc() {
        return this.src;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Loadable
    public boolean isNowLoading() {
        return DefaultImpls.isNowLoading(this);
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Aligned
    public void setAlignment(Alignment alignment0) {
        A.checkNotNullParameter(alignment0, "value");
        this.removeBypass("align");
        this.alignment = alignment0;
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

    @Override  // com.kakao.keditor.plugin.attrs.item.FileUploadable
    public void setMimeType(String s) {
        this.mimeType = s;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.FileUploadable
    public void setName(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.name = s;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.FileUploadable
    public void setSize(long v) {
        this.size = v;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.FileUploadable
    public void setSrc(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.src = s;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Loadable
    public void startedLoading() {
        DefaultImpls.startedLoading(this);
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Loadable
    public void succeedLoading() {
        DefaultImpls.succeedLoading(this);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = a.w("FileItem(src=\'", this.getSrc(), "\', name=\'", this.getName(), "\', size=");
        stringBuilder0.append(this.getSize());
        stringBuilder0.append(", mimeType=");
        stringBuilder0.append(this.getMimeType());
        stringBuilder0.append(", align=");
        stringBuilder0.append(this.getAlignment());
        stringBuilder0.append(", loadingStatus=");
        stringBuilder0.append(this.getLoadingStatus());
        stringBuilder0.append(", location=");
        stringBuilder0.append(this.getLocation());
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Uploadable
    public void uploadFailed(String s) {
        com.kakao.keditor.plugin.attrs.item.FileUploadable.DefaultImpls.uploadFailed(this, s);
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Uploadable
    public void uploadSucceed(String s) {
        A.checkNotNullParameter(s, "src");
        com.kakao.keditor.plugin.attrs.item.FileUploadable.DefaultImpls.uploadSucceed(this, s);
        this.setSrc(s);
    }
}

