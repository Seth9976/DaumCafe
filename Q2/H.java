package q2;

public final class h {
    public final String a;
    public final float durationFrames;
    public final float startFrame;

    public h(String s, float f, float f1) {
        super();
        this.a = s;
        this.durationFrames = f1;
        this.startFrame = f;
    }

    public float getDurationFrames() {
        return this.durationFrames;
    }

    public String getName() {
        return this.a;
    }

    public float getStartFrame() {
        return this.startFrame;
    }

    // 去混淆评级： 低(40)
    public boolean matchesName(String s) {
        return this.a.equalsIgnoreCase(s) ? true : this.a.endsWith("\r") && this.a.substring(0, this.a.length() - 1).equalsIgnoreCase(s);
    }
}

