package com.kakao.tv.player.common.constants;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class PlayerStateConstants {
    public static class Sound {
        @Retention(RetentionPolicy.SOURCE)
        public @interface SoundState {
        }

        public static final int OFF = 2;
        public static final int ON = 1;

        public Sound() {
            super();
        }
    }

    public PlayerStateConstants() {
        super();
    }
}

