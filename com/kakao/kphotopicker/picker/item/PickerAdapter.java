package com.kakao.kphotopicker.picker.item;

import U7.l;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.z1;
import com.kakao.kphotopicker.ItemClickListener;
import com.kakao.kphotopicker.PickerViewModel;
import com.kakao.kphotopicker.R.drawable;
import com.kakao.kphotopicker.databinding.KphotopickerItemCameraPickerBinding;
import com.kakao.kphotopicker.databinding.KphotopickerItemLoadingPickerBinding;
import com.kakao.kphotopicker.databinding.KphotopickerItemPhotoPickerBinding;
import com.kakao.kphotopicker.databinding.KphotopickerItemVideoPickerBinding;
import com.kakao.kphotopicker.loader.BitmapLoader;
import com.kakao.kphotopicker.picker.Folder;
import com.kakao.kphotopicker.picker.MediaItem.Photo;
import com.kakao.kphotopicker.picker.MediaItem.Video;
import com.kakao.kphotopicker.picker.MediaItem;
import com.kakao.kphotopicker.widget.ContentDescriptionKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000F\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u00A2\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001A\u00020\t2\u0006\u0010\b\u001A\u00020\u0007H\u0002\u00A2\u0006\u0004\b\n\u0010\u000BJ\r\u0010\r\u001A\u00020\f\u00A2\u0006\u0004\b\r\u0010\u000EJ\u000F\u0010\u000F\u001A\u00020\u0007H\u0016\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u0017\u0010\u0012\u001A\u0004\u0018\u00010\u00112\u0006\u0010\b\u001A\u00020\u0007\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u001F\u0010\u0017\u001A\u00020\u00022\u0006\u0010\u0015\u001A\u00020\u00142\u0006\u0010\u0016\u001A\u00020\u0007H\u0016\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u001F\u0010\u001A\u001A\u00020\f2\u0006\u0010\u0019\u001A\u00020\u00022\u0006\u0010\b\u001A\u00020\u0007H\u0016\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u0017\u0010\u001C\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\u0007H\u0016\u00A2\u0006\u0004\b\u001C\u0010\u001DR\u0014\u0010\u0004\u001A\u00020\u00038\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0004\u0010\u001ER\u0016\u0010\u001F\u001A\u00020\u00078\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u001F\u0010 R\u0014\u0010\"\u001A\u00020!8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\"\u0010#R$\u0010%\u001A\u0004\u0018\u00010$8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b%\u0010&\u001A\u0004\b\'\u0010(\"\u0004\b)\u0010*R$\u0010+\u001A\u0004\u0018\u00010$8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b+\u0010&\u001A\u0004\b,\u0010(\"\u0004\b-\u0010*R0\u0010/\u001A\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f\u0018\u00010.8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b/\u00100\u001A\u0004\b1\u00102\"\u0004\b3\u00104R\u0014\u00105\u001A\u00020\u00078\u0002X\u0082D\u00A2\u0006\u0006\n\u0004\b5\u0010 R\u0014\u00106\u001A\u00020\u00078\u0002X\u0082D\u00A2\u0006\u0006\n\u0004\b6\u0010 R\u0014\u00107\u001A\u00020\u00078\u0002X\u0082D\u00A2\u0006\u0006\n\u0004\b7\u0010 R\u0014\u00108\u001A\u00020\u00078\u0002X\u0082D\u00A2\u0006\u0006\n\u0004\b8\u0010 R\u0014\u00109\u001A\u00020\u00078\u0002X\u0082D\u00A2\u0006\u0006\n\u0004\b9\u0010 R\u0014\u0010;\u001A\u00020\u00078BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b:\u0010\u0010R\u001A\u0010?\u001A\b\u0012\u0004\u0012\u00020\u00110<8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b=\u0010>\u00A8\u0006@"}, d2 = {"Lcom/kakao/kphotopicker/picker/item/PickerAdapter;", "Landroidx/recyclerview/widget/Q0;", "Landroidx/recyclerview/widget/z1;", "Lcom/kakao/kphotopicker/PickerViewModel;", "pickerViewModel", "<init>", "(Lcom/kakao/kphotopicker/PickerViewModel;)V", "", "position", "", "isCameraItem", "(I)Z", "Lkotlin/L;", "updateData", "()V", "getItemCount", "()I", "Lcom/kakao/kphotopicker/picker/MediaItem;", "getItem", "(I)Lcom/kakao/kphotopicker/picker/MediaItem;", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/z1;", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/z1;I)V", "getItemViewType", "(I)I", "Lcom/kakao/kphotopicker/PickerViewModel;", "loadedItemsCount", "I", "Lcom/kakao/kphotopicker/loader/BitmapLoader;", "bitmapLoader", "Lcom/kakao/kphotopicker/loader/BitmapLoader;", "Lcom/kakao/kphotopicker/ItemClickListener;", "itemClickListener", "Lcom/kakao/kphotopicker/ItemClickListener;", "getItemClickListener", "()Lcom/kakao/kphotopicker/ItemClickListener;", "setItemClickListener", "(Lcom/kakao/kphotopicker/ItemClickListener;)V", "cameraClickListener", "getCameraClickListener", "setCameraClickListener", "Lkotlin/Function1;", "onLongClickedItem", "LU7/l;", "getOnLongClickedItem", "()LU7/l;", "setOnLongClickedItem", "(LU7/l;)V", "viewTypeCamera", "viewTypePhoto", "viewTypeVideo", "viewTypeLoading", "cameraItemCount", "getCurrentFolderItemsCount", "currentFolderItemsCount", "", "getMedias", "()Ljava/util/List;", "medias", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class PickerAdapter extends Q0 {
    private final BitmapLoader bitmapLoader;
    private ItemClickListener cameraClickListener;
    private final int cameraItemCount;
    private ItemClickListener itemClickListener;
    private int loadedItemsCount;
    private l onLongClickedItem;
    private final PickerViewModel pickerViewModel;
    private final int viewTypeCamera;
    private final int viewTypeLoading;
    private final int viewTypePhoto;
    private final int viewTypeVideo;

    public PickerAdapter(PickerViewModel pickerViewModel0) {
        A.checkNotNullParameter(pickerViewModel0, "pickerViewModel");
        super();
        this.pickerViewModel = pickerViewModel0;
        this.bitmapLoader = new BitmapLoader();
        this.viewTypePhoto = 1;
        this.viewTypeVideo = 2;
        this.viewTypeLoading = 3;
        this.cameraItemCount = 1;
    }

    public final ItemClickListener getCameraClickListener() {
        return this.cameraClickListener;
    }

    private final int getCurrentFolderItemsCount() {
        Folder folder0 = (Folder)this.pickerViewModel.getCurrentFolder().getValue();
        return folder0 == null ? 0 : folder0.getBucketSize();
    }

    public final MediaItem getItem(int v) {
        return this.isCameraItem(v) || v > this.getMedias().size() ? null : ((MediaItem)this.getMedias().get(v - this.cameraItemCount));
    }

    public final ItemClickListener getItemClickListener() {
        return this.itemClickListener;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.getCurrentFolderItemsCount() + this.cameraItemCount;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemViewType(int v) {
        if(this.isCameraItem(v)) {
            return this.viewTypeCamera;
        }
        MediaItem mediaItem0 = this.getItem(v);
        if(mediaItem0 == null) {
            return this.viewTypeLoading;
        }
        if(mediaItem0 instanceof Photo) {
            return this.viewTypePhoto;
        }
        if(!(mediaItem0 instanceof Video)) {
            throw new NoWhenBranchMatchedException();
        }
        return this.viewTypeVideo;
    }

    private final List getMedias() {
        List list0 = (List)this.pickerViewModel.getMediaItemList().getValue();
        return list0 == null ? h0.emptyList() : list0;
    }

    public final l getOnLongClickedItem() {
        return this.onLongClickedItem;
    }

    private final boolean isCameraItem(int v) {
        return v == 0;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        A.checkNotNullParameter(z10, "holder");
        if(z10 instanceof PhotoItemView) {
            MediaItem mediaItem0 = this.getItem(v);
            if(mediaItem0 != null && mediaItem0 instanceof Photo) {
                Integer integer0 = this.pickerViewModel.getSelectionNo(mediaItem0);
                ((PhotoItemView)z10).bind(((Photo)mediaItem0), this.bitmapLoader, integer0, v);
                if(this.onLongClickedItem != null) {
                    Context context0 = z10.itemView.getContext();
                    A.checkNotNullExpressionValue(context0, "getContext(...)");
                    if(!ContentDescriptionKt.isAccessibilityEnabled(context0)) {
                        b b0 = new b(z10, this, v);
                        z10.itemView.setOnLongClickListener(b0);
                    }
                }
            }
        }
        else if(z10 instanceof VideoItemView) {
            MediaItem mediaItem1 = this.getItem(v);
            if(mediaItem1 != null && mediaItem1 instanceof Video) {
                Integer integer1 = this.pickerViewModel.getSelectionNo(mediaItem1);
                ((VideoItemView)z10).bind(((Video)mediaItem1), this.bitmapLoader, integer1);
            }
        }
    }

    private static final boolean onBindViewHolder$lambda$1$lambda$0(z1 z10, PickerAdapter pickerAdapter0, int v, View view0) {
        A.checkNotNullParameter(z10, "$holder");
        A.checkNotNullParameter(pickerAdapter0, "this$0");
        z10.itemView.performHapticFeedback(0);
        l l0 = pickerAdapter0.onLongClickedItem;
        A.checkNotNull(l0);
        l0.invoke(v);
        return false;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        if(v == this.viewTypeCamera) {
            KphotopickerItemCameraPickerBinding kphotopickerItemCameraPickerBinding0 = KphotopickerItemCameraPickerBinding.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
            A.checkNotNullExpressionValue(kphotopickerItemCameraPickerBinding0, "inflate(...)");
            return new CameraItemView(kphotopickerItemCameraPickerBinding0, this.cameraClickListener);
        }
        if(v == this.viewTypePhoto) {
            KphotopickerItemPhotoPickerBinding kphotopickerItemPhotoPickerBinding0 = KphotopickerItemPhotoPickerBinding.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
            A.checkNotNullExpressionValue(kphotopickerItemPhotoPickerBinding0, "inflate(...)");
            if(this.pickerViewModel.isSinglePick()) {
                kphotopickerItemPhotoPickerBinding0.indexBg.setBackgroundResource(drawable.kphotopicker_bg_thumb_check_singlepick);
                kphotopickerItemPhotoPickerBinding0.index.setVisibility(8);
            }
            return new PhotoItemView(kphotopickerItemPhotoPickerBinding0, this.itemClickListener);
        }
        if(v == this.viewTypeVideo) {
            KphotopickerItemVideoPickerBinding kphotopickerItemVideoPickerBinding0 = KphotopickerItemVideoPickerBinding.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
            A.checkNotNullExpressionValue(kphotopickerItemVideoPickerBinding0, "inflate(...)");
            if(this.pickerViewModel.isSinglePick()) {
                kphotopickerItemVideoPickerBinding0.indexBg.setBackgroundResource(drawable.kphotopicker_bg_thumb_check_singlepick);
                kphotopickerItemVideoPickerBinding0.index.setVisibility(8);
            }
            return new VideoItemView(kphotopickerItemVideoPickerBinding0, this.itemClickListener);
        }
        if(v != this.viewTypeLoading) {
            throw new Exception("invalid view type");
        }
        KphotopickerItemLoadingPickerBinding kphotopickerItemLoadingPickerBinding0 = KphotopickerItemLoadingPickerBinding.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(kphotopickerItemLoadingPickerBinding0, "inflate(...)");
        return new LoadingItemView(kphotopickerItemLoadingPickerBinding0);
    }

    public final void setCameraClickListener(ItemClickListener itemClickListener0) {
        this.cameraClickListener = itemClickListener0;
    }

    public final void setItemClickListener(ItemClickListener itemClickListener0) {
        this.itemClickListener = itemClickListener0;
    }

    public final void setOnLongClickedItem(l l0) {
        this.onLongClickedItem = l0;
    }

    public final void updateData() {
        if(this.getMedias().isEmpty()) {
            this.notifyDataSetChanged();
        }
        else {
            this.notifyItemChanged(this.loadedItemsCount, ((int)(this.getMedias().size() - this.loadedItemsCount)));
        }
        this.loadedItemsCount = this.getMedias().size();
    }
}

