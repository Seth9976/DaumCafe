package com.kakao.tv.player.view.error;

import U7.l;
import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.ImageView;
import android.widget.TextView;
import com.kakao.tv.common.model.KakaoTVEnums.ScreenMode;
import com.kakao.tv.player.R.color;
import com.kakao.tv.player.R.dimen;
import com.kakao.tv.player.R.drawable;
import com.kakao.tv.player.R.id;
import com.kakao.tv.player.R.layout;
import com.kakao.tv.player.R.string;
import com.kakao.tv.player.utils.AndroidUtils;
import com.kakao.tv.player.utils.KotlinUtils;
import java.util.HashMap;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import u0.h;

@SuppressLint({"ViewConstructor"})
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001D\b\u0016\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\n\b\u0003\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u00A2\u0006\u0004\b\u0007\u0010\bB\'\b\u0016\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\b\u0010\n\u001A\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u00A2\u0006\u0004\b\u0007\u0010\u000BB/\b\u0016\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\b\u0010\n\u001A\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001A\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u00A2\u0006\u0004\b\u0007\u0010\rJ#\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\u0004\u001A\u00020\u00032\n\b\u0001\u0010\u0006\u001A\u0004\u0018\u00010\u0005H\u0002\u00A2\u0006\u0004\b\u000F\u0010\bJ\u0015\u0010\u0012\u001A\u00020\u000E2\u0006\u0010\u0011\u001A\u00020\u0010\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001A\u00020\u000E2\u0006\u0010\u0015\u001A\u00020\u0014H\u0016\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001A\u00020\u000E2\u0006\u0010\u0018\u001A\u00020\u0010H\u0016\u00A2\u0006\u0004\b\u0019\u0010\u0013J\u0017\u0010\u001C\u001A\u00020\u000E2\u0006\u0010\u001B\u001A\u00020\u001AH\u0016\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\u0015\u0010\u001F\u001A\u00020\u000E2\u0006\u0010\u001E\u001A\u00020\u0010\u00A2\u0006\u0004\b\u001F\u0010\u0013J\u000F\u0010 \u001A\u00020\u000EH\u0016\u00A2\u0006\u0004\b \u0010!J\u000F\u0010\"\u001A\u00020\u000EH\u0016\u00A2\u0006\u0004\b\"\u0010!J\u000F\u0010#\u001A\u00020\u000EH\u0016\u00A2\u0006\u0004\b#\u0010!J\r\u0010$\u001A\u00020\u000E\u00A2\u0006\u0004\b$\u0010!J\u0017\u0010&\u001A\u00020\u000E2\b\u0010%\u001A\u0004\u0018\u00010\u0014\u00A2\u0006\u0004\b&\u0010\u0017R\u0016\u0010(\u001A\u00020\'8\u0002@\u0002X\u0082.\u00A2\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010*\u001A\u00020\'8\u0002@\u0002X\u0082.\u00A2\u0006\u0006\n\u0004\b*\u0010)R\u0016\u0010+\u001A\u00020\'8\u0002@\u0002X\u0082.\u00A2\u0006\u0006\n\u0004\b+\u0010)R\u0016\u0010-\u001A\u00020,8\u0002@\u0002X\u0082.\u00A2\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010/\u001A\u00020,8\u0002@\u0002X\u0082.\u00A2\u0006\u0006\n\u0004\b/\u0010.R\u0018\u00100\u001A\u0004\u0018\u00010\'8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b0\u0010)R\u0016\u00101\u001A\u00020\u00108\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b1\u00102R\u0016\u00103\u001A\u00020\u00108\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b3\u00102R\u0016\u00104\u001A\u00020\u00108\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b4\u00102R\u0016\u00105\u001A\u00020\u00108\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b5\u00102\u00A8\u00066"}, d2 = {"Lcom/kakao/tv/player/view/error/KakaoTVErrorViewAdditionalInfo;", "Lcom/kakao/tv/player/view/error/BaseErrorView;", "Landroid/view/View$OnClickListener;", "Landroid/content/Context;", "context", "", "resourceId", "<init>", "(Landroid/content/Context;Ljava/lang/Integer;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;Ljava/lang/Integer;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;ILjava/lang/Integer;)V", "Lkotlin/L;", "init", "", "value", "setNeedShowMiniController", "(Z)V", "", "message", "setMessage", "(Ljava/lang/String;)V", "visible", "onChangedVisibleCloseButton", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "needCheck", "setViewCertificationView", "minimalize", "()V", "normalize", "fullScreen", "confirmCertification", "code", "setCode", "Landroid/widget/ImageView;", "imageClose", "Landroid/widget/ImageView;", "imageErrorIcon", "imageErrorIconMini", "Landroid/widget/TextView;", "textErrorMessage", "Landroid/widget/TextView;", "textCertification", "imageRestore", "isNeedCertification", "Z", "isCertificated", "needShowMiniController", "isVisibleCloseButton", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KakaoTVErrorViewAdditionalInfo extends BaseErrorView implements View.OnClickListener {
    private HashMap _$_findViewCache;
    private ImageView imageClose;
    private ImageView imageErrorIcon;
    private ImageView imageErrorIconMini;
    private ImageView imageRestore;
    private boolean isCertificated;
    private boolean isNeedCertification;
    private boolean isVisibleCloseButton;
    private boolean needShowMiniController;
    private TextView textCertification;
    private TextView textErrorMessage;

    public KakaoTVErrorViewAdditionalInfo(Context context0, AttributeSet attributeSet0, int v, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.init(context0, integer0);
    }

    public KakaoTVErrorViewAdditionalInfo(Context context0, AttributeSet attributeSet0, int v, Integer integer0, int v1, s s0) {
        if((v1 & 8) != 0) {
            integer0 = null;
        }
        this(context0, attributeSet0, v, integer0);
    }

    public KakaoTVErrorViewAdditionalInfo(Context context0, AttributeSet attributeSet0, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, integer0);
    }

    public KakaoTVErrorViewAdditionalInfo(Context context0, AttributeSet attributeSet0, Integer integer0, int v, s s0) {
        if((v & 4) != 0) {
            integer0 = null;
        }
        this(context0, attributeSet0, integer0);
    }

    public KakaoTVErrorViewAdditionalInfo(Context context0, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, integer0);
    }

    public KakaoTVErrorViewAdditionalInfo(Context context0, Integer integer0, int v, s s0) {
        if((v & 2) != 0) {
            integer0 = null;
        }
        this(context0, integer0);
    }

    @Override  // com.kakao.tv.player.view.error.BaseErrorView
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap0 = this._$_findViewCache;
        if(hashMap0 != null) {
            hashMap0.clear();
        }
    }

    @Override  // com.kakao.tv.player.view.error.BaseErrorView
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

    public final void confirmCertification() {
        TextView textView0 = this.textCertification;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("textCertification");
        }
        textView0.setText(string.kakaotv_certification_complete);
        this.isCertificated = true;
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void fullScreen() {
        ImageView imageView0 = this.imageClose;
        if(imageView0 == null) {
            A.throwUninitializedPropertyAccessException("imageClose");
        }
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
        imageView0.setLayoutParams(viewGroup$LayoutParams0);
        ImageView imageView2 = this.imageClose;
        if(imageView2 == null) {
            A.throwUninitializedPropertyAccessException("imageClose");
        }
        imageView2.setImageResource(drawable.ktv_selector_btn_close);
        ImageView imageView3 = this.imageClose;
        if(imageView3 == null) {
            A.throwUninitializedPropertyAccessException("imageClose");
        }
        KotlinUtils.setVisible(imageView3, this.isVisibleCloseButton);
        KotlinUtils.gone(this.imageRestore);
        TextView textView0 = this.textCertification;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("textCertification");
        }
        KotlinUtils.setVisible(textView0, this.isNeedCertification);
        TextView textView1 = this.textErrorMessage;
        if(textView1 == null) {
            A.throwUninitializedPropertyAccessException("textErrorMessage");
        }
        KotlinUtils.visible(textView1);
        ImageView imageView4 = this.imageErrorIcon;
        if(imageView4 == null) {
            A.throwUninitializedPropertyAccessException("imageErrorIcon");
        }
        KotlinUtils.visible(imageView4);
        ImageView imageView5 = this.imageErrorIconMini;
        if(imageView5 == null) {
            A.throwUninitializedPropertyAccessException("imageErrorIconMini");
        }
        KotlinUtils.gone(imageView5);
    }

    private final void init(Context context0, Integer integer0) {
        View.inflate(context0, (integer0 == null ? layout.ktv_player_error_layout_adult : ((int)integer0)), this);
        this.setBackgroundColor(h.getColor(context0, color.ktv_c_FF2A2A2A));
        View view0 = this.findViewById(id.ktv_image_close);
        A.checkNotNullExpressionValue(view0, "findViewById(R.id.ktv_image_close)");
        this.imageClose = (ImageView)view0;
        if(((ImageView)view0) == null) {
            A.throwUninitializedPropertyAccessException("imageClose");
        }
        ((ImageView)view0).setOnClickListener(this);
        View view1 = this.findViewById(id.ktv_image_restore);
        this.imageRestore = (ImageView)view1;
        KotlinUtils.clickWithDebounce$default(((ImageView)view1), 0L, new l() {
            {
                KakaoTVErrorViewAdditionalInfo.this = kakaoTVErrorViewAdditionalInfo0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                OnKakaoTVErrorViewListener baseErrorView$OnKakaoTVErrorViewListener0 = KakaoTVErrorViewAdditionalInfo.this.getListener();
                if(baseErrorView$OnKakaoTVErrorViewListener0 != null) {
                    baseErrorView$OnKakaoTVErrorViewListener0.onRestoreClick();
                }
            }
        }, 1, null);
        View view2 = this.findViewById(id.image_error_icon);
        A.checkNotNullExpressionValue(view2, "findViewById(R.id.image_error_icon)");
        this.imageErrorIcon = (ImageView)view2;
        View view3 = this.findViewById(id.image_error_icon_mini);
        A.checkNotNullExpressionValue(view3, "findViewById(R.id.image_error_icon_mini)");
        this.imageErrorIconMini = (ImageView)view3;
        if(((ImageView)view3) == null) {
            A.throwUninitializedPropertyAccessException("imageErrorIconMini");
        }
        ((ImageView)view3).setVisibility(8);
        View view4 = this.findViewById(id.text_error_message);
        A.checkNotNullExpressionValue(view4, "findViewById(R.id.text_error_message)");
        this.textErrorMessage = (TextView)view4;
        View view5 = this.findViewById(id.text_certification);
        A.checkNotNullExpressionValue(view5, "findViewById(R.id.text_certification)");
        this.textCertification = (TextView)view5;
        if(((TextView)view5) == null) {
            A.throwUninitializedPropertyAccessException("textCertification");
        }
        ((TextView)view5).setOnClickListener(this);
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void minimalize() {
        ImageView imageView0 = this.imageClose;
        if(imageView0 == null) {
            A.throwUninitializedPropertyAccessException("imageClose");
        }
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
        imageView0.setLayoutParams(viewGroup$LayoutParams0);
        ImageView imageView2 = this.imageClose;
        if(imageView2 == null) {
            A.throwUninitializedPropertyAccessException("imageClose");
        }
        imageView2.setImageResource(drawable.ktv_selector_btn_s_close);
        ImageView imageView3 = this.imageClose;
        if(imageView3 == null) {
            A.throwUninitializedPropertyAccessException("imageClose");
        }
        KotlinUtils.setVisible(imageView3, this.needShowMiniController);
        KotlinUtils.setVisible(this.imageRestore, this.needShowMiniController);
        TextView textView0 = this.textCertification;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("textCertification");
        }
        textView0.setVisibility(8);
        TextView textView1 = this.textErrorMessage;
        if(textView1 == null) {
            A.throwUninitializedPropertyAccessException("textErrorMessage");
        }
        textView1.setVisibility(8);
        ImageView imageView4 = this.imageErrorIcon;
        if(imageView4 == null) {
            A.throwUninitializedPropertyAccessException("imageErrorIcon");
        }
        imageView4.setVisibility(8);
        ImageView imageView5 = this.imageErrorIconMini;
        if(imageView5 == null) {
            A.throwUninitializedPropertyAccessException("imageErrorIconMini");
        }
        imageView5.setVisibility(0);
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void normalize() {
        ImageView imageView0 = this.imageClose;
        if(imageView0 == null) {
            A.throwUninitializedPropertyAccessException("imageClose");
        }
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
        imageView0.setLayoutParams(viewGroup$LayoutParams0);
        ImageView imageView2 = this.imageClose;
        if(imageView2 == null) {
            A.throwUninitializedPropertyAccessException("imageClose");
        }
        imageView2.setImageResource(drawable.ktv_selector_btn_close);
        ImageView imageView3 = this.imageClose;
        if(imageView3 == null) {
            A.throwUninitializedPropertyAccessException("imageClose");
        }
        KotlinUtils.setVisible(imageView3, this.isVisibleCloseButton);
        KotlinUtils.gone(this.imageRestore);
        TextView textView0 = this.textCertification;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("textCertification");
        }
        KotlinUtils.setVisible(textView0, this.isNeedCertification);
        TextView textView1 = this.textErrorMessage;
        if(textView1 == null) {
            A.throwUninitializedPropertyAccessException("textErrorMessage");
        }
        KotlinUtils.visible(textView1);
        ImageView imageView4 = this.imageErrorIcon;
        if(imageView4 == null) {
            A.throwUninitializedPropertyAccessException("imageErrorIcon");
        }
        KotlinUtils.visible(imageView4);
        ImageView imageView5 = this.imageErrorIconMini;
        if(imageView5 == null) {
            A.throwUninitializedPropertyAccessException("imageErrorIconMini");
        }
        KotlinUtils.gone(imageView5);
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
        A.checkNotNullParameter(view0, "v");
        int v = view0.getId();
        if(v == id.ktv_image_close) {
            OnKakaoTVErrorViewListener baseErrorView$OnKakaoTVErrorViewListener0 = this.getListener();
            if(baseErrorView$OnKakaoTVErrorViewListener0 != null) {
                baseErrorView$OnKakaoTVErrorViewListener0.onCloseButtonClick();
            }
        }
        else if(v == id.text_certification) {
            if(this.isCertificated) {
                OnKakaoTVErrorViewListener baseErrorView$OnKakaoTVErrorViewListener1 = this.getListener();
                if(baseErrorView$OnKakaoTVErrorViewListener1 != null) {
                    baseErrorView$OnKakaoTVErrorViewListener1.onCertificationCompleteCheck();
                }
            }
            else {
                OnKakaoTVErrorViewListener baseErrorView$OnKakaoTVErrorViewListener2 = this.getListener();
                if(baseErrorView$OnKakaoTVErrorViewListener2 != null) {
                    baseErrorView$OnKakaoTVErrorViewListener2.onOpenLink();
                }
            }
        }
    }

    public final void setCode(String s) {
        int v;
        if(s == null) {
            v = 0;
        }
        else {
            switch(s) {
                case "AgeLimited18": 
                case "AgeLimited19": 
                case "Need19Login": 
                case "NeedAuth18": 
                case "NeedAuth19": {
                    v = drawable.ktv_19_info;
                    break;
                }
                case "AgeLimitedLive19": 
                case "NeedAuthLive19": {
                    v = drawable.ktv_ic_tough;
                    break;
                }
                default: {
                    v = 0;
                }
            }
        }
        ImageView imageView0 = this.imageErrorIcon;
        if(imageView0 == null) {
            A.throwUninitializedPropertyAccessException("imageErrorIcon");
        }
        imageView0.setImageResource(v);
    }

    @Override  // com.kakao.tv.player.view.error.BaseErrorView
    public void setMessage(String s) {
        A.checkNotNullParameter(s, "message");
        TextView textView0 = this.textErrorMessage;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("textErrorMessage");
        }
        textView0.setText(s);
    }

    public final void setNeedShowMiniController(boolean z) {
        this.needShowMiniController = z;
    }

    public final void setViewCertificationView(boolean z) {
        this.isNeedCertification = z;
        TextView textView0 = this.textCertification;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("textCertification");
        }
        textView0.setVisibility((this.isNeedCertification ? 0 : 8));
        TextView textView1 = this.textCertification;
        if(textView1 == null) {
            A.throwUninitializedPropertyAccessException("textCertification");
        }
        textView1.setText(string.kakaotv_go_for_certification);
        this.isCertificated = false;
    }
}

