package top.qiguaideaaaa.log.logger.redirect;

import top.qiguaideaaaa.log.LogLevel;
import top.qiguaideaaaa.log.cell.LogCell;
import top.qiguaideaaaa.log.logger.BasicLogger;
import top.qiguaideaaaa.log.logger.redirect.RedirectLogger;
import top.qiguaideaaaa.log.panel.LogPanel;
import top.qiguaideaaaa.log.prefix.LogPrefix;
import top.qiguaideaaaa.log.prefix.SubSystemLogPrefix;
import top.qiguaideaaaa.log.prefix.SystemLogPrefix;

public class RedirectBasicLogger extends BasicLogger implements RedirectLogger {
    protected final BasicLogger logger;
    public RedirectBasicLogger(BasicLogger logger,SystemLogPrefix prefix) {
        super(prefix);
        this.logger = logger;
    }
    public RedirectBasicLogger(BasicLogger logger,SubSystemLogPrefix prefix) {
        super(prefix);
        this.logger = logger;
    }
    public RedirectBasicLogger(BasicLogger logger,Class<?> cls) {
        super(cls);
        this.logger = logger;
    }

    @Override
    public void addLogPanel(LogPanel logPanel) {
        this.logger.addLogPanel(logPanel);
    }
    @Override
    public void displayPrefixForAllPanel(LogPrefix.PrefixType... types) {
        this.logger.displayPrefixForAllPanel(types);
    }
    @Override
    public LogLevel getRecordLogLevel() {
        return this.logger.getRecordLogLevel();
    }
    @Override
    public boolean setRecordLogLevel(LogLevel level) {
        return this.logger.setRecordLogLevel(level);
    }
    @Override
    public boolean removeLogPanel(LogPanel logPanel) {
        return this.logger.removeLogPanel(logPanel);
    }
    @Override
    public void hidePrefixForAllPanel(LogPrefix.PrefixType... types) {
        this.logger.hidePrefixForAllPanel(types);
    }
    @Override
    public boolean clear() {
        return this.logger.clear();
    }

    @Override
    protected void pushToPanel(LogCell cell) {
        this.logger.log(cell);
    }
}
