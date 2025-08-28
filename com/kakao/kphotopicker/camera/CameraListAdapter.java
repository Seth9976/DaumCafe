package com.kakao.kphotopicker.camera;

import A9.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.z1;
import com.kakao.kphotopicker.databinding.KphotopickerItemCameraItemBinding;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0010\u000E\n\u0002\b\u0006\b\u0000\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001CB#\u0012\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001A\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001A\u00020\t2\u0006\u0010\f\u001A\u00020\u000BH\u0016¢\u0006\u0004\b\r\u0010\u000EJ\u000F\u0010\u000F\u001A\u00020\u000BH\u0016¢\u0006\u0004\b\u000F\u0010\u0010J#\u0010\u0013\u001A\u00020\u00042\n\u0010\u0011\u001A\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001A\u00020\u000BH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001A\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u001A\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R\u001D\u0010\u0018\u001A\b\u0012\u0004\u0012\u00020\u00170\u00168\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001A\u0004\b\u001A\u0010\u001B¨\u0006\u001D"}, d2 = {"Lcom/kakao/kphotopicker/camera/CameraListAdapter;", "Landroidx/recyclerview/widget/Q0;", "Lcom/kakao/kphotopicker/camera/CameraListAdapter$CameraItemViewHolder;", "Lkotlin/Function0;", "Lkotlin/L;", "onPhotoClick", "onVideoClick", "<init>", "(LU7/a;LU7/a;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/kakao/kphotopicker/camera/CameraListAdapter$CameraItemViewHolder;", "getItemCount", "()I", "holder", "position", "onBindViewHolder", "(Lcom/kakao/kphotopicker/camera/CameraListAdapter$CameraItemViewHolder;I)V", "LU7/a;", "", "", "list", "Ljava/util/List;", "getList", "()Ljava/util/List;", "CameraItemViewHolder", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class CameraListAdapter extends Q0 {
    @Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001A\u00020\b2\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000B¨\u0006\f"}, d2 = {"Lcom/kakao/kphotopicker/camera/CameraListAdapter$CameraItemViewHolder;", "Landroidx/recyclerview/widget/z1;", "Lcom/kakao/kphotopicker/databinding/KphotopickerItemCameraItemBinding;", "binding", "<init>", "(Lcom/kakao/kphotopicker/camera/CameraListAdapter;Lcom/kakao/kphotopicker/databinding/KphotopickerItemCameraItemBinding;)V", "", "text", "Lkotlin/L;", "bind", "(Ljava/lang/String;)V", "Lcom/kakao/kphotopicker/databinding/KphotopickerItemCameraItemBinding;", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public final class CameraItemViewHolder extends z1 {
        private final KphotopickerItemCameraItemBinding binding;

        public CameraItemViewHolder(CameraListAdapter cameraListAdapter0, KphotopickerItemCameraItemBinding kphotopickerItemCameraItemBinding0) {
            A.checkNotNullParameter(kphotopickerItemCameraItemBinding0, "binding");
            CameraListAdapter.this = cameraListAdapter0;
            super(kphotopickerItemCameraItemBinding0.getRoot());
            this.binding = kphotopickerItemCameraItemBinding0;
        }

        public final void bind(String s) {
            A.checkNotNullParameter(s, "text");
            this.binding.cameraItemText.setText(s);
            a a0 = new a(18, this, CameraListAdapter.this);
            this.binding.getRoot().setOnClickListener(a0);
        }

        private static final void bind$lambda$0(CameraItemViewHolder cameraListAdapter$CameraItemViewHolder0, CameraListAdapter cameraListAdapter0, View view0) {
            A.checkNotNullParameter(cameraListAdapter$CameraItemViewHolder0, "this$0");
            A.checkNotNullParameter(cameraListAdapter0, "this$1");
            switch(cameraListAdapter$CameraItemViewHolder0.getAdapterPosition()) {
                case 0: {
                    cameraListAdapter0.onPhotoClick.invoke();
                    return;
                }
                case 1: {
                    cameraListAdapter0.onVideoClick.invoke();
                }
            }
        }
    }

    private final List list;
    private final U7.a onPhotoClick;
    private final U7.a onVideoClick;

    public CameraListAdapter(U7.a a0, U7.a a1) {
        A.checkNotNullParameter(a0, "onPhotoClick");
        A.checkNotNullParameter(a1, "onVideoClick");
        super();
        this.onPhotoClick = a0;
        this.onVideoClick = a1;
        this.list = h0.listOf(new String[]{"사진 촬영", "동영상 촬영"});
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.list.size();
    }

    public final List getList() {
        return this.list;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        this.onBindViewHolder(((CameraItemViewHolder)z10), v);
    }

    public void onBindViewHolder(CameraItemViewHolder cameraListAdapter$CameraItemViewHolder0, int v) {
        A.checkNotNullParameter(cameraListAdapter$CameraItemViewHolder0, "holder");
        cameraListAdapter$CameraItemViewHolder0.bind(((String)this.list.get(v)));
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        return this.onCreateViewHolder(viewGroup0, v);
    }

    public CameraItemViewHolder onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        KphotopickerItemCameraItemBinding kphotopickerItemCameraItemBinding0 = KphotopickerItemCameraItemBinding.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(kphotopickerItemCameraItemBinding0, "inflate(...)");
        return new CameraItemViewHolder(this, kphotopickerItemCameraItemBinding0);
    }
}

