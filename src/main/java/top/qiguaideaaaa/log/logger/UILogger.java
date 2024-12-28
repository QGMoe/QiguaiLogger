package top.qiguaideaaaa.log.logger;

import top.qiguaideaaaa.log.LogLevel;
import top.qiguaideaaaa.log.logger.BasicLogger;
import top.qiguaideaaaa.log.panel.LogPanel;
import top.qiguaideaaaa.log.panel.javafx.JavaFXUILogPanel;
import top.qiguaideaaaa.log.prefix.LogPrefix;
import top.qiguaideaaaa.log.prefix.SubSystemLogPrefix;
import top.qiguaideaaaa.log.prefix.SystemLogPrefix;


public class UILogger extends BasicLogger {
    public UILogger(SystemLogPrefix prefix) {
        super(prefix);
    }
    public UILogger(SubSystemLogPrefix prefix) {
        super(prefix);
    }
    public UILogger(Class<?> cls) {
        super(cls);
    }
    public UILogger(LogPanel logPanel, SystemLogPrefix prefix){
        super(logPanel,prefix);
    }
    public UILogger(LogPanel logPanel, SubSystemLogPrefix prefix){
        super(logPanel,prefix);
    }
    public UILogger(LogPanel logPanel, Class<?> cls){
        super(logPanel,cls);
    }
    @Override
    public boolean setRecordLogLevel(LogLevel level){
        if(super.setRecordLogLevel(level)) {
            this.update();
            return true;
        }
        return false;
    }

    @Override
    public void displayPrefixForAllPanel(LogPrefix.PrefixType... types) {
        super.displayPrefixForAllPanel(types);
        this.update();
    }

    @Override
    public void hidePrefixForAllPanel(LogPrefix.PrefixType... types) {
        super.hidePrefixForAllPanel(types);
        this.update();
    }

    public void update(){
        for(LogPanel panel:panelList) {
            if (panel instanceof JavaFXUILogPanel) {
                ((JavaFXUILogPanel<?>) panel).repaint(recordLogLevel);
            }
        }
    }

}
