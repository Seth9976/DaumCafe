package com.kakao.kphotopicker;

import L1.k;
import U7.a;
import U7.l;
import U7.p;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.J;
import androidx.fragment.app.O;
import androidx.lifecycle.F;
import androidx.lifecycle.N0;
import androidx.viewpager.widget.ViewPager;
import com.kakao.kphotopicker.databinding.KphotopickerFragmentPhotoPreviewBinding;
import com.kakao.kphotopicker.picker.MediaItem.Photo;
import com.kakao.kphotopicker.picker.MediaItem.Video;
import com.kakao.kphotopicker.picker.MediaItem;
import com.kakao.kphotopicker.preview.PreviewPagerAdapter;
import com.kakao.kphotopicker.util.DateTimeUtil;
import com.kakao.kphotopicker.widget.ContentDescriptionKt;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001A\u00020\u00062\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004H\u0016\u00A2\u0006\u0004\b\u0007\u0010\bJ\u000F\u0010\t\u001A\u00020\u0006H\u0016\u00A2\u0006\u0004\b\t\u0010\u0003J-\u0010\u000F\u001A\u0004\u0018\u00010\u000E2\u0006\u0010\u000B\u001A\u00020\n2\b\u0010\r\u001A\u0004\u0018\u00010\f2\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004H\u0016\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u0019\u0010\u0011\u001A\u00020\u00062\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004H\u0016\u00A2\u0006\u0004\b\u0011\u0010\bJ\u001F\u0010\u0016\u001A\u00020\u00062\u0006\u0010\u0013\u001A\u00020\u00122\u0006\u0010\u0015\u001A\u00020\u0014H\u0002\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u000F\u0010\u0018\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b\u0018\u0010\u0003J\u000F\u0010\u0019\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b\u0019\u0010\u0003J\u0017\u0010\u001B\u001A\u00020\u00062\u0006\u0010\u001A\u001A\u00020\u0014H\u0002\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\u000F\u0010\u001D\u001A\u00020\u0014H\u0002\u00A2\u0006\u0004\b\u001D\u0010\u001EJ\u001F\u0010\"\u001A\u00020\u00062\u0006\u0010 \u001A\u00020\u001F2\u0006\u0010!\u001A\u00020\u001FH\u0002\u00A2\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001A\u00020\u00062\u0006\u0010%\u001A\u00020$H\u0002\u00A2\u0006\u0004\b&\u0010\'J\u0017\u0010)\u001A\u00020\u00062\u0006\u0010(\u001A\u00020\u001FH\u0002\u00A2\u0006\u0004\b)\u0010*J\u000F\u0010,\u001A\u00020+H\u0002\u00A2\u0006\u0004\b,\u0010-J\u0017\u0010/\u001A\u00020\u00062\u0006\u0010.\u001A\u00020\u001FH\u0002\u00A2\u0006\u0004\b/\u0010*J\u000F\u00101\u001A\u000200H\u0002\u00A2\u0006\u0004\b1\u00102J\u000F\u00103\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b3\u0010\u0003R\u0016\u00105\u001A\u0002048\u0002@\u0002X\u0082.\u00A2\u0006\u0006\n\u0004\b5\u00106R\u0018\u00108\u001A\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b8\u00109R \u0010<\u001A\u000E\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u00060:8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010?\u001A\u00020>8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010A\u001A\u00020\u00128\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010C\u001A\u00020\u001F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010E\u001A\u00020\u001F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bE\u0010D\u00A8\u0006F"}, d2 = {"Lcom/kakao/kphotopicker/PreviewFragment;", "Landroidx/fragment/app/J;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/L;", "onCreate", "(Landroid/os/Bundle;)V", "onDestroyView", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "", "toSelection", "Lcom/kakao/kphotopicker/picker/MediaItem;", "media", "clickEvent", "(ZLcom/kakao/kphotopicker/picker/MediaItem;)V", "initObserve", "initSinglePickView", "mediaItem", "renderSelectState", "(Lcom/kakao/kphotopicker/picker/MediaItem;)V", "getCurrentMedia", "()Lcom/kakao/kphotopicker/picker/MediaItem;", "", "stringRes", "maxCount", "showMaxCountOver", "(II)V", "", "message", "showToast", "(Ljava/lang/String;)V", "selectedCount", "toggleAttachState", "(I)V", "LL1/k;", "createPageChangeListener", "()LL1/k;", "position", "updateSelectIndex", "Lcom/kakao/kphotopicker/ItemClickListener;", "createPreviewClickListener", "()Lcom/kakao/kphotopicker/ItemClickListener;", "togglePreviewLayout", "Lcom/kakao/kphotopicker/PickerViewModel;", "pickerViewModel", "Lcom/kakao/kphotopicker/PickerViewModel;", "Lcom/kakao/kphotopicker/databinding/KphotopickerFragmentPhotoPreviewBinding;", "binding", "Lcom/kakao/kphotopicker/databinding/KphotopickerFragmentPhotoPreviewBinding;", "Lkotlin/Function1;", "Lcom/kakao/kphotopicker/picker/MediaItem$Video;", "onClickVideo", "LU7/l;", "Lcom/kakao/kphotopicker/preview/PreviewPagerAdapter;", "previewPagerAdapter", "Lcom/kakao/kphotopicker/preview/PreviewPagerAdapter;", "isInitialize", "Z", "startPhotoIndex", "I", "mediaItemTotalCount", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class PreviewFragment extends J {
    private KphotopickerFragmentPhotoPreviewBinding binding;
    private boolean isInitialize;
    private int mediaItemTotalCount;
    private final l onClickVideo;
    private PickerViewModel pickerViewModel;
    private final PreviewPagerAdapter previewPagerAdapter;
    private int startPhotoIndex;

    public PreviewFragment() {
        super();
        com.kakao.kphotopicker.PreviewFragment.onClickVideo.1 previewFragment$onClickVideo$10 = new l() {
            {
                PreviewFragment.this = previewFragment0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Video)object0));
                return L.INSTANCE;
            }

            public final void invoke(Video mediaItem$Video0) {
                A.checkNotNullParameter(mediaItem$Video0, "it");
                Intent intent0 = new Intent("android.intent.action.VIEW");
                intent0.setDataAndType(Uri.parse(mediaItem$Video0.getUri()), "video/*");
                intent0.setFlags(0x20000001);
                PreviewFragment.this.startActivity(intent0);
                PickerViewModel pickerViewModel0 = PreviewFragment.access$getPickerViewModel$p(PreviewFragment.this);
                if(pickerViewModel0 == null) {
                    A.throwUninitializedPropertyAccessException("pickerViewModel");
                    pickerViewModel0 = null;
                }
                pickerViewModel0.clickEvent("preview", "play-video");
            }
        };
        this.onClickVideo = previewFragment$onClickVideo$10;
        this.previewPagerAdapter = new PreviewPagerAdapter(this.createPreviewClickListener(), previewFragment$onClickVideo$10);
    }

    private final void clickEvent(boolean z, MediaItem mediaItem0) {
        String s;
        PickerViewModel pickerViewModel0 = this.pickerViewModel;
        if(pickerViewModel0 == null) {
            A.throwUninitializedPropertyAccessException("pickerViewModel");
            pickerViewModel0 = null;
        }
        if(!z) {
            s = mediaItem0 instanceof Photo ? "unselect-image" : "unselect-video";
        }
        else if(mediaItem0 instanceof Photo) {
            s = "select-image";
        }
        else {
            s = "select-video";
        }
        pickerViewModel0.clickEvent("preview", s);
    }

    private final k createPageChangeListener() {
        return new k() {
            {
                PreviewFragment.this = previewFragment0;
                super();
            }

            @Override  // L1.k
            public void onPageScrollStateChanged(int v) {
            }

            @Override  // L1.k
            public void onPageScrolled(int v, float f, int v1) {
            }

            @Override  // L1.k
            public void onPageSelected(int v) {
                PreviewFragment.this.updateSelectIndex(v);
            }
        };
    }

    private final ItemClickListener createPreviewClickListener() {
        return new ItemClickListener() {
            {
                PreviewFragment.this = previewFragment0;
                super();
            }

            @Override  // com.kakao.kphotopicker.ItemClickListener
            public void click(int v, int v1) {
                if(v == id.preview_item_photo_image) {
                    PreviewFragment.this.togglePreviewLayout();
                }
            }
        };
    }

    private final MediaItem getCurrentMedia() {
        PreviewPagerAdapter previewPagerAdapter0 = this.previewPagerAdapter;
        KphotopickerFragmentPhotoPreviewBinding kphotopickerFragmentPhotoPreviewBinding0 = this.binding;
        if(kphotopickerFragmentPhotoPreviewBinding0 != null) {
            return kphotopickerFragmentPhotoPreviewBinding0.previewViewpager == null ? previewPagerAdapter0.getMediaItem(0) : previewPagerAdapter0.getMediaItem(kphotopickerFragmentPhotoPreviewBinding0.previewViewpager.getCurrentItem());
        }
        return previewPagerAdapter0.getMediaItem(0);
    }

    private final void initObserve() {
        PickerViewModel pickerViewModel0 = this.pickerViewModel;
        if(pickerViewModel0 == null) {
            A.throwUninitializedPropertyAccessException("pickerViewModel");
            pickerViewModel0 = null;
        }
        pickerViewModel0.getSelectedItemCount().observe(this.getViewLifecycleOwner(), new g(this, 0));
        pickerViewModel0.getMediaItemList().observe(this.getViewLifecycleOwner(), new g(this, 1));
        F f0 = this.getViewLifecycleOwner();
        A.checkNotNullExpressionValue(f0, "getViewLifecycleOwner(...)");
        pickerViewModel0.getMediaItemUpdateEvent().observe(f0, new g(this, 2));
    }

    private static final void initObserve$lambda$11$lambda$10(PreviewFragment previewFragment0, Void void0) {
        A.checkNotNullParameter(previewFragment0, "this$0");
        previewFragment0.previewPagerAdapter.notifyDataSetChanged();
        KphotopickerFragmentPhotoPreviewBinding kphotopickerFragmentPhotoPreviewBinding0 = previewFragment0.binding;
        if(kphotopickerFragmentPhotoPreviewBinding0 != null) {
            ViewPager viewPager0 = kphotopickerFragmentPhotoPreviewBinding0.previewViewpager;
            if(viewPager0 != null) {
                previewFragment0.updateSelectIndex(viewPager0.getCurrentItem());
            }
        }
    }

    private static final void initObserve$lambda$11$lambda$7(PreviewFragment previewFragment0, Integer integer0) {
        A.checkNotNullParameter(previewFragment0, "this$0");
        A.checkNotNull(integer0);
        previewFragment0.toggleAttachState(((int)integer0));
    }

    private static final void initObserve$lambda$11$lambda$8(PreviewFragment previewFragment0, List list0) {
        A.checkNotNullParameter(previewFragment0, "this$0");
        previewFragment0.mediaItemTotalCount = list0.size();
        previewFragment0.previewPagerAdapter.setData(list0);
        if(!previewFragment0.isInitialize) {
            ViewPager viewPager0 = previewFragment0.binding == null ? null : previewFragment0.binding.previewViewpager;
            if(viewPager0 != null) {
                viewPager0.setCurrentItem(previewFragment0.startPhotoIndex);
            }
            previewFragment0.updateSelectIndex(previewFragment0.startPhotoIndex);
            previewFragment0.isInitialize = true;
        }
    }

    private final void initSinglePickView() {
        PickerViewModel pickerViewModel0 = this.pickerViewModel;
        TextView textView0 = null;
        if(pickerViewModel0 == null) {
            A.throwUninitializedPropertyAccessException("pickerViewModel");
            pickerViewModel0 = null;
        }
        if(pickerViewModel0.isSinglePick()) {
            KphotopickerFragmentPhotoPreviewBinding kphotopickerFragmentPhotoPreviewBinding0 = this.binding;
            if(kphotopickerFragmentPhotoPreviewBinding0 != null) {
                textView0 = kphotopickerFragmentPhotoPreviewBinding0.attachCount;
            }
            if(textView0 != null) {
                textView0.setVisibility(8);
            }
            KphotopickerFragmentPhotoPreviewBinding kphotopickerFragmentPhotoPreviewBinding1 = this.binding;
            if(kphotopickerFragmentPhotoPreviewBinding1 != null) {
                TextView textView1 = kphotopickerFragmentPhotoPreviewBinding1.selectedIndex;
                if(textView1 != null) {
                    textView1.setBackgroundResource(drawable.kphotopicker_bg_preview_check_singlepick);
                }
            }
        }
    }

    @Override  // androidx.fragment.app.J
    public void onActivityCreated(Bundle bundle0) {
        super.onActivityCreated(bundle0);
        O o0 = this.requireActivity();
        A.checkNotNullExpressionValue(o0, "requireActivity(...)");
        this.pickerViewModel = (PickerViewModel)new N0(o0).get(PickerViewModel.class);
        KphotopickerFragmentPhotoPreviewBinding kphotopickerFragmentPhotoPreviewBinding0 = this.binding;
        if(kphotopickerFragmentPhotoPreviewBinding0 != null) {
            RelativeLayout relativeLayout0 = kphotopickerFragmentPhotoPreviewBinding0.layoutNavigation;
            if(relativeLayout0 != null) {
                relativeLayout0.bringToFront();
            }
        }
        RelativeLayout relativeLayout1 = this.binding == null ? null : this.binding.layoutBottomBar;
        int v = 0;
        if(relativeLayout1 != null) {
            if(GalleryPicker.INSTANCE.getPhotoEditor$kphotopicker_release() == null) {
                v = 8;
            }
            relativeLayout1.setVisibility(v);
        }
        KphotopickerFragmentPhotoPreviewBinding kphotopickerFragmentPhotoPreviewBinding1 = this.binding;
        if(kphotopickerFragmentPhotoPreviewBinding1 != null) {
            ImageView imageView0 = kphotopickerFragmentPhotoPreviewBinding1.editButton;
            if(imageView0 != null) {
                imageView0.setOnClickListener(new h(this, 0));
            }
        }
        KphotopickerFragmentPhotoPreviewBinding kphotopickerFragmentPhotoPreviewBinding2 = this.binding;
        if(kphotopickerFragmentPhotoPreviewBinding2 != null) {
            ImageView imageView1 = kphotopickerFragmentPhotoPreviewBinding2.back;
            if(imageView1 != null) {
                imageView1.setOnClickListener(new h(this, 1));
            }
        }
        KphotopickerFragmentPhotoPreviewBinding kphotopickerFragmentPhotoPreviewBinding3 = this.binding;
        if(kphotopickerFragmentPhotoPreviewBinding3 != null) {
            TextView textView0 = kphotopickerFragmentPhotoPreviewBinding3.attachPhotoButton;
            if(textView0 != null) {
                ContentDescriptionKt.applyAccessibilityInfo$default(textView0, G.getOrCreateKotlinClass(Button.class), null, null, null, 14, null);
                textView0.setOnClickListener(new h(this, 2));
            }
        }
        KphotopickerFragmentPhotoPreviewBinding kphotopickerFragmentPhotoPreviewBinding4 = this.binding;
        if(kphotopickerFragmentPhotoPreviewBinding4 != null) {
            ViewPager viewPager0 = kphotopickerFragmentPhotoPreviewBinding4.previewViewpager;
            if(viewPager0 != null) {
                viewPager0.setAdapter(this.previewPagerAdapter);
                viewPager0.addOnPageChangeListener(this.createPageChangeListener());
                viewPager0.setOffscreenPageLimit(1);
            }
        }
        KphotopickerFragmentPhotoPreviewBinding kphotopickerFragmentPhotoPreviewBinding5 = this.binding;
        if(kphotopickerFragmentPhotoPreviewBinding5 != null) {
            TextView textView1 = kphotopickerFragmentPhotoPreviewBinding5.selectedIndex;
            if(textView1 != null) {
                textView1.setOnClickListener(new h(this, 3));
            }
        }
        KphotopickerFragmentPhotoPreviewBinding kphotopickerFragmentPhotoPreviewBinding6 = this.binding;
        if(kphotopickerFragmentPhotoPreviewBinding6 != null) {
            TextView textView2 = kphotopickerFragmentPhotoPreviewBinding6.photoIndex;
            if(textView2 != null) {
                textView2.setText(this.startPhotoIndex + 1 + " / " + this.mediaItemTotalCount);
                ContentDescriptionKt.setContentDescriptionWith(textView2, string.cd_picker_item_count, new Object[]{this.startPhotoIndex, this.mediaItemTotalCount});
            }
        }
        this.initObserve();
        this.initSinglePickView();

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "stringRes", "maxCount", "Lkotlin/L;", "invoke", "(II)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kphotopicker.PreviewFragment.onActivityCreated.1.1 extends Lambda implements p {
            public com.kakao.kphotopicker.PreviewFragment.onActivityCreated.1.1(PreviewFragment previewFragment0) {
                PreviewFragment.this = previewFragment0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((Number)object0).intValue(), ((Number)object1).intValue());
                return L.INSTANCE;
            }

            public final void invoke(int v, int v1) {
                PreviewFragment.this.showMaxCountOver(v, v1);
            }
        }


        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u00042\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "stringRes", "", "sizeOver", "Lkotlin/L;", "invoke", "(IJ)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kphotopicker.PreviewFragment.onActivityCreated.5.1 extends Lambda implements p {
            final MediaItem $media;

            public com.kakao.kphotopicker.PreviewFragment.onActivityCreated.5.1(MediaItem mediaItem0, PreviewFragment previewFragment0) {
                this.$media = mediaItem0;
                PreviewFragment.this = previewFragment0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((Number)object0).intValue(), ((Number)object1).longValue());
                return L.INSTANCE;
            }

            public final void invoke(int v, long v1) {
                MediaItem mediaItem0 = this.$media;
                if(mediaItem0 instanceof Photo) {
                    String s = PreviewFragment.this.getString(v, new Object[]{v1});
                    A.checkNotNullExpressionValue(s, "getString(...)");
                    PreviewFragment.this.showToast(s);
                    return;
                }
                if(mediaItem0 instanceof Video) {
                    String s1 = PreviewFragment.this.getString(v, new Object[]{v1});
                    A.checkNotNullExpressionValue(s1, "getString(...)");
                    String s2 = PreviewFragment.this.getString(string.toast_video_size_reach_limited, new Object[]{s1});
                    A.checkNotNullExpressionValue(s2, "getString(...)");
                    PreviewFragment.this.showToast(s2);
                }
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kphotopicker.PreviewFragment.onActivityCreated.5.2 extends Lambda implements a {
            public com.kakao.kphotopicker.PreviewFragment.onActivityCreated.5.2(PreviewFragment previewFragment0) {
                PreviewFragment.this = previewFragment0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                PickerViewModel pickerViewModel0 = PreviewFragment.this.pickerViewModel;
                if(pickerViewModel0 == null) {
                    A.throwUninitializedPropertyAccessException("pickerViewModel");
                    pickerViewModel0 = null;
                }
                pickerViewModel0.requestCountOverMessage(new p() {
                    {
                        PreviewFragment.this = previewFragment0;
                        super(2);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        this.invoke(((Number)object0).intValue(), ((Number)object1).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(int v, int v1) {
                        PreviewFragment.this.showMaxCountOver(v, v1);
                    }
                });
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kphotopicker.PreviewFragment.onActivityCreated.5.3 extends Lambda implements a {
            final MediaItem $media;

            public com.kakao.kphotopicker.PreviewFragment.onActivityCreated.5.3(PreviewFragment previewFragment0, MediaItem mediaItem0) {
                PreviewFragment.this = previewFragment0;
                this.$media = mediaItem0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                PreviewFragment.this.renderSelectState(this.$media);
                PreviewFragment.this.clickEvent(true, this.$media);
            }
        }

    }

    private static final void onActivityCreated$lambda$0(PreviewFragment previewFragment0, View view0) {
        A.checkNotNullParameter(previewFragment0, "this$0");
        MediaItem mediaItem0 = previewFragment0.getCurrentMedia();
        if(mediaItem0 == null) {
            return;
        }
        PickerViewModel pickerViewModel0 = previewFragment0.pickerViewModel;
        PickerViewModel pickerViewModel1 = null;
        if(pickerViewModel0 == null) {
            A.throwUninitializedPropertyAccessException("pickerViewModel");
            pickerViewModel0 = null;
        }
        if(!pickerViewModel0.isSelectedMedia(mediaItem0)) {
            PickerViewModel pickerViewModel2 = previewFragment0.pickerViewModel;
            if(pickerViewModel2 == null) {
                A.throwUninitializedPropertyAccessException("pickerViewModel");
                pickerViewModel2 = null;
            }
            if(!pickerViewModel2.allowMediaAdd()) {
                PickerViewModel pickerViewModel3 = previewFragment0.pickerViewModel;
                if(pickerViewModel3 == null) {
                    A.throwUninitializedPropertyAccessException("pickerViewModel");
                    pickerViewModel3 = null;
                }
                if(!pickerViewModel3.isSinglePick()) {
                    PickerViewModel pickerViewModel4 = previewFragment0.pickerViewModel;
                    if(pickerViewModel4 == null) {
                        A.throwUninitializedPropertyAccessException("pickerViewModel");
                    }
                    else {
                        pickerViewModel1 = pickerViewModel4;
                    }
                    pickerViewModel1.requestCountOverMessage(new com.kakao.kphotopicker.PreviewFragment.onActivityCreated.1.1(previewFragment0));
                    return;
                }
            }
        }
        PickerViewModel pickerViewModel5 = previewFragment0.pickerViewModel;
        if(pickerViewModel5 == null) {
            A.throwUninitializedPropertyAccessException("pickerViewModel");
            pickerViewModel5 = null;
        }
        pickerViewModel5.requestPhotoEdit(mediaItem0);
        PickerViewModel pickerViewModel6 = previewFragment0.pickerViewModel;
        if(pickerViewModel6 == null) {
            A.throwUninitializedPropertyAccessException("pickerViewModel");
        }
        else {
            pickerViewModel1 = pickerViewModel6;
        }
        pickerViewModel1.clickEvent("preview", "edit-image");
    }

    private static final void onActivityCreated$lambda$1(PreviewFragment previewFragment0, View view0) {
        A.checkNotNullParameter(previewFragment0, "this$0");
        previewFragment0.getParentFragmentManager().popBackStack();
        PickerViewModel pickerViewModel0 = previewFragment0.pickerViewModel;
        if(pickerViewModel0 == null) {
            A.throwUninitializedPropertyAccessException("pickerViewModel");
            pickerViewModel0 = null;
        }
        pickerViewModel0.clickEvent("preview", "back");
    }

    private static final void onActivityCreated$lambda$3$lambda$2(PreviewFragment previewFragment0, View view0) {
        A.checkNotNullParameter(previewFragment0, "this$0");
        PickerViewModel pickerViewModel0 = previewFragment0.pickerViewModel;
        PickerViewModel pickerViewModel1 = null;
        if(pickerViewModel0 == null) {
            A.throwUninitializedPropertyAccessException("pickerViewModel");
            pickerViewModel0 = null;
        }
        PickerViewModel.requestAttachSelectedMediaList$default(pickerViewModel0, false, 1, null);
        PickerViewModel pickerViewModel2 = previewFragment0.pickerViewModel;
        if(pickerViewModel2 == null) {
            A.throwUninitializedPropertyAccessException("pickerViewModel");
        }
        else {
            pickerViewModel1 = pickerViewModel2;
        }
        pickerViewModel1.clickEvent("preview", "confirm");
    }

    private static final void onActivityCreated$lambda$5(PreviewFragment previewFragment0, View view0) {
        A.checkNotNullParameter(previewFragment0, "this$0");
        MediaItem mediaItem0 = previewFragment0.getCurrentMedia();
        if(mediaItem0 == null) {
            return;
        }
        PickerViewModel pickerViewModel0 = previewFragment0.pickerViewModel;
        PickerViewModel pickerViewModel1 = null;
        if(pickerViewModel0 == null) {
            A.throwUninitializedPropertyAccessException("pickerViewModel");
            pickerViewModel0 = null;
        }
        if(!pickerViewModel0.isSelectedMedia(mediaItem0)) {
            PickerViewModel pickerViewModel2 = previewFragment0.pickerViewModel;
            if(pickerViewModel2 == null) {
                A.throwUninitializedPropertyAccessException("pickerViewModel");
            }
            else {
                pickerViewModel1 = pickerViewModel2;
            }
            pickerViewModel1.addMediaItem(mediaItem0, new com.kakao.kphotopicker.PreviewFragment.onActivityCreated.5.1(mediaItem0, previewFragment0), new com.kakao.kphotopicker.PreviewFragment.onActivityCreated.5.2(previewFragment0), new com.kakao.kphotopicker.PreviewFragment.onActivityCreated.5.3(previewFragment0, mediaItem0));
            return;
        }
        PickerViewModel pickerViewModel3 = previewFragment0.pickerViewModel;
        if(pickerViewModel3 == null) {
            A.throwUninitializedPropertyAccessException("pickerViewModel");
        }
        else {
            pickerViewModel1 = pickerViewModel3;
        }
        pickerViewModel1.deleteSelectedMedia(mediaItem0);
        previewFragment0.renderSelectState(mediaItem0);
        previewFragment0.clickEvent(false, mediaItem0);
    }

    @Override  // androidx.fragment.app.J
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        Bundle bundle1 = this.getArguments();
        this.startPhotoIndex = bundle1 == null ? 0 : bundle1.getInt("PREVIEW_PHOTO_INDEX", 0);
    }

    @Override  // androidx.fragment.app.J
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        KphotopickerFragmentPhotoPreviewBinding kphotopickerFragmentPhotoPreviewBinding0 = KphotopickerFragmentPhotoPreviewBinding.inflate(layoutInflater0, viewGroup0, false);
        this.binding = kphotopickerFragmentPhotoPreviewBinding0;
        return kphotopickerFragmentPhotoPreviewBinding0 != null ? kphotopickerFragmentPhotoPreviewBinding0.getRoot() : null;
    }

    @Override  // androidx.fragment.app.J
    public void onDestroyView() {
        this.binding = null;
        super.onDestroyView();
    }

    private final void renderSelectState(MediaItem mediaItem0) {
        String s;
        PickerViewModel pickerViewModel0 = this.pickerViewModel;
        PickerViewModel pickerViewModel1 = null;
        if(pickerViewModel0 == null) {
            A.throwUninitializedPropertyAccessException("pickerViewModel");
            pickerViewModel0 = null;
        }
        boolean z = pickerViewModel0.isSelectedMedia(mediaItem0);
        KphotopickerFragmentPhotoPreviewBinding kphotopickerFragmentPhotoPreviewBinding0 = this.binding;
        if(kphotopickerFragmentPhotoPreviewBinding0 != null) {
            TextView textView0 = kphotopickerFragmentPhotoPreviewBinding0.selectedIndex;
            if(textView0 != null) {
                if(z) {
                    PickerViewModel pickerViewModel2 = this.pickerViewModel;
                    if(pickerViewModel2 == null) {
                        A.throwUninitializedPropertyAccessException("pickerViewModel");
                        pickerViewModel2 = null;
                    }
                    if(pickerViewModel2.isSinglePick()) {
                        s = "";
                    }
                    else {
                        PickerViewModel pickerViewModel3 = this.pickerViewModel;
                        if(pickerViewModel3 == null) {
                            A.throwUninitializedPropertyAccessException("pickerViewModel");
                        }
                        else {
                            pickerViewModel1 = pickerViewModel3;
                        }
                        s = String.valueOf(pickerViewModel1.getSelectionNo(mediaItem0));
                    }
                }
                else {
                    s = "";
                }
                textView0.setText(s);
                textView0.setSelected(z);
                textView0.announceForAccessibility(this.getString((z ? string.cd_picker_event_selected : string.cd_picker_event_unselected)));
            }
        }
    }

    private final void showMaxCountOver(int v, int v1) {
        String s = this.getString(v, new Object[]{v1});
        A.checkNotNullExpressionValue(s, "getString(...)");
        this.showToast(s);
    }

    private final void showToast(String s) {
        Toast.makeText(this.getContext(), s, 0).show();
    }

    private final void toggleAttachState(int v) {
        if(v > 0) {
            KphotopickerFragmentPhotoPreviewBinding kphotopickerFragmentPhotoPreviewBinding0 = this.binding;
            if(kphotopickerFragmentPhotoPreviewBinding0 != null) {
                TextView textView0 = kphotopickerFragmentPhotoPreviewBinding0.attachPhotoButton;
                if(textView0 != null) {
                    textView0.setAlpha(1.0f);
                    textView0.setEnabled(true);
                }
            }
            KphotopickerFragmentPhotoPreviewBinding kphotopickerFragmentPhotoPreviewBinding1 = this.binding;
            if(kphotopickerFragmentPhotoPreviewBinding1 != null) {
                TextView textView1 = kphotopickerFragmentPhotoPreviewBinding1.attachCount;
                if(textView1 != null) {
                    textView1.setText(String.valueOf(v));
                    ContentDescriptionKt.setContentDescriptionWith(textView1, string.cd_selected_count, new Object[]{v});
                }
            }
        }
        else {
            KphotopickerFragmentPhotoPreviewBinding kphotopickerFragmentPhotoPreviewBinding2 = this.binding;
            if(kphotopickerFragmentPhotoPreviewBinding2 != null) {
                TextView textView2 = kphotopickerFragmentPhotoPreviewBinding2.attachPhotoButton;
                if(textView2 != null) {
                    textView2.setAlpha(0.3f);
                    TextView textView3 = this.binding == null ? null : this.binding.attachPhotoButton;
                    if(textView3 != null) {
                        textView3.setEnabled(false);
                    }
                }
            }
            KphotopickerFragmentPhotoPreviewBinding kphotopickerFragmentPhotoPreviewBinding3 = this.binding;
            if(kphotopickerFragmentPhotoPreviewBinding3 != null) {
                TextView textView4 = kphotopickerFragmentPhotoPreviewBinding3.attachCount;
                if(textView4 != null) {
                    textView4.setText("");
                    ContentDescriptionKt.setContentDescriptionWith(textView4, string.cd_selected_count, new Object[]{v});
                }
            }
        }
    }

    private final void togglePreviewLayout() {
        KphotopickerFragmentPhotoPreviewBinding kphotopickerFragmentPhotoPreviewBinding0 = this.binding;
        if(kphotopickerFragmentPhotoPreviewBinding0 != null) {
            ViewPager viewPager0 = kphotopickerFragmentPhotoPreviewBinding0.previewViewpager;
            if(viewPager0 != null) {
                viewPager0.setSelected(!viewPager0.isSelected());
                if(viewPager0.isSelected()) {
                    viewPager0.setBackgroundColor(0xFF000000);
                }
                else {
                    viewPager0.setBackgroundColor(-1);
                }
                TextView textView0 = null;
                RelativeLayout relativeLayout0 = this.binding == null ? null : this.binding.layoutNavigation;
                int v = 8;
                if(relativeLayout0 != null) {
                    relativeLayout0.setVisibility((viewPager0.isSelected() ? 8 : 0));
                }
                RelativeLayout relativeLayout1 = this.binding == null ? null : this.binding.layoutBottomBar;
                if(relativeLayout1 != null) {
                    relativeLayout1.setVisibility((viewPager0.isSelected() || GalleryPicker.INSTANCE.getPhotoEditor$kphotopicker_release() == null ? 8 : 0));
                }
                KphotopickerFragmentPhotoPreviewBinding kphotopickerFragmentPhotoPreviewBinding1 = this.binding;
                if(kphotopickerFragmentPhotoPreviewBinding1 != null) {
                    textView0 = kphotopickerFragmentPhotoPreviewBinding1.selectedIndex;
                }
                if(textView0 != null) {
                    if(!viewPager0.isSelected()) {
                        v = 0;
                    }
                    textView0.setVisibility(v);
                }
            }
        }
    }

    private final void updateSelectIndex(int v) {
        String s;
        KphotopickerFragmentPhotoPreviewBinding kphotopickerFragmentPhotoPreviewBinding0 = this.binding;
        if(kphotopickerFragmentPhotoPreviewBinding0 != null) {
            TextView textView0 = kphotopickerFragmentPhotoPreviewBinding0.photoIndex;
            if(textView0 != null) {
                textView0.setText(v + 1 + " / " + this.mediaItemTotalCount);
                ContentDescriptionKt.setContentDescriptionWith(textView0, string.cd_picker_item_count, new Object[]{((int)(v + 1)), this.mediaItemTotalCount});
            }
        }
        MediaItem mediaItem0 = this.previewPagerAdapter.getMediaItem(v);
        if(mediaItem0 == null) {
            return;
        }
        PickerViewModel pickerViewModel0 = this.pickerViewModel;
        PickerViewModel pickerViewModel1 = null;
        if(pickerViewModel0 == null) {
            A.throwUninitializedPropertyAccessException("pickerViewModel");
            pickerViewModel0 = null;
        }
        boolean z = pickerViewModel0.isSelectedMedia(mediaItem0);
        KphotopickerFragmentPhotoPreviewBinding kphotopickerFragmentPhotoPreviewBinding1 = this.binding;
        if(kphotopickerFragmentPhotoPreviewBinding1 != null) {
            TextView textView1 = kphotopickerFragmentPhotoPreviewBinding1.selectedIndex;
            if(textView1 != null) {
                textView1.setSelected(z);
                if(z) {
                    PickerViewModel pickerViewModel2 = this.pickerViewModel;
                    if(pickerViewModel2 == null) {
                        A.throwUninitializedPropertyAccessException("pickerViewModel");
                        pickerViewModel2 = null;
                    }
                    if(pickerViewModel2.isSinglePick()) {
                        s = "";
                    }
                    else {
                        PickerViewModel pickerViewModel3 = this.pickerViewModel;
                        if(pickerViewModel3 == null) {
                            A.throwUninitializedPropertyAccessException("pickerViewModel");
                            pickerViewModel3 = null;
                        }
                        s = String.valueOf(pickerViewModel3.getSelectionNo(mediaItem0));
                    }
                }
                else {
                    s = "";
                }
                textView1.setText(s);
            }
        }
        ImageView imageView0 = this.binding == null ? null : this.binding.editButton;
        if(imageView0 != null) {
            imageView0.setVisibility((mediaItem0 instanceof Photo ? 0 : 8));
        }
        KphotopickerFragmentPhotoPreviewBinding kphotopickerFragmentPhotoPreviewBinding2 = this.binding;
        if(kphotopickerFragmentPhotoPreviewBinding2 != null) {
            LinearLayout linearLayout0 = kphotopickerFragmentPhotoPreviewBinding2.selectedIndexWrapper;
            if(linearLayout0 != null) {
                if(z) {
                    int v1 = mediaItem0 instanceof Photo ? string.cd_photo_selected : string.cd_video_selected;
                    PickerViewModel pickerViewModel4 = this.pickerViewModel;
                    if(pickerViewModel4 == null) {
                        A.throwUninitializedPropertyAccessException("pickerViewModel");
                    }
                    else {
                        pickerViewModel1 = pickerViewModel4;
                    }
                    Integer integer0 = pickerViewModel1.getSelectionNo(mediaItem0);
                    long v2 = mediaItem0.getDataTaken();
                    ContentDescriptionKt.setContentDescriptionWith(linearLayout0, v1, new Object[]{integer0, DateTimeUtil.INSTANCE.getDateTimeWithTimeStamp(v2)});
                }
                else {
                    int v3 = mediaItem0 instanceof Photo ? string.cd_photo_unselected : string.cd_video_unselected;
                    long v4 = mediaItem0.getDataTaken();
                    ContentDescriptionKt.setContentDescriptionWith(linearLayout0, v3, new Object[]{DateTimeUtil.INSTANCE.getDateTimeWithTimeStamp(v4)});
                }
                ContentDescriptionKt.applyAccessibilityInfo$default(linearLayout0, G.getOrCreateKotlinClass(Button.class), null, ((int)(z ? string.cd_unselect : string.cd_select)), null, 10, null);
            }
        }
    }
}

