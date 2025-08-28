package com.kakao.tv.player.view.models;

import com.kakao.tv.common.model.KatzError;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0003\u0004\u0005\u0006\u0007\b\tB\u0007\b\u0002¢\u0006\u0002\u0010\u0002\u0082\u0001\u0007\n\u000B\f\r\u000E\u000F\u0010¨\u0006\u0011"}, d2 = {"Lcom/kakao/tv/player/view/models/PlayerViewState;", "", "()V", "Cover", "DataAlert", "Error", "Finish", "None", "Preparing", "Video", "Lcom/kakao/tv/player/view/models/PlayerViewState$None;", "Lcom/kakao/tv/player/view/models/PlayerViewState$Cover;", "Lcom/kakao/tv/player/view/models/PlayerViewState$DataAlert;", "Lcom/kakao/tv/player/view/models/PlayerViewState$Preparing;", "Lcom/kakao/tv/player/view/models/PlayerViewState$Video;", "Lcom/kakao/tv/player/view/models/PlayerViewState$Finish;", "Lcom/kakao/tv/player/view/models/PlayerViewState$Error;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public abstract class PlayerViewState {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/kakao/tv/player/view/models/PlayerViewState$Cover;", "Lcom/kakao/tv/player/view/models/PlayerViewState;", "()V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Cover extends PlayerViewState {
        public static final Cover INSTANCE;

        static {
            Cover.INSTANCE = new Cover();
        }

        private Cover() {
            super(null);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/kakao/tv/player/view/models/PlayerViewState$DataAlert;", "Lcom/kakao/tv/player/view/models/PlayerViewState;", "()V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class DataAlert extends PlayerViewState {
        public static final DataAlert INSTANCE;

        static {
            DataAlert.INSTANCE = new DataAlert();
        }

        private DataAlert() {
            super(null);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0002¢\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000B"}, d2 = {"Lcom/kakao/tv/player/view/models/PlayerViewState$Error;", "Lcom/kakao/tv/player/view/models/PlayerViewState;", "()V", "Adult", "Alert", "Normal", "Purchase", "Lcom/kakao/tv/player/view/models/PlayerViewState$Error$Normal;", "Lcom/kakao/tv/player/view/models/PlayerViewState$Error$Alert;", "Lcom/kakao/tv/player/view/models/PlayerViewState$Error$Adult;", "Lcom/kakao/tv/player/view/models/PlayerViewState$Error$Purchase;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static abstract class Error extends PlayerViewState {
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001D\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\b¨\u0006\u000B"}, d2 = {"Lcom/kakao/tv/player/view/models/PlayerViewState$Error$Adult;", "Lcom/kakao/tv/player/view/models/PlayerViewState$Error;", "code", "", "url", "message", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getMessage", "getUrl", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
        public static final class Adult extends Error {
            private final String code;
            private final String message;
            private final String url;

            public Adult(String s, String s1, String s2) {
                A.checkNotNullParameter(s, "code");
                A.checkNotNullParameter(s1, "url");
                A.checkNotNullParameter(s2, "message");
                super(null);
                this.code = s;
                this.url = s1;
                this.message = s2;
            }

            public final String getCode() {
                return this.code;
            }

            public final String getMessage() {
                return this.message;
            }

            public final String getUrl() {
                return this.url;
            }
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\n¨\u0006\u000B"}, d2 = {"Lcom/kakao/tv/player/view/models/PlayerViewState$Error$Alert;", "Lcom/kakao/tv/player/view/models/PlayerViewState$Error;", "type", "Lcom/kakao/tv/player/view/models/AlertType;", "message", "", "(Lcom/kakao/tv/player/view/models/AlertType;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getType", "()Lcom/kakao/tv/player/view/models/AlertType;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
        public static final class Alert extends Error {
            private final String message;
            private final AlertType type;

            public Alert(AlertType alertType0, String s) {
                A.checkNotNullParameter(alertType0, "type");
                super(null);
                this.type = alertType0;
                this.message = s;
            }

            public Alert(AlertType alertType0, String s, int v, s s1) {
                if((v & 2) != 0) {
                    s = null;
                }
                this(alertType0, s);
            }

            public final String getMessage() {
                return this.message;
            }

            public final AlertType getType() {
                return this.type;
            }
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\n\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\bR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0013\u0010\u0007\u001A\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\fR\u0013\u0010\u0006\u001A\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\f¨\u0006\u000F"}, d2 = {"Lcom/kakao/tv/player/view/models/PlayerViewState$Error$Normal;", "Lcom/kakao/tv/player/view/models/PlayerViewState$Error;", "buttonType", "", "errorMessage", "", "linkLabel", "link", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getButtonType", "()I", "getErrorMessage", "()Ljava/lang/String;", "getLink", "getLinkLabel", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
        public static final class Normal extends Error {
            private final int buttonType;
            private final String errorMessage;
            private final String link;
            private final String linkLabel;

            public Normal(int v, String s, String s1, String s2) {
                A.checkNotNullParameter(s, "errorMessage");
                super(null);
                this.buttonType = v;
                this.errorMessage = s;
                this.linkLabel = s1;
                this.link = s2;
            }

            public Normal(int v, String s, String s1, String s2, int v1, s s3) {
                if((v1 & 4) != 0) {
                    s1 = null;
                }
                if((v1 & 8) != 0) {
                    s2 = null;
                }
                this(v, s, s1, s2);
            }

            public final int getButtonType() {
                return this.buttonType;
            }

            public final String getErrorMessage() {
                return this.errorMessage;
            }

            public final String getLink() {
                return this.link;
            }

            public final String getLinkLabel() {
                return this.linkLabel;
            }
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000F\b\u0016\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004B!\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\tR\u0013\u0010\u0007\u001A\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\u000BR\u0013\u0010\b\u001A\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000B¨\u0006\u000E"}, d2 = {"Lcom/kakao/tv/player/view/models/PlayerViewState$Error$Purchase;", "Lcom/kakao/tv/player/view/models/PlayerViewState$Error;", "data", "Lcom/kakao/tv/common/model/KatzError;", "(Lcom/kakao/tv/common/model/KatzError;)V", "message", "", "checkUrl", "metaUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCheckUrl", "()Ljava/lang/String;", "getMessage", "getMetaUrl", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
        public static final class Purchase extends Error {
            private final String checkUrl;
            private final String message;
            private final String metaUrl;

            public Purchase(KatzError katzError0) {
                A.checkNotNullParameter(katzError0, "data");
                this(katzError0.getMessage(), katzError0.getCheckUrl(), katzError0.getMetaUrl());
            }

            public Purchase(String s, String s1, String s2) {
                A.checkNotNullParameter(s, "message");
                super(null);
                this.message = s;
                this.checkUrl = s1;
                this.metaUrl = s2;
            }

            public final String getCheckUrl() {
                return this.checkUrl;
            }

            public final String getMessage() {
                return this.message;
            }

            public final String getMetaUrl() {
                return this.metaUrl;
            }
        }

        private Error() {
            super(null);
        }

        public Error(s s0) {
            this();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/kakao/tv/player/view/models/PlayerViewState$Finish;", "Lcom/kakao/tv/player/view/models/PlayerViewState;", "()V", "Clip", "Live", "Purchase", "Lcom/kakao/tv/player/view/models/PlayerViewState$Finish$Clip;", "Lcom/kakao/tv/player/view/models/PlayerViewState$Finish$Live;", "Lcom/kakao/tv/player/view/models/PlayerViewState$Finish$Purchase;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static abstract class Finish extends PlayerViewState {
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/kakao/tv/player/view/models/PlayerViewState$Finish$Clip;", "Lcom/kakao/tv/player/view/models/PlayerViewState$Finish;", "()V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
        public static final class Clip extends Finish {
            public static final Clip INSTANCE;

            static {
                Clip.INSTANCE = new Clip();
            }

            private Clip() {
                super(null);
            }
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/tv/player/view/models/PlayerViewState$Finish$Live;", "Lcom/kakao/tv/player/view/models/PlayerViewState$Finish;", "fromError", "", "(Z)V", "getFromError", "()Z", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
        public static final class Live extends Finish {
            private final boolean fromError;

            public Live(boolean z) {
                super(null);
                this.fromError = z;
            }

            public final boolean getFromError() {
                return this.fromError;
            }
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/kakao/tv/player/view/models/PlayerViewState$Finish$Purchase;", "Lcom/kakao/tv/player/view/models/PlayerViewState$Finish;", "()V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
        public static final class com.kakao.tv.player.view.models.PlayerViewState.Finish.Purchase extends Finish {
            public static final com.kakao.tv.player.view.models.PlayerViewState.Finish.Purchase INSTANCE;

            static {
                com.kakao.tv.player.view.models.PlayerViewState.Finish.Purchase.INSTANCE = new com.kakao.tv.player.view.models.PlayerViewState.Finish.Purchase();
            }

            private com.kakao.tv.player.view.models.PlayerViewState.Finish.Purchase() {
                super(null);
            }
        }

        private Finish() {
            super(null);
        }

        public Finish(s s0) {
            this();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/kakao/tv/player/view/models/PlayerViewState$None;", "Lcom/kakao/tv/player/view/models/PlayerViewState;", "()V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class None extends PlayerViewState {
        public static final None INSTANCE;

        static {
            None.INSTANCE = new None();
        }

        private None() {
            super(null);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/kakao/tv/player/view/models/PlayerViewState$Preparing;", "Lcom/kakao/tv/player/view/models/PlayerViewState;", "()V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Preparing extends PlayerViewState {
        public static final Preparing INSTANCE;

        static {
            Preparing.INSTANCE = new Preparing();
        }

        private Preparing() {
            super(null);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/kakao/tv/player/view/models/PlayerViewState$Video;", "Lcom/kakao/tv/player/view/models/PlayerViewState;", "()V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Video extends PlayerViewState {
        public static final Video INSTANCE;

        static {
            Video.INSTANCE = new Video();
        }

        private Video() {
            super(null);
        }
    }

    private PlayerViewState() {
        super();
    }

    public PlayerViewState(s s0) {
        this();
    }
}

