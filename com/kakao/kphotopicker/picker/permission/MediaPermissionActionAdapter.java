package com.kakao.kphotopicker.picker.permission;

import U7.a;
import android.view.ViewGroup;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.z1;
import com.kakao.kphotopicker.loader.GalleryType;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0010\u0010\b\u001A\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007¢\u0006\u0004\b\t\u0010\nJ\u001F\u0010\u000F\u001A\u00020\u00022\u0006\u0010\f\u001A\u00020\u000B2\u0006\u0010\u000E\u001A\u00020\rH\u0016¢\u0006\u0004\b\u000F\u0010\u0010J\u000F\u0010\u0011\u001A\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001F\u0010\u0016\u001A\u00020\u00152\u0006\u0010\u0013\u001A\u00020\u00022\u0006\u0010\u0014\u001A\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001A\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0018R\u001E\u0010\b\u001A\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0019¨\u0006\u001A"}, d2 = {"Lcom/kakao/kphotopicker/picker/permission/MediaPermissionActionAdapter;", "Landroidx/recyclerview/widget/Q0;", "Lcom/kakao/kphotopicker/picker/permission/MediaPermissionActionViewHolder;", "Lcom/kakao/kphotopicker/loader/GalleryType;", "galleryType", "Lkotlin/Function0;", "Landroid/app/Activity;", "Lcom/kakao/kphotopicker/picker/permission/MediaPermissionActionClickConsumer;", "clickConsumer", "<init>", "(Lcom/kakao/kphotopicker/loader/GalleryType;LU7/a;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/kakao/kphotopicker/picker/permission/MediaPermissionActionViewHolder;", "getItemCount", "()I", "holder", "position", "Lkotlin/L;", "onBindViewHolder", "(Lcom/kakao/kphotopicker/picker/permission/MediaPermissionActionViewHolder;I)V", "Lcom/kakao/kphotopicker/loader/GalleryType;", "LU7/a;", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class MediaPermissionActionAdapter extends Q0 {
    private final a clickConsumer;
    private final GalleryType galleryType;

    public MediaPermissionActionAdapter(GalleryType galleryType0, a a0) {
        A.checkNotNullParameter(galleryType0, "galleryType");
        A.checkNotNullParameter(a0, "clickConsumer");
        super();
        this.galleryType = galleryType0;
        this.clickConsumer = a0;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return MediaPermissionAction.values().length;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        this.onBindViewHolder(((MediaPermissionActionViewHolder)z10), v);
    }

    public void onBindViewHolder(MediaPermissionActionViewHolder mediaPermissionActionViewHolder0, int v) {
        A.checkNotNullParameter(mediaPermissionActionViewHolder0, "holder");
        mediaPermissionActionViewHolder0.bind(MediaPermissionAction.Companion.from(v));
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        return this.onCreateViewHolder(viewGroup0, v);
    }

    public MediaPermissionActionViewHolder onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        return MediaPermissionActionViewHolder.Companion.create(viewGroup0, this.galleryType, this.clickConsumer);
    }
}

