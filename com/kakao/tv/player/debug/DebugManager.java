package com.kakao.tv.player.debug;

import kotlin.Metadata;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/kakao/tv/player/debug/DebugManager;", "", "()V", "Companion", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class DebugManager {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001A\u00020\b2\u0006\u0010\t\u001A\u00020\nH\u0007R\u000E\u0010\u0003\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000B"}, d2 = {"Lcom/kakao/tv/player/debug/DebugManager$Companion;", "", "()V", "IGNORE_ADVERTISEMENT", "", "INTERVAL_DEFAULT", "", "getPlayerState", "", "state", "", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final String getPlayerState(int v) {
            switch(v) {
                case -1: {
                    return "ERROR";
                }
                case 0: {
                    return "IDLE";
                }
                case 1: {
                    return "PREPARING";
                }
                case 2: {
                    return "PREPARED";
                }
                case 3: {
                    return "PLAYING";
                }
                case 4: {
                    return "PAUSED";
                }
                case 5: {
                    return "COMPLETED";
                }
                default: {
                    return "";
                }
            }
        }
    }

    public static final Companion Companion = null;
    public static final boolean IGNORE_ADVERTISEMENT = false;
    private static final long INTERVAL_DEFAULT = 500L;

    static {
        DebugManager.Companion = new Companion(null);
    }

    public DebugManager() {
        super();
    }

    public static final String getPlayerState(int v) {
        return DebugManager.Companion.getPlayerState(v);
    }
}

