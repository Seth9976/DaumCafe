package com.kakao.kphotopicker.preview;

import L1.a;
import U7.l;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.navigation.v0;
import com.kakao.kphotopicker.ItemClickListener;
import com.kakao.kphotopicker.databinding.KphotopickerLayoutPreviewPageBinding;
import com.kakao.kphotopicker.loader.BitmapLoader;
import com.kakao.kphotopicker.picker.MediaItem.Video;
import com.kakao.kphotopicker.picker.MediaItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u000E\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0012\u0010\u0007\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u00A2\u0006\u0004\b\b\u0010\tJ/\u0010\u0011\u001A\u00020\u00062\u0006\u0010\u000B\u001A\u00020\n2\u0006\u0010\r\u001A\u00020\f2\u0006\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\u0010\u001A\u00020\u000EH\u0002\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u001F\u0010\u0017\u001A\u00020\u00162\u0006\u0010\u0014\u001A\u00020\u00132\u0006\u0010\u0015\u001A\u00020\u000EH\u0016\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u000F\u0010\u0019\u001A\u00020\u000EH\u0016\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u001F\u0010\u001F\u001A\u00020\u001E2\u0006\u0010\u001C\u001A\u00020\u001B2\u0006\u0010\u001D\u001A\u00020\u0016H\u0016\u00A2\u0006\u0004\b\u001F\u0010 J\'\u0010!\u001A\u00020\u00062\u0006\u0010\u0014\u001A\u00020\u00132\u0006\u0010\u0015\u001A\u00020\u000E2\u0006\u0010\u001D\u001A\u00020\u0016H\u0016\u00A2\u0006\u0004\b!\u0010\"J\u001D\u0010%\u001A\u00020\u00062\u000E\u0010$\u001A\n\u0012\u0004\u0012\u00020\f\u0018\u00010#\u00A2\u0006\u0004\b%\u0010&J\u0015\u0010\'\u001A\u00020\f2\u0006\u0010\u0015\u001A\u00020\u000E\u00A2\u0006\u0004\b\'\u0010(J\u0017\u0010*\u001A\u00020\u000E2\u0006\u0010)\u001A\u00020\u0016H\u0016\u00A2\u0006\u0004\b*\u0010+R\u0017\u0010\u0003\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u0010,\u001A\u0004\b-\u0010.R#\u0010\u0007\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006\u00A2\u0006\f\n\u0004\b\u0007\u0010/\u001A\u0004\b0\u00101R\u001A\u00103\u001A\b\u0012\u0004\u0012\u00020\f028\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b3\u00104R\u0014\u00106\u001A\u0002058\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b6\u00107\u00A8\u00068"}, d2 = {"Lcom/kakao/kphotopicker/preview/PreviewPagerAdapter;", "LL1/a;", "Lcom/kakao/kphotopicker/ItemClickListener;", "itemClickListener", "Lkotlin/Function1;", "Lcom/kakao/kphotopicker/picker/MediaItem$Video;", "Lkotlin/L;", "videoPlayButtonClick", "<init>", "(Lcom/kakao/kphotopicker/ItemClickListener;LU7/l;)V", "Landroid/widget/ImageView;", "imageView", "Lcom/kakao/kphotopicker/picker/MediaItem;", "mediaItem", "", "viewWidth", "viewHeight", "updateImageView", "(Landroid/widget/ImageView;Lcom/kakao/kphotopicker/picker/MediaItem;II)V", "Landroid/view/ViewGroup;", "container", "position", "", "instantiateItem", "(Landroid/view/ViewGroup;I)Ljava/lang/Object;", "getCount", "()I", "Landroid/view/View;", "view", "any", "", "isViewFromObject", "(Landroid/view/View;Ljava/lang/Object;)Z", "destroyItem", "(Landroid/view/ViewGroup;ILjava/lang/Object;)V", "", "mediaItems", "setData", "(Ljava/util/List;)V", "getMediaItem", "(I)Lcom/kakao/kphotopicker/picker/MediaItem;", "object", "getItemPosition", "(Ljava/lang/Object;)I", "Lcom/kakao/kphotopicker/ItemClickListener;", "getItemClickListener", "()Lcom/kakao/kphotopicker/ItemClickListener;", "LU7/l;", "getVideoPlayButtonClick", "()LU7/l;", "", "mediaItemList", "Ljava/util/List;", "Lcom/kakao/kphotopicker/loader/BitmapLoader;", "bitmapLoader", "Lcom/kakao/kphotopicker/loader/BitmapLoader;", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class PreviewPagerAdapter extends a {
    private final BitmapLoader bitmapLoader;
    private final ItemClickListener itemClickListener;
    private final List mediaItemList;
    private final l videoPlayButtonClick;

    public PreviewPagerAdapter(ItemClickListener itemClickListener0, l l0) {
        A.checkNotNullParameter(itemClickListener0, "itemClickListener");
        A.checkNotNullParameter(l0, "videoPlayButtonClick");
        super();
        this.itemClickListener = itemClickListener0;
        this.videoPlayButtonClick = l0;
        this.mediaItemList = new ArrayList();
        this.bitmapLoader = new BitmapLoader();
    }

    public static void a(PreviewPagerAdapter previewPagerAdapter0, int v, View view0) {
        PreviewPagerAdapter.instantiateItem$lambda$0(previewPagerAdapter0, v, view0);
    }

    @Override  // L1.a
    public void destroyItem(ViewGroup viewGroup0, int v, Object object0) {
        A.checkNotNullParameter(viewGroup0, "container");
        A.checkNotNullParameter(object0, "any");
        viewGroup0.removeView(((View)object0));
    }

    @Override  // L1.a
    public int getCount() {
        return this.mediaItemList.size();
    }

    public final ItemClickListener getItemClickListener() {
        return this.itemClickListener;
    }

    @Override  // L1.a
    public int getItemPosition(Object object0) {
        A.checkNotNullParameter(object0, "object");
        return -2;
    }

    public final MediaItem getMediaItem(int v) {
        return (MediaItem)this.mediaItemList.get(v);
    }

    public final l getVideoPlayButtonClick() {
        return this.videoPlayButtonClick;
    }

    @Override  // L1.a
    public Object instantiateItem(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "container");
        MediaItem mediaItem0 = (MediaItem)this.mediaItemList.get(v);
        int v1 = 0;
        KphotopickerLayoutPreviewPageBinding kphotopickerLayoutPreviewPageBinding0 = KphotopickerLayoutPreviewPageBinding.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(kphotopickerLayoutPreviewPageBinding0, "inflate(...)");
        kphotopickerLayoutPreviewPageBinding0.getRoot().setTag(v);
        v0 v00 = new v0(this, v, 1);
        kphotopickerLayoutPreviewPageBinding0.previewItemPhotoImage.setOnClickListener(v00);
        AppCompatImageButton appCompatImageButton0 = kphotopickerLayoutPreviewPageBinding0.videoPlayButton;
        if(!(mediaItem0 instanceof Video)) {
            v1 = 8;
        }
        appCompatImageButton0.setVisibility(v1);
        A9.a a0 = new A9.a(20, mediaItem0, this);
        kphotopickerLayoutPreviewPageBinding0.videoPlayButton.setOnClickListener(a0);
        viewGroup0.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener(this, kphotopickerLayoutPreviewPageBinding0, mediaItem0) {
            final KphotopickerLayoutPreviewPageBinding $binding;
            final ViewGroup $container;
            final MediaItem $mediaItem;

            {
                this.$container = viewGroup0;
                PreviewPagerAdapter.this = previewPagerAdapter0;
                this.$binding = kphotopickerLayoutPreviewPageBinding0;
                this.$mediaItem = mediaItem0;
                super();
            }

            @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
            public void onGlobalLayout() {
                this.$container.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                A.checkNotNullExpressionValue(this.$binding.previewItemPhotoImage, "previewItemPhotoImage");
                int v = this.$container.getMeasuredWidth();
                int v1 = this.$container.getMeasuredHeight();
                PreviewPagerAdapter.this.updateImageView(this.$binding.previewItemPhotoImage, this.$mediaItem, v, v1);
            }
        });
        viewGroup0.addView(kphotopickerLayoutPreviewPageBinding0.getRoot());
        Object object0 = kphotopickerLayoutPreviewPageBinding0.getRoot();
        A.checkNotNullExpressionValue(object0, "getRoot(...)");
        return object0;
    }

    private static final void instantiateItem$lambda$0(PreviewPagerAdapter previewPagerAdapter0, int v, View view0) {
        A.checkNotNullParameter(previewPagerAdapter0, "this$0");
        int v1 = view0.getId();
        previewPagerAdapter0.itemClickListener.click(v1, v);
    }

    private static final void instantiateItem$lambda$1(MediaItem mediaItem0, PreviewPagerAdapter previewPagerAdapter0, View view0) {
        A.checkNotNullParameter(mediaItem0, "$mediaItem");
        A.checkNotNullParameter(previewPagerAdapter0, "this$0");
        if(mediaItem0 instanceof Video) {
            previewPagerAdapter0.videoPlayButtonClick.invoke(mediaItem0);
        }
    }

    @Override  // L1.a
    public boolean isViewFromObject(View view0, Object object0) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(object0, "any");
        return A.areEqual(view0, ((View)object0));
    }

    public final void setData(List list0) {
        if(list0 != null && !list0.isEmpty()) {
            this.mediaItemList.clear();
            this.mediaItemList.addAll(list0);
            this.notifyDataSetChanged();
        }
    }

    private final void updateImageView(ImageView imageView0, MediaItem mediaItem0, int v, int v1) {
        this.bitmapLoader.loadPreviewImage(imageView0, mediaItem0, v, v1);
    }
}

