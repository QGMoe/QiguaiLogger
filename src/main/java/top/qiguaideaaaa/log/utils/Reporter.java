package top.qiguaideaaaa.log.utils;

import top.qiguaideaaaa.log.logger.BasicLogger;
import top.qiguaideaaaa.log.LogLevel;
import top.qiguaideaaaa.log.logger.redirect.RedirectPrefixLogger;
import top.qiguaideaaaa.log.list.VoidLogList;
import top.qiguaideaaaa.log.panel.ConsoleLogPanel;
import top.qiguaideaaaa.log.prefix.SystemLogPrefix;

/**
 * 备用日志
 */
public final class Reporter{
    public static final String LOG_PREFIX = "QALLogSystem";
    private static final BasicLogger logger;
    private static final SystemLogPrefix reporterSystemPrefix;

    static {
        reporterSystemPrefix = new SystemLogPrefix(LOG_PREFIX);
        logger = new BasicLogger(new ConsoleLogPanel(new VoidLogList()),reporterSystemPrefix);
    }

    private Reporter(){}

    public static void log(String msg, LogLevel level){
        logger.log(msg,level);
    }
    public static void log(Throwable exception, LogLevel level){
        logger.log(exception,level);
    }
    public static void log(String msg, Throwable exception, LogLevel level){
        logger.log(msg,exception,level);
    }
    public static void log(String format,LogLevel level,Object... objects){
        logger.log(format,level,objects);
    }
    public static void log(String format,Throwable e,LogLevel level,Object... objects){
        logger.log(format,e,level,objects);
    }
    public static void trace(Throwable e) {
        logger.trace(e);
    }
    public static void trace(String msg) {
        logger.trace(msg);
    }
    public static void trace(String msg,Throwable e){logger.trace(msg,e);}
    public static void trace(String format,Object... objects){logger.trace(format, objects);}
    public static void trace(String format,Throwable e,Object... objects){logger.trace(format, e, objects);}
    public static void debug(Throwable e) {
        logger.debug(e);
    }
    public static void debug(String msg) {
        logger.debug(msg);
    }
    public static void debug(String msg,Throwable e){logger.debug(msg,e);}
    public static void debug(String format,Object... objects){logger.debug(format, objects);}
    public static void debug(String format,Throwable e,Object... objects){logger.debug(format, e, objects);}
    public static void info(Throwable e) {
        logger.info(e);
    }
    public static void info(String msg) {
        logger.info(msg);
    }
    public static void info(String msg,Throwable e){logger.info(msg,e);}
    public static void info(String format,Object... objects){logger.info(format, objects);}
    public static void info(String format,Throwable e,Object... objects){logger.info(format, e, objects);}
    public static void warn(Throwable e) {
        logger.warn(e);
    }
    public static void warn(String msg) {
        logger.warn(msg);
    }
    public static void warn(String msg,Throwable e) {
        logger.warn(msg,e);
    }
    public static void warn(String format,Object... objects){
        logger.warn(format,objects);
    }
    public static void warn(String format,Throwable e,Object... objects){logger.warn(format, e, objects);}
    public static void error(Throwable e) {
        logger.error(e);
    }
    public static void error(String msg,Throwable e) {
        logger.error(msg,e);
    }
    public static void error(String msg) {
        logger.error(msg);
    }
    public static void error(String format,Object... objects){
        logger.error(format,objects);
    }
    public static void error(String format,Throwable e,Object... objects){logger.error(format, e, objects);}
    public static void fatal(Throwable e) {
        logger.fatal(e);
    }
    public static void fatal(String msg,Throwable e) {
        logger.fatal(msg,e);
    }
    public static void fatal(String msg) {
        logger.fatal(msg);
    }
    public static void fatal(String format,Object... objects){
        logger.fatal(format,objects);
    }
    public static void fatal(String format,Throwable e,Object... objects){logger.fatal(format, e, objects);}
    public static void setRecordLogLevel(LogLevel level){
        logger.setRecordLogLevel(level);
    }
    public static LogLevel getRecordLogLevel(){return logger.getRecordLogLevel();}

    public static RedirectPrefixLogger getSubReporter(String subSystemName){
        return new RedirectPrefixLogger(logger,reporterSystemPrefix.getSubSystemPrefix(subSystemName));
    }
    public static RedirectPrefixLogger getSubReporter(Class<?> cls){
        return new RedirectPrefixLogger(logger,reporterSystemPrefix.getSubSystemPrefix(cls.toString()));
    }
}
