package android.support.v4.media;

public abstract class q extends p {
    @Override  // android.support.v4.media.p
    public void getItem(String s, g g0) {
        if(this.g == null) {
            this.b.getItem(s, g0.a);
            return;
        }
        super.getItem(s, g0);
    }
}

