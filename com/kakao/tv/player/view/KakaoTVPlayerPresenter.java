package com.kakao.tv.player.view;

import B.e;
import android.content.Context;
import android.media.AudioManager.OnAudioFocusChangeListener;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build.VERSION;
import androidx.compose.animation.j0;
import androidx.lifecycle.F;
import androidx.lifecycle.S;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.gson.i;
import com.kakao.tv.ad.KTVAdEventListener;
import com.kakao.tv.ad.KTVAdManager;
import com.kakao.tv.ad.KTVAdManagerHelper;
import com.kakao.tv.ad.exception.KTVAdException;
import com.kakao.tv.ad.exception.KTVAdNetworkException;
import com.kakao.tv.ad.model.ADBanner.Type;
import com.kakao.tv.ad.model.ADBanner;
import com.kakao.tv.ad.util.KotlinUtilsKt;
import com.kakao.tv.common.model.AdditionalInfo;
import com.kakao.tv.common.model.KakaoLinkMeta;
import com.kakao.tv.common.model.KakaoTVEnums.CompletionMode;
import com.kakao.tv.common.model.KakaoTVEnums.PlayerType;
import com.kakao.tv.common.model.KakaoTVEnums.ScreenMode;
import com.kakao.tv.common.model.KakaoTVEnums.VideoOrientationType;
import com.kakao.tv.common.model.KatzError;
import com.kakao.tv.common.model.VideoLocation;
import com.kakao.tv.common.model.VideoProfile;
import com.kakao.tv.common.model.katz.KatzAction;
import com.kakao.tv.common.model.katz.KatzActionButton;
import com.kakao.tv.common.model.katz.KatzActionRequest;
import com.kakao.tv.common.model.katz.KatzPct;
import com.kakao.tv.common.model.katz.KatzPit;
import com.kakao.tv.common.model.katz.KatzPlay;
import com.kakao.tv.common.model.katz.KatzPvt;
import com.kakao.tv.common.model.katz.KatzReady;
import com.kakao.tv.common.model.katz.KatzReadyNPlay;
import com.kakao.tv.common.model.katz.KatzVideoLocation;
import com.kakao.tv.common.model.katz.VideoMeta;
import com.kakao.tv.common.model.qoe.Qoe;
import com.kakao.tv.player.KakaoTVSDK;
import com.kakao.tv.player.R.color;
import com.kakao.tv.player.R.dimen;
import com.kakao.tv.player.R.string;
import com.kakao.tv.player.access.WithCookie;
import com.kakao.tv.player.access.provider.KatzProvider;
import com.kakao.tv.player.access.provider.NewKlimtProvider;
import com.kakao.tv.player.access.provider.TrackingProvider;
import com.kakao.tv.player.common.Size;
import com.kakao.tv.player.common.delegate.PctTrackingDelegate;
import com.kakao.tv.player.common.delegate.PvtTrackingDelegate;
import com.kakao.tv.player.common.delegate.QoeTrackingDelegate;
import com.kakao.tv.player.common.delegate.Tracker;
import com.kakao.tv.player.cookie.CdnCookieManager;
import com.kakao.tv.player.develop.PlayerMode;
import com.kakao.tv.player.helper.KTVWebLinkUrlHelper;
import com.kakao.tv.player.lifecycle.InternalLiveData;
import com.kakao.tv.player.listener.LogListener.ActionCode;
import com.kakao.tv.player.listener.LogListener;
import com.kakao.tv.player.listener.OnTimerTaskListener;
import com.kakao.tv.player.listener.PlayerManagerListener;
import com.kakao.tv.player.listener.SimplePlayerListener;
import com.kakao.tv.player.models.KTVKakaoLinkData;
import com.kakao.tv.player.models.ServerLog;
import com.kakao.tv.player.models.Subtitle;
import com.kakao.tv.player.models.VideoQuality;
import com.kakao.tv.player.models.VideoRequest.Builder;
import com.kakao.tv.player.models.VideoRequest;
import com.kakao.tv.player.models.enums.VideoType;
import com.kakao.tv.player.models.impression.LiveAdditionalData;
import com.kakao.tv.player.models.impression.LiveLink;
import com.kakao.tv.player.models.klimt.AgeAuth;
import com.kakao.tv.player.models.klimt.ClipLinkResult;
import com.kakao.tv.player.models.klimt.LiveLinkResult;
import com.kakao.tv.player.models.livelink.LiveStat;
import com.kakao.tv.player.models.metadata.ClipMetaData;
import com.kakao.tv.player.models.metadata.LiveMetaData;
import com.kakao.tv.player.models.relate.RelateClipLinks;
import com.kakao.tv.player.network.KTVAdHttpClient;
import com.kakao.tv.player.network.exception.KatzException;
import com.kakao.tv.player.network.request.base.Response;
import com.kakao.tv.player.player.BasePlayerManager;
import com.kakao.tv.player.player.ExoPlayerManager;
import com.kakao.tv.player.player.metadata.IMetadata;
import com.kakao.tv.player.player.video.VideoTrack;
import com.kakao.tv.player.presenter.Presenter;
import com.kakao.tv.player.shared.Preference;
import com.kakao.tv.player.utils.AndroidUtils;
import com.kakao.tv.player.utils.ConvertUtils;
import com.kakao.tv.player.utils.JsonUtils;
import com.kakao.tv.player.utils.KotlinUtils;
import com.kakao.tv.player.utils.NetworkUtils;
import com.kakao.tv.player.utils.PlayerLog;
import com.kakao.tv.player.utils.TimeUtil;
import com.kakao.tv.player.utils.VmapJsonObjectConverter;
import com.kakao.tv.player.utils.timer.DynamicTimerTask;
import com.kakao.tv.player.view.controller.ControllerObserver;
import com.kakao.tv.player.view.data.KTVChannelData;
import com.kakao.tv.player.view.data.KTVMediaData.Live;
import com.kakao.tv.player.view.data.KTVMediaData.Vod;
import com.kakao.tv.player.view.data.KTVMediaData;
import com.kakao.tv.player.view.data.KTVMediaRawData;
import com.kakao.tv.player.view.data.MediaDataExtensionsKt;
import com.kakao.tv.player.view.models.ActionButtonData;
import com.kakao.tv.player.view.models.AlertType;
import com.kakao.tv.player.view.models.PlayerViewState.Cover;
import com.kakao.tv.player.view.models.PlayerViewState.DataAlert;
import com.kakao.tv.player.view.models.PlayerViewState.Error.Adult;
import com.kakao.tv.player.view.models.PlayerViewState.Error.Alert;
import com.kakao.tv.player.view.models.PlayerViewState.Error.Normal;
import com.kakao.tv.player.view.models.PlayerViewState.Error;
import com.kakao.tv.player.view.models.PlayerViewState.Finish.Clip;
import com.kakao.tv.player.view.models.PlayerViewState.Finish.Purchase;
import com.kakao.tv.player.view.models.PlayerViewState.Finish;
import com.kakao.tv.player.view.models.PlayerViewState.None;
import com.kakao.tv.player.view.models.PlayerViewState.Preparing;
import com.kakao.tv.player.view.models.PlayerViewState.Video;
import com.kakao.tv.player.view.models.PlayerViewState;
import com.kakao.tv.player.view.models.VideoProgressData;
import com.kakao.tv.player.view.player.PlayerSettings.Companion;
import com.kakao.tv.player.view.player.PlayerSettings;
import com.kakao.tv.player.view.viewmodels.KTVActionViewModel;
import com.kakao.tv.player.view.viewmodels.KTVAdViewModel;
import com.kakao.tv.player.view.viewmodels.KTVCommonViewModel;
import com.kakao.tv.player.view.viewmodels.KTVControllerViewModel;
import com.kakao.tv.player.view.viewmodels.KTVCoverViewModel;
import com.kakao.tv.player.view.viewmodels.KTVDebugViewModel;
import com.kakao.tv.player.view.viewmodels.KTVFinishedViewModel;
import com.kakao.tv.player.view.viewmodels.KTVPlayerViewModel;
import com.kakao.tv.player.view.viewmodels.KTVTabSeekingViewModel;
import com.kakao.tv.player.view.viewmodels.KTVToastViewModel;
import com.kakao.tv.player.view.viewmodels.KTVVideoRatingViewModel;
import com.kakao.tv.player.view.viewmodels.KTVViewModel;
import com.kakao.tv.player.widget.KTVSeekBar.Highlight;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.F0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kotlin.n;
import kotlin.t;
import r1.a;
import r1.f;
import r1.g;
import r1.h;
import r3.f0;

