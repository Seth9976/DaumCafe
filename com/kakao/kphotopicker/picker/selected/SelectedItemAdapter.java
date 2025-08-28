package com.kakao.kphotopicker.picker.selected;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.H;
import androidx.recyclerview.widget.J;
import androidx.recyclerview.widget.O;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.z1;
import com.kakao.kphotopicker.ItemClickListener;
import com.kakao.kphotopicker.databinding.KphotopickerItemSelectedPickerBinding;
import com.kakao.kphotopicker.loader.BitmapLoader;
import com.kakao.kphotopicker.picker.MediaItem.Photo;
import com.kakao.kphotopicker.picker.MediaItem.Video;
import com.kakao.kphotopicker.picker.MediaItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001)B\u000F\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001F\u0010\u000B\u001A\u00020\u00022\u0006\u0010\b\u001A\u00020\u00072\u0006\u0010\n\u001A\u00020\tH\u0016¢\u0006\u0004\b\u000B\u0010\fJ\u000F\u0010\r\u001A\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000EJ\u001F\u0010\u0012\u001A\u00020\u00112\u0006\u0010\u000F\u001A\u00020\u00022\u0006\u0010\u0010\u001A\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001B\u0010\u0017\u001A\u00020\u00112\f\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001A\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001A\u0004\b\u001A\u0010\u001BR\u001A\u0010\u001D\u001A\b\u0012\u0004\u0012\u00020\u00150\u001C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001D\u0010\u001ER\u0014\u0010 \u001A\u00020\u001F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R$\u0010#\u001A\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b#\u0010$\u001A\u0004\b%\u0010&\"\u0004\b\'\u0010(¨\u0006*"}, d2 = {"Lcom/kakao/kphotopicker/picker/selected/SelectedItemAdapter;", "Landroidx/recyclerview/widget/Q0;", "Landroidx/recyclerview/widget/z1;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/z1;", "getItemCount", "()I", "holder", "position", "Lkotlin/L;", "onBindViewHolder", "(Landroidx/recyclerview/widget/z1;I)V", "", "Lcom/kakao/kphotopicker/picker/MediaItem;", "mediaList", "setData", "(Ljava/util/List;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "", "selectedMediaList", "Ljava/util/List;", "Lcom/kakao/kphotopicker/loader/BitmapLoader;", "bitmapLoader", "Lcom/kakao/kphotopicker/loader/BitmapLoader;", "Lcom/kakao/kphotopicker/ItemClickListener;", "itemClickListener", "Lcom/kakao/kphotopicker/ItemClickListener;", "getItemClickListener", "()Lcom/kakao/kphotopicker/ItemClickListener;", "setItemClickListener", "(Lcom/kakao/kphotopicker/ItemClickListener;)V", "SelectedMediaDiffUtil", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class SelectedItemAdapter extends Q0 {
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0005\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000F\u0010\t\u001A\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000F\u0010\u000B\u001A\u00020\bH\u0016¢\u0006\u0004\b\u000B\u0010\nJ\u001F\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\f\u001A\u00020\b2\u0006\u0010\r\u001A\u00020\bH\u0016¢\u0006\u0004\b\u000F\u0010\u0010J\u001F\u0010\u0011\u001A\u00020\u000E2\u0006\u0010\f\u001A\u00020\b2\u0006\u0010\r\u001A\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0010R\u001A\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0012R\u001A\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/kakao/kphotopicker/picker/selected/SelectedItemAdapter$SelectedMediaDiffUtil;", "Landroidx/recyclerview/widget/H;", "", "Lcom/kakao/kphotopicker/picker/MediaItem;", "oldList", "newList", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "getOldListSize", "()I", "getNewListSize", "oldItemPosition", "newItemPosition", "", "areItemsTheSame", "(II)Z", "areContentsTheSame", "Ljava/util/List;", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class SelectedMediaDiffUtil extends H {
        private final List newList;
        private final List oldList;

        public SelectedMediaDiffUtil(List list0, List list1) {
            A.checkNotNullParameter(list0, "oldList");
            A.checkNotNullParameter(list1, "newList");
            super();
            this.oldList = list0;
            this.newList = list1;
        }

        // 去混淆评级： 低(23)
        @Override  // androidx.recyclerview.widget.H
        public boolean areContentsTheSame(int v, int v1) {
            MediaItem mediaItem0 = (MediaItem)this.newList.get(v1);
            MediaItem mediaItem1 = (MediaItem)this.oldList.get(v);
            return !(mediaItem0 instanceof Photo) || !(mediaItem1 instanceof Photo) ? mediaItem0 instanceof Video && mediaItem1 instanceof Video && mediaItem0.getId() == mediaItem1.getId() && A.areEqual(((Video)mediaItem0).getUri(), ((Video)mediaItem1).getUri()) : mediaItem0.getId() == mediaItem1.getId() && A.areEqual(((Photo)mediaItem0).getUri(), ((Photo)mediaItem1).getUri()) && A.areEqual(((Photo)mediaItem0).getEditedPath(), ((Photo)mediaItem1).getEditedPath());
        }

        @Override  // androidx.recyclerview.widget.H
        public boolean areItemsTheSame(int v, int v1) {
            MediaItem mediaItem0 = (MediaItem)this.newList.get(v1);
            MediaItem mediaItem1 = (MediaItem)this.oldList.get(v);
            return mediaItem0.getId() == mediaItem1.getId();
        }

        @Override  // androidx.recyclerview.widget.H
        public int getNewListSize() {
            return this.newList.size();
        }

        @Override  // androidx.recyclerview.widget.H
        public int getOldListSize() {
            return this.oldList.size();
        }
    }

    private final BitmapLoader bitmapLoader;
    private final Context context;
    private ItemClickListener itemClickListener;
    private final List selectedMediaList;

    public SelectedItemAdapter(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super();
        this.context = context0;
        this.selectedMediaList = new ArrayList();
        this.bitmapLoader = new BitmapLoader();
    }

    public final Context getContext() {
        return this.context;
    }

    public final ItemClickListener getItemClickListener() {
        return this.itemClickListener;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.selectedMediaList.size();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        A.checkNotNullParameter(z10, "holder");
        if(z10 instanceof SelectedItemView) {
            ((SelectedItemView)z10).bind(((MediaItem)this.selectedMediaList.get(v)), this.bitmapLoader, v);
        }
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        KphotopickerItemSelectedPickerBinding kphotopickerItemSelectedPickerBinding0 = KphotopickerItemSelectedPickerBinding.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(kphotopickerItemSelectedPickerBinding0, "inflate(...)");
        return new SelectedItemView(kphotopickerItemSelectedPickerBinding0, this.itemClickListener);
    }

    public final void setData(List list0) {
        A.checkNotNullParameter(list0, "mediaList");
        J j0 = O.calculateDiff(new SelectedMediaDiffUtil(this.selectedMediaList, list0));
        A.checkNotNullExpressionValue(j0, "calculateDiff(...)");
        this.selectedMediaList.clear();
        this.selectedMediaList.addAll(list0);
        j0.dispatchUpdatesTo(this);
    }

    public final void setItemClickListener(ItemClickListener itemClickListener0) {
        this.itemClickListener = itemClickListener0;
    }
}

