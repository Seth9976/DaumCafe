package G2;

public final class h implements i {
    @Override  // G2.i
    public void handle(Throwable throwable0) {
        if(throwable0 != null) {
            throw new RuntimeException("Request threw uncaught throwable", throwable0);
        }
    }
}

