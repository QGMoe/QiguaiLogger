package top.qiguaideaaaa.log.panel.javafx;

import javafx.scene.Node;
import top.qiguaideaaaa.log.LogLevel;
import top.qiguaideaaaa.log.list.LogList;
import top.qiguaideaaaa.log.panel.AbstractLogPanel;

public abstract class JavaFXUILogPanel<T extends Node> extends AbstractLogPanel {

    public JavaFXUILogPanel(LogList list,T panel){
        super(list);
        this.panel = panel;
    }

    protected T panel;
    public JavaFXUILogPanel(LogList list) {
        super(list);
    }
    public boolean isReadyToDisplay(){
        return this.panel != null;
    }

    public boolean setDisplayPanel(T panel){
        if(panel == null) return false;
        this.panel = panel;
        return true;
    }

    @Override
    public void refresh(LogLevel recordLogLevel) {
        this.repaint(recordLogLevel);
    }

    public abstract void repaint(LogLevel recordLogLevel);
}
