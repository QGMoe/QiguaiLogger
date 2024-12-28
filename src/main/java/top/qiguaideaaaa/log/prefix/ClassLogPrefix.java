package top.qiguaideaaaa.log.prefix;

public class ClassLogPrefix extends LogPrefix {
    private final Class<?> cls;
    public ClassLogPrefix(Class<?> cls) {
        super(cls.getSimpleName(), PrefixType.CLASS);
        this.cls = cls;
    }

    @Override
    public Class<?> getData() {
        return cls;
    }
}
