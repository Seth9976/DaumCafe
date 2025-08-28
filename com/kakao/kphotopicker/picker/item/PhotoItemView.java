package com.kakao.kphotopicker.picker.item;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.z1;
import com.kakao.kphotopicker.ItemClickListener;
import com.kakao.kphotopicker.R.string;
import com.kakao.kphotopicker.databinding.KphotopickerItemPhotoPickerBinding;
import com.kakao.kphotopicker.loader.BitmapLoader;
import com.kakao.kphotopicker.picker.MediaItem.Photo;
import com.kakao.kphotopicker.util.DateTimeUtil;
import com.kakao.kphotopicker.widget.ContentDescriptionKt;
import com.kakao.kphotopicker.widget.CustomAction;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import r0.e;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001A\u00020\f2\u0006\u0010\t\u001A\u00020\b2\b\u0010\u000B\u001A\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000EJ/\u0010\u0012\u001A\u00020\f2\u0006\u0010\t\u001A\u00020\b2\u0006\u0010\u0010\u001A\u00020\u000F2\b\u0010\u000B\u001A\u0004\u0018\u00010\n2\u0006\u0010\u0011\u001A\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0019\u0010\u0005\u001A\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001A\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/kakao/kphotopicker/picker/item/PhotoItemView;", "Landroidx/recyclerview/widget/z1;", "Lcom/kakao/kphotopicker/databinding/KphotopickerItemPhotoPickerBinding;", "binding", "Lcom/kakao/kphotopicker/ItemClickListener;", "itemClickListener", "<init>", "(Lcom/kakao/kphotopicker/databinding/KphotopickerItemPhotoPickerBinding;Lcom/kakao/kphotopicker/ItemClickListener;)V", "Lcom/kakao/kphotopicker/picker/MediaItem$Photo;", "photo", "", "selectedNo", "Lkotlin/L;", "updateAccessibilityDescriptions", "(Lcom/kakao/kphotopicker/picker/MediaItem$Photo;Ljava/lang/Integer;)V", "Lcom/kakao/kphotopicker/loader/BitmapLoader;", "bitmapLoader", "position", "bind", "(Lcom/kakao/kphotopicker/picker/MediaItem$Photo;Lcom/kakao/kphotopicker/loader/BitmapLoader;Ljava/lang/Integer;I)V", "Lcom/kakao/kphotopicker/databinding/KphotopickerItemPhotoPickerBinding;", "Lcom/kakao/kphotopicker/ItemClickListener;", "getItemClickListener", "()Lcom/kakao/kphotopicker/ItemClickListener;", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class PhotoItemView extends z1 {
    private final KphotopickerItemPhotoPickerBinding binding;
    private final ItemClickListener itemClickListener;

    public PhotoItemView(KphotopickerItemPhotoPickerBinding kphotopickerItemPhotoPickerBinding0, ItemClickListener itemClickListener0) {
        A.checkNotNullParameter(kphotopickerItemPhotoPickerBinding0, "binding");
        super(kphotopickerItemPhotoPickerBinding0.getRoot());
        this.binding = kphotopickerItemPhotoPickerBinding0;
        this.itemClickListener = itemClickListener0;
    }

    public final void bind(Photo mediaItem$Photo0, BitmapLoader bitmapLoader0, Integer integer0, int v) {
        String s;
        A.checkNotNullParameter(mediaItem$Photo0, "photo");
        A.checkNotNullParameter(bitmapLoader0, "bitmapLoader");
        int v1 = 8;
        this.binding.border.setVisibility((integer0 == null ? 8 : 0));
        TextView textView0 = this.binding.index;
        if(integer0 == null) {
            s = "";
        }
        else {
            s = integer0.toString();
            if(s == null) {
                s = "";
            }
        }
        textView0.setText(s);
        this.binding.indexBg.setSelected(integer0 != null);
        View view0 = this.binding.gif;
        if(mediaItem$Photo0.isGif()) {
            v1 = 0;
        }
        view0.setVisibility(v1);
        A.checkNotNullExpressionValue(this.binding.layerIndex, "layerIndex");
        A.checkNotNullExpressionValue(this.itemView, "itemView");
        PickerAdapterKt.setWidthHeightByParent(this.binding.layerIndex, this.itemView, 0.5f);
        A.checkNotNullExpressionValue(this.binding.image, "image");
        bitmapLoader0.loadGridImage(this.binding.image, mediaItem$Photo0);
        a a0 = new a(this, v, 0);
        this.itemView.setOnClickListener(a0);
        a a1 = new a(this, v, 1);
        this.binding.layerIndex.setOnClickListener(a1);
        this.updateAccessibilityDescriptions(mediaItem$Photo0, integer0);
    }

    private static final void bind$lambda$0(PhotoItemView photoItemView0, int v, View view0) {
        A.checkNotNullParameter(photoItemView0, "this$0");
        Context context0 = photoItemView0.binding.getRoot().getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        if(ContentDescriptionKt.isAccessibilityEnabled(context0)) {
            ItemClickListener itemClickListener0 = photoItemView0.itemClickListener;
            if(itemClickListener0 != null) {
                itemClickListener0.click(photoItemView0.binding.layerIndex.getId(), v);
            }
        }
        else {
            ItemClickListener itemClickListener1 = photoItemView0.itemClickListener;
            if(itemClickListener1 != null) {
                itemClickListener1.click(view0.getId(), v);
            }
        }
    }

    private static final void bind$lambda$1(PhotoItemView photoItemView0, int v, View view0) {
        A.checkNotNullParameter(photoItemView0, "this$0");
        ItemClickListener itemClickListener0 = photoItemView0.itemClickListener;
        if(itemClickListener0 != null) {
            itemClickListener0.click(view0.getId(), v);
        }
    }

    public final ItemClickListener getItemClickListener() {
        return this.itemClickListener;
    }

    private final void updateAccessibilityDescriptions(Photo mediaItem$Photo0, Integer integer0) {
        String s = DateTimeUtil.INSTANCE.getDateTimeWithTimeStamp(mediaItem$Photo0.getDataTaken());
        boolean z = integer0 != null;
        if(z) {
            FrameLayout frameLayout0 = this.binding.getRoot();
            A.checkNotNullExpressionValue(frameLayout0, "getRoot(...)");
            ContentDescriptionKt.setContentDescriptionWith(frameLayout0, string.cd_photo_selected, new Object[]{integer0, s});
        }
        else {
            FrameLayout frameLayout1 = this.binding.getRoot();
            A.checkNotNullExpressionValue(frameLayout1, "getRoot(...)");
            ContentDescriptionKt.setContentDescriptionWith(frameLayout1, string.cd_photo_unselected, new Object[]{s});
        }
        FrameLayout frameLayout2 = this.binding.getRoot();
        A.checkNotNullExpressionValue(frameLayout2, "getRoot(...)");
        ContentDescriptionKt.applyAccessibilityInfo$default(frameLayout2, G.getOrCreateKotlinClass(Button.class), null, ((int)(z ? string.cd_unselect : string.cd_select)), h0.listOf(new CustomAction[]{new CustomAction(e.accessibility_custom_action_0, (z ? string.action_unselect : string.action_select), new U7.a() {
            {
                PhotoItemView.this = photoItemView0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                PhotoItemView.this.binding.layerIndex.callOnClick();
            }
        }), new CustomAction(e.accessibility_custom_action_1, string.action_show_large_image, new U7.a() {
            {
                PhotoItemView.this = photoItemView0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                ItemClickListener itemClickListener0 = PhotoItemView.this.getItemClickListener();
                if(itemClickListener0 != null) {
                    itemClickListener0.click(PhotoItemView.this.itemView.getId(), PhotoItemView.this.getAdapterPosition());
                }
            }
        })}), 2, null);
    }
}

