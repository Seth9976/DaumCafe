package com.kakao.tv.player.view.controller;

import U7.l;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View.AccessibilityDelegate;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Y;
import com.google.android.exoplayer2.ui.PlayerView;
import com.kakao.tv.player.R.dimen;
import com.kakao.tv.player.R.drawable;
import com.kakao.tv.player.R.id;
import com.kakao.tv.player.R.layout;
import com.kakao.tv.player.R.string;
import com.kakao.tv.player.player.ExoPlayerManager;
import com.kakao.tv.player.utils.AndroidUtils;
import com.kakao.tv.player.utils.KotlinUtils;
import com.kakao.tv.player.utils.TimeUtil;
import com.kakao.tv.player.utils.animation.AnimationUtil;
import com.kakao.tv.player.view.KakaoTVPlayerPresenter;
import com.kakao.tv.player.view.button.KTVButtonMediator.ButtonData;
import com.kakao.tv.player.view.controller.base.BaseAdBannerController;
import com.kakao.tv.player.view.controller.base.BaseKakaoTVController.OnKakaoTVPlayerControllerListener;
import com.kakao.tv.player.view.viewmodels.KTVControllerViewModel;
import com.kakao.tv.player.widget.KTVSeekBar.OnSeekListener;
import com.kakao.tv.player.widget.KTVSeekBar;
import com.kakao.tv.player.widget.PlayPauseView;
import com.kakao.tv.player.widget.image.KTVImageView;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.F0;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.t;
import r3.b0;

