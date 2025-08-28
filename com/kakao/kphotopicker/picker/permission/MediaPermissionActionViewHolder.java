package com.kakao.kphotopicker.picker.permission;

import U7.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.z1;
import com.kakao.kphotopicker.databinding.KphotopickerItemMediaPermissionActionBinding;
import com.kakao.kphotopicker.loader.GalleryType;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B+\b\u0002\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0010\u0010\t\u001A\f\u0012\u0004\u0012\u00020\u00070\u0006j\u0002`\b¢\u0006\u0004\b\n\u0010\u000BJ\u0015\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\r\u001A\u00020\f¢\u0006\u0004\b\u000F\u0010\u0010R\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001A\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u001E\u0010\t\u001A\f\u0012\u0004\u0012\u00020\u00070\u0006j\u0002`\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/kakao/kphotopicker/picker/permission/MediaPermissionActionViewHolder;", "Landroidx/recyclerview/widget/z1;", "Lcom/kakao/kphotopicker/databinding/KphotopickerItemMediaPermissionActionBinding;", "binding", "Lcom/kakao/kphotopicker/loader/GalleryType;", "galleryType", "Lkotlin/Function0;", "Landroid/app/Activity;", "Lcom/kakao/kphotopicker/picker/permission/MediaPermissionActionClickConsumer;", "clickConsumer", "<init>", "(Lcom/kakao/kphotopicker/databinding/KphotopickerItemMediaPermissionActionBinding;Lcom/kakao/kphotopicker/loader/GalleryType;LU7/a;)V", "Lcom/kakao/kphotopicker/picker/permission/MediaPermissionAction;", "action", "Lkotlin/L;", "bind", "(Lcom/kakao/kphotopicker/picker/permission/MediaPermissionAction;)V", "Lcom/kakao/kphotopicker/databinding/KphotopickerItemMediaPermissionActionBinding;", "Lcom/kakao/kphotopicker/loader/GalleryType;", "LU7/a;", "Companion", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class MediaPermissionActionViewHolder extends z1 {
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001A\u00020\f2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u00062\u0010\u0010\u000B\u001A\f\u0012\u0004\u0012\u00020\t0\bj\u0002`\n¢\u0006\u0004\b\r\u0010\u000E¨\u0006\u000F"}, d2 = {"Lcom/kakao/kphotopicker/picker/permission/MediaPermissionActionViewHolder$Companion;", "", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "Lcom/kakao/kphotopicker/loader/GalleryType;", "galleryType", "Lkotlin/Function0;", "Landroid/app/Activity;", "Lcom/kakao/kphotopicker/picker/permission/MediaPermissionActionClickConsumer;", "clickConsumer", "Lcom/kakao/kphotopicker/picker/permission/MediaPermissionActionViewHolder;", "create", "(Landroid/view/ViewGroup;Lcom/kakao/kphotopicker/loader/GalleryType;LU7/a;)Lcom/kakao/kphotopicker/picker/permission/MediaPermissionActionViewHolder;", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final MediaPermissionActionViewHolder create(ViewGroup viewGroup0, GalleryType galleryType0, a a0) {
            A.checkNotNullParameter(viewGroup0, "parent");
            A.checkNotNullParameter(galleryType0, "galleryType");
            A.checkNotNullParameter(a0, "clickConsumer");
            KphotopickerItemMediaPermissionActionBinding kphotopickerItemMediaPermissionActionBinding0 = KphotopickerItemMediaPermissionActionBinding.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
            A.checkNotNullExpressionValue(kphotopickerItemMediaPermissionActionBinding0, "inflate(...)");
            return new MediaPermissionActionViewHolder(kphotopickerItemMediaPermissionActionBinding0, galleryType0, a0, null);
        }
    }

    public static final Companion Companion;
    private final KphotopickerItemMediaPermissionActionBinding binding;
    private final a clickConsumer;
    private final GalleryType galleryType;

    static {
        MediaPermissionActionViewHolder.Companion = new Companion(null);
    }

    private MediaPermissionActionViewHolder(KphotopickerItemMediaPermissionActionBinding kphotopickerItemMediaPermissionActionBinding0, GalleryType galleryType0, a a0) {
        super(kphotopickerItemMediaPermissionActionBinding0.getRoot());
        this.binding = kphotopickerItemMediaPermissionActionBinding0;
        this.galleryType = galleryType0;
        this.clickConsumer = a0;
    }

    public MediaPermissionActionViewHolder(KphotopickerItemMediaPermissionActionBinding kphotopickerItemMediaPermissionActionBinding0, GalleryType galleryType0, a a0, s s0) {
        this(kphotopickerItemMediaPermissionActionBinding0, galleryType0, a0);
    }

    public final void bind(MediaPermissionAction mediaPermissionAction0) {
        A.checkNotNullParameter(mediaPermissionAction0, "action");
        this.binding.mediaPermissionTitle.setText(mediaPermissionAction0.getTitleRes());
        A.checkNotNullExpressionValue(this.binding.mediaPermissionDesc, "mediaPermissionDesc");
        this.binding.mediaPermissionDesc.setVisibility((mediaPermissionAction0.getDescRes() == null ? 8 : 0));
        if(mediaPermissionAction0.getDescRes() != null) {
            this.binding.mediaPermissionDesc.setText(((int)mediaPermissionAction0.getDescRes()));
        }
        A9.a a0 = new A9.a(19, mediaPermissionAction0, this);
        this.binding.getRoot().setOnClickListener(a0);
    }

    private static final void bind$lambda$0(MediaPermissionAction mediaPermissionAction0, MediaPermissionActionViewHolder mediaPermissionActionViewHolder0, View view0) {
        A.checkNotNullParameter(mediaPermissionAction0, "$action");
        A.checkNotNullParameter(mediaPermissionActionViewHolder0, "this$0");
        mediaPermissionAction0.getOnClick().invoke(mediaPermissionActionViewHolder0.clickConsumer.invoke(), mediaPermissionActionViewHolder0.galleryType);
    }
}

