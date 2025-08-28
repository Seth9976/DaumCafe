package com.kakao.kphotopicker.picker.item;

import U7.a;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.z1;
import com.kakao.kphotopicker.ItemClickListener;
import com.kakao.kphotopicker.R.string;
import com.kakao.kphotopicker.databinding.KphotopickerItemVideoPickerBinding;
import com.kakao.kphotopicker.loader.BitmapLoader;
import com.kakao.kphotopicker.picker.MediaItem.Video;
import com.kakao.kphotopicker.util.DateTimeUtil;
import com.kakao.kphotopicker.widget.ContentDescriptionKt;
import com.kakao.kphotopicker.widget.CustomAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import r0.e;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J;\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\t\u001A\u00020\b2\b\u0010\u000B\u001A\u0004\u0018\u00010\n2\u0018\u0010\r\u001A\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\fH\u0002¢\u0006\u0004\b\u000F\u0010\u0010J\'\u0010\u0013\u001A\u00020\u000E2\u0006\u0010\t\u001A\u00020\b2\u0006\u0010\u0012\u001A\u00020\u00112\b\u0010\u000B\u001A\u0004\u0018\u00010\n¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0016\u0010\u0005\u001A\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/kakao/kphotopicker/picker/item/VideoItemView;", "Landroidx/recyclerview/widget/z1;", "Lcom/kakao/kphotopicker/databinding/KphotopickerItemVideoPickerBinding;", "binding", "Lcom/kakao/kphotopicker/ItemClickListener;", "itemClickListener", "<init>", "(Lcom/kakao/kphotopicker/databinding/KphotopickerItemVideoPickerBinding;Lcom/kakao/kphotopicker/ItemClickListener;)V", "Lcom/kakao/kphotopicker/picker/MediaItem$Video;", "video", "", "selectedNo", "Lkotlin/Triple;", "duration", "Lkotlin/L;", "updateAccessibilityDescriptions", "(Lcom/kakao/kphotopicker/picker/MediaItem$Video;Ljava/lang/Integer;Lkotlin/Triple;)V", "Lcom/kakao/kphotopicker/loader/BitmapLoader;", "bitmapLoader", "bind", "(Lcom/kakao/kphotopicker/picker/MediaItem$Video;Lcom/kakao/kphotopicker/loader/BitmapLoader;Ljava/lang/Integer;)V", "Lcom/kakao/kphotopicker/databinding/KphotopickerItemVideoPickerBinding;", "Lcom/kakao/kphotopicker/ItemClickListener;", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class VideoItemView extends z1 {
    private final KphotopickerItemVideoPickerBinding binding;
    private final ItemClickListener itemClickListener;

    public VideoItemView(KphotopickerItemVideoPickerBinding kphotopickerItemVideoPickerBinding0, ItemClickListener itemClickListener0) {
        A.checkNotNullParameter(kphotopickerItemVideoPickerBinding0, "binding");
        super(kphotopickerItemVideoPickerBinding0.getRoot());
        this.binding = kphotopickerItemVideoPickerBinding0;
        this.itemClickListener = itemClickListener0;
    }

    public final void bind(Video mediaItem$Video0, BitmapLoader bitmapLoader0, Integer integer0) {
        String s;
        A.checkNotNullParameter(mediaItem$Video0, "video");
        A.checkNotNullParameter(bitmapLoader0, "bitmapLoader");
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
        A.checkNotNullExpressionValue(this.binding.layerIndex, "layerIndex");
        A.checkNotNullExpressionValue(this.itemView, "itemView");
        PickerAdapterKt.setWidthHeightByParent(this.binding.layerIndex, this.itemView, 0.5f);
        c c0 = new c(this, 0);
        this.itemView.setOnClickListener(c0);
        c c1 = new c(this, 1);
        this.binding.layerIndex.setOnClickListener(c1);
        A.checkNotNullExpressionValue(this.binding.image, "image");
        bitmapLoader0.loadGridImage(this.binding.image, mediaItem$Video0);
        int v = mediaItem$Video0.getDuration();
        int v1 = v / 1000 / 3600;
        int v2 = v / 1000 / 60 % 60;
        int v3 = v / 1000 % 60;
        String s1 = v1 > 0 ? String.format(Locale.US, "%d:%02d:%02d", Arrays.copyOf(new Object[]{v1, v2, v3}, 3)) : String.format(Locale.US, "%d:%02d", Arrays.copyOf(new Object[]{v2, v3}, 2));
        A.checkNotNullExpressionValue(s1, "format(...)");
        this.binding.videoDurationText.setText(s1);
        this.updateAccessibilityDescriptions(mediaItem$Video0, integer0, new Triple(v1, v2, v3));
    }

    private static final void bind$lambda$0(VideoItemView videoItemView0, View view0) {
        A.checkNotNullParameter(videoItemView0, "this$0");
        Context context0 = videoItemView0.binding.getRoot().getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        if(ContentDescriptionKt.isAccessibilityEnabled(context0)) {
            ItemClickListener itemClickListener0 = videoItemView0.itemClickListener;
            if(itemClickListener0 != null) {
                itemClickListener0.click(videoItemView0.binding.layerIndex.getId(), videoItemView0.getAdapterPosition());
            }
        }
        else {
            ItemClickListener itemClickListener1 = videoItemView0.itemClickListener;
            if(itemClickListener1 != null) {
                itemClickListener1.click(view0.getId(), videoItemView0.getAdapterPosition());
            }
        }
    }

    private static final void bind$lambda$1(VideoItemView videoItemView0, View view0) {
        A.checkNotNullParameter(videoItemView0, "this$0");
        ItemClickListener itemClickListener0 = videoItemView0.itemClickListener;
        if(itemClickListener0 != null) {
            itemClickListener0.click(view0.getId(), videoItemView0.getAdapterPosition());
        }
    }

    private final void updateAccessibilityDescriptions(Video mediaItem$Video0, Integer integer0, Triple triple0) {
        String s = DateTimeUtil.INSTANCE.getDateTimeWithTimeStamp(mediaItem$Video0.getDataTaken());
        boolean z = integer0 != null;
        ArrayList arrayList0 = new ArrayList();
        if(((Number)triple0.getFirst()).intValue() > 0) {
            String s1 = this.binding.getRoot().getResources().getString(string.cd_duration_hours, new Object[]{triple0.getFirst()});
            A.checkNotNullExpressionValue(s1, "getString(...)");
            arrayList0.add(s1);
        }
        if(((Number)triple0.getSecond()).intValue() > 0) {
            String s2 = this.binding.getRoot().getResources().getString(string.cd_duration_minutes, new Object[]{triple0.getSecond()});
            A.checkNotNullExpressionValue(s2, "getString(...)");
            arrayList0.add(s2);
        }
        String s3 = this.binding.getRoot().getResources().getString(string.cd_duration_seconds, new Object[]{triple0.getThird()});
        A.checkNotNullExpressionValue(s3, "getString(...)");
        arrayList0.add(s3);
        if(z) {
            FrameLayout frameLayout0 = this.binding.getRoot();
            A.checkNotNullExpressionValue(frameLayout0, "getRoot(...)");
            ContentDescriptionKt.setContentDescriptionWith(frameLayout0, string.cd_video_selected_with_playtime, new Object[]{integer0, s, arrayList0});
        }
        else {
            FrameLayout frameLayout1 = this.binding.getRoot();
            A.checkNotNullExpressionValue(frameLayout1, "getRoot(...)");
            ContentDescriptionKt.setContentDescriptionWith(frameLayout1, string.cd_video_unselected_with_playtime, new Object[]{s, arrayList0});
        }
        FrameLayout frameLayout2 = this.binding.getRoot();
        A.checkNotNullExpressionValue(frameLayout2, "getRoot(...)");
        ContentDescriptionKt.applyAccessibilityInfo$default(frameLayout2, G.getOrCreateKotlinClass(Button.class), null, ((int)(z ? string.cd_unselect : string.cd_select)), h0.listOf(new CustomAction[]{new CustomAction(e.accessibility_custom_action_0, (z ? string.action_unselect : string.action_select), new a() {
            {
                VideoItemView.this = videoItemView0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                VideoItemView.this.binding.layerIndex.callOnClick();
            }
        }), new CustomAction(e.accessibility_custom_action_1, string.action_show_large_image, new a() {
            {
                VideoItemView.this = videoItemView0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                ItemClickListener itemClickListener0 = VideoItemView.this.itemClickListener;
                if(itemClickListener0 != null) {
                    itemClickListener0.click(VideoItemView.this.itemView.getId(), VideoItemView.this.getAdapterPosition());
                }
            }
        })}), 2, null);
    }
}

