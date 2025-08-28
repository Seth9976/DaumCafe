package androidx.glance;

public abstract class u {
    public static final void addChild(s s0, n n0) {
        s0.getChildren().add(n0);
    }

    public static final void addChildIfNotNull(s s0, n n0) {
        if(n0 != null) {
            s0.getChildren().add(n0);
        }
    }
}

