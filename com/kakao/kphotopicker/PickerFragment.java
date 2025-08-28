package com.kakao.kphotopicker;

import U7.a;
import U7.p;
import X4.b;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View.OnKeyListener;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.fragment.app.J;
import androidx.fragment.app.O;
import androidx.lifecycle.F;
import androidx.lifecycle.N0;
import androidx.recyclerview.widget.C1;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.Y0;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.s;
import com.futuremind.fastscroll.FastScroller;
import com.kakao.kphotopicker.databinding.KphotopickerFragmentPhotoPickerBinding;
import com.kakao.kphotopicker.fastscroller.MediaScrollerViewProvider;
import com.kakao.kphotopicker.picker.Folder;
import com.kakao.kphotopicker.picker.MediaItem.Photo;
import com.kakao.kphotopicker.picker.MediaItem.Video;
import com.kakao.kphotopicker.picker.MediaItem;
import com.kakao.kphotopicker.picker.folder.FolderAdapter;
import com.kakao.kphotopicker.picker.item.PickerAdapter;
import com.kakao.kphotopicker.picker.permission.MediaPermissionActionAdapter;
import com.kakao.kphotopicker.picker.selected.SelectedItemAdapter;
import com.kakao.kphotopicker.util.MediaPermissionState;
import com.kakao.kphotopicker.util.UIUtil;
import com.kakao.kphotopicker.widget.ContentDescriptionKt;
import com.kakao.kphotopicker.widget.SimpleDividerItemDecoration;
import com.kakao.kphotopicker.widget.SpacesItemDecoration;
import com.kakao.kphotopicker.widget.dragselection.DragSelectReceiver;
import com.kakao.kphotopicker.widget.dragselection.DragSelectTouchListener;
import com.kakao.kphotopicker.widget.dragselection.ExtensionsKt;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kotlin.n;

