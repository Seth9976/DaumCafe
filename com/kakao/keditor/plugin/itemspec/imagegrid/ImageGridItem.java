package com.kakao.keditor.plugin.itemspec.imagegrid;

import U7.l;
import Z7.B;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import com.kakao.keditor.media.MediaItem;
import com.kakao.keditor.plugin.KeditorItemType;
import com.kakao.keditor.plugin.attrs.LoadingStatus.Succeed;
import com.kakao.keditor.plugin.attrs.LoadingStatus;
import com.kakao.keditor.plugin.attrs.item.HasExtraUploadable;
import com.kakao.keditor.plugin.attrs.item.RepresentativeImageProvider;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.widget.errorlayout.d;

@KeditorItemType(type = "imageGrid")
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B1\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0005\u0012\u000E\b\u0002\u0010\t\u001A\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000E\b\u0002\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u000B0\n\u00A2\u0006\u0004\b\r\u0010\u000EJ\u0017\u0010\u0011\u001A\u00020\u00102\u0006\u0010\u000F\u001A\u00020\u0005H\u0016\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00050\nH\u0016\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0015\u001A\u0004\u0018\u00010\u0005H\u0016\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u000F\u0010\u0017\u001A\u00020\u0010H\u0016\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001B\u001A\u00020\u001A2\u0006\u0010\u0019\u001A\u00020\u0005H\u0016\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\u0015\u0010\u001E\u001A\u00020\u001A2\u0006\u0010\u001D\u001A\u00020\u000B\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\r\u0010 \u001A\u00020\u001A\u00A2\u0006\u0004\b \u0010!J\u0015\u0010\"\u001A\u00020\u001A2\u0006\u0010\u001D\u001A\u00020\u000B\u00A2\u0006\u0004\b\"\u0010\u001FJ\r\u0010#\u001A\u00020\u001A\u00A2\u0006\u0004\b#\u0010!J\r\u0010$\u001A\u00020\u0010\u00A2\u0006\u0004\b$\u0010\u0018J\u001D\u0010\'\u001A\u00020\u000B2\u0006\u0010%\u001A\u00020\b2\u0006\u0010&\u001A\u00020\u000B\u00A2\u0006\u0004\b\'\u0010(J\u0015\u0010)\u001A\u00020\u00102\u0006\u0010%\u001A\u00020\b\u00A2\u0006\u0004\b)\u0010*J#\u0010,\u001A\u00020\u000B2\f\u0010+\u001A\b\u0012\u0004\u0012\u00020\b0\n2\u0006\u0010&\u001A\u00020\u000B\u00A2\u0006\u0004\b,\u0010-J\u001D\u00100\u001A\u00020\u001A2\u0006\u0010.\u001A\u00020\u000B2\u0006\u0010/\u001A\u00020\u000B\u00A2\u0006\u0004\b0\u00101J!\u00104\u001A\u00020\u001A2\u0012\u00103\u001A\u000E\u0012\u0004\u0012\u00020\u000B\u0012\u0004\u0012\u00020\u001A02\u00A2\u0006\u0004\b4\u00105J\u000F\u00106\u001A\u00020\u0005H\u0016\u00A2\u0006\u0004\b6\u0010\u0016J\r\u00107\u001A\u00020\u0005\u00A2\u0006\u0004\b7\u0010\u0016R\"\u0010\u0006\u001A\u00020\u00058\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\u0006\u00108\u001A\u0004\b9\u0010\u0016\"\u0004\b:\u0010\u001CR(\u0010\t\u001A\b\u0012\u0004\u0012\u00020\b0\u00078\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\t\u0010;\u001A\u0004\b<\u0010\u0014\"\u0004\b=\u0010>R(\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u000B0\n8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\f\u0010;\u001A\u0004\b?\u0010\u0014\"\u0004\b@\u0010>R.\u0010C\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020B0A8\u0014@\u0014X\u0094\u000E\u00A2\u0006\u0012\n\u0004\bC\u0010D\u001A\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010J\u001A\u00020I8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bJ\u0010K\u001A\u0004\bL\u0010M\"\u0004\bN\u0010OR\u0016\u0010P\u001A\u00020\u000B8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bP\u0010QR\u001A\u0010T\u001A\b\u0012\u0004\u0012\u00020R0\n8VX\u0096\u0004\u00A2\u0006\u0006\u001A\u0004\bS\u0010\u0014R\u0011\u0010W\u001A\u00020\u000B8F\u00A2\u0006\u0006\u001A\u0004\bU\u0010VR\u0011\u0010Y\u001A\u00020\u000B8F\u00A2\u0006\u0006\u001A\u0004\bX\u0010V\u00A8\u0006Z"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridItem;", "Lcom/kakao/keditor/media/MediaItem;", "Lcom/kakao/keditor/plugin/attrs/item/RepresentativeImageProvider;", "Ljava/io/Serializable;", "Lcom/kakao/keditor/plugin/attrs/item/HasExtraUploadable;", "", "caption", "", "Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridCellItem;", "images", "", "", "shape", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "representativeImageSrc", "", "hasImage", "(Ljava/lang/String;)Z", "getImageSrcList", "()Ljava/util/List;", "getRepresentativeImage", "()Ljava/lang/String;", "containsRepresentativeImage", "()Z", "representativeImage", "Lkotlin/L;", "setRepresentativeImage", "(Ljava/lang/String;)V", "index", "setRepresentativeImageInternal", "(I)V", "clearRepresentativeInternal", "()V", "setFocusedImage", "clearFocus", "removeImageAndFocusNext", "image", "maxImageCount", "addImageAndFocusNext", "(Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridCellItem;I)I", "updateImage", "(Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridCellItem;)Z", "imageList", "addImagesAndFocusLastAdded", "(Ljava/util/List;I)I", "fromIndex", "toIndex", "moveImageTo", "(II)V", "Lkotlin/Function1;", "block", "consumePendingClearRepresentViewIndex", "(LU7/l;)V", "toString", "toComparableJsonString", "Ljava/lang/String;", "getCaption", "setCaption", "Ljava/util/List;", "getImages", "setImages", "(Ljava/util/List;)V", "getShape", "setShape", "", "", "bypassStored", "Ljava/util/Map;", "getBypassStored", "()Ljava/util/Map;", "setBypassStored", "(Ljava/util/Map;)V", "Lcom/kakao/keditor/plugin/attrs/LoadingStatus;", "loadingStatus", "Lcom/kakao/keditor/plugin/attrs/LoadingStatus;", "getLoadingStatus", "()Lcom/kakao/keditor/plugin/attrs/LoadingStatus;", "setLoadingStatus", "(Lcom/kakao/keditor/plugin/attrs/LoadingStatus;)V", "pendingClearRepresentViewIndex", "I", "Lcom/kakao/keditor/plugin/attrs/item/Uploadable;", "getUploadables", "uploadables", "getFocusedImageIndex", "()I", "focusedImageIndex", "getRepresentativeImageIndex", "representativeImageIndex", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ImageGridItem extends MediaItem implements HasExtraUploadable, RepresentativeImageProvider, Serializable {
    private Map bypassStored;
    private String caption;
    private List images;
    private LoadingStatus loadingStatus;
    private int pendingClearRepresentViewIndex;
    private List shape;

    public ImageGridItem() {
        this(null, null, null, 7, null);
    }

    public ImageGridItem(String s, List list0, List list1) {
        A.checkNotNullParameter(s, "caption");
        A.checkNotNullParameter(list0, "images");
        A.checkNotNullParameter(list1, "shape");
        super();
        this.caption = s;
        this.images = list0;
        this.shape = list1;
        this.bypassStored = new LinkedHashMap();
        this.loadingStatus = Succeed.INSTANCE;
        this.pendingClearRepresentViewIndex = -1;
    }

    public ImageGridItem(String s, List list0, List list1, int v, s s1) {
        if((v & 1) != 0) {
            s = "";
        }
        if((v & 2) != 0) {
            list0 = new ArrayList();
        }
        if((v & 4) != 0) {
            list1 = h0.emptyList();
        }
        this(s, list0, list1);
    }

    public final int addImageAndFocusNext(ImageGridCellItem imageGridCellItem0, int v) {
        A.checkNotNullParameter(imageGridCellItem0, "image");
        int v1 = this.getFocusedImageIndex() >= 0 ? this.getFocusedImageIndex() + 1 : this.images.size();
        if(v1 >= v) {
            return v1 - v + 1;
        }
        this.images.add(v1, imageGridCellItem0);
        if(this.getFocusedImageIndex() >= 0) {
            ((ImageGridCellItem)this.images.get(this.getFocusedImageIndex())).setFocused(false);
        }
        ((ImageGridCellItem)this.images.get(v1)).setFocused(true);
        return 0;
    }

    public final int addImagesAndFocusLastAdded(List list0, int v) {
        A.checkNotNullParameter(list0, "imageList");
        int v1 = v - this.images.size();
        int v2 = this.getFocusedImageIndex() >= 0 ? this.getFocusedImageIndex() + 1 : this.images.size();
        int v3 = B.coerceAtMost(list0.size(), v1);
        this.images.addAll(v2, list0.subList(0, v3));
        if(this.getFocusedImageIndex() >= 0) {
            ((ImageGridCellItem)this.images.get(this.getFocusedImageIndex())).setFocused(false);
        }
        ((ImageGridCellItem)this.images.get(v2 + v3 - 1)).setFocused(true);
        return B.coerceAtLeast(list0.size() - v1, 0);
    }

    public final void clearFocus() {
        int v = this.getFocusedImageIndex();
        if(v >= 0) {
            ((ImageGridCellItem)this.images.get(v)).setFocused(false);
        }
    }

    public final void clearRepresentativeInternal() {
        int v = this.getRepresentativeImageIndex();
        if(v >= 0) {
            ((ImageGridCellItem)this.images.get(v)).setRepresent(false);
        }
        this.pendingClearRepresentViewIndex = v;
    }

    public final void consumePendingClearRepresentViewIndex(l l0) {
        A.checkNotNullParameter(l0, "block");
        int v = this.pendingClearRepresentViewIndex;
        if(v >= 0) {
            l0.invoke(v);
            this.pendingClearRepresentViewIndex = -1;
        }
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.RepresentativeImageProvider
    public boolean containsRepresentativeImage() {
        Iterable iterable0 = this.images;
        if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
            for(Object object0: iterable0) {
                if(((ImageGridCellItem)object0).isRepresent()) {
                    return true;
                }
                if(false) {
                    break;
                }
            }
        }
        return false;
    }

    @Override  // com.kakao.keditor.KeditorItem
    public Map getBypassStored() {
        return this.bypassStored;
    }

    public final String getCaption() {
        return this.caption;
    }

    public final int getFocusedImageIndex() {
        List list0 = this.images;
        for(Object object0: list0) {
            if(((ImageGridCellItem)object0).isFocused()) {
                return s0.indexOf(list0, object0);
            }
            if(false) {
                break;
            }
        }
        return s0.indexOf(list0, null);
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.RepresentativeImageProvider
    public List getImageSrcList() {
        Iterable iterable0 = this.images;
        List list0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            list0.add(((ImageGridCellItem)object0).getSrc());
        }
        return list0;
    }

    public final List getImages() {
        return this.images;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Loadable
    public LoadingStatus getLoadingStatus() {
        return this.loadingStatus;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.RepresentativeImageProvider
    public String getRepresentativeImage() {
        for(Object object0: this.images) {
            if(((ImageGridCellItem)object0).isRepresent()) {
                return ((ImageGridCellItem)object0) == null ? null : ((ImageGridCellItem)object0).getSrc();
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    public final int getRepresentativeImageIndex() {
        List list0 = this.images;
        for(Object object0: list0) {
            if(((ImageGridCellItem)object0).isRepresent()) {
                return s0.indexOf(list0, object0);
            }
            if(false) {
                break;
            }
        }
        return s0.indexOf(list0, null);
    }

    public final List getShape() {
        return this.shape;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.HasExtraUploadable
    public List getUploadables() {
        return this.images;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.RepresentativeImageProvider
    public boolean hasImage(String s) {
        A.checkNotNullParameter(s, "representativeImageSrc");
        Iterable iterable0 = this.images;
        if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
            for(Object object0: iterable0) {
                if(A.areEqual(((ImageGridCellItem)object0).getSrc(), s)) {
                    return true;
                }
                if(false) {
                    break;
                }
            }
        }
        return false;
    }

    public final void moveImageTo(int v, int v1) {
        if(v == v1) {
            return;
        }
        ImageGridCellItem imageGridCellItem0 = (ImageGridCellItem)this.images.get(v);
        this.images.remove(v);
        if(v1 > v) {
            --v1;
        }
        this.images.add(v1, imageGridCellItem0);
    }

    public final boolean removeImageAndFocusNext() {
        int v = this.getFocusedImageIndex();
        if(v < 0) {
            return false;
        }
        this.images.remove(v);
        if(v <= h0.getLastIndex(this.images)) {
            ((ImageGridCellItem)this.images.get(v)).setFocused(true);
            return true;
        }
        if(h0.getLastIndex(this.images) >= 0) {
            ((ImageGridCellItem)this.images.get(h0.getLastIndex(this.images))).setFocused(true);
        }
        return true;
    }

    @Override  // com.kakao.keditor.KeditorItem
    public void setBypassStored(Map map0) {
        A.checkNotNullParameter(map0, "<set-?>");
        this.bypassStored = map0;
    }

    public final void setCaption(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.caption = s;
    }

    public final void setFocusedImage(int v) {
        this.clearFocus();
        if(v >= 0 && v <= h0.getLastIndex(this.images)) {
            ((ImageGridCellItem)this.images.get(v)).setFocused(true);
        }
    }

    public final void setImages(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.images = list0;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Loadable
    public void setLoadingStatus(LoadingStatus loadingStatus0) {
        A.checkNotNullParameter(loadingStatus0, "<set-?>");
        this.loadingStatus = loadingStatus0;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.RepresentativeImageProvider
    public void setRepresentativeImage(String s) {
        Object object0 = null;
        A.checkNotNullParameter(s, "representativeImage");
        for(Object object1: this.images) {
            if(A.areEqual(((ImageGridCellItem)object1).getSrc(), s)) {
                object0 = object1;
                break;
            }
        }
        if(((ImageGridCellItem)object0) != null) {
            ((ImageGridCellItem)object0).setRepresent(true);
        }
    }

    public final void setRepresentativeImageInternal(int v) {
        this.clearRepresentativeInternal();
        if(v >= 0 && v <= h0.getLastIndex(this.images)) {
            ((ImageGridCellItem)this.images.get(v)).setRepresent(true);
        }
    }

    public final void setShape(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.shape = list0;
    }

    public final String toComparableJsonString() {
        String s = this.caption;
        String s1 = s0.joinToString$default(this.images, null, null, null, 0, null, com.kakao.keditor.plugin.itemspec.imagegrid.ImageGridItem.toComparableJsonString.1.INSTANCE, 0x1F, null);
        String s2 = s0.joinToString$default(this.shape, null, null, null, 0, null, null, 0x3F, null);
        return j0.r(a.w("{\"caption\":\"", s, "\",\"images\":", s1, "\"shape\":"), s2, "}");

        @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridCellItem;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.keditor.plugin.itemspec.imagegrid.ImageGridItem.toComparableJsonString.1 extends Lambda implements l {
            public static final com.kakao.keditor.plugin.itemspec.imagegrid.ImageGridItem.toComparableJsonString.1 INSTANCE;

            static {
                com.kakao.keditor.plugin.itemspec.imagegrid.ImageGridItem.toComparableJsonString.1.INSTANCE = new com.kakao.keditor.plugin.itemspec.imagegrid.ImageGridItem.toComparableJsonString.1();
            }

            public com.kakao.keditor.plugin.itemspec.imagegrid.ImageGridItem.toComparableJsonString.1() {
                super(1);
            }

            public final CharSequence invoke(ImageGridCellItem imageGridCellItem0) {
                A.checkNotNullParameter(imageGridCellItem0, "it");
                return imageGridCellItem0.toComparableJsonString();
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((ImageGridCellItem)object0));
            }
        }

    }

    @Override
    public String toString() {
        List list0 = this.images;
        String s = this.caption;
        List list1 = this.shape;
        StringBuilder stringBuilder0 = new StringBuilder("ImageGridItem(images=");
        stringBuilder0.append(list0);
        stringBuilder0.append(", caption=");
        stringBuilder0.append(s);
        stringBuilder0.append(", shape=");
        return d.d(stringBuilder0, list1, ")");
    }

    public final boolean updateImage(ImageGridCellItem imageGridCellItem0) {
        A.checkNotNullParameter(imageGridCellItem0, "image");
        int v = this.getFocusedImageIndex();
        if(v < 0) {
            return false;
        }
        this.images.set(v, imageGridCellItem0);
        imageGridCellItem0.setFocused(true);
        return true;
    }
}

