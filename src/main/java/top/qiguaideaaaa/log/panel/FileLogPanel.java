package top.qiguaideaaaa.log.panel;

import top.qiguaideaaaa.log.LogLevel;
import top.qiguaideaaaa.log.logger.Logger;
import top.qiguaideaaaa.log.cell.LogCell;
import top.qiguaideaaaa.log.list.LogList;
import top.qiguaideaaaa.log.utils.Reporter;

import java.io.*;

public class FileLogPanel extends AbstractLogPanel implements Closeable {
    private static final Logger logger = Reporter.getSubReporter(FileLogPanel.class);
    protected File output;
    protected PrintStream stream;
    protected boolean autoFlush = true;
    public FileLogPanel(LogList list, File file) {
        super(list);
        this.output = file;
        if(file == null){
            throw new IllegalArgumentException("File can't be null");
        }
    }

    public FileLogPanel open() throws FileNotFoundException {
        stream = new PrintStream(new FileOutputStream(output));
        return this;
    }
    @Override
    public void close(){
        stream.close();
    }
    public void flush(){
        stream.flush();
    }

    @Override
    public boolean add(LogCell cell) {
        if(super.add(cell)){
            this.writeToFile(cell.getLogContent());
            if(isAutoFlush()) this.flush();
            return true;
        }
        return false;
    }

    @Override
    public void refresh(LogLevel recordLogLevel) {
    }
    /*
     * Setter
     */
    public void setAutoFlush(boolean autoFlush){
        this.autoFlush = autoFlush;
    }
    /*
     * Getter
     */
    public boolean isAutoFlush() {
        return autoFlush;
    }

    /*
     * Private Area
     */
    private void writeToFile(String msg){
        try {
            stream.println(msg);
        }catch (Exception e){
            logger.error("Couldn't write log to file.",e);
        }

    }
}
