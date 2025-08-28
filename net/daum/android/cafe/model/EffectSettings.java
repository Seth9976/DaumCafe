package net.daum.android.cafe.model;

import java.io.Serializable;

public class EffectSettings implements Serializable {
    private String animationEffect;
    private boolean animationEffectOn;

    public EffectSettings() {
        super();
        this.animationEffectOn = false;
    }

    public String getAnimationEffect() {
        return this.animationEffect;
    }

    public boolean isAnimationEffectOn() {
        return this.animationEffectOn;
    }
}

