package top.qiguaideaaaa.log.prefix;

public class SubSystemLogPrefix extends LogPrefix{
    private final SystemLogPrefix fatherSystem;
    public SubSystemLogPrefix(String subSystemName,SystemLogPrefix fatherSystem) {
        super(subSystemName,PrefixType.SUBSYSTEM);
        this.fatherSystem = fatherSystem;
    }

    /**
     * 获取父系统的系统前缀
     * @return 父系统
     */
    @Override
    public Object getData() {
        return this.fatherSystem;
    }
}
