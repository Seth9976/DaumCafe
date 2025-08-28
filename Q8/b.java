package q8;

public abstract class b extends a {
    public b() {
        super();
    }

    @Override  // q8.a
    public boolean getPropagatesToOverrides() {
        return true;
    }
}

