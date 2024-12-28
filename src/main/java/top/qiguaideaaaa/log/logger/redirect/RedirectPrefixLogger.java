package top.qiguaideaaaa.log.logger.redirect;

import top.qiguaideaaaa.log.LogLevel;
import top.qiguaideaaaa.log.cell.LogCell;
import top.qiguaideaaaa.log.logger.Logger;
import top.qiguaideaaaa.log.logger.PrefixLogger;
import top.qiguaideaaaa.log.logger.redirect.RedirectLogger;
import top.qiguaideaaaa.log.panel.LogPanel;
import top.qiguaideaaaa.log.prefix.LogPrefix;
import top.qiguaideaaaa.log.prefix.SubSystemLogPrefix;
import top.qiguaideaaaa.log.prefix.SystemLogPrefix;

import java.util.Iterator;

public class RedirectPrefixLogger extends PrefixLogger implements RedirectLogger {
    protected final Logger logger;
    public RedirectPrefixLogger(Logger logger, SystemLogPrefix prefix) {
        super(prefix);
        this.logger = logger;
    }
    public RedirectPrefixLogger(Logger logger, Class<?> cls) {
        super(cls);
        this.logger = logger;
    }
    public RedirectPrefixLogger(Logger logger, SubSystemLogPrefix prefix) {
        super(prefix);
        this.logger = logger;
    }

    @Override
    public Logger log(LogCell cell) {
        this.logger.log(cell);
        return this;
    }

    @Override
    public LogLevel getRecordLogLevel() {
        return logger.getRecordLogLevel();
    }
    @Override
    public boolean setRecordLogLevel(LogLevel level) {
        return logger.setRecordLogLevel(level);
    }

    @Override
    public void addLogPanel(LogPanel panel) {
        logger.addLogPanel(panel);
    }

    @Override
    public Iterator<LogPanel> getLogPanels() {
        return logger.getLogPanels();
    }

    @Override
    public boolean removeLogPanel(LogPanel panel) {
        return logger.removeLogPanel(panel);
    }

    @Override
    public LogPrefix getLogPrefix() {
        return prefix;
    }

    @Override
    public void displayPrefixForAllPanel(LogPrefix.PrefixType... types) {
        this.logger.displayPrefixForAllPanel(types);
    }

    @Override
    public void hidePrefixForAllPanel(LogPrefix.PrefixType... types) {
        this.logger.hidePrefixForAllPanel(types);
    }

    @Override
    public boolean clear() {
        return logger.clear();
    }
}
