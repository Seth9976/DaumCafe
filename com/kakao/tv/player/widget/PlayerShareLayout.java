package com.kakao.tv.player.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.kakao.tv.player.R.dimen;
import com.kakao.tv.player.R.id;
import com.kakao.tv.player.R.layout;
import com.kakao.tv.player.R.string;
import com.kakao.tv.player.listener.OnScreenSizeListener;
import com.kakao.tv.player.utils.AccessibilityUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000E\u0018\u0000 /2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002/0B\'\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001A\u00020\b\u00A2\u0006\u0004\b\n\u0010\u000BJ\u000F\u0010\r\u001A\u00020\fH\u0002\u00A2\u0006\u0004\b\r\u0010\u000EJ\u000F\u0010\u000F\u001A\u00020\fH\u0002\u00A2\u0006\u0004\b\u000F\u0010\u000EJ\u000F\u0010\u0010\u001A\u00020\fH\u0002\u00A2\u0006\u0004\b\u0010\u0010\u000EJ\u000F\u0010\u0011\u001A\u00020\fH\u0002\u00A2\u0006\u0004\b\u0011\u0010\u000EJ\u000F\u0010\u0012\u001A\u00020\fH\u0002\u00A2\u0006\u0004\b\u0012\u0010\u000EJ\u000F\u0010\u0013\u001A\u00020\fH\u0002\u00A2\u0006\u0004\b\u0013\u0010\u000EJ\u0015\u0010\u0016\u001A\u00020\f2\u0006\u0010\u0015\u001A\u00020\u0014\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001A\u001A\u00020\f2\u0006\u0010\u0019\u001A\u00020\u0018H\u0014\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u000F\u0010\u001C\u001A\u00020\fH\u0016\u00A2\u0006\u0004\b\u001C\u0010\u000EJ\u000F\u0010\u001D\u001A\u00020\fH\u0016\u00A2\u0006\u0004\b\u001D\u0010\u000EJ\u000F\u0010\u001E\u001A\u00020\fH\u0016\u00A2\u0006\u0004\b\u001E\u0010\u000EJ\u0017\u0010!\u001A\u00020\f2\u0006\u0010 \u001A\u00020\u001FH\u0016\u00A2\u0006\u0004\b!\u0010\"R\u0014\u0010$\u001A\u00020#8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010&\u001A\u00020\u001F8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b&\u0010\'R\u0014\u0010(\u001A\u00020\u001F8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b(\u0010\'R\u0014\u0010)\u001A\u00020\u001F8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b)\u0010\'R\u0014\u0010*\u001A\u00020\u001F8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b*\u0010\'R\u0014\u0010+\u001A\u00020\u001F8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b+\u0010\'R\u0018\u0010\u0015\u001A\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u0015\u0010,R\u0014\u0010-\u001A\u00020\b8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b-\u0010.\u00A8\u00061"}, d2 = {"Lcom/kakao/tv/player/widget/PlayerShareLayout;", "Landroid/widget/FrameLayout;", "Landroid/view/View$OnClickListener;", "Lcom/kakao/tv/player/listener/OnScreenSizeListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/L;", "shareToKakaoTalk", "()V", "shareToKakaoStory", "shareToFacebook", "copyUrlAndShowToast", "hideShareLayout", "updateViewMargins", "Lcom/kakao/tv/player/widget/PlayerShareLayout$OnPlayerShareLayoutListener;", "listener", "setOnPlayerShareLayoutListener", "(Lcom/kakao/tv/player/widget/PlayerShareLayout$OnPlayerShareLayoutListener;)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "minimalize", "normalize", "fullScreen", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "Landroid/widget/ImageView;", "imageClose", "Landroid/widget/ImageView;", "layoutWrapper", "Landroid/view/View;", "imageKakaoTalk", "imageKakaoStory", "imageFacebook", "imageCopyUrl", "Lcom/kakao/tv/player/widget/PlayerShareLayout$OnPlayerShareLayoutListener;", "layoutWidthThreshold", "I", "Companion", "OnPlayerShareLayoutListener", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class PlayerShareLayout extends FrameLayout implements View.OnClickListener, OnScreenSizeListener {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/kakao/tv/player/widget/PlayerShareLayout$Companion;", "", "()V", "FACEBOOK_WEB_SHARE_URL", "", "KAKAOSTORY_WEB_SHARE_URL", "KAKAOTV_FACEBOOK_APPID", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u000F\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000F\u0010\u0005\u001A\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000F\u0010\u0006\u001A\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J\u000F\u0010\u0007\u001A\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0004J\u000F\u0010\b\u001A\u00020\u0002H&¢\u0006\u0004\b\b\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/kakao/tv/player/widget/PlayerShareLayout$OnPlayerShareLayoutListener;", "", "Lkotlin/L;", "onHideShareLayout", "()V", "onShareToTalk", "onShareToKakaoStory", "onShareToFacebook", "onCopyUrlAndShowToast", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public interface OnPlayerShareLayoutListener {
        void onCopyUrlAndShowToast();

        void onHideShareLayout();

        void onShareToFacebook();

        void onShareToKakaoStory();

        void onShareToTalk();
    }

    public static final Companion Companion = null;
    public static final String FACEBOOK_WEB_SHARE_URL = "https://www.facebook.com/dialog/share";
    public static final String KAKAOSTORY_WEB_SHARE_URL = "https://story.kakao.com/share";
    public static final String KAKAOTV_FACEBOOK_APPID = "378199305877620";
    private HashMap _$_findViewCache;
    private final ImageView imageClose;
    private final View imageCopyUrl;
    private final View imageFacebook;
    private final View imageKakaoStory;
    private final View imageKakaoTalk;
    private final int layoutWidthThreshold;
    private final View layoutWrapper;
    private OnPlayerShareLayoutListener listener;

    static {
        PlayerShareLayout.Companion = new Companion(null);
    }

    public PlayerShareLayout(Context context0) {
        this(context0, null, 0, 6, null);
    }

    public PlayerShareLayout(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0, 4, null);
    }

    public PlayerShareLayout(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.layoutWidthThreshold = context0.getResources().getDimensionPixelSize(dimen.ktv_layout_width_size_threshold_dp);
        View.inflate(context0, layout.ktv_player_share_layout, this);
        this.setOnClickListener(this);
        View view0 = this.findViewById(id.ktv_image_close);
        A.checkNotNullExpressionValue(view0, "findViewById(R.id.ktv_image_close)");
        this.imageClose = (ImageView)view0;
        ((ImageView)view0).setOnClickListener(this);
        View view1 = this.findViewById(id.layout_setting_wrapper);
        A.checkNotNullExpressionValue(view1, "findViewById(R.id.layout_setting_wrapper)");
        this.layoutWrapper = view1;
        view1.setOnClickListener(this);
        this.findViewById(id.text_kakao_talk).setOnClickListener(this);
        View view2 = this.findViewById(id.image_kakao_talk);
        A.checkNotNullExpressionValue(view2, "findViewById(R.id.image_kakao_talk)");
        this.imageKakaoTalk = view2;
        view2.setOnClickListener(this);
        view2.setContentDescription(AccessibilityUtils.getAccessibilityButtonDescription(this.getContext(), string.kakaotv_share_kakaotalk));
        this.findViewById(id.text_kakao_story).setOnClickListener(this);
        View view3 = this.findViewById(id.image_kakao_story);
        A.checkNotNullExpressionValue(view3, "findViewById(R.id.image_kakao_story)");
        this.imageKakaoStory = view3;
        view3.setOnClickListener(this);
        view3.setContentDescription(AccessibilityUtils.getAccessibilityButtonDescription(this.getContext(), string.kakaotv_share_kakaostory));
        this.findViewById(id.text_facebook).setOnClickListener(this);
        View view4 = this.findViewById(id.image_facebook);
        A.checkNotNullExpressionValue(view4, "findViewById(R.id.image_facebook)");
        this.imageFacebook = view4;
        view4.setOnClickListener(this);
        view4.setContentDescription(AccessibilityUtils.getAccessibilityButtonDescription(this.getContext(), string.kakaotv_share_facebook));
        this.findViewById(id.text_copy_url).setOnClickListener(this);
        View view5 = this.findViewById(id.image_copy_url);
        A.checkNotNullExpressionValue(view5, "findViewById(R.id.image_copy_url)");
        this.imageCopyUrl = view5;
        view5.setOnClickListener(this);
        view5.setContentDescription(AccessibilityUtils.getAccessibilityButtonDescription(this.getContext(), string.kakaotv_share_url));
        this.setOnClickListener(com.kakao.tv.player.widget.PlayerShareLayout.1.INSTANCE);
        this.updateViewMargins();

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u00032\u000E\u0010\u0002\u001A\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroid/view/View;", "kotlin.jvm.PlatformType", "it", "Lkotlin/L;", "onClick", "(Landroid/view/View;)V", "<anonymous>"}, k = 3, mv = {1, 4, 1})
        final class com.kakao.tv.player.widget.PlayerShareLayout.1 implements View.OnClickListener {
            public static final com.kakao.tv.player.widget.PlayerShareLayout.1 INSTANCE;

            static {
                com.kakao.tv.player.widget.PlayerShareLayout.1.INSTANCE = new com.kakao.tv.player.widget.PlayerShareLayout.1();
            }

            public com.kakao.tv.player.widget.PlayerShareLayout.1() {
                super();
            }

            @Override  // android.view.View$OnClickListener
            public final void onClick(View view0) {
            }
        }

    }

    public PlayerShareLayout(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap0 = this._$_findViewCache;
        if(hashMap0 != null) {
            hashMap0.clear();
        }
    }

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

    private final void copyUrlAndShowToast() {
        OnPlayerShareLayoutListener playerShareLayout$OnPlayerShareLayoutListener0 = this.listener;
        if(playerShareLayout$OnPlayerShareLayoutListener0 != null) {
            playerShareLayout$OnPlayerShareLayoutListener0.onCopyUrlAndShowToast();
        }
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void fullScreen() {
    }

    private final void hideShareLayout() {
        OnPlayerShareLayoutListener playerShareLayout$OnPlayerShareLayoutListener0 = this.listener;
        if(playerShareLayout$OnPlayerShareLayoutListener0 != null) {
            playerShareLayout$OnPlayerShareLayoutListener0.onHideShareLayout();
        }
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void minimalize() {
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void normalize() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        A.checkNotNullParameter(view0, "v");
        int v = view0.getId();
        if(v == id.image_kakao_talk || v == id.text_kakao_talk) {
            this.shareToKakaoTalk();
            return;
        }
        if(v == id.image_kakao_story || v == id.text_kakao_story) {
            this.shareToKakaoStory();
            return;
        }
        if(v == id.image_facebook || v == id.text_facebook) {
            this.shareToFacebook();
            return;
        }
        if(v == id.image_copy_url || v == id.text_copy_url) {
            this.copyUrlAndShowToast();
            return;
        }
        if(v == id.ktv_image_close || v == id.layout_setting_wrapper) {
            this.hideShareLayout();
        }
    }

    @Override  // android.view.View
    public void onConfigurationChanged(Configuration configuration0) {
        A.checkNotNullParameter(configuration0, "newConfig");
        super.onConfigurationChanged(configuration0);
        this.updateViewMargins();
    }

    public final void setOnPlayerShareLayoutListener(OnPlayerShareLayoutListener playerShareLayout$OnPlayerShareLayoutListener0) {
        A.checkNotNullParameter(playerShareLayout$OnPlayerShareLayoutListener0, "listener");
        this.listener = playerShareLayout$OnPlayerShareLayoutListener0;
    }

    private final void shareToFacebook() {
        OnPlayerShareLayoutListener playerShareLayout$OnPlayerShareLayoutListener0 = this.listener;
        if(playerShareLayout$OnPlayerShareLayoutListener0 != null) {
            playerShareLayout$OnPlayerShareLayoutListener0.onShareToFacebook();
        }
    }

    private final void shareToKakaoStory() {
        OnPlayerShareLayoutListener playerShareLayout$OnPlayerShareLayoutListener0 = this.listener;
        if(playerShareLayout$OnPlayerShareLayoutListener0 != null) {
            playerShareLayout$OnPlayerShareLayoutListener0.onShareToKakaoStory();
        }
    }

    private final void shareToKakaoTalk() {
        OnPlayerShareLayoutListener playerShareLayout$OnPlayerShareLayoutListener0 = this.listener;
        if(playerShareLayout$OnPlayerShareLayoutListener0 != null) {
            playerShareLayout$OnPlayerShareLayoutListener0.onShareToTalk();
        }
    }

    private final void updateViewMargins() {
        Resources resources0 = this.getResources();
        Resources resources1 = this.getResources();
        A.checkNotNullExpressionValue(resources1, "resources");
        int v = resources0.getDimensionPixelSize((resources1.getDisplayMetrics().widthPixels > this.layoutWidthThreshold ? dimen.ktv_setting_button_margin : dimen.ktv_setting_button_margin_small));
        View view0 = this.imageKakaoTalk;
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = null;
        if(!(viewGroup$LayoutParams0 instanceof ViewGroup.MarginLayoutParams)) {
            viewGroup$LayoutParams0 = null;
        }
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams1 = (ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0;
        if(viewGroup$MarginLayoutParams1 == null) {
            viewGroup$MarginLayoutParams1 = null;
        }
        else {
            viewGroup$MarginLayoutParams1.setMarginEnd(v);
        }
        view0.setLayoutParams(viewGroup$MarginLayoutParams1);
        View view1 = this.imageKakaoStory;
        ViewGroup.LayoutParams viewGroup$LayoutParams1 = view1.getLayoutParams();
        if(!(viewGroup$LayoutParams1 instanceof ViewGroup.MarginLayoutParams)) {
            viewGroup$LayoutParams1 = null;
        }
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams2 = (ViewGroup.MarginLayoutParams)viewGroup$LayoutParams1;
        if(viewGroup$MarginLayoutParams2 == null) {
            viewGroup$MarginLayoutParams2 = null;
        }
        else {
            viewGroup$MarginLayoutParams2.setMarginEnd(v);
        }
        view1.setLayoutParams(viewGroup$MarginLayoutParams2);
        View view2 = this.imageFacebook;
        ViewGroup.LayoutParams viewGroup$LayoutParams2 = view2.getLayoutParams();
        if(!(viewGroup$LayoutParams2 instanceof ViewGroup.MarginLayoutParams)) {
            viewGroup$LayoutParams2 = null;
        }
        if(((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams2) != null) {
            ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams2).setMarginEnd(v);
            viewGroup$MarginLayoutParams0 = (ViewGroup.MarginLayoutParams)viewGroup$LayoutParams2;
        }
        view2.setLayoutParams(viewGroup$MarginLayoutParams0);
    }
}

