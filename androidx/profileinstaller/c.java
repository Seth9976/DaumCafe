package androidx.profileinstaller;

public final class c implements f {
    public final ProfileInstallReceiver a;

    public c(ProfileInstallReceiver profileInstallReceiver0) {
        super();
        this.a = profileInstallReceiver0;
    }

    @Override  // androidx.profileinstaller.f
    public void onDiagnosticReceived(int v, Object object0) {
        g.b.onDiagnosticReceived(v, object0);
    }

    @Override  // androidx.profileinstaller.f
    public void onResultReceived(int v, Object object0) {
        g.b.onResultReceived(v, object0);
        this.a.setResultCode(v);
    }
}

