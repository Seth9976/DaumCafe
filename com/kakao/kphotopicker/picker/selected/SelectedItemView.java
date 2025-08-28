package com.kakao.kphotopicker.picker.selected;

import Y6.a;
import android.view.View;
import android.widget.Button;
import androidx.recyclerview.widget.z1;
import com.kakao.kphotopicker.ItemClickListener;
import com.kakao.kphotopicker.R.string;
import com.kakao.kphotopicker.databinding.KphotopickerItemSelectedPickerBinding;
import com.kakao.kphotopicker.loader.BitmapLoader;
import com.kakao.kphotopicker.picker.MediaItem.Photo;
import com.kakao.kphotopicker.picker.MediaItem.Video;
import com.kakao.kphotopicker.picker.MediaItem;
import com.kakao.kphotopicker.util.DateTimeUtil;
import com.kakao.kphotopicker.widget.ContentDescriptionKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.reflect.d;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001D\u0010\r\u001A\u00020\f2\u0006\u0010\t\u001A\u00020\b2\u0006\u0010\u000B\u001A\u00020\n¢\u0006\u0004\b\r\u0010\u000EJ%\u0010\r\u001A\u00020\f2\u0006\u0010\t\u001A\u00020\b2\u0006\u0010\u000B\u001A\u00020\n2\u0006\u0010\u0010\u001A\u00020\u000F¢\u0006\u0004\b\r\u0010\u0011R\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0019\u0010\u0005\u001A\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001A\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/kakao/kphotopicker/picker/selected/SelectedItemView;", "Landroidx/recyclerview/widget/z1;", "Lcom/kakao/kphotopicker/databinding/KphotopickerItemSelectedPickerBinding;", "binding", "Lcom/kakao/kphotopicker/ItemClickListener;", "itemClickListener", "<init>", "(Lcom/kakao/kphotopicker/databinding/KphotopickerItemSelectedPickerBinding;Lcom/kakao/kphotopicker/ItemClickListener;)V", "Lcom/kakao/kphotopicker/picker/MediaItem;", "mediaItem", "Lcom/kakao/kphotopicker/loader/BitmapLoader;", "bitmapLoader", "Lkotlin/L;", "bind", "(Lcom/kakao/kphotopicker/picker/MediaItem;Lcom/kakao/kphotopicker/loader/BitmapLoader;)V", "", "position", "(Lcom/kakao/kphotopicker/picker/MediaItem;Lcom/kakao/kphotopicker/loader/BitmapLoader;I)V", "Lcom/kakao/kphotopicker/databinding/KphotopickerItemSelectedPickerBinding;", "Lcom/kakao/kphotopicker/ItemClickListener;", "getItemClickListener", "()Lcom/kakao/kphotopicker/ItemClickListener;", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class SelectedItemView extends z1 {
    private final KphotopickerItemSelectedPickerBinding binding;
    private final ItemClickListener itemClickListener;

    public SelectedItemView(KphotopickerItemSelectedPickerBinding kphotopickerItemSelectedPickerBinding0, ItemClickListener itemClickListener0) {
        A.checkNotNullParameter(kphotopickerItemSelectedPickerBinding0, "binding");
        super(kphotopickerItemSelectedPickerBinding0.getRoot());
        this.binding = kphotopickerItemSelectedPickerBinding0;
        this.itemClickListener = itemClickListener0;
    }

    public static void a(SelectedItemView selectedItemView0, View view0) {
        SelectedItemView.bind$lambda$0(selectedItemView0, view0);
    }

    public static void b(SelectedItemView selectedItemView0, View view0) {
        SelectedItemView.bind$lambda$1(selectedItemView0, view0);
    }

    public final void bind(MediaItem mediaItem0, BitmapLoader bitmapLoader0) {
        A.checkNotNullParameter(mediaItem0, "mediaItem");
        A.checkNotNullParameter(bitmapLoader0, "bitmapLoader");
        a a0 = new a(this, 0);
        this.binding.unpick.setOnClickListener(a0);
        A.checkNotNullExpressionValue(this.binding.image, "image");
        bitmapLoader0.loadGridImage(this.binding.image, mediaItem0);
    }

    public final void bind(MediaItem mediaItem0, BitmapLoader bitmapLoader0, int v) {
        int v2;
        A.checkNotNullParameter(mediaItem0, "mediaItem");
        A.checkNotNullParameter(bitmapLoader0, "bitmapLoader");
        this.bind(mediaItem0, bitmapLoader0);
        long v1 = mediaItem0.getDataTaken();
        String s = DateTimeUtil.INSTANCE.getDateTimeWithTimeStamp(v1);
        View view0 = this.binding.unpick;
        A.checkNotNullExpressionValue(view0, "unpick");
        if(mediaItem0 instanceof Photo) {
            v2 = string.cd_picker_unpick_selected_photo;
        }
        else if(mediaItem0 instanceof Video) {
            v2 = string.cd_picker_unpick_selected_video;
        }
        else {
            throw new NoWhenBranchMatchedException();
        }
        ContentDescriptionKt.setContentDescriptionWith(view0, v2, new Object[]{((int)(v + 1))});
        A.checkNotNullExpressionValue(this.binding.unpick, "unpick");
        d d0 = G.getOrCreateKotlinClass(Button.class);
        ContentDescriptionKt.applyAccessibilityInfo$default(this.binding.unpick, d0, s, null, null, 12, null);
        a a0 = new a(this, 1);
        this.binding.unpick.setOnClickListener(a0);
        A.checkNotNullExpressionValue(this.binding.image, "image");
        bitmapLoader0.loadGridImage(this.binding.image, mediaItem0);
    }

    private static final void bind$lambda$0(SelectedItemView selectedItemView0, View view0) {
        A.checkNotNullParameter(selectedItemView0, "this$0");
        ItemClickListener itemClickListener0 = selectedItemView0.itemClickListener;
        if(itemClickListener0 != null) {
            itemClickListener0.click(view0.getId(), selectedItemView0.getAdapterPosition());
        }
    }

    private static final void bind$lambda$1(SelectedItemView selectedItemView0, View view0) {
        A.checkNotNullParameter(selectedItemView0, "this$0");
        ItemClickListener itemClickListener0 = selectedItemView0.itemClickListener;
        if(itemClickListener0 != null) {
            itemClickListener0.click(view0.getId(), selectedItemView0.getAdapterPosition());
        }
    }

    public final ItemClickListener getItemClickListener() {
        return this.itemClickListener;
    }
}

