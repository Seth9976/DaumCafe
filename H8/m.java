package H8;

public final class m implements l {
    public final int a;

    public m(int v) {
        super();
        this.a = v;
    }

    @Override  // H8.l
    public void afterTask() {
    }

    @Override  // H8.l
    public int getTaskMode() {
        return this.a;
    }
}

