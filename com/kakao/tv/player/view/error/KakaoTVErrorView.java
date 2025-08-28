package com.kakao.tv.player.view.error;

import U7.l;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.kakao.tv.common.model.KakaoTVEnums.ScreenMode;
import com.kakao.tv.player.R.dimen;
import com.kakao.tv.player.R.drawable;
import com.kakao.tv.player.R.id;
import com.kakao.tv.player.R.layout;
import com.kakao.tv.player.R.string;
import com.kakao.tv.player.listener.OnComponentStateListener;
import com.kakao.tv.player.utils.AndroidUtils;
import com.kakao.tv.player.utils.KotlinUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 .2\u00020\u00012\u00020\u0002:\u0002./B\'\b\u0007\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001A\u00020\u0007\u00A2\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000E\u001A\u00020\r2\u0006\u0010\f\u001A\u00020\u000B\u00A2\u0006\u0004\b\u000E\u0010\u000FJ\u001D\u0010\u0013\u001A\u00020\r2\u0006\u0010\u0010\u001A\u00020\u00072\u0006\u0010\u0012\u001A\u00020\u0011\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001A\u00020\r2\u0006\u0010\u0015\u001A\u00020\u0011H\u0016\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001A\u00020\r2\u0006\u0010\u0018\u001A\u00020\u000BH\u0016\u00A2\u0006\u0004\b\u0019\u0010\u000FJ\u000F\u0010\u001A\u001A\u00020\rH\u0016\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u000F\u0010\u001C\u001A\u00020\rH\u0016\u00A2\u0006\u0004\b\u001C\u0010\u001BJ\u000F\u0010\u001D\u001A\u00020\rH\u0016\u00A2\u0006\u0004\b\u001D\u0010\u001BR\u0016\u0010\u001F\u001A\u0004\u0018\u00010\u001E8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u001F\u0010 R\u0016\u0010!\u001A\u0004\u0018\u00010\u001E8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b!\u0010 R\u0016\u0010#\u001A\u0004\u0018\u00010\"8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010%\u001A\u0004\u0018\u00010\"8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b%\u0010$R\u0016\u0010&\u001A\u0004\u0018\u00010\"8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b&\u0010$R\u0016\u0010(\u001A\u0004\u0018\u00010\'8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010*\u001A\u0004\u0018\u00010\u001E8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b*\u0010 R\u0016\u0010+\u001A\u00020\u000B8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010-\u001A\u00020\u000B8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b-\u0010,\u00A8\u00060"}, d2 = {"Lcom/kakao/tv/player/view/error/KakaoTVErrorView;", "Lcom/kakao/tv/player/view/error/BaseErrorView;", "Lcom/kakao/tv/player/listener/OnComponentStateListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "value", "Lkotlin/L;", "setNeedShowMiniController", "(Z)V", "errorViewStatus", "", "linkLabel", "setErrorStatus", "(ILjava/lang/String;)V", "message", "setMessage", "(Ljava/lang/String;)V", "visible", "onChangedVisibleCloseButton", "minimalize", "()V", "normalize", "fullScreen", "Landroid/widget/ImageView;", "imageClose", "Landroid/widget/ImageView;", "imageMiniIcon", "Landroid/widget/TextView;", "textErrorMessage", "Landroid/widget/TextView;", "textLink", "textRetry", "Landroidx/appcompat/widget/LinearLayoutCompat;", "layoutError", "Landroidx/appcompat/widget/LinearLayoutCompat;", "imageRestore", "needShowMiniController", "Z", "isVisibleCloseButton", "Companion", "ErrorViewStatus", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KakaoTVErrorView extends BaseErrorView implements OnComponentStateListener {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/kakao/tv/player/view/error/KakaoTVErrorView$Companion;", "", "()V", "ERROR_LINK", "", "ERROR_NONE", "ERROR_RETRY", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001B\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/kakao/tv/player/view/error/KakaoTVErrorView$ErrorViewStatus;", "", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public @interface ErrorViewStatus {
    }

    public static final Companion Companion = null;
    public static final int ERROR_LINK = 3;
    public static final int ERROR_NONE = 1;
    public static final int ERROR_RETRY = 2;
    private HashMap _$_findViewCache;
    private final ImageView imageClose;
    private final ImageView imageMiniIcon;
    private final ImageView imageRestore;
    private boolean isVisibleCloseButton;
    private final LinearLayoutCompat layoutError;
    private boolean needShowMiniController;
    private final TextView textErrorMessage;
    private final TextView textLink;
    private final TextView textRetry;

    static {
        KakaoTVErrorView.Companion = new Companion(null);
    }

    public KakaoTVErrorView(Context context0) {
        this(context0, null, 0, 6, null);
    }

    public KakaoTVErrorView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0, 4, null);
    }

    public KakaoTVErrorView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        View.inflate(context0, layout.ktv_player_error_layout, this);
        View view0 = this.findViewById(id.ktv_image_close);
        this.imageClose = (ImageView)view0;
        KotlinUtils.clickWithDebounce$default(((ImageView)view0), 0L, new l() {
            {
                KakaoTVErrorView.this = kakaoTVErrorView0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                OnKakaoTVErrorViewListener baseErrorView$OnKakaoTVErrorViewListener0 = KakaoTVErrorView.this.getListener();
                if(baseErrorView$OnKakaoTVErrorViewListener0 != null) {
                    baseErrorView$OnKakaoTVErrorViewListener0.onCloseButtonClick();
                }
            }
        }, 1, null);
        View view1 = this.findViewById(id.ktv_image_restore);
        this.imageRestore = (ImageView)view1;
        KotlinUtils.clickWithDebounce$default(((ImageView)view1), 0L, new l() {
            {
                KakaoTVErrorView.this = kakaoTVErrorView0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                OnKakaoTVErrorViewListener baseErrorView$OnKakaoTVErrorViewListener0 = KakaoTVErrorView.this.getListener();
                if(baseErrorView$OnKakaoTVErrorViewListener0 != null) {
                    baseErrorView$OnKakaoTVErrorViewListener0.onRestoreClick();
                }
            }
        }, 1, null);
        this.textErrorMessage = (TextView)this.findViewById(id.text_error_message);
        View view2 = this.findViewById(id.text_retry);
        this.textRetry = (TextView)view2;
        KotlinUtils.clickWithDebounce$default(((TextView)view2), 0L, new l() {
            {
                KakaoTVErrorView.this = kakaoTVErrorView0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                OnKakaoTVErrorViewListener baseErrorView$OnKakaoTVErrorViewListener0 = KakaoTVErrorView.this.getListener();
                if(baseErrorView$OnKakaoTVErrorViewListener0 != null) {
                    baseErrorView$OnKakaoTVErrorViewListener0.onErrorRetry();
                }
            }
        }, 1, null);
        this.layoutError = (LinearLayoutCompat)this.findViewById(id.layout_error);
        View view3 = this.findViewById(id.btn_mini_error_retry);
        this.imageMiniIcon = (ImageView)view3;
        KotlinUtils.clickWithDebounce$default(((ImageView)view3), 0L, new l() {
            {
                KakaoTVErrorView.this = kakaoTVErrorView0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                OnKakaoTVErrorViewListener baseErrorView$OnKakaoTVErrorViewListener0 = KakaoTVErrorView.this.getListener();
                if(baseErrorView$OnKakaoTVErrorViewListener0 != null) {
                    baseErrorView$OnKakaoTVErrorViewListener0.onClickMiniMode();
                }
            }
        }, 1, null);
        View view4 = this.findViewById(id.text_link);
        this.textLink = (TextView)view4;
        KotlinUtils.clickWithDebounce$default(((TextView)view4), 0L, new l(context0) {
            final Context $context;

            {
                KakaoTVErrorView.this = kakaoTVErrorView0;
                this.$context = context0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                TextView textView0 = KakaoTVErrorView.access$getTextLink$p(KakaoTVErrorView.this);
                A.checkNotNullExpressionValue(textView0, "textLink");
                if(TextUtils.equals(textView0.getText(), AndroidUtils.getResString(this.$context, string.kakaotv_login))) {
                    OnKakaoTVErrorViewListener baseErrorView$OnKakaoTVErrorViewListener0 = KakaoTVErrorView.this.getListener();
                    if(baseErrorView$OnKakaoTVErrorViewListener0 != null) {
                        baseErrorView$OnKakaoTVErrorViewListener0.onOpenKakaoAuthLogin();
                    }
                }
                else {
                    OnKakaoTVErrorViewListener baseErrorView$OnKakaoTVErrorViewListener1 = KakaoTVErrorView.this.getListener();
                    if(baseErrorView$OnKakaoTVErrorViewListener1 != null) {
                        baseErrorView$OnKakaoTVErrorViewListener1.onOpenLink();
                    }
                }
            }
        }, 1, null);
    }

    public KakaoTVErrorView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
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

    public static final TextView access$getTextLink$p(KakaoTVErrorView kakaoTVErrorView0) {
        return kakaoTVErrorView0.textLink;
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void fullScreen() {
        ViewGroup.LayoutParams viewGroup$LayoutParams0;
        this.setScreenMode(ScreenMode.FULL);
        KotlinUtils.gone(this.imageMiniIcon);
        KotlinUtils.visible(this.layoutError);
        KotlinUtils.gone(this.imageRestore);
        ImageView imageView0 = this.imageClose;
        if(imageView0 == null) {
            viewGroup$LayoutParams0 = null;
        }
        else {
            viewGroup$LayoutParams0 = imageView0.getLayoutParams();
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
        }
        ImageView imageView1 = this.imageClose;
        if(imageView1 != null) {
            imageView1.setLayoutParams(viewGroup$LayoutParams0);
        }
        ImageView imageView2 = this.imageClose;
        if(imageView2 != null) {
            imageView2.setImageResource(drawable.ktv_selector_btn_close);
        }
        KotlinUtils.visible(this.imageClose);
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void minimalize() {
        ViewGroup.LayoutParams viewGroup$LayoutParams0;
        this.setScreenMode(ScreenMode.MINI);
        KotlinUtils.gone(this.layoutError);
        ImageView imageView0 = this.imageClose;
        if(imageView0 == null) {
            viewGroup$LayoutParams0 = null;
        }
        else {
            viewGroup$LayoutParams0 = imageView0.getLayoutParams();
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
        }
        ImageView imageView1 = this.imageClose;
        if(imageView1 != null) {
            imageView1.setLayoutParams(viewGroup$LayoutParams0);
        }
        ImageView imageView2 = this.imageClose;
        if(imageView2 != null) {
            imageView2.setImageResource(drawable.ktv_selector_btn_s_close);
        }
        ImageView imageView3 = this.imageClose;
        if(imageView3 != null) {
            KotlinUtils.setVisible(imageView3, this.needShowMiniController);
        }
        KotlinUtils.setVisible(this.imageRestore, this.needShowMiniController);
        KotlinUtils.visible(this.imageMiniIcon);
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void normalize() {
        ViewGroup.LayoutParams viewGroup$LayoutParams0;
        this.setScreenMode(ScreenMode.NORMAL);
        KotlinUtils.gone(this.imageMiniIcon);
        KotlinUtils.visible(this.layoutError);
        KotlinUtils.gone(this.imageRestore);
        ImageView imageView0 = this.imageClose;
        if(imageView0 == null) {
            viewGroup$LayoutParams0 = null;
        }
        else {
            viewGroup$LayoutParams0 = imageView0.getLayoutParams();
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
        }
        ImageView imageView1 = this.imageClose;
        if(imageView1 != null) {
            imageView1.setLayoutParams(viewGroup$LayoutParams0);
        }
        ImageView imageView2 = this.imageClose;
        if(imageView2 != null) {
            imageView2.setImageResource(drawable.ktv_selector_btn_close);
        }
        KotlinUtils.setVisible(this.imageClose, this.isVisibleCloseButton);
    }

    @Override  // com.kakao.tv.player.listener.OnComponentStateListener
    public void onChangedVisibleCloseButton(boolean z) {
        this.isVisibleCloseButton = z;
        KotlinUtils.setVisible(this.imageClose, this.getScreenMode() != ScreenMode.MINI && z || this.needShowMiniController);
    }

    public final void setErrorStatus(int v, String s) {
        A.checkNotNullParameter(s, "linkLabel");
        switch(v) {
            case 1: {
                KotlinUtils.gone(this.textRetry);
                KotlinUtils.gone(this.textLink);
                return;
            }
            case 2: {
                KotlinUtils.visible(this.textRetry);
                KotlinUtils.gone(this.textLink);
                return;
            }
            case 3: {
                KotlinUtils.gone(this.textRetry);
                KotlinUtils.visible(this.textLink);
                TextView textView0 = this.textLink;
                if(textView0 != null) {
                    textView0.setText(s);
                }
            }
        }
    }

    @Override  // com.kakao.tv.player.view.error.BaseErrorView
    public void setMessage(String s) {
        A.checkNotNullParameter(s, "message");
        TextView textView0 = this.textErrorMessage;
        if(textView0 != null) {
            textView0.setText(s);
        }
        ImageView imageView0 = this.imageMiniIcon;
        if(imageView0 != null) {
            imageView0.setContentDescription(s);
        }
    }

    public final void setNeedShowMiniController(boolean z) {
        this.needShowMiniController = z;
    }
}

