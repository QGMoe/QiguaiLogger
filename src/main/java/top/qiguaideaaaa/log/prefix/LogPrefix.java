package top.qiguaideaaaa.log.prefix;

public abstract class LogPrefix {

    public static final int TIME = PrefixType.TIME.ordinal();
    public static final int LEVEL = PrefixType.LEVEL.ordinal();
    public static final int SYSTEM = PrefixType.SYSTEM.ordinal();
    public static final int SUBSYSTEM = PrefixType.SUBSYSTEM.ordinal();
    public static final int CLASS = PrefixType.CLASS.ordinal();
    public static final int METHOD = PrefixType.METHOD.ordinal();
    public final StringBuffer string;
    public final PrefixType type;
    public static String prefixPre = "[";
    public static String prefixSub = "]";
    private boolean visible = true;

    public LogPrefix(String prefix, PrefixType type){
        if(!prefix.trim().isEmpty()){
            this.string = new StringBuffer(LogPrefix.prefixPre).append(prefix).append(LogPrefix.prefixSub);
        }else{
            this.string = new StringBuffer();
        }
        this.type = type;
    }

    /**
     * 获得该Prefix可能持有的数据
     * @return 一个对象,可能是个数据
     */
    public abstract Object getData();
    public boolean isEmpty(){
        return this.string.length() == 0;
    }

    public boolean isVisible() {
        return visible;
    }
    public void setVisible(boolean visible){
        this.visible = visible;
    }

    @Override
    public String toString(){
        return string.toString();
    }

    public static void setPrefixPre(String newPrefix){
        prefixPre = newPrefix;
    }
    public static void setPrefixSub(String newSub){
        prefixSub = newSub;
    }

    public enum PrefixType {
        TIME,
        LEVEL,
        SYSTEM,
        SUBSYSTEM,
        CLASS,
        METHOD
    }
}
