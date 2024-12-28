package top.qiguaideaaaa.log.prefix;

public class SystemLogPrefix extends LogPrefix {
    public SystemLogPrefix(String systemName) {
        super(systemName,PrefixType.SYSTEM);
    }

    /**
     * 该方法无效
     * @return NULL
     */
    @Override
    public Object getData() {
        return null;
    }
    public SubSystemLogPrefix getSubSystemPrefix(String subSystemName){
        return new SubSystemLogPrefix(subSystemName,this);
    }
}
