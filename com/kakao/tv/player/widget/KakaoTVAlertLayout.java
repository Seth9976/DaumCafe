package com.kakao.tv.player.widget;

import U7.l;
import android.content.Context;
import android.text.TextUtils;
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
import com.kakao.tv.player.R.string;
import com.kakao.tv.player.listener.OnComponentStateListener;
import com.kakao.tv.player.listener.OnScreenSizeListener;
import com.kakao.tv.player.utils.AccessibilityUtils;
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

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\t\n\u0002\u0010\u000B\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u001D\b\u0016\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\n\b\u0003\u0010\b\u001A\u0004\u0018\u00010\u0007\u00A2\u0006\u0004\b\t\u0010\nB\'\b\u0016\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\b\u0010\f\u001A\u0004\u0018\u00010\u000B\u0012\n\b\u0003\u0010\b\u001A\u0004\u0018\u00010\u0007\u00A2\u0006\u0004\b\t\u0010\rB/\b\u0017\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\b\u0010\f\u001A\u0004\u0018\u00010\u000B\u0012\u0006\u0010\u000E\u001A\u00020\u0007\u0012\n\b\u0003\u0010\b\u001A\u0004\u0018\u00010\u0007\u00A2\u0006\u0004\b\t\u0010\u000FJ#\u0010\u0012\u001A\u00020\u00112\u0006\u0010\u0006\u001A\u00020\u00052\n\b\u0001\u0010\u0010\u001A\u0004\u0018\u00010\u0007H\u0002\u00A2\u0006\u0004\b\u0012\u0010\nJ\u0015\u0010\u0015\u001A\u00020\u00112\u0006\u0010\u0014\u001A\u00020\u0013\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001A\u00020\u00112\u0006\u0010\u0018\u001A\u00020\u0017\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u0017\u0010\u001D\u001A\u00020\u00112\b\u0010\u001C\u001A\u0004\u0018\u00010\u001B\u00A2\u0006\u0004\b\u001D\u0010\u001EJ\u0015\u0010 \u001A\u00020\u00112\u0006\u0010\u001F\u001A\u00020\u001B\u00A2\u0006\u0004\b \u0010\u001EJ\u0015\u0010\"\u001A\u00020\u00112\u0006\u0010!\u001A\u00020\u001B\u00A2\u0006\u0004\b\"\u0010\u001EJ\u0015\u0010$\u001A\u00020\u00112\u0006\u0010#\u001A\u00020\u001B\u00A2\u0006\u0004\b$\u0010\u001EJ\u0015\u0010\'\u001A\u00020\u00112\u0006\u0010&\u001A\u00020%\u00A2\u0006\u0004\b\'\u0010(J\u0017\u0010*\u001A\u00020\u00112\u0006\u0010)\u001A\u00020%H\u0016\u00A2\u0006\u0004\b*\u0010(J\u0017\u0010-\u001A\u00020\u00112\u0006\u0010,\u001A\u00020+H\u0016\u00A2\u0006\u0004\b-\u0010.J\u0015\u00100\u001A\u00020\u00112\u0006\u0010/\u001A\u00020%\u00A2\u0006\u0004\b0\u0010(J\u000F\u00101\u001A\u00020\u0011H\u0016\u00A2\u0006\u0004\b1\u00102J\u000F\u00103\u001A\u00020\u0011H\u0016\u00A2\u0006\u0004\b3\u00102J\u000F\u00104\u001A\u00020\u0011H\u0016\u00A2\u0006\u0004\b4\u00102R\u0016\u00106\u001A\u0002058\u0002@\u0002X\u0082.\u00A2\u0006\u0006\n\u0004\b6\u00107R\u0016\u00109\u001A\u0002088\u0002@\u0002X\u0082.\u00A2\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010;\u001A\u0002088\u0002@\u0002X\u0082.\u00A2\u0006\u0006\n\u0004\b;\u0010:R\u0018\u0010<\u001A\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b<\u0010:R\u0016\u0010>\u001A\u00020=8\u0002@\u0002X\u0082.\u00A2\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010@\u001A\u00020=8\u0002@\u0002X\u0082.\u00A2\u0006\u0006\n\u0004\b@\u0010?R\u0016\u0010A\u001A\u00020=8\u0002@\u0002X\u0082.\u00A2\u0006\u0006\n\u0004\bA\u0010?R\u0016\u0010B\u001A\u00020=8\u0002@\u0002X\u0082.\u00A2\u0006\u0006\n\u0004\bB\u0010?R\u0016\u0010C\u001A\u00020%8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010&\u001A\u00020%8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b&\u0010DR\u0018\u0010\u0014\u001A\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u0014\u0010ER\u0016\u0010F\u001A\u00020%8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bF\u0010D\u00A8\u0006G"}, d2 = {"Lcom/kakao/tv/player/widget/KakaoTVAlertLayout;", "Lcom/kakao/tv/player/widget/screensize/KTVScreenSizeLayout;", "Landroid/view/View$OnClickListener;", "Lcom/kakao/tv/player/listener/OnScreenSizeListener;", "Lcom/kakao/tv/player/listener/OnComponentStateListener;", "Landroid/content/Context;", "context", "", "layoutResourceId", "<init>", "(Landroid/content/Context;Ljava/lang/Integer;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;Ljava/lang/Integer;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;ILjava/lang/Integer;)V", "resourceId", "Lkotlin/L;", "init", "Lcom/kakao/tv/player/widget/OnAlertListener;", "listener", "setListener", "(Lcom/kakao/tv/player/widget/OnAlertListener;)V", "Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;", "presenter", "setPlayerPresenter", "(Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;)V", "", "message", "setMessage", "(Ljava/lang/String;)V", "cancel", "setCancelButton", "ok", "setOkButton", "third", "setThirdButton", "", "isLayerMode", "setLayerMode", "(Z)V", "visible", "onChangedVisibleCloseButton", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "value", "setNeedShowMiniController", "minimalize", "()V", "normalize", "fullScreen", "Landroidx/appcompat/widget/LinearLayoutCompat;", "layoutAlertInfo", "Landroidx/appcompat/widget/LinearLayoutCompat;", "Landroid/widget/ImageView;", "imageMini", "Landroid/widget/ImageView;", "imageClose", "imageRestore", "Landroid/widget/TextView;", "textMessage", "Landroid/widget/TextView;", "textOk", "textCancel", "textThird", "isVisibleCloseButton", "Z", "Lcom/kakao/tv/player/widget/OnAlertListener;", "needShowMiniController", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public class KakaoTVAlertLayout extends KTVScreenSizeLayout implements View.OnClickListener, OnComponentStateListener, OnScreenSizeListener {
    private HashMap _$_findViewCache;
    private ImageView imageClose;
    private ImageView imageMini;
    private ImageView imageRestore;
    private boolean isLayerMode;
    private boolean isVisibleCloseButton;
    private LinearLayoutCompat layoutAlertInfo;
    private OnAlertListener listener;
    private boolean needShowMiniController;
    private TextView textCancel;
    private TextView textMessage;
    private TextView textOk;
    private TextView textThird;

    public KakaoTVAlertLayout(Context context0, AttributeSet attributeSet0, int v) {
        this(context0, attributeSet0, v, null, 8, null);
    }

    public KakaoTVAlertLayout(Context context0, AttributeSet attributeSet0, int v, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.init(context0, integer0);
    }

    public KakaoTVAlertLayout(Context context0, AttributeSet attributeSet0, int v, Integer integer0, int v1, s s0) {
        if((v1 & 8) != 0) {
            integer0 = null;
        }
        this(context0, attributeSet0, v, integer0);
    }

    public KakaoTVAlertLayout(Context context0, AttributeSet attributeSet0, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, integer0);
    }

    public KakaoTVAlertLayout(Context context0, AttributeSet attributeSet0, Integer integer0, int v, s s0) {
        if((v & 4) != 0) {
            integer0 = null;
        }
        this(context0, attributeSet0, integer0);
    }

    public KakaoTVAlertLayout(Context context0, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, integer0);
    }

    public KakaoTVAlertLayout(Context context0, Integer integer0, int v, s s0) {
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

    public static final void access$setListener$p(KakaoTVAlertLayout kakaoTVAlertLayout0, OnAlertListener onAlertListener0) {
        kakaoTVAlertLayout0.listener = onAlertListener0;
    }

    public static final void access$setScreenMode$p(KakaoTVAlertLayout kakaoTVAlertLayout0, ScreenMode kakaoTVEnums$ScreenMode0) {
        kakaoTVAlertLayout0.setScreenMode(kakaoTVEnums$ScreenMode0);
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void fullScreen() {
        ImageView imageView0 = this.imageMini;
        if(imageView0 == null) {
            A.throwUninitializedPropertyAccessException("imageMini");
        }
        KotlinUtils.gone(imageView0);
        KotlinUtils.gone(this.imageRestore);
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
        LinearLayoutCompat linearLayoutCompat0 = this.layoutAlertInfo;
        if(linearLayoutCompat0 == null) {
            A.throwUninitializedPropertyAccessException("layoutAlertInfo");
        }
        KotlinUtils.visible(linearLayoutCompat0);
    }

    private final void init(Context context0, Integer integer0) {
        View.inflate(context0, (integer0 == null ? layout.ktv_player_alert_layout : ((int)integer0)), this);
        View view0 = this.findViewById(id.ktv_layout_alert_info);
        A.checkNotNullExpressionValue(view0, "findViewById(R.id.ktv_layout_alert_info)");
        this.layoutAlertInfo = (LinearLayoutCompat)view0;
        View view1 = this.findViewById(id.ktv_image_mini_alert);
        A.checkNotNullExpressionValue(view1, "findViewById(R.id.ktv_image_mini_alert)");
        this.imageMini = (ImageView)view1;
        View view2 = this.findViewById(id.ktv_image_close);
        A.checkNotNullExpressionValue(view2, "findViewById(R.id.ktv_image_close)");
        this.imageClose = (ImageView)view2;
        if(((ImageView)view2) == null) {
            A.throwUninitializedPropertyAccessException("imageClose");
        }
        ((ImageView)view2).setOnClickListener(this);
        View view3 = this.findViewById(id.ktv_image_restore);
        this.imageRestore = (ImageView)view3;
        KotlinUtils.clickWithDebounce$default(((ImageView)view3), 0L, new l() {
            {
                KakaoTVAlertLayout.this = kakaoTVAlertLayout0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                OnAlertListener onAlertListener0 = KakaoTVAlertLayout.this.listener;
                if(onAlertListener0 != null) {
                    onAlertListener0.onClickRestore();
                }
            }
        }, 1, null);
        View view4 = this.findViewById(id.ktv_text_message);
        A.checkNotNullExpressionValue(view4, "findViewById(R.id.ktv_text_message)");
        this.textMessage = (TextView)view4;
        View view5 = this.findViewById(id.ktv_text_alert_ok);
        A.checkNotNullExpressionValue(view5, "findViewById(R.id.ktv_text_alert_ok)");
        this.textOk = (TextView)view5;
        View view6 = this.findViewById(id.ktv_text_alert_cancel);
        A.checkNotNullExpressionValue(view6, "findViewById(R.id.ktv_text_alert_cancel)");
        this.textCancel = (TextView)view6;
        View view7 = this.findViewById(id.ktv_text_alert_third);
        A.checkNotNullExpressionValue(view7, "findViewById(R.id.ktv_text_alert_third)");
        this.textThird = (TextView)view7;
        KotlinUtils.clickWithDebounce$default(this, 0L, new l() {
            {
                KakaoTVAlertLayout.this = kakaoTVAlertLayout0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                if(KakaoTVAlertLayout.this.getScreenMode() == ScreenMode.MINI) {
                    OnAlertListener onAlertListener0 = KakaoTVAlertLayout.this.listener;
                    if(onAlertListener0 != null) {
                        onAlertListener0.onClickMiniMode();
                    }
                }
                else {
                    OnAlertListener onAlertListener1 = KakaoTVAlertLayout.this.listener;
                    if(onAlertListener1 != null) {
                        onAlertListener1.onClickClose();
                    }
                }
            }
        }, 1, null);
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void minimalize() {
        ImageView imageView0 = this.imageMini;
        if(imageView0 == null) {
            A.throwUninitializedPropertyAccessException("imageMini");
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
        LinearLayoutCompat linearLayoutCompat0 = this.layoutAlertInfo;
        if(linearLayoutCompat0 == null) {
            A.throwUninitializedPropertyAccessException("layoutAlertInfo");
        }
        KotlinUtils.gone(linearLayoutCompat0);
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void normalize() {
        ImageView imageView0 = this.imageMini;
        if(imageView0 == null) {
            A.throwUninitializedPropertyAccessException("imageMini");
        }
        KotlinUtils.gone(imageView0);
        KotlinUtils.gone(this.imageRestore);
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
        KotlinUtils.setVisible(imageView4, this.isLayerMode || this.isVisibleCloseButton);
        LinearLayoutCompat linearLayoutCompat0 = this.layoutAlertInfo;
        if(linearLayoutCompat0 == null) {
            A.throwUninitializedPropertyAccessException("layoutAlertInfo");
        }
        KotlinUtils.visible(linearLayoutCompat0);
    }

    @Override  // com.kakao.tv.player.listener.OnComponentStateListener
    public void onChangedVisibleCloseButton(boolean z) {
        this.isVisibleCloseButton = z;
        ImageView imageView0 = this.imageClose;
        if(imageView0 == null) {
            A.throwUninitializedPropertyAccessException("imageClose");
        }
        KotlinUtils.setVisible(imageView0, this.isLayerMode || this.getScreenMode() != ScreenMode.MINI && z || this.needShowMiniController);
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        A.checkNotNullParameter(view0, "v");
        int v = view0.getId();
        if(v == id.ktv_text_alert_cancel || v == id.ktv_text_alert_third) {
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

    public final void setCancelButton(String s) {
        A.checkNotNullParameter(s, "cancel");
        TextView textView0 = this.textCancel;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("textCancel");
        }
        textView0.setOnClickListener(this);
        TextView textView1 = this.textCancel;
        if(textView1 == null) {
            A.throwUninitializedPropertyAccessException("textCancel");
        }
        textView1.setText((TextUtils.isEmpty(s) ? this.getContext().getString(string.kakaotv_alert_btn_cancel) : s));
        TextView textView2 = this.textCancel;
        if(textView2 == null) {
            A.throwUninitializedPropertyAccessException("textCancel");
        }
        textView2.setContentDescription(AccessibilityUtils.getAccessibilityButtonDescription(this.getContext(), s));
        TextView textView3 = this.textCancel;
        if(textView3 == null) {
            A.throwUninitializedPropertyAccessException("textCancel");
        }
        KotlinUtils.visible(textView3);
    }

    public final void setLayerMode(boolean z) {
        this.isLayerMode = z;
    }

    public final void setListener(OnAlertListener onAlertListener0) {
        A.checkNotNullParameter(onAlertListener0, "listener");
        this.listener = onAlertListener0;
    }

    public final void setMessage(String s) {
        TextView textView0 = this.textMessage;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("textMessage");
        }
        if(TextUtils.isEmpty(s)) {
            s = "";
        }
        textView0.setText(s);
    }

    public final void setNeedShowMiniController(boolean z) {
        this.needShowMiniController = z;
    }

    public final void setOkButton(String s) {
        A.checkNotNullParameter(s, "ok");
        TextView textView0 = this.textOk;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("textOk");
        }
        textView0.setOnClickListener(this);
        TextView textView1 = this.textOk;
        if(textView1 == null) {
            A.throwUninitializedPropertyAccessException("textOk");
        }
        textView1.setText((TextUtils.isEmpty(s) ? this.getContext().getString(string.kakaotv_alert_btn_ok) : s));
        TextView textView2 = this.textOk;
        if(textView2 == null) {
            A.throwUninitializedPropertyAccessException("textOk");
        }
        textView2.setContentDescription(AccessibilityUtils.getAccessibilityButtonDescription(this.getContext(), s));
        TextView textView3 = this.textOk;
        if(textView3 == null) {
            A.throwUninitializedPropertyAccessException("textOk");
        }
        KotlinUtils.visible(textView3);
    }

    public final void setPlayerPresenter(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0) {
        A.checkNotNullParameter(kakaoTVPlayerPresenter0, "presenter");
        KTVCommonViewModel kTVCommonViewModel0 = kakaoTVPlayerPresenter0.getCommonViewModel();
        kTVCommonViewModel0.getScreenMode().observe(this.getLifecycleOwner(), new Y() {
            {
                KakaoTVAlertLayout.this = kakaoTVAlertLayout0;
                super();
            }

            public final void onChanged(ScreenMode kakaoTVEnums$ScreenMode0) {
                if(kakaoTVEnums$ScreenMode0 != null) {
                    KakaoTVAlertLayout.this.onChangedScreenMode(kakaoTVEnums$ScreenMode0);
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((ScreenMode)object0));
            }
        });
        kTVCommonViewModel0.isVisibleCloseButton().observe(this.getLifecycleOwner(), new Y() {
            {
                KakaoTVAlertLayout.this = kakaoTVAlertLayout0;
                super();
            }

            public final void onChanged(Boolean boolean0) {
                KakaoTVAlertLayout.this.onChangedVisibleCloseButton((boolean0 == null ? true : boolean0.booleanValue()));
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((Boolean)object0));
            }
        });
    }

    public final void setThirdButton(String s) {
        A.checkNotNullParameter(s, "third");
        TextView textView0 = this.textThird;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("textThird");
        }
        textView0.setOnClickListener(this);
        TextView textView1 = this.textThird;
        if(textView1 == null) {
            A.throwUninitializedPropertyAccessException("textThird");
        }
        textView1.setText((TextUtils.isEmpty(s) ? this.getContext().getString(string.kakaotv_alert_btn_ok) : s));
        TextView textView2 = this.textThird;
        if(textView2 == null) {
            A.throwUninitializedPropertyAccessException("textThird");
        }
        textView2.setContentDescription(AccessibilityUtils.getAccessibilityButtonDescription(this.getContext(), s));
        TextView textView3 = this.textThird;
        if(textView3 == null) {
            A.throwUninitializedPropertyAccessException("textThird");
        }
        KotlinUtils.visible(textView3);
    }
}

