package L5;

import P5.c;

public final class g {
    public final c a;
    public d b;
    public static final f c;

    static {
        g.c = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public g(c c0) {
        super();
        this.a = c0;
        this.b = g.c;
    }

    public g(c c0, String s) {
        this(c0);
        this.setCurrentSession(s);
    }

    public void clearLog() {
        this.b.deleteLogFile();
    }

    public byte[] getBytesForLog() {
        return this.b.getLogAsBytes();
    }

    public String getLogString() {
        return this.b.getLogAsString();
    }

    public final void setCurrentSession(String s) {
        this.b.closeLogFile();
        this.b = g.c;
        if(s == null) {
            return;
        }
        this.b = new q(this.a.getSessionFile(s, "userlog"));
    }

    public void writeToLog(long v, String s) {
        this.b.writeToLog(v, s);
    }
}

