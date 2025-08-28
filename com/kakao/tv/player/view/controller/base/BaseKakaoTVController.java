package com.kakao.tv.player.view.controller.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Y;
import com.kakao.tv.common.model.KakaoTVEnums.ScreenMode;
import com.kakao.tv.common.model.KakaoTVEnums.VideoOrientationType;
import com.kakao.tv.player.factory.IFactory;
import com.kakao.tv.player.lifecycle.OnDestroyable;
import com.kakao.tv.player.lifecycle.SimpleLifecycleOwner;
import com.kakao.tv.player.listener.OnScreenSizeListener;
import com.kakao.tv.player.utils.AccessibilityUtils;
import com.kakao.tv.player.utils.KotlinUtils;
import com.kakao.tv.player.utils.animation.AnimationUtil;
import com.kakao.tv.player.view.KakaoTVPlayerPresenter;
import com.kakao.tv.player.view.button.KTVButtonMediator.ButtonData;
import com.kakao.tv.player.view.button.KTVButtonMediator;
import com.kakao.tv.player.view.models.VideoProgressData;
import com.kakao.tv.player.view.viewmodels.KTVActionViewModel;
import com.kakao.tv.player.view.viewmodels.KTVCommonViewModel;
import com.kakao.tv.player.view.viewmodels.KTVControllerViewModel;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000\u008A\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\u000F\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000 x2\u00020\u00012\u00020\u00022\u00020\u0003:\u0003xyzB\u0011\b\u0016\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u00A2\u0006\u0004\b\u0006\u0010\u0007B\u001B\b\u0016\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\b\u0010\t\u001A\u0004\u0018\u00010\b\u00A2\u0006\u0004\b\u0006\u0010\nB#\b\u0016\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\b\u0010\t\u001A\u0004\u0018\u00010\b\u0012\u0006\u0010\f\u001A\u00020\u000B\u00A2\u0006\u0004\b\u0006\u0010\rJ\u0017\u0010\u0010\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u000F0\u000EH$\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001A\u00020\u00142\u0006\u0010\u0013\u001A\u00020\u0012H&\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u000F\u0010\u0017\u001A\u00020\u0014H&\u00A2\u0006\u0004\b\u0017\u0010\u0018J\'\u0010\u001D\u001A\u00020\u00142\u0006\u0010\u001A\u001A\u00020\u00192\u0006\u0010\u001B\u001A\u00020\u00192\u0006\u0010\u001C\u001A\u00020\u0019H\u0014\u00A2\u0006\u0004\b\u001D\u0010\u001EJ\u0017\u0010!\u001A\u00020\u00142\u0006\u0010 \u001A\u00020\u001FH\u0014\u00A2\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001A\u00020\u00142\u0006\u0010#\u001A\u00020\u0012H\u0014\u00A2\u0006\u0004\b$\u0010\u0016J\u0017\u0010&\u001A\u00020\u00142\u0006\u0010%\u001A\u00020\u0012H\u0014\u00A2\u0006\u0004\b&\u0010\u0016J\u0017\u0010(\u001A\u00020\u00142\u0006\u0010\'\u001A\u00020\u0012H\u0014\u00A2\u0006\u0004\b(\u0010\u0016J\u0017\u0010*\u001A\u00020\u00142\u0006\u0010)\u001A\u00020\u0012H\u0014\u00A2\u0006\u0004\b*\u0010\u0016J\u0017\u0010,\u001A\u00020\u00142\u0006\u0010+\u001A\u00020\u0012H\u0014\u00A2\u0006\u0004\b,\u0010\u0016J\u0017\u0010.\u001A\u00020\u00142\u0006\u0010-\u001A\u00020\u0012H\u0014\u00A2\u0006\u0004\b.\u0010\u0016J\u0017\u00101\u001A\u00020\u00142\u0006\u00100\u001A\u00020/H\u0014\u00A2\u0006\u0004\b1\u00102J\u0017\u00104\u001A\u00020\u00142\u0006\u00103\u001A\u00020\u0012H\u0014\u00A2\u0006\u0004\b4\u0010\u0016J\u0017\u00105\u001A\u00020\u00142\u0006\u0010\u0013\u001A\u00020\u0012H\u0016\u00A2\u0006\u0004\b5\u0010\u0016J\u0019\u00107\u001A\u00020\u00142\b\u00106\u001A\u0004\u0018\u00010\u001FH\u0014\u00A2\u0006\u0004\b7\u0010\"J\u0017\u00108\u001A\u00020\u00142\u0006\u0010\u0013\u001A\u00020\u0012H\u0014\u00A2\u0006\u0004\b8\u0010\u0016J\u0015\u0010;\u001A\u00020\u00142\u0006\u0010:\u001A\u000209\u00A2\u0006\u0004\b;\u0010<J\u0015\u0010?\u001A\u00020\u00142\u0006\u0010>\u001A\u00020=\u00A2\u0006\u0004\b?\u0010@J\u0017\u0010C\u001A\u00020\u00142\u0006\u0010B\u001A\u00020AH\u0017\u00A2\u0006\u0004\bC\u0010DJ\u000F\u0010E\u001A\u00020\u0014H\u0004\u00A2\u0006\u0004\bE\u0010\u0018J\u000F\u0010F\u001A\u00020\u0014H\u0004\u00A2\u0006\u0004\bF\u0010\u0018J\u000F\u0010G\u001A\u00020\u0014H\u0016\u00A2\u0006\u0004\bG\u0010\u0018J\u000F\u0010H\u001A\u00020\u0014H\u0016\u00A2\u0006\u0004\bH\u0010\u0018J\u000F\u0010I\u001A\u00020\u0014H\u0016\u00A2\u0006\u0004\bI\u0010\u0018J\u000F\u0010J\u001A\u00020\u0014H\u0016\u00A2\u0006\u0004\bJ\u0010\u0018J\r\u0010K\u001A\u00020\u0014\u00A2\u0006\u0004\bK\u0010\u0018J\u0017\u0010K\u001A\u00020\u00142\u0006\u0010L\u001A\u00020\u0012H\u0016\u00A2\u0006\u0004\bK\u0010\u0016J\u000F\u0010M\u001A\u00020\u0014H\u0014\u00A2\u0006\u0004\bM\u0010\u0018J\u000F\u0010N\u001A\u00020\u0014H\u0014\u00A2\u0006\u0004\bN\u0010\u0018J\u000F\u0010O\u001A\u00020\u0014H\u0016\u00A2\u0006\u0004\bO\u0010\u0018J\u000F\u0010P\u001A\u00020\u0014H\u0014\u00A2\u0006\u0004\bP\u0010\u0018J\u000F\u0010Q\u001A\u00020\u0014H\u0014\u00A2\u0006\u0004\bQ\u0010\u0018J\u000F\u0010R\u001A\u00020\u0014H\u0016\u00A2\u0006\u0004\bR\u0010\u0018R\u001A\u0010T\u001A\u00020S8\u0004X\u0084\u0004\u00A2\u0006\f\n\u0004\bT\u0010U\u001A\u0004\bV\u0010WR$\u0010:\u001A\u0004\u0018\u0001098\u0004@\u0004X\u0084\u000E\u00A2\u0006\u0012\n\u0004\b:\u0010X\u001A\u0004\bY\u0010Z\"\u0004\b[\u0010<R\"\u0010]\u001A\u00020\\8\u0004@\u0004X\u0084\u000E\u00A2\u0006\u0012\n\u0004\b]\u0010^\u001A\u0004\b_\u0010`\"\u0004\ba\u0010bR\"\u0010c\u001A\u00020\\8\u0004@\u0004X\u0084\u000E\u00A2\u0006\u0012\n\u0004\bc\u0010^\u001A\u0004\bd\u0010`\"\u0004\be\u0010bR$\u0010g\u001A\u00020\u00122\u0006\u0010f\u001A\u00020\u00128\u0006@BX\u0086\u000E\u00A2\u0006\f\n\u0004\bg\u0010h\u001A\u0004\bg\u0010iR\"\u0010j\u001A\u00020\u00128\u0004@\u0004X\u0084\u000E\u00A2\u0006\u0012\n\u0004\bj\u0010h\u001A\u0004\bj\u0010i\"\u0004\bk\u0010\u0016R\"\u0010l\u001A\u00020\u00128\u0004@\u0004X\u0084\u000E\u00A2\u0006\u0012\n\u0004\bl\u0010h\u001A\u0004\bl\u0010i\"\u0004\bm\u0010\u0016R\"\u0010n\u001A\u00020\u00128\u0004@\u0004X\u0084\u000E\u00A2\u0006\u0012\n\u0004\bn\u0010h\u001A\u0004\bn\u0010i\"\u0004\bo\u0010\u0016R\"\u0010p\u001A\u00020\u00128\u0004@\u0004X\u0084\u000E\u00A2\u0006\u0012\n\u0004\bp\u0010h\u001A\u0004\bp\u0010i\"\u0004\bq\u0010\u0016R\u0014\u0010s\u001A\u00020r8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bs\u0010tR\u0014\u0010u\u001A\u00020\u00128DX\u0084\u0004\u00A2\u0006\u0006\u001A\u0004\bu\u0010iR\u0014\u0010v\u001A\u00020\u00128DX\u0084\u0004\u00A2\u0006\u0006\u001A\u0004\bv\u0010iR\u0014\u0010w\u001A\u00020\u00128DX\u0084\u0004\u00A2\u0006\u0006\u001A\u0004\bw\u0010i\u00A8\u0006{"}, d2 = {"Lcom/kakao/tv/player/view/controller/base/BaseKakaoTVController;", "Landroid/widget/FrameLayout;", "Lcom/kakao/tv/player/listener/OnScreenSizeListener;", "Lcom/kakao/tv/player/lifecycle/OnDestroyable;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Landroid/view/View;", "getFadeInOutViewList", "()Ljava/util/List;", "", "visible", "Lkotlin/L;", "onStart", "(Z)V", "onPause", "()V", "", "currentPosition", "bufferedPosition", "duration", "onChangedVideoProgress", "(JJJ)V", "", "title", "onChangedTitle", "(Ljava/lang/String;)V", "isMute", "onChangedMute", "isVisibleMuteButton", "onChangedVisibleMuteButton", "isPlusFriend", "onChangedPlusFriend", "isVisiblePlusFriendButton", "onChangedVisiblePlusFriendButton", "isVisiblePopupButton", "onChangedVisiblePopupButton", "isVisibleCloseButton", "onChangedVisibleCloseButton", "Lcom/kakao/tv/player/view/button/KTVButtonMediator$ButtonData;", "buttonData", "onChangedFullScreenButtonData", "(Lcom/kakao/tv/player/view/button/KTVButtonMediator$ButtonData;)V", "isFitMode", "onChangedFitModeState", "setVisibleFullScreenButton", "text", "onChangedActionButtonText", "onChangedActionButtonVisible", "Lcom/kakao/tv/player/view/controller/base/BaseKakaoTVController$OnKakaoTVPlayerControllerListener;", "listener", "setOnKakaoTVPlayerControllerListener", "(Lcom/kakao/tv/player/view/controller/base/BaseKakaoTVController$OnKakaoTVPlayerControllerListener;)V", "Lcom/kakao/tv/player/view/button/KTVButtonMediator;", "fullScreenButtonMediator", "setFullScreenButtonMediator", "(Lcom/kakao/tv/player/view/button/KTVButtonMediator;)V", "Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;", "presenter", "setPresenter", "(Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;)V", "sendHideComponentsMessage", "removeHideComponentsMessage", "hideControllerView", "showControllerViewImmidiately", "hideControllerViewImmidiately", "toggle", "showControllerView", "withHide", "showControllerViewAnimation", "hideControllerViewAnimation", "resetController", "onAttachedToWindow", "onDetachedFromWindow", "onDestroy", "Lcom/kakao/tv/player/lifecycle/SimpleLifecycleOwner;", "lifecycleOwner", "Lcom/kakao/tv/player/lifecycle/SimpleLifecycleOwner;", "getLifecycleOwner", "()Lcom/kakao/tv/player/lifecycle/SimpleLifecycleOwner;", "Lcom/kakao/tv/player/view/controller/base/BaseKakaoTVController$OnKakaoTVPlayerControllerListener;", "getListener", "()Lcom/kakao/tv/player/view/controller/base/BaseKakaoTVController$OnKakaoTVPlayerControllerListener;", "setListener", "Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;", "prevScreenMode", "Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;", "getPrevScreenMode", "()Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;", "setPrevScreenMode", "(Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;)V", "currentScreenMode", "getCurrentScreenMode", "setCurrentScreenMode", "<set-?>", "isVisibleController", "Z", "()Z", "isVisibleFullscreenButton", "setVisibleFullscreenButton", "isVisiblePlayPauseButton", "setVisiblePlayPauseButton", "isVisibleDimView", "setVisibleDimView", "isMuteIconEnable", "setMuteIconEnable", "Ljava/lang/Runnable;", "runnableOnHideController", "Ljava/lang/Runnable;", "isMiniMode", "isFullMode", "isNormalMode", "Companion", "Factory", "OnKakaoTVPlayerControllerListener", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public abstract class BaseKakaoTVController extends FrameLayout implements OnDestroyable, OnScreenSizeListener {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/kakao/tv/player/view/controller/base/BaseKakaoTVController$Companion;", "", "()V", "CONTROLLER_VIEW_ANIMATION_DURATION", "", "HIDE_COMPONENTS_DELAY", "TAG", "", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/kakao/tv/player/view/controller/base/BaseKakaoTVController$Factory;", "Lcom/kakao/tv/player/factory/IFactory;", "create", "Lcom/kakao/tv/player/view/controller/base/BaseKakaoTVController;", "context", "Landroid/content/Context;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public interface Factory extends IFactory {
        BaseKakaoTVController create(Context arg1);
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0006\n\u0002\u0010\u000E\n\u0002\b\u0018\bf\u0018\u00002\u00020\u0001J\u000F\u0010\u0003\u001A\u00020\u0002H&\u00A2\u0006\u0004\b\u0003\u0010\u0004J\u000F\u0010\u0005\u001A\u00020\u0002H&\u00A2\u0006\u0004\b\u0005\u0010\u0004J\u0017\u0010\b\u001A\u00020\u00022\u0006\u0010\u0007\u001A\u00020\u0006H&\u00A2\u0006\u0004\b\b\u0010\tJ\u000F\u0010\u000B\u001A\u00020\nH&\u00A2\u0006\u0004\b\u000B\u0010\fJ\u0017\u0010\u000F\u001A\u00020\u00022\u0006\u0010\u000E\u001A\u00020\rH&\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u000F\u0010\u0011\u001A\u00020\u0002H&\u00A2\u0006\u0004\b\u0011\u0010\u0004J\u000F\u0010\u0012\u001A\u00020\u0002H&\u00A2\u0006\u0004\b\u0012\u0010\u0004J\u000F\u0010\u0013\u001A\u00020\u0002H&\u00A2\u0006\u0004\b\u0013\u0010\u0004J\u0017\u0010\u0016\u001A\u00020\u00022\u0006\u0010\u0015\u001A\u00020\u0014H&\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u000F\u0010\u0018\u001A\u00020\u0002H&\u00A2\u0006\u0004\b\u0018\u0010\u0004J\u000F\u0010\u0019\u001A\u00020\u0002H&\u00A2\u0006\u0004\b\u0019\u0010\u0004J\u000F\u0010\u001A\u001A\u00020\u0002H&\u00A2\u0006\u0004\b\u001A\u0010\u0004J\u000F\u0010\u001B\u001A\u00020\u0002H&\u00A2\u0006\u0004\b\u001B\u0010\u0004J\u000F\u0010\u001C\u001A\u00020\u0002H&\u00A2\u0006\u0004\b\u001C\u0010\u0004J\u000F\u0010\u001D\u001A\u00020\u0002H&\u00A2\u0006\u0004\b\u001D\u0010\u0004J\u000F\u0010\u001E\u001A\u00020\u0002H&\u00A2\u0006\u0004\b\u001E\u0010\u0004J\u000F\u0010\u001F\u001A\u00020\u0002H&\u00A2\u0006\u0004\b\u001F\u0010\u0004J\u0017\u0010!\u001A\u00020\u00022\u0006\u0010 \u001A\u00020\rH&\u00A2\u0006\u0004\b!\u0010\u0010J\u0017\u0010#\u001A\u00020\u00022\u0006\u0010\"\u001A\u00020\rH&\u00A2\u0006\u0004\b#\u0010\u0010J\u0017\u0010%\u001A\u00020\u00022\u0006\u0010$\u001A\u00020\u0014H&\u00A2\u0006\u0004\b%\u0010\u0017J\u0017\u0010\'\u001A\u00020\u00022\u0006\u0010&\u001A\u00020\rH&\u00A2\u0006\u0004\b\'\u0010\u0010J\u000F\u0010(\u001A\u00020\u0002H&\u00A2\u0006\u0004\b(\u0010\u0004R\u0014\u0010)\u001A\u00020\r8&X\u00A6\u0004\u00A2\u0006\u0006\u001A\u0004\b)\u0010*R\u0014\u0010+\u001A\u00020\r8&X\u00A6\u0004\u00A2\u0006\u0006\u001A\u0004\b+\u0010*\u00A8\u0006,"}, d2 = {"Lcom/kakao/tv/player/view/controller/base/BaseKakaoTVController$OnKakaoTVPlayerControllerListener;", "", "Lkotlin/L;", "pause", "()V", "start", "", "toPosition", "seekTo", "(J)V", "Lcom/kakao/tv/common/model/KakaoTVEnums$VideoOrientationType;", "currentVideoOrientationType", "()Lcom/kakao/tv/common/model/KakaoTVEnums$VideoOrientationType;", "", "selected", "onClickFullscreen", "(Z)V", "onClickMore", "onClickClose", "onClickRestore", "", "url", "onClickLinkUrl", "(Ljava/lang/String;)V", "onClickPopupPlayer", "onClickFeedPlay", "onClickPlusFriend", "onClickMidTextBanner", "onClickCloseMidTextBanner", "onClickOpenMidTextBanner", "onClickRemindBanner", "onClickCloseRemindBanner", "isZoomMode", "onClickZoomModeButton", "isMute", "onClickMute", "message", "showToast", "visible", "onControllerVisibleChange", "onClickActionButton", "isPlaying", "()Z", "isLandscapeVideo", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public interface OnKakaoTVPlayerControllerListener {
        VideoOrientationType currentVideoOrientationType();

        boolean isLandscapeVideo();

        boolean isPlaying();

        void onClickActionButton();

        void onClickClose();

        void onClickCloseMidTextBanner();

        void onClickCloseRemindBanner();

        void onClickFeedPlay();

        void onClickFullscreen(boolean arg1);

        void onClickLinkUrl(String arg1);

        void onClickMidTextBanner();

        void onClickMore();

        void onClickMute(boolean arg1);

        void onClickOpenMidTextBanner();

        void onClickPlusFriend();

        void onClickPopupPlayer();

        void onClickRemindBanner();

        void onClickRestore();

        void onClickZoomModeButton(boolean arg1);

        void onControllerVisibleChange(boolean arg1);

        void pause();

        void seekTo(long arg1);

        void showToast(String arg1);

        void start();
    }

    public static final long CONTROLLER_VIEW_ANIMATION_DURATION = 300L;
    public static final Companion Companion = null;
    public static final long HIDE_COMPONENTS_DELAY = 3000L;
    private static final String TAG = "BaseKakaoTVController";
    private HashMap _$_findViewCache;
    private ScreenMode currentScreenMode;
    private boolean isMuteIconEnable;
    private boolean isVisibleController;
    private boolean isVisibleDimView;
    private boolean isVisibleFullscreenButton;
    private boolean isVisiblePlayPauseButton;
    private final SimpleLifecycleOwner lifecycleOwner;
    private OnKakaoTVPlayerControllerListener listener;
    private ScreenMode prevScreenMode;
    private final Runnable runnableOnHideController;

    static {
        BaseKakaoTVController.Companion = new Companion(null);
    }

    public BaseKakaoTVController(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0);
    }

    public BaseKakaoTVController(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0);
    }

    public BaseKakaoTVController(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        SimpleLifecycleOwner simpleLifecycleOwner0 = new SimpleLifecycleOwner();
        this.lifecycleOwner = simpleLifecycleOwner0;
        this.prevScreenMode = ScreenMode.NORMAL;
        this.currentScreenMode = ScreenMode.NORMAL;
        this.isVisibleFullscreenButton = true;
        this.isVisiblePlayPauseButton = true;
        this.isVisibleDimView = true;
        this.runnableOnHideController = new Runnable() {
            {
                BaseKakaoTVController.this = baseKakaoTVController0;
                super();
            }

            @Override
            public final void run() {
                BaseKakaoTVController.this.hideControllerView();
            }
        };
        simpleLifecycleOwner0.onCreated();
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

    public final ScreenMode getCurrentScreenMode() {
        return this.currentScreenMode;
    }

    public abstract List getFadeInOutViewList();

    public final SimpleLifecycleOwner getLifecycleOwner() {
        return this.lifecycleOwner;
    }

    public final OnKakaoTVPlayerControllerListener getListener() {
        return this.listener;
    }

    public final ScreenMode getPrevScreenMode() {
        return this.prevScreenMode;
    }

    public void hideControllerView() {
        this.removeHideComponentsMessage();
        this.hideControllerViewAnimation();
        this.isVisibleController = false;
        OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = this.listener;
        if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
            baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onControllerVisibleChange(false);
        }
    }

    public void hideControllerViewAnimation() {
        for(Object object0: this.getFadeInOutViewList()) {
            AnimationUtil.fadeOutView$default(((View)object0), 300L, null, 2, null);
        }
    }

    public void hideControllerViewImmidiately() {
        if(AccessibilityUtils.checkAccessibilityEnabled(this.getContext())) {
            return;
        }
        this.removeHideComponentsMessage();
        this.isVisibleController = false;
        for(Object object0: this.getFadeInOutViewList()) {
            KotlinUtils.gone(((View)object0));
        }
        OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = this.listener;
        if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
            baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onControllerVisibleChange(false);
        }
    }

    public final boolean isFullMode() {
        return this.currentScreenMode == ScreenMode.FULL;
    }

    public final boolean isMiniMode() {
        return this.currentScreenMode == ScreenMode.MINI;
    }

    public final boolean isMuteIconEnable() {
        return this.isMuteIconEnable;
    }

    public final boolean isNormalMode() {
        return this.currentScreenMode == ScreenMode.NORMAL;
    }

    public final boolean isVisibleController() {
        return this.isVisibleController;
    }

    public final boolean isVisibleDimView() {
        return this.isVisibleDimView;
    }

    public final boolean isVisibleFullscreenButton() {
        return this.isVisibleFullscreenButton;
    }

    public final boolean isVisiblePlayPauseButton() {
        return this.isVisiblePlayPauseButton;
    }

    @Override  // android.view.ViewGroup
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.lifecycleOwner.onStart();
    }

    public void onChangedActionButtonText(String s) {
    }

    public void onChangedActionButtonVisible(boolean z) {
    }

    public void onChangedFitModeState(boolean z) {
    }

    public void onChangedFullScreenButtonData(ButtonData kTVButtonMediator$ButtonData0) {
        A.checkNotNullParameter(kTVButtonMediator$ButtonData0, "buttonData");
    }

    public void onChangedMute(boolean z) {
    }

    public void onChangedPlusFriend(boolean z) {
    }

    public void onChangedTitle(String s) {
        A.checkNotNullParameter(s, "title");
    }

    public void onChangedVideoProgress(long v, long v1, long v2) {
    }

    public void onChangedVisibleCloseButton(boolean z) {
    }

    public void onChangedVisibleMuteButton(boolean z) {
    }

    public void onChangedVisiblePlusFriendButton(boolean z) {
    }

    public void onChangedVisiblePopupButton(boolean z) {
    }

    @Override  // com.kakao.tv.player.lifecycle.OnDestroyable
    public void onDestroy() {
        this.lifecycleOwner.onDestroy();
    }

    @Override  // android.view.ViewGroup
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.resetController();
        this.lifecycleOwner.onStop();
    }

    public abstract void onPause();

    public abstract void onStart(boolean arg1);

    public final void removeHideComponentsMessage() {
        this.removeCallbacks(this.runnableOnHideController);
    }

    public void resetController() {
        this.removeHideComponentsMessage();
    }

    public final void sendHideComponentsMessage() {
        if(AccessibilityUtils.checkAccessibilityEnabled(this.getContext())) {
            return;
        }
        this.removeHideComponentsMessage();
        this.postDelayed(this.runnableOnHideController, 3000L);
    }

    public final void setCurrentScreenMode(ScreenMode kakaoTVEnums$ScreenMode0) {
        A.checkNotNullParameter(kakaoTVEnums$ScreenMode0, "<set-?>");
        this.currentScreenMode = kakaoTVEnums$ScreenMode0;
    }

    public final void setFullScreenButtonMediator(KTVButtonMediator kTVButtonMediator0) {
        A.checkNotNullParameter(kTVButtonMediator0, "fullScreenButtonMediator");
        com.kakao.tv.player.view.controller.base.BaseKakaoTVController.setFullScreenButtonMediator.1 baseKakaoTVController$setFullScreenButtonMediator$10 = new Y() {
            {
                BaseKakaoTVController.this = baseKakaoTVController0;
                super();
            }

            public final void onChanged(ButtonData kTVButtonMediator$ButtonData0) {
                A.checkNotNullExpressionValue(kTVButtonMediator$ButtonData0, "it");
                BaseKakaoTVController.this.onChangedFullScreenButtonData(kTVButtonMediator$ButtonData0);
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((ButtonData)object0));
            }
        };
        kTVButtonMediator0.getButtonData().observe(this.lifecycleOwner, baseKakaoTVController$setFullScreenButtonMediator$10);
    }

    public final void setListener(OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0) {
        this.listener = baseKakaoTVController$OnKakaoTVPlayerControllerListener0;
    }

    public final void setMuteIconEnable(boolean z) {
        this.isMuteIconEnable = z;
    }

    public final void setOnKakaoTVPlayerControllerListener(OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0) {
        A.checkNotNullParameter(baseKakaoTVController$OnKakaoTVPlayerControllerListener0, "listener");
        this.listener = baseKakaoTVController$OnKakaoTVPlayerControllerListener0;
    }

    public void setPresenter(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0) {
        A.checkNotNullParameter(kakaoTVPlayerPresenter0, "presenter");
        com.kakao.tv.player.view.controller.base.BaseKakaoTVController.setPresenter..inlined.with.lambda.1 baseKakaoTVController$setPresenter$$inlined$with$lambda$10 = new Y() {
            {
                BaseKakaoTVController.this = baseKakaoTVController0;
                super();
            }

            public final void onChanged(Boolean boolean0) {
                BaseKakaoTVController.this.onChangedFitModeState((boolean0 == null ? false : boolean0.booleanValue()));
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((Boolean)object0));
            }
        };
        kakaoTVPlayerPresenter0.getPlayerViewModel().isZoomMode().observe(this.lifecycleOwner, baseKakaoTVController$setPresenter$$inlined$with$lambda$10);
        KTVCommonViewModel kTVCommonViewModel0 = kakaoTVPlayerPresenter0.getCommonViewModel();
        com.kakao.tv.player.view.controller.base.BaseKakaoTVController.setPresenter..inlined.with.lambda.2 baseKakaoTVController$setPresenter$$inlined$with$lambda$20 = new Y() {
            {
                BaseKakaoTVController.this = baseKakaoTVController0;
                super();
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((String)object0));
            }

            public final void onChanged(String s) {
                if(s != null) {
                    BaseKakaoTVController.this.onChangedTitle(s);
                }
            }
        };
        kTVCommonViewModel0.getTitle().observe(this.lifecycleOwner, baseKakaoTVController$setPresenter$$inlined$with$lambda$20);
        com.kakao.tv.player.view.controller.base.BaseKakaoTVController.setPresenter..inlined.with.lambda.3 baseKakaoTVController$setPresenter$$inlined$with$lambda$30 = new Y() {
            {
                BaseKakaoTVController.this = baseKakaoTVController0;
                super();
            }

            public final void onChanged(ScreenMode kakaoTVEnums$ScreenMode0) {
                if(kakaoTVEnums$ScreenMode0 != null) {
                    BaseKakaoTVController.this.setCurrentScreenMode(kakaoTVEnums$ScreenMode0);
                    switch(BaseKakaoTVController.WhenMappings.$EnumSwitchMapping$0[kakaoTVEnums$ScreenMode0.ordinal()]) {
                        case 1: {
                            BaseKakaoTVController.this.minimalize();
                            break;
                        }
                        case 2: {
                            BaseKakaoTVController.this.normalize();
                            break;
                        }
                        case 3: {
                            BaseKakaoTVController.this.fullScreen();
                        }
                    }
                    BaseKakaoTVController.this.setPrevScreenMode(BaseKakaoTVController.this.getCurrentScreenMode());
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((ScreenMode)object0));
            }
        };
        kTVCommonViewModel0.getScreenMode().observe(this.lifecycleOwner, baseKakaoTVController$setPresenter$$inlined$with$lambda$30);
        com.kakao.tv.player.view.controller.base.BaseKakaoTVController.setPresenter..inlined.with.lambda.4 baseKakaoTVController$setPresenter$$inlined$with$lambda$40 = new Y() {
            {
                BaseKakaoTVController.this = baseKakaoTVController0;
                super();
            }

            public final void onChanged(Boolean boolean0) {
                BaseKakaoTVController.this.onChangedVisibleCloseButton((boolean0 == null ? false : boolean0.booleanValue()));
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((Boolean)object0));
            }
        };
        kTVCommonViewModel0.isVisibleCloseButton().observe(this.lifecycleOwner, baseKakaoTVController$setPresenter$$inlined$with$lambda$40);
        KTVControllerViewModel kTVControllerViewModel0 = kakaoTVPlayerPresenter0.getControllerViewModel();
        com.kakao.tv.player.view.controller.base.BaseKakaoTVController.setPresenter..inlined.with.lambda.5 baseKakaoTVController$setPresenter$$inlined$with$lambda$50 = new Y() {
            {
                BaseKakaoTVController.this = baseKakaoTVController0;
                super();
            }

            public final void onChanged(VideoProgressData videoProgressData0) {
                if(videoProgressData0 != null) {
                    BaseKakaoTVController.this.onChangedVideoProgress(videoProgressData0.getCurrentPosition(), videoProgressData0.getBufferedPosition(), videoProgressData0.getDuration());
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((VideoProgressData)object0));
            }
        };
        kTVControllerViewModel0.getVideoProgressData().observe(this.lifecycleOwner, baseKakaoTVController$setPresenter$$inlined$with$lambda$50);
        com.kakao.tv.player.view.controller.base.BaseKakaoTVController.setPresenter..inlined.with.lambda.6 baseKakaoTVController$setPresenter$$inlined$with$lambda$60 = new Y() {
            {
                BaseKakaoTVController.this = baseKakaoTVController0;
                super();
            }

            public final void onChanged(Boolean boolean0) {
                if(boolean0 != null) {
                    if(boolean0.booleanValue()) {
                        BaseKakaoTVController.this.onStart(true);
                        return;
                    }
                    BaseKakaoTVController.this.onPause();
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((Boolean)object0));
            }
        };
        kTVControllerViewModel0.isPlaying().observe(this.lifecycleOwner, baseKakaoTVController$setPresenter$$inlined$with$lambda$60);
        com.kakao.tv.player.view.controller.base.BaseKakaoTVController.setPresenter..inlined.with.lambda.7 baseKakaoTVController$setPresenter$$inlined$with$lambda$70 = new Y() {
            {
                BaseKakaoTVController.this = baseKakaoTVController0;
                super();
            }

            public final void onChanged(Boolean boolean0) {
                if(boolean0 != null) {
                    BaseKakaoTVController.this.onChangedMute(boolean0.booleanValue());
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((Boolean)object0));
            }
        };
        kTVControllerViewModel0.isMute().observe(this.lifecycleOwner, baseKakaoTVController$setPresenter$$inlined$with$lambda$70);
        com.kakao.tv.player.view.controller.base.BaseKakaoTVController.setPresenter..inlined.with.lambda.8 baseKakaoTVController$setPresenter$$inlined$with$lambda$80 = new Y() {
            {
                BaseKakaoTVController.this = baseKakaoTVController0;
                super();
            }

            public final void onChanged(Boolean boolean0) {
                if(boolean0 != null) {
                    BaseKakaoTVController.this.setMuteIconEnable(boolean0.booleanValue());
                    BaseKakaoTVController.this.onChangedVisibleMuteButton(boolean0.booleanValue());
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((Boolean)object0));
            }
        };
        kTVControllerViewModel0.isVisibleMuteButton().observe(this.lifecycleOwner, baseKakaoTVController$setPresenter$$inlined$with$lambda$80);
        com.kakao.tv.player.view.controller.base.BaseKakaoTVController.setPresenter..inlined.with.lambda.9 baseKakaoTVController$setPresenter$$inlined$with$lambda$90 = new Y() {
            {
                BaseKakaoTVController.this = baseKakaoTVController0;
                super();
            }

            public final void onChanged(Boolean boolean0) {
                if(boolean0 != null) {
                    BaseKakaoTVController.this.setVisibleDimView(boolean0.booleanValue());
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((Boolean)object0));
            }
        };
        kTVControllerViewModel0.isVisibleAdDimView().observe(this.lifecycleOwner, baseKakaoTVController$setPresenter$$inlined$with$lambda$90);
        com.kakao.tv.player.view.controller.base.BaseKakaoTVController.setPresenter..inlined.with.lambda.10 baseKakaoTVController$setPresenter$$inlined$with$lambda$100 = new Y() {
            {
                BaseKakaoTVController.this = baseKakaoTVController0;
                super();
            }

            public final void onChanged(Boolean boolean0) {
                if(boolean0 != null) {
                    BaseKakaoTVController.this.setVisiblePlayPauseButton(boolean0.booleanValue());
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((Boolean)object0));
            }
        };
        kTVControllerViewModel0.isVisibleAdPlayPauseButton().observe(this.lifecycleOwner, baseKakaoTVController$setPresenter$$inlined$with$lambda$100);
        com.kakao.tv.player.view.controller.base.BaseKakaoTVController.setPresenter..inlined.with.lambda.11 baseKakaoTVController$setPresenter$$inlined$with$lambda$110 = new Y() {
            {
                BaseKakaoTVController.this = baseKakaoTVController0;
                super();
            }

            public final void onChanged(Boolean boolean0) {
                if(boolean0 != null) {
                    BaseKakaoTVController.this.setVisibleFullscreenButton(boolean0.booleanValue());
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((Boolean)object0));
            }
        };
        kTVControllerViewModel0.isVisibleAdFullscreenButton().observe(this.lifecycleOwner, baseKakaoTVController$setPresenter$$inlined$with$lambda$110);
        com.kakao.tv.player.view.controller.base.BaseKakaoTVController.setPresenter..inlined.with.lambda.12 baseKakaoTVController$setPresenter$$inlined$with$lambda$120 = new Y() {
            {
                BaseKakaoTVController.this = baseKakaoTVController0;
                super();
            }

            public final void onChanged(Boolean boolean0) {
                BaseKakaoTVController.this.onChangedPlusFriend((boolean0 == null ? false : boolean0.booleanValue()));
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((Boolean)object0));
            }
        };
        kTVControllerViewModel0.isPlusFriend().observe(this.lifecycleOwner, baseKakaoTVController$setPresenter$$inlined$with$lambda$120);
        com.kakao.tv.player.view.controller.base.BaseKakaoTVController.setPresenter..inlined.with.lambda.13 baseKakaoTVController$setPresenter$$inlined$with$lambda$130 = new Y() {
            {
                BaseKakaoTVController.this = baseKakaoTVController0;
                super();
            }

            public final void onChanged(Boolean boolean0) {
                BaseKakaoTVController.this.onChangedVisiblePlusFriendButton((boolean0 == null ? false : boolean0.booleanValue()));
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((Boolean)object0));
            }
        };
        kTVControllerViewModel0.isVisiblePlusFriendButton().observe(this.lifecycleOwner, baseKakaoTVController$setPresenter$$inlined$with$lambda$130);
        com.kakao.tv.player.view.controller.base.BaseKakaoTVController.setPresenter..inlined.with.lambda.14 baseKakaoTVController$setPresenter$$inlined$with$lambda$140 = new Y() {
            {
                BaseKakaoTVController.this = baseKakaoTVController0;
                super();
            }

            public final void onChanged(Boolean boolean0) {
                BaseKakaoTVController.this.onChangedVisiblePopupButton((boolean0 == null ? false : boolean0.booleanValue()));
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((Boolean)object0));
            }
        };
        kTVControllerViewModel0.isVisiblePopupButton().observe(this.lifecycleOwner, baseKakaoTVController$setPresenter$$inlined$with$lambda$140);
        com.kakao.tv.player.view.controller.base.BaseKakaoTVController.setPresenter..inlined.with.lambda.15 baseKakaoTVController$setPresenter$$inlined$with$lambda$150 = new Y() {
            {
                BaseKakaoTVController.this = baseKakaoTVController0;
                super();
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((String)object0));
            }

            public final void onChanged(String s) {
                if(s != null) {
                    BaseKakaoTVController.this.setContentDescription(s);
                }
            }
        };
        kTVControllerViewModel0.getContentDescription().observe(this.lifecycleOwner, baseKakaoTVController$setPresenter$$inlined$with$lambda$150);
        KTVActionViewModel kTVActionViewModel0 = kakaoTVPlayerPresenter0.getActionViewModel$kakaotv_player_release();
        com.kakao.tv.player.view.controller.base.BaseKakaoTVController.setPresenter..inlined.with.lambda.16 baseKakaoTVController$setPresenter$$inlined$with$lambda$160 = new Y() {
            {
                BaseKakaoTVController.this = baseKakaoTVController0;
                super();
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((String)object0));
            }

            public final void onChanged(String s) {
                BaseKakaoTVController.this.onChangedActionButtonText(s);
            }
        };
        kTVActionViewModel0.getActionButtonText().observe(this.lifecycleOwner, baseKakaoTVController$setPresenter$$inlined$with$lambda$160);
        com.kakao.tv.player.view.controller.base.BaseKakaoTVController.setPresenter..inlined.with.lambda.17 baseKakaoTVController$setPresenter$$inlined$with$lambda$170 = new Y() {
            {
                BaseKakaoTVController.this = baseKakaoTVController0;
                super();
            }

            public final void onChanged(Boolean boolean0) {
                A.checkNotNullExpressionValue(boolean0, "it");
                BaseKakaoTVController.this.onChangedActionButtonVisible(boolean0.booleanValue());
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((Boolean)object0));
            }
        };
        kTVActionViewModel0.isVisibleActionButton().observe(this.lifecycleOwner, baseKakaoTVController$setPresenter$$inlined$with$lambda$170);
    }

    public final void setPrevScreenMode(ScreenMode kakaoTVEnums$ScreenMode0) {
        A.checkNotNullParameter(kakaoTVEnums$ScreenMode0, "<set-?>");
        this.prevScreenMode = kakaoTVEnums$ScreenMode0;
    }

    public final void setVisibleDimView(boolean z) {
        this.isVisibleDimView = z;
    }

    public void setVisibleFullScreenButton(boolean z) {
    }

    public final void setVisibleFullscreenButton(boolean z) {
        this.isVisibleFullscreenButton = z;
    }

    public final void setVisiblePlayPauseButton(boolean z) {
        this.isVisiblePlayPauseButton = z;
    }

    public final void showControllerView() {
        this.showControllerView(true);
    }

    public void showControllerView(boolean z) {
        this.isVisibleController = true;
        OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = this.listener;
        if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
            baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onControllerVisibleChange(true);
        }
        this.setVisibility(0);
        this.removeHideComponentsMessage();
        this.showControllerViewAnimation();
        if(z && (this.listener != null && this.listener.isPlaying())) {
            this.sendHideComponentsMessage();
        }
    }

    public void showControllerViewAnimation() {
        for(Object object0: this.getFadeInOutViewList()) {
            AnimationUtil.fadeInView$default(((View)object0), 300L, null, 2, null);
        }
    }

    public void showControllerViewImmidiately() {
        this.setVisibility(0);
        this.isVisibleController = true;
        OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = this.listener;
        if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
            baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onControllerVisibleChange(true);
        }
        for(Object object0: this.getFadeInOutViewList()) {
            KotlinUtils.visible(((View)object0));
        }
    }

    public void toggle() {
        if(AccessibilityUtils.checkAccessibilityEnabled(this.getContext())) {
            return;
        }
        if(this.isVisibleController && this.getVisibility() == 0) {
            this.hideControllerView();
            return;
        }
        this.showControllerView();
    }
}