@Metadata(d1 = {"\u0000\u00B8\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0018\n\u0002\u0010\t\n\u0002\b-\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000F*\u0002\u00FB\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000F\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u00A2\u0006\u0004\b\u0006\u0010\u0007J\u000F\u0010\u000B\u001A\u00020\bH\u0000\u00A2\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u0010\u001A\u00020\b2\b\u0010\r\u001A\u0004\u0018\u00010\fH\u0000\u00A2\u0006\u0004\b\u000E\u0010\u000FJ\u001F\u0010\u0016\u001A\u00020\b2\u0006\u0010\u0012\u001A\u00020\u00112\u0006\u0010\u0013\u001A\u00020\u0011H\u0000\u00A2\u0006\u0004\b\u0014\u0010\u0015J\u001F\u0010\u0018\u001A\u00020\b2\u0006\u0010\u0012\u001A\u00020\u00112\u0006\u0010\u0013\u001A\u00020\u0011H\u0000\u00A2\u0006\u0004\b\u0017\u0010\u0015J!\u0010\u001E\u001A\u00020\u001D2\b\u0010\u001A\u001A\u0004\u0018\u00010\u00192\b\u0010\u001C\u001A\u0004\u0018\u00010\u001B\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\u0015\u0010\"\u001A\u00020\b2\u0006\u0010!\u001A\u00020 \u00A2\u0006\u0004\b\"\u0010#J\u0017\u0010\'\u001A\u00020\b2\u0006\u0010$\u001A\u00020\u0000H\u0000\u00A2\u0006\u0004\b%\u0010&J\u0017\u0010,\u001A\u00020\b2\u0006\u0010)\u001A\u00020(H\u0000\u00A2\u0006\u0004\b*\u0010+J\u0017\u0010/\u001A\u00020\b2\b\u0010.\u001A\u0004\u0018\u00010-\u00A2\u0006\u0004\b/\u00100J\'\u00106\u001A\u00020\b2\u0006\u00101\u001A\u00020\u001B2\u000E\u00103\u001A\n\u0012\u0004\u0012\u00020\u001B\u0018\u000102H\u0000\u00A2\u0006\u0004\b4\u00105J\u001F\u0010:\u001A\u00020\b2\u0006\u00101\u001A\u00020\u001B2\u0006\u00107\u001A\u00020\u001BH\u0000\u00A2\u0006\u0004\b8\u00109J\u000F\u0010<\u001A\u00020\bH\u0000\u00A2\u0006\u0004\b;\u0010\nJ\u0015\u0010?\u001A\u00020\b2\u0006\u0010>\u001A\u00020=\u00A2\u0006\u0004\b?\u0010@J\u000F\u0010B\u001A\u00020\bH\u0000\u00A2\u0006\u0004\bA\u0010\nJ\u0017\u0010D\u001A\u00020\b2\u0006\u0010>\u001A\u00020=H\u0000\u00A2\u0006\u0004\bC\u0010@J\u0017\u0010F\u001A\u00020\b2\u0006\u0010>\u001A\u00020=H\u0000\u00A2\u0006\u0004\bE\u0010@J\u0017\u0010K\u001A\u00020\b2\u0006\u0010H\u001A\u00020GH\u0000\u00A2\u0006\u0004\bI\u0010JJ%\u0010Q\u001A\u00020\b2\u0014\u0010N\u001A\u0010\u0012\u0006\u0012\u0004\u0018\u00010M\u0012\u0004\u0012\u00020\b0LH\u0000\u00A2\u0006\u0004\bO\u0010PJ%\u0010T\u001A\u00020\b2\u0014\u0010N\u001A\u0010\u0012\u0006\u0012\u0004\u0018\u00010R\u0012\u0004\u0012\u00020\b0LH\u0000\u00A2\u0006\u0004\bS\u0010PJ1\u0010[\u001A\u00020\b2\f\u0010V\u001A\b\u0012\u0004\u0012\u00020\b0U2\u0012\u0010X\u001A\u000E\u0012\u0004\u0012\u00020W\u0012\u0004\u0012\u00020\b0LH\u0000\u00A2\u0006\u0004\bY\u0010ZJ\u000F\u0010]\u001A\u00020\bH\u0000\u00A2\u0006\u0004\b\\\u0010\nJ/\u0010c\u001A\u00020\b2\u0006\u0010^\u001A\u00020\u001B2\n\b\u0002\u0010_\u001A\u0004\u0018\u00010\u001B2\n\b\u0002\u0010`\u001A\u0004\u0018\u00010\u001BH\u0000\u00A2\u0006\u0004\ba\u0010bJ\u000F\u0010e\u001A\u00020\bH\u0000\u00A2\u0006\u0004\bd\u0010\nJ\u0015\u0010g\u001A\u00020\b2\u0006\u0010f\u001A\u00020\u001D\u00A2\u0006\u0004\bg\u0010hJ\u000F\u0010j\u001A\u00020\bH\u0000\u00A2\u0006\u0004\bi\u0010\nJ\u000F\u0010l\u001A\u00020\bH\u0000\u00A2\u0006\u0004\bk\u0010\nJ\r\u0010m\u001A\u00020\b\u00A2\u0006\u0004\bm\u0010\nJ\r\u0010n\u001A\u00020\b\u00A2\u0006\u0004\bn\u0010\nJ\r\u0010o\u001A\u00020\b\u00A2\u0006\u0004\bo\u0010\nJ\u001F\u0010s\u001A\u00020\b2\u0006\u0010q\u001A\u00020p2\b\b\u0002\u0010r\u001A\u00020\u001D\u00A2\u0006\u0004\bs\u0010tJ\u001F\u0010v\u001A\u00020\b2\u0006\u0010u\u001A\u00020\u001D2\b\b\u0002\u0010r\u001A\u00020\u001D\u00A2\u0006\u0004\bv\u0010wJ\u0015\u0010y\u001A\u00020\b2\u0006\u0010x\u001A\u00020\u001B\u00A2\u0006\u0004\by\u0010zJ\u000F\u0010|\u001A\u00020\bH\u0000\u00A2\u0006\u0004\b{\u0010\nJ\u000F\u0010~\u001A\u00020\bH\u0000\u00A2\u0006\u0004\b}\u0010\nJ\u0019\u0010\u0081\u0001\u001A\u00020\b2\u0006\u0010\u007F\u001A\u00020\u001DH\u0000\u00A2\u0006\u0005\b\u0080\u0001\u0010hJ\u0011\u0010\u0083\u0001\u001A\u00020\bH\u0000\u00A2\u0006\u0005\b\u0082\u0001\u0010\nJ\u0011\u0010\u0085\u0001\u001A\u00020\bH\u0000\u00A2\u0006\u0005\b\u0084\u0001\u0010\nJ\u0011\u0010\u0087\u0001\u001A\u00020\bH\u0000\u00A2\u0006\u0005\b\u0086\u0001\u0010\nJ\u0011\u0010\u0089\u0001\u001A\u00020\bH\u0000\u00A2\u0006\u0005\b\u0088\u0001\u0010\nJ\u0011\u0010\u008B\u0001\u001A\u00020\bH\u0000\u00A2\u0006\u0005\b\u008A\u0001\u0010\nJ\u0011\u0010\u008D\u0001\u001A\u00020\bH\u0000\u00A2\u0006\u0005\b\u008C\u0001\u0010\nJ\u0011\u0010\u008F\u0001\u001A\u00020\bH\u0000\u00A2\u0006\u0005\b\u008E\u0001\u0010\nJ\u0011\u0010\u0091\u0001\u001A\u00020\bH\u0000\u00A2\u0006\u0005\b\u0090\u0001\u0010\nJ\u0011\u0010\u0093\u0001\u001A\u00020\bH\u0000\u00A2\u0006\u0005\b\u0092\u0001\u0010\nJ\u0011\u0010\u0095\u0001\u001A\u00020\bH\u0000\u00A2\u0006\u0005\b\u0094\u0001\u0010\nJ\u0011\u0010\u0097\u0001\u001A\u00020\bH\u0000\u00A2\u0006\u0005\b\u0096\u0001\u0010\nJ&\u0010\u009C\u0001\u001A\u00020\b2\u0007\u0010\u0098\u0001\u001A\u00020\u001B2\t\b\u0002\u0010\u0099\u0001\u001A\u00020pH\u0000\u00A2\u0006\u0006\b\u009A\u0001\u0010\u009B\u0001J5\u0010\u00A0\u0001\u001A\u00020\b2\u0006\u0010\u0012\u001A\u00020\u00112\u0006\u0010\u0013\u001A\u00020\u00112\u0007\u0010\u009D\u0001\u001A\u00020\u00112\b\u0010\u009F\u0001\u001A\u00030\u009E\u0001H\u0016\u00A2\u0006\u0006\b\u00A0\u0001\u0010\u00A1\u0001J\u0011\u0010\u00A2\u0001\u001A\u00020\bH\u0016\u00A2\u0006\u0005\b\u00A2\u0001\u0010\nJ\u0011\u0010\u00A3\u0001\u001A\u00020\bH\u0016\u00A2\u0006\u0005\b\u00A3\u0001\u0010\nJ\'\u0010\u00A7\u0001\u001A\u00020\b2\n\u0010\u00A5\u0001\u001A\u0005\u0018\u00010\u00A4\u00012\u0007\u0010\u00A6\u0001\u001A\u00020\u0011H\u0016\u00A2\u0006\u0006\b\u00A7\u0001\u0010\u00A8\u0001J\u0011\u0010\u00A9\u0001\u001A\u00020\bH\u0016\u00A2\u0006\u0005\b\u00A9\u0001\u0010\nJ\u0011\u0010\u00AA\u0001\u001A\u00020\bH\u0016\u00A2\u0006\u0005\b\u00AA\u0001\u0010\nJ\u0011\u0010\u00AB\u0001\u001A\u00020\bH\u0016\u00A2\u0006\u0005\b\u00AB\u0001\u0010\nJ-\u0010\u00AE\u0001\u001A\u00020\b2\u0007\u0010\u00AC\u0001\u001A\u00020p2\u0007\u0010\u00AD\u0001\u001A\u00020p2\u0007\u0010\u0099\u0001\u001A\u00020pH\u0016\u00A2\u0006\u0006\b\u00AE\u0001\u0010\u00AF\u0001J$\u0010\u00B0\u0001\u001A\u00020\b2\u0007\u0010\u00AC\u0001\u001A\u00020p2\u0007\u0010\u0099\u0001\u001A\u00020pH\u0016\u00A2\u0006\u0006\b\u00B0\u0001\u0010\u00B1\u0001J!\u0010\u00B3\u0001\u001A\u00020\b2\r\u0010\u00B2\u0001\u001A\b\u0012\u0004\u0012\u00020\u001B02H\u0016\u00A2\u0006\u0006\b\u00B3\u0001\u0010\u00B4\u0001J\"\u0010\u00B7\u0001\u001A\u00020\b2\u000E\u0010\u00B6\u0001\u001A\t\u0012\u0005\u0012\u00030\u00B5\u000102H\u0016\u00A2\u0006\u0006\b\u00B7\u0001\u0010\u00B4\u0001J\u0011\u0010\u00B9\u0001\u001A\u00020\bH\u0000\u00A2\u0006\u0005\b\u00B8\u0001\u0010\nJ\u0011\u0010\u00BB\u0001\u001A\u00020\bH\u0000\u00A2\u0006\u0005\b\u00BA\u0001\u0010\nJ\u0011\u0010\u00BD\u0001\u001A\u00020\bH\u0000\u00A2\u0006\u0005\b\u00BC\u0001\u0010\nJ\u001A\u0010\u00C0\u0001\u001A\u00020\b2\u0007\u0010\u00BE\u0001\u001A\u00020\u001DH\u0000\u00A2\u0006\u0005\b\u00BF\u0001\u0010hJ\u0011\u0010\u00C1\u0001\u001A\u00020\bH\u0016\u00A2\u0006\u0005\b\u00C1\u0001\u0010\nJ\u0011\u0010\u00C2\u0001\u001A\u00020\bH\u0016\u00A2\u0006\u0005\b\u00C2\u0001\u0010\nJ\u000F\u0010\u00C3\u0001\u001A\u00020\b\u00A2\u0006\u0005\b\u00C3\u0001\u0010\nJ\u0010\u0010\u00C4\u0001\u001A\u00020\u001D\u00A2\u0006\u0006\b\u00C4\u0001\u0010\u00C5\u0001J\u0018\u0010\u00C7\u0001\u001A\u00020\b2\u0007\u0010\u00C6\u0001\u001A\u00020\u001D\u00A2\u0006\u0005\b\u00C7\u0001\u0010hJ\u0018\u0010\u00C8\u0001\u001A\u00020\b2\u0007\u0010\u00C6\u0001\u001A\u00020\u001D\u00A2\u0006\u0005\b\u00C8\u0001\u0010hJ\u0011\u0010\u00C9\u0001\u001A\u00020\bH\u0002\u00A2\u0006\u0005\b\u00C9\u0001\u0010\nJ\u001A\u0010\u00CB\u0001\u001A\u00020\b2\u0007\u0010\u00CA\u0001\u001A\u00020\u001BH\u0002\u00A2\u0006\u0005\b\u00CB\u0001\u0010zJ\u001C\u0010\u00CC\u0001\u001A\u00020\b2\t\u0010\u00CA\u0001\u001A\u0004\u0018\u00010\u001BH\u0002\u00A2\u0006\u0005\b\u00CC\u0001\u0010zJ\u001B\u0010\u00CE\u0001\u001A\u00020\b2\u0007\u0010\u00CD\u0001\u001A\u00020WH\u0002\u00A2\u0006\u0006\b\u00CE\u0001\u0010\u00CF\u0001J\u0019\u0010\u00D0\u0001\u001A\u00020\b2\u0006\u0010H\u001A\u00020GH\u0002\u00A2\u0006\u0005\b\u00D0\u0001\u0010JJ\u0011\u0010\u00D1\u0001\u001A\u00020\bH\u0002\u00A2\u0006\u0005\b\u00D1\u0001\u0010\nJ\u0011\u0010\u00D2\u0001\u001A\u00020\bH\u0002\u00A2\u0006\u0005\b\u00D2\u0001\u0010\nJ\u0011\u0010\u00D3\u0001\u001A\u00020\bH\u0002\u00A2\u0006\u0005\b\u00D3\u0001\u0010\nJ\"\u0010\u00D4\u0001\u001A\u00020\b2\u000E\u0010\u00B6\u0001\u001A\t\u0012\u0005\u0012\u00030\u00B5\u000102H\u0002\u00A2\u0006\u0006\b\u00D4\u0001\u0010\u00B4\u0001J\u0011\u0010\u00D5\u0001\u001A\u00020\bH\u0002\u00A2\u0006\u0005\b\u00D5\u0001\u0010\nJ\u0011\u0010\u00D6\u0001\u001A\u00020\bH\u0002\u00A2\u0006\u0005\b\u00D6\u0001\u0010\nJ\'\u0010\u00D9\u0001\u001A\u00020\b2\u0007\u0010\u00D7\u0001\u001A\u00020\u001B2\n\b\u0002\u0010\u00D8\u0001\u001A\u00030\u009E\u0001H\u0002\u00A2\u0006\u0006\b\u00D9\u0001\u0010\u00DA\u0001J(\u0010\u00D9\u0001\u001A\u00020\b2\b\u0010\u00DC\u0001\u001A\u00030\u00DB\u00012\n\b\u0002\u0010\u00D8\u0001\u001A\u00030\u009E\u0001H\u0002\u00A2\u0006\u0006\b\u00D9\u0001\u0010\u00DD\u0001J\u001C\u0010\u00E0\u0001\u001A\u00020\b2\b\u0010\u00DF\u0001\u001A\u00030\u00DE\u0001H\u0002\u00A2\u0006\u0006\b\u00E0\u0001\u0010\u00E1\u0001J,\u0010\u00E4\u0001\u001A\u00020\b2\u0007\u0010\u00E2\u0001\u001A\u00020\u001B2\u0007\u0010\u0098\u0001\u001A\u00020\u001B2\u0007\u0010\u00E3\u0001\u001A\u00020\u001BH\u0002\u00A2\u0006\u0005\b\u00E4\u0001\u0010bJ\u0011\u0010\u00E5\u0001\u001A\u00020\bH\u0002\u00A2\u0006\u0005\b\u00E5\u0001\u0010\nJ\u001B\u0010\u00E7\u0001\u001A\u00020\b2\u0007\u0010\u00E6\u0001\u001A\u00020WH\u0002\u00A2\u0006\u0006\b\u00E7\u0001\u0010\u00CF\u0001J\u001C\u0010\u00E9\u0001\u001A\u00020\b2\b\u0010\u00E6\u0001\u001A\u00030\u00E8\u0001H\u0002\u00A2\u0006\u0006\b\u00E9\u0001\u0010\u00EA\u0001J\u001C\u0010\u00ED\u0001\u001A\u00020\b2\b\u0010\u00EC\u0001\u001A\u00030\u00EB\u0001H\u0002\u00A2\u0006\u0006\b\u00ED\u0001\u0010\u00EE\u0001J\u001B\u0010\u00EF\u0001\u001A\u00020\b2\b\u0010>\u001A\u0004\u0018\u00010=H\u0002\u00A2\u0006\u0005\b\u00EF\u0001\u0010@J\u0011\u0010\u00F0\u0001\u001A\u00020\bH\u0002\u00A2\u0006\u0005\b\u00F0\u0001\u0010\nJ\u0011\u0010\u00F1\u0001\u001A\u00020\bH\u0002\u00A2\u0006\u0005\b\u00F1\u0001\u0010\nJ\u0011\u0010\u00F2\u0001\u001A\u00020\bH\u0002\u00A2\u0006\u0005\b\u00F2\u0001\u0010\nJ\u0011\u0010\u00F3\u0001\u001A\u00020\bH\u0002\u00A2\u0006\u0005\b\u00F3\u0001\u0010\nJ\u0011\u0010\u00F4\u0001\u001A\u00020\bH\u0002\u00A2\u0006\u0005\b\u00F4\u0001\u0010\nJ\u001C\u0010\u00F6\u0001\u001A\u00020\b2\t\b\u0002\u0010\u00F5\u0001\u001A\u00020\u001DH\u0002\u00A2\u0006\u0005\b\u00F6\u0001\u0010hJ\u0011\u0010\u00F7\u0001\u001A\u00020\bH\u0002\u00A2\u0006\u0005\b\u00F7\u0001\u0010\nJ\u0011\u0010\u00F8\u0001\u001A\u00020\bH\u0002\u00A2\u0006\u0005\b\u00F8\u0001\u0010\nJ\u001A\u0010\u00FA\u0001\u001A\u00020\b2\u0007\u0010\u00F9\u0001\u001A\u00020\u001DH\u0002\u00A2\u0006\u0005\b\u00FA\u0001\u0010hJ\u001C\u0010\u00FD\u0001\u001A\u00020\b2\b\u0010\u00FC\u0001\u001A\u00030\u00FB\u0001H\u0002\u00A2\u0006\u0006\b\u00FD\u0001\u0010\u00FE\u0001J\u0011\u0010\u00FF\u0001\u001A\u00020\bH\u0002\u00A2\u0006\u0005\b\u00FF\u0001\u0010\nJ\u0011\u0010\u0080\u0002\u001A\u00020\bH\u0002\u00A2\u0006\u0005\b\u0080\u0002\u0010\nJ\u0011\u0010\u0081\u0002\u001A\u00020\bH\u0002\u00A2\u0006\u0005\b\u0081\u0002\u0010\nJ%\u0010\u0084\u0002\u001A\u00020\b2\b\u0010\u0083\u0002\u001A\u00030\u0082\u00022\u0007\u0010\u0098\u0001\u001A\u00020\u001BH\u0002\u00A2\u0006\u0006\b\u0084\u0002\u0010\u0085\u0002J>\u0010\u008A\u0002\u001A\u00020\b2\u0007\u0010\u0086\u0002\u001A\u00020\u00112\u0007\u0010\u0087\u0002\u001A\u00020\u001B2\u000B\b\u0002\u0010\u0088\u0002\u001A\u0004\u0018\u00010\u001B2\u000B\b\u0002\u0010\u0089\u0002\u001A\u0004\u0018\u00010\u001BH\u0002\u00A2\u0006\u0006\b\u008A\u0002\u0010\u008B\u0002J1\u0010\u008D\u0002\u001A\u00020\b2\t\u0010\u008C\u0002\u001A\u0004\u0018\u00010\u001B2\b\u00107\u001A\u0004\u0018\u00010\u001B2\t\u0010\u0098\u0001\u001A\u0004\u0018\u00010\u001BH\u0002\u00A2\u0006\u0005\b\u008D\u0002\u0010bJ\u001C\u0010\u008F\u0002\u001A\u00020\b2\b\u0010\u00A5\u0001\u001A\u00030\u008E\u0002H\u0002\u00A2\u0006\u0006\b\u008F\u0002\u0010\u0090\u0002J\u0011\u0010\u0091\u0002\u001A\u00020\bH\u0002\u00A2\u0006\u0005\b\u0091\u0002\u0010\nJ\u001B\u0010\u0093\u0002\u001A\u00020\b2\u0007\u0010\u0092\u0002\u001A\u00020MH\u0002\u00A2\u0006\u0006\b\u0093\u0002\u0010\u0094\u0002J\u001B\u0010\u0095\u0002\u001A\u00020\b2\u0007\u0010\u0092\u0002\u001A\u00020RH\u0002\u00A2\u0006\u0006\b\u0095\u0002\u0010\u0096\u0002J\u0011\u0010\u0097\u0002\u001A\u00020\bH\u0002\u00A2\u0006\u0005\b\u0097\u0002\u0010\nJ\u0012\u0010\u0098\u0002\u001A\u00020\u001BH\u0002\u00A2\u0006\u0006\b\u0098\u0002\u0010\u0099\u0002J\u001B\u0010\u009B\u0002\u001A\u00020\b2\u0007\u0010\u009A\u0002\u001A\u00020\u0011H\u0002\u00A2\u0006\u0006\b\u009B\u0002\u0010\u009C\u0002J\u0011\u0010\u009D\u0002\u001A\u00020\bH\u0002\u00A2\u0006\u0005\b\u009D\u0002\u0010\nJ\u001D\u0010\u009F\u0002\u001A\u00020\b2\t\b\u0002\u0010\u009E\u0002\u001A\u00020pH\u0002\u00A2\u0006\u0006\b\u009F\u0002\u0010\u00A0\u0002J\u0011\u0010\u00A1\u0002\u001A\u00020\bH\u0002\u00A2\u0006\u0005\b\u00A1\u0002\u0010\nJ#\u0010\u00A4\u0002\u001A\u00020G*\u00030\u00B5\u00012\n\u0010\u00A3\u0002\u001A\u0005\u0018\u00010\u00A2\u0002H\u0002\u00A2\u0006\u0006\b\u00A4\u0002\u0010\u00A5\u0002R(\u0010\u00A6\u0002\u001A\u00020\u001B8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0017\n\u0006\b\u00A6\u0002\u0010\u00A7\u0002\u001A\u0006\b\u00A8\u0002\u0010\u0099\u0002\"\u0005\b\u00A9\u0002\u0010zR(\u0010\u00AA\u0002\u001A\u00020\u001B8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0017\n\u0006\b\u00AA\u0002\u0010\u00A7\u0002\u001A\u0006\b\u00AB\u0002\u0010\u0099\u0002\"\u0005\b\u00AC\u0002\u0010zR\u0019\u0010\u00AD\u0002\u001A\u00020\u001B8\u0002@\u0002X\u0082\u000E\u00A2\u0006\b\n\u0006\b\u00AD\u0002\u0010\u00A7\u0002R\u0019\u0010\u00AE\u0002\u001A\u00020\u001B8\u0002@\u0002X\u0082\u000E\u00A2\u0006\b\n\u0006\b\u00AE\u0002\u0010\u00A7\u0002R(\u0010>\u001A\u0004\u0018\u00010=8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0016\n\u0005\b>\u0010\u00AF\u0002\u001A\u0006\b\u00B0\u0002\u0010\u00B1\u0002\"\u0005\b\u00B2\u0002\u0010@R,\u0010\u00B4\u0002\u001A\u0005\u0018\u00010\u00B3\u00028\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0018\n\u0006\b\u00B4\u0002\u0010\u00B5\u0002\u001A\u0006\b\u00B6\u0002\u0010\u00B7\u0002\"\u0006\b\u00B8\u0002\u0010\u00B9\u0002R,\u0010\u00BB\u0002\u001A\u0005\u0018\u00010\u00BA\u00028\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0018\n\u0006\b\u00BB\u0002\u0010\u00BC\u0002\u001A\u0006\b\u00BD\u0002\u0010\u00BE\u0002\"\u0006\b\u00BF\u0002\u0010\u00C0\u0002R8\u0010\u00C3\u0002\u001A\u0005\u0018\u00010\u00C1\u00022\n\u0010\u00C2\u0002\u001A\u0005\u0018\u00010\u00C1\u00028\u0000@BX\u0080\u000E\u00A2\u0006\u0018\n\u0006\b\u00C3\u0002\u0010\u00C4\u0002\u001A\u0006\b\u00C5\u0002\u0010\u00C6\u0002\"\u0006\b\u00C7\u0002\u0010\u00C8\u0002R\u0018\u0010\u00CA\u0002\u001A\u00030\u00C9\u00028\u0002X\u0082\u0004\u00A2\u0006\b\n\u0006\b\u00CA\u0002\u0010\u00CB\u0002R\u0018\u0010\u00CD\u0002\u001A\u00030\u00CC\u00028\u0002X\u0082\u0004\u00A2\u0006\b\n\u0006\b\u00CD\u0002\u0010\u00CE\u0002R\u0018\u0010\u00D0\u0002\u001A\u00030\u00CF\u00028\u0002X\u0082\u0004\u00A2\u0006\b\n\u0006\b\u00D0\u0002\u0010\u00D1\u0002R\u001D\u0010\u00D3\u0002\u001A\u00030\u00D2\u00028\u0006\u00A2\u0006\u0010\n\u0006\b\u00D3\u0002\u0010\u00D4\u0002\u001A\u0006\b\u00D5\u0002\u0010\u00D6\u0002R\u001D\u0010\u00D8\u0002\u001A\u00030\u00D7\u00028\u0006\u00A2\u0006\u0010\n\u0006\b\u00D8\u0002\u0010\u00D9\u0002\u001A\u0006\b\u00DA\u0002\u0010\u00DB\u0002R\u001D\u0010\u00DD\u0002\u001A\u00030\u00DC\u00028\u0006\u00A2\u0006\u0010\n\u0006\b\u00DD\u0002\u0010\u00DE\u0002\u001A\u0006\b\u00DF\u0002\u0010\u00E0\u0002R\u001D\u0010\u00E2\u0002\u001A\u00030\u00E1\u00028\u0006\u00A2\u0006\u0010\n\u0006\b\u00E2\u0002\u0010\u00E3\u0002\u001A\u0006\b\u00E4\u0002\u0010\u00E5\u0002R\u001D\u0010\u00E7\u0002\u001A\u00030\u00E6\u00028\u0006\u00A2\u0006\u0010\n\u0006\b\u00E7\u0002\u0010\u00E8\u0002\u001A\u0006\b\u00E9\u0002\u0010\u00EA\u0002R\u001D\u0010\u00EC\u0002\u001A\u00030\u00EB\u00028\u0006\u00A2\u0006\u0010\n\u0006\b\u00EC\u0002\u0010\u00ED\u0002\u001A\u0006\b\u00EE\u0002\u0010\u00EF\u0002R\u001D\u0010\u00F1\u0002\u001A\u00030\u00F0\u00028\u0006\u00A2\u0006\u0010\n\u0006\b\u00F1\u0002\u0010\u00F2\u0002\u001A\u0006\b\u00F3\u0002\u0010\u00F4\u0002R\u001D\u0010\u00F6\u0002\u001A\u00030\u00F5\u00028\u0006\u00A2\u0006\u0010\n\u0006\b\u00F6\u0002\u0010\u00F7\u0002\u001A\u0006\b\u00F8\u0002\u0010\u00F9\u0002R\u001D\u0010\u00FB\u0002\u001A\u00030\u00FA\u00028\u0006\u00A2\u0006\u0010\n\u0006\b\u00FB\u0002\u0010\u00FC\u0002\u001A\u0006\b\u00FD\u0002\u0010\u00FE\u0002R \u0010\u0080\u0003\u001A\u00030\u00FF\u00028\u0000X\u0080\u0004\u00A2\u0006\u0010\n\u0006\b\u0080\u0003\u0010\u0081\u0003\u001A\u0006\b\u0082\u0003\u0010\u0083\u0003R \u0010\u0085\u0003\u001A\u00030\u0084\u00038\u0000X\u0080\u0004\u00A2\u0006\u0010\n\u0006\b\u0085\u0003\u0010\u0086\u0003\u001A\u0006\b\u0087\u0003\u0010\u0088\u0003R\u001E\u0010\u008A\u0003\u001A\t\u0012\u0005\u0012\u00030\u0089\u0003028\u0002X\u0082\u0004\u00A2\u0006\b\n\u0006\b\u008A\u0003\u0010\u008B\u0003R\u001E\u0010\u008D\u0003\u001A\t\u0012\u0005\u0012\u00030\u008C\u0003028\u0002X\u0082\u0004\u00A2\u0006\b\n\u0006\b\u008D\u0003\u0010\u008B\u0003R\u001C\u0010\u008F\u0003\u001A\u0005\u0018\u00010\u008E\u00038\u0002@\u0002X\u0082\u000E\u00A2\u0006\b\n\u0006\b\u008F\u0003\u0010\u0090\u0003R4\u0010\u0092\u0003\u001A\u00030\u0091\u00032\b\u0010\u00C2\u0002\u001A\u00030\u0091\u00038\u0006@FX\u0086\u000E\u00A2\u0006\u0018\n\u0006\b\u0092\u0003\u0010\u0093\u0003\u001A\u0006\b\u0094\u0003\u0010\u0095\u0003\"\u0006\b\u0096\u0003\u0010\u0097\u0003R/\u0010!\u001A\u00020 2\u0007\u0010\u00C2\u0002\u001A\u00020 8\u0006@@X\u0086\u000E\u00A2\u0006\u0016\n\u0005\b!\u0010\u0098\u0003\u001A\u0006\b\u0099\u0003\u0010\u009A\u0003\"\u0005\b\u009B\u0003\u0010#R1\u0010\u009C\u0003\u001A\u00020\u001D2\u0007\u0010\u00C2\u0002\u001A\u00020\u001D8\u0006@FX\u0086\u000E\u00A2\u0006\u0017\n\u0006\b\u009C\u0003\u0010\u009D\u0003\u001A\u0006\b\u009C\u0003\u0010\u00C5\u0001\"\u0005\b\u009E\u0003\u0010hR,\u0010\u00A0\u0003\u001A\u0005\u0018\u00010\u009F\u00038\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0018\n\u0006\b\u00A0\u0003\u0010\u00A1\u0003\u001A\u0006\b\u00A2\u0003\u0010\u00A3\u0003\"\u0006\b\u00A4\u0003\u0010\u00A5\u0003R\u0019\u0010\u00A6\u0003\u001A\u00020\u00118\u0002@\u0002X\u0082\u000E\u00A2\u0006\b\n\u0006\b\u00A6\u0003\u0010\u00A7\u0003R\u001A\u0010\u00A8\u0003\u001A\u00030\u009E\u00018\u0002@\u0002X\u0082\u000E\u00A2\u0006\b\n\u0006\b\u00A8\u0003\u0010\u00A9\u0003R&\u0010\u007F\u001A\u00020\u001D8\u0000@\u0000X\u0080\u000E\u00A2\u0006\u0016\n\u0005\b\u007F\u0010\u009D\u0003\u001A\u0006\b\u00AA\u0003\u0010\u00C5\u0001\"\u0005\b\u00AB\u0003\u0010hR\'\u0010u\u001A\u00020\u001D2\u0007\u0010\u00AC\u0003\u001A\u00020\u001D8\u0006@BX\u0086\u000E\u00A2\u0006\u000E\n\u0005\bu\u0010\u009D\u0003\u001A\u0005\bu\u0010\u00C5\u0001R\u001A\u0010\u00AE\u0003\u001A\u00030\u00AD\u00038\u0002@\u0002X\u0082\u000E\u00A2\u0006\b\n\u0006\b\u00AE\u0003\u0010\u00AF\u0003R*\u0010\u00B0\u0003\u001A\u00020\u001D2\u0007\u0010\u00AC\u0003\u001A\u00020\u001D8\u0000@BX\u0080\u000E\u00A2\u0006\u0010\n\u0006\b\u00B0\u0003\u0010\u009D\u0003\u001A\u0006\b\u00B1\u0003\u0010\u00C5\u0001R(\u0010\u00B2\u0003\u001A\u00020\u001D8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0017\n\u0006\b\u00B2\u0003\u0010\u009D\u0003\u001A\u0006\b\u00B2\u0003\u0010\u00C5\u0001\"\u0005\b\u00B3\u0003\u0010hR*\u0010\u00B4\u0003\u001A\u00020p2\u0007\u0010\u00AC\u0003\u001A\u00020p8\u0006@BX\u0086\u000E\u00A2\u0006\u0010\n\u0006\b\u00B4\u0003\u0010\u00B5\u0003\u001A\u0006\b\u00B6\u0003\u0010\u00B7\u0003R\u0017\u0010\u00B8\u0003\u001A\u00020\u001B8\u0002X\u0082\u0004\u00A2\u0006\b\n\u0006\b\u00B8\u0003\u0010\u00A7\u0002R\u0018\u0010\u00BA\u0003\u001A\u00030\u00B9\u00038\u0002X\u0082\u0004\u00A2\u0006\b\n\u0006\b\u00BA\u0003\u0010\u00BB\u0003R\u0018\u0010\u00BD\u0003\u001A\u00030\u00BC\u00038\u0002X\u0082\u0004\u00A2\u0006\b\n\u0006\b\u00BD\u0003\u0010\u00BE\u0003R\u0018\u0010\u00C0\u0003\u001A\u00030\u00BF\u00038\u0002X\u0082\u0004\u00A2\u0006\b\n\u0006\b\u00C0\u0003\u0010\u00C1\u0003R\u0019\u0010\r\u001A\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0007\n\u0005\b\r\u0010\u00C2\u0003R\u0019\u0010\u00C3\u0003\u001A\u00020p8\u0002@\u0002X\u0082\u000E\u00A2\u0006\b\n\u0006\b\u00C3\u0003\u0010\u00B5\u0003R\u0019\u0010\u00C4\u0003\u001A\u00020\u001D8\u0002@\u0002X\u0082\u000E\u00A2\u0006\b\n\u0006\b\u00C4\u0003\u0010\u009D\u0003R\u0019\u0010\u00C5\u0003\u001A\u00020\u001B8\u0002@\u0002X\u0082\u000E\u00A2\u0006\b\n\u0006\b\u00C5\u0003\u0010\u00A7\u0002R\u0018\u0010\u00C7\u0003\u001A\u00030\u00C6\u00038\u0002X\u0082\u0004\u00A2\u0006\b\n\u0006\b\u00C7\u0003\u0010\u00C8\u0003R\u0018\u0010\u00CA\u0003\u001A\u00030\u00C9\u00038\u0002X\u0082\u0004\u00A2\u0006\b\n\u0006\b\u00CA\u0003\u0010\u00CB\u0003R\"\u0010\u00CE\u0003\u001A\r \u00CD\u0003*\u0005\u0018\u00010\u00CC\u00030\u00CC\u00038\u0002X\u0082\u0004\u00A2\u0006\b\n\u0006\b\u00CE\u0003\u0010\u00CF\u0003R\u0018\u0010\u00D1\u0003\u001A\u00030\u00D0\u00038\u0002X\u0082\u0004\u00A2\u0006\b\n\u0006\b\u00D1\u0003\u0010\u00D2\u0003R\u0018\u0010\u00D3\u0003\u001A\u00030\u00D0\u00038\u0002X\u0082\u0004\u00A2\u0006\b\n\u0006\b\u00D3\u0003\u0010\u00D2\u0003R!\u0010\u00D9\u0003\u001A\u00030\u00D4\u00038BX\u0082\u0084\u0002\u00A2\u0006\u0010\n\u0006\b\u00D5\u0003\u0010\u00D6\u0003\u001A\u0006\b\u00D7\u0003\u0010\u00D8\u0003R*\u0010\u00BE\u0001\u001A\u00020\u001D2\u0007\u0010\u00AC\u0003\u001A\u00020\u001D8\u0006@BX\u0086\u000E\u00A2\u0006\u0010\n\u0006\b\u00BE\u0001\u0010\u009D\u0003\u001A\u0006\b\u00BE\u0001\u0010\u00C5\u0001R,\u0010\u00DB\u0003\u001A\u0005\u0018\u00010\u00DA\u00038\u0000@\u0000X\u0080\u000E\u00A2\u0006\u0018\n\u0006\b\u00DB\u0003\u0010\u00DC\u0003\u001A\u0006\b\u00DD\u0003\u0010\u00DE\u0003\"\u0006\b\u00DF\u0003\u0010\u00E0\u0003R(\u0010\u001C\u001A\u00020\u001B2\u0007\u0010\u00AC\u0003\u001A\u00020\u001B8\u0006@BX\u0086\u000E\u00A2\u0006\u000F\n\u0005\b\u001C\u0010\u00A7\u0002\u001A\u0006\b\u00E1\u0003\u0010\u0099\u0002R(\u0010\u001A\u001A\u00020\u00192\u0007\u0010\u00AC\u0003\u001A\u00020\u00198\u0006@BX\u0086\u000E\u00A2\u0006\u000F\n\u0005\b\u001A\u0010\u00E2\u0003\u001A\u0006\b\u00E3\u0003\u0010\u00E4\u0003R\u001B\u0010\u00E5\u0003\u001A\u0004\u0018\u00010\u001B8\u0002@\u0002X\u0082\u000E\u00A2\u0006\b\n\u0006\b\u00E5\u0003\u0010\u00A7\u0002R\u0019\u0010\u00E6\u0003\u001A\u00020\u001D8\u0002@\u0002X\u0082\u000E\u00A2\u0006\b\n\u0006\b\u00E6\u0003\u0010\u009D\u0003R0\u0010\u00E8\u0003\u001A\u0005\u0018\u00010\u00E7\u00032\n\u0010\u00C2\u0002\u001A\u0005\u0018\u00010\u00E7\u00038\u0002@BX\u0082\u000E\u00A2\u0006\u0010\n\u0006\b\u00E8\u0003\u0010\u00E9\u0003\"\u0006\b\u00EA\u0003\u0010\u00EB\u0003R4\u0010\u00ED\u0003\u001A\u00030\u00EC\u00032\b\u0010\u00C2\u0002\u001A\u00030\u00EC\u00038\u0006@BX\u0086\u000E\u00A2\u0006\u0018\n\u0006\b\u00ED\u0003\u0010\u00EE\u0003\u001A\u0006\b\u00EF\u0003\u0010\u00F0\u0003\"\u0006\b\u00F1\u0003\u0010\u00F2\u0003R \u0010\u00F4\u0003\u001A\u00030\u00F3\u00038\u0000X\u0080\u0004\u00A2\u0006\u0010\n\u0006\b\u00F4\u0003\u0010\u00F5\u0003\u001A\u0006\b\u00F6\u0003\u0010\u00F7\u0003R\u0018\u0010\u00F9\u0003\u001A\u00030\u00F8\u00038\u0002X\u0082\u0004\u00A2\u0006\b\n\u0006\b\u00F9\u0003\u0010\u00FA\u0003R\u0018\u0010\u00FC\u0003\u001A\u00030\u00FB\u00038\u0002X\u0082\u0004\u00A2\u0006\b\n\u0006\b\u00FC\u0003\u0010\u00FD\u0003R\u0015\u0010\u0005\u001A\u00020\u00048\u0002X\u0082\u0004\u00A2\u0006\u0007\n\u0005\b\u0005\u0010\u00FE\u0003R\u0015\u0010\u0082\u0004\u001A\u00030\u00FF\u00038F\u00A2\u0006\b\u001A\u0006\b\u0080\u0004\u0010\u0081\u0004R\u0014\u0010\u0085\u0004\u001A\u00020\u00118F\u00A2\u0006\b\u001A\u0006\b\u0083\u0004\u0010\u0084\u0004R\u0014\u0010\u0087\u0004\u001A\u00020\u00118F\u00A2\u0006\b\u001A\u0006\b\u0086\u0004\u0010\u0084\u0004R\u0015\u0010\u008A\u0004\u001A\u00030\u009E\u00018F\u00A2\u0006\b\u001A\u0006\b\u0088\u0004\u0010\u0089\u0004R\u0014\u0010\u0099\u0001\u001A\u00020p8F\u00A2\u0006\b\u001A\u0006\b\u008B\u0004\u0010\u00B7\u0003R,\u0010\u00D8\u0001\u001A\u00030\u009E\u00012\b\u0010\u00C2\u0002\u001A\u00030\u009E\u00018F@FX\u0086\u000E\u00A2\u0006\u0010\u001A\u0006\b\u008C\u0004\u0010\u0089\u0004\"\u0006\b\u008D\u0004\u0010\u008E\u0004R\u0014\u0010\u00AC\u0001\u001A\u00020p8F\u00A2\u0006\b\u001A\u0006\b\u008F\u0004\u0010\u00B7\u0003R\u0014\u0010\u00AD\u0001\u001A\u00020p8F\u00A2\u0006\b\u001A\u0006\b\u0090\u0004\u0010\u00B7\u0003R\u0014\u0010\u0091\u0004\u001A\u00020\u001D8F\u00A2\u0006\b\u001A\u0006\b\u0091\u0004\u0010\u00C5\u0001R\u0014\u0010\u0092\u0004\u001A\u00020\u001D8F\u00A2\u0006\b\u001A\u0006\b\u0092\u0004\u0010\u00C5\u0001R\u0014\u0010\u0093\u0004\u001A\u00020\u001D8F\u00A2\u0006\b\u001A\u0006\b\u0093\u0004\u0010\u00C5\u0001R\u0014\u0010\u0094\u0004\u001A\u00020\u001D8F\u00A2\u0006\b\u001A\u0006\b\u0094\u0004\u0010\u00C5\u0001R\u0014\u0010\u0095\u0004\u001A\u00020\u001D8F\u00A2\u0006\b\u001A\u0006\b\u0095\u0004\u0010\u00C5\u0001R\u0014\u0010\u0096\u0004\u001A\u00020\u001D8F\u00A2\u0006\b\u001A\u0006\b\u0096\u0004\u0010\u00C5\u0001R\u0014\u0010\u0098\u0004\u001A\u00020\u001D8F\u00A2\u0006\b\u001A\u0006\b\u0097\u0004\u0010\u00C5\u0001R\u0014\u0010\u0099\u0004\u001A\u00020\u001D8F\u00A2\u0006\b\u001A\u0006\b\u0099\u0004\u0010\u00C5\u0001R\u0014\u0010\u009A\u0004\u001A\u00020\u001D8F\u00A2\u0006\b\u001A\u0006\b\u009A\u0004\u0010\u00C5\u0001R\u0015\u0010\u009D\u0004\u001A\u00030\u00A2\u00028F\u00A2\u0006\b\u001A\u0006\b\u009B\u0004\u0010\u009C\u0004R\u0016\u0010\u009F\u0004\u001A\u0004\u0018\u00010\u001B8F\u00A2\u0006\b\u001A\u0006\b\u009E\u0004\u0010\u0099\u0002R\u0017\u0010\u00A3\u0004\u001A\u0005\u0018\u00010\u00A0\u00048F\u00A2\u0006\b\u001A\u0006\b\u00A1\u0004\u0010\u00A2\u0004R\u0019\u0010\u00A5\u0004\u001A\u0004\u0018\u00010\u001B8@X\u0080\u0004\u00A2\u0006\b\u001A\u0006\b\u00A4\u0004\u0010\u0099\u0002R\u0016\u0010\u00A7\u0004\u001A\u0004\u0018\u00010\u001B8F\u00A2\u0006\b\u001A\u0006\b\u00A6\u0004\u0010\u0099\u0002R\u001F\u0010\u00AC\u0004\u001A\n\u0012\u0005\u0012\u00030\u00A9\u00040\u00A8\u00048@X\u0080\u0004\u00A2\u0006\b\u001A\u0006\b\u00AA\u0004\u0010\u00AB\u0004R\u0017\u0010\u00AE\u0004\u001A\u00020\u001D8BX\u0082\u0004\u00A2\u0006\b\u001A\u0006\b\u00AD\u0004\u0010\u00C5\u0001R\u0017\u0010\u00AF\u0004\u001A\u00020\u001D8BX\u0082\u0004\u00A2\u0006\b\u001A\u0006\b\u00AF\u0004\u0010\u00C5\u0001R\u0019\u0010\u00B1\u0004\u001A\u0004\u0018\u00010\u001B8BX\u0082\u0004\u00A2\u0006\b\u001A\u0006\b\u00B0\u0004\u0010\u0099\u0002R\u0017\u0010\u00B2\u0004\u001A\u00020\u001D8BX\u0082\u0004\u00A2\u0006\b\u001A\u0006\b\u00B2\u0004\u0010\u00C5\u0001R\u0017\u0010\u00B3\u0004\u001A\u00020\u001D8BX\u0082\u0004\u00A2\u0006\b\u001A\u0006\b\u00B3\u0004\u0010\u00C5\u0001R\u0017\u0010\u00B4\u0004\u001A\u00020\u001D8BX\u0082\u0004\u00A2\u0006\b\u001A\u0006\b\u00B4\u0004\u0010\u00C5\u0001R\u0017\u0010\u00B5\u0004\u001A\u00020\u001D8BX\u0082\u0004\u00A2\u0006\b\u001A\u0006\b\u00B5\u0004\u0010\u00C5\u0001R\u0017\u0010\u00B6\u0004\u001A\u00020\u001D8BX\u0082\u0004\u00A2\u0006\b\u001A\u0006\b\u00B6\u0004\u0010\u00C5\u0001R\u0017\u0010\u00B7\u0004\u001A\u00020\u001D8BX\u0082\u0004\u00A2\u0006\b\u001A\u0006\b\u00B7\u0004\u0010\u00C5\u0001\u00A8\u0006\u00B8\u0004"}, d2 = {"Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;", "Lcom/kakao/tv/player/presenter/Presenter;", "Lcom/kakao/tv/player/listener/PlayerManagerListener;", "Lcom/kakao/tv/player/listener/OnTimerTaskListener;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lkotlin/L;", "showCoverViewCloseButton$kakaotv_player_release", "()V", "showCoverViewCloseButton", "Lcom/google/android/exoplayer2/ui/PlayerView;", "playerView", "bindPlayerView$kakaotv_player_release", "(Lcom/google/android/exoplayer2/ui/PlayerView;)V", "bindPlayerView", "", "width", "height", "setPlayerSize$kakaotv_player_release", "(II)V", "setPlayerSize", "setSurfaceSize$kakaotv_player_release", "setSurfaceSize", "Lcom/kakao/tv/player/models/enums/VideoType;", "videoType", "", "linkId", "", "equalVideo", "(Lcom/kakao/tv/player/models/enums/VideoType;Ljava/lang/String;)Z", "Lcom/kakao/tv/player/view/player/PlayerSettings;", "playerSettings", "init", "(Lcom/kakao/tv/player/view/player/PlayerSettings;)V", "presenter", "getMetaDataFromPresenter$kakaotv_player_release", "(Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;)V", "getMetaDataFromPresenter", "Landroidx/lifecycle/F;", "lifecycleOwner", "clearViewModelsObservers$kakaotv_player_release", "(Landroidx/lifecycle/F;)V", "clearViewModelsObservers", "Lcom/kakao/tv/player/player/metadata/IMetadata;", "metadataCallback", "setMetadataCallback", "(Lcom/kakao/tv/player/player/metadata/IMetadata;)V", "prefix", "", "urls", "sendAdTracking$kakaotv_player_release", "(Ljava/lang/String;Ljava/util/List;)V", "sendAdTracking", "url", "sendTracking$kakaotv_player_release", "(Ljava/lang/String;Ljava/lang/String;)V", "sendTracking", "loadCurrentVideoRequest$kakaotv_player_release", "loadCurrentVideoRequest", "Lcom/kakao/tv/player/models/VideoRequest;", "videoRequest", "loadVideoRequest", "(Lcom/kakao/tv/player/models/VideoRequest;)V", "onInvalidVideoRequest$kakaotv_player_release", "onInvalidVideoRequest", "loadReadyVideoData$kakaotv_player_release", "loadReadyVideoData", "loadReadyNPlayVideoData$kakaotv_player_release", "loadReadyNPlayVideoData", "Lcom/kakao/tv/player/models/VideoQuality;", "quality", "changeVideoQuality$kakaotv_player_release", "(Lcom/kakao/tv/player/models/VideoQuality;)V", "changeVideoQuality", "Lkotlin/Function1;", "Lcom/kakao/tv/player/models/metadata/LiveMetaData;", "success", "loadLiveMetaData$kakaotv_player_release", "(LU7/l;)V", "loadLiveMetaData", "Lcom/kakao/tv/player/models/metadata/ClipMetaData;", "loadClipMetaData$kakaotv_player_release", "loadClipMetaData", "Lkotlin/Function0;", "onSuccess", "", "onFail", "postAddPlusFriendChannels$kakaotv_player_release", "(LU7/a;LU7/l;)V", "postAddPlusFriendChannels", "addFriendChannelInfoUpdate$kakaotv_player_release", "addFriendChannelInfoUpdate", "action", "dataValue1", "dataValue2", "sendPCTLoggingAction$kakaotv_player_release", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "sendPCTLoggingAction", "shareToKakaoTalk$kakaotv_player_release", "shareToKakaoTalk", "savePosition", "release", "(Z)V", "showMobileDataAlertOrLoadVideo$kakaotv_player_release", "showMobileDataAlertOrLoadVideo", "loadContentsVideo$kakaotv_player_release", "loadContentsVideo", "replay", "play", "pause", "", "position", "fromUser", "seekTo", "(JZ)V", "isMute", "setMute", "(ZZ)V", "languageCode", "setSubtitleLanguage", "(Ljava/lang/String;)V", "pauseOrCoverView$kakaotv_player_release", "pauseOrCoverView", "onBackground$kakaotv_player_release", "onBackground", "playWhenReady", "onForeground$kakaotv_player_release", "onForeground", "requestAudioFocus$kakaotv_player_release", "requestAudioFocus", "abandonAudioFocus$kakaotv_player_release", "abandonAudioFocus", "onClickAdSkip$kakaotv_player_release", "onClickAdSkip", "onClickAdMoreForTracking$kakaotv_player_release", "onClickAdMoreForTracking", "onClickAdTextBannerForTracking$kakaotv_player_release", "onClickAdTextBannerForTracking", "onClickUnMuteForTracking$kakaotv_player_release", "onClickUnMuteForTracking", "onClickCoverPlayButton$kakaotv_player_release", "onClickCoverPlayButton", "onClickDataAlertOk$kakaotv_player_release", "onClickDataAlertOk", "onClickDataAlertNever$kakaotv_player_release", "onClickDataAlertNever", "onClickDataAlertDismiss$kakaotv_player_release", "onClickDataAlertDismiss", "clearAutoPlayFlag$kakaotv_player_release", "clearAutoPlayFlag", "message", "duration", "showToastMessage$kakaotv_player_release", "(Ljava/lang/String;J)V", "showToastMessage", "unappliedRotationDegrees", "", "pixelWidthHeightRatio", "onVideoSizeChanged", "(IIIF)V", "onPrepared", "onRenderedFirstFrame", "Lcom/google/android/exoplayer2/ExoPlaybackException;", "error", "extra", "onPlayerError", "(Lcom/google/android/exoplayer2/ExoPlaybackException;I)V", "onCompletion", "onStartBuffering", "onStopBuffering", "currentPosition", "bufferedPosition", "onMediaTime", "(JJJ)V", "onUpdateDebugText", "(JJ)V", "subtitleList", "onChangedSubtitleList", "(Ljava/util/List;)V", "Lcom/kakao/tv/player/player/video/VideoTrack;", "videoTrackList", "onChangedVideoTrackList", "onControllerShow$kakaotv_player_release", "onControllerShow", "onControllerHide$kakaotv_player_release", "onControllerHide", "showCoverFromView$kakaotv_player_release", "showCoverFromView", "isZoomMode", "setZoomMode$kakaotv_player_release", "setZoomMode", "onStartTimerTask", "onStopTimerTask", "enableExtensionAdBreak", "isDoubleTabSeekTimerRunning", "()Z", "isLeftTap", "handlePlayerDoubleTap", "sendSeekingLog", "loadPlayVideoData", "metaUrl", "loadMetadata", "loadActionMeta", "throwable", "onFailToLoadVideoData", "(Ljava/lang/Throwable;)V", "onChangeVideoQualityByUser", "loadAdVideoOrContentsVideo", "seekToLivePosition", "loadVideoFromDataAlert", "checkAndResolveCurrentVideoProfile", "initPlayer", "releasePlayer", "videoUrl", "speed", "loadVideo", "(Ljava/lang/String;F)V", "Lcom/kakao/tv/common/model/katz/VideoMeta;", "videoMeta", "(Lcom/kakao/tv/common/model/katz/VideoMeta;F)V", "Lcom/kakao/tv/player/network/exception/KatzException;", "katzException", "handleKatzException", "(Lcom/kakao/tv/player/network/exception/KatzException;)V", "errorCode", "checkUrl", "loadDirectUrl", "loadRecommendedVideoList", "e", "parsingErrorException", "Ljava/net/SocketTimeoutException;", "handleSocketTimeoutException", "(Ljava/net/SocketTimeoutException;)V", "Lcom/kakao/tv/player/models/ServerLog;", "log", "logActionRegacy", "(Lcom/kakao/tv/player/models/ServerLog;)V", "resetRequestData", "resetVideoData", "onCompletionInternal", "onUpdateMediaData", "showNetworkLoading", "hideNetworkLoading", "isVisibleCoverImage", "showNoneView", "showPreparingView", "showCover", "fromError", "showLiveFinishView", "Lcom/kakao/tv/player/view/models/PlayerViewState$Finish;", "finishData", "showFinishView", "(Lcom/kakao/tv/player/view/models/PlayerViewState$Finish;)V", "showVideoView", "showDefaultError", "showNetworkError", "Lcom/kakao/tv/player/view/models/AlertType;", "type", "showAlertError", "(Lcom/kakao/tv/player/view/models/AlertType;Ljava/lang/String;)V", "buttonType", "errorMessage", "linkLabel", "link", "showError", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "code", "showAdultInfo", "Lcom/kakao/tv/common/model/KatzError;", "showPurchase", "(Lcom/kakao/tv/common/model/KatzError;)V", "showMobileDataAlert", "metaData", "notifyLiveMetaData", "(Lcom/kakao/tv/player/models/metadata/LiveMetaData;)V", "notifyClipMetaData", "(Lcom/kakao/tv/player/models/metadata/ClipMetaData;)V", "updateDebugText", "createDebugText", "()Ljava/lang/String;", "focusChange", "doDefaultOnAudioFocusChanged", "(I)V", "updateRecommendedListVisibleState", "forcePosition", "checkContentsStartPosition", "(J)V", "updateOutputList", "Lcom/kakao/tv/common/model/VideoProfile;", "playingVideoProfile", "toVideoQuality", "(Lcom/kakao/tv/player/player/video/VideoTrack;Lcom/kakao/tv/common/model/VideoProfile;)Lcom/kakao/tv/player/models/VideoQuality;", "section", "Ljava/lang/String;", "getSection", "setSection", "section2", "getSection2", "setSection2", "readySection", "readySection2", "Lcom/kakao/tv/player/models/VideoRequest;", "getVideoRequest", "()Lcom/kakao/tv/player/models/VideoRequest;", "setVideoRequest", "Lcom/kakao/tv/player/listener/SimplePlayerListener;", "playerListener", "Lcom/kakao/tv/player/listener/SimplePlayerListener;", "getPlayerListener", "()Lcom/kakao/tv/player/listener/SimplePlayerListener;", "setPlayerListener", "(Lcom/kakao/tv/player/listener/SimplePlayerListener;)V", "Lcom/kakao/tv/player/listener/LogListener;", "logListener", "Lcom/kakao/tv/player/listener/LogListener;", "getLogListener", "()Lcom/kakao/tv/player/listener/LogListener;", "setLogListener", "(Lcom/kakao/tv/player/listener/LogListener;)V", "Lcom/kakao/tv/ad/model/ADBanner;", "value", "adBanner", "Lcom/kakao/tv/ad/model/ADBanner;", "getAdBanner$kakaotv_player_release", "()Lcom/kakao/tv/ad/model/ADBanner;", "setAdBanner", "(Lcom/kakao/tv/ad/model/ADBanner;)V", "Lcom/kakao/tv/player/common/delegate/PctTrackingDelegate;", "pctTrackingDelegate", "Lcom/kakao/tv/player/common/delegate/PctTrackingDelegate;", "Lcom/kakao/tv/player/common/delegate/PvtTrackingDelegate;", "pvtTrackingDelegate", "Lcom/kakao/tv/player/common/delegate/PvtTrackingDelegate;", "Lcom/kakao/tv/player/common/delegate/QoeTrackingDelegate;", "qoeTrackingDelegate", "Lcom/kakao/tv/player/common/delegate/QoeTrackingDelegate;", "Lcom/kakao/tv/player/view/viewmodels/KTVPlayerViewModel;", "playerViewModel", "Lcom/kakao/tv/player/view/viewmodels/KTVPlayerViewModel;", "getPlayerViewModel", "()Lcom/kakao/tv/player/view/viewmodels/KTVPlayerViewModel;", "Lcom/kakao/tv/player/view/viewmodels/KTVDebugViewModel;", "debugViewModel", "Lcom/kakao/tv/player/view/viewmodels/KTVDebugViewModel;", "getDebugViewModel", "()Lcom/kakao/tv/player/view/viewmodels/KTVDebugViewModel;", "Lcom/kakao/tv/player/view/viewmodels/KTVCoverViewModel;", "coverViewModel", "Lcom/kakao/tv/player/view/viewmodels/KTVCoverViewModel;", "getCoverViewModel", "()Lcom/kakao/tv/player/view/viewmodels/KTVCoverViewModel;", "Lcom/kakao/tv/player/view/viewmodels/KTVControllerViewModel;", "controllerViewModel", "Lcom/kakao/tv/player/view/viewmodels/KTVControllerViewModel;", "getControllerViewModel", "()Lcom/kakao/tv/player/view/viewmodels/KTVControllerViewModel;", "Lcom/kakao/tv/player/view/viewmodels/KTVFinishedViewModel;", "finishedViewModel", "Lcom/kakao/tv/player/view/viewmodels/KTVFinishedViewModel;", "getFinishedViewModel", "()Lcom/kakao/tv/player/view/viewmodels/KTVFinishedViewModel;", "Lcom/kakao/tv/player/view/viewmodels/KTVCommonViewModel;", "commonViewModel", "Lcom/kakao/tv/player/view/viewmodels/KTVCommonViewModel;", "getCommonViewModel", "()Lcom/kakao/tv/player/view/viewmodels/KTVCommonViewModel;", "Lcom/kakao/tv/player/view/viewmodels/KTVAdViewModel;", "adViewModel", "Lcom/kakao/tv/player/view/viewmodels/KTVAdViewModel;", "getAdViewModel", "()Lcom/kakao/tv/player/view/viewmodels/KTVAdViewModel;", "Lcom/kakao/tv/player/view/viewmodels/KTVToastViewModel;", "toastViewModel", "Lcom/kakao/tv/player/view/viewmodels/KTVToastViewModel;", "getToastViewModel", "()Lcom/kakao/tv/player/view/viewmodels/KTVToastViewModel;", "Lcom/kakao/tv/player/view/viewmodels/KTVTabSeekingViewModel;", "tabSeekingViewModel", "Lcom/kakao/tv/player/view/viewmodels/KTVTabSeekingViewModel;", "getTabSeekingViewModel", "()Lcom/kakao/tv/player/view/viewmodels/KTVTabSeekingViewModel;", "Lcom/kakao/tv/player/view/viewmodels/KTVActionViewModel;", "actionViewModel", "Lcom/kakao/tv/player/view/viewmodels/KTVActionViewModel;", "getActionViewModel$kakaotv_player_release", "()Lcom/kakao/tv/player/view/viewmodels/KTVActionViewModel;", "Lcom/kakao/tv/player/view/viewmodels/KTVVideoRatingViewModel;", "ratingViewModel", "Lcom/kakao/tv/player/view/viewmodels/KTVVideoRatingViewModel;", "getRatingViewModel$kakaotv_player_release", "()Lcom/kakao/tv/player/view/viewmodels/KTVVideoRatingViewModel;", "Lcom/kakao/tv/player/view/viewmodels/KTVViewModel;", "viewModels", "Ljava/util/List;", "Lcom/kakao/tv/player/view/controller/ControllerObserver;", "controllerObservers", "Lcom/kakao/tv/player/utils/timer/DynamicTimerTask;", "dynamicTimerTask", "Lcom/kakao/tv/player/utils/timer/DynamicTimerTask;", "Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;", "screenMode", "Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;", "getScreenMode", "()Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;", "setScreenMode", "(Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;)V", "Lcom/kakao/tv/player/view/player/PlayerSettings;", "getPlayerSettings", "()Lcom/kakao/tv/player/view/player/PlayerSettings;", "setPlayerSettings$kakaotv_player_release", "isDebugMode", "Z", "setDebugMode", "Lcom/kakao/tv/player/view/KakaoTVAudioFocusChangeDelegate;", "audioFocusChangeDelegate", "Lcom/kakao/tv/player/view/KakaoTVAudioFocusChangeDelegate;", "getAudioFocusChangeDelegate", "()Lcom/kakao/tv/player/view/KakaoTVAudioFocusChangeDelegate;", "setAudioFocusChangeDelegate", "(Lcom/kakao/tv/player/view/KakaoTVAudioFocusChangeDelegate;)V", "mobileDataAlertCount", "I", "lastContentSpeed", "F", "getPlayWhenReady$kakaotv_player_release", "setPlayWhenReady$kakaotv_player_release", "<set-?>", "Lcom/kakao/tv/player/view/models/PlayerViewState;", "playerViewState", "Lcom/kakao/tv/player/view/models/PlayerViewState;", "isAdPlaying", "isAdPlaying$kakaotv_player_release", "isIntroPlaying", "setIntroPlaying", "runningTimeMilliseconds", "J", "getRunningTimeMilliseconds", "()J", "appId", "Lcom/kakao/tv/player/access/provider/NewKlimtProvider;", "newKlimtProvider", "Lcom/kakao/tv/player/access/provider/NewKlimtProvider;", "Lcom/kakao/tv/player/access/provider/KatzProvider;", "katzProvider", "Lcom/kakao/tv/player/access/provider/KatzProvider;", "Lcom/kakao/tv/player/player/BasePlayerManager;", "playerManager", "Lcom/kakao/tv/player/player/BasePlayerManager;", "Lcom/google/android/exoplayer2/ui/PlayerView;", "contentsStartPosition", "isBackgroundState", "preferSubtitleLanguageCode", "Landroid/media/AudioManager;", "audioManager", "Landroid/media/AudioManager;", "Landroid/media/AudioManager$OnAudioFocusChangeListener;", "onAudioFocusChangeListener", "Landroid/media/AudioManager$OnAudioFocusChangeListener;", "Lr1/g;", "kotlin.jvm.PlatformType", "audioFocusRequest", "Lr1/g;", "Lcom/kakao/tv/player/common/Size;", "playerViewSize", "Lcom/kakao/tv/player/common/Size;", "surfaceSize", "Lcom/kakao/tv/ad/KTVAdManager;", "adManager$delegate", "Lkotlin/l;", "getAdManager", "()Lcom/kakao/tv/ad/KTVAdManager;", "adManager", "Lcom/kakao/tv/player/view/KTVPlayerPresenterEventListener;", "eventListener", "Lcom/kakao/tv/player/view/KTVPlayerPresenterEventListener;", "getEventListener$kakaotv_player_release", "()Lcom/kakao/tv/player/view/KTVPlayerPresenterEventListener;", "setEventListener$kakaotv_player_release", "(Lcom/kakao/tv/player/view/KTVPlayerPresenterEventListener;)V", "getLinkId", "Lcom/kakao/tv/player/models/enums/VideoType;", "getVideoType", "()Lcom/kakao/tv/player/models/enums/VideoType;", "tid", "requestedPlay", "Lcom/kakao/tv/player/view/data/KTVMediaRawData;", "mediaRawData", "Lcom/kakao/tv/player/view/data/KTVMediaRawData;", "setMediaRawData", "(Lcom/kakao/tv/player/view/data/KTVMediaRawData;)V", "Lcom/kakao/tv/player/view/data/KTVMediaData;", "mediaData", "Lcom/kakao/tv/player/view/data/KTVMediaData;", "getMediaData", "()Lcom/kakao/tv/player/view/data/KTVMediaData;", "setMediaData", "(Lcom/kakao/tv/player/view/data/KTVMediaData;)V", "Lcom/kakao/tv/player/cookie/CdnCookieManager;", "cdnCookieManager", "Lcom/kakao/tv/player/cookie/CdnCookieManager;", "getCdnCookieManager$kakaotv_player_release", "()Lcom/kakao/tv/player/cookie/CdnCookieManager;", "Lcom/kakao/tv/player/access/provider/TrackingProvider;", "trackingProvider", "Lcom/kakao/tv/player/access/provider/TrackingProvider;", "com/kakao/tv/player/view/KakaoTVPlayerPresenter$adEventListener$1", "adEventListener", "Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter$adEventListener$1;", "Landroid/content/Context;", "Lcom/kakao/tv/common/model/KakaoTVEnums$VideoOrientationType;", "getVideoOrientationType", "()Lcom/kakao/tv/common/model/KakaoTVEnums$VideoOrientationType;", "videoOrientationType", "getVideoWidth", "()I", "videoWidth", "getVideoHeight", "videoHeight", "getVideoRatio", "()F", "videoRatio", "getDuration", "getSpeed", "setSpeed", "(F)V", "getCurrentPosition", "getBufferedPosition", "isPlaying", "isLoading", "isPaused", "isVideoView", "isErrorView", "isFinishedView", "getHasPurchaseData", "hasPurchaseData", "isVodVideo", "isLiveVideo", "getCurrentVideoProfile", "()Lcom/kakao/tv/common/model/VideoProfile;", "currentVideoProfile", "getWebLinkUrl", "webLinkUrl", "Lcom/kakao/tv/player/models/KTVKakaoLinkData;", "getKakaoLinkData", "()Lcom/kakao/tv/player/models/KTVKakaoLinkData;", "kakaoLinkData", "getPurchaseUrl$kakaotv_player_release", "purchaseUrl", "getGuideMessage", "guideMessage", "Landroidx/lifecycle/S;", "Lcom/kakao/tv/ad/model/KTVAdControllerViewData;", "getAdControllerViewData$kakaotv_player_release", "()Landroidx/lifecycle/S;", "adControllerViewData", "getNeedCheck3G4G", "needCheck3G4G", "isCoverView", "getAuthToken", "authToken", "isVisibleCloseButtonWithCover", "isVisibleMuteButton", "isVisiblePlayPauseButton", "isVisibleDimView", "isVisibleFullscreenButton", "isVisibleCloseButtonWithControl", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KakaoTVPlayerPresenter implements OnTimerTaskListener, PlayerManagerListener, Presenter {
    private final KTVActionViewModel actionViewModel;
    private ADBanner adBanner;
    private final com.kakao.tv.player.view.KakaoTVPlayerPresenter.adEventListener.1 adEventListener;
    private final l adManager$delegate;
    private final KTVAdViewModel adViewModel;
    private final String appId;
    private KakaoTVAudioFocusChangeDelegate audioFocusChangeDelegate;
    private final g audioFocusRequest;
    private final AudioManager audioManager;
    private final CdnCookieManager cdnCookieManager;
    private final KTVCommonViewModel commonViewModel;
    private long contentsStartPosition;
    private final Context context;
    private final List controllerObservers;
    private final KTVControllerViewModel controllerViewModel;
    private final KTVCoverViewModel coverViewModel;
    private final KTVDebugViewModel debugViewModel;
    private DynamicTimerTask dynamicTimerTask;
    private KTVPlayerPresenterEventListener eventListener;
    private final KTVFinishedViewModel finishedViewModel;
    private boolean isAdPlaying;
    private boolean isBackgroundState;
    private boolean isDebugMode;
    private boolean isIntroPlaying;
    private boolean isMute;
    private boolean isZoomMode;
    private final KatzProvider katzProvider;
    private float lastContentSpeed;
    private String linkId;
    private LogListener logListener;
    private KTVMediaData mediaData;
    private KTVMediaRawData mediaRawData;
    private int mobileDataAlertCount;
    private final NewKlimtProvider newKlimtProvider;
    private final AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener;
    private final PctTrackingDelegate pctTrackingDelegate;
    private boolean playWhenReady;
    private SimplePlayerListener playerListener;
    private final BasePlayerManager playerManager;
    private PlayerSettings playerSettings;
    private PlayerView playerView;
    private final KTVPlayerViewModel playerViewModel;
    private final Size playerViewSize;
    private PlayerViewState playerViewState;
    private String preferSubtitleLanguageCode;
    private final PvtTrackingDelegate pvtTrackingDelegate;
    private final QoeTrackingDelegate qoeTrackingDelegate;
    private final KTVVideoRatingViewModel ratingViewModel;
    private String readySection;
    private String readySection2;
    private boolean requestedPlay;
    private long runningTimeMilliseconds;
    private ScreenMode screenMode;
    private String section;
    private String section2;
    private final Size surfaceSize;
    private final KTVTabSeekingViewModel tabSeekingViewModel;
    private String tid;
    private final KTVToastViewModel toastViewModel;
    private final TrackingProvider trackingProvider;
    private VideoRequest videoRequest;
    private VideoType videoType;
    private final List viewModels;

    public KakaoTVPlayerPresenter(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super();
        this.context = context0;
        KakaoTVSDK.INSTANCE.checkInitOrThrow$kakaotv_player_release();
        this.section = "";
        this.section2 = "";
        this.readySection = "";
        this.readySection2 = "";
        this.pctTrackingDelegate = new PctTrackingDelegate();
        this.pvtTrackingDelegate = new PvtTrackingDelegate();
        QoeTrackingDelegate qoeTrackingDelegate0 = new QoeTrackingDelegate();
        this.qoeTrackingDelegate = qoeTrackingDelegate0;
        KTVPlayerViewModel kTVPlayerViewModel0 = new KTVPlayerViewModel();
        this.playerViewModel = kTVPlayerViewModel0;
        KTVDebugViewModel kTVDebugViewModel0 = new KTVDebugViewModel();
        this.debugViewModel = kTVDebugViewModel0;
        KTVCoverViewModel kTVCoverViewModel0 = new KTVCoverViewModel();
        this.coverViewModel = kTVCoverViewModel0;
        KTVControllerViewModel kTVControllerViewModel0 = new KTVControllerViewModel();
        this.controllerViewModel = kTVControllerViewModel0;
        KTVFinishedViewModel kTVFinishedViewModel0 = new KTVFinishedViewModel();
        this.finishedViewModel = kTVFinishedViewModel0;
        KTVCommonViewModel kTVCommonViewModel0 = new KTVCommonViewModel();
        this.commonViewModel = kTVCommonViewModel0;
        KTVAdViewModel kTVAdViewModel0 = new KTVAdViewModel();
        this.adViewModel = kTVAdViewModel0;
        KTVToastViewModel kTVToastViewModel0 = new KTVToastViewModel();
        this.toastViewModel = kTVToastViewModel0;
        KTVTabSeekingViewModel kTVTabSeekingViewModel0 = new KTVTabSeekingViewModel(this);
        this.tabSeekingViewModel = kTVTabSeekingViewModel0;
        KTVActionViewModel kTVActionViewModel0 = new KTVActionViewModel();
        this.actionViewModel = kTVActionViewModel0;
        KTVVideoRatingViewModel kTVVideoRatingViewModel0 = new KTVVideoRatingViewModel();
        this.ratingViewModel = kTVVideoRatingViewModel0;
        this.viewModels = h0.listOf(new KTVViewModel[]{kTVPlayerViewModel0, kTVDebugViewModel0, kTVCoverViewModel0, kTVControllerViewModel0, kTVFinishedViewModel0, kTVCommonViewModel0, kTVAdViewModel0, kTVToastViewModel0, kTVTabSeekingViewModel0, kTVActionViewModel0, kTVVideoRatingViewModel0});
        this.controllerObservers = h0.listOf(new ControllerObserver[]{kTVAdViewModel0, kTVActionViewModel0, kTVVideoRatingViewModel0});
        this.screenMode = ScreenMode.NORMAL;
        Companion playerSettings$Companion0 = PlayerSettings.Companion;
        this.playerSettings = playerSettings$Companion0.getDefaultPlayerSettings();
        this.lastContentSpeed = 1.0f;
        this.playerViewState = None.INSTANCE;
        this.appId = KakaoTVSDK.getConfig().getService();
        this.newKlimtProvider = new NewKlimtProvider();
        this.katzProvider = new KatzProvider();
        this.preferSubtitleLanguageCode = Preference.INSTANCE.getPreferSubtitleLanguage();
        Object object0 = context0.getSystemService("audio");
        if(object0 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.media.AudioManager");
        }
        this.audioManager = (AudioManager)object0;
        com.kakao.tv.player.view.KakaoTVPlayerPresenter.onAudioFocusChangeListener.1 kakaoTVPlayerPresenter$onAudioFocusChangeListener$10 = new AudioManager.OnAudioFocusChangeListener() {
            {
                KakaoTVPlayerPresenter.this = kakaoTVPlayerPresenter0;
                super();
            }

            @Override  // android.media.AudioManager$OnAudioFocusChangeListener
            public final void onAudioFocusChange(int v) {
                KakaoTVAudioFocusChangeDelegate kakaoTVAudioFocusChangeDelegate0 = KakaoTVPlayerPresenter.this.getAudioFocusChangeDelegate();
                if(kakaoTVAudioFocusChangeDelegate0 != null) {
                    kakaoTVAudioFocusChangeDelegate0.onAudioFocusChange(v);
                    return;
                }
                KakaoTVPlayerPresenter.access$doDefaultOnAudioFocusChanged(KakaoTVPlayerPresenter.this, v);
            }
        };
        this.onAudioFocusChangeListener = kakaoTVPlayerPresenter$onAudioFocusChangeListener$10;
        this.audioFocusRequest = new f(1).setOnAudioFocusChangeListener(kakaoTVPlayerPresenter$onAudioFocusChangeListener$10).setAudioAttributes(new a().setUsage(1).setContentType(3).build()).build();
        this.playerViewSize = new Size(0, 0, 3, null);
        this.surfaceSize = new Size(0, 0, 3, null);
        this.adManager$delegate = n.lazy(new U7.a() {
            {
                KakaoTVPlayerPresenter.this = kakaoTVPlayerPresenter0;
                super(0);
            }

            public final KTVAdManager invoke() {
                Context context0 = KakaoTVSDK.getApplicationContext();
                KTVAdHttpClient kTVAdHttpClient0 = new KTVAdHttpClient();
                com.kakao.tv.player.view.KakaoTVPlayerPresenter.adEventListener.1 kakaoTVPlayerPresenter$adEventListener$10 = KakaoTVPlayerPresenter.access$getAdEventListener$p(KakaoTVPlayerPresenter.this);
                return KTVAdManagerHelper.INSTANCE.createDefaultAdManager(context0, kTVAdHttpClient0, kakaoTVPlayerPresenter$adEventListener$10);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.linkId = "";
        this.videoType = VideoType.INVALID;
        this.mediaData = com.kakao.tv.player.view.data.KTVMediaData.None.INSTANCE;
        this.cdnCookieManager = new CdnCookieManager();
        TrackingProvider trackingProvider0 = new TrackingProvider();
        this.trackingProvider = trackingProvider0;
        ExoPlayerManager exoPlayerManager0 = new ExoPlayerManager(context0);
        exoPlayerManager0.setListener(this);
        exoPlayerManager0.setOnTimerTaskListener$kakaotv_player_release(this);
        exoPlayerManager0.setAnalyticsListener(qoeTrackingDelegate0);
        this.playerManager = exoPlayerManager0;
        kTVCommonViewModel0.getScreenMode().setValue$kakaotv_player_release(this.screenMode);
        this.setPlayerSettings$kakaotv_player_release(playerSettings$Companion0.getDefaultPlayerSettings());
        kTVAdViewModel0.setTrackingProvider$kakaotv_player_release(trackingProvider0);
        this.adEventListener = new KTVAdEventListener() {
            {
                KakaoTVPlayerPresenter.this = kakaoTVPlayerPresenter0;
                super();
            }

            private final KakaoTVPlayerPresenter getPresenter() {
                return KakaoTVPlayerPresenter.this;
            }

            @Override  // com.kakao.tv.ad.KTVAdEventListener
            public boolean isAdPlaying() {
                return this.getPresenter().isAdPlaying$kakaotv_player_release();
            }

            @Override  // com.kakao.tv.ad.KTVAdEventListener
            public void onChangedSMRAdBanner(ADBanner aDBanner0) {
                KakaoTVPlayerPresenter.access$setAdBanner$p(this.getPresenter(), aDBanner0);
            }

            @Override  // com.kakao.tv.ad.KTVAdEventListener
            public void onFinishAllAdVideo() {
                KakaoTVPlayerPresenter kakaoTVPlayerPresenter0 = this.getPresenter();
                KakaoTVPlayerPresenter.access$setAdPlaying$p(kakaoTVPlayerPresenter0, false);
                KakaoTVPlayerPresenter.access$getQoeTrackingDelegate$p(kakaoTVPlayerPresenter0).onEndAdVideo();
                KakaoTVPlayerPresenter.access$onCompletionInternal(kakaoTVPlayerPresenter0);
            }

            @Override  // com.kakao.tv.ad.KTVAdEventListener
            public boolean onInterceptException(KTVAdException kTVAdException0) {
                A.checkNotNullParameter(kTVAdException0, "exception");
                PlayerLog.e(kTVAdException0);
                KakaoTVPlayerPresenter kakaoTVPlayerPresenter0 = this.getPresenter();
                if(!NetworkUtils.Companion.isError(KakaoTVPlayerPresenter.access$getContext$p(kakaoTVPlayerPresenter0)) && kTVAdException0 instanceof KTVAdNetworkException) {
                    KTVMediaRawData kTVMediaRawData0 = KakaoTVPlayerPresenter.access$getMediaRawData$p(kakaoTVPlayerPresenter0);
                    if(kTVMediaRawData0 == null || !kTVMediaRawData0.getSkipOnErrorOfAdApi()) {
                        String s = KakaoTVPlayerPresenter.access$getContext$p(kakaoTVPlayerPresenter0).getString(string.kakaotv_error_ad_api);
                        A.checkNotNullExpressionValue(s, "context.getString(R.string.kakaotv_error_ad_api)");
                        KakaoTVPlayerPresenter.showError$default(kakaoTVPlayerPresenter0, 1, s, null, null, 12, null);
                        return true;
                    }
                }
                return false;
            }

            @Override  // com.kakao.tv.ad.KTVAdEventListener
            public void onMidRollTimeoffsets(List list0) {
                A.checkNotNullParameter(list0, "timeoffsets");
                KakaoTVPlayerPresenter kakaoTVPlayerPresenter0 = this.getPresenter();
                ArrayList arrayList0 = new ArrayList();
                for(Object object0: list0) {
                    arrayList0.add(new Highlight(AndroidUtils.getColorCompat(KakaoTVPlayerPresenter.access$getContext$p(kakaoTVPlayerPresenter0), color.ktv_seek_bar_mid_roll), ((int)KotlinUtilsKt.toMillis(((String)object0))), AndroidUtils.getDimenToPixel(KakaoTVPlayerPresenter.access$getContext$p(kakaoTVPlayerPresenter0), dimen.ktv_seek_bar_mid_roll_width)));
                }
                kakaoTVPlayerPresenter0.getControllerViewModel().getHighlightList().setValue$kakaotv_player_release(arrayList0);
            }

            @Override  // com.kakao.tv.ad.KTVAdEventListener
            public void onStartAdVideo(String s) {
                A.checkNotNullParameter(s, "url");
                KakaoTVPlayerPresenter kakaoTVPlayerPresenter0 = this.getPresenter();
                KakaoTVPlayerPresenter.access$setAdPlaying$p(kakaoTVPlayerPresenter0, true);
                KakaoTVPlayerPresenter.access$getQoeTrackingDelegate$p(kakaoTVPlayerPresenter0).onStartAdVideo();
                KakaoTVPlayerPresenter.loadVideo$default(kakaoTVPlayerPresenter0, s, 0.0f, 2, null);
            }

            @Override  // com.kakao.tv.ad.KTVAdEventListener
            public void onStartContentsVideo(long v) {
                KakaoTVPlayerPresenter kakaoTVPlayerPresenter0 = this.getPresenter();
                KakaoTVPlayerPresenter.showNoneView$default(kakaoTVPlayerPresenter0, false, 1, null);
                KakaoTVPlayerPresenter.access$checkContentsStartPosition(kakaoTVPlayerPresenter0, v);
                KakaoTVPlayerPresenter.access$setAdPlaying$p(kakaoTVPlayerPresenter0, false);
                KakaoTVPlayerPresenter.access$getQoeTrackingDelegate$p(kakaoTVPlayerPresenter0).onEndAdVideo();
                kakaoTVPlayerPresenter0.loadContentsVideo$kakaotv_player_release();
            }
        };
    }

    public final void abandonAudioFocus$kakaotv_player_release() {
        h.abandonAudioFocusRequest(this.audioManager, this.audioFocusRequest);
    }

    public static final void access$checkContentsStartPosition(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0, long v) {
        kakaoTVPlayerPresenter0.checkContentsStartPosition(v);
    }

    public static final void access$doDefaultOnAudioFocusChanged(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0, int v) {
        kakaoTVPlayerPresenter0.doDefaultOnAudioFocusChanged(v);
    }

    public static final ADBanner access$getAdBanner$p(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0) {
        return kakaoTVPlayerPresenter0.adBanner;
    }

    public static final com.kakao.tv.player.view.KakaoTVPlayerPresenter.adEventListener.1 access$getAdEventListener$p(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0) {
        return kakaoTVPlayerPresenter0.adEventListener;
    }

    public static final Context access$getContext$p(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0) {
        return kakaoTVPlayerPresenter0.context;
    }

    public static final String access$getLinkId$p(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0) {
        return kakaoTVPlayerPresenter0.linkId;
    }

    public static final KTVMediaData access$getMediaData$p(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0) {
        return kakaoTVPlayerPresenter0.mediaData;
    }

    public static final boolean access$getRequestedPlay$p(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0) {
        return kakaoTVPlayerPresenter0.requestedPlay;
    }

    public static final String access$getTid$p(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0) {
        return kakaoTVPlayerPresenter0.tid;
    }

    public static final boolean access$isAdPlaying$p(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0) {
        return kakaoTVPlayerPresenter0.isAdPlaying;
    }

    public static final void access$onCompletionInternal(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0) {
        kakaoTVPlayerPresenter0.onCompletionInternal();
    }

    public static final void access$setAdBanner$p(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0, ADBanner aDBanner0) {
        kakaoTVPlayerPresenter0.setAdBanner(aDBanner0);
    }

    public static final void access$setAdPlaying$p(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0, boolean z) {
        kakaoTVPlayerPresenter0.isAdPlaying = z;
    }

    public static final void access$setDynamicTimerTask$p(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0, DynamicTimerTask dynamicTimerTask0) {
        kakaoTVPlayerPresenter0.dynamicTimerTask = dynamicTimerTask0;
    }

    public final void addFriendChannelInfoUpdate$kakaotv_player_release() {
        KTVMediaData kTVMediaData0 = this.mediaData;
        KTVChannelData kTVChannelData0 = kTVMediaData0.getChannelData();
        if(kTVChannelData0 != null) {
            kTVChannelData0.setPlusFriend(true);
        }
        this.setMediaData(kTVMediaData0);
    }

    public final void bindPlayerView$kakaotv_player_release(PlayerView playerView0) {
        f0 f00 = this.playerManager.getPlayer();
        if(f00 == null) {
            f00 = null;
        }
        if(f00 != null) {
            PlayerView.switchTargetView(f00, this.playerView, playerView0);
        }
        this.playerView = playerView0;
    }

    public final void changeVideoQuality$kakaotv_player_release(VideoQuality videoQuality0) {
        A.checkNotNullParameter(videoQuality0, "quality");
        if(this.playerManager.getVideoTrackList().size() > 1) {
            this.setMediaRawData((this.mediaRawData == null ? null : KTVMediaRawData.copy$default(this.mediaRawData, null, null, videoQuality0.getVideoProfile(), 0L, null, null, false, false, null, null, null, null, 0xFFB, null)));
            this.onChangeVideoQualityByUser(videoQuality0);
            this.playerManager.setTargetVideoProfile(videoQuality0.getVideoProfile());
            return;
        }
        String s = this.tid;
        if(s != null) {
            this.showNetworkLoading();
            String s1 = this.linkId;
            String s2 = this.section;
            String s3 = this.getAuthToken();
            com.kakao.tv.player.view.KakaoTVPlayerPresenter.changeVideoQuality.1 kakaoTVPlayerPresenter$changeVideoQuality$10 = new U7.l(videoQuality0) {
                final VideoQuality $quality;

                {
                    KakaoTVPlayerPresenter.this = kakaoTVPlayerPresenter0;
                    this.$quality = videoQuality0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((KatzVideoLocation)object0));
                    return L.INSTANCE;
                }

                public final void invoke(KatzVideoLocation katzVideoLocation0) {
                    A.checkNotNullParameter(katzVideoLocation0, "result");
                    KakaoTVPlayerPresenter.this.hideNetworkLoading();
                    long v = KakaoTVPlayerPresenter.this.getCurrentPosition();
                    KTVMediaRawData kTVMediaRawData0 = KakaoTVPlayerPresenter.this.mediaRawData;
                    KTVMediaRawData kTVMediaRawData1 = kTVMediaRawData0 == null ? null : MediaDataExtensionsKt.updateMediaRawData(kTVMediaRawData0, katzVideoLocation0.getVideoLocation());
                    KakaoTVPlayerPresenter.this.setMediaRawData(kTVMediaRawData1);
                    KakaoTVPlayerPresenter.this.onChangeVideoQualityByUser(this.$quality);
                    KakaoTVPlayerPresenter.this.loadContentsVideo$kakaotv_player_release();
                    KakaoTVPlayerPresenter.seekTo$default(KakaoTVPlayerPresenter.this, v, false, 2, null);
                }
            };
            com.kakao.tv.player.view.KakaoTVPlayerPresenter.changeVideoQuality.2 kakaoTVPlayerPresenter$changeVideoQuality$20 = new U7.l() {
                {
                    KakaoTVPlayerPresenter.this = kakaoTVPlayerPresenter0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Throwable)object0));
                    return L.INSTANCE;
                }

                public final void invoke(Throwable throwable0) {
                    A.checkNotNullParameter(throwable0, "it");
                    PlayerLog.e(throwable0);
                    KakaoTVPlayerPresenter.this.hideNetworkLoading();
                    KakaoTVPlayerPresenter.this.parsingErrorException(throwable0);
                }
            };
            this.katzProvider.requestClipVideoLocation(s1, videoQuality0.getVideoProfile(), this.appId, s2, s, s3, kakaoTVPlayerPresenter$changeVideoQuality$10, kakaoTVPlayerPresenter$changeVideoQuality$20);
        }
    }

    private final void checkAndResolveCurrentVideoProfile(List list0) {
        if(list0.size() > 1 && this.getCurrentVideoProfile() != VideoProfile.AUTO) {
            if(!(list0 instanceof Collection) || !list0.isEmpty()) {
                for(Object object0: list0) {
                    if(((VideoTrack)object0).getVideoProfile() == this.getCurrentVideoProfile()) {
                        return;
                    }
                    if(false) {
                        break;
                    }
                }
            }
            this.setMediaRawData((this.mediaRawData == null ? null : KTVMediaRawData.copy$default(this.mediaRawData, null, null, VideoProfile.AUTO, 0L, null, null, false, false, null, null, null, null, 0xFFB, null)));
        }
    }

    private final void checkContentsStartPosition(long v) {
        int v1 = this.videoRequest == null ? -1 : this.videoRequest.getStartPositionSec();
        long v2 = this.mediaRawData == null ? 0L : this.mediaRawData.getResumeOffset();
        if(Long.compare(v, 0L) > 0) {
            PlayerLog.d(("contentsStartPosition = forcePosition(" + v + ')'), new Object[0]);
        }
        else if(v1 >= 0) {
            PlayerLog.d(("contentsStartPosition = startPositionSec(" + v1 + ')'), new Object[0]);
            v = ((long)v1) * 1000L;
        }
        else if(v2 > 0L) {
            PlayerLog.d(("contentsStartPosition = resumeOffset(" + v2 + ')'), new Object[0]);
            String s = KakaoTVSDK.getApplicationContext().getString(string.kakaotv_toast_continuous_playback);
            A.checkNotNullExpressionValue(s, "KakaoTVSDK.applicationCo…oast_continuous_playback)");
            this.showToastMessage$kakaotv_player_release(s, 3000L);
            v = v2;
        }
        else {
            v = 0L;
        }
        this.contentsStartPosition = v;
    }

    public static void checkContentsStartPosition$default(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0, long v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = 0L;
        }
        kakaoTVPlayerPresenter0.checkContentsStartPosition(v);
    }

    public final void clearAutoPlayFlag$kakaotv_player_release() {
        VideoRequest videoRequest0 = this.videoRequest;
        if(videoRequest0 != null) {
            videoRequest0.setAutoPlay(false);
        }
    }

    public final void clearViewModelsObservers$kakaotv_player_release(F f0) {
        A.checkNotNullParameter(f0, "lifecycleOwner");
        for(Object object0: this.viewModels) {
            ((KTVViewModel)object0).clearObservers$kakaotv_player_release(f0);
        }
    }

    private final String createDebugText() {
        StringBuilder stringBuilder0 = new StringBuilder("flavor:");
        stringBuilder0.append(KakaoTVSDK.getConfig().getPhase());
        stringBuilder0.append(", appId:");
        stringBuilder0.append(this.appId);
        stringBuilder0.append(", section:");
        stringBuilder0.append(this.section);
        stringBuilder0.append(", type:");
        stringBuilder0.append(this.playerSettings.getPlayerType());
        stringBuilder0.append("[" + this.screenMode + ']');
        stringBuilder0.append(", runningTime:");
        stringBuilder0.append(this.runningTimeMilliseconds);
        stringBuilder0.append("\nview:" + this.playerViewState);
        stringBuilder0.append("\nlinkId:");
        switch(KakaoTVPlayerPresenter.WhenMappings.$EnumSwitchMapping$3[this.videoType.ordinal()]) {
            case 1: {
                stringBuilder0.append("(VOD)");
                break;
            }
            case 2: {
                stringBuilder0.append("(LIVE)");
                break;
            }
            case 3: {
                stringBuilder0.append("(INVALID)");
            }
        }
        stringBuilder0.append(this.linkId);
        stringBuilder0.append(",");
        stringBuilder0.append(this.getCurrentVideoProfile());
        if(this.getDuration() > 0L) {
            stringBuilder0.append("\nseek:");
            stringBuilder0.append(this.getCurrentPosition() + '(' + this.getBufferedPosition() + ")/" + this.getDuration());
            String s = String.format(Locale.getDefault(), "(%.0f%%)", Arrays.copyOf(new Object[]{((float)(((float)this.getCurrentPosition()) * 100.0f / ((float)this.getDuration())))}, 1));
            A.checkNotNullExpressionValue(s, "java.lang.String.format(locale, format, *args)");
            stringBuilder0.append(s);
        }
        if(this.playerManager.getRenderedFirstFrameElapsedTime() > -1L) {
            stringBuilder0.append("\nrenderedFirstFrame: ");
            stringBuilder0.append(this.playerManager.getRenderedFirstFrameElapsedTime());
            stringBuilder0.append(" ms");
        }
        if(this.playerManager.getFrameRate() > 0.0f) {
            stringBuilder0.append("\nfps: ");
            stringBuilder0.append(this.playerManager.getFrameRate());
        }
        f0 f00 = this.playerManager.getPlayer();
        if(f00 != null) {
            Format format0 = f00.getVideoFormat();
            if(format0 != null) {
                stringBuilder0.append("\nvideo:");
                stringBuilder0.append(format0.width);
                stringBuilder0.append("x");
                stringBuilder0.append(format0.height);
                if(!this.isAdPlaying && this.isLiveVideo()) {
                    stringBuilder0.append("(");
                    stringBuilder0.append(format0.bitrate / 0x400);
                    stringBuilder0.append("kbps)");
                }
                stringBuilder0.append("@");
                stringBuilder0.append(String.valueOf(format0.width / KotlinUtils.gcd(format0.width, format0.height)));
                stringBuilder0.append(":");
                stringBuilder0.append(String.valueOf(format0.height / KotlinUtils.gcd(format0.width, format0.height)));
                stringBuilder0.append("[view:" + this.playerViewSize.getWidth() + 'x' + this.playerViewSize.getHeight() + ']');
            }
            Format format1 = f00.getAudioFormat();
            if(format1 != null) {
                stringBuilder0.append("\naudio:");
                stringBuilder0.append(format1.sampleRate);
                stringBuilder0.append("Hz, ");
                stringBuilder0.append(format1.channelCount);
                stringBuilder0.append("CH");
            }
        }
        String s1 = null;
        ADBanner aDBanner0 = this.adBanner;
        if(aDBanner0 != null) {
            if(Type.MID_TEXT_BANNER == (aDBanner0 == null ? null : aDBanner0.getType())) {
                stringBuilder0.append("\nmidText: 미드 텍스트 (");
                ADBanner aDBanner1 = this.adBanner;
                if(aDBanner1 != null) {
                    s1 = aDBanner1.getDisplayPer();
                }
                stringBuilder0.append(s1);
                stringBuilder0.append("%)");
            }
            else if(Type.REMIND_BANNER == (this.adBanner == null ? null : this.adBanner.getType())) {
                stringBuilder0.append("\nremindBanner 리마인드 배너 (");
                ADBanner aDBanner2 = this.adBanner;
                if(aDBanner2 != null) {
                    s1 = aDBanner2.getDisplayPer();
                }
                stringBuilder0.append(s1);
                stringBuilder0.append("%)");
            }
        }
        String s2 = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s2, "builder.toString()");
        return s2;
    }

    private final void doDefaultOnAudioFocusChanged(int v) {
        PlayerLog.i(("doDefaultOnAudioFocusChanged(focusChange=" + v + ')'), new Object[0]);
        switch(v) {
            case -2: 
            case -1: {
                this.pause();
                KTVPlayerPresenterEventListener kTVPlayerPresenterEventListener0 = this.eventListener;
                if(kTVPlayerPresenterEventListener0 != null) {
                    kTVPlayerPresenterEventListener0.onPauseBySystem();
                }
                return;
            }
            case 1: {
                this.play();
            }
        }
    }

    public final void enableExtensionAdBreak() {
        this.getAdManager().enableExtensionAdBreak();
    }

    public final boolean equalVideo(VideoType videoType0, String s) {
        return videoType0 == this.videoType && A.areEqual(s, this.linkId);
    }

    public final KTVActionViewModel getActionViewModel$kakaotv_player_release() {
        return this.actionViewModel;
    }

    public final ADBanner getAdBanner$kakaotv_player_release() {
        return this.adBanner;
    }

    public final S getAdControllerViewData$kakaotv_player_release() {
        return this.getAdManager().getAdControllerViewData();
    }

    private final KTVAdManager getAdManager() {
        return (KTVAdManager)this.adManager$delegate.getValue();
    }

    public final KTVAdViewModel getAdViewModel() {
        return this.adViewModel;
    }

    public final KakaoTVAudioFocusChangeDelegate getAudioFocusChangeDelegate() {
        return this.audioFocusChangeDelegate;
    }

    private final String getAuthToken() {
        return KakaoTVSDK.INSTANCE.getAuthToken();
    }

    public final long getBufferedPosition() {
        return this.playerManager.getBufferedPosition();
    }

    public final CdnCookieManager getCdnCookieManager$kakaotv_player_release() {
        return this.cdnCookieManager;
    }

    public final KTVCommonViewModel getCommonViewModel() {
        return this.commonViewModel;
    }

    public final KTVControllerViewModel getControllerViewModel() {
        return this.controllerViewModel;
    }

    public final KTVCoverViewModel getCoverViewModel() {
        return this.coverViewModel;
    }

    public final long getCurrentPosition() {
        return this.playerManager.getCurrentPosition();
    }

    public final VideoProfile getCurrentVideoProfile() {
        KTVMediaRawData kTVMediaRawData0 = this.mediaRawData;
        if(kTVMediaRawData0 != null) {
            VideoProfile videoProfile0 = kTVMediaRawData0.getVideoProfile();
            return videoProfile0 == null ? VideoProfile.Companion.getDEFAULT() : videoProfile0;
        }
        return VideoProfile.Companion.getDEFAULT();
    }

    public final KTVDebugViewModel getDebugViewModel() {
        return this.debugViewModel;
    }

    public final long getDuration() {
        return this.playerManager.getDuration();
    }

    public final KTVPlayerPresenterEventListener getEventListener$kakaotv_player_release() {
        return this.eventListener;
    }

    public final KTVFinishedViewModel getFinishedViewModel() {
        return this.finishedViewModel;
    }

    public final String getGuideMessage() {
        return this.mediaRawData == null ? null : this.mediaRawData.getGuideMessage();
    }

    public final boolean getHasPurchaseData() {
        return this.mediaRawData == null ? false : this.mediaRawData.getHasPurchase();
    }

    public final KTVKakaoLinkData getKakaoLinkData() {
        KakaoLinkMeta kakaoLinkMeta0 = this.mediaData.getKakaoLinkMeta();
        return kakaoLinkMeta0 == null ? null : new KTVKakaoLinkData(KakaoTVSDK.getConfig().getPhaseData().getKakaoLinkAppKey(), kakaoLinkMeta0.getTemplateId(), kakaoLinkMeta0.getTemplateArgs());
    }

    public final String getLinkId() {
        return this.linkId;
    }

    public final LogListener getLogListener() {
        return this.logListener;
    }

    public final KTVMediaData getMediaData() {
        return this.mediaData;
    }

    public final void getMetaDataFromPresenter$kakaotv_player_release(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0) {
        List list0;
        A.checkNotNullParameter(kakaoTVPlayerPresenter0, "presenter");
        this.linkId = kakaoTVPlayerPresenter0.linkId;
        this.videoType = kakaoTVPlayerPresenter0.videoType;
        this.tid = kakaoTVPlayerPresenter0.tid;
        this.setMediaData(kakaoTVPlayerPresenter0.mediaData);
        this.setMediaRawData(kakaoTVPlayerPresenter0.mediaRawData);
        this.videoRequest = kakaoTVPlayerPresenter0.videoRequest;
        this.pctTrackingDelegate.setUrl(kakaoTVPlayerPresenter0.pctTrackingDelegate);
        PvtTrackingDelegate pvtTrackingDelegate0 = this.pvtTrackingDelegate;
        KTVMediaRawData kTVMediaRawData0 = this.mediaRawData;
        if(kTVMediaRawData0 == null) {
            list0 = null;
        }
        else {
            KatzPvt katzPvt0 = kTVMediaRawData0.getPvt();
            list0 = katzPvt0 == null ? null : katzPvt0.getEvents();
        }
        pvtTrackingDelegate0.setPvtEvents(list0);
        this.qoeTrackingDelegate.setData(kakaoTVPlayerPresenter0.qoeTrackingDelegate);
        this.cdnCookieManager.setCookie(kakaoTVPlayerPresenter0.cdnCookieManager);
        this.setDebugMode(kakaoTVPlayerPresenter0.isDebugMode);
        this.isMute = kakaoTVPlayerPresenter0.isMute;
        this.updateDebugText();
    }

    // 去混淆评级： 低(20)
    private final boolean getNeedCheck3G4G() {
        return this.playerSettings.getMaxMobileDataAlertCount() > this.mobileDataAlertCount && NetworkUtils.Companion.is3G4G(this.context) && !Preference.INSTANCE.getUseMobileData();
    }

    public final boolean getPlayWhenReady$kakaotv_player_release() {
        return this.playWhenReady;
    }

    public final SimplePlayerListener getPlayerListener() {
        return this.playerListener;
    }

    public final PlayerSettings getPlayerSettings() {
        return this.playerSettings;
    }

    public final KTVPlayerViewModel getPlayerViewModel() {
        return this.playerViewModel;
    }

    public final String getPurchaseUrl$kakaotv_player_release() {
        return this.mediaRawData == null ? null : this.mediaRawData.getPurchase();
    }

    public final KTVVideoRatingViewModel getRatingViewModel$kakaotv_player_release() {
        return this.ratingViewModel;
    }

    public final long getRunningTimeMilliseconds() {
        return this.runningTimeMilliseconds;
    }

    public final ScreenMode getScreenMode() {
        return this.screenMode;
    }

    public final String getSection() {
        return this.section;
    }

    public final String getSection2() {
        return this.section2;
    }

    public final float getSpeed() {
        return this.playerManager.getSpeed();
    }

    public final KTVTabSeekingViewModel getTabSeekingViewModel() {
        return this.tabSeekingViewModel;
    }

    public final KTVToastViewModel getToastViewModel() {
        return this.toastViewModel;
    }

    public final int getVideoHeight() {
        return this.playerManager.getVideoHeight();
    }

    public final VideoOrientationType getVideoOrientationType() {
        return this.mediaData.getVideoOrientationType();
    }

    public final float getVideoRatio() {
        return this.playerManager.getPlayer() == null ? 0.5625f : ((float)this.getVideoHeight()) / ((float)this.getVideoWidth());
    }

    public final VideoRequest getVideoRequest() {
        return this.videoRequest;
    }

    public final VideoType getVideoType() {
        return this.videoType;
    }

    public final int getVideoWidth() {
        return this.playerManager.getVideoWidth();
    }

    public final String getWebLinkUrl() {
        return KTVWebLinkUrlHelper.INSTANCE.create(this.videoType, this.linkId);
    }

    private final void handleKatzException(KatzException katzException0) {
        String s = katzException0.getData().getCode();
        if(s == null) {
            s = "";
        }
        String s1 = katzException0.getData().getMessage();
        KatzError katzError0 = katzException0.getData();
        String s2 = katzError0.getMetaUrl();
        if(s2 != null) {
            this.loadMetadata(s2);
        }
        switch(s) {
            case "AgeLimited18": 
            case "AgeLimited19": 
            case "AgeLimitedLive19": {
                this.showAdultInfo(s, katzException0.getData().getCheckUrl(), s1);
                break;
            }
            case "CleanCenterTemporaryRightViolations": {
                this.showError(3, s1, AndroidUtils.getResString(this.context, string.kakaotv_link), "http://www.kakao.com/policy/right");
                break;
            }
            case "EncodingNotCompleted": 
            case "FailedEncoding": {
                KakaoTVPlayerPresenter.showError$default(this, 2, s1, null, null, 12, null);
                break;
            }
            case "LiveFinished": {
                this.showLiveFinishView(true);
                break;
            }
            case "Need19Login": 
            case "NeedLogin": {
                KakaoTVPlayerPresenter.showError$default(this, 3, s1, AndroidUtils.getResString(this.context, string.kakaotv_login), null, 8, null);
                break;
            }
            case "NeedAuth18": 
            case "NeedAuth19": 
            case "NeedAuthLive19": {
                String s5 = katzException0.getData().getCheckUrl();
                if(s5 == null || s5.length() == 0) {
                    KakaoTVPlayerPresenter.showError$default(this, 1, s1, null, null, 12, null);
                }
                else {
                    String s6 = katzException0.getData().getCheckUrl();
                    A.checkNotNull(s6);
                    this.loadDirectUrl(s, s1, s6);
                }
                break;
            }
            case "NeedPassword": {
                String s4 = AndroidUtils.getResString(this.context, string.kakaotv_alert_password_live_info);
                this.showAlertError(AlertType.PASSWORD_LIVE, s4);
                break;
            }
            case "NoPurchased": {
                this.showPurchase(katzError0);
                break;
            }
            default: {
                String s3 = s1.length() == 0 ? this.context.getString(string.kakaotv_error_play) : s1;
                A.checkNotNullExpressionValue(s3, "if (errorMessage.isEmpty…r_play) else errorMessage");
                KakaoTVPlayerPresenter.showError$default(this, 1, s3, null, null, 12, null);
            }
        }
        SimplePlayerListener simplePlayerListener0 = this.playerListener;
        if(simplePlayerListener0 != null) {
            simplePlayerListener0.onOpenError(s, s1);
        }
    }

    public final void handlePlayerDoubleTap(boolean z) {
        this.tabSeekingViewModel.handlePlayerDoubleTap(z);
    }

    private final void handleSocketTimeoutException(SocketTimeoutException socketTimeoutException0) {
        String s = socketTimeoutException0.getMessage();
        if(s == null) {
            s = "SocketTimeoutException";
        }
        PlayerLog.e(s);
        KakaoTVPlayerPresenter.showError$default(this, 2, AndroidUtils.getResString(this.context, string.kakaotv_error_common_play), null, null, 12, null);
    }

    private final void hideNetworkLoading() {
        PlayerLog.d$default(null, new Object[0], 1, null);
        this.playerViewModel.isNetworkLoading().setValue$kakaotv_player_release(Boolean.FALSE);
    }

    public final void init(PlayerSettings playerSettings0) {
        A.checkNotNullParameter(playerSettings0, "playerSettings");
        this.setPlayerSettings$kakaotv_player_release(playerSettings0);
    }

    private final void initPlayer() {
        this.releasePlayer();
        this.playerManager.initMediaPlayer();
        this.playerManager.setSubtitleLanguage(this.preferSubtitleLanguageCode);
        PlayerView playerView0 = this.playerView;
        if(playerView0 != null) {
            playerView0.setPlayer(this.playerManager.getPlayer());
        }
    }

    public final boolean isAdPlaying$kakaotv_player_release() {
        return this.isAdPlaying;
    }

    private final boolean isCoverView() {
        return A.areEqual(this.playerViewState, Cover.INSTANCE);
    }

    public final boolean isDebugMode() {
        return this.isDebugMode;
    }

    public final boolean isDoubleTabSeekTimerRunning() {
        return this.tabSeekingViewModel.isDoubleTabSeekTimerRunning();
    }

    public final boolean isErrorView() {
        return this.playerViewState instanceof Error;
    }

    public final boolean isFinishedView() {
        return this.playerViewState instanceof Finish;
    }

    public final boolean isIntroPlaying() {
        return this.isIntroPlaying;
    }

    public final boolean isLiveVideo() {
        return this.videoType == VideoType.LIVE;
    }

    public final boolean isLoading() {
        return this.playerManager.isLoading();
    }

    public final boolean isMute() {
        return this.isMute;
    }

    // 去混淆评级： 低(20)
    public final boolean isPaused() {
        return this.isVideoView() && !this.isPlaying();
    }

    public final boolean isPlaying() {
        return this.playerManager.isPlaying();
    }

    public final boolean isVideoView() {
        return A.areEqual(this.playerViewState, Video.INSTANCE);
    }

    // 去混淆评级： 低(20)
    private final boolean isVisibleCloseButtonWithControl() {
        return (this.screenMode == ScreenMode.FULL || this.playerSettings.getPlayerType() != PlayerType.FEED) && !this.playerSettings.isHideCloseButton();
    }

    // 去混淆评级： 低(20)
    private final boolean isVisibleCloseButtonWithCover() {
        return this.screenMode == ScreenMode.FULL || this.playerSettings.getPlayerType() != PlayerType.FEED && !this.playerSettings.isHideCloseButton();
    }

    private final boolean isVisibleDimView() {
        return !this.playerSettings.isHideAdDimView();
    }

    private final boolean isVisibleFullscreenButton() {
        return !this.playerSettings.isHideAdFullscreenButton();
    }

    private final boolean isVisibleMuteButton() {
        return this.screenMode == ScreenMode.NORMAL && this.playerSettings.getPlayerType() != PlayerType.NORMAL && !this.playerSettings.isHideMuteButton();
    }

    private final boolean isVisiblePlayPauseButton() {
        return !this.playerSettings.isHideAdPlayPauseButton();
    }

    public final boolean isVodVideo() {
        return this.videoType == VideoType.VOD;
    }

    public final boolean isZoomMode() {
        return this.isZoomMode;
    }

    private final void loadActionMeta(String s) {
        if(s != null && s.length() != 0) {
            PlayerLog.d(("loadActionMeta(metaUrl=" + s + ')'), new Object[0]);
            String s1 = this.getAuthToken();
            com.kakao.tv.player.view.KakaoTVPlayerPresenter.loadActionMeta.1 kakaoTVPlayerPresenter$loadActionMeta$10 = new U7.l() {
                {
                    KakaoTVPlayerPresenter.this = kakaoTVPlayerPresenter0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((KatzAction)object0));
                    return L.INSTANCE;
                }

                public final void invoke(KatzAction katzAction0) {
                    A.checkNotNullParameter(katzAction0, "it");
                    KatzActionButton katzActionButton0 = katzAction0.getActionButton();
                    String s = null;
                    String s1 = katzActionButton0 == null ? null : katzActionButton0.getButtonText();
                    KatzActionButton katzActionButton1 = katzAction0.getActionButton();
                    String s2 = katzActionButton1 == null ? null : katzActionButton1.getLandingUri();
                    KatzActionButton katzActionButton2 = katzAction0.getActionButton();
                    if(katzActionButton2 != null) {
                        s = katzActionButton2.getClickTracking();
                    }
                    ActionButtonData actionButtonData0 = new ActionButtonData(s1, s2, s);
                    KakaoTVPlayerPresenter.this.getActionViewModel$kakaotv_player_release().setActionButtonData(actionButtonData0);
                }
            };
            com.kakao.tv.player.view.KakaoTVPlayerPresenter.loadActionMeta.2 kakaoTVPlayerPresenter$loadActionMeta$20 = new U7.l() {
                {
                    KakaoTVPlayerPresenter.this = kakaoTVPlayerPresenter0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Throwable)object0));
                    return L.INSTANCE;
                }

                public final void invoke(Throwable throwable0) {
                    A.checkNotNullParameter(throwable0, "it");
                    PlayerLog.e(throwable0);
                    KakaoTVPlayerPresenter.this.getActionViewModel$kakaotv_player_release().setActionButtonData(null);
                }
            };
            this.katzProvider.requestActionData(s, s1, kakaoTVPlayerPresenter$loadActionMeta$10, kakaoTVPlayerPresenter$loadActionMeta$20);
        }
    }

    private final void loadAdVideoOrContentsVideo() {
        i i0;
        this.showPreparingView();
        if(this.playerSettings.getPlayerMode() == PlayerMode.DEVELOP) {
            i0 = JsonUtils.getSampleAdJsonElement();
            JsonUtils.convert(i0, this.playerSettings.getPreRollType());
        }
        else {
            i0 = this.mediaRawData == null ? null : this.mediaRawData.getVmapReq();
        }
        i i1 = VmapJsonObjectConverter.Companion.convert(i0, (this.videoRequest == null ? 0 : this.videoRequest.getReplayCount$kakaotv_player_release()), this.playerViewSize.getWidth(), this.playerViewSize.getHeight());
        if(i1 != null) {
            this.getAdManager().requestVmapUrl(JsonUtils.getReqUrl(i1), JsonUtils.getBodyString(i1), KakaoTVSDK.getAdId$kakaotv_player_release(), KakaoTVSDK.isLimitAdTrackingEnabled$kakaotv_player_release());
            return;
        }
        KakaoTVPlayerPresenter.checkContentsStartPosition$default(this, 0L, 1, null);
        this.loadContentsVideo$kakaotv_player_release();
    }

    public final void loadClipMetaData$kakaotv_player_release(U7.l l0) {
        A.checkNotNullParameter(l0, "success");
        KTVMediaData kTVMediaData0 = this.mediaData instanceof Vod ? this.mediaData : null;
        if(((Vod)kTVMediaData0) != null) {
            l0.invoke(((Vod)kTVMediaData0).toClipMetaData(this.linkId));
        }
    }

    public final void loadContentsVideo$kakaotv_player_release() {
        KTVMediaRawData kTVMediaRawData0 = this.mediaRawData;
        if(kTVMediaRawData0 == null) {
            this.showDefaultError();
            return;
        }
        if(kTVMediaRawData0.getHasIntro() && this.contentsStartPosition == 0L) {
            this.isIntroPlaying = true;
            this.loadVideo((kTVMediaRawData0.getIntroUrl() == null ? "" : kTVMediaRawData0.getIntroUrl()), this.lastContentSpeed);
            return;
        }
        this.isIntroPlaying = false;
        this.loadVideo((kTVMediaRawData0.getDashMeta() == null ? kTVMediaRawData0.getVideoMeta() : kTVMediaRawData0.getDashMeta()), this.lastContentSpeed);
    }

    public final void loadCurrentVideoRequest$kakaotv_player_release() {
        VideoRequest videoRequest0 = this.videoRequest;
        if(videoRequest0 == null) {
            this.showDefaultError();
            return;
        }
        this.loadVideoRequest(videoRequest0);
    }

    private final void loadDirectUrl(String s, String s1, String s2) {
        String s3 = this.getAuthToken();
        com.kakao.tv.player.view.KakaoTVPlayerPresenter.loadDirectUrl.1 kakaoTVPlayerPresenter$loadDirectUrl$10 = new U7.l(s, s2, s1) {
            final String $checkUrl;
            final String $errorCode;
            final String $message;

            {
                KakaoTVPlayerPresenter.this = kakaoTVPlayerPresenter0;
                this.$errorCode = s;
                this.$checkUrl = s1;
                this.$message = s2;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((AgeAuth)object0));
                return L.INSTANCE;
            }

            public final void invoke(AgeAuth ageAuth0) {
                A.checkNotNullParameter(ageAuth0, "it");
                if(ageAuth0.isAgeAuth()) {
                    KakaoTVPlayerPresenter.this.loadPlayVideoData();
                    return;
                }
                KakaoTVPlayerPresenter.this.showAdultInfo(this.$errorCode, this.$checkUrl, this.$message);
            }
        };
        com.kakao.tv.player.view.KakaoTVPlayerPresenter.loadDirectUrl.2 kakaoTVPlayerPresenter$loadDirectUrl$20 = new U7.l() {
            {
                KakaoTVPlayerPresenter.this = kakaoTVPlayerPresenter0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                A.checkNotNullParameter(throwable0, "it");
                PlayerLog.e(throwable0);
                if(throwable0 instanceof KatzException) {
                    AdditionalInfo additionalInfo0 = ((KatzException)throwable0).getData().getAdditionalInfo();
                    String s = null;
                    String s1 = additionalInfo0 == null ? null : additionalInfo0.getUrl();
                    if(s1 != null && s1.length() != 0) {
                        KakaoTVPlayerPresenter kakaoTVPlayerPresenter0 = KakaoTVPlayerPresenter.this;
                        String s2 = ((KatzException)throwable0).getData().getCode();
                        AdditionalInfo additionalInfo1 = ((KatzException)throwable0).getData().getAdditionalInfo();
                        if(additionalInfo1 != null) {
                            s = additionalInfo1.getUrl();
                        }
                        kakaoTVPlayerPresenter0.showAdultInfo(s2, s, ((KatzException)throwable0).getData().getMessage());
                        return;
                    }
                }
                KakaoTVPlayerPresenter.this.parsingErrorException(throwable0);
            }
        };
        this.newKlimtProvider.loadDirectUrl(s2, s3, kakaoTVPlayerPresenter$loadDirectUrl$10, kakaoTVPlayerPresenter$loadDirectUrl$20);
    }

    public final void loadLiveMetaData$kakaotv_player_release(U7.l l0) {
        A.checkNotNullParameter(l0, "success");
        KTVMediaData kTVMediaData0 = this.mediaData instanceof Live ? this.mediaData : null;
        if(((Live)kTVMediaData0) != null) {
            String s = this.linkId;
            String s1 = this.getAuthToken();
            com.kakao.tv.player.view.KakaoTVPlayerPresenter.loadLiveMetaData.1 kakaoTVPlayerPresenter$loadLiveMetaData$10 = new U7.l(((Live)kTVMediaData0), l0) {
                final Live $originMediaData;
                final U7.l $success;

                {
                    KakaoTVPlayerPresenter.this = kakaoTVPlayerPresenter0;
                    this.$originMediaData = kTVMediaData$Live0;
                    this.$success = l0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((LiveStat)object0));
                    return L.INSTANCE;
                }

                public final void invoke(LiveStat liveStat0) {
                    A.checkNotNullParameter(liveStat0, "liveStat");
                    Live kTVMediaData$Live0 = MediaDataExtensionsKt.updateMediaData(this.$originMediaData, liveStat0);
                    KakaoTVPlayerPresenter.this.setMediaData(kTVMediaData$Live0);
                    LiveMetaData liveMetaData0 = kTVMediaData$Live0.toLiveMetaData(KakaoTVPlayerPresenter.this.getLinkId());
                    this.$success.invoke(liveMetaData0);
                    DynamicTimerTask dynamicTimerTask0 = KakaoTVPlayerPresenter.this.dynamicTimerTask;
                    if(dynamicTimerTask0 != null) {
                        Long long0 = liveStat0.getNextInterval();
                        dynamicTimerTask0.runDelayed((long0 == null ? 60000L : ((long)long0)), TimeUnit.MILLISECONDS);
                    }
                }
            };
            com.kakao.tv.player.view.KakaoTVPlayerPresenter.loadLiveMetaData.2 kakaoTVPlayerPresenter$loadLiveMetaData$20 = new U7.l(l0) {
                final U7.l $success;

                {
                    KakaoTVPlayerPresenter.this = kakaoTVPlayerPresenter0;
                    this.$success = l0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Throwable)object0));
                    return L.INSTANCE;
                }

                public final void invoke(Throwable throwable0) {
                    A.checkNotNullParameter(throwable0, "it");
                    DynamicTimerTask dynamicTimerTask0 = KakaoTVPlayerPresenter.this.dynamicTimerTask;
                    if(dynamicTimerTask0 != null) {
                        dynamicTimerTask0.runDelayed(60000L, TimeUnit.MILLISECONDS);
                    }
                    PlayerLog.e(throwable0);
                    this.$success.invoke(null);
                }
            };
            this.newKlimtProvider.loadLiveStat(s, s1, kakaoTVPlayerPresenter$loadLiveMetaData$10, kakaoTVPlayerPresenter$loadLiveMetaData$20);
        }
    }

    private final void loadMetadata(String s) {
        if(s.length() == 0) {
            return;
        }
        switch(KakaoTVPlayerPresenter.WhenMappings.$EnumSwitchMapping$1[this.videoType.ordinal()]) {
            case 1: {
                String s1 = this.getAuthToken();
                com.kakao.tv.player.view.KakaoTVPlayerPresenter.loadMetadata.1 kakaoTVPlayerPresenter$loadMetadata$10 = new U7.l() {
                    {
                        KakaoTVPlayerPresenter.this = kakaoTVPlayerPresenter0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((LiveLinkResult)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(LiveLinkResult liveLinkResult0) {
                        String s;
                        A.checkNotNullParameter(liveLinkResult0, "it");
                        Live kTVMediaData$Live0 = MediaDataExtensionsKt.toMediaData(liveLinkResult0);
                        KakaoTVPlayerPresenter.this.setMediaData(kTVMediaData$Live0);
                        LiveLink liveLink0 = liveLinkResult0.getLiveLink();
                        if(liveLink0 == null) {
                            s = null;
                        }
                        else {
                            com.kakao.tv.player.models.impression.Live live0 = liveLink0.getLive();
                            if(live0 == null) {
                                s = null;
                            }
                            else {
                                LiveAdditionalData liveAdditionalData0 = live0.getLiveAdditionalData();
                                s = liveAdditionalData0 == null ? null : liveAdditionalData0.getChattingGroupId();
                            }
                        }
                        if(s != null && s.length() != 0) {
                            SimplePlayerListener simplePlayerListener0 = KakaoTVPlayerPresenter.this.getPlayerListener();
                            if(simplePlayerListener0 != null) {
                                simplePlayerListener0.onNotifyChattingGroupId(s);
                            }
                        }
                    }
                };
                this.katzProvider.requestLiveMetadata(s, s1, kakaoTVPlayerPresenter$loadMetadata$10, com.kakao.tv.player.view.KakaoTVPlayerPresenter.loadMetadata.2.INSTANCE);
                return;
            }
            case 2: {
                String s2 = this.getAuthToken();
                com.kakao.tv.player.view.KakaoTVPlayerPresenter.loadMetadata.3 kakaoTVPlayerPresenter$loadMetadata$30 = new U7.l() {
                    {
                        KakaoTVPlayerPresenter.this = kakaoTVPlayerPresenter0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((ClipLinkResult)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(ClipLinkResult clipLinkResult0) {
                        A.checkNotNullParameter(clipLinkResult0, "it");
                        Vod kTVMediaData$Vod0 = MediaDataExtensionsKt.toMediaData(clipLinkResult0);
                        KakaoTVPlayerPresenter.this.setMediaData(kTVMediaData$Vod0);
                    }
                };
                this.katzProvider.requestClipMetadata(s, s2, kakaoTVPlayerPresenter$loadMetadata$30, com.kakao.tv.player.view.KakaoTVPlayerPresenter.loadMetadata.4.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/L;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 4, 1})
        final class com.kakao.tv.player.view.KakaoTVPlayerPresenter.loadMetadata.2 extends Lambda implements U7.l {
            public static final com.kakao.tv.player.view.KakaoTVPlayerPresenter.loadMetadata.2 INSTANCE;

            static {
                com.kakao.tv.player.view.KakaoTVPlayerPresenter.loadMetadata.2.INSTANCE = new com.kakao.tv.player.view.KakaoTVPlayerPresenter.loadMetadata.2();
            }

            public com.kakao.tv.player.view.KakaoTVPlayerPresenter.loadMetadata.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                A.checkNotNullParameter(throwable0, "it");
                PlayerLog.e(throwable0);
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/L;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 4, 1})
        final class com.kakao.tv.player.view.KakaoTVPlayerPresenter.loadMetadata.4 extends Lambda implements U7.l {
            public static final com.kakao.tv.player.view.KakaoTVPlayerPresenter.loadMetadata.4 INSTANCE;

            static {
                com.kakao.tv.player.view.KakaoTVPlayerPresenter.loadMetadata.4.INSTANCE = new com.kakao.tv.player.view.KakaoTVPlayerPresenter.loadMetadata.4();
            }

            public com.kakao.tv.player.view.KakaoTVPlayerPresenter.loadMetadata.4() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                A.checkNotNullParameter(throwable0, "it");
                PlayerLog.e(throwable0);
            }
        }

    }

    private final void loadPlayVideoData() {
        VideoRequest videoRequest0 = this.videoRequest;
        String s = this.tid;
        if(videoRequest0 == null) {
            PlayerLog.e("videoRequest must not null!");
            this.showDefaultError();
            return;
        }
        if(s != null && s.length() != 0) {
            if(this.requestedPlay) {
                return;
            }
            this.requestedPlay = true;
            this.playWhenReady = true;
            this.showNetworkLoading();
            String s1 = this.getAuthToken();
            String s2 = Preference.INSTANCE.getUuid();
            String s3 = this.readySection;
            String s4 = this.readySection2;
            com.kakao.tv.player.view.KakaoTVPlayerPresenter.loadPlayVideoData.1 kakaoTVPlayerPresenter$loadPlayVideoData$10 = new U7.l(videoRequest0) {
                final VideoRequest $videoRequest;

                {
                    KakaoTVPlayerPresenter.this = kakaoTVPlayerPresenter0;
                    this.$videoRequest = videoRequest0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((WithCookie)object0));
                    return L.INSTANCE;
                }

                public final void invoke(WithCookie withCookie0) {
                    String s2;
                    List list0;
                    A.checkNotNullParameter(withCookie0, "response");
                    KatzPlay katzPlay0 = (KatzPlay)withCookie0.getSource();
                    KakaoTVPlayerPresenter.this.requestedPlay = false;
                    KakaoTVPlayerPresenter.this.hideNetworkLoading();
                    KakaoTVPlayerPresenter.this.getCdnCookieManager$kakaotv_player_release().setCookie(withCookie0.getCookies());
                    KTVMediaRawData kTVMediaRawData0 = MediaDataExtensionsKt.toMediaRawData(katzPlay0, this.$videoRequest.getVideoProfile());
                    KakaoTVPlayerPresenter.this.setMediaRawData(kTVMediaRawData0);
                    PvtTrackingDelegate pvtTrackingDelegate0 = KakaoTVPlayerPresenter.this.pvtTrackingDelegate;
                    KTVMediaRawData kTVMediaRawData1 = KakaoTVPlayerPresenter.this.mediaRawData;
                    String s = null;
                    if(kTVMediaRawData1 == null) {
                        list0 = null;
                    }
                    else {
                        KatzPvt katzPvt0 = kTVMediaRawData1.getPvt();
                        list0 = katzPvt0 == null ? null : katzPvt0.getEvents();
                    }
                    pvtTrackingDelegate0.setPvtEvents(list0);
                    QoeTrackingDelegate qoeTrackingDelegate0 = KakaoTVPlayerPresenter.this.qoeTrackingDelegate;
                    Qoe qoe0 = katzPlay0.getQoe();
                    String s1 = qoe0 == null ? null : qoe0.getUrl();
                    VideoLocation videoLocation0 = katzPlay0.getVideoLocation();
                    if(videoLocation0 == null) {
                        s2 = null;
                    }
                    else {
                        VideoProfile videoProfile0 = videoLocation0.getProfile();
                        s2 = videoProfile0 == null ? null : videoProfile0.getLabel();
                    }
                    Qoe qoe1 = katzPlay0.getQoe();
                    qoeTrackingDelegate0.setData(s1, s2, (qoe1 == null ? null : qoe1.getEvents()));
                    KakaoTVPlayerPresenter.this.loadAdVideoOrContentsVideo();
                    KakaoTVPlayerPresenter kakaoTVPlayerPresenter0 = KakaoTVPlayerPresenter.this;
                    KatzActionRequest katzActionRequest0 = katzPlay0.getActionReq();
                    if(katzActionRequest0 != null) {
                        s = katzActionRequest0.getUrl();
                    }
                    kakaoTVPlayerPresenter0.loadActionMeta(s);
                }
            };
            com.kakao.tv.player.view.KakaoTVPlayerPresenter.loadPlayVideoData.2 kakaoTVPlayerPresenter$loadPlayVideoData$20 = new U7.l() {
                {
                    KakaoTVPlayerPresenter.this = kakaoTVPlayerPresenter0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Throwable)object0));
                    return L.INSTANCE;
                }

                public final void invoke(Throwable throwable0) {
                    A.checkNotNullParameter(throwable0, "it");
                    KakaoTVPlayerPresenter.this.requestedPlay = false;
                    KakaoTVPlayerPresenter.this.onFailToLoadVideoData(throwable0);
                }
            };
            this.katzProvider.requestPlay(videoRequest0, s1, s2, this.appId, s3, s4, 0, s, kakaoTVPlayerPresenter$loadPlayVideoData$10, kakaoTVPlayerPresenter$loadPlayVideoData$20);
            return;
        }
        PlayerLog.e("tid must not null!");
        this.showDefaultError();
    }

    public final void loadReadyNPlayVideoData$kakaotv_player_release(VideoRequest videoRequest0) {
        A.checkNotNullParameter(videoRequest0, "videoRequest");
        this.resetRequestData(videoRequest0);
        this.videoRequest = videoRequest0;
        this.playWhenReady = true;
        this.showNetworkLoading();
        String s = this.getAuthToken();
        String s1 = Preference.INSTANCE.getUuid();
        String s2 = this.section;
        String s3 = this.section2;
        com.kakao.tv.player.view.KakaoTVPlayerPresenter.loadReadyNPlayVideoData.1 kakaoTVPlayerPresenter$loadReadyNPlayVideoData$10 = new U7.l(videoRequest0) {
            final VideoRequest $videoRequest;

            {
                KakaoTVPlayerPresenter.this = kakaoTVPlayerPresenter0;
                this.$videoRequest = videoRequest0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((WithCookie)object0));
                return L.INSTANCE;
            }

            public final void invoke(WithCookie withCookie0) {
                String s2;
                List list0;
                A.checkNotNullParameter(withCookie0, "response");
                KatzReadyNPlay katzReadyNPlay0 = (KatzReadyNPlay)withCookie0.getSource();
                KakaoTVPlayerPresenter.this.hideNetworkLoading();
                KakaoTVPlayerPresenter.this.getCdnCookieManager$kakaotv_player_release().setCookie(withCookie0.getCookies());
                Preference.INSTANCE.setUuid$kakaotv_player_release(katzReadyNPlay0.getUuid());
                KakaoTVPlayerPresenter.this.linkId = katzReadyNPlay0.getLinkId();
                KakaoTVPlayerPresenter.this.tid = katzReadyNPlay0.getTid();
                KTVMediaRawData kTVMediaRawData0 = MediaDataExtensionsKt.toMediaRawData(katzReadyNPlay0, this.$videoRequest.getVideoProfile());
                KakaoTVPlayerPresenter.this.setMediaRawData(kTVMediaRawData0);
                KatzPct katzPct0 = katzReadyNPlay0.getPct();
                String s = null;
                KakaoTVPlayerPresenter.this.pctTrackingDelegate.setUrl((katzPct0 == null ? null : katzPct0.getUrl()));
                PvtTrackingDelegate pvtTrackingDelegate0 = KakaoTVPlayerPresenter.this.pvtTrackingDelegate;
                KTVMediaRawData kTVMediaRawData1 = KakaoTVPlayerPresenter.this.mediaRawData;
                if(kTVMediaRawData1 == null) {
                    list0 = null;
                }
                else {
                    KatzPvt katzPvt0 = kTVMediaRawData1.getPvt();
                    list0 = katzPvt0 == null ? null : katzPvt0.getEvents();
                }
                pvtTrackingDelegate0.setPvtEvents(list0);
                QoeTrackingDelegate qoeTrackingDelegate0 = KakaoTVPlayerPresenter.this.qoeTrackingDelegate;
                Qoe qoe0 = katzReadyNPlay0.getQoe();
                String s1 = qoe0 == null ? null : qoe0.getUrl();
                VideoLocation videoLocation0 = katzReadyNPlay0.getVideoLocation();
                if(videoLocation0 == null) {
                    s2 = null;
                }
                else {
                    VideoProfile videoProfile0 = videoLocation0.getProfile();
                    s2 = videoProfile0 == null ? null : videoProfile0.getLabel();
                }
                Qoe qoe1 = katzReadyNPlay0.getQoe();
                qoeTrackingDelegate0.setData(s1, s2, (qoe1 == null ? null : qoe1.getEvents()));
                KakaoTVPlayerPresenter.this.showCover();
                KTVPlayerPresenterEventListener kTVPlayerPresenterEventListener0 = KakaoTVPlayerPresenter.this.getEventListener$kakaotv_player_release();
                if(kTVPlayerPresenterEventListener0 == null || !kTVPlayerPresenterEventListener0.checkShowCustomAlert()) {
                    KakaoTVPlayerPresenter.this.showMobileDataAlertOrLoadVideo$kakaotv_player_release();
                }
                KakaoTVPlayerPresenter.this.loadMetadata(katzReadyNPlay0.getMetaUrl());
                KatzActionRequest katzActionRequest0 = katzReadyNPlay0.getActionReq();
                KakaoTVPlayerPresenter.this.loadActionMeta((katzActionRequest0 == null ? null : katzActionRequest0.getUrl()));
                KatzPit katzPit0 = katzReadyNPlay0.getPit();
                if(katzPit0 != null) {
                    s = katzPit0.getUrl();
                }
                Tracker.INSTANCE.send(s);
            }
        };
        com.kakao.tv.player.view.KakaoTVPlayerPresenter.loadReadyNPlayVideoData.2 kakaoTVPlayerPresenter$loadReadyNPlayVideoData$20 = new U7.l() {
            {
                super(1, kakaoTVPlayerPresenter0, KakaoTVPlayerPresenter.class, "onFailToLoadVideoData", "onFailToLoadVideoData(Ljava/lang/Throwable;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                A.checkNotNullParameter(throwable0, "p1");
                ((KakaoTVPlayerPresenter)this.receiver).onFailToLoadVideoData(throwable0);
            }
        };
        this.katzProvider.requestReadyNPlay(videoRequest0, s, s1, this.appId, s2, s3, 0, kakaoTVPlayerPresenter$loadReadyNPlayVideoData$10, kakaoTVPlayerPresenter$loadReadyNPlayVideoData$20);
    }

    public final void loadReadyVideoData$kakaotv_player_release(VideoRequest videoRequest0) {
        A.checkNotNullParameter(videoRequest0, "videoRequest");
        this.resetRequestData(videoRequest0);
        this.videoRequest = videoRequest0;
        this.readySection = this.section;
        this.readySection2 = this.section2;
        this.playWhenReady = false;
        this.showNetworkLoading();
        String s = this.getAuthToken();
        String s1 = Preference.INSTANCE.getUuid();
        String s2 = this.readySection;
        String s3 = this.readySection2;
        com.kakao.tv.player.view.KakaoTVPlayerPresenter.loadReadyVideoData.1 kakaoTVPlayerPresenter$loadReadyVideoData$10 = new U7.l() {
            {
                KakaoTVPlayerPresenter.this = kakaoTVPlayerPresenter0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((KatzReady)object0));
                return L.INSTANCE;
            }

            public final void invoke(KatzReady katzReady0) {
                A.checkNotNullParameter(katzReady0, "ready");
                KakaoTVPlayerPresenter.this.hideNetworkLoading();
                Preference.INSTANCE.setUuid$kakaotv_player_release(katzReady0.getUuid());
                KakaoTVPlayerPresenter.this.linkId = katzReady0.getLinkId();
                KakaoTVPlayerPresenter.this.tid = katzReady0.getTid();
                KatzPct katzPct0 = katzReady0.getPct();
                String s = null;
                KakaoTVPlayerPresenter.this.pctTrackingDelegate.setUrl((katzPct0 == null ? null : katzPct0.getUrl()));
                KakaoTVPlayerPresenter.this.showCover();
                KakaoTVPlayerPresenter.this.loadMetadata(katzReady0.getMetaUrl());
                KatzPit katzPit0 = katzReady0.getPit();
                if(katzPit0 != null) {
                    s = katzPit0.getUrl();
                }
                Tracker.INSTANCE.send(s);
            }
        };
        com.kakao.tv.player.view.KakaoTVPlayerPresenter.loadReadyVideoData.2 kakaoTVPlayerPresenter$loadReadyVideoData$20 = new U7.l() {
            {
                super(1, kakaoTVPlayerPresenter0, KakaoTVPlayerPresenter.class, "onFailToLoadVideoData", "onFailToLoadVideoData(Ljava/lang/Throwable;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                A.checkNotNullParameter(throwable0, "p1");
                ((KakaoTVPlayerPresenter)this.receiver).onFailToLoadVideoData(throwable0);
            }
        };
        this.katzProvider.requestReady(videoRequest0, s, s1, this.appId, s2, s3, kakaoTVPlayerPresenter$loadReadyVideoData$10, kakaoTVPlayerPresenter$loadReadyVideoData$20);
    }

    private final void loadRecommendedVideoList() {
        if(this.isVodVideo()) {
            this.showNetworkLoading();
            String s = this.linkId;
            String s1 = this.section;
            String s2 = Preference.INSTANCE.getUuid();
            String s3 = this.getAuthToken();
            com.kakao.tv.player.view.KakaoTVPlayerPresenter.loadRecommendedVideoList.1 kakaoTVPlayerPresenter$loadRecommendedVideoList$10 = new U7.l() {
                {
                    KakaoTVPlayerPresenter.this = kakaoTVPlayerPresenter0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((RelateClipLinks)object0));
                    return L.INSTANCE;
                }

                public final void invoke(RelateClipLinks relateClipLinks0) {
                    A.checkNotNullParameter(relateClipLinks0, "it");
                    KakaoTVPlayerPresenter.this.hideNetworkLoading();
                    InternalLiveData internalLiveData0 = KakaoTVPlayerPresenter.this.getFinishedViewModel().getRecommendedVideoList();
                    List list0 = relateClipLinks0.getList();
                    if(list0 == null) {
                        list0 = h0.emptyList();
                    }
                    internalLiveData0.setValue$kakaotv_player_release(list0);
                    KakaoTVPlayerPresenter.this.updateRecommendedListVisibleState();
                }
            };
            com.kakao.tv.player.view.KakaoTVPlayerPresenter.loadRecommendedVideoList.2 kakaoTVPlayerPresenter$loadRecommendedVideoList$20 = new U7.l() {
                {
                    KakaoTVPlayerPresenter.this = kakaoTVPlayerPresenter0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Throwable)object0));
                    return L.INSTANCE;
                }

                public final void invoke(Throwable throwable0) {
                    A.checkNotNullParameter(throwable0, "it");
                    PlayerLog.e(throwable0);
                    KakaoTVPlayerPresenter.this.hideNetworkLoading();
                }
            };
            this.newKlimtProvider.loadRelatedClipLinks(s, this.appId, s1, s2, s3, kakaoTVPlayerPresenter$loadRecommendedVideoList$10, kakaoTVPlayerPresenter$loadRecommendedVideoList$20);
            return;
        }
        if(this.isLiveVideo()) {
            this.showNetworkLoading();
            String s4 = this.linkId;
            String s5 = this.section;
            String s6 = Preference.INSTANCE.getUuid();
            String s7 = this.getAuthToken();
            com.kakao.tv.player.view.KakaoTVPlayerPresenter.loadRecommendedVideoList.3 kakaoTVPlayerPresenter$loadRecommendedVideoList$30 = new U7.l() {
                {
                    KakaoTVPlayerPresenter.this = kakaoTVPlayerPresenter0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((RelateClipLinks)object0));
                    return L.INSTANCE;
                }

                public final void invoke(RelateClipLinks relateClipLinks0) {
                    A.checkNotNullParameter(relateClipLinks0, "it");
                    KakaoTVPlayerPresenter.this.hideNetworkLoading();
                    InternalLiveData internalLiveData0 = KakaoTVPlayerPresenter.this.getFinishedViewModel().getRecommendedVideoList();
                    List list0 = relateClipLinks0.getList();
                    if(list0 == null) {
                        list0 = h0.emptyList();
                    }
                    internalLiveData0.setValue$kakaotv_player_release(list0);
                    KakaoTVPlayerPresenter.this.updateRecommendedListVisibleState();
                }
            };
            com.kakao.tv.player.view.KakaoTVPlayerPresenter.loadRecommendedVideoList.4 kakaoTVPlayerPresenter$loadRecommendedVideoList$40 = new U7.l() {
                {
                    KakaoTVPlayerPresenter.this = kakaoTVPlayerPresenter0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Throwable)object0));
                    return L.INSTANCE;
                }

                public final void invoke(Throwable throwable0) {
                    A.checkNotNullParameter(throwable0, "it");
                    PlayerLog.e(throwable0);
                    KakaoTVPlayerPresenter.this.hideNetworkLoading();
                }
            };
            this.newKlimtProvider.loadRecommendedClipLinks(s4, this.appId, s5, s6, s7, kakaoTVPlayerPresenter$loadRecommendedVideoList$30, kakaoTVPlayerPresenter$loadRecommendedVideoList$40);
        }
    }

    private final void loadVideo(VideoMeta videoMeta0, float f) {
        String s = videoMeta0.getUrl();
        if(s == null) {
            s = "";
        }
        if(s.length() == 0) {
            if(NetworkUtils.Companion.isError(this.context)) {
                this.showNetworkError();
                return;
            }
            this.showDefaultError();
            return;
        }
        this.showNetworkLoading();
        if(this.playerManager.getPlayer() == null) {
            this.initPlayer();
        }
        this.playerManager.setUseCache(false);
        Uri uri0 = Uri.parse(s);
        List list0 = this.cdnCookieManager.getCookie(s);
        VideoProfile videoProfile0 = this.getCurrentVideoProfile();
        this.playerManager.setTargetVideoProfile(videoProfile0);
        this.playerManager.setDrmInfo(videoMeta0.getDrmInfo());
        Map map0 = F0.mapOf(t.to("Cookie", s0.joinToString$default(list0, ";", null, null, 0, null, null, 62, null)));
        A.checkNotNullExpressionValue(uri0, "uri");
        this.playerManager.setDataSource(map0, new Uri[]{uri0});
        this.playerManager.setSpeed(f);
        if(this.playWhenReady) {
            this.playerManager.start();
        }
        else {
            BasePlayerManager.pause$default(this.playerManager, false, 1, null);
        }
        SimplePlayerListener simplePlayerListener0 = this.playerListener;
        if(simplePlayerListener0 != null) {
            simplePlayerListener0.onPlayerState(1);
        }
        if(!this.isAdPlaying && !this.isIntroPlaying) {
            long v = this.contentsStartPosition;
            if(v > 0L) {
                KakaoTVPlayerPresenter.seekTo$default(this, v, false, 2, null);
                this.contentsStartPosition = 0L;
            }
        }
    }

    private final void loadVideo(String s, float f) {
        this.loadVideo(new VideoMeta(s, null), f);
    }

    public static void loadVideo$default(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0, VideoMeta videoMeta0, float f, int v, Object object0) {
        if((v & 2) != 0) {
            f = 1.0f;
        }
        kakaoTVPlayerPresenter0.loadVideo(videoMeta0, f);
    }

    public static void loadVideo$default(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0, String s, float f, int v, Object object0) {
        if((v & 2) != 0) {
            f = 1.0f;
        }
        kakaoTVPlayerPresenter0.loadVideo(s, f);
    }

    private final void loadVideoFromDataAlert() {
        ++this.mobileDataAlertCount;
        this.clearAutoPlayFlag$kakaotv_player_release();
        if(this.mediaRawData == null) {
            this.loadPlayVideoData();
            return;
        }
        this.playWhenReady = true;
        this.loadAdVideoOrContentsVideo();
    }

    public final void loadVideoRequest(VideoRequest videoRequest0) {
        A.checkNotNullParameter(videoRequest0, "videoRequest");
        switch(KakaoTVPlayerPresenter.WhenMappings.$EnumSwitchMapping$0[videoRequest0.getType().ordinal()]) {
            case 1: 
            case 2: {
                this.loadReadyNPlayVideoData$kakaotv_player_release(videoRequest0);
                return;
            }
            case 3: {
                this.onInvalidVideoRequest$kakaotv_player_release();
            }
        }
    }

    private final void logActionRegacy(ServerLog serverLog0) {
        ActionCode logListener$ActionCode0 = serverLog0.getActionCode();
        if(logListener$ActionCode0 != null) {
            switch(KakaoTVPlayerPresenter.WhenMappings.$EnumSwitchMapping$2[logListener$ActionCode0.ordinal()]) {
                case 1: 
                case 2: 
                case 3: 
                case 4: {
                    LogListener logListener1 = this.logListener;
                    if(logListener1 != null) {
                        logListener1.logAction(logListener$ActionCode0);
                    }
                    break;
                }
                case 5: {
                    LogListener logListener0 = this.logListener;
                    if(logListener0 != null) {
                        logListener0.logVideoPlayTime(logListener$ActionCode0, serverLog0.getVideoType(), serverLog0.getPlayTimeMs(), ScreenMode.NORMAL);
                        return;
                    }
                    break;
                }
            }
        }
    }

    private final void notifyClipMetaData(ClipMetaData clipMetaData0) {
        PlayerLog.d(("notifyClipMetaData::" + clipMetaData0.getTitle()), new Object[0]);
        SimplePlayerListener simplePlayerListener0 = this.playerListener;
        if(simplePlayerListener0 != null) {
            simplePlayerListener0.onNotifyClipMetaData(clipMetaData0);
        }
        this.updateDebugText();
    }

    private final void notifyLiveMetaData(LiveMetaData liveMetaData0) {
        PlayerLog.d(("notifyLiveMetaData::" + liveMetaData0.getTitle()), new Object[0]);
        this.controllerViewModel.getLiveMetadata().setValue$kakaotv_player_release(liveMetaData0);
        SimplePlayerListener simplePlayerListener0 = this.playerListener;
        if(simplePlayerListener0 != null) {
            simplePlayerListener0.onNotifyLiveMetaData(liveMetaData0);
        }
        this.updateDebugText();
    }

    public final void onBackground$kakaotv_player_release() {
        this.isBackgroundState = true;
        this.pause();
        KTVPlayerPresenterEventListener kTVPlayerPresenterEventListener0 = this.eventListener;
        if(kTVPlayerPresenterEventListener0 != null) {
            kTVPlayerPresenterEventListener0.onPauseBySystem();
        }
    }

    private final void onChangeVideoQualityByUser(VideoQuality videoQuality0) {
        SimplePlayerListener simplePlayerListener0 = this.playerListener;
        if(simplePlayerListener0 != null) {
            simplePlayerListener0.onChangeVideoProfileByUser(videoQuality0.getVideoProfile());
        }
        this.qoeTrackingDelegate.onChangeVideoProfileByUser(videoQuality0.getName());
        Preference.INSTANCE.setVideoProfile$kakaotv_player_release(videoQuality0.getVideoProfile());
    }

    @Override  // com.kakao.tv.player.listener.PlayerManagerListener
    public void onChangedSubtitleList(List list0) {
        A.checkNotNullParameter(list0, "subtitleList");
        if(!list0.isEmpty()) {
            ArrayList arrayList0 = new ArrayList();
            ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
            for(Object object0: list0) {
                arrayList1.add(new Subtitle(ConvertUtils.INSTANCE.getLanguageText(this.context, ((String)object0)), ((String)object0), A.areEqual(((String)object0), this.preferSubtitleLanguageCode)));
            }
            arrayList0.addAll(arrayList1);
            String s = this.context.getString(string.subtitle_language_off_item);
            A.checkNotNullExpressionValue(s, "context.getString(R.stri…btitle_language_off_item)");
            arrayList0.add(new Subtitle(s, "off", !list0.contains(this.preferSubtitleLanguageCode)));
            this.playerViewModel.getSubtitleList().setValue$kakaotv_player_release(arrayList0);
            return;
        }
        this.playerViewModel.getSubtitleList().setValue$kakaotv_player_release(null);
    }

    @Override  // com.kakao.tv.player.listener.PlayerManagerListener
    public void onChangedVideoTrackList(List list0) {
        A.checkNotNullParameter(list0, "videoTrackList");
        PlayerLog.i(list0.toString(), new Object[0]);
        this.checkAndResolveCurrentVideoProfile(list0);
        this.updateOutputList();
    }

    public final void onClickAdMoreForTracking$kakaotv_player_release() {
        this.getAdManager().onClickAdMoreForTracking();
    }

    public final void onClickAdSkip$kakaotv_player_release() {
        this.getAdManager().onClickSkipAdVideo();
    }

    public final void onClickAdTextBannerForTracking$kakaotv_player_release() {
        this.getAdManager().onClickAdTextBannerForTracking();
    }

    public final void onClickCoverPlayButton$kakaotv_player_release() {
        if(this.getNeedCheck3G4G()) {
            this.showMobileDataAlert();
            return;
        }
        this.play();
    }

    public final void onClickDataAlertDismiss$kakaotv_player_release() {
        this.showCover();
    }

    public final void onClickDataAlertNever$kakaotv_player_release() {
        this.loadVideoFromDataAlert();
        Preference.INSTANCE.setUseMobileData$kakaotv_player_release(true);
    }

    public final void onClickDataAlertOk$kakaotv_player_release() {
        this.loadVideoFromDataAlert();
    }

    public final void onClickUnMuteForTracking$kakaotv_player_release() {
        if(this.isAdPlaying) {
            this.getAdManager().onClickAdUnMuteForTracking();
        }
    }

    @Override  // com.kakao.tv.player.listener.PlayerManagerListener
    public void onCompletion() {
        this.toastViewModel.removeToastMessage();
        this.tabSeekingViewModel.removeSeekingMessage();
        KTVMediaRawData kTVMediaRawData0 = this.mediaRawData;
        if(this.isIntroPlaying && kTVMediaRawData0 != null) {
            this.isIntroPlaying = false;
            VideoMeta videoMeta0 = kTVMediaRawData0.getDashMeta();
            if(videoMeta0 == null) {
                videoMeta0 = kTVMediaRawData0.getVideoMeta();
            }
            KakaoTVPlayerPresenter.loadVideo$default(this, videoMeta0, 0.0f, 2, null);
            return;
        }
        if(this.isAdPlaying) {
            this.getAdManager().onAdVideoCompleted();
            return;
        }
        this.ratingViewModel.stopDisplay();
        this.getAdManager().onContentsVideoCompleted();
    }

    private final void onCompletionInternal() {
        this.releasePlayer();
        KTVMediaRawData kTVMediaRawData0 = this.mediaRawData;
        if(kTVMediaRawData0 != null) {
            kTVMediaRawData0.setResumeOffset(0L);
        }
        this.logActionRegacy(new ServerLog(ActionCode.PLAY_TIME, this.videoType, this.runningTimeMilliseconds));
        if(!this.getHasPurchaseData() && this.isVodVideo() && this.playerSettings.getCompletionMode() == CompletionMode.CLEAR) {
            this.showCover();
        }
        else if(this.getHasPurchaseData()) {
            this.showFinishView(Purchase.INSTANCE);
        }
        else if(this.isLiveVideo()) {
            this.showLiveFinishView(false);
        }
        else {
            this.showFinishView(Clip.INSTANCE);
        }
        SimplePlayerListener simplePlayerListener0 = this.playerListener;
        if(simplePlayerListener0 != null) {
            simplePlayerListener0.onCompletion();
        }
        this.pvtTrackingDelegate.complete();
    }

    public final void onControllerHide$kakaotv_player_release() {
        for(Object object0: this.controllerObservers) {
            ((ControllerObserver)object0).onHide();
        }
    }

    public final void onControllerShow$kakaotv_player_release() {
        for(Object object0: this.controllerObservers) {
            ((ControllerObserver)object0).onShow();
        }
    }

    private final void onFailToLoadVideoData(Throwable throwable0) {
        PlayerLog.e(throwable0);
        this.hideNetworkLoading();
        this.clearAutoPlayFlag$kakaotv_player_release();
        this.parsingErrorException(throwable0);
    }

    public final void onForeground$kakaotv_player_release(boolean z) {
        PlayerView playerView0 = this.playerView;
        if(playerView0 != null) {
            playerView0.setPlayer(this.playerManager.getPlayer());
        }
        this.isBackgroundState = false;
        if(this.isVideoView()) {
            if(this.playerSettings.getPlayerType() == PlayerType.FEED && Build.VERSION.SDK_INT <= 28) {
                Boolean boolean0 = Boolean.valueOf(!this.isPlaying());
                this.playerViewModel.isVisibleCoverImage().setValue$kakaotv_player_release(boolean0);
            }
            if(z) {
                this.play();
            }
        }
    }

    public final void onInvalidVideoRequest$kakaotv_player_release() {
        String s = this.context.getString(string.kakaotv_error_invalid_url);
        A.checkNotNullExpressionValue(s, "context.getString(R.stri…akaotv_error_invalid_url)");
        KakaoTVPlayerPresenter.showError$default(this, 1, s, null, null, 12, null);
    }

    @Override  // com.kakao.tv.player.listener.PlayerManagerListener
    public void onMediaTime(long v, long v1, long v2) {
        SimplePlayerListener simplePlayerListener0 = this.playerListener;
        if(simplePlayerListener0 != null) {
            simplePlayerListener0.onMediaTime(v, v1, v2);
        }
        this.controllerViewModel.getVideoProgressData().setValue$kakaotv_player_release(new VideoProgressData(v, v1, v2));
        if(this.isAdPlaying) {
            this.getAdManager().onAdVideoMediaTime(v, v2);
        }
        else if(!this.isIntroPlaying) {
            long v3 = this.runningTimeMilliseconds + 500L;
            this.runningTimeMilliseconds = v3;
            this.pvtTrackingDelegate.playing(TimeUtil.msToSec(v3), TimeUtil.msToSec(v), this.isMute, this.playerViewSize, this.surfaceSize, this.screenMode, this.section);
            this.adViewModel.onMediaTime$kakaotv_player_release(this.runningTimeMilliseconds, v, v2);
            KTVAdManager.onContentsVideoMediaTime$default(this.getAdManager(), v, v2, 0L, 4, null);
        }
        this.updateDebugText();
    }

    @Override  // com.kakao.tv.player.listener.PlayerManagerListener
    public void onPlayerError(ExoPlaybackException exoPlaybackException0, int v) {
        if(ExoPlayerManager.Companion.isBehindLiveWindow(exoPlaybackException0)) {
            this.initPlayer();
            this.playerManager.rerty();
            return;
        }
        this.hideNetworkLoading();
        this.releasePlayer();
        SimplePlayerListener simplePlayerListener0 = this.playerListener;
        if(simplePlayerListener0 != null) {
            simplePlayerListener0.onMediaPlayerError((exoPlaybackException0 == null ? 2 : exoPlaybackException0.type), v);
        }
        this.ratingViewModel.stopDisplay();
        if(NetworkUtils.Companion.isError(this.context)) {
            this.showNetworkError();
            return;
        }
        if(this.isAdPlaying) {
            if(exoPlaybackException0 == null || exoPlaybackException0.type != 0) {
                this.getAdManager().onAdVideoError("400");
            }
            else {
                this.getAdManager().onAdVideoError("401");
            }
            if(this.mediaRawData != null && this.mediaRawData.getSkipOnErrorOfAdContents()) {
                this.getAdManager().skipAdVideoOnError();
                return;
            }
            String s = this.context.getString(string.kakaotv_error_ad_contents);
            A.checkNotNullExpressionValue(s, "context.getString(R.stri…akaotv_error_ad_contents)");
            KakaoTVPlayerPresenter.showError$default(this, 1, s, null, null, 12, null);
            return;
        }
        this.showDefaultError();
    }

    @Override  // com.kakao.tv.player.listener.PlayerManagerListener
    public void onPrepared() {
        if(this.playWhenReady != this.playerManager.isPlaying()) {
            if(this.playWhenReady) {
                this.playerManager.start();
            }
            else {
                BasePlayerManager.pause$default(this.playerManager, false, 1, null);
            }
        }
        Boolean boolean0 = Boolean.valueOf(this.isPlaying());
        this.controllerViewModel.isPlaying().setValue$kakaotv_player_release(boolean0);
        VideoProgressData videoProgressData0 = new VideoProgressData(this.getCurrentPosition(), this.getBufferedPosition(), this.getDuration());
        this.controllerViewModel.getVideoProgressData().setValue$kakaotv_player_release(videoProgressData0);
        if(this.isAdPlaying) {
            this.getAdManager().onStartAdVideoForTracking();
        }
        else if(!this.isIntroPlaying) {
            long v = this.playerManager.getCurrentPosition();
            this.ratingViewModel.onContentsPrepared(v);
            this.pvtTrackingDelegate.start();
        }
        this.showVideoView();
        this.hideNetworkLoading();
        SimplePlayerListener simplePlayerListener0 = this.playerListener;
        if(simplePlayerListener0 != null) {
            simplePlayerListener0.onPrepared();
        }
        SimplePlayerListener simplePlayerListener1 = this.playerListener;
        if(simplePlayerListener1 != null) {
            simplePlayerListener1.onPlayerState(2);
        }
        if(this.isPlaying()) {
            this.requestAudioFocus$kakaotv_player_release();
            this.adViewModel.onMediaResumed$kakaotv_player_release();
            SimplePlayerListener simplePlayerListener2 = this.playerListener;
            if(simplePlayerListener2 != null) {
                simplePlayerListener2.onPlay();
            }
            SimplePlayerListener simplePlayerListener3 = this.playerListener;
            if(simplePlayerListener3 != null) {
                simplePlayerListener3.onPlayerState(3);
            }
            this.logActionRegacy(new ServerLog(ActionCode.PLAY_START, null, 0L, 6, null));
        }
    }

    @Override  // com.kakao.tv.player.listener.PlayerManagerListener
    public void onRenderedFirstFrame() {
        if(this.isAdPlaying) {
            this.getAdManager().onImpressionAdForTracking(this.getDuration());
        }
        SimplePlayerListener simplePlayerListener0 = this.playerListener;
        if(simplePlayerListener0 != null) {
            simplePlayerListener0.onRenderedFirstFrame();
        }
    }

    @Override  // com.kakao.tv.player.listener.PlayerManagerListener
    public void onStartBuffering() {
        this.showNetworkLoading();
    }

    @Override  // com.kakao.tv.player.listener.OnTimerTaskListener
    public void onStartTimerTask() {
        this.onStopTimerTask();
        if(!this.isAdPlaying && this.isLiveVideo()) {
            DynamicTimerTask dynamicTimerTask0 = new DynamicTimerTask(new Runnable() {
                {
                    KakaoTVPlayerPresenter.this = kakaoTVPlayerPresenter0;
                    super();
                }

                @Override
                public final void run() {
                    KakaoTVPlayerPresenter.this.loadLiveMetaData$kakaotv_player_release(com.kakao.tv.player.view.KakaoTVPlayerPresenter.onStartTimerTask.1.1.INSTANCE);

                    @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\b\u0010\u0001\u001A\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/kakao/tv/player/models/metadata/LiveMetaData;", "it", "Lkotlin/L;", "invoke", "(Lcom/kakao/tv/player/models/metadata/LiveMetaData;)V", "<anonymous>"}, k = 3, mv = {1, 4, 1})
                    final class com.kakao.tv.player.view.KakaoTVPlayerPresenter.onStartTimerTask.1.1 extends Lambda implements U7.l {
                        public static final com.kakao.tv.player.view.KakaoTVPlayerPresenter.onStartTimerTask.1.1 INSTANCE;

                        static {
                            com.kakao.tv.player.view.KakaoTVPlayerPresenter.onStartTimerTask.1.1.INSTANCE = new com.kakao.tv.player.view.KakaoTVPlayerPresenter.onStartTimerTask.1.1();
                        }

                        public com.kakao.tv.player.view.KakaoTVPlayerPresenter.onStartTimerTask.1.1() {
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((LiveMetaData)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(LiveMetaData liveMetaData0) {
                        }
                    }

                }
            });
            dynamicTimerTask0.runNow();
            this.dynamicTimerTask = dynamicTimerTask0;
        }
    }

    @Override  // com.kakao.tv.player.listener.PlayerManagerListener
    public void onStopBuffering() {
        this.hideNetworkLoading();
    }

    @Override  // com.kakao.tv.player.listener.OnTimerTaskListener
    public void onStopTimerTask() {
        DynamicTimerTask dynamicTimerTask0 = this.dynamicTimerTask;
        if(dynamicTimerTask0 != null) {
            dynamicTimerTask0.release();
            this.dynamicTimerTask = null;
        }
    }

    @Override  // com.kakao.tv.player.listener.PlayerManagerListener
    public void onUpdateDebugText(long v, long v1) {
    }

    private final void onUpdateMediaData() {
        this.playerViewModel.getThumbnailImage().setValue$kakaotv_player_release(this.mediaData.getThumbnail());
        this.commonViewModel.getTitle().setValue$kakaotv_player_release(this.mediaData.getTitle());
        this.commonViewModel.getCoverThumbnailUrl().setValue$kakaotv_player_release(this.mediaData.getCoverThumbnail());
        InternalLiveData internalLiveData0 = this.controllerViewModel.isTough();
        KTVMediaData kTVMediaData0 = this.mediaData;
        String s = null;
        if(!(kTVMediaData0 instanceof Live)) {
            kTVMediaData0 = null;
        }
        internalLiveData0.setValue$kakaotv_player_release((((Live)kTVMediaData0) == null ? null : Boolean.valueOf(((Live)kTVMediaData0).isTough())));
        KTVMediaData kTVMediaData1 = this.mediaData instanceof Vod ? this.mediaData : null;
        this.controllerViewModel.isLiveReplay().setValue$kakaotv_player_release((((Vod)kTVMediaData1) == null ? null : Boolean.valueOf(((Vod)kTVMediaData1).isLiveReplay())));
        KTVMediaData kTVMediaData2 = this.mediaData instanceof Vod ? this.mediaData : null;
        this.coverViewModel.getDuration().setValue$kakaotv_player_release((((Vod)kTVMediaData2) == null ? null : ((Vod)kTVMediaData2).getDuration()));
        KTVChannelData kTVChannelData0 = this.mediaData.getChannelData();
        boolean z = false;
        this.controllerViewModel.isPlusFriend().setValue$kakaotv_player_release(Boolean.valueOf((kTVChannelData0 == null ? false : kTVChannelData0.isPlusFriend())));
        InternalLiveData internalLiveData1 = this.controllerViewModel.isVisiblePlusFriendButton();
        if(this.playerSettings.isShowPlusFriendButton()) {
            KTVChannelData kTVChannelData1 = this.mediaData.getChannelData();
            if(kTVChannelData1 != null && kTVChannelData1.getHasPlusFriend()) {
                String s1 = this.getAuthToken();
                if(s1 != null && s1.length() != 0) {
                    z = true;
                }
            }
        }
        internalLiveData1.setValue$kakaotv_player_release(Boolean.valueOf(z));
        KTVChannelData kTVChannelData2 = this.mediaData.getChannelData();
        this.controllerViewModel.getPlusFriendName().setValue$kakaotv_player_release((kTVChannelData2 == null ? null : kTVChannelData2.getPlusFriendName()));
        InternalLiveData internalLiveData2 = this.controllerViewModel.getPlusFriendThumbnail();
        KTVChannelData kTVChannelData3 = this.mediaData.getChannelData();
        if(kTVChannelData3 != null) {
            s = kTVChannelData3.getPlusFriendImage();
        }
        internalLiveData2.setValue$kakaotv_player_release(s);
        this.ratingViewModel.setRatingData(this.mediaData.getRatingData$kakaotv_player_release());
        this.updateOutputList();
    }

    @Override  // com.kakao.tv.player.listener.PlayerManagerListener
    public void onVideoSizeChanged(int v, int v1, int v2, float f) {
        SimplePlayerListener simplePlayerListener0 = this.playerListener;
        if(simplePlayerListener0 != null) {
            simplePlayerListener0.onVideoSizeChanged(v, v1, v2, f);
        }
    }

    private final void parsingErrorException(Throwable throwable0) {
        if(NetworkUtils.Companion.isError(this.context)) {
            this.showNetworkError();
            return;
        }
        if(throwable0 instanceof SocketTimeoutException) {
            this.handleSocketTimeoutException(((SocketTimeoutException)throwable0));
            return;
        }
        if(throwable0 instanceof KatzException) {
            this.handleKatzException(((KatzException)throwable0));
            return;
        }
        this.showDefaultError();
    }

    public final void pause() {
        this.playWhenReady = false;
        if(!this.isVideoView()) {
            return;
        }
        this.abandonAudioFocus$kakaotv_player_release();
        this.playerManager.pause(this.isBackgroundState);
        this.controllerViewModel.isPlaying().setValue$kakaotv_player_release(Boolean.FALSE);
        this.controllerViewModel.getContentDescription().setValue$kakaotv_player_release(this.context.getString((this.isAdPlaying ? string.content_description_ad_controller_pause : string.content_description_pause)));
        SimplePlayerListener simplePlayerListener0 = this.playerListener;
        if(simplePlayerListener0 != null) {
            simplePlayerListener0.onPause();
        }
        SimplePlayerListener simplePlayerListener1 = this.playerListener;
        if(simplePlayerListener1 != null) {
            simplePlayerListener1.onPlayerState(4);
        }
        if(this.isAdPlaying) {
            this.getAdManager().onPauseAdVideoForTracking();
        }
        this.adViewModel.onMediaPaused$kakaotv_player_release();
        this.updateDebugText();
    }

    public final void pauseOrCoverView$kakaotv_player_release() {
        if(this.isAdPlaying || this.isVodVideo()) {
            this.pause();
        }
        else if(this.isLiveVideo()) {
            this.releasePlayer();
            this.showCover();
        }
    }

    public final void play() {
        this.playWhenReady = true;
        if(!this.isCoverView() && !this.isVideoView()) {
            return;
        }
        if(this.isPlaying()) {
            return;
        }
        if(this.isVideoView()) {
            this.playerViewModel.isVisibleCoverImage().setValue$kakaotv_player_release(Boolean.FALSE);
            this.playerManager.start();
            this.adViewModel.onMediaResumed$kakaotv_player_release();
            SimplePlayerListener simplePlayerListener0 = this.playerListener;
            if(simplePlayerListener0 != null) {
                simplePlayerListener0.onPlay();
            }
            SimplePlayerListener simplePlayerListener1 = this.playerListener;
            if(simplePlayerListener1 != null) {
                simplePlayerListener1.onPlayerState(3);
            }
            if(this.isLiveVideo() && !this.isAdPlaying) {
                this.seekToLivePosition();
            }
            if(this.isAdPlaying) {
                this.getAdManager().onResumeAdVideoForTracking();
            }
        }
        else if(this.mediaRawData != null) {
            this.loadAdVideoOrContentsVideo();
        }
        else if(this.tid == null || this.tid.length() == 0) {
            this.loadCurrentVideoRequest$kakaotv_player_release();
        }
        else {
            this.loadPlayVideoData();
        }
        this.requestAudioFocus$kakaotv_player_release();
        this.controllerViewModel.isPlaying().setValue$kakaotv_player_release(Boolean.TRUE);
        this.controllerViewModel.getContentDescription().setValue$kakaotv_player_release(this.context.getString((this.isAdPlaying ? string.content_description_ad_controller_playing : string.content_description_start)));
        this.updateDebugText();
    }

    public final void postAddPlusFriendChannels$kakaotv_player_release(U7.a a0, U7.l l0) {
        A.checkNotNullParameter(a0, "onSuccess");
        A.checkNotNullParameter(l0, "onFail");
        KTVChannelData kTVChannelData0 = this.mediaData.getChannelData();
        if(kTVChannelData0 != null) {
            Long long0 = kTVChannelData0.getChannelId();
            if(long0 != null) {
                String s = this.getAuthToken();
                com.kakao.tv.player.view.KakaoTVPlayerPresenter.postAddPlusFriendChannels.1 kakaoTVPlayerPresenter$postAddPlusFriendChannels$10 = new U7.l(a0) {
                    final U7.a $onSuccess;

                    {
                        KakaoTVPlayerPresenter.this = kakaoTVPlayerPresenter0;
                        this.$onSuccess = a0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((Response)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(Response response0) {
                        A.checkNotNullParameter(response0, "it");
                        KakaoTVPlayerPresenter kakaoTVPlayerPresenter0 = KakaoTVPlayerPresenter.this;
                        KTVMediaData kTVMediaData0 = kakaoTVPlayerPresenter0.getMediaData();
                        KTVChannelData kTVChannelData0 = kTVMediaData0.getChannelData();
                        if(kTVChannelData0 != null) {
                            kTVChannelData0.setPlusFriend(true);
                        }
                        kakaoTVPlayerPresenter0.setMediaData(kTVMediaData0);
                        this.$onSuccess.invoke();
                    }
                };
                this.newKlimtProvider.postAddPlusFriendChannels(((long)long0), s, kakaoTVPlayerPresenter$postAddPlusFriendChannels$10, l0);
            }
        }
    }

    public final void release(boolean z) {
        if(this.isVodVideo()) {
            this.contentsStartPosition = z ? this.getCurrentPosition() : 0L;
        }
        this.getAdManager().clear();
        this.katzProvider.cancelAll();
        this.newKlimtProvider.cancelAll();
        this.trackingProvider.cancelAll();
        this.releasePlayer();
        this.hideNetworkLoading();
    }

    private final void releasePlayer() {
        if(this.playerManager.getPlayer() != null) {
            this.pvtTrackingDelegate.endPlaying(this.runningTimeMilliseconds);
        }
        this.playerManager.release();
        PlayerView playerView0 = this.playerView;
        if(playerView0 != null) {
            playerView0.setPlayer(null);
        }
        this.abandonAudioFocus$kakaotv_player_release();
        this.controllerViewModel.isPlaying().setValue$kakaotv_player_release(Boolean.FALSE);
    }

    public final void replay() {
        VideoRequest videoRequest0 = this.videoRequest;
        if(videoRequest0 != null && this.isVodVideo()) {
            this.loadVideoRequest(new Builder(videoRequest0).replay$kakaotv_player_release().profile(this.getCurrentVideoProfile()).startPosition(0).build());
            return;
        }
        this.showDefaultError();
    }

    public final void requestAudioFocus$kakaotv_player_release() {
        if(!this.isMute && this.isPlaying()) {
            h.requestAudioFocus(this.audioManager, this.audioFocusRequest);
        }
    }

    private final void resetRequestData(VideoRequest videoRequest0) {
        VideoType videoType0;
        String s;
        if(videoRequest0 == null) {
            s = "";
        }
        else {
            s = videoRequest0.getLinkId();
            if(s == null) {
                s = "";
            }
        }
        this.linkId = s;
        if(videoRequest0 == null) {
            videoType0 = VideoType.INVALID;
        }
        else {
            videoType0 = videoRequest0.getType();
            if(videoType0 == null) {
                videoType0 = VideoType.INVALID;
            }
        }
        this.videoType = videoType0;
        this.setMediaData(com.kakao.tv.player.view.data.KTVMediaData.None.INSTANCE);
        this.setMediaRawData(null);
        this.requestedPlay = false;
        this.cdnCookieManager.clear();
        this.videoRequest = videoRequest0;
        this.updateDebugText();
        this.resetVideoData();
        this.trackingProvider.cancelAll();
        this.releasePlayer();
        this.pctTrackingDelegate.clear();
        this.qoeTrackingDelegate.clear();
    }

    private final void resetVideoData() {
        this.isAdPlaying = false;
        this.isZoomMode = false;
        this.runningTimeMilliseconds = 0L;
        this.setAdBanner(null);
        for(Object object0: this.viewModels) {
            ((KTVViewModel)object0).clear$kakaotv_player_release();
        }
        KakaoTVPlayerPresenter.showNoneView$default(this, false, 1, null);
        this.updateDebugText();
    }

    public final void seekTo(long v, boolean z) {
        if(this.playerManager.getPlayer() != null && !this.isAdPlaying && !this.isIntroPlaying) {
            this.playerViewModel.isVisibleCoverImage().setValue$kakaotv_player_release(Boolean.FALSE);
            if(this.isLiveVideo()) {
                this.seekToLivePosition();
                return;
            }
            if(z) {
                this.qoeTrackingDelegate.onStartSeekByUser();
                if(this.playerManager.isPlaying()) {
                    this.getAdManager().setCurrentContentSeeking(v, this.getDuration());
                }
                else {
                    this.getAdManager().setCurrentContentSeekingFromUser();
                }
                long v1 = this.getDuration();
                this.adViewModel.onSeeking$kakaotv_player_release(v, v1);
            }
            long v2 = Math.min(this.getDuration() - 500L, v);
            VideoProgressData videoProgressData0 = new VideoProgressData(v2, this.getBufferedPosition(), this.getDuration());
            this.controllerViewModel.getVideoProgressData().setValue$kakaotv_player_release(videoProgressData0);
            this.playerManager.seekTo(v2);
            this.updateDebugText();
        }
    }

    public static void seekTo$default(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0, long v, boolean z, int v1, Object object0) {
        if((v1 & 2) != 0) {
            z = false;
        }
        kakaoTVPlayerPresenter0.seekTo(v, z);
    }

    private final void seekToLivePosition() {
        if(this.playerManager.getCurrentPosition() < -6000L) {
            this.playerManager.seekTo(4000L);
            this.updateDebugText();
        }
    }

    public final void sendAdTracking$kakaotv_player_release(String s, List list0) {
        A.checkNotNullParameter(s, "prefix");
        this.trackingProvider.sendAdTracking(s, list0);
    }

    public final void sendPCTLoggingAction$kakaotv_player_release(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "action");
        this.pctTrackingDelegate.send(s, s1, s2);
    }

    public static void sendPCTLoggingAction$kakaotv_player_release$default(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0, String s, String s1, String s2, int v, Object object0) {
        if((v & 2) != 0) {
            s1 = null;
        }
        if((v & 4) != 0) {
            s2 = null;
        }
        kakaoTVPlayerPresenter0.sendPCTLoggingAction$kakaotv_player_release(s, s1, s2);
    }

    public final void sendSeekingLog(boolean z) {
        KakaoTVPlayerPresenter.sendPCTLoggingAction$kakaotv_player_release$default(this, "10s_seeking", (z ? "forward" : "backward"), null, 4, null);
    }

    public final void sendTracking$kakaotv_player_release(String s, String s1) {
        A.checkNotNullParameter(s, "prefix");
        A.checkNotNullParameter(s1, "url");
        this.trackingProvider.sendTracking(s, s1);
    }

    private final void setAdBanner(ADBanner aDBanner0) {
        this.adViewModel.setAdBanner$kakaotv_player_release(aDBanner0);
        this.adBanner = aDBanner0;
    }

    public final void setAudioFocusChangeDelegate(KakaoTVAudioFocusChangeDelegate kakaoTVAudioFocusChangeDelegate0) {
        this.audioFocusChangeDelegate = kakaoTVAudioFocusChangeDelegate0;
    }

    public final void setDebugMode(boolean z) {
        if(this.isDebugMode == z) {
            return;
        }
        this.isDebugMode = z;
        this.debugViewModel.isVisibleDebugText().setValue$kakaotv_player_release(Boolean.valueOf(z));
    }

    public final void setEventListener$kakaotv_player_release(KTVPlayerPresenterEventListener kTVPlayerPresenterEventListener0) {
        this.eventListener = kTVPlayerPresenterEventListener0;
    }

    public final void setIntroPlaying(boolean z) {
        this.isIntroPlaying = z;
    }

    public final void setLogListener(LogListener logListener0) {
        this.logListener = logListener0;
    }

    private final void setMediaData(KTVMediaData kTVMediaData0) {
        this.mediaData = kTVMediaData0;
        this.onUpdateMediaData();
        if(kTVMediaData0 instanceof Live) {
            this.notifyLiveMetaData(((Live)kTVMediaData0).toLiveMetaData(this.linkId));
            return;
        }
        if(kTVMediaData0 instanceof Vod) {
            this.notifyClipMetaData(((Vod)kTVMediaData0).toClipMetaData(this.linkId));
        }
    }

    private final void setMediaRawData(KTVMediaRawData kTVMediaRawData0) {
        this.mediaRawData = kTVMediaRawData0;
        this.controllerViewModel.getSeekUrl().setValue$kakaotv_player_release((kTVMediaRawData0 == null ? null : kTVMediaRawData0.getSeekUrl()));
        if(kTVMediaRawData0 != null) {
            String s = kTVMediaRawData0.getGuideMessage();
            if(s != null) {
                this.playerViewModel.getGuideMessage().setValue$kakaotv_player_release(s);
            }
        }
        this.updateOutputList();
    }

    public final void setMetadataCallback(IMetadata iMetadata0) {
        this.playerManager.setMetaDataCallback(iMetadata0);
    }

    public final void setMute(boolean z, boolean z1) {
        if(z) {
            this.playerManager.soundOff();
        }
        else {
            this.playerManager.soundOn();
        }
        if(this.isMute == z) {
            return;
        }
        this.isMute = z;
        this.controllerViewModel.isMute().setValue$kakaotv_player_release(Boolean.valueOf(z));
        if(this.isPlaying()) {
            if(z) {
                this.abandonAudioFocus$kakaotv_player_release();
            }
            else {
                this.requestAudioFocus$kakaotv_player_release();
            }
        }
        SimplePlayerListener simplePlayerListener0 = this.playerListener;
        if(simplePlayerListener0 != null) {
            simplePlayerListener0.onSoundState((z ? 2 : 1), z1);
        }
    }

    public static void setMute$default(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0, boolean z, boolean z1, int v, Object object0) {
        if((v & 2) != 0) {
            z1 = false;
        }
        kakaoTVPlayerPresenter0.setMute(z, z1);
    }

    public final void setPlayWhenReady$kakaotv_player_release(boolean z) {
        this.playWhenReady = z;
    }

    public final void setPlayerListener(SimplePlayerListener simplePlayerListener0) {
        this.playerListener = simplePlayerListener0;
    }

    public final void setPlayerSettings$kakaotv_player_release(PlayerSettings playerSettings0) {
        boolean z1;
        A.checkNotNullParameter(playerSettings0, "value");
        if(A.areEqual(this.playerSettings, playerSettings0)) {
            return;
        }
        this.playerSettings = playerSettings0;
        boolean z = false;
        this.coverViewModel.isVisibleDuration().setValue$kakaotv_player_release(Boolean.valueOf(this.playerSettings.isCoverViewDurationVisible() && !this.isLiveVideo()));
        this.coverViewModel.isVisibleLiveIcon().setValue$kakaotv_player_release(Boolean.valueOf(this.playerSettings.isCoverViewLiveIconVisible() && this.isLiveVideo()));
        this.coverViewModel.isVisibleTitle().setValue$kakaotv_player_release(Boolean.valueOf(this.playerSettings.isCoverViewTitleVisible()));
        this.coverViewModel.isVisibleCloseButton().setValue$kakaotv_player_release(Boolean.valueOf(this.isVisibleCloseButtonWithCover()));
        Boolean boolean0 = Boolean.valueOf(this.isLiveVideo());
        this.coverViewModel.isVisibleHDButton().setValue$kakaotv_player_release(boolean0);
        this.commonViewModel.isVisibleCloseButton().setValue$kakaotv_player_release(Boolean.valueOf(this.isVisibleCloseButtonWithControl()));
        this.commonViewModel.isVisibleCloseButtonForError().setValue$kakaotv_player_release(Boolean.valueOf(playerSettings0.getPlayerType() == PlayerType.NORMAL));
        InternalLiveData internalLiveData0 = this.controllerViewModel.isVisiblePlusFriendButton();
        if(this.playerSettings.isShowPlusFriendButton()) {
            KTVChannelData kTVChannelData0 = this.mediaData.getChannelData();
            if(kTVChannelData0 == null || !kTVChannelData0.getHasPlusFriend()) {
                z1 = false;
            }
            else {
                String s = this.getAuthToken();
                z1 = s == null || s.length() == 0 ? false : true;
            }
        }
        else {
            z1 = false;
        }
        internalLiveData0.setValue$kakaotv_player_release(Boolean.valueOf(z1));
        this.controllerViewModel.isVisiblePopupButton().setValue$kakaotv_player_release(Boolean.valueOf(playerSettings0.isPopupPlayerButtonVisible()));
        this.controllerViewModel.isVisibleMuteButton().setValue$kakaotv_player_release(Boolean.valueOf(this.isVisibleMuteButton()));
        this.controllerViewModel.isVisibleAdDimView().setValue$kakaotv_player_release(Boolean.valueOf(this.isVisibleDimView()));
        this.controllerViewModel.isVisibleAdPlayPauseButton().setValue$kakaotv_player_release(Boolean.valueOf(this.isVisiblePlayPauseButton()));
        this.controllerViewModel.isVisibleAdFullscreenButton().setValue$kakaotv_player_release(Boolean.valueOf(this.isVisibleFullscreenButton()));
        this.controllerViewModel.isVisibleSeekingThumbnail().setValue$kakaotv_player_release(Boolean.valueOf(this.playerSettings.isSeekingThumbnailVisible()));
        InternalLiveData internalLiveData1 = this.finishedViewModel.isVisibleReplayButton();
        if(playerSettings0.getCompletionMode() != CompletionMode.CLEAR) {
            z = true;
        }
        internalLiveData1.setValue$kakaotv_player_release(Boolean.valueOf(z));
        this.updateRecommendedListVisibleState();
    }

    public final void setPlayerSize$kakaotv_player_release(int v, int v1) {
        if(this.playerViewSize.getWidth() == v && this.playerViewSize.getHeight() == v1) {
            return;
        }
        this.playerViewSize.setWidth(v);
        this.playerViewSize.setHeight(v1);
        this.playerManager.setPlayerSize(v, v1);
    }

    public final void setScreenMode(ScreenMode kakaoTVEnums$ScreenMode0) {
        A.checkNotNullParameter(kakaoTVEnums$ScreenMode0, "value");
        if(this.screenMode == kakaoTVEnums$ScreenMode0) {
            return;
        }
        this.screenMode = kakaoTVEnums$ScreenMode0;
        this.playerViewModel.isZoomMode().setValue$kakaotv_player_release(Boolean.valueOf(this.isZoomMode));
        this.commonViewModel.getScreenMode().setValue$kakaotv_player_release(kakaoTVEnums$ScreenMode0);
        Boolean boolean0 = Boolean.valueOf(this.isVisibleCloseButtonWithControl());
        this.commonViewModel.isVisibleCloseButton().setValue$kakaotv_player_release(boolean0);
        Boolean boolean1 = Boolean.valueOf(this.isVisibleMuteButton());
        this.controllerViewModel.isVisibleMuteButton().setValue$kakaotv_player_release(boolean1);
        Boolean boolean2 = Boolean.valueOf(this.isVisibleDimView());
        this.controllerViewModel.isVisibleAdDimView().setValue$kakaotv_player_release(boolean2);
        Boolean boolean3 = Boolean.valueOf(this.isVisiblePlayPauseButton());
        this.controllerViewModel.isVisibleAdPlayPauseButton().setValue$kakaotv_player_release(boolean3);
        Boolean boolean4 = Boolean.valueOf(this.isVisibleFullscreenButton());
        this.controllerViewModel.isVisibleAdFullscreenButton().setValue$kakaotv_player_release(boolean4);
        SimplePlayerListener simplePlayerListener0 = this.playerListener;
        if(simplePlayerListener0 != null) {
            simplePlayerListener0.onChangeScreenMode(kakaoTVEnums$ScreenMode0);
        }
        if(kakaoTVEnums$ScreenMode0 == ScreenMode.MINI) {
            this.toastViewModel.removeToastMessage();
            this.tabSeekingViewModel.removeSeekingMessage();
        }
    }

    public final void setSection(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.section = s;
    }

    public final void setSection2(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.section2 = s;
    }

    public final void setSpeed(float f) {
        this.lastContentSpeed = f;
        if(this.isAdPlaying) {
            return;
        }
        this.playerManager.setSpeed(f);
    }

    public final void setSubtitleLanguage(String s) {
        ArrayList arrayList0;
        A.checkNotNullParameter(s, "languageCode");
        Preference.INSTANCE.setPreferSubtitleLanguage$kakaotv_player_release(s);
        this.preferSubtitleLanguageCode = s;
        this.playerManager.setSubtitleLanguage(s);
        InternalLiveData internalLiveData0 = this.playerViewModel.getSubtitleList();
        List list0 = (List)this.playerViewModel.getSubtitleList().getValue$kakaotv_player_release();
        if(list0 == null) {
            arrayList0 = null;
        }
        else {
            arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
            for(Object object0: list0) {
                arrayList0.add(new Subtitle(((Subtitle)object0).getOriginName(), ((Subtitle)object0).getLanguageCode(), A.areEqual(((Subtitle)object0).getLanguageCode(), s)));
            }
        }
        internalLiveData0.setValue$kakaotv_player_release(arrayList0);
    }

    public final void setSurfaceSize$kakaotv_player_release(int v, int v1) {
        this.surfaceSize.setWidth(v);
        this.surfaceSize.setHeight(v1);
    }

    public final void setVideoRequest(VideoRequest videoRequest0) {
        this.videoRequest = videoRequest0;
    }

    public final void setZoomMode$kakaotv_player_release(boolean z) {
        this.isZoomMode = z;
        this.playerViewModel.isZoomMode().setValue$kakaotv_player_release(Boolean.valueOf(z));
    }

    public final void shareToKakaoTalk$kakaotv_player_release() {
        KTVKakaoLinkData kTVKakaoLinkData0 = this.getKakaoLinkData();
        if(kTVKakaoLinkData0 != null) {
            SimplePlayerListener simplePlayerListener0 = this.playerListener;
            if(simplePlayerListener0 != null) {
                simplePlayerListener0.onShareToTalk(kTVKakaoLinkData0.getAppKey(), kTVKakaoLinkData0.getTemplateId(), kTVKakaoLinkData0.getTemplateArgs());
            }
        }
    }

    private final void showAdultInfo(String s, String s1, String s2) {
        PlayerLog.d(j0.q(androidx.compose.ui.contentcapture.a.w("showAdultInfo::code(", s, "), url(", s1, "), message("), s2, ')'), new Object[0]);
        if(s == null) {
            s = "";
        }
        if(s1 == null) {
            s1 = "";
        }
        if(s2 == null) {
            s2 = "";
        }
        this.playerViewState = new Adult(s, s1, s2);
        this.playerViewModel.getPlayerViewState().setValue$kakaotv_player_release(this.playerViewState);
        this.playerViewModel.isVisibleCoverImage().setValue$kakaotv_player_release(Boolean.FALSE);
        this.updateDebugText();
    }

    private final void showAlertError(AlertType alertType0, String s) {
        PlayerLog.d(("showAlertError::type(" + alertType0 + "), message(" + s + ')'), new Object[0]);
        this.playerViewState = new Alert(alertType0, s);
        this.playerViewModel.getPlayerViewState().setValue$kakaotv_player_release(this.playerViewState);
        this.playerViewModel.isVisibleCoverImage().setValue$kakaotv_player_release(Boolean.FALSE);
        SimplePlayerListener simplePlayerListener0 = this.playerListener;
        if(simplePlayerListener0 != null) {
            simplePlayerListener0.onPlayerState(-1);
        }
        this.updateDebugText();
    }

    private final void showCover() {
        boolean z = true;
        PlayerLog.d$default(null, new Object[0], 1, null);
        this.playerViewState = Cover.INSTANCE;
        this.playerViewModel.getPlayerViewState().setValue$kakaotv_player_release(this.playerViewState);
        this.playerViewModel.isVisibleCoverImage().setValue$kakaotv_player_release(Boolean.TRUE);
        this.coverViewModel.isVisibleDuration().setValue$kakaotv_player_release(Boolean.valueOf(this.playerSettings.isCoverViewDurationVisible() && !this.isLiveVideo()));
        InternalLiveData internalLiveData0 = this.coverViewModel.isVisibleLiveIcon();
        if(!this.playerSettings.isCoverViewLiveIconVisible() || !this.isLiveVideo()) {
            z = false;
        }
        internalLiveData0.setValue$kakaotv_player_release(Boolean.valueOf(z));
        this.coverViewModel.isVisibleHDButton().setValue$kakaotv_player_release(Boolean.valueOf(this.isLiveVideo()));
        this.toastViewModel.removeToastMessage();
        this.tabSeekingViewModel.removeSeekingMessage();
        SimplePlayerListener simplePlayerListener0 = this.playerListener;
        if(simplePlayerListener0 != null) {
            simplePlayerListener0.onPlayerState(0);
        }
        this.updateDebugText();
    }

    public final void showCoverFromView$kakaotv_player_release() {
        this.releasePlayer();
        this.showCover();
    }

    public final void showCoverViewCloseButton$kakaotv_player_release() {
        Boolean boolean0 = Boolean.valueOf(this.isVisibleCloseButtonWithCover());
        this.coverViewModel.isVisibleCloseButton().setValue$kakaotv_player_release(boolean0);
    }

    private final void showDefaultError() {
        PlayerLog.d$default(null, new Object[0], 1, null);
        int v = this.isLiveVideo() ? string.kakaotv_error_live_play : string.kakaotv_error_play;
        this.playerViewState = new Normal(2, AndroidUtils.getResString(this.context, v), null, null, 12, null);
        this.playerViewModel.getPlayerViewState().setValue$kakaotv_player_release(this.playerViewState);
        this.playerViewModel.isVisibleCoverImage().setValue$kakaotv_player_release(Boolean.FALSE);
        SimplePlayerListener simplePlayerListener0 = this.playerListener;
        if(simplePlayerListener0 != null) {
            simplePlayerListener0.onPlayerState(-1);
        }
        this.updateDebugText();
    }

    private final void showError(int v, String s, String s1, String s2) {
        StringBuilder stringBuilder0 = e.w("showError::buttonType(", v, "), errorMessage(", s, "), linkLabel(");
        stringBuilder0.append(s1);
        stringBuilder0.append("), link(");
        stringBuilder0.append(s2);
        stringBuilder0.append(')');
        PlayerLog.d(stringBuilder0.toString(), new Object[0]);
        this.playerViewState = new Normal(v, s, s1, s2);
        this.playerViewModel.getPlayerViewState().setValue$kakaotv_player_release(this.playerViewState);
        this.playerViewModel.isVisibleCoverImage().setValue$kakaotv_player_release(Boolean.FALSE);
        SimplePlayerListener simplePlayerListener0 = this.playerListener;
        if(simplePlayerListener0 != null) {
            simplePlayerListener0.onPlayerState(-1);
        }
        this.updateDebugText();
    }

    public static void showError$default(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0, int v, String s, String s1, String s2, int v1, Object object0) {
        if((v1 & 4) != 0) {
            s1 = null;
        }
        if((v1 & 8) != 0) {
            s2 = null;
        }
        kakaoTVPlayerPresenter0.showError(v, s, s1, s2);
    }

    private final void showFinishView(Finish playerViewState$Finish0) {
        PlayerLog.d$default(null, new Object[0], 1, null);
        this.playerViewState = playerViewState$Finish0;
        this.playerViewModel.getPlayerViewState().setValue$kakaotv_player_release(this.playerViewState);
        this.playerViewModel.isVisibleCoverImage().setValue$kakaotv_player_release(Boolean.TRUE);
        SimplePlayerListener simplePlayerListener0 = this.playerListener;
        if(simplePlayerListener0 != null) {
            simplePlayerListener0.onPlayerState(5);
        }
        Collection collection0 = (Collection)this.finishedViewModel.getRecommendedVideoList().getValue$kakaotv_player_release();
        if(collection0 == null || collection0.isEmpty()) {
            this.loadRecommendedVideoList();
        }
        this.updateDebugText();
    }

    private final void showLiveFinishView(boolean z) {
        PlayerLog.d(("fromError=" + z), new Object[0]);
        this.showFinishView(new com.kakao.tv.player.view.models.PlayerViewState.Finish.Live(z));
    }

    private final void showMobileDataAlert() {
        PlayerLog.d$default(null, new Object[0], 1, null);
        this.playerViewState = DataAlert.INSTANCE;
        this.playerViewModel.getPlayerViewState().setValue$kakaotv_player_release(this.playerViewState);
        this.updateDebugText();
    }

    public final void showMobileDataAlertOrLoadVideo$kakaotv_player_release() {
        if(this.getNeedCheck3G4G()) {
            this.showMobileDataAlert();
            return;
        }
        if(this.mediaRawData != null) {
            this.loadAdVideoOrContentsVideo();
            return;
        }
        if(this.tid != null && this.tid.length() != 0) {
            this.loadPlayVideoData();
            return;
        }
        this.loadCurrentVideoRequest$kakaotv_player_release();
    }

    private final void showNetworkError() {
        PlayerLog.d$default(null, new Object[0], 1, null);
        this.playerViewState = new Normal(2, AndroidUtils.getResString(this.context, string.kakaotv_error_network), null, null, 12, null);
        this.playerViewModel.getPlayerViewState().setValue$kakaotv_player_release(this.playerViewState);
        this.playerViewModel.isVisibleCoverImage().setValue$kakaotv_player_release(Boolean.FALSE);
        SimplePlayerListener simplePlayerListener0 = this.playerListener;
        if(simplePlayerListener0 != null) {
            simplePlayerListener0.onPlayerState(-1);
        }
        this.updateDebugText();
    }

    private final void showNetworkLoading() {
        PlayerLog.d$default(null, new Object[0], 1, null);
        this.playerViewModel.isNetworkLoading().setValue$kakaotv_player_release(Boolean.TRUE);
    }

    private final void showNoneView(boolean z) {
        PlayerLog.d$default(null, new Object[0], 1, null);
        this.playerViewModel.getPlayerViewState().setValue$kakaotv_player_release(None.INSTANCE);
        this.playerViewModel.isVisibleCoverImage().setValue$kakaotv_player_release(Boolean.valueOf(z));
        this.updateDebugText();
    }

    public static void showNoneView$default(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = false;
        }
        kakaoTVPlayerPresenter0.showNoneView(z);
    }

    private final void showPreparingView() {
        PlayerLog.d$default(null, new Object[0], 1, null);
        this.playerViewModel.getPlayerViewState().setValue$kakaotv_player_release(Preparing.INSTANCE);
        this.playerViewModel.isVisibleCoverImage().setValue$kakaotv_player_release(Boolean.TRUE);
        this.updateDebugText();
    }

    private final void showPurchase(KatzError katzError0) {
        this.playerViewState = new com.kakao.tv.player.view.models.PlayerViewState.Error.Purchase(katzError0);
        this.playerViewModel.getPlayerViewState().setValue$kakaotv_player_release(this.playerViewState);
        this.playerViewModel.isVisibleCoverImage().setValue$kakaotv_player_release(Boolean.FALSE);
    }

    public final void showToastMessage$kakaotv_player_release(String s, long v) {
        A.checkNotNullParameter(s, "message");
        if(this.screenMode != ScreenMode.MINI) {
            this.toastViewModel.showToastMessage(s, v);
        }
    }

    public static void showToastMessage$kakaotv_player_release$default(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0, String s, long v, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = 1000L;
        }
        kakaoTVPlayerPresenter0.showToastMessage$kakaotv_player_release(s, v);
    }

    private final void showVideoView() {
        PlayerLog.d$default(null, new Object[0], 1, null);
        this.playerViewState = Video.INSTANCE;
        this.playerViewModel.getPlayerViewState().setValue$kakaotv_player_release(this.playerViewState);
        this.playerViewModel.isVisibleCoverImage().setValue$kakaotv_player_release(Boolean.FALSE);
        this.updateDebugText();
    }

    private final VideoQuality toVideoQuality(VideoTrack videoTrack0, VideoProfile videoProfile0) {
        VideoProfile videoProfile1 = videoTrack0.getVideoProfile();
        VideoProfile videoProfile2 = VideoProfile.AUTO;
        boolean z = true;
        if(videoProfile1 == videoProfile2) {
            String s = this.context.getString(string.kakaotv_profile_auto_label);
            A.checkNotNullExpressionValue(s, "context.getString(R.stri…kaotv_profile_auto_label)");
            if(this.getCurrentVideoProfile() != videoProfile2) {
                z = false;
            }
            return new VideoQuality(s, z, false, videoProfile2);
        }
        String s1 = videoTrack0.getVideoProfile().getLabel();
        boolean z1 = this.getCurrentVideoProfile() != videoProfile2 && this.getCurrentVideoProfile() == videoTrack0.getVideoProfile();
        if(videoTrack0.getVideoProfile() != videoProfile0) {
            z = false;
        }
        return new VideoQuality(s1, z1, z, videoTrack0.getVideoProfile());
    }

    private final void updateDebugText() {
        if(!this.isDebugMode) {
            return;
        }
        this.debugViewModel.getDebugText().setValue$kakaotv_player_release(this.createDebugText());
    }

    private final void updateOutputList() {
        VideoProfile videoProfile0;
        this.playerViewModel.getCanChangeQuality().setValue$kakaotv_player_release(Boolean.valueOf(this.isVodVideo()));
        if(this.playerManager.getVideoTrackList().size() <= 1) {
            InternalLiveData internalLiveData0 = this.playerViewModel.getVideoQualityList();
            Iterable iterable0 = this.mediaData.getOutputList();
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                String s = ((VideoQuality)object0).getName();
                boolean z = false;
                boolean z1 = ((VideoQuality)object0).getVideoProfile() == this.getCurrentVideoProfile();
                if(((VideoQuality)object0).getVideoProfile() == this.getCurrentVideoProfile()) {
                    z = true;
                }
                arrayList0.add(new VideoQuality(s, z1, z, ((VideoQuality)object0).getVideoProfile()));
            }
            internalLiveData0.setValue$kakaotv_player_release(arrayList0);
            return;
        }
        Object object1 = null;
        Iterator iterator1 = this.playerManager.getVideoTrackList().iterator();
        while(true) {
            videoProfile0 = null;
            if(!iterator1.hasNext()) {
                break;
            }
            Object object2 = iterator1.next();
            if(((VideoTrack)object2).isSelected()) {
                object1 = object2;
                break;
            }
        }
        if(((VideoTrack)object1) != null) {
            videoProfile0 = ((VideoTrack)object1).getVideoProfile();
        }
        InternalLiveData internalLiveData1 = this.playerViewModel.getVideoQualityList();
        Iterable iterable1 = this.playerManager.getVideoTrackList();
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(iterable1, 10));
        for(Object object3: iterable1) {
            arrayList1.add(this.toVideoQuality(((VideoTrack)object3), videoProfile0));
        }
        internalLiveData1.setValue$kakaotv_player_release(arrayList1);
    }

    private final void updateRecommendedListVisibleState() {
        InternalLiveData internalLiveData0 = this.finishedViewModel.isVisibleRecommendedVideoList();
        boolean z = false;
        boolean z1 = this.playerSettings.getCompletionMode() == CompletionMode.NORMAL;
        Collection collection0 = (Collection)this.finishedViewModel.getRecommendedVideoList().getValue$kakaotv_player_release();
        if(z1 && (collection0 != null && !collection0.isEmpty())) {
            z = true;
        }
        internalLiveData0.setValue$kakaotv_player_release(Boolean.valueOf(z));
    }
}

