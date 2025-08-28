package com.kakao.tv.player.factory;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\bf\u0018\u0000 \u00042\u00020\u0001:\u0002\u0004\u0005J\b\u0010\u0002\u001A\u00020\u0003H&¨\u0006\u0006"}, d2 = {"Lcom/kakao/tv/player/factory/IFactory;", "", "getType", "", "Companion", "Type", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public interface IFactory {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\t\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\n\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u000B\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/kakao/tv/player/factory/IFactory$Companion;", "", "()V", "COVER_TYPE", "", "FEED_CONTROL_TYPE", "INTRO_CONTROL_TYPE", "LIVE_CONTROL_TYPE", "LIVE_FINISHED_TYPE", "PURCHASE_TYPE", "VOD_CONTROL_TYPE", "VOD_FINISHED_TYPE", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        static final Companion $$INSTANCE = null;
        public static final String COVER_TYPE = "COVER_TYPE";
        public static final String FEED_CONTROL_TYPE = "FEED_CONTROL_TYPE";
        public static final String INTRO_CONTROL_TYPE = "INTRO_CONTROL_TYPE";
        public static final String LIVE_CONTROL_TYPE = "LIVE_CONTROL_TYPE";
        public static final String LIVE_FINISHED_TYPE = "LIVE_FINISHED_TYPE";
        public static final String PURCHASE_TYPE = "PURCHASE_TYPE";
        public static final String VOD_CONTROL_TYPE = "VOD_CONTROL_TYPE";
        public static final String VOD_FINISHED_TYPE = "VOD_FINISHED_TYPE";

        static {
            Companion.$$INSTANCE = new Companion();
        }

        private Companion() {
            super();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001B\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/kakao/tv/player/factory/IFactory$Type;", "", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public @interface Type {
    }

    public static final String COVER_TYPE = "COVER_TYPE";
    public static final Companion Companion = null;
    public static final String FEED_CONTROL_TYPE = "FEED_CONTROL_TYPE";
    public static final String INTRO_CONTROL_TYPE = "INTRO_CONTROL_TYPE";
    public static final String LIVE_CONTROL_TYPE = "LIVE_CONTROL_TYPE";
    public static final String LIVE_FINISHED_TYPE = "LIVE_FINISHED_TYPE";
    public static final String PURCHASE_TYPE = "PURCHASE_TYPE";
    public static final String VOD_CONTROL_TYPE = "VOD_CONTROL_TYPE";
    public static final String VOD_FINISHED_TYPE = "VOD_FINISHED_TYPE";

    static {
        IFactory.Companion = Companion.$$INSTANCE;
    }

    String getType();
}

