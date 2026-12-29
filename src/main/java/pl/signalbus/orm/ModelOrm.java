package pl.signalbus.orm;

import java.util.concurrent.atomic.AtomicReference;

public abstract class ModelOrm {

    private static final AtomicReference<OrmContext> ORM_CONTEXT = new AtomicReference<>();

    static void registerContext(OrmContext context) {
        if (!ORM_CONTEXT.compareAndSet(null, context)) {
            throw new IllegalStateException("OrmContext is already initialized");
        }
    }

    static void unregisterContext(OrmContext context) {
        ORM_CONTEXT.compareAndSet(context, null);
    }

    protected static OrmContext ormContext() {
        var context = ORM_CONTEXT.get();
        if (context == null) {
            throw new IllegalStateException("OrmContext is not initialized");
        }
        return context;
    }

    abstract void invalidate();
}
