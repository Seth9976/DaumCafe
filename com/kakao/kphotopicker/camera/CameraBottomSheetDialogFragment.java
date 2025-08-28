package com.kakao.kphotopicker.camera;

import U4.r;
import U7.a;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a1;
import androidx.recyclerview.widget.g1;
import androidx.recyclerview.widget.v1;
import com.kakao.kphotopicker.R.drawable;
import com.kakao.kphotopicker.R.style;
import com.kakao.kphotopicker.databinding.KphotopickerFragmentCameraBottomSheetBinding;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.l;
import kotlin.n;
import n1.c;
import u0.h;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001A\u00020\u00062\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000E\u001A\u00020\r2\u0006\u0010\n\u001A\u00020\t2\b\u0010\f\u001A\u0004\u0018\u00010\u000B2\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000E\u0010\u000FR\u001B\u0010\u0015\u001A\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001A\u0004\b\u0013\u0010\u0014R\u001B\u0010\u001A\u001A\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001A\u0004\b\u0018\u0010\u0019¨\u0006\u001B"}, d2 = {"Lcom/kakao/kphotopicker/camera/CameraBottomSheetDialogFragment;", "LU4/r;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/L;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lcom/kakao/kphotopicker/camera/CameraBottomSheetViewModel;", "cameraBottomSheetViewModel$delegate", "Lkotlin/l;", "getCameraBottomSheetViewModel", "()Lcom/kakao/kphotopicker/camera/CameraBottomSheetViewModel;", "cameraBottomSheetViewModel", "Lcom/kakao/kphotopicker/camera/CameraListAdapter;", "cameraAdapter$delegate", "getCameraAdapter", "()Lcom/kakao/kphotopicker/camera/CameraListAdapter;", "cameraAdapter", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class CameraBottomSheetDialogFragment extends r {
    private final l cameraAdapter$delegate;
    private final l cameraBottomSheetViewModel$delegate;

    public CameraBottomSheetDialogFragment() {
        super();
        this.cameraBottomSheetViewModel$delegate = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(CameraBottomSheetViewModel.class), new a() {
            final J $this_activityViewModels;

            {
                this.$this_activityViewModels = j0;
                super(0);
            }

            public final O0 invoke() {
                O0 o00 = this.$this_activityViewModels.requireActivity().getViewModelStore();
                A.checkNotNullExpressionValue(o00, "requireActivity().viewModelStore");
                return o00;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, new a(this) {
            final a $extrasProducer;
            final J $this_activityViewModels;

            {
                this.$extrasProducer = a0;
                this.$this_activityViewModels = j0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final c invoke() {
                c c0;
                a a0 = this.$extrasProducer;
                if(a0 == null) {
                    c0 = this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras();
                    A.checkNotNullExpressionValue(c0, "requireActivity().defaultViewModelCreationExtras");
                }
                else {
                    c0 = (c)a0.invoke();
                    if(c0 == null) {
                        c0 = this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras();
                        A.checkNotNullExpressionValue(c0, "requireActivity().defaultViewModelCreationExtras");
                        return c0;
                    }
                }
                return c0;
            }
        }, new a() {
            final J $this_activityViewModels;

            {
                this.$this_activityViewModels = j0;
                super(0);
            }

            public final J0 invoke() {
                J0 j00 = this.$this_activityViewModels.requireActivity().getDefaultViewModelProviderFactory();
                A.checkNotNullExpressionValue(j00, "requireActivity().defaultViewModelProviderFactory");
                return j00;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.cameraAdapter$delegate = n.lazy(new a() {
            {
                CameraBottomSheetDialogFragment.this = cameraBottomSheetDialogFragment0;
                super(0);
            }

            public final CameraListAdapter invoke() {
                return new CameraListAdapter(new a() {
                    {
                        CameraBottomSheetDialogFragment.this = cameraBottomSheetDialogFragment0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        CameraBottomSheetDialogFragment.this.dismiss();
                        CameraBottomSheetDialogFragment.access$getCameraBottomSheetViewModel(CameraBottomSheetDialogFragment.this).onClickPhotoItem();
                    }
                }, new a() {
                    {
                        CameraBottomSheetDialogFragment.this = cameraBottomSheetDialogFragment0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        CameraBottomSheetDialogFragment.this.dismiss();
                        CameraBottomSheetDialogFragment.access$getCameraBottomSheetViewModel(CameraBottomSheetDialogFragment.this).onClickVideoItem();
                    }
                });
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
    }

    public static final CameraBottomSheetViewModel access$getCameraBottomSheetViewModel(CameraBottomSheetDialogFragment cameraBottomSheetDialogFragment0) {
        return cameraBottomSheetDialogFragment0.getCameraBottomSheetViewModel();
    }

    private final CameraListAdapter getCameraAdapter() {
        return (CameraListAdapter)this.cameraAdapter$delegate.getValue();
    }

    private final CameraBottomSheetViewModel getCameraBottomSheetViewModel() {
        return (CameraBottomSheetViewModel)this.cameraBottomSheetViewModel$delegate.getValue();
    }

    @Override  // androidx.fragment.app.v
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.setStyle(2, style.Theme_Kphotopicker_BottomSheetDialog);
    }

    @Override  // androidx.fragment.app.J
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        KphotopickerFragmentCameraBottomSheetBinding kphotopickerFragmentCameraBottomSheetBinding0 = KphotopickerFragmentCameraBottomSheetBinding.inflate(layoutInflater0);
        A.checkNotNullExpressionValue(kphotopickerFragmentCameraBottomSheetBinding0, "inflate(...)");
        CameraListAdapter cameraListAdapter0 = this.getCameraAdapter();
        kphotopickerFragmentCameraBottomSheetBinding0.cameraList.setAdapter(cameraListAdapter0);
        com.kakao.kphotopicker.camera.CameraBottomSheetDialogFragment.onCreateView.1.1 cameraBottomSheetDialogFragment$onCreateView$1$10 = new a1() {
            private final Drawable dividerDrawable;

            {
                super();
                this.dividerDrawable = h.getDrawable(recyclerView0.getContext(), drawable.kphotopicker_divider_bottom_sheet);
            }

            @Override  // androidx.recyclerview.widget.a1
            public void onDrawOver(Canvas canvas0, RecyclerView recyclerView0, v1 v10) {
                A.checkNotNullParameter(canvas0, "c");
                A.checkNotNullParameter(recyclerView0, "parent");
                A.checkNotNullParameter(v10, "state");
                Drawable drawable0 = this.dividerDrawable;
                if(drawable0 != null) {
                    int v = recyclerView0.getPaddingLeft();
                    int v1 = recyclerView0.getWidth();
                    int v2 = recyclerView0.getPaddingRight();
                    int v3 = recyclerView0.getChildCount();
                    for(int v4 = 0; v4 < v3; ++v4) {
                        View view0 = recyclerView0.getChildAt(v4);
                        int v5 = view0.getBottom();
                        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
                        A.checkNotNull(viewGroup$LayoutParams0, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                        int v6 = v5 + ((g1)viewGroup$LayoutParams0).bottomMargin;
                        drawable0.setBounds(v, v6, v1 - v2, drawable0.getIntrinsicHeight() + v6);
                        drawable0.draw(canvas0);
                    }
                }
            }
        };
        kphotopickerFragmentCameraBottomSheetBinding0.cameraList.addItemDecoration(cameraBottomSheetDialogFragment$onCreateView$1$10);
        View view0 = kphotopickerFragmentCameraBottomSheetBinding0.getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }
}

