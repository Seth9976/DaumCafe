package com.kakao.kphotopicker.picker.folder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.z1;
import com.kakao.kphotopicker.ItemClickListener;
import com.kakao.kphotopicker.PickerViewModel;
import com.kakao.kphotopicker.databinding.KphotopickerItemFolderPickerBinding;
import com.kakao.kphotopicker.loader.BitmapLoader;
import com.kakao.kphotopicker.picker.Folder;
import com.kakao.kphotopicker.widget.ContentDescriptionKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.reflect.d;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000F\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001F\u0010\u000B\u001A\u00020\u00022\u0006\u0010\b\u001A\u00020\u00072\u0006\u0010\n\u001A\u00020\tH\u0016¢\u0006\u0004\b\u000B\u0010\fJ\u000F\u0010\r\u001A\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000EJ\u001F\u0010\u0012\u001A\u00020\u00112\u0006\u0010\u000F\u001A\u00020\u00022\u0006\u0010\u0010\u001A\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001A\u00020\u00142\u0006\u0010\u0010\u001A\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001A\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0017R$\u0010\u0019\u001A\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\u0019\u0010\u001A\u001A\u0004\b\u001B\u0010\u001C\"\u0004\b\u001D\u0010\u001ER\u0014\u0010 \u001A\u00020\u001F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001A\u0010%\u001A\b\u0012\u0004\u0012\u00020\u00140\"8BX\u0082\u0004¢\u0006\u0006\u001A\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/kakao/kphotopicker/picker/folder/FolderAdapter;", "Landroidx/recyclerview/widget/Q0;", "Landroidx/recyclerview/widget/z1;", "Lcom/kakao/kphotopicker/PickerViewModel;", "pickerViewModel", "<init>", "(Lcom/kakao/kphotopicker/PickerViewModel;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/z1;", "getItemCount", "()I", "holder", "position", "Lkotlin/L;", "onBindViewHolder", "(Landroidx/recyclerview/widget/z1;I)V", "Lcom/kakao/kphotopicker/picker/Folder;", "getFolder", "(I)Lcom/kakao/kphotopicker/picker/Folder;", "Lcom/kakao/kphotopicker/PickerViewModel;", "Lcom/kakao/kphotopicker/ItemClickListener;", "itemClickListener", "Lcom/kakao/kphotopicker/ItemClickListener;", "getItemClickListener", "()Lcom/kakao/kphotopicker/ItemClickListener;", "setItemClickListener", "(Lcom/kakao/kphotopicker/ItemClickListener;)V", "Lcom/kakao/kphotopicker/loader/BitmapLoader;", "bitmapLoader", "Lcom/kakao/kphotopicker/loader/BitmapLoader;", "", "getFolderList", "()Ljava/util/List;", "folderList", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class FolderAdapter extends Q0 {
    private final BitmapLoader bitmapLoader;
    private ItemClickListener itemClickListener;
    private final PickerViewModel pickerViewModel;

    public FolderAdapter(PickerViewModel pickerViewModel0) {
        A.checkNotNullParameter(pickerViewModel0, "pickerViewModel");
        super();
        this.pickerViewModel = pickerViewModel0;
        this.bitmapLoader = new BitmapLoader();
    }

    public final Folder getFolder(int v) {
        return (Folder)this.getFolderList().get(v);
    }

    private final List getFolderList() {
        List list0 = (List)this.pickerViewModel.getFolderItemList().getValue();
        return list0 == null ? h0.emptyList() : list0;
    }

    public final ItemClickListener getItemClickListener() {
        return this.itemClickListener;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.getFolderList().size();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        A.checkNotNullParameter(z10, "holder");
        if(z10 instanceof FolderItemView) {
            ((FolderItemView)z10).bind(((Folder)this.getFolderList().get(v)), this.bitmapLoader);
        }
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        KphotopickerItemFolderPickerBinding kphotopickerItemFolderPickerBinding0 = KphotopickerItemFolderPickerBinding.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(kphotopickerItemFolderPickerBinding0, "inflate(...)");
        z1 z10 = new FolderItemView(kphotopickerItemFolderPickerBinding0, this.itemClickListener);
        A.checkNotNullExpressionValue(z10.itemView, "itemView");
        d d0 = G.getOrCreateKotlinClass(Button.class);
        ContentDescriptionKt.applyAccessibilityInfo$default(z10.itemView, d0, null, null, null, 14, null);
        return z10;
    }

    public final void setItemClickListener(ItemClickListener itemClickListener0) {
        this.itemClickListener = itemClickListener0;
    }
}

