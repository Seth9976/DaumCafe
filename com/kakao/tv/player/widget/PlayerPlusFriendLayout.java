package com.kakao.tv.player.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Y;
import com.kakao.tv.common.model.KakaoTVEnums.ScreenMode;
import com.kakao.tv.player.R.id;
import com.kakao.tv.player.R.layout;
import com.kakao.tv.player.R.string;
import com.kakao.tv.player.utils.KotlinUtils;
import com.kakao.tv.player.view.KakaoTVPlayerPresenter;
import com.kakao.tv.player.view.viewmodels.KTVControllerViewModel;
import com.kakao.tv.player.widget.image.KTVImageView;
import com.kakao.tv.player.widget.screensize.KTVScreenSizeLayout;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0001*B\u001D\b\u0016\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\n\b\u0003\u0010\u0006\u001A\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB\'\b\u0016\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\b\u0010\n\u001A\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\u0006\u001A\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\u000BB/\b\u0017\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\b\u0010\n\u001A\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001A\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001A\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\rJ#\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\u0004\u001A\u00020\u00032\n\b\u0001\u0010\u000E\u001A\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\bJ\u0015\u0010\u0013\u001A\u00020\u000F2\u0006\u0010\u0012\u001A\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001A\u00020\u000F2\u0006\u0010\u0016\u001A\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001B\u001A\u00020\u000F2\u0006\u0010\u001A\u001A\u00020\u0019H\u0016¢\u0006\u0004\b\u001B\u0010\u001CJ\u000F\u0010\u001D\u001A\u00020\u000FH\u0016¢\u0006\u0004\b\u001D\u0010\u001EJ\u000F\u0010\u001F\u001A\u00020\u000FH\u0016¢\u0006\u0004\b\u001F\u0010\u001EJ\u000F\u0010 \u001A\u00020\u000FH\u0016¢\u0006\u0004\b \u0010\u001ER\u0016\u0010\"\u001A\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010$\u001A\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010#R\u0016\u0010%\u001A\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010#R\u0016\u0010\'\u001A\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\'\u0010(R\u0018\u0010\u0016\u001A\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0016\u0010)¨\u0006+"}, d2 = {"Lcom/kakao/tv/player/widget/PlayerPlusFriendLayout;", "Lcom/kakao/tv/player/widget/screensize/KTVScreenSizeLayout;", "Landroid/view/View$OnClickListener;", "Landroid/content/Context;", "context", "", "layoutResourceId", "<init>", "(Landroid/content/Context;Ljava/lang/Integer;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;Ljava/lang/Integer;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;ILjava/lang/Integer;)V", "resourceId", "Lkotlin/L;", "init", "Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;", "presenter", "setPlayerPresenter", "(Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;)V", "Lcom/kakao/tv/player/widget/PlayerPlusFriendLayout$PlusFriendLayoutCallback;", "listener", "setPlusFriendAddListener", "(Lcom/kakao/tv/player/widget/PlayerPlusFriendLayout$PlusFriendLayoutCallback;)V", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "minimalize", "()V", "normalize", "fullScreen", "Landroid/widget/TextView;", "textPlusFriendName", "Landroid/widget/TextView;", "textPlusFriendAdd", "textPlusFriendHome", "Lcom/kakao/tv/player/widget/image/KTVImageView;", "imageProfileThumb", "Lcom/kakao/tv/player/widget/image/KTVImageView;", "Lcom/kakao/tv/player/widget/PlayerPlusFriendLayout$PlusFriendLayoutCallback;", "PlusFriendLayoutCallback", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class PlayerPlusFriendLayout extends KTVScreenSizeLayout implements View.OnClickListener {
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000F\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000F\u0010\u0005\u001A\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000F\u0010\u0006\u001A\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/kakao/tv/player/widget/PlayerPlusFriendLayout$PlusFriendLayoutCallback;", "", "Lkotlin/L;", "onClickAddPlusFriend", "()V", "onClickPlusFriendHome", "onClose", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public interface PlusFriendLayoutCallback {
        void onClickAddPlusFriend();

        void onClickPlusFriendHome();

        void onClose();
    }

    private HashMap _$_findViewCache;
    private KTVImageView imageProfileThumb;
    private PlusFriendLayoutCallback listener;
    private TextView textPlusFriendAdd;
    private TextView textPlusFriendHome;
    private TextView textPlusFriendName;

    public PlayerPlusFriendLayout(Context context0, AttributeSet attributeSet0, int v) {
        this(context0, attributeSet0, v, null, 8, null);
    }

    public PlayerPlusFriendLayout(Context context0, AttributeSet attributeSet0, int v, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.init(context0, integer0);
    }

    public PlayerPlusFriendLayout(Context context0, AttributeSet attributeSet0, int v, Integer integer0, int v1, s s0) {
        if((v1 & 8) != 0) {
            integer0 = null;
        }
        this(context0, attributeSet0, v, integer0);
    }

    public PlayerPlusFriendLayout(Context context0, AttributeSet attributeSet0, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, integer0);
    }

    public PlayerPlusFriendLayout(Context context0, AttributeSet attributeSet0, Integer integer0, int v, s s0) {
        if((v & 4) != 0) {
            integer0 = null;
        }
        this(context0, attributeSet0, integer0);
    }

    public PlayerPlusFriendLayout(Context context0, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, integer0);
    }

    public PlayerPlusFriendLayout(Context context0, Integer integer0, int v, s s0) {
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

    public static final KTVImageView access$getImageProfileThumb$p(PlayerPlusFriendLayout playerPlusFriendLayout0) {
        KTVImageView kTVImageView0 = playerPlusFriendLayout0.imageProfileThumb;
        if(kTVImageView0 == null) {
            A.throwUninitializedPropertyAccessException("imageProfileThumb");
        }
        return kTVImageView0;
    }

    public static final TextView access$getTextPlusFriendAdd$p(PlayerPlusFriendLayout playerPlusFriendLayout0) {
        TextView textView0 = playerPlusFriendLayout0.textPlusFriendAdd;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("textPlusFriendAdd");
        }
        return textView0;
    }

    public static final TextView access$getTextPlusFriendHome$p(PlayerPlusFriendLayout playerPlusFriendLayout0) {
        TextView textView0 = playerPlusFriendLayout0.textPlusFriendHome;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("textPlusFriendHome");
        }
        return textView0;
    }

    public static final TextView access$getTextPlusFriendName$p(PlayerPlusFriendLayout playerPlusFriendLayout0) {
        TextView textView0 = playerPlusFriendLayout0.textPlusFriendName;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("textPlusFriendName");
        }
        return textView0;
    }

    public static final void access$setImageProfileThumb$p(PlayerPlusFriendLayout playerPlusFriendLayout0, KTVImageView kTVImageView0) {
        playerPlusFriendLayout0.imageProfileThumb = kTVImageView0;
    }

    public static final void access$setTextPlusFriendAdd$p(PlayerPlusFriendLayout playerPlusFriendLayout0, TextView textView0) {
        playerPlusFriendLayout0.textPlusFriendAdd = textView0;
    }

    public static final void access$setTextPlusFriendHome$p(PlayerPlusFriendLayout playerPlusFriendLayout0, TextView textView0) {
        playerPlusFriendLayout0.textPlusFriendHome = textView0;
    }

    public static final void access$setTextPlusFriendName$p(PlayerPlusFriendLayout playerPlusFriendLayout0, TextView textView0) {
        playerPlusFriendLayout0.textPlusFriendName = textView0;
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void fullScreen() {
    }

    private final void init(Context context0, Integer integer0) {
        View.inflate(context0, (integer0 == null ? layout.ktv_player_plus_friend_layout : ((int)integer0)), this);
        this.setOnClickListener(this);
        View view0 = this.findViewById(id.ktv_image_profile_thumb);
        A.checkNotNullExpressionValue(view0, "findViewById(R.id.ktv_image_profile_thumb)");
        this.imageProfileThumb = (KTVImageView)view0;
        View view1 = this.findViewById(id.ktv_plus_friend_name);
        A.checkNotNullExpressionValue(view1, "findViewById(R.id.ktv_plus_friend_name)");
        this.textPlusFriendName = (TextView)view1;
        View view2 = this.findViewById(id.ktv_plus_friend_add);
        A.checkNotNullExpressionValue(view2, "findViewById(R.id.ktv_plus_friend_add)");
        this.textPlusFriendAdd = (TextView)view2;
        if(((TextView)view2) == null) {
            A.throwUninitializedPropertyAccessException("textPlusFriendAdd");
        }
        ((TextView)view2).setOnClickListener(this);
        View view3 = this.findViewById(id.ktv_plus_friend_home);
        A.checkNotNullExpressionValue(view3, "findViewById(R.id.ktv_plus_friend_home)");
        this.textPlusFriendHome = (TextView)view3;
        if(((TextView)view3) == null) {
            A.throwUninitializedPropertyAccessException("textPlusFriendHome");
        }
        ((TextView)view3).setOnClickListener(this);
        this.findViewById(id.ktv_image_close).setOnClickListener(this);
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
        if(v == id.ktv_plus_friend_add) {
            PlusFriendLayoutCallback playerPlusFriendLayout$PlusFriendLayoutCallback0 = this.listener;
            if(playerPlusFriendLayout$PlusFriendLayoutCallback0 != null) {
                playerPlusFriendLayout$PlusFriendLayoutCallback0.onClickAddPlusFriend();
            }
        }
        else if(v == id.ktv_plus_friend_home) {
            PlusFriendLayoutCallback playerPlusFriendLayout$PlusFriendLayoutCallback1 = this.listener;
            if(playerPlusFriendLayout$PlusFriendLayoutCallback1 != null) {
                playerPlusFriendLayout$PlusFriendLayoutCallback1.onClickPlusFriendHome();
            }
        }
        else if(v == id.ktv_image_close || A.areEqual(view0, this)) {
            PlusFriendLayoutCallback playerPlusFriendLayout$PlusFriendLayoutCallback2 = this.listener;
            if(playerPlusFriendLayout$PlusFriendLayoutCallback2 != null) {
                playerPlusFriendLayout$PlusFriendLayoutCallback2.onClose();
            }
        }
    }

    public final void setPlayerPresenter(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0) {
        A.checkNotNullParameter(kakaoTVPlayerPresenter0, "presenter");
        KTVControllerViewModel kTVControllerViewModel0 = kakaoTVPlayerPresenter0.getControllerViewModel();
        kTVControllerViewModel0.isPlusFriend().observe(this.getLifecycleOwner(), new Y() {
            {
                PlayerPlusFriendLayout.this = playerPlusFriendLayout0;
                super();
            }

            public final void onChanged(Boolean boolean0) {
                if(boolean0 != null) {
                    KotlinUtils.setVisible(PlayerPlusFriendLayout.access$getTextPlusFriendAdd$p(PlayerPlusFriendLayout.this), !boolean0.booleanValue());
                    KotlinUtils.setVisible(PlayerPlusFriendLayout.access$getTextPlusFriendHome$p(PlayerPlusFriendLayout.this), boolean0.booleanValue());
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((Boolean)object0));
            }
        });
        kTVControllerViewModel0.getPlusFriendName().observe(this.getLifecycleOwner(), new Y() {
            {
                PlayerPlusFriendLayout.this = playerPlusFriendLayout0;
                super();
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((String)object0));
            }

            public final void onChanged(String s) {
                PlayerPlusFriendLayout.access$getTextPlusFriendName$p(PlayerPlusFriendLayout.this).setText(s);
                PlayerPlusFriendLayout.access$getTextPlusFriendHome$p(PlayerPlusFriendLayout.this).setContentDescription(PlayerPlusFriendLayout.this.getResources().getString(string.content_description_plus_friend_home_layout, new Object[]{s}));
                PlayerPlusFriendLayout.access$getTextPlusFriendAdd$p(PlayerPlusFriendLayout.this).setContentDescription(PlayerPlusFriendLayout.this.getResources().getString(string.content_description_plus_friend_add_layout, new Object[]{s}));
            }
        });
        kTVControllerViewModel0.getPlusFriendThumbnail().observe(this.getLifecycleOwner(), new Y() {
            {
                PlayerPlusFriendLayout.this = playerPlusFriendLayout0;
                super();
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((String)object0));
            }

            public final void onChanged(String s) {
                KTVImageView kTVImageView0 = PlayerPlusFriendLayout.access$getImageProfileThumb$p(PlayerPlusFriendLayout.this);
                if(s == null) {
                    s = "";
                }
                KTVImageView.loadImage$default(kTVImageView0, s, false, null, 6, null);
            }
        });
        kakaoTVPlayerPresenter0.getCommonViewModel().getScreenMode().observe(this.getLifecycleOwner(), new Y() {
            {
                PlayerPlusFriendLayout.this = playerPlusFriendLayout0;
                super();
            }

            public final void onChanged(ScreenMode kakaoTVEnums$ScreenMode0) {
                if(kakaoTVEnums$ScreenMode0 != null) {
                    PlayerPlusFriendLayout.this.onChangedScreenMode(kakaoTVEnums$ScreenMode0);
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((ScreenMode)object0));
            }
        });
    }

    public final void setPlusFriendAddListener(PlusFriendLayoutCallback playerPlusFriendLayout$PlusFriendLayoutCallback0) {
        A.checkNotNullParameter(playerPlusFriendLayout$PlusFriendLayoutCallback0, "listener");
        this.listener = playerPlusFriendLayout$PlusFriendLayoutCallback0;
    }
}

