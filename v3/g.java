package v3;

import W3.c;

public final class g extends Thread {
    public final c b;

    public g(c c0) {
        this.b = c0;
        super();
    }

    @Override
    public void run() {
        c c0 = this.b;
        while(true) {
            try {
                if(!c0.b()) {
                    break;
                }
            }
            catch(InterruptedException interruptedException0) {
                throw new IllegalStateException(interruptedException0);
            }
        }
    }
}

