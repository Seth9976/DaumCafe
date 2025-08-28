package com.kakao.kphotopicker.picker.item;

import Bb.h;
import Pa.e;
import U7.l;
import android.view.View;
import android.widget.Button;
import androidx.recyclerview.widget.z1;
import com.kakao.kphotopicker.ItemClickListener;
import com.kakao.kphotopicker.R.string;
import com.kakao.kphotopicker.databinding.KphotopickerItemCameraPickerBinding;
import com.kakao.kphotopicker.widget.ContentDescriptionKt;
import io.reactivex.subjects.c;
import io.reactivex.subjects.k;
import java.util.concurrent.TimeUnit;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.reflect.d;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bR\u001A\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000B\u0010\f¨\u0006\r"}, d2 = {"Lcom/kakao/kphotopicker/picker/item/CameraItemView;", "Landroidx/recyclerview/widget/z1;", "Lcom/kakao/kphotopicker/databinding/KphotopickerItemCameraPickerBinding;", "binding", "Lcom/kakao/kphotopicker/ItemClickListener;", "itemClickListener", "<init>", "(Lcom/kakao/kphotopicker/databinding/KphotopickerItemCameraPickerBinding;Lcom/kakao/kphotopicker/ItemClickListener;)V", "Lcom/kakao/kphotopicker/databinding/KphotopickerItemCameraPickerBinding;", "Lio/reactivex/subjects/k;", "", "itemClick", "Lio/reactivex/subjects/k;", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class CameraItemView extends z1 {
    private final KphotopickerItemCameraPickerBinding binding;
    private final k itemClick;

    public CameraItemView(KphotopickerItemCameraPickerBinding kphotopickerItemCameraPickerBinding0, ItemClickListener itemClickListener0) {
        A.checkNotNullParameter(kphotopickerItemCameraPickerBinding0, "binding");
        super(kphotopickerItemCameraPickerBinding0.getRoot());
        this.binding = kphotopickerItemCameraPickerBinding0;
        c c0 = c.create();
        A.checkNotNullExpressionValue(c0, "create(...)");
        this.itemClick = c0;
        c0.throttleFirst(1L, TimeUnit.SECONDS, y7.c.mainThread()).subscribe(new e(new l(this) {
            final ItemClickListener $itemClickListener;

            {
                this.$itemClickListener = itemClickListener0;
                CameraItemView.this = cameraItemView0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Integer)object0));
                return L.INSTANCE;
            }

            public final void invoke(Integer integer0) {
                ItemClickListener itemClickListener0 = this.$itemClickListener;
                if(itemClickListener0 != null) {
                    A.checkNotNull(integer0);
                    itemClickListener0.click(((int)integer0), CameraItemView.this.getAdapterPosition());
                }
            }
        }, 10));
        h h0 = new h(this, 18);
        this.itemView.setOnClickListener(h0);
        A.checkNotNullExpressionValue(this.itemView, "itemView");
        d d0 = G.getOrCreateKotlinClass(Button.class);
        ContentDescriptionKt.applyAccessibilityInfo$default(this.itemView, d0, null, null, null, 14, null);
        A.checkNotNullExpressionValue(this.itemView, "itemView");
        ContentDescriptionKt.setContentDescriptionWith(this.itemView, string.cd_picker_take_picture, new Object[0]);
    }

    private static final void _init_$lambda$0(l l0, Object object0) {
        A.checkNotNullParameter(l0, "$tmp0");
        l0.invoke(object0);
    }

    private static final void _init_$lambda$1(CameraItemView cameraItemView0, View view0) {
        A.checkNotNullParameter(cameraItemView0, "this$0");
        Integer integer0 = view0.getId();
        cameraItemView0.itemClick.onNext(integer0);
    }
}

