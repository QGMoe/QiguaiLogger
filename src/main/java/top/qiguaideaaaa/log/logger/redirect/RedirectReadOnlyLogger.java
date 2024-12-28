package top.qiguaideaaaa.log.logger.redirect;

import top.qiguaideaaaa.log.LogLevel;
import top.qiguaideaaaa.log.cell.LogCell;
import top.qiguaideaaaa.log.logger.Logger;
import top.qiguaideaaaa.log.logger.PrefixLogger;
import top.qiguaideaaaa.log.panel.LogPanel;
import top.qiguaideaaaa.log.prefix.LogPrefix;
import top.qiguaideaaaa.log.prefix.SubSystemLogPrefix;
import top.qiguaideaaaa.log.prefix.SystemLogPrefix;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class RedirectReadOnlyLogger extends PrefixLogger implements RedirectLogger {
    protected final static String ERROR_INFORMATION = "Read Only Logger";
    protected final Logger logger;
    protected void pushToLogger(LogCell cell){
        logger.log(cell);
    }
    public RedirectReadOnlyLogger(Logger logger, SystemLogPrefix prefix) {
        super(prefix);
        this.logger = logger;
    }
    public RedirectReadOnlyLogger(Logger logger, Class<?> cls) {
        super(cls);
        this.logger = logger;
    }
    public RedirectReadOnlyLogger(Logger logger, SubSystemLogPrefix prefix) {
        super(prefix);
        this.logger = logger;
    }

    @Override
    public LogLevel getRecordLogLevel() {
        return logger.getRecordLogLevel();
    }

    @Override
    public boolean setRecordLogLevel(LogLevel level) {
        return false;
    }

    @Override
    public void addLogPanel(LogPanel panel) {
    }

    @Override
    public Iterator<LogPanel> getLogPanels() {
        return Collections.emptyIterator();
    }

    @Override
    public boolean removeLogPanel(LogPanel panel) {
        return false;
    }

    @Override
    public void displayPrefixForAllPanel(LogPrefix.PrefixType... types) {
    }

    @Override
    public void hidePrefixForAllPanel(LogPrefix.PrefixType... types) {
    }

    @Override
    public boolean clear() {
        return false;
    }

    @Override
    public Logger log(LogCell cell) {
        this.logger.log(cell);
        return this;
    }
}