@Metadata(d1 = {"\u0000\u00A0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0002\b\u000B\n\u0002\u0010\u000E\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00A2\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001A\u00020\u000B2\u0006\u0010\u0006\u001A\u00020\u00052\b\u0010\b\u001A\u0004\u0018\u00010\u00072\b\u0010\n\u001A\u0004\u0018\u00010\tH\u0016\u00A2\u0006\u0004\b\f\u0010\rJ\u000F\u0010\u000F\u001A\u00020\u000EH\u0016\u00A2\u0006\u0004\b\u000F\u0010\u0004J\u0019\u0010\u0010\u001A\u00020\u000E2\b\u0010\n\u001A\u0004\u0018\u00010\tH\u0016\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u001D\u0010\u0015\u001A\u00020\u000E2\u0006\u0010\u0013\u001A\u00020\u00122\u0006\u0010\u0014\u001A\u00020\u0012\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u000F\u0010\u0017\u001A\u00020\u0012H\u0016\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u001F\u0010\u001C\u001A\u00020\u000E2\u0006\u0010\u0019\u001A\u00020\u00122\u0006\u0010\u001B\u001A\u00020\u001AH\u0016\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\r\u0010\u001E\u001A\u00020\u001A\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\u0017\u0010 \u001A\u00020\u001A2\u0006\u0010\u0019\u001A\u00020\u0012H\u0016\u00A2\u0006\u0004\b \u0010!J\u0017\u0010\"\u001A\u00020\u001A2\u0006\u0010\u0019\u001A\u00020\u0012H\u0016\u00A2\u0006\u0004\b\"\u0010!J\u000F\u0010#\u001A\u00020\u000EH\u0002\u00A2\u0006\u0004\b#\u0010\u0004J\u000F\u0010$\u001A\u00020\u000EH\u0002\u00A2\u0006\u0004\b$\u0010\u0004J\u000F\u0010%\u001A\u00020\u000EH\u0002\u00A2\u0006\u0004\b%\u0010\u0004J\u0017\u0010(\u001A\u00020\u000E2\u0006\u0010\'\u001A\u00020&H\u0002\u00A2\u0006\u0004\b(\u0010)J!\u0010,\u001A\u00020\u000E2\u0006\u0010*\u001A\u00020\u001A2\b\b\u0002\u0010+\u001A\u00020\u001AH\u0002\u00A2\u0006\u0004\b,\u0010-J\u0017\u0010/\u001A\u00020\u000E2\u0006\u0010.\u001A\u00020\u001AH\u0002\u00A2\u0006\u0004\b/\u00100J\u0017\u00102\u001A\u00020\u000E2\u0006\u00101\u001A\u00020\u001AH\u0002\u00A2\u0006\u0004\b2\u00100J\'\u00107\u001A\u00020\u000E2\u0006\u00104\u001A\u0002032\u000E\b\u0002\u00106\u001A\b\u0012\u0004\u0012\u00020\u000E05H\u0002\u00A2\u0006\u0004\b7\u00108J\u000F\u0010:\u001A\u000209H\u0002\u00A2\u0006\u0004\b:\u0010;J\u0017\u0010=\u001A\u00020\u000E2\u0006\u0010<\u001A\u00020\u001AH\u0002\u00A2\u0006\u0004\b=\u00100J\u001F\u0010?\u001A\u00020\u000E2\u0006\u0010<\u001A\u00020\u001A2\u0006\u0010>\u001A\u000203H\u0002\u00A2\u0006\u0004\b?\u0010@J\u000F\u0010A\u001A\u000209H\u0002\u00A2\u0006\u0004\bA\u0010;J\u000F\u0010B\u001A\u000209H\u0002\u00A2\u0006\u0004\bB\u0010;J\u000F\u0010C\u001A\u000209H\u0002\u00A2\u0006\u0004\bC\u0010;R\u0018\u0010E\u001A\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010H\u001A\u00020G8\u0002@\u0002X\u0082.\u00A2\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010K\u001A\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bK\u0010LR\u001B\u0010R\u001A\u00020M8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\bN\u0010O\u001A\u0004\bP\u0010QR\u001B\u0010W\u001A\u00020S8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\bT\u0010O\u001A\u0004\bU\u0010VR\u001B\u0010\\\u001A\u00020X8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\bY\u0010O\u001A\u0004\bZ\u0010[R\u001B\u0010a\u001A\u00020]8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b^\u0010O\u001A\u0004\b_\u0010`R\u001D\u0010f\u001A\u0004\u0018\u00010b8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\bc\u0010O\u001A\u0004\bd\u0010eR\u0014\u0010i\u001A\u00020D8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\bg\u0010hR\u0014\u0010j\u001A\u00020\u001A8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\bj\u0010\u001F\u00A8\u0006k"}, d2 = {"Lcom/kakao/kphotopicker/PickerFragment;", "Landroidx/fragment/app/J;", "Lcom/kakao/kphotopicker/widget/dragselection/DragSelectReceiver;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lkotlin/L;", "onDestroyView", "onActivityCreated", "(Landroid/os/Bundle;)V", "", "strRes", "maxCount", "showMaxCountOver", "(II)V", "getItemCount", "()I", "index", "", "selected", "setSelected", "(IZ)V", "checkIsEnableGroupImage", "()Z", "isSelected", "(I)Z", "isIndexSelectable", "initViews", "initViewModelObserve", "initSinglePickView", "", "message", "showToast", "(Ljava/lang/String;)V", "isShow", "hideSelectedLayout", "toggleAttachState", "(ZZ)V", "isOpen", "slideAnimation", "(Z)V", "showPicker", "toggleLayer", "Lcom/kakao/kphotopicker/picker/MediaItem;", "item", "Lkotlin/Function0;", "onSuccess", "addMedia", "(Lcom/kakao/kphotopicker/picker/MediaItem;LU7/a;)V", "Lcom/kakao/kphotopicker/ItemClickListener;", "pickPhotoListener", "()Lcom/kakao/kphotopicker/ItemClickListener;", "toSelection", "renderSelectState", "media", "clickEvent", "(ZLcom/kakao/kphotopicker/picker/MediaItem;)V", "pickCameraListener", "selectedItemClickListener", "folderClickListener", "Lcom/kakao/kphotopicker/databinding/KphotopickerFragmentPhotoPickerBinding;", "_binding", "Lcom/kakao/kphotopicker/databinding/KphotopickerFragmentPhotoPickerBinding;", "Lcom/kakao/kphotopicker/PickerViewModel;", "pickerViewModel", "Lcom/kakao/kphotopicker/PickerViewModel;", "Landroid/widget/Toast;", "toast", "Landroid/widget/Toast;", "Lcom/kakao/kphotopicker/picker/item/PickerAdapter;", "pickerAdapter$delegate", "Lkotlin/l;", "getPickerAdapter", "()Lcom/kakao/kphotopicker/picker/item/PickerAdapter;", "pickerAdapter", "Lcom/kakao/kphotopicker/picker/selected/SelectedItemAdapter;", "selectedItemAdapter$delegate", "getSelectedItemAdapter", "()Lcom/kakao/kphotopicker/picker/selected/SelectedItemAdapter;", "selectedItemAdapter", "Lcom/kakao/kphotopicker/picker/folder/FolderAdapter;", "folderAdapter$delegate", "getFolderAdapter", "()Lcom/kakao/kphotopicker/picker/folder/FolderAdapter;", "folderAdapter", "Lcom/kakao/kphotopicker/picker/permission/MediaPermissionActionAdapter;", "mediaPermissionActionAdapter$delegate", "getMediaPermissionActionAdapter", "()Lcom/kakao/kphotopicker/picker/permission/MediaPermissionActionAdapter;", "mediaPermissionActionAdapter", "Lcom/kakao/kphotopicker/widget/dragselection/DragSelectTouchListener;", "dragSelectTouchListener$delegate", "getDragSelectTouchListener", "()Lcom/kakao/kphotopicker/widget/dragselection/DragSelectTouchListener;", "dragSelectTouchListener", "getBinding", "()Lcom/kakao/kphotopicker/databinding/KphotopickerFragmentPhotoPickerBinding;", "binding", "isEnableImageGrid", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class PickerFragment extends J implements DragSelectReceiver {
    private KphotopickerFragmentPhotoPickerBinding _binding;
    private final l dragSelectTouchListener$delegate;
    private final l folderAdapter$delegate;
    private final l mediaPermissionActionAdapter$delegate;
    private final l pickerAdapter$delegate;
    private PickerViewModel pickerViewModel;
    private final l selectedItemAdapter$delegate;
    private Toast toast;

    public PickerFragment() {
        super();
        this.pickerAdapter$delegate = n.lazy(new a() {
            {
                PickerFragment.this = pickerFragment0;
                super(0);
            }

            public final PickerAdapter invoke() {
                PickerViewModel pickerViewModel0 = PickerFragment.access$getPickerViewModel$p(PickerFragment.this);
                if(pickerViewModel0 == null) {
                    A.throwUninitializedPropertyAccessException("pickerViewModel");
                    pickerViewModel0 = null;
                }
                return new PickerAdapter(pickerViewModel0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.selectedItemAdapter$delegate = n.lazy(new a() {
            {
                PickerFragment.this = pickerFragment0;
                super(0);
            }

            public final SelectedItemAdapter invoke() {
                Context context0 = PickerFragment.this.requireContext();
                A.checkNotNullExpressionValue(context0, "requireContext(...)");
                return new SelectedItemAdapter(context0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.folderAdapter$delegate = n.lazy(new a() {
            {
                PickerFragment.this = pickerFragment0;
                super(0);
            }

            public final FolderAdapter invoke() {
                PickerViewModel pickerViewModel0 = PickerFragment.access$getPickerViewModel$p(PickerFragment.this);
                if(pickerViewModel0 == null) {
                    A.throwUninitializedPropertyAccessException("pickerViewModel");
                    pickerViewModel0 = null;
                }
                return new FolderAdapter(pickerViewModel0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.mediaPermissionActionAdapter$delegate = n.lazy(new a() {
            {
                PickerFragment.this = pickerFragment0;
                super(0);
            }

            public final MediaPermissionActionAdapter invoke() {
                PickerViewModel pickerViewModel0 = PickerFragment.access$getPickerViewModel$p(PickerFragment.this);
                if(pickerViewModel0 == null) {
                    A.throwUninitializedPropertyAccessException("pickerViewModel");
                    pickerViewModel0 = null;
                }
                return new MediaPermissionActionAdapter(pickerViewModel0.getGalleryType(), new a() {
                    {
                        PickerFragment.this = pickerFragment0;
                        super(0);
                    }

                    public final Activity invoke() {
                        Activity activity0 = PickerFragment.this.requireActivity();
                        A.checkNotNullExpressionValue(activity0, "requireActivity(...)");
                        return activity0;
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                });
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.dragSelectTouchListener$delegate = n.lazy(new a() {
            {
                PickerFragment.this = pickerFragment0;
                super(0);
            }

            public final DragSelectTouchListener invoke() {
                Context context0 = PickerFragment.this.getContext();
                if(context0 != null) {
                    com.kakao.kphotopicker.PickerFragment.dragSelectTouchListener.2.1.1 pickerFragment$dragSelectTouchListener$2$1$10 = new U7.l(PickerFragment.this) {
                        final Context $it;

                        {
                            this.$it = context0;
                            PickerFragment.this = pickerFragment0;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((DragSelectTouchListener)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(DragSelectTouchListener dragSelectTouchListener0) {
                            A.checkNotNullParameter(dragSelectTouchListener0, "$this$create");
                            A.checkNotNullExpressionValue(this.$it, "$it");
                            dragSelectTouchListener0.setHotspotHeight(ExtensionsKt.dimen(this.$it, dimen.picker_image_item_size));
                            dragSelectTouchListener0.setDragEndListener(new a() {
                                {
                                    PickerFragment.this = pickerFragment0;
                                    super(0);
                                }

                                @Override  // U7.a
                                public Object invoke() {
                                    this.invoke();
                                    return L.INSTANCE;
                                }

                                public final void invoke() {
                                    PickerViewModel pickerViewModel0 = PickerFragment.access$getPickerViewModel$p(PickerFragment.this);
                                    PickerViewModel pickerViewModel1 = null;
                                    if(pickerViewModel0 == null) {
                                        A.throwUninitializedPropertyAccessException("pickerViewModel");
                                        pickerViewModel0 = null;
                                    }
                                    if(A.areEqual(pickerViewModel0.isShowSelectedView().getValue(), Boolean.TRUE)) {
                                        PickerFragment pickerFragment0 = PickerFragment.this;
                                        PickerViewModel pickerViewModel2 = PickerFragment.access$getPickerViewModel$p(pickerFragment0);
                                        if(pickerViewModel2 == null) {
                                            A.throwUninitializedPropertyAccessException("pickerViewModel");
                                        }
                                        else {
                                            pickerViewModel1 = pickerViewModel2;
                                        }
                                        PickerFragment.access$toggleAttachState(pickerFragment0, true, pickerViewModel1.isSinglePick());
                                    }
                                }
                            });
                        }
                    };
                    return DragSelectTouchListener.Companion.create(PickerFragment.this, pickerFragment$dragSelectTouchListener$2$1$10);
                }
                return null;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
    }

    public static final void access$toggleAttachState(PickerFragment pickerFragment0, boolean z, boolean z1) {
        pickerFragment0.toggleAttachState(z, z1);
    }

    private final void addMedia(MediaItem mediaItem0, a a0) {
        PickerViewModel pickerViewModel0 = this.pickerViewModel;
        if(pickerViewModel0 == null) {
            A.throwUninitializedPropertyAccessException("pickerViewModel");
            pickerViewModel0 = null;
        }
        pickerViewModel0.addMediaItem(mediaItem0, new p(this) {
            final MediaItem $item;

            {
                this.$item = mediaItem0;
                PickerFragment.this = pickerFragment0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((Number)object0).intValue(), ((Number)object1).longValue());
                return L.INSTANCE;
            }

            public final void invoke(int v, long v1) {
                MediaItem mediaItem0 = this.$item;
                if(mediaItem0 instanceof Photo) {
                    String s = PickerFragment.this.getString(v, new Object[]{v1});
                    A.checkNotNullExpressionValue(s, "getString(...)");
                    PickerFragment.this.showToast(s);
                    return;
                }
                if(mediaItem0 instanceof Video) {
                    String s1 = PickerFragment.this.getString(v, new Object[]{v1});
                    A.checkNotNullExpressionValue(s1, "getString(...)");
                    String s2 = PickerFragment.this.getString(string.toast_video_size_reach_limited, new Object[]{s1});
                    A.checkNotNullExpressionValue(s2, "getString(...)");
                    PickerFragment.this.showToast(s2);
                }
            }
        }, new a() {
            {
                PickerFragment.this = pickerFragment0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                DragSelectTouchListener dragSelectTouchListener0 = PickerFragment.this.getDragSelectTouchListener();
                if(dragSelectTouchListener0 != null && !dragSelectTouchListener0.isNowDragging() == 1) {
                    PickerViewModel pickerViewModel0 = PickerFragment.this.pickerViewModel;
                    if(pickerViewModel0 == null) {
                        A.throwUninitializedPropertyAccessException("pickerViewModel");
                        pickerViewModel0 = null;
                    }
                    pickerViewModel0.requestCountOverMessage(new p() {
                        {
                            PickerFragment.this = pickerFragment0;
                            super(2);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            this.invoke(((Number)object0).intValue(), ((Number)object1).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(int v, int v1) {
                            PickerFragment.this.showMaxCountOver(v, v1);
                        }
                    });
                }
            }
        }, a0);
    }

    public static void addMedia$default(PickerFragment pickerFragment0, MediaItem mediaItem0, a a0, int v, Object object0) {
        if((v & 2) != 0) {
            a0 = com.kakao.kphotopicker.PickerFragment.addMedia.1.INSTANCE;
        }
        pickerFragment0.addMedia(mediaItem0, a0);

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kphotopicker.PickerFragment.addMedia.1 extends Lambda implements a {
            public static final com.kakao.kphotopicker.PickerFragment.addMedia.1 INSTANCE;

            static {
                com.kakao.kphotopicker.PickerFragment.addMedia.1.INSTANCE = new com.kakao.kphotopicker.PickerFragment.addMedia.1();
            }

            public com.kakao.kphotopicker.PickerFragment.addMedia.1() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }

    }

    public final boolean checkIsEnableGroupImage() {
        PickerViewModel pickerViewModel0 = this.pickerViewModel;
        if(pickerViewModel0 == null) {
            A.throwUninitializedPropertyAccessException("pickerViewModel");
            pickerViewModel0 = null;
        }
        if(pickerViewModel0.selectedItemCount() >= 14 && this.getBinding().group.isChecked()) {
            Toast.makeText(this.requireActivity(), this.getString(string.ke_group_max_count, new Object[]{"14"}), 0).show();
        }
        AppCompatCheckBox appCompatCheckBox0 = this.getBinding().group;
        int v = this.getSelectedItemAdapter().getItemCount();
        appCompatCheckBox0.setEnabled(2 <= v && v < 15);
        if(!this.getBinding().group.isEnabled()) {
            this.getBinding().group.setChecked(false);
        }
        return this.getBinding().group.isChecked();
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
        PickerViewModel.clickEvent$default(pickerViewModel0, s, null, 2, null);
    }

    private final ItemClickListener folderClickListener() {
        return new ItemClickListener() {
            {
                PickerFragment.this = pickerFragment0;
                super();
            }

            @Override  // com.kakao.kphotopicker.ItemClickListener
            public void click(int v, int v1) {
                PickerViewModel pickerViewModel0 = PickerFragment.this.pickerViewModel;
                if(pickerViewModel0 == null) {
                    A.throwUninitializedPropertyAccessException("pickerViewModel");
                    pickerViewModel0 = null;
                }
                pickerViewModel0.changeFolder(PickerFragment.this.getFolderAdapter().getFolder(v1));
            }
        };
    }

    public static void g(PickerFragment pickerFragment0, CompoundButton compoundButton0, boolean z) {
        PickerFragment.initViews$lambda$13(pickerFragment0, compoundButton0, z);
    }

    private final KphotopickerFragmentPhotoPickerBinding getBinding() {
        KphotopickerFragmentPhotoPickerBinding kphotopickerFragmentPhotoPickerBinding0 = this._binding;
        A.checkNotNull(kphotopickerFragmentPhotoPickerBinding0);
        return kphotopickerFragmentPhotoPickerBinding0;
    }

    private final DragSelectTouchListener getDragSelectTouchListener() {
        return (DragSelectTouchListener)this.dragSelectTouchListener$delegate.getValue();
    }

    private final FolderAdapter getFolderAdapter() {
        return (FolderAdapter)this.folderAdapter$delegate.getValue();
    }

    @Override  // com.kakao.kphotopicker.widget.dragselection.DragSelectReceiver
    public int getItemCount() {
        return this.getPickerAdapter().getItemCount();
    }

    private final MediaPermissionActionAdapter getMediaPermissionActionAdapter() {
        return (MediaPermissionActionAdapter)this.mediaPermissionActionAdapter$delegate.getValue();
    }

    private final PickerAdapter getPickerAdapter() {
        return (PickerAdapter)this.pickerAdapter$delegate.getValue();
    }

    private final SelectedItemAdapter getSelectedItemAdapter() {
        return (SelectedItemAdapter)this.selectedItemAdapter$delegate.getValue();
    }

    private final void initSinglePickView() {
        PickerViewModel pickerViewModel0 = this.pickerViewModel;
        if(pickerViewModel0 == null) {
            A.throwUninitializedPropertyAccessException("pickerViewModel");
            pickerViewModel0 = null;
        }
        if(pickerViewModel0.isSinglePick()) {
            this.getBinding().attachCount.setVisibility(8);
        }
    }

    private final void initViewModelObserve() {
        PickerViewModel pickerViewModel0 = this.pickerViewModel;
        if(pickerViewModel0 == null) {
            A.throwUninitializedPropertyAccessException("pickerViewModel");
            pickerViewModel0 = null;
        }
        pickerViewModel0.getFolderItemList().observe(this.getViewLifecycleOwner(), new e(this, 3));
        F f0 = this.getViewLifecycleOwner();
        A.checkNotNullExpressionValue(f0, "getViewLifecycleOwner(...)");
        pickerViewModel0.getFolderChangedEvent().observe(f0, new e(this, 4));
        pickerViewModel0.getMediaItemList().observe(this.getViewLifecycleOwner(), new e(this, 5));
        pickerViewModel0.getSelectedItemCount().observe(this.getViewLifecycleOwner(), new e(this, 6));
        pickerViewModel0.isShowSelectedView().observe(this.getViewLifecycleOwner(), new d(0, this, pickerViewModel0));
        pickerViewModel0.getSelectedMediaList().observe(this.getViewLifecycleOwner(), new d(1, this, pickerViewModel0));
        F f1 = this.getViewLifecycleOwner();
        A.checkNotNullExpressionValue(f1, "getViewLifecycleOwner(...)");
        pickerViewModel0.getMediaItemUpdateEvent().observe(f1, new e(this, 0));
        pickerViewModel0.getCurrentFolder().observe(this.getViewLifecycleOwner(), new e(this, 1));
        pickerViewModel0.getEditButtonEnable().observe(this.getViewLifecycleOwner(), new e(this, 2));
        pickerViewModel0.getMediaPermissionState().observe(this.getViewLifecycleOwner(), new PickerFragmentKt.sam.androidx_lifecycle_Observer.0(new U7.l() {
            {
                PickerFragment.this = pickerFragment0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((MediaPermissionState)object0));
                return L.INSTANCE;
            }

            public final void invoke(MediaPermissionState mediaPermissionState0) {
                RecyclerView recyclerView0 = PickerFragment.this.getBinding().kePickerPhotos;
                s s0 = mediaPermissionState0.isPartiallyGranted() ? new s(new Q0[]{PickerFragment.this.getPickerAdapter(), PickerFragment.this.getMediaPermissionActionAdapter()}) : PickerFragment.this.getPickerAdapter();
                recyclerView0.setAdapter(s0);
            }
        }));
    }

    private static final void initViewModelObserve$lambda$23$lambda$14(PickerFragment pickerFragment0, List list0) {
        A.checkNotNullParameter(pickerFragment0, "this$0");
        pickerFragment0.getFolderAdapter().notifyDataSetChanged();
    }

    private static final void initViewModelObserve$lambda$23$lambda$15(PickerFragment pickerFragment0, Void void0) {
        A.checkNotNullParameter(pickerFragment0, "this$0");
        pickerFragment0.getBinding().keFolderLoading.setVisibility(0);
        pickerFragment0.getBinding().kePickerPhotos.scrollToPosition(0);
    }

    private static final void initViewModelObserve$lambda$23$lambda$16(PickerFragment pickerFragment0, List list0) {
        A.checkNotNullParameter(pickerFragment0, "this$0");
        pickerFragment0.getPickerAdapter().updateData();
        int v = 8;
        pickerFragment0.getBinding().keFolderLoading.setVisibility(8);
        FastScroller fastScroller0 = pickerFragment0.getBinding().fastScroll;
        if(list0.size() > 200) {
            v = 0;
        }
        fastScroller0.setVisibility(v);
    }

    private static final void initViewModelObserve$lambda$23$lambda$17(PickerFragment pickerFragment0, Integer integer0) {
        A.checkNotNullParameter(pickerFragment0, "this$0");
        TextView textView0 = pickerFragment0.getBinding().attachCount;
        A.checkNotNull(integer0);
        textView0.setText((((int)integer0) <= 0 ? "" : String.valueOf(integer0)));
        KphotopickerFragmentPhotoPickerBinding kphotopickerFragmentPhotoPickerBinding0 = pickerFragment0.getBinding();
        A.checkNotNullExpressionValue(kphotopickerFragmentPhotoPickerBinding0.attachCount, "attachCount");
        ContentDescriptionKt.setContentDescriptionWith(kphotopickerFragmentPhotoPickerBinding0.attachCount, string.cd_selected_count, new Object[]{integer0});
    }

    private static final void initViewModelObserve$lambda$23$lambda$18(PickerFragment pickerFragment0, PickerViewModel pickerViewModel0, Boolean boolean0) {
        A.checkNotNullParameter(pickerFragment0, "this$0");
        A.checkNotNullParameter(pickerViewModel0, "$this_with");
        DragSelectTouchListener dragSelectTouchListener0 = pickerFragment0.getDragSelectTouchListener();
        if(dragSelectTouchListener0 != null && !dragSelectTouchListener0.isNowDragging() == 1) {
            A.checkNotNull(boolean0);
            pickerFragment0.toggleAttachState(boolean0.booleanValue(), pickerViewModel0.isSinglePick());
        }
    }

    private static final void initViewModelObserve$lambda$23$lambda$19(PickerFragment pickerFragment0, PickerViewModel pickerViewModel0, List list0) {
        A.checkNotNullParameter(pickerFragment0, "this$0");
        A.checkNotNullParameter(pickerViewModel0, "$this_with");
        SelectedItemAdapter selectedItemAdapter0 = pickerFragment0.getSelectedItemAdapter();
        A.checkNotNull(list0);
        selectedItemAdapter0.setData(list0);
        pickerViewModel0.setHasGroupImage(pickerFragment0.checkIsEnableGroupImage());
    }

    private static final void initViewModelObserve$lambda$23$lambda$20(PickerFragment pickerFragment0, Void void0) {
        A.checkNotNullParameter(pickerFragment0, "this$0");
        pickerFragment0.getSelectedItemAdapter().notifyDataSetChanged();
        pickerFragment0.getPickerAdapter().notifyDataSetChanged();
    }

    private static final void initViewModelObserve$lambda$23$lambda$21(PickerFragment pickerFragment0, Folder folder0) {
        A.checkNotNullParameter(pickerFragment0, "this$0");
        String s = folder0.isAllItemsFolder() ? pickerFragment0.getResources().getString(string.picker_all_view) : folder0.getBucketName();
        pickerFragment0.getBinding().currentFolder.setText(s);
        pickerFragment0.toggleLayer(true);
    }

    private static final void initViewModelObserve$lambda$23$lambda$22(PickerFragment pickerFragment0, Boolean boolean0) {
        A.checkNotNullParameter(pickerFragment0, "this$0");
        KphotopickerFragmentPhotoPickerBinding kphotopickerFragmentPhotoPickerBinding0 = pickerFragment0.getBinding();
        A.checkNotNull(boolean0);
        kphotopickerFragmentPhotoPickerBinding0.edit.setEnabled(boolean0.booleanValue());
    }

    private final void initViews() {
        View view0 = this.getView();
        boolean z = true;
        if(view0 != null) {
            view0.setFocusableInTouchMode(true);
            view0.requestFocus();
            view0.setOnKeyListener(new View.OnKeyListener() {
                {
                    PickerFragment.this = pickerFragment0;
                    super();
                }

                @Override  // android.view.View$OnKeyListener
                public boolean onKey(View view0, int v, KeyEvent keyEvent0) {
                    if(v == 4 && PickerFragment.this.getBinding().layoutFolder.getVisibility() == 0) {
                        PickerFragment.this.toggleLayer(true);
                        return true;
                    }
                    return false;
                }
            });
        }
        KphotopickerFragmentPhotoPickerBinding kphotopickerFragmentPhotoPickerBinding0 = this.getBinding();
        A.checkNotNull(kphotopickerFragmentPhotoPickerBinding0.layoutCurrentFolder);
        Class class0 = Button.class;
        kotlin.reflect.d d0 = G.getOrCreateKotlinClass(class0);
        ContentDescriptionKt.applyAccessibilityInfo$default(kphotopickerFragmentPhotoPickerBinding0.layoutCurrentFolder, d0, null, null, null, 14, null);
        c c0 = new c(this, 0);
        kphotopickerFragmentPhotoPickerBinding0.layoutCurrentFolder.setOnClickListener(c0);
        KphotopickerFragmentPhotoPickerBinding kphotopickerFragmentPhotoPickerBinding1 = this.getBinding();
        LinearLayoutManager linearLayoutManager0 = new LinearLayoutManager(kphotopickerFragmentPhotoPickerBinding1.keFolder.getContext());
        kphotopickerFragmentPhotoPickerBinding1.keFolder.setLayoutManager(linearLayoutManager0);
        Context context0 = kphotopickerFragmentPhotoPickerBinding1.keFolder.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        SimpleDividerItemDecoration simpleDividerItemDecoration0 = new SimpleDividerItemDecoration(context0, 0, 0, 6, null);
        kphotopickerFragmentPhotoPickerBinding1.keFolder.addItemDecoration(simpleDividerItemDecoration0);
        FolderAdapter folderAdapter0 = this.getFolderAdapter();
        kphotopickerFragmentPhotoPickerBinding1.keFolder.setAdapter(folderAdapter0);
        this.getFolderAdapter().setItemClickListener(this.folderClickListener());
        KphotopickerFragmentPhotoPickerBinding kphotopickerFragmentPhotoPickerBinding2 = this.getBinding();
        int v = 0;
        LinearLayoutManager linearLayoutManager1 = new LinearLayoutManager(kphotopickerFragmentPhotoPickerBinding2.kePickerSelected.getContext(), 0, false);
        kphotopickerFragmentPhotoPickerBinding2.kePickerSelected.setLayoutManager(linearLayoutManager1);
        SelectedItemAdapter selectedItemAdapter0 = this.getSelectedItemAdapter();
        kphotopickerFragmentPhotoPickerBinding2.kePickerSelected.setAdapter(selectedItemAdapter0);
        RecyclerView recyclerView0 = this.getBinding().kePickerPhotos;
        int v1 = recyclerView0.getContext().getResources().getInteger(integer.picker_photo_span_count);
        GridLayoutManager gridLayoutManager0 = new GridLayoutManager(recyclerView0.getContext(), v1);
        gridLayoutManager0.setSpanSizeLookup(new c0(v1) {
            final int $spanCount;
            final RecyclerView $this_apply;

            {
                this.$this_apply = recyclerView0;
                this.$spanCount = v;
                super();
            }

            @Override  // androidx.recyclerview.widget.c0
            public int getSpanSize(int v) {
                Q0 q00 = this.$this_apply.getAdapter();
                if(q00 instanceof s) {
                    int v1 = ((s)q00).getItemCount();
                    return v >= ((s)q00).getItemCount() || v1 - 2 > v ? 1 : this.$spanCount;
                }
                return 1;
            }
        });
        recyclerView0.setLayoutManager(gridLayoutManager0);
        Y0 y00 = recyclerView0.getItemAnimator();
        C1 c10 = y00 instanceof C1 ? ((C1)y00) : null;
        if(c10 != null) {
            c10.setSupportsChangeAnimations(false);
        }
        Context context1 = recyclerView0.getContext();
        A.checkNotNullExpressionValue(context1, "getContext(...)");
        int v2 = UIUtil.INSTANCE.dp2px(context1, 3.0f);
        recyclerView0.addItemDecoration(SpacesItemDecoration.Companion.newInstance(v2, v2, v1));
        KphotopickerFragmentPhotoPickerBinding kphotopickerFragmentPhotoPickerBinding3 = this.getBinding();
        KphotopickerFragmentPhotoPickerBinding kphotopickerFragmentPhotoPickerBinding4 = this.getBinding();
        kphotopickerFragmentPhotoPickerBinding3.fastScroll.setRecyclerView(kphotopickerFragmentPhotoPickerBinding4.kePickerPhotos);
        MediaScrollerViewProvider mediaScrollerViewProvider0 = new MediaScrollerViewProvider();
        kphotopickerFragmentPhotoPickerBinding3.fastScroll.setViewProvider(mediaScrollerViewProvider0);
        KphotopickerFragmentPhotoPickerBinding kphotopickerFragmentPhotoPickerBinding5 = this.getBinding();
        c c1 = new c(this, 1);
        kphotopickerFragmentPhotoPickerBinding5.close.setOnClickListener(c1);
        KphotopickerFragmentPhotoPickerBinding kphotopickerFragmentPhotoPickerBinding6 = this.getBinding();
        A.checkNotNull(kphotopickerFragmentPhotoPickerBinding6.attachPhoto);
        kotlin.reflect.d d1 = G.getOrCreateKotlinClass(class0);
        ContentDescriptionKt.applyAccessibilityInfo$default(kphotopickerFragmentPhotoPickerBinding6.attachPhoto, d1, null, null, null, 14, null);
        c c2 = new c(this, 2);
        kphotopickerFragmentPhotoPickerBinding6.attachPhoto.setOnClickListener(c2);
        ImageView imageView0 = this.getBinding().edit;
        A.checkNotNullExpressionValue(imageView0, "edit");
        imageView0.setVisibility((GalleryPicker.INSTANCE.getPhotoEditor$kphotopicker_release() == null ? 0 : 8));
        KphotopickerFragmentPhotoPickerBinding kphotopickerFragmentPhotoPickerBinding7 = this.getBinding();
        c c3 = new c(this, 3);
        kphotopickerFragmentPhotoPickerBinding7.edit.setOnClickListener(c3);
        this.getPickerAdapter().setItemClickListener(this.pickPhotoListener());
        this.getPickerAdapter().setCameraClickListener(this.pickCameraListener());
        this.getPickerAdapter().setOnLongClickedItem(new U7.l() {
            {
                PickerFragment.this = pickerFragment0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Number)object0).intValue());
                return L.INSTANCE;
            }

            public final void invoke(int v) {
                DragSelectTouchListener dragSelectTouchListener0 = PickerFragment.this.getDragSelectTouchListener();
                if(dragSelectTouchListener0 != null) {
                    dragSelectTouchListener0.setIsActive(true, v);
                }
            }
        });
        this.getSelectedItemAdapter().setItemClickListener(this.selectedItemClickListener());
        DragSelectTouchListener dragSelectTouchListener0 = this.getDragSelectTouchListener();
        if(dragSelectTouchListener0 != null) {
            this.getBinding().kePickerPhotos.addOnItemTouchListener(dragSelectTouchListener0);
        }
        AppCompatCheckBox appCompatCheckBox0 = this.getBinding().group;
        A.checkNotNullExpressionValue(appCompatCheckBox0, "group");
        appCompatCheckBox0.setVisibility((this.isEnableImageGrid() ? 0 : 8));
        KphotopickerFragmentPhotoPickerBinding kphotopickerFragmentPhotoPickerBinding8 = this.getBinding();
        a5.a a0 = new a5.a(this, 1);
        kphotopickerFragmentPhotoPickerBinding8.group.setOnCheckedChangeListener(a0);
        RelativeLayout relativeLayout0 = this.getBinding().kePickerToolbar;
        A.checkNotNullExpressionValue(relativeLayout0, "kePickerToolbar");
        KphotopickerFragmentPhotoPickerBinding kphotopickerFragmentPhotoPickerBinding9 = this.getBinding();
        A.checkNotNullExpressionValue(kphotopickerFragmentPhotoPickerBinding9.edit, "edit");
        if(kphotopickerFragmentPhotoPickerBinding9.edit.getVisibility() != 0) {
            KphotopickerFragmentPhotoPickerBinding kphotopickerFragmentPhotoPickerBinding10 = this.getBinding();
            A.checkNotNullExpressionValue(kphotopickerFragmentPhotoPickerBinding10.group, "group");
            if(kphotopickerFragmentPhotoPickerBinding10.group.getVisibility() != 0) {
                z = false;
            }
        }
        if(!z) {
            v = 8;
        }
        relativeLayout0.setVisibility(v);
        this.initSinglePickView();
    }

    private static final void initViews$lambda$10$lambda$9(PickerFragment pickerFragment0, View view0) {
        A.checkNotNullParameter(pickerFragment0, "this$0");
        PickerViewModel pickerViewModel0 = pickerFragment0.pickerViewModel;
        if(pickerViewModel0 == null) {
            A.throwUninitializedPropertyAccessException("pickerViewModel");
            pickerViewModel0 = null;
        }
        PickerViewModel.requestAttachSelectedMediaList$default(pickerViewModel0, false, 1, null);
        PickerViewModel pickerViewModel1 = pickerFragment0.pickerViewModel;
        if(pickerViewModel1 == null) {
            A.throwUninitializedPropertyAccessException("pickerViewModel");
            pickerViewModel1 = null;
        }
        PickerViewModel.clickEvent$default(pickerViewModel1, "confirm", null, 2, null);
    }

    private static final void initViews$lambda$11(PickerFragment pickerFragment0, View view0) {
        A.checkNotNullParameter(pickerFragment0, "this$0");
        PickerViewModel pickerViewModel0 = pickerFragment0.pickerViewModel;
        if(pickerViewModel0 == null) {
            A.throwUninitializedPropertyAccessException("pickerViewModel");
            pickerViewModel0 = null;
        }
        PickerViewModel.requestPhotoEdit$default(pickerViewModel0, null, 1, null);
        PickerViewModel pickerViewModel1 = pickerFragment0.pickerViewModel;
        if(pickerViewModel1 == null) {
            A.throwUninitializedPropertyAccessException("pickerViewModel");
            pickerViewModel1 = null;
        }
        PickerViewModel.clickEvent$default(pickerViewModel1, "edit-image", null, 2, null);
    }

    private static final void initViews$lambda$13(PickerFragment pickerFragment0, CompoundButton compoundButton0, boolean z) {
        A.checkNotNullParameter(pickerFragment0, "this$0");
        PickerViewModel pickerViewModel0 = pickerFragment0.pickerViewModel;
        if(pickerViewModel0 == null) {
            A.throwUninitializedPropertyAccessException("pickerViewModel");
            pickerViewModel0 = null;
        }
        pickerViewModel0.setHasGroupImage(z);
        PickerViewModel pickerViewModel1 = pickerFragment0.pickerViewModel;
        if(pickerViewModel1 == null) {
            A.throwUninitializedPropertyAccessException("pickerViewModel");
            pickerViewModel1 = null;
        }
        PickerViewModel.clickEvent$default(pickerViewModel1, (z ? "select-groupimage" : "unselect-groupimage"), null, 2, null);
    }

    private static final void initViews$lambda$2$lambda$1(PickerFragment pickerFragment0, View view0) {
        A.checkNotNullParameter(pickerFragment0, "this$0");
        KphotopickerFragmentPhotoPickerBinding kphotopickerFragmentPhotoPickerBinding0 = pickerFragment0.getBinding();
        A.checkNotNullExpressionValue(kphotopickerFragmentPhotoPickerBinding0.layoutFolder, "layoutFolder");
        boolean z = kphotopickerFragmentPhotoPickerBinding0.layoutFolder.getVisibility() == 0;
        pickerFragment0.toggleLayer(z);
        PickerViewModel pickerViewModel0 = pickerFragment0.pickerViewModel;
        if(pickerViewModel0 == null) {
            A.throwUninitializedPropertyAccessException("pickerViewModel");
            pickerViewModel0 = null;
        }
        PickerViewModel.clickEvent$default(pickerViewModel0, (z ? "close-folder" : "open-folder"), null, 2, null);
    }

    private static final void initViews$lambda$8(PickerFragment pickerFragment0, View view0) {
        A.checkNotNullParameter(pickerFragment0, "this$0");
        PickerViewModel pickerViewModel0 = pickerFragment0.pickerViewModel;
        if(pickerViewModel0 == null) {
            A.throwUninitializedPropertyAccessException("pickerViewModel");
            pickerViewModel0 = null;
        }
        PickerViewModel.clickEvent$default(pickerViewModel0, "close", null, 2, null);
        O o0 = pickerFragment0.getActivity();
        if(o0 != null) {
            o0.finish();
        }
    }

    private final boolean isEnableImageGrid() {
        PickerViewModel pickerViewModel0 = this.pickerViewModel;
        if(pickerViewModel0 == null) {
            A.throwUninitializedPropertyAccessException("pickerViewModel");
            pickerViewModel0 = null;
        }
        return pickerViewModel0.getConfig().isEnableImageGrid();
    }

    @Override  // com.kakao.kphotopicker.widget.dragselection.DragSelectReceiver
    public boolean isIndexSelectable(int v) {
        return true;
    }

    @Override  // com.kakao.kphotopicker.widget.dragselection.DragSelectReceiver
    public boolean isSelected(int v) {
        MediaItem mediaItem0 = this.getPickerAdapter().getItem(v);
        if(mediaItem0 != null) {
            PickerViewModel pickerViewModel0 = this.pickerViewModel;
            if(pickerViewModel0 == null) {
                A.throwUninitializedPropertyAccessException("pickerViewModel");
                pickerViewModel0 = null;
            }
            return pickerViewModel0.isSelectedMedia(mediaItem0);
        }
        return false;
    }

    @Override  // androidx.fragment.app.J
    public void onActivityCreated(Bundle bundle0) {
        super.onActivityCreated(bundle0);
        O o0 = this.requireActivity();
        A.checkNotNullExpressionValue(o0, "requireActivity(...)");
        this.pickerViewModel = (PickerViewModel)new N0(o0).get(PickerViewModel.class);
        this.initViews();
        this.initViewModelObserve();
    }

    @Override  // androidx.fragment.app.J
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        this._binding = KphotopickerFragmentPhotoPickerBinding.inflate(layoutInflater0, viewGroup0, false);
        View view0 = this.getBinding().getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // androidx.fragment.app.J
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    private final ItemClickListener pickCameraListener() {
        return new ItemClickListener() {
            {
                PickerFragment.this = pickerFragment0;
                super();
            }

            @Override  // com.kakao.kphotopicker.ItemClickListener
            public void click(int v, int v1) {
                PickerViewModel pickerViewModel0 = PickerFragment.this.pickerViewModel;
                PickerViewModel pickerViewModel1 = null;
                if(pickerViewModel0 == null) {
                    A.throwUninitializedPropertyAccessException("pickerViewModel");
                    pickerViewModel0 = null;
                }
                if(pickerViewModel0.isMaxSelected()) {
                    PickerViewModel pickerViewModel2 = PickerFragment.this.pickerViewModel;
                    if(pickerViewModel2 == null) {
                        A.throwUninitializedPropertyAccessException("pickerViewModel");
                    }
                    else {
                        pickerViewModel1 = pickerViewModel2;
                    }
                    pickerViewModel1.requestCountOverMessage(new p() {
                        {
                            PickerFragment.this = pickerFragment0;
                            super(2);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            this.invoke(((Number)object0).intValue(), ((Number)object1).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(int v, int v1) {
                            PickerFragment.this.showMaxCountOver(v, v1);
                        }
                    });
                    return;
                }
                Context context0 = PickerFragment.this.getContext();
                if(context0 instanceof PhotoPickerActivity) {
                    pickerViewModel1 = (PhotoPickerActivity)context0;
                }
                if(pickerViewModel1 != null) {
                    ((PhotoPickerActivity)pickerViewModel1).onClickCameraIcon();
                }
            }
        };
    }

    private final ItemClickListener pickPhotoListener() {
        return new ItemClickListener() {
            {
                PickerFragment.this = pickerFragment0;
                super();
            }

            @Override  // com.kakao.kphotopicker.ItemClickListener
            public void click(int v, int v1) {
                PickerViewModel pickerViewModel0 = null;
                MediaItem mediaItem0 = PickerFragment.this.getPickerAdapter().getItem(v1);
                if(mediaItem0 == null) {
                    return;
                }
                if(v == id.layer_index) {
                    PickerViewModel pickerViewModel1 = PickerFragment.this.pickerViewModel;
                    if(pickerViewModel1 == null) {
                        A.throwUninitializedPropertyAccessException("pickerViewModel");
                        pickerViewModel1 = null;
                    }
                    boolean z = pickerViewModel1.isSelectedMedia(mediaItem0);
                    if(z) {
                        PickerViewModel pickerViewModel2 = PickerFragment.this.pickerViewModel;
                        if(pickerViewModel2 == null) {
                            A.throwUninitializedPropertyAccessException("pickerViewModel");
                        }
                        else {
                            pickerViewModel0 = pickerViewModel2;
                        }
                        pickerViewModel0.deleteSelectedMedia(mediaItem0);
                        PickerFragment.this.renderSelectState(false);
                    }
                    else {
                        com.kakao.kphotopicker.PickerFragment.pickPhotoListener.1.click.1 pickerFragment$pickPhotoListener$1$click$10 = new a(true) {
                            final boolean $toSelection;

                            {
                                PickerFragment.this = pickerFragment0;
                                this.$toSelection = z;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                this.invoke();
                                return L.INSTANCE;
                            }

                            public final void invoke() {
                                PickerFragment.this.renderSelectState(this.$toSelection);
                            }
                        };
                        PickerFragment.this.addMedia(mediaItem0, pickerFragment$pickPhotoListener$1$click$10);
                    }
                    PickerFragment.this.clickEvent(!z, mediaItem0);
                    return;
                }
                PreviewFragment previewFragment0 = new PreviewFragment();
                Bundle bundle0 = new Bundle();
                bundle0.putInt("PREVIEW_PHOTO_INDEX", v1 - 1);
                previewFragment0.setArguments(bundle0);
                Context context0 = PickerFragment.this.getContext();
                PhotoPickerActivity photoPickerActivity0 = context0 instanceof PhotoPickerActivity ? ((PhotoPickerActivity)context0) : null;
                if(photoPickerActivity0 != null) {
                    photoPickerActivity0.replaceFragment(previewFragment0, true);
                }
                PickerViewModel pickerViewModel3 = PickerFragment.this.pickerViewModel;
                if(pickerViewModel3 == null) {
                    A.throwUninitializedPropertyAccessException("pickerViewModel");
                    pickerViewModel3 = null;
                }
                PickerViewModel.clickEvent$default(pickerViewModel3, "preview", null, 2, null);
            }
        };
    }

    private final void renderSelectState(boolean z) {
        this.getBinding().layoutPicker.announceForAccessibility(this.getString((z ? string.cd_picker_event_selected : string.cd_picker_event_unselected)));
    }

    private final ItemClickListener selectedItemClickListener() {
        return new ItemClickListener() {
            {
                PickerFragment.this = pickerFragment0;
                super();
            }

            @Override  // com.kakao.kphotopicker.ItemClickListener
            public void click(int v, int v1) {
                if(v == id.unpick) {
                    PickerViewModel pickerViewModel0 = PickerFragment.this.pickerViewModel;
                    PickerViewModel pickerViewModel1 = null;
                    if(pickerViewModel0 == null) {
                        A.throwUninitializedPropertyAccessException("pickerViewModel");
                        pickerViewModel0 = null;
                    }
                    pickerViewModel0.deleteSelectedMedia(v1);
                    PickerViewModel pickerViewModel2 = PickerFragment.this.pickerViewModel;
                    if(pickerViewModel2 == null) {
                        A.throwUninitializedPropertyAccessException("pickerViewModel");
                    }
                    else {
                        pickerViewModel1 = pickerViewModel2;
                    }
                    pickerViewModel1.clickEvent("selected", "unselect");
                }
            }
        };
    }

    @Override  // com.kakao.kphotopicker.widget.dragselection.DragSelectReceiver
    public void setSelected(int v, boolean z) {
        if(v >= 0 && v < this.getPickerAdapter().getItemCount()) {
            PickerViewModel pickerViewModel0 = null;
            MediaItem mediaItem0 = this.getPickerAdapter().getItem(v);
            if(mediaItem0 != null) {
                if(z) {
                    PickerFragment.addMedia$default(this, mediaItem0, null, 2, null);
                    return;
                }
                PickerViewModel pickerViewModel1 = this.pickerViewModel;
                if(pickerViewModel1 == null) {
                    A.throwUninitializedPropertyAccessException("pickerViewModel");
                }
                else {
                    pickerViewModel0 = pickerViewModel1;
                }
                pickerViewModel0.deleteSelectedMedia(mediaItem0);
            }
        }
    }

    public final void showMaxCountOver(int v, int v1) {
        String s = this.getString(v, new Object[]{v1});
        A.checkNotNullExpressionValue(s, "getString(...)");
        this.showToast(s);
    }

    private final void showToast(String s) {
        Toast toast0 = this.toast;
        if(toast0 != null) {
            toast0.cancel();
        }
        Toast toast1 = Toast.makeText(this.getActivity(), s, 0);
        this.toast = toast1;
        if(toast1 != null) {
            toast1.show();
        }
    }

    private final void slideAnimation(boolean z) {
        Context context0 = this.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        int v = UIUtil.INSTANCE.dp2px(context0, 81.0f);
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.getBinding().keLayoutSelectAnimation.getLayoutParams();
        if(viewGroup$LayoutParams0 == null || viewGroup$LayoutParams0.height != 0 || z) {
            ViewGroup.LayoutParams viewGroup$LayoutParams1 = this.getBinding().keLayoutSelectAnimation.getLayoutParams();
            if(viewGroup$LayoutParams1 == null || viewGroup$LayoutParams1.height != v || !z) {
                int v1 = z ? 0 : v;
                if(!z) {
                    v = 0;
                }
                ValueAnimator valueAnimator0 = ValueAnimator.ofInt(new int[]{v1, v});
                valueAnimator0.setDuration(300L);
                valueAnimator0.setInterpolator(new LinearInterpolator());
                valueAnimator0.addUpdateListener(new b(this, 2));
                valueAnimator0.start();
            }
        }
    }

    private static final void slideAnimation$lambda$25$lambda$24(PickerFragment pickerFragment0, ValueAnimator valueAnimator0) {
        A.checkNotNullParameter(pickerFragment0, "this$0");
        A.checkNotNullParameter(valueAnimator0, "it");
        if(pickerFragment0.getView() == null) {
            return;
        }
        Object object0 = valueAnimator0.getAnimatedValue();
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Int");
        int v = (int)(((Integer)object0));
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = pickerFragment0.getBinding().keLayoutSelectAnimation.getLayoutParams();
        if(viewGroup$LayoutParams0 != null) {
            viewGroup$LayoutParams0.height = v;
        }
        pickerFragment0.getBinding().keLayoutSelectAnimation.requestLayout();
    }

    public static void t(PickerFragment pickerFragment0, ValueAnimator valueAnimator0) {
        PickerFragment.slideAnimation$lambda$25$lambda$24(pickerFragment0, valueAnimator0);
    }

    private final void toggleAttachState(boolean z, boolean z1) {
        if(z) {
            if(!z1) {
                this.slideAnimation(true);
            }
            this.getBinding().attachPhoto.setAlpha(1.0f);
            this.getBinding().attachPhoto.setEnabled(true);
            return;
        }
        if(!z1) {
            this.slideAnimation(false);
        }
        this.getBinding().attachPhoto.setAlpha(0.3f);
        this.getBinding().attachPhoto.setEnabled(false);
    }

    public static void toggleAttachState$default(PickerFragment pickerFragment0, boolean z, boolean z1, int v, Object object0) {
        if((v & 2) != 0) {
            z1 = false;
        }
        pickerFragment0.toggleAttachState(z, z1);
    }

    private final void toggleLayer(boolean z) {
        int v = 0;
        this.getBinding().layoutPicker.setVisibility((z ? 0 : 4));
        LinearLayout linearLayout0 = this.getBinding().layoutFolder;
        if(z) {
            v = 8;
        }
        linearLayout0.setVisibility(v);
        this.getBinding().iconCategoryArrow.setBackgroundResource((z ? drawable.kphotopicker_ic_category_down : drawable.kphotopicker_ic_category_up));
        LinearLayout linearLayout1 = this.getBinding().layoutCurrentFolder;
        A.checkNotNullExpressionValue(linearLayout1, "layoutCurrentFolder");
        int v1 = string.cd_picker_change_bucket;
        PickerViewModel pickerViewModel0 = this.pickerViewModel;
        String s = null;
        if(pickerViewModel0 == null) {
            A.throwUninitializedPropertyAccessException("pickerViewModel");
            pickerViewModel0 = null;
        }
        Folder folder0 = (Folder)pickerViewModel0.getCurrentFolder().getValue();
        if(folder0 == null || !folder0.isAllItemsFolder()) {
            PickerViewModel pickerViewModel1 = this.pickerViewModel;
            if(pickerViewModel1 == null) {
                A.throwUninitializedPropertyAccessException("pickerViewModel");
                pickerViewModel1 = null;
            }
            Folder folder1 = (Folder)pickerViewModel1.getCurrentFolder().getValue();
            if(folder1 != null) {
                s = folder1.getBucketName();
            }
        }
        else {
            s = this.getResources().getString(string.picker_all_view);
        }
        ContentDescriptionKt.setContentDescriptionWith(linearLayout1, v1, new Object[]{s, this.getResources().getString((z ? string.cd_picker_unfold : string.cd_picker_fold))});
    }
}

