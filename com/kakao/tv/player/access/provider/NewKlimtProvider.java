package com.kakao.tv.player.access.provider;

import U7.l;
import U7.p;
import com.google.gson.k;
import com.kakao.tv.player.KakaoTVSDK;
import com.kakao.tv.player.access.HttpProvider;
import com.kakao.tv.player.access.NewBaseProvider;
import com.kakao.tv.player.cookie.KTVCookieManager;
import com.kakao.tv.player.models.klimt.AgeAuth;
import com.kakao.tv.player.models.livelink.LiveStat;
import com.kakao.tv.player.models.relate.RelateClipLinks;
import com.kakao.tv.player.network.request.base.Response;
import com.kakao.tv.player.network.request.http.ApplicationInfo;
import com.kakao.tv.player.network.request.http.HttpRequest.Builder;
import com.kakao.tv.player.network.request.http.HttpRequest;
import com.kakao.tv.player.network.url.UrlBuilder;
import com.kakao.tv.player.utils.GsonFactory;
import com.kakao.tv.player.utils.PlayerLog;
import com.kakao.tv.player.utils.TiaraUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 %2\u00020\u0001:\u0001%B\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0007\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00062\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004H\u0002\u00A2\u0006\u0004\b\u0007\u0010\bJ_\u0010\u0013\u001A\u00020\u000F2\u0006\u0010\t\u001A\u00020\u00042\u0006\u0010\n\u001A\u00020\u00042\u0006\u0010\u000B\u001A\u00020\u00042\u0006\u0010\f\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u00042\u0012\u0010\u0010\u001A\u000E\u0012\u0004\u0012\u00020\u000E\u0012\u0004\u0012\u00020\u000F0\r2\u0012\u0010\u0012\u001A\u000E\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000F0\r\u00A2\u0006\u0004\b\u0013\u0010\u0014JG\u0010\u0017\u001A\u00020\u000F2\u0006\u0010\u0015\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u00042\u0012\u0010\u0010\u001A\u000E\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000F0\r2\u0012\u0010\u0012\u001A\u000E\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000F0\r\u00A2\u0006\u0004\b\u0017\u0010\u0018JG\u0010\u001B\u001A\u00020\u000F2\u0006\u0010\u0019\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u00042\u0012\u0010\u0010\u001A\u000E\u0012\u0004\u0012\u00020\u001A\u0012\u0004\u0012\u00020\u000F0\r2\u0012\u0010\u0012\u001A\u000E\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000F0\r\u00A2\u0006\u0004\b\u001B\u0010\u0018JG\u0010\u001F\u001A\u00020\u000F2\u0006\u0010\u001D\u001A\u00020\u001C2\b\u0010\u0005\u001A\u0004\u0018\u00010\u00042\u0012\u0010\u0010\u001A\u000E\u0012\u0004\u0012\u00020\u001E\u0012\u0004\u0012\u00020\u000F0\r2\u0012\u0010\u0012\u001A\u000E\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000F0\r\u00A2\u0006\u0004\b\u001F\u0010 J_\u0010!\u001A\u00020\u000F2\u0006\u0010\u0019\u001A\u00020\u00042\u0006\u0010\n\u001A\u00020\u00042\u0006\u0010\u000B\u001A\u00020\u00042\u0006\u0010\f\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u00042\u0012\u0010\u0010\u001A\u000E\u0012\u0004\u0012\u00020\u000E\u0012\u0004\u0012\u00020\u000F0\r2\u0012\u0010\u0012\u001A\u000E\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000F0\r\u00A2\u0006\u0004\b!\u0010\u0014R\u0014\u0010$\u001A\u00020\u00048TX\u0094\u0004\u00A2\u0006\u0006\u001A\u0004\b\"\u0010#\u00A8\u0006&"}, d2 = {"Lcom/kakao/tv/player/access/provider/NewKlimtProvider;", "Lcom/kakao/tv/player/access/NewBaseProvider;", "<init>", "()V", "", "token", "", "createHeaderData", "(Ljava/lang/String;)Ljava/util/Map;", "clipLinkId", "service", "section", "uuid", "Lkotlin/Function1;", "Lcom/kakao/tv/player/models/relate/RelateClipLinks;", "Lkotlin/L;", "onSuccess", "", "onFail", "loadRelatedClipLinks", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LU7/l;LU7/l;)V", "path", "Lcom/kakao/tv/player/models/klimt/AgeAuth;", "loadDirectUrl", "(Ljava/lang/String;Ljava/lang/String;LU7/l;LU7/l;)V", "liveLinkId", "Lcom/kakao/tv/player/models/livelink/LiveStat;", "loadLiveStat", "", "channelId", "Lcom/kakao/tv/player/network/request/base/Response;", "postAddPlusFriendChannels", "(JLjava/lang/String;LU7/l;LU7/l;)V", "loadRecommendedClipLinks", "getHostName", "()Ljava/lang/String;", "hostName", "Companion", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class NewKlimtProvider extends NewBaseProvider {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\n\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000B"}, d2 = {"Lcom/kakao/tv/player/access/provider/NewKlimtProvider$Companion;", "", "()V", "CLIP_LINK_FIELDS", "", "LIVE_LINK_FIELDS", "LIVE_STAT_FIELDS", "PATH_LINK_ID", "RECOMMEND_LIST_SIZE", "", "TAG", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    public static final String CLIP_LINK_FIELDS = "fbId,channel,id,plusFriendProfile,channelSkinData,hasPlusFriend,friendChannel,clip,thumbnailUrl,coverThumbnailUrl,seekUrl,status,duration,ageLimit,playCount,commentCount,wasLive,isVertical,videoOutputList,rating";
    public static final Companion Companion = null;
    public static final String LIVE_LINK_FIELDS = "fbId,channel,id,plusFriendProfile,channelSkinData,hasPlusFriend,friendChannel,live,thumbnailUrl,coverThumbnailUrl,liveType,status,ageLimit,coverThumbnailUrl,ccuCount,needPassword,liveProfileList,liveAdditionalData,rating";
    private static final String LIVE_STAT_FIELDS = "ccuCount,displayTitle";
    private static final String PATH_LINK_ID = "LINK_ID";
    private static final int RECOMMEND_LIST_SIZE = 10;
    private static final String TAG = "NewKlimtProvider";

    static {
        NewKlimtProvider.Companion = new Companion(null);
    }

    public NewKlimtProvider() {
        super();
    }

    private final Map createHeaderData(String s) {
        Map map0 = new HashMap();
        ((HashMap)map0).put("from", ApplicationInfo.INSTANCE.getFrom());
        if(s != null && s.length() != 0) {
            ((HashMap)map0).put("Authorization", s);
        }
        ((HashMap)map0).put("Logger-Type", "kakaotv/http");
        KTVCookieManager.INSTANCE.putCookie(((HashMap)map0));
        return map0;
    }

    @Override  // com.kakao.tv.player.access.NewBaseProvider
    public String getHostName() {
        return KakaoTVSDK.getConfig().getPhaseData().getKlimtHost();
    }

    public final void loadDirectUrl(String s, String s1, l l0, l l1) {
        A.checkNotNullParameter(s, "path");
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l1, "onFail");
        String s2 = UrlBuilder.Companion.builder().host(this.getHostName()).path(s).pathVariable("isApp", Boolean.TRUE).build().toUriString();
        if(s1 == null) {
            s1 = "";
        }
        Map map0 = this.createHeaderData(s1);
        PlayerLog.d(("loadDirectUrl: (" + s2 + ')'), new Object[0]);
        kotlinx.coroutines.l.launch$default(this, null, null, new p(HttpRequest.Companion.builder(s2).headers(map0).build(), l0, l1, null) {
            final l $onFailure;
            final l $onSuccess;
            final HttpRequest $this_execute;
            Object L$0;
            int label;

            {
                HttpProvider.this = httpProvider0;
                this.$this_execute = httpRequest0;
                this.$onSuccess = l0;
                this.$onFailure = l1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                A.checkNotNullParameter(d0, "completion");
                return new com.kakao.tv.player.access.provider.NewKlimtProvider.loadDirectUrl..inlined.execute.1(HttpProvider.this, this.$this_execute, this.$onSuccess, this.$onFailure, d0);
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return ((com.kakao.tv.player.access.provider.NewKlimtProvider.loadDirectUrl..inlined.execute.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        try {
                            Response response0 = this.$this_execute.request();
                            if(response0.isSuccess()) {
                                com.kakao.tv.player.access.provider.NewKlimtProvider.loadDirectUrl..inlined.execute.1.1 newKlimtProvider$loadDirectUrl$$inlined$execute$1$10 = new p(GsonFactory.INSTANCE.getGsonForApi().fromJson(response0.getBodyString(), AgeAuth.class), null) {
                                    final Object $result;
                                    int label;

                                    {
                                        com.kakao.tv.player.access.provider.NewKlimtProvider.loadDirectUrl..inlined.execute.1.this = newKlimtProvider$loadDirectUrl$$inlined$execute$10;
                                        this.$result = object0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        A.checkNotNullParameter(d0, "completion");
                                        return new com.kakao.tv.player.access.provider.NewKlimtProvider.loadDirectUrl..inlined.execute.1.1(com.kakao.tv.player.access.provider.NewKlimtProvider.loadDirectUrl..inlined.execute.1.this, this.$result, d0);
                                    }

                                    @Override  // U7.p
                                    public final Object invoke(Object object0, Object object1) {
                                        return ((com.kakao.tv.player.access.provider.NewKlimtProvider.loadDirectUrl..inlined.execute.1.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        if(this.label != 0) {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                        r.throwOnFailure(object0);
                                        com.kakao.tv.player.access.provider.NewKlimtProvider.loadDirectUrl..inlined.execute.1.this.$onSuccess.invoke(this.$result);
                                        return L.INSTANCE;
                                    }
                                };
                                this.label = 1;
                                if(j.withContext(j0.getMain(), newKlimtProvider$loadDirectUrl$$inlined$execute$1$10, this) == object1) {
                                    return object1;
                                }
                            }
                            else {
                                Throwable throwable0 = HttpProvider.this.catchError(response0);
                                if(throwable0 == null) {
                                    PlayerLog.e(("invoke unhandled error response " + response0));
                                    return L.INSTANCE;
                                }
                                this.label = 2;
                                if(HttpProvider.this.onError(throwable0, this.$onFailure, this) == object1) {
                                    return object1;
                                }
                            }
                        }
                        catch(Exception exception0) {
                        label_22:
                            this.label = 3;
                            if(HttpProvider.this.onError(exception0, this.$onFailure, this) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: 
                    case 2: {
                        try {
                            r.throwOnFailure(object0);
                            return L.INSTANCE;
                        }
                        catch(Exception exception0) {
                            goto label_22;
                        }
                    }
                    case 3: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
    }

    public final void loadLiveStat(String s, String s1, l l0, l l1) {
        A.checkNotNullParameter(s, "liveLinkId");
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l1, "onFail");
        String s2 = UrlBuilder.Companion.builder().host(this.getHostName()).path("/api/v1/app/livelinks/{LINK_ID}/stat").pathVariable("LINK_ID", s).query("fields", "ccuCount,displayTitle").build().toUriString();
        if(s1 == null) {
            s1 = "";
        }
        Map map0 = this.createHeaderData(s1);
        kotlinx.coroutines.l.launch$default(this, null, null, new p(HttpRequest.Companion.builder(s2).headers(map0).build(), l0, l1, null) {
            final l $onFailure;
            final l $onSuccess;
            final HttpRequest $this_execute;
            Object L$0;
            int label;

            {
                HttpProvider.this = httpProvider0;
                this.$this_execute = httpRequest0;
                this.$onSuccess = l0;
                this.$onFailure = l1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                A.checkNotNullParameter(d0, "completion");
                return new com.kakao.tv.player.access.provider.NewKlimtProvider.loadLiveStat..inlined.execute.1(HttpProvider.this, this.$this_execute, this.$onSuccess, this.$onFailure, d0);
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return ((com.kakao.tv.player.access.provider.NewKlimtProvider.loadLiveStat..inlined.execute.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        try {
                            Response response0 = this.$this_execute.request();
                            if(response0.isSuccess()) {
                                com.kakao.tv.player.access.provider.NewKlimtProvider.loadLiveStat..inlined.execute.1.1 newKlimtProvider$loadLiveStat$$inlined$execute$1$10 = new p(GsonFactory.INSTANCE.getGsonForApi().fromJson(response0.getBodyString(), LiveStat.class), null) {
                                    final Object $result;
                                    int label;

                                    {
                                        com.kakao.tv.player.access.provider.NewKlimtProvider.loadLiveStat..inlined.execute.1.this = newKlimtProvider$loadLiveStat$$inlined$execute$10;
                                        this.$result = object0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        A.checkNotNullParameter(d0, "completion");
                                        return new com.kakao.tv.player.access.provider.NewKlimtProvider.loadLiveStat..inlined.execute.1.1(com.kakao.tv.player.access.provider.NewKlimtProvider.loadLiveStat..inlined.execute.1.this, this.$result, d0);
                                    }

                                    @Override  // U7.p
                                    public final Object invoke(Object object0, Object object1) {
                                        return ((com.kakao.tv.player.access.provider.NewKlimtProvider.loadLiveStat..inlined.execute.1.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        if(this.label != 0) {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                        r.throwOnFailure(object0);
                                        com.kakao.tv.player.access.provider.NewKlimtProvider.loadLiveStat..inlined.execute.1.this.$onSuccess.invoke(this.$result);
                                        return L.INSTANCE;
                                    }
                                };
                                this.label = 1;
                                if(j.withContext(j0.getMain(), newKlimtProvider$loadLiveStat$$inlined$execute$1$10, this) == object1) {
                                    return object1;
                                }
                            }
                            else {
                                Throwable throwable0 = HttpProvider.this.catchError(response0);
                                if(throwable0 == null) {
                                    PlayerLog.e(("invoke unhandled error response " + response0));
                                    return L.INSTANCE;
                                }
                                this.label = 2;
                                if(HttpProvider.this.onError(throwable0, this.$onFailure, this) == object1) {
                                    return object1;
                                }
                            }
                        }
                        catch(Exception exception0) {
                        label_22:
                            this.label = 3;
                            if(HttpProvider.this.onError(exception0, this.$onFailure, this) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: 
                    case 2: {
                        try {
                            r.throwOnFailure(object0);
                            return L.INSTANCE;
                        }
                        catch(Exception exception0) {
                            goto label_22;
                        }
                    }
                    case 3: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
    }

    public final void loadRecommendedClipLinks(String s, String s1, String s2, String s3, String s4, l l0, l l1) {
        A.checkNotNullParameter(s, "liveLinkId");
        A.checkNotNullParameter(s1, "service");
        A.checkNotNullParameter(s2, "section");
        A.checkNotNullParameter(s3, "uuid");
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l1, "onFail");
        String s5 = UrlBuilder.Companion.builder().host(this.getHostName()).path("/api/v1/app/livelinks/{LINK_ID}/recommended/cliplinks").pathVariable("LINK_ID", s).query("service", s1).query("section", s2).query("uuid", s3).query("page", 1).query("size", 10).query("fields", "fbId,channel,id,plusFriendProfile,channelSkinData,hasPlusFriend,friendChannel,clip,thumbnailUrl,coverThumbnailUrl,seekUrl,status,duration,ageLimit,playCount,commentCount,wasLive,isVertical,videoOutputList,rating").query("tiaraUuid", TiaraUtils.INSTANCE.getUUID()).build().toUriString();
        PlayerLog.d(("loadRecommendedClipLinks:" + s5), new Object[0]);
        if(s4 == null) {
            s4 = "";
        }
        Map map0 = this.createHeaderData(s4);
        kotlinx.coroutines.l.launch$default(this, null, null, new p(HttpRequest.Companion.builder(s5).headers(map0).build(), l0, l1, null) {
            final l $onFailure;
            final l $onSuccess;
            final HttpRequest $this_execute;
            Object L$0;
            int label;

            {
                HttpProvider.this = httpProvider0;
                this.$this_execute = httpRequest0;
                this.$onSuccess = l0;
                this.$onFailure = l1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                A.checkNotNullParameter(d0, "completion");
                return new com.kakao.tv.player.access.provider.NewKlimtProvider.loadRecommendedClipLinks..inlined.execute.1(HttpProvider.this, this.$this_execute, this.$onSuccess, this.$onFailure, d0);
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return ((com.kakao.tv.player.access.provider.NewKlimtProvider.loadRecommendedClipLinks..inlined.execute.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        try {
                            Response response0 = this.$this_execute.request();
                            if(response0.isSuccess()) {
                                com.kakao.tv.player.access.provider.NewKlimtProvider.loadRecommendedClipLinks..inlined.execute.1.1 newKlimtProvider$loadRecommendedClipLinks$$inlined$execute$1$10 = new p(GsonFactory.INSTANCE.getGsonForApi().fromJson(response0.getBodyString(), RelateClipLinks.class), null) {
                                    final Object $result;
                                    int label;

                                    {
                                        com.kakao.tv.player.access.provider.NewKlimtProvider.loadRecommendedClipLinks..inlined.execute.1.this = newKlimtProvider$loadRecommendedClipLinks$$inlined$execute$10;
                                        this.$result = object0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        A.checkNotNullParameter(d0, "completion");
                                        return new com.kakao.tv.player.access.provider.NewKlimtProvider.loadRecommendedClipLinks..inlined.execute.1.1(com.kakao.tv.player.access.provider.NewKlimtProvider.loadRecommendedClipLinks..inlined.execute.1.this, this.$result, d0);
                                    }

                                    @Override  // U7.p
                                    public final Object invoke(Object object0, Object object1) {
                                        return ((com.kakao.tv.player.access.provider.NewKlimtProvider.loadRecommendedClipLinks..inlined.execute.1.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        if(this.label != 0) {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                        r.throwOnFailure(object0);
                                        com.kakao.tv.player.access.provider.NewKlimtProvider.loadRecommendedClipLinks..inlined.execute.1.this.$onSuccess.invoke(this.$result);
                                        return L.INSTANCE;
                                    }
                                };
                                this.label = 1;
                                if(j.withContext(j0.getMain(), newKlimtProvider$loadRecommendedClipLinks$$inlined$execute$1$10, this) == object1) {
                                    return object1;
                                }
                            }
                            else {
                                Throwable throwable0 = HttpProvider.this.catchError(response0);
                                if(throwable0 == null) {
                                    PlayerLog.e(("invoke unhandled error response " + response0));
                                    return L.INSTANCE;
                                }
                                this.label = 2;
                                if(HttpProvider.this.onError(throwable0, this.$onFailure, this) == object1) {
                                    return object1;
                                }
                            }
                        }
                        catch(Exception exception0) {
                        label_22:
                            this.label = 3;
                            if(HttpProvider.this.onError(exception0, this.$onFailure, this) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: 
                    case 2: {
                        try {
                            r.throwOnFailure(object0);
                            return L.INSTANCE;
                        }
                        catch(Exception exception0) {
                            goto label_22;
                        }
                    }
                    case 3: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
    }

    public final void loadRelatedClipLinks(String s, String s1, String s2, String s3, String s4, l l0, l l1) {
        A.checkNotNullParameter(s, "clipLinkId");
        A.checkNotNullParameter(s1, "service");
        A.checkNotNullParameter(s2, "section");
        A.checkNotNullParameter(s3, "uuid");
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l1, "onFail");
        String s5 = UrlBuilder.Companion.builder().host(this.getHostName()).path("/api/v3/app/cliplinks/{LINK_ID}/related/cliplinks").pathVariable("LINK_ID", s).query("service", s1).query("section", s2).query("uuid", s3).query("page", 1).query("size", 10).query("fields", "fbId,channel,id,plusFriendProfile,channelSkinData,hasPlusFriend,friendChannel,clip,thumbnailUrl,coverThumbnailUrl,seekUrl,status,duration,ageLimit,playCount,commentCount,wasLive,isVertical,videoOutputList,rating").query("tiaraUuid", TiaraUtils.INSTANCE.getUUID()).build().toUriString();
        PlayerLog.d(("loadRelatedClipLinks:" + s5), new Object[0]);
        if(s4 == null) {
            s4 = "";
        }
        Map map0 = this.createHeaderData(s4);
        kotlinx.coroutines.l.launch$default(this, null, null, new p(HttpRequest.Companion.builder(s5).headers(map0).build(), l0, l1, null) {
            final l $onFailure;
            final l $onSuccess;
            final HttpRequest $this_execute;
            Object L$0;
            int label;

            {
                HttpProvider.this = httpProvider0;
                this.$this_execute = httpRequest0;
                this.$onSuccess = l0;
                this.$onFailure = l1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                A.checkNotNullParameter(d0, "completion");
                return new com.kakao.tv.player.access.provider.NewKlimtProvider.loadRelatedClipLinks..inlined.execute.1(HttpProvider.this, this.$this_execute, this.$onSuccess, this.$onFailure, d0);
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return ((com.kakao.tv.player.access.provider.NewKlimtProvider.loadRelatedClipLinks..inlined.execute.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        try {
                            Response response0 = this.$this_execute.request();
                            if(response0.isSuccess()) {
                                com.kakao.tv.player.access.provider.NewKlimtProvider.loadRelatedClipLinks..inlined.execute.1.1 newKlimtProvider$loadRelatedClipLinks$$inlined$execute$1$10 = new p(GsonFactory.INSTANCE.getGsonForApi().fromJson(response0.getBodyString(), RelateClipLinks.class), null) {
                                    final Object $result;
                                    int label;

                                    {
                                        com.kakao.tv.player.access.provider.NewKlimtProvider.loadRelatedClipLinks..inlined.execute.1.this = newKlimtProvider$loadRelatedClipLinks$$inlined$execute$10;
                                        this.$result = object0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        A.checkNotNullParameter(d0, "completion");
                                        return new com.kakao.tv.player.access.provider.NewKlimtProvider.loadRelatedClipLinks..inlined.execute.1.1(com.kakao.tv.player.access.provider.NewKlimtProvider.loadRelatedClipLinks..inlined.execute.1.this, this.$result, d0);
                                    }

                                    @Override  // U7.p
                                    public final Object invoke(Object object0, Object object1) {
                                        return ((com.kakao.tv.player.access.provider.NewKlimtProvider.loadRelatedClipLinks..inlined.execute.1.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        if(this.label != 0) {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                        r.throwOnFailure(object0);
                                        com.kakao.tv.player.access.provider.NewKlimtProvider.loadRelatedClipLinks..inlined.execute.1.this.$onSuccess.invoke(this.$result);
                                        return L.INSTANCE;
                                    }
                                };
                                this.label = 1;
                                if(j.withContext(j0.getMain(), newKlimtProvider$loadRelatedClipLinks$$inlined$execute$1$10, this) == object1) {
                                    return object1;
                                }
                            }
                            else {
                                Throwable throwable0 = HttpProvider.this.catchError(response0);
                                if(throwable0 == null) {
                                    PlayerLog.e(("invoke unhandled error response " + response0));
                                    return L.INSTANCE;
                                }
                                this.label = 2;
                                if(HttpProvider.this.onError(throwable0, this.$onFailure, this) == object1) {
                                    return object1;
                                }
                            }
                        }
                        catch(Exception exception0) {
                        label_22:
                            this.label = 3;
                            if(HttpProvider.this.onError(exception0, this.$onFailure, this) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: 
                    case 2: {
                        try {
                            r.throwOnFailure(object0);
                            return L.INSTANCE;
                        }
                        catch(Exception exception0) {
                            goto label_22;
                        }
                    }
                    case 3: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
    }

    public final void postAddPlusFriendChannels(long v, String s, l l0, l l1) {
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l1, "onFail");
        String s1 = UrlBuilder.Companion.builder().host(this.getHostName()).path("/api/v1/app/auth/friendchannels").build().toUriString();
        if(s == null) {
            s = "";
        }
        Map map0 = this.createHeaderData(s);
        k k0 = new k();
        k0.addProperty("id", v);
        Builder httpRequest$Builder0 = HttpRequest.Companion.builder(s1).headers(map0).method("POST");
        String s2 = k0.toString();
        A.checkNotNullExpressionValue(s2, "jsonObject.toString()");
        kotlinx.coroutines.l.launch$default(this, null, null, new p(httpRequest$Builder0.bodyString(s2).build(), l0, l1, null) {
            final l $onFailure;
            final l $onSuccess;
            final HttpRequest $this_execute;
            Object L$0;
            int label;

            {
                HttpProvider.this = httpProvider0;
                this.$this_execute = httpRequest0;
                this.$onSuccess = l0;
                this.$onFailure = l1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                A.checkNotNullParameter(d0, "completion");
                return new com.kakao.tv.player.access.provider.NewKlimtProvider.postAddPlusFriendChannels..inlined.execute.1(HttpProvider.this, this.$this_execute, this.$onSuccess, this.$onFailure, d0);
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return ((com.kakao.tv.player.access.provider.NewKlimtProvider.postAddPlusFriendChannels..inlined.execute.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        try {
                            Response response0 = this.$this_execute.request();
                            if(response0.isSuccess()) {
                                com.kakao.tv.player.access.provider.NewKlimtProvider.postAddPlusFriendChannels..inlined.execute.1.1 newKlimtProvider$postAddPlusFriendChannels$$inlined$execute$1$10 = new p(GsonFactory.INSTANCE.getGsonForApi().fromJson(response0.getBodyString(), Response.class), null) {
                                    final Object $result;
                                    int label;

                                    {
                                        com.kakao.tv.player.access.provider.NewKlimtProvider.postAddPlusFriendChannels..inlined.execute.1.this = newKlimtProvider$postAddPlusFriendChannels$$inlined$execute$10;
                                        this.$result = object0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        A.checkNotNullParameter(d0, "completion");
                                        return new com.kakao.tv.player.access.provider.NewKlimtProvider.postAddPlusFriendChannels..inlined.execute.1.1(com.kakao.tv.player.access.provider.NewKlimtProvider.postAddPlusFriendChannels..inlined.execute.1.this, this.$result, d0);
                                    }

                                    @Override  // U7.p
                                    public final Object invoke(Object object0, Object object1) {
                                        return ((com.kakao.tv.player.access.provider.NewKlimtProvider.postAddPlusFriendChannels..inlined.execute.1.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        if(this.label != 0) {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                        r.throwOnFailure(object0);
                                        com.kakao.tv.player.access.provider.NewKlimtProvider.postAddPlusFriendChannels..inlined.execute.1.this.$onSuccess.invoke(this.$result);
                                        return L.INSTANCE;
                                    }
                                };
                                this.label = 1;
                                if(j.withContext(j0.getMain(), newKlimtProvider$postAddPlusFriendChannels$$inlined$execute$1$10, this) == object1) {
                                    return object1;
                                }
                            }
                            else {
                                Throwable throwable0 = HttpProvider.this.catchError(response0);
                                if(throwable0 == null) {
                                    PlayerLog.e(("invoke unhandled error response " + response0));
                                    return L.INSTANCE;
                                }
                                this.label = 2;
                                if(HttpProvider.this.onError(throwable0, this.$onFailure, this) == object1) {
                                    return object1;
                                }
                            }
                        }
                        catch(Exception exception0) {
                        label_22:
                            this.label = 3;
                            if(HttpProvider.this.onError(exception0, this.$onFailure, this) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: 
                    case 2: {
                        try {
                            r.throwOnFailure(object0);
                            return L.INSTANCE;
                        }
                        catch(Exception exception0) {
                            goto label_22;
                        }
                    }
                    case 3: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
    }
}

