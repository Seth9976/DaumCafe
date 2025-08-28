package com.kakao.kphotopicker.picker.folder;

import A9.a;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.z1;
import com.kakao.kphotopicker.ItemClickListener;
import com.kakao.kphotopicker.R.string;
import com.kakao.kphotopicker.databinding.KphotopickerItemFolderPickerBinding;
import com.kakao.kphotopicker.loader.BitmapLoader;
import com.kakao.kphotopicker.picker.Folder;
import com.kakao.kphotopicker.picker.item.PhotoGalleryImageView;
import com.kakao.kphotopicker.widget.ContentDescriptionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001D\u0010\r\u001A\u00020\f2\u0006\u0010\t\u001A\u00020\b2\u0006\u0010\u000B\u001A\u00020\n¢\u0006\u0004\b\r\u0010\u000ER\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000F¨\u0006\u0010"}, d2 = {"Lcom/kakao/kphotopicker/picker/folder/FolderItemView;", "Landroidx/recyclerview/widget/z1;", "Lcom/kakao/kphotopicker/databinding/KphotopickerItemFolderPickerBinding;", "binding", "Lcom/kakao/kphotopicker/ItemClickListener;", "itemClickListener", "<init>", "(Lcom/kakao/kphotopicker/databinding/KphotopickerItemFolderPickerBinding;Lcom/kakao/kphotopicker/ItemClickListener;)V", "Lcom/kakao/kphotopicker/picker/Folder;", "folder", "Lcom/kakao/kphotopicker/loader/BitmapLoader;", "bitmapLoader", "Lkotlin/L;", "bind", "(Lcom/kakao/kphotopicker/picker/Folder;Lcom/kakao/kphotopicker/loader/BitmapLoader;)V", "Lcom/kakao/kphotopicker/databinding/KphotopickerItemFolderPickerBinding;", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class FolderItemView extends z1 {
    private final KphotopickerItemFolderPickerBinding binding;

    public FolderItemView(KphotopickerItemFolderPickerBinding kphotopickerItemFolderPickerBinding0, ItemClickListener itemClickListener0) {
        A.checkNotNullParameter(kphotopickerItemFolderPickerBinding0, "binding");
        super(kphotopickerItemFolderPickerBinding0.getRoot());
        this.binding = kphotopickerItemFolderPickerBinding0;
        a a0 = new a(12, itemClickListener0, this);
        this.itemView.setOnClickListener(a0);
    }

    private static final void _init_$lambda$0(ItemClickListener itemClickListener0, FolderItemView folderItemView0, View view0) {
        A.checkNotNullParameter(folderItemView0, "this$0");
        if(itemClickListener0 != null) {
            itemClickListener0.click(view0.getId(), folderItemView0.getAdapterPosition());
        }
    }

    public final void bind(Folder folder0, BitmapLoader bitmapLoader0) {
        A.checkNotNullParameter(folder0, "folder");
        A.checkNotNullParameter(bitmapLoader0, "bitmapLoader");
        PhotoGalleryImageView photoGalleryImageView0 = this.binding.image;
        A.checkNotNullExpressionValue(photoGalleryImageView0, "image");
        String s = folder0.getThumbnailUrl();
        if(s == null) {
            s = "";
        }
        Long long0 = folder0.getDateModified();
        bitmapLoader0.loadImage(photoGalleryImageView0, s, (long0 == null ? 0L : ((long)long0)));
        String s1 = folder0.isAllItemsFolder() ? this.itemView.getResources().getString(string.picker_all_view) : folder0.getBucketName();
        A.checkNotNull(s1);
        this.binding.folderName.setText(s1);
        this.binding.count.setText(String.valueOf(folder0.getBucketSize()));
        LinearLayout linearLayout0 = this.binding.getRoot();
        A.checkNotNullExpressionValue(linearLayout0, "getRoot(...)");
        ContentDescriptionKt.setContentDescriptionWith(linearLayout0, string.picker_folder_info, new Object[]{s1, folder0.getBucketSize()});
    }
}

