package com.kakao.tv.player.player;

import J3.f;
import Q3.F;
import W7.d;
import android.content.Context;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata.Entry;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.BinaryFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.id3.UrlLinkFrame;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.j;
import com.google.android.exoplayer2.trackselection.t;
import com.kakao.tv.common.model.VideoProfile;
import com.kakao.tv.player.KakaoTVSDK;
import com.kakao.tv.player.listener.OnTimerTaskListener;
import com.kakao.tv.player.listener.PlayerManagerListener;
import com.kakao.tv.player.player.exo.VideoCache;
import com.kakao.tv.player.player.metadata.IApicFrame;
import com.kakao.tv.player.player.metadata.IBinaryFrame;
import com.kakao.tv.player.player.metadata.IMetadata;
import com.kakao.tv.player.player.metadata.ITextInformationFrame;
import com.kakao.tv.player.player.metadata.IUrlLinkFrame;
import com.kakao.tv.player.player.video.VideoTrackManager;
import com.kakao.tv.player.utils.ExoPlayerUtils;
import com.kakao.tv.player.utils.PlayerLog;
import com.kakao.tv.player.utils.timer.TimerTask;
import h4.l;
import i4.b;
import i4.z;
import j4.o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import k4.m;
import k4.q;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import r3.b0;
import r3.c0;
import r3.f0;
import r3.j0;
import r3.n;
import s3.e;