@Metadata(d1 = {"\u0000\u00AC\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0002\b\u001F\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u001D\b\u0017\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\n\b\u0003\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u00A2\u0006\u0004\b\u0007\u0010\bB\'\b\u0017\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\b\u0010\n\u001A\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u00A2\u0006\u0004\b\u0007\u0010\u000BB/\b\u0017\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\b\u0010\n\u001A\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001A\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u00A2\u0006\u0004\b\u0007\u0010\rJ\u0017\u0010\u0010\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u000F0\u000EH\u0014\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001A\u0004\u0018\u00010\u000FH\u0014\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0014\u001A\u0004\u0018\u00010\u000FH\u0014\u00A2\u0006\u0004\b\u0014\u0010\u0013J\u0011\u0010\u0015\u001A\u0004\u0018\u00010\u000FH\u0014\u00A2\u0006\u0004\b\u0015\u0010\u0013J\u0011\u0010\u0016\u001A\u0004\u0018\u00010\u000FH\u0014\u00A2\u0006\u0004\b\u0016\u0010\u0013J\u0011\u0010\u0017\u001A\u0004\u0018\u00010\u000FH\u0014\u00A2\u0006\u0004\b\u0017\u0010\u0013J\u0017\u0010\u001B\u001A\u00020\u001A2\u0006\u0010\u0019\u001A\u00020\u0018H\u0016\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\u000F\u0010\u001D\u001A\u00020\u001AH\u0014\u00A2\u0006\u0004\b\u001D\u0010\u001EJ\'\u0010#\u001A\u00020\u001A2\u0006\u0010 \u001A\u00020\u001F2\u0006\u0010!\u001A\u00020\u001F2\u0006\u0010\"\u001A\u00020\u001FH\u0014\u00A2\u0006\u0004\b#\u0010$J\u000F\u0010%\u001A\u00020\u001AH\u0016\u00A2\u0006\u0004\b%\u0010\u001EJ\u000F\u0010&\u001A\u00020\u001AH\u0016\u00A2\u0006\u0004\b&\u0010\u001EJ\u000F\u0010\'\u001A\u00020\u001AH\u0016\u00A2\u0006\u0004\b\'\u0010\u001EJ\u0017\u0010*\u001A\u00020\u001A2\u0006\u0010)\u001A\u00020(H\u0014\u00A2\u0006\u0004\b*\u0010+J\u0017\u0010.\u001A\u00020\u001A2\u0006\u0010-\u001A\u00020,H\u0016\u00A2\u0006\u0004\b.\u0010/J\u000F\u00100\u001A\u00020\u001AH\u0016\u00A2\u0006\u0004\b0\u0010\u001EJ\u0017\u00103\u001A\u00020\u001A2\u0006\u00102\u001A\u000201H\u0014\u00A2\u0006\u0004\b3\u00104J\u0017\u00106\u001A\u00020\u001A2\u0006\u00105\u001A\u00020,H\u0016\u00A2\u0006\u0004\b6\u0010/J\'\u0010:\u001A\u00020\u001A2\u0006\u00107\u001A\u00020\u00052\u0006\u00108\u001A\u00020\u00052\u0006\u00109\u001A\u00020\u0005H\u0016\u00A2\u0006\u0004\b:\u0010;J\'\u0010<\u001A\u00020\u001A2\u0006\u00107\u001A\u00020\u00052\u0006\u00108\u001A\u00020\u00052\u0006\u00109\u001A\u00020\u0005H\u0016\u00A2\u0006\u0004\b<\u0010;J\'\u0010=\u001A\u00020\u001A2\u0006\u00107\u001A\u00020\u00052\u0006\u00108\u001A\u00020\u00052\u0006\u00109\u001A\u00020\u0005H\u0016\u00A2\u0006\u0004\b=\u0010;J\u0017\u0010?\u001A\u00020\u001A2\u0006\u0010>\u001A\u00020,H\u0014\u00A2\u0006\u0004\b?\u0010/J\u0017\u0010A\u001A\u00020\u001A2\u0006\u0010@\u001A\u00020,H\u0014\u00A2\u0006\u0004\bA\u0010/J\u0017\u0010C\u001A\u00020\u001A2\u0006\u0010B\u001A\u00020,H\u0014\u00A2\u0006\u0004\bC\u0010/J\u0017\u0010D\u001A\u00020\u001A2\u0006\u0010-\u001A\u00020,H\u0016\u00A2\u0006\u0004\bD\u0010/J\u0017\u0010F\u001A\u00020\u001A2\u0006\u0010E\u001A\u00020,H\u0014\u00A2\u0006\u0004\bF\u0010/J\u0017\u0010H\u001A\u00020\u001A2\u0006\u0010G\u001A\u00020,H\u0014\u00A2\u0006\u0004\bH\u0010/J\u0017\u0010J\u001A\u00020\u001A2\u0006\u0010I\u001A\u00020,H\u0014\u00A2\u0006\u0004\bJ\u0010/J\u0017\u0010L\u001A\u00020\u001A2\u0006\u0010K\u001A\u00020,H\u0014\u00A2\u0006\u0004\bL\u0010/J\u0017\u0010N\u001A\u00020\u001A2\u0006\u0010M\u001A\u000201H\u0014\u00A2\u0006\u0004\bN\u00104J\u0017\u0010P\u001A\u00020\u001A2\u0006\u0010O\u001A\u000201H\u0014\u00A2\u0006\u0004\bP\u00104J\u0017\u0010S\u001A\u00020\u001A2\u0006\u0010R\u001A\u00020QH\u0014\u00A2\u0006\u0004\bS\u0010TJ\u0019\u0010U\u001A\u00020\u001A2\b\u0010M\u001A\u0004\u0018\u000101H\u0014\u00A2\u0006\u0004\bU\u00104J\u0017\u0010V\u001A\u00020\u001A2\u0006\u0010-\u001A\u00020,H\u0014\u00A2\u0006\u0004\bV\u0010/J#\u0010X\u001A\u00020\u001A2\u0006\u0010\u0004\u001A\u00020\u00032\n\b\u0001\u0010W\u001A\u0004\u0018\u00010\u0005H\u0002\u00A2\u0006\u0004\bX\u0010\bJ\u000F\u0010Y\u001A\u00020\u001AH\u0002\u00A2\u0006\u0004\bY\u0010\u001EJ\'\u0010[\u001A\u00020Z2\u0006\u00107\u001A\u00020\u00052\u0006\u00108\u001A\u00020\u00052\u0006\u00109\u001A\u00020\u0005H\u0002\u00A2\u0006\u0004\b[\u0010\\J\u000F\u0010]\u001A\u00020ZH\u0002\u00A2\u0006\u0004\b]\u0010^J\u000F\u0010_\u001A\u00020ZH\u0002\u00A2\u0006\u0004\b_\u0010^J\u001F\u0010`\u001A\u00020Z2\u0006\u00107\u001A\u00020\u00052\u0006\u00108\u001A\u00020\u0005H\u0002\u00A2\u0006\u0004\b`\u0010aJ\u001D\u0010d\u001A\u00020\u001A2\f\u0010c\u001A\b\u0012\u0004\u0012\u00020b0\u000EH\u0002\u00A2\u0006\u0004\bd\u0010eJ\u000F\u0010f\u001A\u00020\u001AH\u0002\u00A2\u0006\u0004\bf\u0010\u001EJ\u000F\u0010g\u001A\u00020\u001AH\u0002\u00A2\u0006\u0004\bg\u0010\u001EJ\u000F\u0010h\u001A\u00020\u001AH\u0002\u00A2\u0006\u0004\bh\u0010\u001EJ\u000F\u0010i\u001A\u00020\u001AH\u0002\u00A2\u0006\u0004\bi\u0010\u001ER\u0018\u0010k\u001A\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010m\u001A\u0004\u0018\u00010\u000F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010o\u001A\u0004\u0018\u00010\u000F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bo\u0010nR\u0018\u0010q\u001A\u0004\u0018\u00010p8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bq\u0010rR\u0018\u0010s\u001A\u0004\u0018\u00010\u000F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bs\u0010nR\u0018\u0010t\u001A\u0004\u0018\u00010\u000F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bt\u0010nR\u0018\u0010u\u001A\u0004\u0018\u00010\u000F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bu\u0010nR\u0018\u0010v\u001A\u0004\u0018\u00010\u000F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bv\u0010nR\u0018\u0010x\u001A\u0004\u0018\u00010w8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bx\u0010yR\u0018\u0010z\u001A\u0004\u0018\u00010\u000F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bz\u0010nR\u0018\u0010{\u001A\u0004\u0018\u00010\u000F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b{\u0010nR\u0018\u0010|\u001A\u0004\u0018\u00010\u000F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b|\u0010nR\u0018\u0010}\u001A\u0004\u0018\u00010\u000F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b}\u0010nR\u0018\u0010~\u001A\u0004\u0018\u00010\u000F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b~\u0010nR\u0018\u0010\u007F\u001A\u0004\u0018\u00010\u000F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u007F\u0010nR\u001A\u0010\u0080\u0001\u001A\u0004\u0018\u00010\u000F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0007\n\u0005\b\u0080\u0001\u0010nR\u001A\u0010\u0081\u0001\u001A\u0004\u0018\u00010\u000F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0007\n\u0005\b\u0081\u0001\u0010nR\u001A\u0010\u0082\u0001\u001A\u0004\u0018\u00010\u000F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0007\n\u0005\b\u0082\u0001\u0010nR\u001A\u0010\u0083\u0001\u001A\u0004\u0018\u00010\u000F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0007\n\u0005\b\u0083\u0001\u0010nR\u001A\u0010\u0084\u0001\u001A\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0007\n\u0005\b\u0084\u0001\u0010lR\u001A\u0010\u0085\u0001\u001A\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0007\n\u0005\b\u0085\u0001\u0010lR\u001A\u0010\u0086\u0001\u001A\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0007\n\u0005\b\u0086\u0001\u0010lR\u001A\u0010\u0087\u0001\u001A\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0007\n\u0005\b\u0087\u0001\u0010lR\u001A\u0010\u0088\u0001\u001A\u0004\u0018\u00010\u000F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0007\n\u0005\b\u0088\u0001\u0010nR\u001A\u0010\u0089\u0001\u001A\u0004\u0018\u00010\u000F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0007\n\u0005\b\u0089\u0001\u0010nR\u001A\u0010\u008A\u0001\u001A\u0004\u0018\u00010\u000F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0007\n\u0005\b\u008A\u0001\u0010nR\u001A\u0010\u008B\u0001\u001A\u0004\u0018\u00010\u000F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0007\n\u0005\b\u008B\u0001\u0010nR\u001A\u0010\u008C\u0001\u001A\u0004\u0018\u00010\u000F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0007\n\u0005\b\u008C\u0001\u0010nR\u001A\u0010\u008D\u0001\u001A\u0004\u0018\u00010\u000F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0007\n\u0005\b\u008D\u0001\u0010nR\u001A\u0010\u008E\u0001\u001A\u0004\u0018\u00010\u000F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0007\n\u0005\b\u008E\u0001\u0010nR\u001C\u0010\u0090\u0001\u001A\u0005\u0018\u00010\u008F\u00018\u0002@\u0002X\u0082\u000E\u00A2\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001A\u0010\u0092\u0001\u001A\u0004\u0018\u00010\u000F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0007\n\u0005\b\u0092\u0001\u0010nR\u0019\u0010\u0093\u0001\u001A\u00020,8\u0002@\u0002X\u0082\u000E\u00A2\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0017\u0010\u0006\u001A\u00020\u00058\u0002@\u0002X\u0083\u000E\u00A2\u0006\u0007\n\u0005\b\u0006\u0010\u0095\u0001R\u001C\u0010\u0097\u0001\u001A\u0005\u0018\u00010\u0096\u00018\u0002@\u0002X\u0082\u000E\u00A2\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001C\u0010\u009A\u0001\u001A\u0005\u0018\u00010\u0099\u00018\u0002@\u0002X\u0082\u000E\u00A2\u0006\b\n\u0006\b\u009A\u0001\u0010\u009B\u0001R\u001C\u0010\u009D\u0001\u001A\u0005\u0018\u00010\u009C\u00018\u0002@\u0002X\u0082\u000E\u00A2\u0006\b\n\u0006\b\u009D\u0001\u0010\u009E\u0001R\u001A\u0010\u009F\u0001\u001A\u0004\u0018\u00010\u000F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0007\n\u0005\b\u009F\u0001\u0010nR\u001B\u0010\u00A0\u0001\u001A\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000E\u00A2\u0006\b\n\u0006\b\u00A0\u0001\u0010\u00A1\u0001R\u0019\u0010\u00A2\u0001\u001A\u00020,8\u0002@\u0002X\u0082\u000E\u00A2\u0006\b\n\u0006\b\u00A2\u0001\u0010\u0094\u0001\u00A8\u0006\u00A3\u0001"}, d2 = {"Lcom/kakao/tv/player/view/controller/KakaoTVNormalController;", "Lcom/kakao/tv/player/view/controller/base/BaseAdBannerController;", "Lcom/kakao/tv/player/widget/KTVSeekBar$OnSeekListener;", "Landroid/content/Context;", "context", "", "layoutResourceId", "<init>", "(Landroid/content/Context;Ljava/lang/Integer;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;Ljava/lang/Integer;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;ILjava/lang/Integer;)V", "", "Landroid/view/View;", "getFadeInOutViewList", "()Ljava/util/List;", "getRemindBannerView", "()Landroid/view/View;", "getRemindBannerContentView", "getMidTextBannerView", "getMidTextBannerContentView", "getMidTextBannerInfoView", "Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;", "presenter", "Lkotlin/L;", "setPresenter", "(Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;)V", "onDetachedFromWindow", "()V", "", "currentPosition", "bufferedPosition", "duration", "onChangedVideoProgress", "(JJJ)V", "minimalize", "normalize", "fullScreen", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "", "visible", "onStart", "(Z)V", "onPause", "", "title", "onChangedTitle", "(Ljava/lang/String;)V", "withHide", "showControllerView", "progress", "max", "thumbOffset", "onSeekPositionChanged", "(III)V", "onSeekStart", "onSeekEnd", "isMute", "onChangedMute", "isVisibleMuteButton", "onChangedVisibleMuteButton", "isFitMode", "onChangedFitModeState", "setVisibleFullScreenButton", "isPlusFriend", "onChangedPlusFriend", "isVisiblePlusFriendButton", "onChangedVisiblePlusFriendButton", "isVisiblePopupButton", "onChangedVisiblePopupButton", "isVisibleCloseButton", "onChangedVisibleCloseButton", "text", "onMidTextBanner", "imageUrl", "onRemindBanner", "Lcom/kakao/tv/player/view/button/KTVButtonMediator$ButtonData;", "buttonData", "onChangedFullScreenButtonData", "(Lcom/kakao/tv/player/view/button/KTVButtonMediator$ButtonData;)V", "onChangedActionButtonText", "onChangedActionButtonVisible", "resourceId", "init", "onPlayPauseButtonDescription", "", "getFrameX", "(III)F", "getPreviewViewStartX", "()F", "getPreviewViewEndX", "getWidthOffset", "(II)F", "Lcom/kakao/tv/player/widget/KTVSeekBar$Highlight;", "highlightList", "onChangedHighlightRange", "(Ljava/util/List;)V", "updateBottomControllerLayout", "setFullLandscapeLayout", "setFullPortraitLayout", "setNormalLayout", "Landroid/view/ViewGroup;", "layoutControllerContainer", "Landroid/view/ViewGroup;", "viewDim", "Landroid/view/View;", "buttonPlayPause", "Landroid/widget/ImageView;", "imageFull", "Landroid/widget/ImageView;", "imageMore", "imageClose", "imagePlusFriend", "imageMute", "Landroid/widget/Space;", "spaceMute", "Landroid/widget/Space;", "imagePopup", "imageAspectRatio", "imageMidTextBannerClose", "imageRemindBannerClose", "imageLiveReplay", "textCurrentTime", "textDuration", "textSeekTime", "textTitle", "textMidTextBanner", "layoutTopController", "layoutBottomController", "containerSeekBar", "containerOptionButtons", "viewSpace", "imageRemindBanner", "layoutRemindBanner", "layoutRemindBannerContent", "layoutMidTextBanner", "layoutMidTextBannerContent", "layoutMidTextBannerInfo", "Landroid/widget/TextView;", "textActionButton", "Landroid/widget/TextView;", "seekBar", "isSeekFromUser", "Z", "I", "Landroidx/constraintlayout/widget/ConstraintLayout;", "previewFrameLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/google/android/exoplayer2/ui/PlayerView;", "playerView", "Lcom/google/android/exoplayer2/ui/PlayerView;", "Lcom/kakao/tv/player/player/ExoPlayerManager;", "playerManager", "Lcom/kakao/tv/player/player/ExoPlayerManager;", "thumbnailTextSeekTime", "seekUrl", "Ljava/lang/String;", "isVisibleSeekingThumbnail", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public class KakaoTVNormalController extends BaseAdBannerController implements OnSeekListener {
    private HashMap _$_findViewCache;
    private View buttonPlayPause;
    private ViewGroup containerOptionButtons;
    private ViewGroup containerSeekBar;
    private View imageAspectRatio;
    private View imageClose;
    private ImageView imageFull;
    private View imageLiveReplay;
    private View imageMidTextBannerClose;
    private View imageMore;
    private View imageMute;
    private View imagePlusFriend;
    private View imagePopup;
    private View imageRemindBanner;
    private View imageRemindBannerClose;
    private boolean isSeekFromUser;
    private boolean isVisibleSeekingThumbnail;
    private ViewGroup layoutBottomController;
    private ViewGroup layoutControllerContainer;
    private View layoutMidTextBanner;
    private View layoutMidTextBannerContent;
    private View layoutMidTextBannerInfo;
    private View layoutRemindBanner;
    private View layoutRemindBannerContent;
    private int layoutResourceId;
    private ViewGroup layoutTopController;
    private ExoPlayerManager playerManager;
    private PlayerView playerView;
    private ConstraintLayout previewFrameLayout;
    private View seekBar;
    private String seekUrl;
    private Space spaceMute;
    private TextView textActionButton;
    private View textCurrentTime;
    private View textDuration;
    private View textMidTextBanner;
    private View textSeekTime;
    private View textTitle;
    private View thumbnailTextSeekTime;
    private View viewDim;
    private View viewSpace;

    public KakaoTVNormalController(Context context0) {
        this(context0, null, 2, null);
    }

    public KakaoTVNormalController(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, null, 4, null);
    }

    public KakaoTVNormalController(Context context0, AttributeSet attributeSet0, int v) {
        this(context0, attributeSet0, v, null, 8, null);
    }

    public KakaoTVNormalController(Context context0, AttributeSet attributeSet0, int v, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.init(context0, integer0);
    }

    public KakaoTVNormalController(Context context0, AttributeSet attributeSet0, int v, Integer integer0, int v1, s s0) {
        if((v1 & 8) != 0) {
            integer0 = null;
        }
        this(context0, attributeSet0, v, integer0);
    }

    public KakaoTVNormalController(Context context0, AttributeSet attributeSet0, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, integer0);
    }

    public KakaoTVNormalController(Context context0, AttributeSet attributeSet0, Integer integer0, int v, s s0) {
        if((v & 4) != 0) {
            integer0 = null;
        }
        this(context0, attributeSet0, integer0);
    }

    public KakaoTVNormalController(Context context0, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, integer0);
    }

    public KakaoTVNormalController(Context context0, Integer integer0, int v, s s0) {
        if((v & 2) != 0) {
            integer0 = null;
        }
        this(context0, integer0);
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseAdBannerController
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap0 = this._$_findViewCache;
        if(hashMap0 != null) {
            hashMap0.clear();
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseAdBannerController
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

    public static final String access$getSeekUrl$p(KakaoTVNormalController kakaoTVNormalController0) {
        return kakaoTVNormalController0.seekUrl;
    }

    public static final void access$setButtonPlayPause$p(KakaoTVNormalController kakaoTVNormalController0, View view0) {
        kakaoTVNormalController0.buttonPlayPause = view0;
    }

    public static final void access$setImageFull$p(KakaoTVNormalController kakaoTVNormalController0, ImageView imageView0) {
        kakaoTVNormalController0.imageFull = imageView0;
    }

    public static final void access$setImageLiveReplay$p(KakaoTVNormalController kakaoTVNormalController0, View view0) {
        kakaoTVNormalController0.imageLiveReplay = view0;
    }

    public static final void access$setImageMute$p(KakaoTVNormalController kakaoTVNormalController0, View view0) {
        kakaoTVNormalController0.imageMute = view0;
    }

    public static final void access$setListener$p(KakaoTVNormalController kakaoTVNormalController0, OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0) {
        kakaoTVNormalController0.setListener(baseKakaoTVController$OnKakaoTVPlayerControllerListener0);
    }

    public static final void access$setPlayerView$p(KakaoTVNormalController kakaoTVNormalController0, PlayerView playerView0) {
        kakaoTVNormalController0.playerView = playerView0;
    }

    public static final void access$setTextCurrentTime$p(KakaoTVNormalController kakaoTVNormalController0, View view0) {
        kakaoTVNormalController0.textCurrentTime = view0;
    }

    public static final void access$setTextDuration$p(KakaoTVNormalController kakaoTVNormalController0, View view0) {
        kakaoTVNormalController0.textDuration = view0;
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void fullScreen() {
        View view0 = this.imageAspectRatio;
        if(view0 != null) {
            view0.setVisibility(0);
        }
        ViewGroup viewGroup0 = this.layoutControllerContainer;
        if(viewGroup0 != null) {
            viewGroup0.setVisibility(0);
        }
        this.updateBottomControllerLayout();
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public List getFadeInOutViewList() {
        return h0.listOf(new View[]{this.layoutTopController, this.layoutBottomController, this.viewDim, this.buttonPlayPause});
    }

    private final float getFrameX(int v, int v1, int v2) {
        ConstraintLayout constraintLayout0 = this.previewFrameLayout;
        if(constraintLayout0 != null) {
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = constraintLayout0.getLayoutParams();
            ViewGroup viewGroup0 = null;
            if(!(viewGroup$LayoutParams0 instanceof RelativeLayout.LayoutParams)) {
                viewGroup$LayoutParams0 = null;
            }
            if(((RelativeLayout.LayoutParams)viewGroup$LayoutParams0) != null) {
                ViewGroup viewGroup1 = this.layoutControllerContainer;
                if(viewGroup1 instanceof FrameLayout) {
                    viewGroup0 = viewGroup1;
                }
                if(((FrameLayout)viewGroup0) != null) {
                    int v3 = constraintLayout0.getLeft();
                    int v4 = ((FrameLayout)viewGroup0).getMeasuredWidth() - ((RelativeLayout.LayoutParams)viewGroup$LayoutParams0).rightMargin;
                    int v5 = constraintLayout0.getMeasuredWidth();
                    float f = this.getPreviewViewStartX() + ((float)v2);
                    float f1 = (this.getPreviewViewEndX() - ((float)v2) - f) * (((float)v) / ((float)v1)) + f - ((float)constraintLayout0.getMeasuredWidth()) * 0.5f;
                    if(f1 < ((float)v3)) {
                        return (float)v3;
                    }
                    float f2 = (float)(v4 - v5);
                    return f1 > f2 ? f2 : f1;
                }
            }
        }
        return 0.0f;
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseAdBannerController
    public View getMidTextBannerContentView() {
        return this.layoutMidTextBannerContent;
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseAdBannerController
    public View getMidTextBannerInfoView() {
        return this.layoutMidTextBannerInfo;
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseAdBannerController
    public View getMidTextBannerView() {
        return this.layoutMidTextBanner;
    }

    private final float getPreviewViewEndX() {
        float f = this.getPreviewViewStartX();
        return this.seekBar == null ? f + 0.0f : f + ((float)this.seekBar.getMeasuredWidth());
    }

    private final float getPreviewViewStartX() {
        return this.seekBar == null ? 0.0f : this.seekBar.getX();
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseAdBannerController
    public View getRemindBannerContentView() {
        return this.layoutRemindBannerContent;
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseAdBannerController
    public View getRemindBannerView() {
        return this.layoutRemindBanner;
    }

    private final float getWidthOffset(int v, int v1) [...] // Inlined contents

    private final void init(Context context0, Integer integer0) {
        int v = integer0 == null ? layout.ktv_player_controller_normal_layout : ((int)integer0);
        this.layoutResourceId = v;
        View.inflate(context0, v, this);
        this.layoutControllerContainer = (ViewGroup)this.findViewById(id.ktv_layout_controller_container);
        this.viewDim = this.findViewById(id.ktv_view_dim);
        View view0 = this.findViewById(id.ktv_button_play_pause);
        this.buttonPlayPause = view0;
        if(view0 != null) {
            KotlinUtils.clickWithDebounce$default(view0, 0L, new l() {
                {
                    KakaoTVNormalController.this = kakaoTVNormalController0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    View view1 = KakaoTVNormalController.this.buttonPlayPause instanceof PlayPauseView ? KakaoTVNormalController.this.buttonPlayPause : null;
                    if(((PlayPauseView)view1) != null) {
                        ((PlayPauseView)view1).showNextAnimation();
                    }
                    OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVNormalController.this.getListener();
                    if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null && baseKakaoTVController$OnKakaoTVPlayerControllerListener0.isPlaying()) {
                        OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener1 = KakaoTVNormalController.this.getListener();
                        if(baseKakaoTVController$OnKakaoTVPlayerControllerListener1 != null) {
                            baseKakaoTVController$OnKakaoTVPlayerControllerListener1.pause();
                        }
                        KakaoTVNormalController.this.removeHideComponentsMessage();
                        return;
                    }
                    OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener2 = KakaoTVNormalController.this.getListener();
                    if(baseKakaoTVController$OnKakaoTVPlayerControllerListener2 != null) {
                        baseKakaoTVController$OnKakaoTVPlayerControllerListener2.start();
                    }
                    KakaoTVNormalController.this.sendHideComponentsMessage();
                }
            }, 1, null);
        }
        View view1 = this.findViewById(id.ktv_image_full);
        this.imageFull = (ImageView)view1;
        if(((ImageView)view1) != null) {
            KotlinUtils.clickWithDebounce$default(((ImageView)view1), 0L, new l() {
                {
                    KakaoTVNormalController.this = kakaoTVNormalController0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVNormalController.this.getListener();
                    if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                        ImageView imageView0 = KakaoTVNormalController.this.imageFull;
                        baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickFullscreen(imageView0 == null || !imageView0.isSelected());
                    }
                }
            }, 1, null);
        }
        View view2 = this.findViewById(id.ktv_image_more);
        this.imageMore = view2;
        if(view2 != null) {
            KotlinUtils.clickWithDebounce$default(view2, 0L, new l() {
                {
                    KakaoTVNormalController.this = kakaoTVNormalController0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVNormalController.this.getListener();
                    if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                        baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickMore();
                    }
                }
            }, 1, null);
        }
        View view3 = this.findViewById(id.ktv_image_close);
        this.imageClose = view3;
        if(view3 != null) {
            KotlinUtils.clickWithDebounce$default(view3, 0L, new l() {
                {
                    KakaoTVNormalController.this = kakaoTVNormalController0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVNormalController.this.getListener();
                    if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                        baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickClose();
                    }
                }
            }, 1, null);
        }
        View view4 = this.findViewById(id.ktv_image_mute);
        this.imageMute = view4;
        if(view4 != null) {
            KotlinUtils.clickWithDebounce$default(view4, 0L, new l() {
                {
                    KakaoTVNormalController.this = kakaoTVNormalController0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVNormalController.this.getListener();
                    if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                        View view1 = KakaoTVNormalController.this.imageMute;
                        baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickMute(view1 == null || !view1.isSelected());
                    }
                }
            }, 1, null);
        }
        this.spaceMute = (Space)this.findViewById(id.ktv_space_mute);
        View view5 = this.findViewById(id.ktv_image_plus_friend);
        this.imagePlusFriend = view5;
        if(view5 != null) {
            view5.setVisibility(8);
        }
        View view6 = this.imagePlusFriend;
        if(view6 != null) {
            KotlinUtils.clickWithDebounce$default(view6, 0L, new l() {
                {
                    KakaoTVNormalController.this = kakaoTVNormalController0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVNormalController.this.getListener();
                    if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                        baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickPlusFriend();
                    }
                }
            }, 1, null);
        }
        View view7 = this.findViewById(id.ktv_view_player_popup);
        this.imagePopup = view7;
        if(view7 != null) {
            KotlinUtils.clickWithDebounce$default(view7, 0L, new l() {
                {
                    KakaoTVNormalController.this = kakaoTVNormalController0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVNormalController.this.getListener();
                    if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                        baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickPopupPlayer();
                    }
                }
            }, 1, null);
        }
        View view8 = this.findViewById(id.ktv_image_aspect_ratio);
        this.imageAspectRatio = view8;
        if(view8 != null) {
            KotlinUtils.clickWithDebounce$default(view8, 0L, new l() {
                {
                    KakaoTVNormalController.this = kakaoTVNormalController0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVNormalController.this.getListener();
                    if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                        baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickZoomModeButton(!view0.isSelected());
                    }
                    KakaoTVNormalController.this.showControllerView();
                }
            }, 1, null);
        }
        this.layoutTopController = (ViewGroup)this.findViewById(id.ktv_layout_controller_info);
        this.layoutBottomController = (ViewGroup)this.findViewById(id.ktv_layout_bottom_controller);
        View view9 = this.findViewById(id.ktv_image_remind_banner);
        this.imageRemindBanner = view9;
        View view10 = null;
        if(!(view9 instanceof KTVImageView)) {
            view9 = null;
        }
        if(((KTVImageView)view9) != null) {
            KotlinUtils.clickWithDebounce$default(((KTVImageView)view9), 0L, new l() {
                {
                    KakaoTVNormalController.this = kakaoTVNormalController0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVNormalController.this.getListener();
                    if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                        baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickRemindBanner();
                    }
                }
            }, 1, null);
            ((KTVImageView)view9).setResizeable(false);
        }
        this.layoutRemindBanner = this.findViewById(id.ktv_layout_remind_banner);
        this.layoutRemindBannerContent = this.findViewById(id.ktv_layout_remind_banner_content);
        View view11 = this.findViewById(id.ktv_image_remind_banner_close);
        this.imageRemindBannerClose = view11;
        if(view11 != null) {
            KotlinUtils.clickWithDebounce$default(view11, 0L, new l() {
                {
                    KakaoTVNormalController.this = kakaoTVNormalController0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    KakaoTVNormalController.this.onClickCloseRemindBanner();
                }
            }, 1, null);
        }
        this.layoutMidTextBanner = this.findViewById(id.ktv_layout_mid_text_banner);
        this.layoutMidTextBannerContent = this.findViewById(id.ktv_layout_mid_text_banner_content);
        View view12 = this.findViewById(id.ktv_text_banner);
        this.textMidTextBanner = view12;
        if(view12 != null) {
            KotlinUtils.clickWithDebounce$default(view12, 0L, new l() {
                {
                    KakaoTVNormalController.this = kakaoTVNormalController0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVNormalController.this.getListener();
                    if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                        baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickMidTextBanner();
                    }
                }
            }, 1, null);
        }
        View view13 = this.findViewById(id.ktv_image_mid_text_banner_close);
        this.imageMidTextBannerClose = view13;
        if(view13 != null) {
            KotlinUtils.clickWithDebounce$default(view13, 0L, new l() {
                {
                    KakaoTVNormalController.this = kakaoTVNormalController0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    KakaoTVNormalController.this.onClickCloseMidTextBanner();
                }
            }, 1, null);
        }
        View view14 = this.findViewById(id.ktv_layout_mid_text_banner_info);
        this.layoutMidTextBannerInfo = view14;
        if(view14 != null) {
            KotlinUtils.clickWithDebounce$default(view14, 0L, new l() {
                {
                    KakaoTVNormalController.this = kakaoTVNormalController0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    KakaoTVNormalController.this.onClickOpenMidTextBanner();
                }
            }, 1, null);
        }
        this.textCurrentTime = this.findViewById(id.ktv_text_current_time);
        this.textDuration = this.findViewById(id.ktv_text_play_duration);
        this.textTitle = this.findViewById(id.ktv_text_info);
        View view15 = this.findViewById(id.ktv_controller_seek_bar);
        this.seekBar = view15;
        if(view15 instanceof KTVSeekBar) {
            view10 = view15;
        }
        if(((KTVSeekBar)view10) != null) {
            ((KTVSeekBar)view10).setOnSeekListener(this);
        }
        this.textSeekTime = this.findViewById(id.ktv_text_seek_time);
        this.imageLiveReplay = this.findViewById(id.ktv_image_live_replay);
        this.containerSeekBar = (ViewGroup)this.findViewById(id.ktv_container_seek_bar);
        this.containerOptionButtons = (ViewGroup)this.findViewById(id.ktv_container_option_button);
        this.viewSpace = this.findViewById(id.ktv_view_space);
        this.previewFrameLayout = (ConstraintLayout)this.findViewById(id.ktv_seek_player_preview);
        this.playerView = (PlayerView)this.findViewById(id.ktv_seek_player_view);
        this.thumbnailTextSeekTime = this.findViewById(id.ktv_text_thumbnail_seek_time);
        ViewGroup viewGroup0 = this.containerSeekBar;
        if(viewGroup0 != null) {
            viewGroup0.setAccessibilityDelegate(new View.AccessibilityDelegate() {
                {
                    KakaoTVNormalController.this = kakaoTVNormalController0;
                    super();
                }

                @Override  // android.view.View$AccessibilityDelegate
                public boolean performAccessibilityAction(View view0, int v, Bundle bundle0) {
                    A.checkNotNullParameter(view0, "host");
                    A.checkNotNullParameter(bundle0, "args");
                    if(v == 0x40) {
                        View view1 = KakaoTVNormalController.this.textDuration;
                        CharSequence charSequence0 = null;
                        if(!(view1 instanceof TextView)) {
                            view1 = null;
                        }
                        String s = String.valueOf((((TextView)view1) == null ? null : ((TextView)view1).getText()));
                        View view2 = KakaoTVNormalController.this.textCurrentTime instanceof TextView ? KakaoTVNormalController.this.textCurrentTime : null;
                        if(((TextView)view2) != null) {
                            charSequence0 = ((TextView)view2).getText();
                        }
                        int v1 = string.content_description_progress;
                        String s1 = KakaoTVNormalController.this.getResources().getString(v1);
                        A.checkNotNullExpressionValue(s1, "resources.getString(res)");
                        String s2 = String.format(s1, Arrays.copyOf(new Object[]{TimeUtil.stringToDescription(s), TimeUtil.stringToDescription(String.valueOf(charSequence0))}, 2));
                        A.checkNotNullExpressionValue(s2, "java.lang.String.format(format, *args)");
                        view0.setContentDescription(s2);
                    }
                    return super.performAccessibilityAction(view0, v, bundle0);
                }
            });
        }
        View view16 = this.findViewById(id.ktv_text_action_button);
        this.textActionButton = (TextView)view16;
        if(((TextView)view16) != null) {
            KotlinUtils.clickWithDebounce$default(((TextView)view16), 0L, new l() {
                {
                    KakaoTVNormalController.this = kakaoTVNormalController0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVNormalController.this.getListener();
                    if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                        baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickActionButton();
                    }
                }
            }, 1, null);
        }
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void minimalize() {
        ViewGroup viewGroup0 = this.layoutControllerContainer;
        if(viewGroup0 != null) {
            viewGroup0.setVisibility(8);
        }
        this.hideControllerViewImmidiately();
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void normalize() {
        ImageView imageView0 = this.imageFull;
        if(imageView0 != null) {
            imageView0.setVisibility(0);
        }
        View view0 = this.imageAspectRatio;
        if(view0 != null) {
            view0.setVisibility(8);
        }
        ViewGroup viewGroup0 = this.layoutControllerContainer;
        if(viewGroup0 != null) {
            viewGroup0.setVisibility(0);
        }
        this.updateBottomControllerLayout();
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedActionButtonText(String s) {
        TextView textView0 = this.textActionButton;
        if(textView0 != null) {
            textView0.setText(s);
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedActionButtonVisible(boolean z) {
        KotlinUtils.setVisible(this.textActionButton, z);
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedFitModeState(boolean z) {
        View view0 = this.imageAspectRatio;
        if(view0 != null) {
            view0.setSelected(z);
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedFullScreenButtonData(ButtonData kTVButtonMediator$ButtonData0) {
        int v;
        Context context0;
        A.checkNotNullParameter(kTVButtonMediator$ButtonData0, "buttonData");
        ImageView imageView0 = this.imageFull;
        if(imageView0 != null) {
            imageView0.setSelected(kTVButtonMediator$ButtonData0.isSelected());
        }
        ImageView imageView1 = this.imageFull;
        if(imageView1 != null) {
            if(this.isSelected()) {
                context0 = this.getContext();
                v = string.content_description_normal_screen;
            }
            else {
                context0 = this.getContext();
                v = string.content_description_full_screen;
            }
            imageView1.setContentDescription(context0.getString(v));
        }
        ImageView imageView2 = this.imageFull;
        if(imageView2 != null) {
            imageView2.setImageResource(kTVButtonMediator$ButtonData0.getImageResourceId());
        }
    }

    private final void onChangedHighlightRange(List list0) {
        View view0 = this.seekBar instanceof KTVSeekBar ? this.seekBar : null;
        if(((KTVSeekBar)view0) != null) {
            ((KTVSeekBar)view0).setHighlightList(list0);
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedMute(boolean z) {
        View view0 = this.imageMute;
        if(view0 != null) {
            view0.setSelected(z);
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedPlusFriend(boolean z) {
        View view0 = this.imagePlusFriend;
        if(view0 != null) {
            view0.setSelected(z);
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedTitle(String s) {
        A.checkNotNullParameter(s, "title");
        View view0 = this.textTitle instanceof TextView ? this.textTitle : null;
        if(((TextView)view0) != null) {
            ((TextView)view0).setText(s);
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedVideoProgress(long v, long v1, long v2) {
        View view0 = this.seekBar;
        View view1 = null;
        if(!(view0 instanceof KTVSeekBar)) {
            view0 = null;
        }
        if(((KTVSeekBar)view0) != null) {
            ((KTVSeekBar)view0).setMax(((int)v2));
            ((KTVSeekBar)view0).setSecondaryProgress(((int)v1));
        }
        View view2 = this.textDuration instanceof TextView ? this.textDuration : null;
        if(((TextView)view2) != null) {
            ((TextView)view2).setText(TimeUtil.timeToString(v2));
        }
        if(!this.isSeekFromUser) {
            View view3 = this.seekBar instanceof KTVSeekBar ? this.seekBar : null;
            if(((KTVSeekBar)view3) != null) {
                ((KTVSeekBar)view3).setProgress(((int)v));
            }
            View view4 = this.textCurrentTime;
            if(view4 instanceof TextView) {
                view1 = view4;
            }
            if(((TextView)view1) != null) {
                ((TextView)view1).setText(TimeUtil.timeToString(v, v2));
            }
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedVisibleCloseButton(boolean z) {
        View view0 = this.imageClose;
        if(view0 != null) {
            view0.setVisibility((z ? 0 : 8));
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedVisibleMuteButton(boolean z) {
        int v = 0;
        if(z) {
            this.setVisibility(0);
            this.hideControllerViewImmidiately();
        }
        View view0 = this.imageMute;
        if(view0 != null) {
            view0.setVisibility((z ? 0 : 8));
        }
        Space space0 = this.spaceMute;
        if(space0 != null) {
            if(!z) {
                v = 8;
            }
            space0.setVisibility(v);
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedVisiblePlusFriendButton(boolean z) {
        View view0 = this.imagePlusFriend;
        if(view0 != null) {
            view0.setVisibility((z ? 0 : 8));
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedVisiblePopupButton(boolean z) {
        View view0 = this.imagePopup;
        if(view0 != null) {
            view0.setVisibility((z ? 0 : 8));
        }
    }

    @Override  // android.view.View
    public void onConfigurationChanged(Configuration configuration0) {
        A.checkNotNullParameter(configuration0, "newConfig");
        super.onConfigurationChanged(configuration0);
        this.updateBottomControllerLayout();
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ExoPlayerManager exoPlayerManager0 = this.playerManager;
        if(exoPlayerManager0 != null) {
            exoPlayerManager0.release();
        }
        this.playerManager = null;
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseAdBannerController
    public void onMidTextBanner(String s) {
        A.checkNotNullParameter(s, "text");
        View view0 = this.textMidTextBanner instanceof TextView ? this.textMidTextBanner : null;
        if(((TextView)view0) != null) {
            ((TextView)view0).setText(s);
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onPause() {
        View view0 = this.buttonPlayPause;
        if(view0 != null) {
            view0.setSelected(false);
        }
        this.onPlayPauseButtonDescription();
        this.removeHideComponentsMessage();
    }

    private final void onPlayPauseButtonDescription() {
        View view0 = this.buttonPlayPause;
        if(view0 != null) {
            view0.setContentDescription((view0.isSelected() ? this.getContext().getString(string.content_description_pause) : this.getContext().getString(string.content_description_start)));
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseAdBannerController
    public void onRemindBanner(String s) {
        A.checkNotNullParameter(s, "imageUrl");
        View view0 = this.imageRemindBanner instanceof KTVImageView ? this.imageRemindBanner : null;
        if(((KTVImageView)view0) != null) {
            KTVImageView.loadImage$default(((KTVImageView)view0), s, false, null, 6, null);
        }
    }

    @Override  // com.kakao.tv.player.widget.KTVSeekBar$OnSeekListener
    public void onSeekEnd(int v, int v1, int v2) {
        this.isSeekFromUser = false;
        if(!this.isVisibleSeekingThumbnail || (this.seekUrl == null || this.seekUrl.length() == 0)) {
            AnimationUtil.fadeOutView$default(this.textSeekTime, 0L, null, 3, null);
        }
        else {
            float f = this.getFrameX(v, v1, v2);
            ConstraintLayout constraintLayout0 = this.previewFrameLayout;
            if(constraintLayout0 != null) {
                constraintLayout0.setX(f);
            }
            ConstraintLayout constraintLayout1 = this.previewFrameLayout;
            if(constraintLayout1 != null) {
                constraintLayout1.setVisibility(4);
            }
        }
        AnimationUtil.fadeInView$default(this.buttonPlayPause, 0L, null, 3, null);
        OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = this.getListener();
        if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null && baseKakaoTVController$OnKakaoTVPlayerControllerListener0.isPlaying()) {
            this.sendHideComponentsMessage();
        }
        OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener1 = this.getListener();
        if(baseKakaoTVController$OnKakaoTVPlayerControllerListener1 != null) {
            baseKakaoTVController$OnKakaoTVPlayerControllerListener1.seekTo(((long)v));
        }
    }

    @Override  // com.kakao.tv.player.widget.KTVSeekBar$OnSeekListener
    public void onSeekPositionChanged(int v, int v1, int v2) {
        this.removeHideComponentsMessage();
        View view0 = this.textCurrentTime;
        View view1 = null;
        if(!(view0 instanceof TextView)) {
            view0 = null;
        }
        if(((TextView)view0) != null) {
            ((TextView)view0).setText(TimeUtil.timeToString(v, v1));
        }
        if(!this.isVisibleSeekingThumbnail || (this.seekUrl == null || this.seekUrl.length() == 0)) {
            View view3 = this.textSeekTime;
            if(view3 instanceof TextView) {
                view1 = view3;
            }
            if(((TextView)view1) != null) {
                ((TextView)view1).setText(TimeUtil.timeToString(v));
            }
        }
        else {
            View view2 = this.thumbnailTextSeekTime;
            if(view2 instanceof TextView) {
                view1 = view2;
            }
            if(((TextView)view1) != null) {
                ((TextView)view1).setText(TimeUtil.timeToString(v));
            }
            float f = this.getFrameX(v, v1, v2);
            ConstraintLayout constraintLayout0 = this.previewFrameLayout;
            if(constraintLayout0 != null) {
                constraintLayout0.setX(f);
            }
            ExoPlayerManager exoPlayerManager0 = this.playerManager;
            if(exoPlayerManager0 != null) {
                exoPlayerManager0.seekTo(Math.min(exoPlayerManager0.getDuration(), v));
            }
        }
    }

    @Override  // com.kakao.tv.player.widget.KTVSeekBar$OnSeekListener
    public void onSeekStart(int v, int v1, int v2) {
        this.isSeekFromUser = true;
        View view0 = this.textSeekTime;
        CharSequence charSequence0 = null;
        if(!(view0 instanceof TextView)) {
            view0 = null;
        }
        if(((TextView)view0) != null) {
            View view1 = this.textCurrentTime instanceof TextView ? this.textCurrentTime : null;
            if(((TextView)view1) != null) {
                charSequence0 = ((TextView)view1).getText();
            }
            ((TextView)view0).setText(String.valueOf(charSequence0));
        }
        if(!this.isVisibleSeekingThumbnail || (this.seekUrl == null || this.seekUrl.length() == 0)) {
            AnimationUtil.fadeInView$default(this.textSeekTime, 0L, null, 3, null);
        }
        else {
            ConstraintLayout constraintLayout0 = this.previewFrameLayout;
            if(constraintLayout0 != null) {
                constraintLayout0.setVisibility(0);
            }
            float f = this.getFrameX(v, v1, v2);
            ConstraintLayout constraintLayout1 = this.previewFrameLayout;
            if(constraintLayout1 != null) {
                constraintLayout1.setX(f);
            }
        }
        AnimationUtil.fadeOutView$default(this.buttonPlayPause, 0L, null, 3, null);
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onStart(boolean z) {
        View view0 = this.buttonPlayPause;
        if(view0 != null) {
            view0.setSelected(true);
        }
        this.onPlayPauseButtonDescription();
    }

    private final void setFullLandscapeLayout() {
        this.setNormalLayout();
    }

    private final void setFullPortraitLayout() {
        if(this.viewSpace == null || this.viewSpace.getVisibility() != 0) {
            View view0 = this.viewSpace;
            if(view0 != null) {
                view0.setVisibility(0);
            }
        }
        ViewGroup viewGroup0 = this.containerSeekBar;
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = null;
        if(viewGroup0 != null) {
            ViewGroup.LayoutParams viewGroup$LayoutParams1 = viewGroup0.getLayoutParams();
            if(!(viewGroup$LayoutParams1 instanceof RelativeLayout.LayoutParams)) {
                viewGroup$LayoutParams1 = null;
            }
            if(((RelativeLayout.LayoutParams)viewGroup$LayoutParams1) != null) {
                ((RelativeLayout.LayoutParams)viewGroup$LayoutParams1).addRule(16, 0);
                ((RelativeLayout.LayoutParams)viewGroup$LayoutParams1).width = -1;
                viewGroup0.setLayoutParams(((RelativeLayout.LayoutParams)viewGroup$LayoutParams1));
            }
        }
        ViewGroup viewGroup1 = this.containerOptionButtons;
        if(viewGroup1 != null) {
            ViewGroup.LayoutParams viewGroup$LayoutParams2 = viewGroup1.getLayoutParams();
            if(!(viewGroup$LayoutParams2 instanceof RelativeLayout.LayoutParams)) {
                viewGroup$LayoutParams2 = null;
            }
            if(((RelativeLayout.LayoutParams)viewGroup$LayoutParams2) != null) {
                ((RelativeLayout.LayoutParams)viewGroup$LayoutParams2).addRule(3, id.ktv_container_seek_bar);
                ((RelativeLayout.LayoutParams)viewGroup$LayoutParams2).width = -1;
                viewGroup1.setLayoutParams(((RelativeLayout.LayoutParams)viewGroup$LayoutParams2));
            }
        }
        View view1 = this.imageAspectRatio;
        if(view1 != null) {
            ViewGroup.LayoutParams viewGroup$LayoutParams3 = view1.getLayoutParams();
            if(viewGroup$LayoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                viewGroup$LayoutParams0 = viewGroup$LayoutParams3;
            }
            if(((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0) != null) {
                Context context0 = view1.getContext();
                A.checkNotNullExpressionValue(context0, "context");
                ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).leftMargin = AndroidUtils.getDimenToPixel(context0, dimen.controller_button_edge_margin);
                view1.setLayoutParams(((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0));
            }
        }
        this.requestLayout();
    }

    private final void setNormalLayout() {
        if(this.viewSpace != null && this.viewSpace.getVisibility() == 0) {
            View view0 = this.viewSpace;
            if(view0 != null) {
                view0.setVisibility(8);
            }
        }
        ViewGroup viewGroup0 = this.containerSeekBar;
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = null;
        if(viewGroup0 != null) {
            ViewGroup.LayoutParams viewGroup$LayoutParams1 = viewGroup0.getLayoutParams();
            if(!(viewGroup$LayoutParams1 instanceof RelativeLayout.LayoutParams)) {
                viewGroup$LayoutParams1 = null;
            }
            if(((RelativeLayout.LayoutParams)viewGroup$LayoutParams1) != null) {
                ((RelativeLayout.LayoutParams)viewGroup$LayoutParams1).addRule(16, id.ktv_container_option_button);
                ((RelativeLayout.LayoutParams)viewGroup$LayoutParams1).width = -2;
                viewGroup0.setLayoutParams(((RelativeLayout.LayoutParams)viewGroup$LayoutParams1));
            }
        }
        ViewGroup viewGroup1 = this.containerOptionButtons;
        if(viewGroup1 != null) {
            ViewGroup.LayoutParams viewGroup$LayoutParams2 = viewGroup1.getLayoutParams();
            if(!(viewGroup$LayoutParams2 instanceof RelativeLayout.LayoutParams)) {
                viewGroup$LayoutParams2 = null;
            }
            if(((RelativeLayout.LayoutParams)viewGroup$LayoutParams2) != null) {
                ((RelativeLayout.LayoutParams)viewGroup$LayoutParams2).addRule(3, 0);
                ((RelativeLayout.LayoutParams)viewGroup$LayoutParams2).width = -2;
                viewGroup1.setLayoutParams(((RelativeLayout.LayoutParams)viewGroup$LayoutParams2));
            }
        }
        View view1 = this.imageAspectRatio;
        if(view1 != null) {
            ViewGroup.LayoutParams viewGroup$LayoutParams3 = view1.getLayoutParams();
            if(viewGroup$LayoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                viewGroup$LayoutParams0 = viewGroup$LayoutParams3;
            }
            if(((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0) != null) {
                ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).leftMargin = 0;
                view1.setLayoutParams(((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0));
            }
        }
        this.requestLayout();
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseAdBannerController
    public void setPresenter(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0) {
        A.checkNotNullParameter(kakaoTVPlayerPresenter0, "presenter");
        super.setPresenter(kakaoTVPlayerPresenter0);
        KTVControllerViewModel kTVControllerViewModel0 = kakaoTVPlayerPresenter0.getControllerViewModel();
        kTVControllerViewModel0.isVisibleSeekingThumbnail().observe(this.getLifecycleOwner(), new Y(kakaoTVPlayerPresenter0) {
            final KakaoTVPlayerPresenter $presenter$inlined;

            {
                KakaoTVNormalController.this = kakaoTVNormalController0;
                this.$presenter$inlined = kakaoTVPlayerPresenter0;
                super();
            }

            public final void onChanged(Boolean boolean0) {
                KakaoTVNormalController.this.isVisibleSeekingThumbnail = boolean0 == null ? false : boolean0.booleanValue();
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((Boolean)object0));
            }
        });
        kTVControllerViewModel0.isLiveReplay().observe(this.getLifecycleOwner(), new Y(kakaoTVPlayerPresenter0) {
            final KakaoTVPlayerPresenter $presenter$inlined;

            {
                KakaoTVNormalController.this = kakaoTVNormalController0;
                this.$presenter$inlined = kakaoTVPlayerPresenter0;
                super();
            }

            public final void onChanged(Boolean boolean0) {
                View view0 = KakaoTVNormalController.this.imageLiveReplay;
                if(view0 != null) {
                    KotlinUtils.setVisible(view0, (boolean0 == null ? false : boolean0.booleanValue()));
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((Boolean)object0));
            }
        });
        kTVControllerViewModel0.getSeekUrl().observe(this.getLifecycleOwner(), new Y(kakaoTVPlayerPresenter0) {
            final KakaoTVPlayerPresenter $presenter$inlined;

            {
                KakaoTVNormalController.this = kakaoTVNormalController0;
                this.$presenter$inlined = kakaoTVPlayerPresenter0;
                super();
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((String)object0));
            }

            public final void onChanged(String s) {
                KakaoTVNormalController kakaoTVNormalController0 = KakaoTVNormalController.this;
                if(!kakaoTVNormalController0.isVisibleSeekingThumbnail) {
                    return;
                }
                kakaoTVNormalController0.seekUrl = s;
                if(s == null || s.length() == 0) {
                    ExoPlayerManager exoPlayerManager2 = KakaoTVNormalController.this.playerManager;
                    if(exoPlayerManager2 != null) {
                        exoPlayerManager2.release();
                        KakaoTVNormalController.this.playerManager = null;
                    }
                }
                else {
                    if(KakaoTVNormalController.this.playerManager == null) {
                        Context context0 = KakaoTVNormalController.this.getContext();
                        A.checkNotNullExpressionValue(context0, "context");
                        ExoPlayerManager exoPlayerManager0 = new ExoPlayerManager(context0);
                        KakaoTVNormalController.this.playerManager = exoPlayerManager0;
                    }
                    Uri uri0 = Uri.parse(s);
                    List list0 = this.$presenter$inlined.getCdnCookieManager$kakaotv_player_release().getCookie(s);
                    ExoPlayerManager exoPlayerManager1 = KakaoTVNormalController.this.playerManager;
                    if(exoPlayerManager1 != null) {
                        exoPlayerManager1.release();
                        exoPlayerManager1.initMediaPlayer();
                        exoPlayerManager1.soundOff();
                        exoPlayerManager1.setUseCache(true);
                        Map map0 = F0.mapOf(t.to("Cookie", s0.joinToString$default(list0, ";", null, null, 0, null, null, 62, null)));
                        A.checkNotNullExpressionValue(uri0, "uri");
                        exoPlayerManager1.setDataSource(map0, new Uri[]{uri0});
                        A.checkNotNullExpressionValue(b0.CLOSEST_SYNC, "SeekParameters.CLOSEST_SYNC");
                        exoPlayerManager1.seekParameters(b0.CLOSEST_SYNC);
                        PlayerView playerView0 = KakaoTVNormalController.this.playerView;
                        if(playerView0 != null) {
                            playerView0.setPlayer(exoPlayerManager1.getPlayer());
                        }
                    }
                }
            }
        });
        kTVControllerViewModel0.getHighlightList().observe(this.getLifecycleOwner(), new Y(kakaoTVPlayerPresenter0) {
            final KakaoTVPlayerPresenter $presenter$inlined;

            {
                KakaoTVNormalController.this = kakaoTVNormalController0;
                this.$presenter$inlined = kakaoTVPlayerPresenter0;
                super();
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((List)object0));
            }

            public final void onChanged(List list0) {
                KakaoTVNormalController kakaoTVNormalController0 = KakaoTVNormalController.this;
                if(list0 == null) {
                    list0 = h0.emptyList();
                }
                kakaoTVNormalController0.onChangedHighlightRange(list0);
            }
        });
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void setVisibleFullScreenButton(boolean z) {
        ImageView imageView0 = this.imageFull;
        if(imageView0 != null) {
            imageView0.setVisibility((z ? 0 : 8));
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void showControllerView(boolean z) {
        super.showControllerView(z);
        this.onPlayPauseButtonDescription();
    }

    private final void updateBottomControllerLayout() {
        if(this.isFullMode()) {
            Resources resources0 = this.getResources();
            A.checkNotNullExpressionValue(resources0, "resources");
            View view0 = null;
            if(resources0.getConfiguration().orientation == 2) {
                this.setFullLandscapeLayout();
                View view1 = this.imageAspectRatio;
                if(view1 instanceof ImageView) {
                    view0 = view1;
                }
                if(((ImageView)view0) != null) {
                    ((ImageView)view0).setImageResource(drawable.ktv_selector_image_expand_land);
                }
            }
            else {
                this.setFullPortraitLayout();
                View view2 = this.imageAspectRatio;
                if(view2 instanceof ImageView) {
                    view0 = view2;
                }
                if(((ImageView)view0) != null) {
                    ((ImageView)view0).setImageResource(drawable.ktv_selector_image_expand_port);
                }
            }
        }
        else {
            this.setNormalLayout();
        }
    }
}

