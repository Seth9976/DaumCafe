package com.kakao.tv.player.widget;

import U7.l;
import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.lifecycle.Y;
import com.kakao.tv.common.model.KakaoTVEnums.ScreenMode;
import com.kakao.tv.player.R.dimen;
import com.kakao.tv.player.R.drawable;
import com.kakao.tv.player.R.id;
import com.kakao.tv.player.R.layout;
import com.kakao.tv.player.listener.OnComponentStateListener;
import com.kakao.tv.player.utils.AndroidUtils;
import com.kakao.tv.player.utils.KotlinUtils;
import com.kakao.tv.player.view.KakaoTVPlayerPresenter;
import com.kakao.tv.player.view.viewmodels.KTVCommonViewModel;
import com.kakao.tv.player.widget.screensize.KTVScreenSizeLayout;
import java.util.HashMap;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@SuppressLint({"ViewConstructor"})
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000B\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001D\b\u0016\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\n\b\u0003\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u00A2\u0006\u0004\b\b\u0010\tB\'\b\u0016\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\n\u0012\n\b\u0003\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u00A2\u0006\u0004\b\b\u0010\fB/\b\u0017\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001A\u00020\u0006\u0012\n\b\u0003\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u00A2\u0006\u0004\b\b\u0010\u000EJ#\u0010\u0011\u001A\u00020\u00102\u0006\u0010\u0005\u001A\u00020\u00042\n\b\u0001\u0010\u000F\u001A\u0004\u0018\u00010\u0006H\u0002\u00A2\u0006\u0004\b\u0011\u0010\tJ\u0015\u0010\u0014\u001A\u00020\u00102\u0006\u0010\u0013\u001A\u00020\u0012\u00A2\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001A\u00020\u00102\u0006\u0010\u0017\u001A\u00020\u0016\u00A2\u0006\u0004\b\u0018\u0010\u0019J5\u0010\u001F\u001A\u00020\u00102\b\u0010\u001B\u001A\u0004\u0018\u00010\u001A2\b\u0010\u001C\u001A\u0004\u0018\u00010\u001A2\b\u0010\u001D\u001A\u0004\u0018\u00010\u001A2\b\u0010\u001E\u001A\u0004\u0018\u00010\u001A\u00A2\u0006\u0004\b\u001F\u0010 J\u0017\u0010#\u001A\u00020\u00102\u0006\u0010\"\u001A\u00020!H\u0016\u00A2\u0006\u0004\b#\u0010$J\u0015\u0010\'\u001A\u00020\u00102\u0006\u0010&\u001A\u00020%\u00A2\u0006\u0004\b\'\u0010(J\u000F\u0010)\u001A\u00020\u0010H\u0016\u00A2\u0006\u0004\b)\u0010*J\u000F\u0010+\u001A\u00020\u0010H\u0016\u00A2\u0006\u0004\b+\u0010*J\u000F\u0010,\u001A\u00020\u0010H\u0016\u00A2\u0006\u0004\b,\u0010*J\u0017\u0010.\u001A\u00020\u00102\u0006\u0010-\u001A\u00020%H\u0016\u00A2\u0006\u0004\b.\u0010(R\u0016\u00100\u001A\u00020/8\u0002@\u0002X\u0082.\u00A2\u0006\u0006\n\u0004\b0\u00101R\u0016\u00103\u001A\u0002028\u0002@\u0002X\u0082.\u00A2\u0006\u0006\n\u0004\b3\u00104R\u0016\u00105\u001A\u0002028\u0002@\u0002X\u0082.\u00A2\u0006\u0006\n\u0004\b5\u00104R\u0016\u00107\u001A\u0002068\u0002@\u0002X\u0082.\u00A2\u0006\u0006\n\u0004\b7\u00108R\u0016\u00109\u001A\u0002068\u0002@\u0002X\u0082.\u00A2\u0006\u0006\n\u0004\b9\u00108R\u0016\u0010:\u001A\u0002068\u0002@\u0002X\u0082.\u00A2\u0006\u0006\n\u0004\b:\u00108R\u0016\u0010;\u001A\u0002068\u0002@\u0002X\u0082.\u00A2\u0006\u0006\n\u0004\b;\u00108R\u0018\u0010<\u001A\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b<\u00104R\u0016\u0010=\u001A\u00020%8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010\u0013\u001A\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u0013\u0010?R\u0016\u0010@\u001A\u00020%8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b@\u0010>\u00A8\u0006A"}, d2 = {"Lcom/kakao/tv/player/widget/KakaoTVCustomAlertLayout;", "Lcom/kakao/tv/player/widget/screensize/KTVScreenSizeLayout;", "Landroid/view/View$OnClickListener;", "Lcom/kakao/tv/player/listener/OnComponentStateListener;", "Landroid/content/Context;", "context", "", "layoutResourceId", "<init>", "(Landroid/content/Context;Ljava/lang/Integer;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;Ljava/lang/Integer;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;ILjava/lang/Integer;)V", "resourceId", "Lkotlin/L;", "init", "Lcom/kakao/tv/player/widget/OnAlertListener;", "listener", "setListener", "(Lcom/kakao/tv/player/widget/OnAlertListener;)V", "Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;", "presenter", "setPlayerPresenter", "(Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;)V", "", "title", "message", "ok", "cancel", "setViewModel", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/view/View;", "view", "onClick", "(Landroid/view/View;)V", "", "value", "setNeedShowMiniController", "(Z)V", "minimalize", "()V", "normalize", "fullScreen", "visible", "onChangedVisibleCloseButton", "Landroidx/appcompat/widget/LinearLayoutCompat;", "layoutAlertNormal", "Landroidx/appcompat/widget/LinearLayoutCompat;", "Landroid/widget/ImageView;", "imageMiniAlert", "Landroid/widget/ImageView;", "imageClose", "Landroid/widget/TextView;", "textViewOk", "Landroid/widget/TextView;", "textViewCancel", "textViewTitle", "textViewMessage", "imageRestore", "isVisibleCloseButton", "Z", "Lcom/kakao/tv/player/widget/OnAlertListener;", "needShowMiniController", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KakaoTVCustomAlertLayout extends KTVScreenSizeLayout implements View.OnClickListener, OnComponentStateListener {
    private HashMap _$_findViewCache;
    private ImageView imageClose;
    private ImageView imageMiniAlert;
    private ImageView imageRestore;
    private boolean isVisibleCloseButton;
    private LinearLayoutCompat layoutAlertNormal;
    private OnAlertListener listener;
    private boolean needShowMiniController;
    private TextView textViewCancel;
    private TextView textViewMessage;
    private TextView textViewOk;
    private TextView textViewTitle;

    public KakaoTVCustomAlertLayout(Context context0, AttributeSet attributeSet0, int v) {
        this(context0, attributeSet0, v, null, 8, null);
    }

    public KakaoTVCustomAlertLayout(Context context0, AttributeSet attributeSet0, int v, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.init(context0, integer0);
    }

    public KakaoTVCustomAlertLayout(Context context0, AttributeSet attributeSet0, int v, Integer integer0, int v1, s s0) {
        if((v1 & 8) != 0) {
            integer0 = null;
        }
        this(context0, attributeSet0, v, integer0);
    }

    public KakaoTVCustomAlertLayout(Context context0, AttributeSet attributeSet0, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, integer0);
    }

    public KakaoTVCustomAlertLayout(Context context0, AttributeSet attributeSet0, Integer integer0, int v, s s0) {
        if((v & 4) != 0) {
            integer0 = null;
        }
        this(context0, attributeSet0, integer0);
    }

    public KakaoTVCustomAlertLayout(Context context0, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, integer0);
    }

    public KakaoTVCustomAlertLayout(Context context0, Integer integer0, int v, s s0) {
        if((v & 2) != 0) {
            integer0 = null;
        }
        this(context0, integer0);
    }

    @Override  // com.kakao.tv.player.widget.screensize.KTVScreenSizeLayout
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap0 = this._$_findViewCache;
        if(hashMap0 != null) {
            hashMap0.clear();
        }
    }

    @Override  // com.kakao.tv.player.widget.screensize.KTVScreenSizeLayout
    public View _$_findCachedViewById(int v) {
        if(this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view0 = (View)this._$_findViewCache.get(v);
        if(view0 == null) {
            view0 = this.findViewById(v);
            this._$_findViewCache.put(v, view0);
        }
        return view0;
    }

    public static final void access$setListener$p(KakaoTVCustomAlertLayout kakaoTVCustomAlertLayout0, OnAlertListener onAlertListener0) {
        kakaoTVCustomAlertLayout0.listener = onAlertListener0;
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void fullScreen() {
        TextView textView0 = this.textViewTitle;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("textViewTitle");
        }
        KotlinUtils.visible(textView0);
        LinearLayoutCompat linearLayoutCompat0 = this.layoutAlertNormal;
        if(linearLayoutCompat0 == null) {
            A.throwUninitializedPropertyAccessException("layoutAlertNormal");
        }
        KotlinUtils.visible(linearLayoutCompat0);
        ImageView imageView0 = this.imageMiniAlert;
        if(imageView0 == null) {
            A.throwUninitializedPropertyAccessException("imageMiniAlert");
        }
        KotlinUtils.gone(imageView0);
        ImageView imageView1 = this.imageClose;
        if(imageView1 == null) {
            A.throwUninitializedPropertyAccessException("imageClose");
        }
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = imageView1.getLayoutParams();
        if(viewGroup$LayoutParams0 == null) {
            viewGroup$LayoutParams0 = null;
        }
        else {
            Context context0 = this.getContext();
            A.checkNotNullExpressionValue(context0, "context");
            viewGroup$LayoutParams0.width = AndroidUtils.getDimenToPixel(context0, dimen.controller_button_size);
            Context context1 = this.getContext();
            A.checkNotNullExpressionValue(context1, "context");
            viewGroup$LayoutParams0.height = AndroidUtils.getDimenToPixel(context1, dimen.controller_button_size);
        }
        ImageView imageView2 = this.imageClose;
        if(imageView2 == null) {
            A.throwUninitializedPropertyAccessException("imageClose");
        }
        imageView2.setLayoutParams(viewGroup$LayoutParams0);
        ImageView imageView3 = this.imageClose;
        if(imageView3 == null) {
            A.throwUninitializedPropertyAccessException("imageClose");
        }
        imageView3.setImageResource(drawable.ktv_selector_btn_close);
        ImageView imageView4 = this.imageClose;
        if(imageView4 == null) {
            A.throwUninitializedPropertyAccessException("imageClose");
        }
        KotlinUtils.visible(imageView4);
        KotlinUtils.gone(this.imageRestore);
    }

    private final void init(Context context0, Integer integer0) {
        View.inflate(context0, (integer0 == null ? layout.ktv_player_custom_alert_layout : ((int)integer0)), this);
        View view0 = this.findViewById(id.ktv_layout_alert_normal);
        A.checkNotNullExpressionValue(view0, "findViewById(R.id.ktv_layout_alert_normal)");
        this.layoutAlertNormal = (LinearLayoutCompat)view0;
        View view1 = this.findViewById(id.ktv_image_mini_alert);
        A.checkNotNullExpressionValue(view1, "findViewById(R.id.ktv_image_mini_alert)");
        this.imageMiniAlert = (ImageView)view1;
        View view2 = this.findViewById(id.ktv_text_alert_cancel);
        A.checkNotNullExpressionValue(view2, "findViewById(R.id.ktv_text_alert_cancel)");
        this.textViewCancel = (TextView)view2;
        if(((TextView)view2) == null) {
            A.throwUninitializedPropertyAccessException("textViewCancel");
        }
        ((TextView)view2).setOnClickListener(this);
        View view3 = this.findViewById(id.ktv_text_alert_ok);
        A.checkNotNullExpressionValue(view3, "findViewById(R.id.ktv_text_alert_ok)");
        this.textViewOk = (TextView)view3;
        if(((TextView)view3) == null) {
            A.throwUninitializedPropertyAccessException("textViewOk");
        }
        ((TextView)view3).setOnClickListener(this);
        View view4 = this.findViewById(id.ktv_text_alert_title);
        A.checkNotNullExpressionValue(view4, "findViewById(R.id.ktv_text_alert_title)");
        this.textViewTitle = (TextView)view4;
        View view5 = this.findViewById(id.ktv_text_alert_message);
        A.checkNotNullExpressionValue(view5, "findViewById(R.id.ktv_text_alert_message)");
        this.textViewMessage = (TextView)view5;
        View view6 = this.findViewById(id.ktv_image_close);
        A.checkNotNullExpressionValue(view6, "findViewById(R.id.ktv_image_close)");
        this.imageClose = (ImageView)view6;
        if(((ImageView)view6) == null) {
            A.throwUninitializedPropertyAccessException("imageClose");
        }
        ((ImageView)view6).setOnClickListener(this);
        View view7 = this.findViewById(id.ktv_image_restore);
        this.imageRestore = (ImageView)view7;
        KotlinUtils.clickWithDebounce$default(((ImageView)view7), 0L, new l() {
            {
                KakaoTVCustomAlertLayout.this = kakaoTVCustomAlertLayout0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                OnAlertListener onAlertListener0 = KakaoTVCustomAlertLayout.this.listener;
                if(onAlertListener0 != null) {
                    onAlertListener0.onClickRestore();
                }
            }
        }, 1, null);
        this.setOnClickListener(new View.OnClickListener() {
            {
                KakaoTVCustomAlertLayout.this = kakaoTVCustomAlertLayout0;
                super();
            }

            @Override  // android.view.View$OnClickListener
            public final void onClick(View view0) {
                OnAlertListener onAlertListener0 = KakaoTVCustomAlertLayout.this.listener;
                if(onAlertListener0 != null) {
                    onAlertListener0.onClickClose();
                }
            }
        });
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void minimalize() {
        TextView textView0 = this.textViewTitle;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("textViewTitle");
        }
        KotlinUtils.gone(textView0);
        LinearLayoutCompat linearLayoutCompat0 = this.layoutAlertNormal;
        if(linearLayoutCompat0 == null) {
            A.throwUninitializedPropertyAccessException("layoutAlertNormal");
        }
        KotlinUtils.gone(linearLayoutCompat0);
        ImageView imageView0 = this.imageMiniAlert;
        if(imageView0 == null) {
            A.throwUninitializedPropertyAccessException("imageMiniAlert");
        }
        KotlinUtils.visible(imageView0);
        ImageView imageView1 = this.imageClose;
        if(imageView1 == null) {
            A.throwUninitializedPropertyAccessException("imageClose");
        }
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = imageView1.getLayoutParams();
        if(viewGroup$LayoutParams0 == null) {
            viewGroup$LayoutParams0 = null;
        }
        else {
            Context context0 = this.getContext();
            A.checkNotNullExpressionValue(context0, "context");
            viewGroup$LayoutParams0.width = AndroidUtils.getDimenToPixel(context0, dimen.controller_button_s_size);
            Context context1 = this.getContext();
            A.checkNotNullExpressionValue(context1, "context");
            viewGroup$LayoutParams0.height = AndroidUtils.getDimenToPixel(context1, dimen.controller_button_s_size);
        }
        ImageView imageView2 = this.imageClose;
        if(imageView2 == null) {
            A.throwUninitializedPropertyAccessException("imageClose");
        }
        imageView2.setLayoutParams(viewGroup$LayoutParams0);
        ImageView imageView3 = this.imageClose;
        if(imageView3 == null) {
            A.throwUninitializedPropertyAccessException("imageClose");
        }
        imageView3.setImageResource(drawable.ktv_selector_btn_s_close);
        ImageView imageView4 = this.imageClose;
        if(imageView4 == null) {
            A.throwUninitializedPropertyAccessException("imageClose");
        }
        KotlinUtils.setVisible(imageView4, this.needShowMiniController);
        KotlinUtils.setVisible(this.imageRestore, this.needShowMiniController);
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void normalize() {
        TextView textView0 = this.textViewTitle;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("textViewTitle");
        }
        KotlinUtils.visible(textView0);
        LinearLayoutCompat linearLayoutCompat0 = this.layoutAlertNormal;
        if(linearLayoutCompat0 == null) {
            A.throwUninitializedPropertyAccessException("layoutAlertNormal");
        }
        KotlinUtils.visible(linearLayoutCompat0);
        ImageView imageView0 = this.imageMiniAlert;
        if(imageView0 == null) {
            A.throwUninitializedPropertyAccessException("imageMiniAlert");
        }
        KotlinUtils.gone(imageView0);
        ImageView imageView1 = this.imageClose;
        if(imageView1 == null) {
            A.throwUninitializedPropertyAccessException("imageClose");
        }
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = imageView1.getLayoutParams();
        if(viewGroup$LayoutParams0 == null) {
            viewGroup$LayoutParams0 = null;
        }
        else {
            Context context0 = this.getContext();
            A.checkNotNullExpressionValue(context0, "context");
            viewGroup$LayoutParams0.width = AndroidUtils.getDimenToPixel(context0, dimen.controller_button_size);
            Context context1 = this.getContext();
            A.checkNotNullExpressionValue(context1, "context");
            viewGroup$LayoutParams0.height = AndroidUtils.getDimenToPixel(context1, dimen.controller_button_size);
        }
        ImageView imageView2 = this.imageClose;
        if(imageView2 == null) {
            A.throwUninitializedPropertyAccessException("imageClose");
        }
        imageView2.setLayoutParams(viewGroup$LayoutParams0);
        ImageView imageView3 = this.imageClose;
        if(imageView3 == null) {
            A.throwUninitializedPropertyAccessException("imageClose");
        }
        imageView3.setImageResource(drawable.ktv_selector_btn_close);
        ImageView imageView4 = this.imageClose;
        if(imageView4 == null) {
            A.throwUninitializedPropertyAccessException("imageClose");
        }
        KotlinUtils.setVisible(imageView4, this.isVisibleCloseButton);
        KotlinUtils.gone(this.imageRestore);
    }

    @Override  // com.kakao.tv.player.listener.OnComponentStateListener
    public void onChangedVisibleCloseButton(boolean z) {
        this.isVisibleCloseButton = z;
        ImageView imageView0 = this.imageClose;
        if(imageView0 == null) {
            A.throwUninitializedPropertyAccessException("imageClose");
        }
        KotlinUtils.setVisible(imageView0, this.getScreenMode() != ScreenMode.MINI && z || this.needShowMiniController);
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        A.checkNotNullParameter(view0, "view");
        int v = view0.getId();
        if(v == id.ktv_text_alert_cancel) {
            OnAlertListener onAlertListener0 = this.listener;
            if(onAlertListener0 != null) {
                onAlertListener0.onClickCancel();
            }
        }
        else if(v == id.ktv_text_alert_ok) {
            OnAlertListener onAlertListener1 = this.listener;
            if(onAlertListener1 != null) {
                onAlertListener1.onClickOk();
            }
        }
        else if(v == id.ktv_image_close) {
            OnAlertListener onAlertListener2 = this.listener;
            if(onAlertListener2 != null) {
                onAlertListener2.onClickClose();
            }
        }
    }

    public final void setListener(OnAlertListener onAlertListener0) {
        A.checkNotNullParameter(onAlertListener0, "listener");
        this.listener = onAlertListener0;
    }

    public final void setNeedShowMiniController(boolean z) {
        this.needShowMiniController = z;
    }

    public final void setPlayerPresenter(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0) {
        A.checkNotNullParameter(kakaoTVPlayerPresenter0, "presenter");
        KTVCommonViewModel kTVCommonViewModel0 = kakaoTVPlayerPresenter0.getCommonViewModel();
        kTVCommonViewModel0.getScreenMode().observe(this.getLifecycleOwner(), new Y() {
            {
                KakaoTVCustomAlertLayout.this = kakaoTVCustomAlertLayout0;
                super();
            }

            public final void onChanged(ScreenMode kakaoTVEnums$ScreenMode0) {
                if(kakaoTVEnums$ScreenMode0 != null) {
                    KakaoTVCustomAlertLayout.this.onChangedScreenMode(kakaoTVEnums$ScreenMode0);
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((ScreenMode)object0));
            }
        });
        kTVCommonViewModel0.isVisibleCloseButton().observe(this.getLifecycleOwner(), new Y() {
            {
                KakaoTVCustomAlertLayout.this = kakaoTVCustomAlertLayout0;
                super();
            }

            public final void onChanged(Boolean boolean0) {
                if(boolean0 != null) {
                    KakaoTVCustomAlertLayout.this.onChangedVisibleCloseButton(boolean0.booleanValue());
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((Boolean)object0));
            }
        });
    }

    public final void setViewModel(String s, String s1, String s2, String s3) {
        TextView textView0 = this.textViewMessage;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("textViewMessage");
        }
        textView0.setText(s1);
        TextView textView1 = this.textViewMessage;
        if(textView1 == null) {
            A.throwUninitializedPropertyAccessException("textViewMessage");
        }
        textView1.setContentDescription(s1);
        if(s != null && s.length() > 0) {
            TextView textView2 = this.textViewTitle;
            if(textView2 == null) {
                A.throwUninitializedPropertyAccessException("textViewTitle");
            }
            textView2.setVisibility(0);
            TextView textView3 = this.textViewTitle;
            if(textView3 == null) {
                A.throwUninitializedPropertyAccessException("textViewTitle");
            }
            textView3.setText(s);
            TextView textView4 = this.textViewTitle;
            if(textView4 == null) {
                A.throwUninitializedPropertyAccessException("textViewTitle");
            }
            textView4.setContentDescription(s);
        }
        if(s2 != null && s2.length() > 0) {
            TextView textView5 = this.textViewOk;
            if(textView5 == null) {
                A.throwUninitializedPropertyAccessException("textViewOk");
            }
            textView5.setText(s2);
            TextView textView6 = this.textViewOk;
            if(textView6 == null) {
                A.throwUninitializedPropertyAccessException("textViewOk");
            }
            textView6.setContentDescription(s2);
        }
        if(s3 != null && s3.length() > 0) {
            TextView textView7 = this.textViewCancel;
            if(textView7 == null) {
                A.throwUninitializedPropertyAccessException("textViewCancel");
            }
            textView7.setVisibility(0);
            TextView textView8 = this.textViewCancel;
            if(textView8 == null) {
                A.throwUninitializedPropertyAccessException("textViewCancel");
            }
            textView8.setText(s3);
            TextView textView9 = this.textViewCancel;
            if(textView9 == null) {
                A.throwUninitializedPropertyAccessException("textViewCancel");
            }
            textView9.setContentDescription(s3);
            ImageView imageView0 = this.imageClose;
            if(imageView0 == null) {
                A.throwUninitializedPropertyAccessException("imageClose");
            }
            imageView0.setVisibility(8);
        }
    }
}

