package top.qiguaideaaaa.log.logger;

import top.qiguaideaaaa.log.prefix.ClassLogPrefix;
import top.qiguaideaaaa.log.prefix.LogPrefix;
import top.qiguaideaaaa.log.prefix.SubSystemLogPrefix;
import top.qiguaideaaaa.log.prefix.SystemLogPrefix;

public abstract class PrefixLogger implements Logger{
    protected final LogPrefix prefix;
    public PrefixLogger(SystemLogPrefix prefix){
        this.prefix = prefix;
    }
    public PrefixLogger(SubSystemLogPrefix prefix){
        this.prefix = prefix;
    }
    public PrefixLogger(Class<?> cls){
        this.prefix = new ClassLogPrefix(cls);
    }
    @Override
    public LogPrefix getLogPrefix(){
        return this.prefix;
    }
}