@Metadata(d1 = {"\u0000\u00F8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b#\b\u0000\u0018\u0000 \u00C9\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0004\u00C9\u0001\u00CA\u0001B\u000F\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001A\u00020\f2\u0006\u0010\u000B\u001A\u00020\n\u00A2\u0006\u0004\b\r\u0010\u000EJ\u000F\u0010\u000F\u001A\u00020\fH\u0016\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u000F\u0010\u0011\u001A\u00020\fH\u0016\u00A2\u0006\u0004\b\u0011\u0010\u0010J\u000F\u0010\u0012\u001A\u00020\fH\u0016\u00A2\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0015\u001A\u00020\f2\u0006\u0010\u0014\u001A\u00020\u0013H\u0016\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u001B\u001A\u00020\f2\b\u0010\u0018\u001A\u0004\u0018\u00010\u0017H\u0000\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u0019\u0010\u001D\u001A\u00020\f2\b\u0010\u0014\u001A\u0004\u0018\u00010\u001CH\u0016\u00A2\u0006\u0004\b\u001D\u0010\u001EJ1\u0010&\u001A\u00020\f2\u0006\u0010 \u001A\u00020\u001F2\u0006\u0010!\u001A\u00020\u001F2\u0006\u0010#\u001A\u00020\"2\b\u0010%\u001A\u0004\u0018\u00010$H\u0016\u00A2\u0006\u0004\b&\u0010\'J\u0017\u0010*\u001A\u00020\f2\u0006\u0010)\u001A\u00020(H\u0016\u00A2\u0006\u0004\b*\u0010+J9\u00102\u001A\u00020\f2\u0014\u0010.\u001A\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0018\u00010,2\u0012\u00101\u001A\n\u0012\u0006\b\u0001\u0012\u0002000/\"\u000200H\u0016\u00A2\u0006\u0004\b2\u00103J\u0017\u00105\u001A\u00020\f2\u0006\u00105\u001A\u000204H\u0016\u00A2\u0006\u0004\b5\u00106J\u000F\u00107\u001A\u00020\fH\u0016\u00A2\u0006\u0004\b7\u0010\u0010J\u000F\u00108\u001A\u00020\fH\u0016\u00A2\u0006\u0004\b8\u0010\u0010J\u0017\u0010;\u001A\u00020\f2\u0006\u0010:\u001A\u000209H\u0016\u00A2\u0006\u0004\b;\u0010<J\u000F\u0010=\u001A\u00020\fH\u0016\u00A2\u0006\u0004\b=\u0010\u0010J\u0017\u0010?\u001A\u00020\f2\u0006\u0010>\u001A\u00020\u001FH\u0016\u00A2\u0006\u0004\b?\u0010@J\u0017\u0010B\u001A\u00020\f2\u0006\u0010A\u001A\u000209H\u0016\u00A2\u0006\u0004\bB\u0010<J\u001F\u0010F\u001A\u00020\f2\u0006\u0010C\u001A\u0002092\u0006\u0010E\u001A\u00020DH\u0016\u00A2\u0006\u0004\bF\u0010GJ\u0017\u0010J\u001A\u00020\f2\u0006\u0010I\u001A\u00020HH\u0016\u00A2\u0006\u0004\bJ\u0010KJ\u0017\u0010M\u001A\u00020\f2\u0006\u0010L\u001A\u00020DH\u0016\u00A2\u0006\u0004\bM\u0010NJ/\u0010T\u001A\u00020\f2\u0006\u0010O\u001A\u00020D2\u0006\u0010P\u001A\u00020D2\u0006\u0010Q\u001A\u00020D2\u0006\u0010S\u001A\u00020RH\u0016\u00A2\u0006\u0004\bT\u0010UJ\u000F\u0010V\u001A\u00020\fH\u0016\u00A2\u0006\u0004\bV\u0010\u0010J\u0015\u0010Y\u001A\u00020\f2\u0006\u0010X\u001A\u00020W\u00A2\u0006\u0004\bY\u0010ZJ\u0017\u0010\\\u001A\u00020\f2\u0006\u0010[\u001A\u00020-H\u0016\u00A2\u0006\u0004\b\\\u0010]J\u001F\u0010^\u001A\u00020\f2\u0006\u0010O\u001A\u00020D2\u0006\u0010P\u001A\u00020DH\u0016\u00A2\u0006\u0004\b^\u0010_J/\u0010c\u001A\u0002092\u0006\u0010#\u001A\u00020\"2\u0006\u0010`\u001A\u00020D2\u0006\u0010a\u001A\u00020R2\u0006\u0010b\u001A\u00020\u001FH\u0016\u00A2\u0006\u0004\bc\u0010dJ\u000F\u0010e\u001A\u00020\fH\u0002\u00A2\u0006\u0004\be\u0010\u0010J\u000F\u0010f\u001A\u00020\fH\u0002\u00A2\u0006\u0004\bf\u0010\u0010J\u000F\u0010g\u001A\u00020\fH\u0002\u00A2\u0006\u0004\bg\u0010\u0010J\u000F\u0010h\u001A\u00020\fH\u0002\u00A2\u0006\u0004\bh\u0010\u0010J\u000F\u0010i\u001A\u00020\fH\u0002\u00A2\u0006\u0004\bi\u0010\u0010J?\u0010m\u001A\u00020l2\f\u00101\u001A\b\u0012\u0004\u0012\u0002000j2\u0016\b\u0002\u0010.\u001A\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0018\u00010,2\b\b\u0002\u0010k\u001A\u000209H\u0002\u00A2\u0006\u0004\bm\u0010nJ9\u0010r\u001A\u0004\u0018\u00010l2\u0006\u0010o\u001A\u0002002\u0014\u0010.\u001A\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0018\u00010,2\b\u0010q\u001A\u0004\u0018\u00010pH\u0002\u00A2\u0006\u0004\br\u0010sJ\u001F\u0010t\u001A\u00020\f2\u0006\u0010E\u001A\u00020D2\u0006\u0010C\u001A\u000209H\u0002\u00A2\u0006\u0004\bt\u0010uJ\u001D\u0010x\u001A\u00020\f2\f\u0010w\u001A\b\u0012\u0004\u0012\u00020v0jH\u0002\u00A2\u0006\u0004\bx\u0010yR\u0014\u0010{\u001A\u00020z8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b{\u0010|R#\u0010k\u001A\u0002098\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0013\n\u0004\bk\u0010}\u001A\u0004\b~\u0010\u007F\"\u0005\b\u0080\u0001\u0010<R)\u0010\u0081\u0001\u001A\u00020R8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0018\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001A\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R)\u0010\u0087\u0001\u001A\u00020R8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0018\n\u0006\b\u0087\u0001\u0010\u0082\u0001\u001A\u0006\b\u0088\u0001\u0010\u0084\u0001\"\u0006\b\u0089\u0001\u0010\u0086\u0001R(\u0010\u008A\u0001\u001A\u00020\u001F8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0017\n\u0006\b\u008A\u0001\u0010\u008B\u0001\u001A\u0006\b\u008C\u0001\u0010\u008D\u0001\"\u0005\b\u008E\u0001\u0010@R,\u0010\u0090\u0001\u001A\u0005\u0018\u00010\u008F\u00018\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0018\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001A\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0017\u0010S\u001A\u00020R8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0007\n\u0005\bS\u0010\u0082\u0001R\u0019\u0010\u000B\u001A\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0007\n\u0005\b\u000B\u0010\u0096\u0001R\u001C\u0010\u0098\u0001\u001A\u0005\u0018\u00010\u0097\u00018\u0002@\u0002X\u0082\u000E\u00A2\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0018\u0010\u009A\u0001\u001A\u0002098\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0007\n\u0005\b\u009A\u0001\u0010}R\u0019\u0010\u009B\u0001\u001A\u00020R8\u0002@\u0002X\u0082\u000E\u00A2\u0006\b\n\u0006\b\u009B\u0001\u0010\u0082\u0001R\u0019\u0010\u009C\u0001\u001A\u00020\u001F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\b\n\u0006\b\u009C\u0001\u0010\u008B\u0001R\u0018\u0010\u009D\u0001\u001A\u0002098\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0007\n\u0005\b\u009D\u0001\u0010}R\u0019\u0010\u009E\u0001\u001A\u00020-8\u0002@\u0002X\u0082\u000E\u00A2\u0006\b\n\u0006\b\u009E\u0001\u0010\u009F\u0001R\u001C\u0010\u00A1\u0001\u001A\u00070\u00A0\u0001R\u00020\u00008\u0002X\u0082\u0004\u00A2\u0006\b\n\u0006\b\u00A1\u0001\u0010\u00A2\u0001R\u001B\u0010\u00A3\u0001\u001A\u0004\u0018\u00010\u001C8\u0002@\u0002X\u0082\u000E\u00A2\u0006\b\n\u0006\b\u00A3\u0001\u0010\u00A4\u0001R\u0018\u0010\u00A6\u0001\u001A\u00030\u00A5\u00018\u0002X\u0082\u0004\u00A2\u0006\b\n\u0006\b\u00A6\u0001\u0010\u00A7\u0001R\u0018\u0010\u00A9\u0001\u001A\u00030\u00A8\u00018\u0002X\u0082\u0004\u00A2\u0006\b\n\u0006\b\u00A9\u0001\u0010\u00AA\u0001R\u0019\u0010\u0018\u001A\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0007\n\u0005\b\u0018\u0010\u00AB\u0001R\u001D\u00101\u001A\b\u0012\u0004\u0012\u0002000j8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0007\n\u0005\b1\u0010\u00AC\u0001R%\u0010.\u001A\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0018\u00010,8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0007\n\u0005\b.\u0010\u00AD\u0001R\u0019\u0010\u00AE\u0001\u001A\u00020R8\u0002@\u0002X\u0082\u000E\u00A2\u0006\b\n\u0006\b\u00AE\u0001\u0010\u0082\u0001R\u0018\u0010\u00AF\u0001\u001A\u0002098\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0007\n\u0005\b\u00AF\u0001\u0010}R\u0019\u0010\u00B0\u0001\u001A\u00020D8\u0002@\u0002X\u0082\u000E\u00A2\u0006\b\n\u0006\b\u00B0\u0001\u0010\u00B1\u0001R\u0019\u0010\u00B2\u0001\u001A\u00020\u001F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\b\n\u0006\b\u00B2\u0001\u0010\u008B\u0001R\u0019\u0010\u00B3\u0001\u001A\u00020\u001F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\b\n\u0006\b\u00B3\u0001\u0010\u008B\u0001R\u0019\u0010\u00B4\u0001\u001A\u00020D8\u0002@\u0002X\u0082\u000E\u00A2\u0006\b\n\u0006\b\u00B4\u0001\u0010\u00B1\u0001R\u0019\u0010X\u001A\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0007\n\u0005\bX\u0010\u00B5\u0001R\u0017\u0010\u00B8\u0001\u001A\u00020D8VX\u0096\u0004\u00A2\u0006\b\u001A\u0006\b\u00B6\u0001\u0010\u00B7\u0001R\u0017\u0010\u00BA\u0001\u001A\u00020D8VX\u0096\u0004\u00A2\u0006\b\u001A\u0006\b\u00B9\u0001\u0010\u00B7\u0001R*\u0010\u00BE\u0001\u001A\u00020R2\u0007\u0010\u00BB\u0001\u001A\u00020R8V@VX\u0096\u000E\u00A2\u0006\u0010\u001A\u0006\b\u00BC\u0001\u0010\u0084\u0001\"\u0006\b\u00BD\u0001\u0010\u0086\u0001R\u0017\u0010\u00C0\u0001\u001A\u00020\u001F8VX\u0096\u0004\u00A2\u0006\b\u001A\u0006\b\u00BF\u0001\u0010\u008D\u0001R\u0017\u0010\u00C2\u0001\u001A\u00020\u001F8VX\u0096\u0004\u00A2\u0006\b\u001A\u0006\b\u00C1\u0001\u0010\u008D\u0001R\u0017\u0010\u00C4\u0001\u001A\u00020\u001F8VX\u0096\u0004\u00A2\u0006\b\u001A\u0006\b\u00C3\u0001\u0010\u008D\u0001R\u0016\u0010\u00C5\u0001\u001A\u0002098VX\u0096\u0004\u00A2\u0006\u0007\u001A\u0005\b\u00C5\u0001\u0010\u007FR\u0014\u0010A\u001A\u0002098VX\u0096\u0004\u00A2\u0006\u0006\u001A\u0004\bA\u0010\u007FR\u0016\u0010\u00C6\u0001\u001A\u0002098VX\u0096\u0004\u00A2\u0006\u0007\u001A\u0005\b\u00C6\u0001\u0010\u007FR\u001C\u0010w\u001A\b\u0012\u0004\u0012\u00020v0j8VX\u0096\u0004\u00A2\u0006\b\u001A\u0006\b\u00C7\u0001\u0010\u00C8\u0001\u00A8\u0006\u00CB\u0001"}, d2 = {"Lcom/kakao/tv/player/player/ExoPlayerManager;", "Lcom/kakao/tv/player/player/BasePlayerManager;", "Lk4/q;", "Lk4/m;", "LJ3/f;", "Lcom/kakao/tv/player/player/CustomTrackSelection$Delegate;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/kakao/tv/player/listener/PlayerManagerListener;", "listener", "Lkotlin/L;", "setListener", "(Lcom/kakao/tv/player/listener/PlayerManagerListener;)V", "soundOff", "()V", "soundOn", "initMediaPlayer", "Lcom/google/android/exoplayer2/metadata/Metadata;", "metadata", "onMetadata", "(Lcom/google/android/exoplayer2/metadata/Metadata;)V", "Lcom/kakao/tv/player/listener/OnTimerTaskListener;", "timerTaskListener", "setOnTimerTaskListener$kakaotv_player_release", "(Lcom/kakao/tv/player/listener/OnTimerTaskListener;)V", "setOnTimerTaskListener", "Lcom/kakao/tv/player/player/metadata/IMetadata;", "setMetaDataCallback", "(Lcom/kakao/tv/player/player/metadata/IMetadata;)V", "", "presentationTimeUs", "releaseTimeNs", "Lcom/google/android/exoplayer2/Format;", "format", "Landroid/media/MediaFormat;", "mediaFormat", "onVideoFrameAboutToBeRendered", "(JJLcom/google/android/exoplayer2/Format;Landroid/media/MediaFormat;)V", "Lcom/kakao/tv/common/model/VideoProfile;", "targetVideoProfile", "setTargetVideoProfile", "(Lcom/kakao/tv/common/model/VideoProfile;)V", "", "", "headers", "", "Landroid/net/Uri;", "uris", "setDataSource", "(Ljava/util/Map;[Landroid/net/Uri;)V", "Lr3/b0;", "seekParameters", "(Lr3/b0;)V", "start", "rerty", "", "shouldStopLoading", "pause", "(Z)V", "release", "position", "seekTo", "(J)V", "isLoading", "onLoadingChanged", "playWhenReady", "", "playbackState", "onPlayerStateChanged", "(ZI)V", "Lcom/google/android/exoplayer2/ExoPlaybackException;", "error", "onPlayerError", "(Lcom/google/android/exoplayer2/ExoPlaybackException;)V", "reason", "onPositionDiscontinuity", "(I)V", "width", "height", "unappliedRotationDegrees", "", "pixelWidthHeightRatio", "onVideoSizeChanged", "(IIIF)V", "onRenderedFirstFrame", "Ls3/e;", "analyticsListener", "setAnalyticsListener", "(Ls3/e;)V", "languageCode", "setSubtitleLanguage", "(Ljava/lang/String;)V", "setPlayerSize", "(II)V", "trackBitrate", "playbackSpeed", "effectiveBitrate", "canSelectFormat", "(Lcom/google/android/exoplayer2/Format;IFJ)Z", "runOnDrawFrameCheck", "updateStartPosition", "startMediaTimeTask", "stopMediaTimeTask", "processMediaTime", "", "useCache", "LQ3/F;", "createConcatenatingMediaSource", "(Ljava/util/List;Ljava/util/Map;Z)LQ3/F;", "uri", "Li4/b;", "cache", "createMediaSource", "(Landroid/net/Uri;Ljava/util/Map;Li4/b;)LQ3/F;", "logPlayerState", "(IZ)V", "Lcom/kakao/tv/player/player/video/VideoTrack;", "videoTrackList", "onChangedVideoTrackList", "(Ljava/util/List;)V", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "Z", "getUseCache", "()Z", "setUseCache", "videoAspectRatio", "F", "getVideoAspectRatio", "()F", "setVideoAspectRatio", "(F)V", "frameRate", "getFrameRate", "setFrameRate", "renderedFirstFrameElapsedTime", "J", "getRenderedFirstFrameElapsedTime", "()J", "setRenderedFirstFrameElapsedTime", "Lr3/f0;", "player", "Lr3/f0;", "getPlayer", "()Lr3/f0;", "setPlayer", "(Lr3/f0;)V", "Lcom/kakao/tv/player/listener/PlayerManagerListener;", "Lcom/kakao/tv/player/utils/timer/TimerTask;", "timerTask", "Lcom/kakao/tv/player/utils/timer/TimerTask;", "isPrepared", "currentVolume", "startedTime", "isFirstRendered", "subtitleLanguageCode", "Ljava/lang/String;", "Lcom/kakao/tv/player/player/ExoPlayerManager$StoppableLoadControl;", "loadControl", "Lcom/kakao/tv/player/player/ExoPlayerManager$StoppableLoadControl;", "metadataCallback", "Lcom/kakao/tv/player/player/metadata/IMetadata;", "Lcom/google/android/exoplayer2/trackselection/m;", "trackSelector", "Lcom/google/android/exoplayer2/trackselection/m;", "Lcom/kakao/tv/player/player/video/VideoTrackManager;", "videoTrackManager", "Lcom/kakao/tv/player/player/video/VideoTrackManager;", "Lcom/kakao/tv/player/listener/OnTimerTaskListener;", "Ljava/util/List;", "Ljava/util/Map;", "startVolume", "startAutoPlay", "startWindow", "I", "startPosition", "fpsCountStartNanos", "fpsCountFrame", "Ls3/e;", "getVideoWidth", "()I", "videoWidth", "getVideoHeight", "videoHeight", "value", "getSpeed", "setSpeed", "speed", "getCurrentPosition", "currentPosition", "getBufferedPosition", "bufferedPosition", "getDuration", "duration", "isPlaying", "isCompleted", "getVideoTrackList", "()Ljava/util/List;", "Companion", "StoppableLoadControl", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class ExoPlayerManager extends BasePlayerManager implements f, Delegate, m, q {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\rR\u000E\u0010\u0003\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000E"}, d2 = {"Lcom/kakao/tv/player/player/ExoPlayerManager$Companion;", "", "()V", "MIN_BUFFER_US_ON_PAUSE", "", "NUM_FRAMES", "ONE_TRILLION", "", "TAG", "", "isBehindLiveWindow", "", "e", "Lcom/google/android/exoplayer2/ExoPlaybackException;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final boolean isBehindLiveWindow(ExoPlaybackException exoPlaybackException0) {
            if(exoPlaybackException0 != null && exoPlaybackException0.type == 0) {
                for(Throwable throwable0 = exoPlaybackException0.getSourceException(); throwable0 != null; throwable0 = throwable0.getCause()) {
                    if(throwable0 instanceof BehindLiveWindowException) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001F\u0010\t\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\f\u001A\u00020\u000B8\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\f\u0010\r\u001A\u0004\b\u000E\u0010\u000F\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/kakao/tv/player/player/ExoPlayerManager$StoppableLoadControl;", "Lr3/n;", "<init>", "(Lcom/kakao/tv/player/player/ExoPlayerManager;)V", "", "bufferedDurationUs", "", "playbackSpeed", "", "shouldContinueLoading", "(JF)Z", "", "forceMinBufferUs", "I", "getForceMinBufferUs", "()I", "setForceMinBufferUs", "(I)V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public final class StoppableLoadControl extends n {
        private int forceMinBufferUs;

        public StoppableLoadControl(ExoPlayerManager exoPlayerManager0) {
            ExoPlayerManager.this = exoPlayerManager0;
            super(new l(true, 0x10000), 15000, 15000, 50000, 2500, 5000, -1, true);
        }

        public final int getForceMinBufferUs() {
            return this.forceMinBufferUs;
        }

        public final void setForceMinBufferUs(int v) {
            this.forceMinBufferUs = v;
        }

        @Override  // r3.n
        public boolean shouldContinueLoading(long v, float f) {
            long v1 = (long)this.forceMinBufferUs;
            return (1L > v1 || v <= v1) && super.shouldContinueLoading(v, f);
        }
    }

    public static final Companion Companion = null;
    private static final int MIN_BUFFER_US_ON_PAUSE = 1000000;
    private static final int NUM_FRAMES = 30;
    private static final long ONE_TRILLION = 1000000000000L;
    private static final String TAG = "ExoPlayerManager";
    private e analyticsListener;
    private float currentVolume;
    private int fpsCountFrame;
    private long fpsCountStartNanos;
    private float frameRate;
    private final Handler handler;
    private Map headers;
    private boolean isFirstRendered;
    private boolean isPrepared;
    private PlayerManagerListener listener;
    private final StoppableLoadControl loadControl;
    private IMetadata metadataCallback;
    private float pixelWidthHeightRatio;
    private f0 player;
    private long renderedFirstFrameElapsedTime;
    private boolean startAutoPlay;
    private long startPosition;
    private float startVolume;
    private int startWindow;
    private long startedTime;
    private String subtitleLanguageCode;
    private TimerTask timerTask;
    private OnTimerTaskListener timerTaskListener;
    private final com.google.android.exoplayer2.trackselection.m trackSelector;
    private List uris;
    private boolean useCache;
    private float videoAspectRatio;
    private final VideoTrackManager videoTrackManager;

    static {
        ExoPlayerManager.Companion = new Companion(null);
    }

    public ExoPlayerManager(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super(context0);
        this.handler = new Handler(Looper.getMainLooper());
        this.videoAspectRatio = 1.0f;
        this.pixelWidthHeightRatio = 1.0f;
        this.currentVolume = 1.0f;
        this.startedTime = -1L;
        this.subtitleLanguageCode = "off";
        this.loadControl = new StoppableLoadControl(this);
        com.google.android.exoplayer2.trackselection.m m0 = new com.google.android.exoplayer2.trackselection.m(context0, new Factory(this));
        this.trackSelector = m0;
        this.videoTrackManager = new VideoTrackManager(m0, new U7.l() {
            {
                super(1, exoPlayerManager0, ExoPlayerManager.class, "onChangedVideoTrackList", "onChangedVideoTrackList(Ljava/util/List;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((List)object0));
                return L.INSTANCE;
            }

            public final void invoke(List list0) {
                A.checkNotNullParameter(list0, "p1");
                ExoPlayerManager.access$onChangedVideoTrackList(((ExoPlayerManager)this.receiver), list0);
            }
        });
        this.uris = new ArrayList();
        this.startWindow = -1;
        this.startPosition = 0x8000000000000001L;
    }

    public static final void access$onChangedVideoTrackList(ExoPlayerManager exoPlayerManager0, List list0) {
        exoPlayerManager0.onChangedVideoTrackList(list0);
    }

    @Override  // com.kakao.tv.player.player.CustomTrackSelection$Delegate
    public boolean canSelectFormat(Format format0, int v, float f, long v1) {
        A.checkNotNullParameter(format0, "format");
        return this.videoTrackManager.canSelectFormat(format0, v, f, v1);
    }

    private final F createConcatenatingMediaSource(List list0, Map map0, boolean z) {
        z z1 = z ? VideoCache.Companion.getInstance(this.getContext()) : null;
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            arrayList0.add(this.createMediaSource(((Uri)object0), map0, z1));
        }
        Object[] arr_object = arrayList0.toArray(new F[0]);
        if(arr_object == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        return new Q3.q(((F[])Arrays.copyOf(((F[])arr_object), ((F[])arr_object).length)));
    }

    public static F createConcatenatingMediaSource$default(ExoPlayerManager exoPlayerManager0, List list0, Map map0, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            map0 = null;
        }
        if((v & 4) != 0) {
            z = false;
        }
        return exoPlayerManager0.createConcatenatingMediaSource(list0, map0, z);
    }

    private final F createMediaSource(Uri uri0, Map map0, b b0) {
        return KakaoTVSDK.INSTANCE.getPlayerMediaSourceFactory().createMediaSource(uri0, map0, b0, this.getDrmInfo());
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public long getBufferedPosition() {
        f0 f00 = this.getPlayer();
        return f00 == null ? 0L : f00.getBufferedPosition();
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public long getCurrentPosition() {
        f0 f00 = this.getPlayer();
        return f00 == null ? 0L : f00.getCurrentPosition();
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public long getDuration() {
        f0 f00 = this.getPlayer();
        return f00 == null ? 0L : f00.getDuration();
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public float getFrameRate() {
        return this.frameRate;
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public f0 getPlayer() {
        return this.player;
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public long getRenderedFirstFrameElapsedTime() {
        return this.renderedFirstFrameElapsedTime;
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public float getSpeed() {
        f0 f00 = this.getPlayer();
        if(f00 != null) {
            r3.L l0 = f00.getPlaybackParameters();
            return l0 == null ? 0.0f : l0.speed;
        }
        return 0.0f;
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public boolean getUseCache() {
        return this.useCache;
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public float getVideoAspectRatio() {
        return this.videoAspectRatio;
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public int getVideoHeight() {
        f0 f00 = this.getPlayer();
        if(f00 != null) {
            Format format0 = f00.getVideoFormat();
            return format0 == null ? 0 : format0.height;
        }
        return 0;
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public List getVideoTrackList() {
        return this.videoTrackManager.getVideoTrackList();
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public int getVideoWidth() {
        f0 f00 = this.getPlayer();
        if(f00 != null) {
            Format format0 = f00.getVideoFormat();
            return format0 == null ? d.roundToInt(0.0f * this.pixelWidthHeightRatio) : d.roundToInt(((float)format0.width) * this.pixelWidthHeightRatio);
        }
        return d.roundToInt(0.0f * this.pixelWidthHeightRatio);
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public void initMediaPlayer() {
        String s = null;
        PlayerLog.d$default(null, new Object[0], 1, null);
        f0 f00 = new c0(this.getContext(), new r3.q(this.getContext())).setTrackSelector(this.trackSelector).setLoadControl(this.loadControl).setBandwidthMeter(new h4.n(this.getContext()).setSlidingWindowMaxWeight(100).build()).build();
        f00.addListener(this);
        f00.addMetadataOutput(this);
        f00.addVideoListener(this);
        com.google.android.exoplayer2.trackselection.m m0 = this.trackSelector;
        j j0 = m0.buildUponParameters().setRendererDisabled(ExoPlayerUtils.getSubtitleRendererIndex(f00), A.areEqual(this.subtitleLanguageCode, "off"));
        if(!A.areEqual(this.subtitleLanguageCode, "off")) {
            s = this.subtitleLanguageCode;
        }
        m0.setParameters(j0.setPreferredTextLanguage(s).build());
        e e0 = this.analyticsListener;
        if(e0 != null) {
            f00.addAnalyticsListener(e0);
        }
        f00.addAnalyticsListener(this.videoTrackManager);
        f00.addAnalyticsListener(new o(this.trackSelector));
        this.setPlayer(f00);
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public boolean isCompleted() {
        f0 f00 = this.getPlayer();
        return f00 != null && f00.getPlaybackState() == 4;
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public boolean isLoading() {
        if(!this.isPrepared) {
            f0 f00 = this.getPlayer();
            return f00 == null ? false : f00.isLoading();
        }
        return false;
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public boolean isPlaying() {
        f0 f00 = this.getPlayer();
        return f00 == null ? false : f00.getPlayWhenReady();
    }

    private final void logPlayerState(int v, boolean z) {
        String s;
        switch(v) {
            case 1: {
                s = "IDLE";
                break;
            }
            case 2: {
                s = "BUFFERING";
                break;
            }
            case 3: {
                s = "READY";
                break;
            }
            case 4: {
                s = "ENDED";
                break;
            }
            default: {
                s = "";
            }
        }
        PlayerLog.i(("onPlayerStateChanged(playWhenReady=" + z + ", playbackState=" + s + ')'), new Object[0]);
    }

    private final void onChangedVideoTrackList(List list0) {
        PlayerLog.d(("videoTrackList=" + list0), new Object[0]);
        PlayerManagerListener playerManagerListener0 = this.listener;
        if(playerManagerListener0 != null) {
            playerManagerListener0.onChangedVideoTrackList(list0);
        }
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public void onIsPlayingChanged(boolean z) {
        super.onIsPlayingChanged(z);
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public void onLoadingChanged(boolean z) {
    }

    @Override  // J3.f
    public void onMetadata(com.google.android.exoplayer2.metadata.Metadata metadata0) {
        A.checkNotNullParameter(metadata0, "metadata");
        int v = metadata0.length();
        for(int v1 = 0; v1 < v; ++v1) {
            Entry metadata$Entry0 = metadata0.get(v1);
            A.checkNotNullExpressionValue(metadata$Entry0, "metadata.get(i)");
            IMetadata iMetadata0 = null;
            if(metadata$Entry0 instanceof ApicFrame) {
                IMetadata iMetadata1 = this.metadataCallback;
                if(iMetadata1 instanceof IApicFrame) {
                    iMetadata0 = iMetadata1;
                }
                if(((IApicFrame)iMetadata0) != null) {
                    A.checkNotNullExpressionValue(((ApicFrame)metadata$Entry0).id, "id3.id");
                    A.checkNotNullExpressionValue(((ApicFrame)metadata$Entry0).mimeType, "id3.mimeType");
                    A.checkNotNullExpressionValue(((ApicFrame)metadata$Entry0).pictureData, "id3.pictureData");
                    ((IApicFrame)iMetadata0).onApicFrame(((ApicFrame)metadata$Entry0).id, ((ApicFrame)metadata$Entry0).mimeType, ((ApicFrame)metadata$Entry0).pictureType, ((ApicFrame)metadata$Entry0).pictureData, ((ApicFrame)metadata$Entry0).description);
                }
            }
            else if(metadata$Entry0 instanceof BinaryFrame) {
                IMetadata iMetadata2 = this.metadataCallback;
                if(iMetadata2 instanceof IBinaryFrame) {
                    iMetadata0 = iMetadata2;
                }
                if(((IBinaryFrame)iMetadata0) != null) {
                    A.checkNotNullExpressionValue(((BinaryFrame)metadata$Entry0).id, "id3.id");
                    A.checkNotNullExpressionValue(((BinaryFrame)metadata$Entry0).data, "id3.data");
                    ((IBinaryFrame)iMetadata0).onBinaryFrame(((BinaryFrame)metadata$Entry0).id, ((BinaryFrame)metadata$Entry0).data);
                }
            }
            else if(metadata$Entry0 instanceof TextInformationFrame) {
                IMetadata iMetadata3 = this.metadataCallback;
                if(iMetadata3 instanceof ITextInformationFrame) {
                    iMetadata0 = iMetadata3;
                }
                if(((ITextInformationFrame)iMetadata0) != null) {
                    A.checkNotNullExpressionValue(((TextInformationFrame)metadata$Entry0).id, "id3.id");
                    A.checkNotNullExpressionValue(((TextInformationFrame)metadata$Entry0).value, "id3.value");
                    ((ITextInformationFrame)iMetadata0).onTextInformationFrame(((TextInformationFrame)metadata$Entry0).id, ((TextInformationFrame)metadata$Entry0).value, ((TextInformationFrame)metadata$Entry0).description);
                }
            }
            else if(metadata$Entry0 instanceof UrlLinkFrame) {
                IMetadata iMetadata4 = this.metadataCallback;
                if(iMetadata4 instanceof IUrlLinkFrame) {
                    iMetadata0 = iMetadata4;
                }
                if(((IUrlLinkFrame)iMetadata0) != null) {
                    A.checkNotNullExpressionValue(((UrlLinkFrame)metadata$Entry0).id, "id3.id");
                    A.checkNotNullExpressionValue(((UrlLinkFrame)metadata$Entry0).url, "id3.url");
                    ((IUrlLinkFrame)iMetadata0).onUrlLinkFrame(((UrlLinkFrame)metadata$Entry0).id, ((UrlLinkFrame)metadata$Entry0).url, ((UrlLinkFrame)metadata$Entry0).description);
                }
            }
        }
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public void onPlaybackParametersChanged(r3.L l0) {
        super.onPlaybackParametersChanged(l0);
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public void onPlaybackSuppressionReasonChanged(int v) {
        super.onPlaybackSuppressionReasonChanged(v);
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public void onPlayerError(ExoPlaybackException exoPlaybackException0) {
        A.checkNotNullParameter(exoPlaybackException0, "error");
        PlayerManagerListener playerManagerListener0 = this.listener;
        if(playerManagerListener0 != null) {
            playerManagerListener0.onPlayerError(exoPlaybackException0, 0);
        }
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public void onPlayerStateChanged(boolean z, int v) {
        List list0;
        this.logPlayerState(v, z);
        if(!z || v != 3) {
            this.stopMediaTimeTask();
            OnTimerTaskListener onTimerTaskListener1 = this.timerTaskListener;
            if(onTimerTaskListener1 != null) {
                onTimerTaskListener1.onStopTimerTask();
            }
        }
        else {
            this.startMediaTimeTask();
            OnTimerTaskListener onTimerTaskListener0 = this.timerTaskListener;
            if(onTimerTaskListener0 != null) {
                onTimerTaskListener0.onStartTimerTask();
            }
        }
        switch(v) {
            case 2: {
                PlayerManagerListener playerManagerListener1 = this.listener;
                if(playerManagerListener1 != null) {
                    playerManagerListener1.onStartBuffering();
                    return;
                }
                break;
            }
            case 3: {
                PlayerManagerListener playerManagerListener2 = this.listener;
                if(playerManagerListener2 != null) {
                    playerManagerListener2.onStopBuffering();
                }
                if(!this.isPrepared) {
                    this.isPrepared = true;
                    PlayerManagerListener playerManagerListener3 = this.listener;
                    if(playerManagerListener3 != null) {
                        playerManagerListener3.onPrepared();
                    }
                    PlayerManagerListener playerManagerListener4 = this.listener;
                    if(playerManagerListener4 != null) {
                        f0 f00 = this.getPlayer();
                        if(f00 == null) {
                            list0 = h0.emptyList();
                        }
                        else {
                            list0 = ExoPlayerUtils.getSubtitleList(f00);
                            if(list0 == null) {
                                list0 = h0.emptyList();
                            }
                        }
                        playerManagerListener4.onChangedSubtitleList(list0);
                        return;
                    }
                }
                break;
            }
            default: {
                if(v == 4) {
                    PlayerManagerListener playerManagerListener0 = this.listener;
                    if(playerManagerListener0 != null) {
                        playerManagerListener0.onCompletion();
                    }
                }
            }
        }
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public void onPositionDiscontinuity(int v) {
        f0 f00 = this.getPlayer();
        int v1 = f00 == null ? -1 : f00.getCurrentWindowIndex();
        switch(v) {
            case 0: {
                PlayerLog.d(("DISCONTINUITY_REASON_PERIOD_TRANSITION: " + v1), new Object[0]);
                return;
            }
            case 1: {
                PlayerLog.d(("DISCONTINUITY_REASON_SEEK: " + v1), new Object[0]);
                return;
            }
            case 2: {
                PlayerLog.d(("DISCONTINUITY_REASON_SEEK_ADJUSTMENT: " + v1), new Object[0]);
                return;
            }
            case 3: {
                PlayerLog.d(("DISCONTINUITY_REASON_AD_INSERTION: " + v1), new Object[0]);
                return;
            }
            case 4: {
                PlayerLog.d(("DISCONTINUITY_REASON_INTERNAL: " + v1), new Object[0]);
            }
        }
    }

    @Override  // k4.q
    public void onRenderedFirstFrame() {
        if(!this.isFirstRendered) {
            this.isFirstRendered = true;
            PlayerManagerListener playerManagerListener0 = this.listener;
            if(playerManagerListener0 != null) {
                playerManagerListener0.onRenderedFirstFrame();
            }
            if(this.startedTime > -1L) {
                this.setRenderedFirstFrameElapsedTime(System.currentTimeMillis() - this.startedTime);
            }
        }
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public void onRepeatModeChanged(int v) {
        super.onRepeatModeChanged(v);
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public void onSeekProcessed() {
        super.onSeekProcessed();
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public void onShuffleModeEnabledChanged(boolean z) {
        super.onShuffleModeEnabledChanged(z);
    }

    @Override  // k4.q
    public void onSurfaceSizeChanged(int v, int v1) {
        q.super.onSurfaceSizeChanged(v, v1);
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public void onTimelineChanged(j0 j00, int v) {
        super.onTimelineChanged(j00, v);
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    @Deprecated
    public void onTimelineChanged(j0 j00, Object object0, int v) {
        super.onTimelineChanged(j00, object0, v);
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public void onTracksChanged(TrackGroupArray trackGroupArray0, t t0) {
        super.onTracksChanged(trackGroupArray0, t0);
    }

    @Override  // k4.m
    public void onVideoFrameAboutToBeRendered(long v, long v1, Format format0, MediaFormat mediaFormat0) {
        A.checkNotNullParameter(format0, "format");
        this.runOnDrawFrameCheck();
    }

    @Override  // k4.q
    public void onVideoSizeChanged(int v, int v1, int v2, float f) {
        this.pixelWidthHeightRatio = f;
        float f1 = ((float)v) * f;
        this.setVideoAspectRatio(f1 / ((float)v1));
        PlayerManagerListener playerManagerListener0 = this.listener;
        if(playerManagerListener0 != null) {
            playerManagerListener0.onVideoSizeChanged(d.roundToInt(f1), v1, v2, this.getVideoAspectRatio());
        }
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public void pause(boolean z) {
        PlayerLog.d(("pause(shouldStopLoading=" + z + ')'), new Object[0]);
        this.loadControl.setForceMinBufferUs((z ? 1000000 : 0));
        f0 f00 = this.getPlayer();
        if(f00 != null) {
            f00.setPlayWhenReady(false);
        }
    }

    private final void processMediaTime() {
        PlayerManagerListener playerManagerListener0 = this.listener;
        if(playerManagerListener0 != null) {
            playerManagerListener0.onMediaTime(this.getCurrentPosition(), this.getBufferedPosition(), this.getDuration());
        }
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public void release() {
        PlayerLog.d(("release::" + (this.getPlayer() == null ? "pass" : "execute")), new Object[0]);
        this.updateStartPosition();
        f0 f00 = this.getPlayer();
        if(f00 != null) {
            f00.stop();
            f00.release();
            f00.removeListener(this);
            f00.removeMetadataOutput(this);
            f00.removeVideoListener(this);
            e e0 = this.analyticsListener;
            if(e0 != null) {
                f00.removeAnalyticsListener(e0);
            }
            f00.removeAnalyticsListener(this.videoTrackManager);
            f00.clearVideoFrameMetadataListener(this);
        }
        this.setPlayer(null);
        this.stopMediaTimeTask();
        OnTimerTaskListener onTimerTaskListener0 = this.timerTaskListener;
        if(onTimerTaskListener0 != null) {
            onTimerTaskListener0.onStopTimerTask();
        }
        this.startedTime = -1L;
        this.setFrameRate(0.0f);
        this.isFirstRendered = false;
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public void rerty() {
        this.isPrepared = false;
        f0 f00 = this.getPlayer();
        if(f00 != null) {
            f00.setPlayWhenReady(this.startAutoPlay);
        }
        f0 f01 = this.getPlayer();
        if(f01 != null) {
            f01.setVolume(this.startVolume);
        }
        int v = this.startWindow == -1 ? 0 : 1;
        if(v != 0) {
            f0 f02 = this.getPlayer();
            if(f02 != null) {
                f02.seekTo(this.startWindow, this.startPosition);
            }
        }
        f0 f03 = this.getPlayer();
        if(f03 != null) {
            f03.prepare(this.createConcatenatingMediaSource(this.uris, this.headers, this.getUseCache()), ((boolean)(v ^ 1)), false);
        }
    }

    private final void runOnDrawFrameCheck() {
        PlayerManagerListener playerManagerListener0 = this.listener;
        if(playerManagerListener0 != null) {
            if(Long.compare(this.fpsCountStartNanos, 0L) == 0) {
                this.fpsCountStartNanos = System.nanoTime();
                this.fpsCountFrame = 0;
                return;
            }
            int v = this.fpsCountFrame + 1;
            this.fpsCountFrame = v;
            if(v == 30) {
                long v1 = System.nanoTime();
                this.setFrameRate(((float)(30000000000000L / (v1 - this.fpsCountStartNanos))) / 1000.0f);
                this.fpsCountStartNanos = v1;
                this.fpsCountFrame = 0;
                com.kakao.tv.player.player.ExoPlayerManager.runOnDrawFrameCheck.1 exoPlayerManager$runOnDrawFrameCheck$10 = new Runnable(playerManagerListener0) {
                    final PlayerManagerListener $listener;

                    {
                        ExoPlayerManager.this = exoPlayerManager0;
                        this.$listener = playerManagerListener0;
                        super();
                    }

                    @Override
                    public final void run() {
                        long v = ExoPlayerManager.this.getCurrentPosition();
                        long v1 = ExoPlayerManager.this.getDuration();
                        this.$listener.onUpdateDebugText(v, v1);
                    }
                };
                this.handler.post(exoPlayerManager$runOnDrawFrameCheck$10);
            }
        }
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public void seekParameters(b0 b00) {
        A.checkNotNullParameter(b00, "seekParameters");
        f0 f00 = this.getPlayer();
        if(f00 != null) {
            f00.setSeekParameters(b00);
        }
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public void seekTo(long v) {
        PlayerLog.d(("seekTo(" + v + ')'), new Object[0]);
        f0 f00 = this.getPlayer();
        if(f00 != null) {
            f00.seekTo(v);
        }
    }

    public final void setAnalyticsListener(e e0) {
        A.checkNotNullParameter(e0, "analyticsListener");
        this.analyticsListener = e0;
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public void setDataSource(Map map0, Uri[] arr_uri) {
        A.checkNotNullParameter(arr_uri, "uris");
        StringBuilder stringBuilder0 = new StringBuilder("setDataSource(headers=");
        stringBuilder0.append(map0);
        stringBuilder0.append(", uris=");
        ArrayList arrayList0 = new ArrayList(arr_uri.length);
        for(int v = 0; v < arr_uri.length; ++v) {
            arrayList0.add(arr_uri[v].toString());
        }
        stringBuilder0.append(arrayList0);
        stringBuilder0.append(')');
        PlayerLog.d(stringBuilder0.toString(), new Object[0]);
        this.headers = map0;
        this.uris = kotlin.collections.b0.toList(arr_uri);
        this.startedTime = System.currentTimeMillis();
        this.isFirstRendered = false;
        this.isPrepared = false;
        f0 f00 = this.getPlayer();
        if(f00 != null) {
            f00.prepare(this.createConcatenatingMediaSource(kotlin.collections.b0.toList(arr_uri), map0, this.getUseCache()));
        }
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public void setFrameRate(float f) {
        this.frameRate = f;
    }

    public final void setListener(PlayerManagerListener playerManagerListener0) {
        A.checkNotNullParameter(playerManagerListener0, "listener");
        this.listener = playerManagerListener0;
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public void setMetaDataCallback(IMetadata iMetadata0) {
        this.metadataCallback = iMetadata0;
    }

    public final void setOnTimerTaskListener$kakaotv_player_release(OnTimerTaskListener onTimerTaskListener0) {
        this.timerTaskListener = onTimerTaskListener0;
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public void setPlayer(f0 f00) {
        this.player = f00;
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public void setPlayerSize(int v, int v1) {
        this.videoTrackManager.setPlayerViewSize(v, v1);
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public void setRenderedFirstFrameElapsedTime(long v) {
        this.renderedFirstFrameElapsedTime = v;
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public void setSpeed(float f) {
        f0 f00 = this.getPlayer();
        if(f00 != null) {
            f00.setPlaybackParameters(new r3.L(f));
        }
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public void setSubtitleLanguage(String s) {
        A.checkNotNullParameter(s, "languageCode");
        this.subtitleLanguageCode = s;
        f0 f00 = this.getPlayer();
        if(f00 != null) {
            com.google.android.exoplayer2.trackselection.m m0 = this.trackSelector;
            j j0 = m0.buildUponParameters().setRendererDisabled(ExoPlayerUtils.getSubtitleRendererIndex(f00), A.areEqual(s, "off"));
            if(A.areEqual(s, "off")) {
                s = null;
            }
            m0.setParameters(j0.setPreferredTextLanguage(s).build());
        }
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public void setTargetVideoProfile(VideoProfile videoProfile0) {
        A.checkNotNullParameter(videoProfile0, "targetVideoProfile");
        this.videoTrackManager.setTargetVideoProfile(videoProfile0);
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public void setUseCache(boolean z) {
        this.useCache = z;
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public void setVideoAspectRatio(float f) {
        this.videoAspectRatio = f;
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public void soundOff() {
        f0 f00 = this.getPlayer();
        if(f00 != null) {
            f00.setVolume(0.01f);
        }
        f0 f01 = this.getPlayer();
        if(f01 != null) {
            f01.setVolume(0.0f);
        }
        this.currentVolume = 0.0f;
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public void soundOn() {
        f0 f00 = this.getPlayer();
        if(f00 != null) {
            f00.setVolume(1.0f);
        }
        this.currentVolume = 1.0f;
    }

    @Override  // com.kakao.tv.player.player.BasePlayerManager
    public void start() {
        PlayerLog.d$default(null, new Object[0], 1, null);
        this.loadControl.setForceMinBufferUs(0);
        if(this.currentVolume == 0.0f) {
            this.soundOff();
        }
        else {
            this.soundOn();
        }
        f0 f00 = this.getPlayer();
        if(f00 != null) {
            f00.setPlayWhenReady(true);
        }
    }

    private final void startMediaTimeTask() {
        this.stopMediaTimeTask();
        com.kakao.tv.player.player.ExoPlayerManager.startMediaTimeTask.1 exoPlayerManager$startMediaTimeTask$10 = new Runnable() {
            {
                ExoPlayerManager.this = exoPlayerManager0;
                super();
            }

            @Override
            public final void run() {
                ExoPlayerManager.this.processMediaTime();
            }
        };
        this.timerTask = com.kakao.tv.player.utils.timer.TimerTask.Companion.interval$default(TimerTask.Companion, exoPlayerManager$startMediaTimeTask$10, 500L, 500L, null, null, 24, null);
    }

    private final void stopMediaTimeTask() {
        TimerTask timerTask0 = this.timerTask;
        if(timerTask0 != null) {
            timerTask0.cancel();
        }
        this.timerTask = null;
    }

    private final void updateStartPosition() {
        f0 f00 = this.getPlayer();
        if(f00 != null) {
            this.startVolume = f00.getVolume();
            this.startAutoPlay = f00.getPlayWhenReady();
            this.startWindow = f00.getCurrentWindowIndex();
            this.startPosition = Math.max(0L, f00.getContentPosition());
        }
    }
}

